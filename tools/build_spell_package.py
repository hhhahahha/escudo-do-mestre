#!/usr/bin/env python3
"""Build one audited spell-source package without changing other books or editions.

Input must be a JSON array of LibrarySpell objects already extracted and reviewed
from the selected source. This tool does not scrape books or invent spell records.
"""
from __future__ import annotations

import argparse
import hashlib
import io
import json
import os
import re
import tempfile
import zipfile
from pathlib import Path
from typing import Any

SCHEMA_VERSION = 2
EDITION_KEYS = {"5e": "5e", "5.5e": "55e"}
PACKAGE_ID_RE = re.compile(r"[a-z0-9][a-z0-9-]{0,63}\Z")
VERSION_RE = re.compile(r"[A-Za-z0-9][A-Za-z0-9._-]{0,39}\Z")
REQUIRED_STRING_FIELDS = (
    "id", "name", "school", "castingTime", "range", "components",
    "duration", "classes", "description", "source",
)


class PackageBuildError(ValueError):
    """Raised when source data cannot safely become an official package."""


def compact_json(value: Any) -> bytes:
    return json.dumps(
        value, ensure_ascii=False, separators=(",", ":"), sort_keys=False
    ).encode("utf-8")


def deterministic_zip(payload: bytes) -> bytes:
    """Create a reproducible ZIP containing exactly one root catalog.json."""
    output = io.BytesIO()
    entry = zipfile.ZipInfo("catalog.json", date_time=(1980, 1, 1, 0, 0, 0))
    entry.compress_type = zipfile.ZIP_DEFLATED
    entry.create_system = 3
    entry.external_attr = 0o600 << 16
    with zipfile.ZipFile(
        output, mode="w", compression=zipfile.ZIP_DEFLATED, compresslevel=9
    ) as archive:
        archive.writestr(
            entry, payload, compress_type=zipfile.ZIP_DEFLATED, compresslevel=9
        )
    return output.getvalue()


def atomic_write(path: Path, payload: bytes) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    fd, temporary_name = tempfile.mkstemp(
        prefix=path.name + ".", suffix=".tmp", dir=str(path.parent)
    )
    try:
        with os.fdopen(fd, "wb") as stream:
            stream.write(payload)
            stream.flush()
            os.fsync(stream.fileno())
        os.replace(temporary_name, path)
    except Exception:
        try:
            os.unlink(temporary_name)
        except FileNotFoundError:
            pass
        raise


def validate_metadata(
    edition: str, package_id: str, title: str, source: str, version: str
) -> None:
    if edition not in EDITION_KEYS:
        raise PackageBuildError("edition deve ser 5e ou 5.5e.")
    if not PACKAGE_ID_RE.fullmatch(package_id):
        raise PackageBuildError("package-id deve usar letras minúsculas, números e hífens.")
    if not VERSION_RE.fullmatch(version):
        raise PackageBuildError("version inválida.")
    if not title.strip() or len(title) > 120:
        raise PackageBuildError("title deve ter entre 1 e 120 caracteres.")
    if not source.strip() or len(source) > 120:
        raise PackageBuildError("source deve ter entre 1 e 120 caracteres.")


def validate_catalog(
    spells: Any, edition: str, expected_source: str
) -> list[dict[str, Any]]:
    if not isinstance(spells, list) or not spells:
        raise PackageBuildError("O arquivo de entrada precisa ser uma lista JSON não vazia.")

    seen_ids: set[str] = set()
    validated: list[dict[str, Any]] = []
    for position, spell in enumerate(spells, start=1):
        if not isinstance(spell, dict):
            raise PackageBuildError(f"Registro {position} não é um objeto JSON.")

        for field in REQUIRED_STRING_FIELDS:
            value = spell.get(field)
            if not isinstance(value, str) or not value.strip():
                raise PackageBuildError(
                    f"Registro {position}: campo obrigatório ausente ou inválido: {field}."
                )

        level = spell.get("level")
        if isinstance(level, bool) or not isinstance(level, int) or not 0 <= level <= 9:
            raise PackageBuildError(
                f"Registro {position}: level deve ser um inteiro entre 0 e 9."
            )

        spell_id = spell["id"].strip()
        if spell_id in seen_ids:
            raise PackageBuildError("ID duplicado no pacote: " + spell_id)
        seen_ids.add(spell_id)

        if spell.get("custom") is True:
            raise PackageBuildError(
                "Pacotes oficiais não podem conter magias personalizadas: " + spell_id
            )

        actual_source = spell["source"].strip()
        if actual_source.casefold() != expected_source.strip().casefold():
            raise PackageBuildError(
                "O registro " + spell_id + " pertence à fonte '" + actual_source
                + "', não à fonte selecionada '" + expected_source + "'."
            )

        if edition == "5e" and spell_id.startswith("55-"):
            raise PackageBuildError(
                "O pacote 2014 contém um ID exclusivo de 2024: " + spell_id
            )
        if edition == "5.5e" and spell_id.startswith("5e-"):
            raise PackageBuildError(
                "O pacote 2024 contém um ID exclusivo de 2014: " + spell_id
            )

        validated.append(spell)

    return validated


def read_or_create_index(index_path: Path, edition: str) -> dict[str, Any]:
    if index_path.exists():
        try:
            index = json.loads(index_path.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError) as error:
            raise PackageBuildError("Índice existente inválido: " + str(error)) from error
    else:
        index = {
            "edition": edition,
            "schemaVersion": SCHEMA_VERSION,
            "packages": [],
        }

    if not isinstance(index, dict):
        raise PackageBuildError("O índice precisa ser um objeto JSON.")
    if index.get("edition") != edition:
        raise PackageBuildError("O índice existente pertence a outra edição.")
    if index.get("schemaVersion") not in (1, SCHEMA_VERSION):
        raise PackageBuildError("Versão de esquema do índice incompatível.")
    # Upgrade a legacy GZIP index when publishing the first ZIP package.
    index["schemaVersion"] = SCHEMA_VERSION

    packages = index.get("packages")
    if not isinstance(packages, list):
        raise PackageBuildError("O campo packages do índice precisa ser uma lista.")

    ids: set[str] = set()
    for descriptor in packages:
        if not isinstance(descriptor, dict):
            raise PackageBuildError("O índice contém uma entrada que não é um objeto.")
        package_id = descriptor.get("packageId")
        if not isinstance(package_id, str) or not PACKAGE_ID_RE.fullmatch(package_id):
            raise PackageBuildError("O índice contém um packageId inválido.")
        if package_id in ids:
            raise PackageBuildError("O índice contém packageId duplicado: " + package_id)
        ids.add(package_id)

    return index


def build_package(
    *,
    input_json: Path,
    output_root: Path,
    edition: str,
    package_id: str,
    title: str,
    source: str,
    version: str,
    repository: str = "hhhahahha/escudo-do-mestre",
    attribution_file: Path | None = None,
) -> dict[str, Any]:
    validate_metadata(edition, package_id, title, source, version)
    try:
        spells_raw = json.loads(input_json.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as error:
        raise PackageBuildError("Não foi possível ler o JSON de entrada: " + str(error)) from error

    spells = validate_catalog(spells_raw, edition, source)
    catalog_json = compact_json(spells)
    if len(catalog_json) > 128 * 1024 * 1024:
        raise PackageBuildError("O catálogo descompactado excede 128 MiB.")

    compressed = deterministic_zip(catalog_json)
    if not 1 <= len(compressed) <= 64 * 1024 * 1024:
        raise PackageBuildError("O catálogo ZIP precisa ter até 64 MiB.")

    edition_key = EDITION_KEYS[edition]
    package_root = output_root / edition_key / package_id
    version_root = package_root / version
    catalog_path = version_root / "catalog.zip"
    version_manifest_path = version_root / "manifest.json"
    root_manifest_path = package_root / "manifest.json"
    index_path = output_root / edition_key / "index.json"

    digest = hashlib.sha256(compressed).hexdigest()
    if catalog_path.exists() and catalog_path.read_bytes() != compressed:
        raise PackageBuildError(
            "A versão " + version + " já existe com conteúdo diferente. Use outra versão."
        )

    package_url = (
        "https://raw.githubusercontent.com/" + repository + "/main/packages/spells/"
        + edition_key + "/" + package_id + "/" + version + "/catalog.zip"
    )
    manifest_url = (
        "https://raw.githubusercontent.com/" + repository + "/main/packages/spells/"
        + edition_key + "/" + package_id + "/manifest.json"
    )
    manifest = {
        "edition": edition,
        "packageId": package_id,
        "title": title,
        "source": source,
        "version": version,
        "schemaVersion": SCHEMA_VERSION,
        "recordCount": len(spells),
        "compressedBytes": len(compressed),
        "sha256": digest,
        "packageUrl": package_url,
    }

    index = read_or_create_index(index_path, edition)
    descriptors = index["packages"]
    descriptor = {
        "packageId": package_id,
        "title": title,
        "source": source,
        "manifestUrl": manifest_url,
    }
    replaced = False
    for position, current in enumerate(descriptors):
        if current["packageId"] == package_id:
            descriptors[position] = descriptor
            replaced = True
            break
    if not replaced:
        descriptors.append(descriptor)
    descriptors.sort(key=lambda item: item["title"].casefold())

    atomic_write(catalog_path, compressed)
    manifest_bytes = compact_json(manifest) + b"\n"
    atomic_write(version_manifest_path, manifest_bytes)
    atomic_write(root_manifest_path, manifest_bytes)

    if attribution_file is not None:
        try:
            attribution = attribution_file.read_bytes()
        except OSError as error:
            raise PackageBuildError("Não foi possível ler a atribuição: " + str(error)) from error
        atomic_write(package_root / "ATTRIBUTION.txt", attribution)

    atomic_write(index_path, compact_json(index) + b"\n")

    return {
        "edition": edition,
        "packageId": package_id,
        "title": title,
        "version": version,
        "recordCount": len(spells),
        "compressedBytes": len(compressed),
        "sha256": digest,
        "catalog": str(catalog_path),
        "manifest": str(root_manifest_path),
        "index": str(index_path),
    }


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description="Gera um pacote independente de magias a partir de JSON auditado."
    )
    parser.add_argument("--input-json", type=Path, required=True)
    parser.add_argument("--output-root", type=Path, default=Path("packages/spells"))
    parser.add_argument("--edition", choices=("5e", "5.5e"), required=True)
    parser.add_argument("--package-id", required=True)
    parser.add_argument("--title", required=True)
    parser.add_argument("--source", required=True)
    parser.add_argument("--version", required=True)
    parser.add_argument(
        "--repository", default="hhhahahha/escudo-do-mestre",
        help="Repositório usado nas URLs públicas dos manifestos e catálogos."
    )
    parser.add_argument("--attribution-file", type=Path)
    return parser.parse_args()


def main() -> int:
    args = parse_args()
    try:
        result = build_package(
            input_json=args.input_json,
            output_root=args.output_root,
            edition=args.edition,
            package_id=args.package_id,
            title=args.title,
            source=args.source,
            version=args.version,
            repository=args.repository,
            attribution_file=args.attribution_file,
        )
    except PackageBuildError as error:
        raise SystemExit("ERRO: " + str(error)) from error

    print(json.dumps(result, ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
