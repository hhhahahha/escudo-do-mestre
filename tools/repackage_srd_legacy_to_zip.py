#!/usr/bin/env python3
"""Repackage the already-published SRD 5.2.1 GZIP catalog as schema-v2 ZIP.

The legacy 1.0.0 GZIP package is retained for existing installations. This
migration publishes 1.0.1 as a ZIP and upgrades the edition index/manifest.
"""
from __future__ import annotations

import gzip
import json
import re
import tempfile
from pathlib import Path

from build_spell_package import build_package


LEGACY_SRD_SOURCE_ALIAS = re.compile(
    r"SRD 5\.2\.1(?: \(2024\))?(?:, resumo(?: mecânico)? em português)?"
)
LEGACY_SRD_EXACT_ALIASES = {
    "Basic Rules 2024 / SRD 5.2.1",
}


def normalize_legacy_source_aliases(records: list[dict], canonical_source: str) -> list[dict]:
    """Normalize only known SRD 5.2.1 labels, including semicolon-combined aliases."""
    normalized = []
    for record in records:
        if not isinstance(record, dict):
            normalized.append(record)
            continue
        updated = dict(record)
        source_label = updated.get("source")
        if canonical_source == "SRD 5.2.1" and isinstance(source_label, str):
            components = [part.strip() for part in source_label.split(";")]
            if components and all(
                LEGACY_SRD_SOURCE_ALIAS.fullmatch(part)
                or part in LEGACY_SRD_EXACT_ALIASES
                for part in components
            ):
                updated["source"] = canonical_source
        normalized.append(updated)
    return normalized


def main() -> int:
    root = Path("packages/spells")
    package_root = root / "55e" / "srd-5-2-1"
    legacy_version = package_root / "1.0.0"
    root_manifest_path = package_root / "manifest.json"
    legacy_catalog_path = legacy_version / "catalog.json.gz"
    attribution_path = package_root / "ATTRIBUTION.txt"
    if not root_manifest_path.is_file() or not legacy_catalog_path.is_file():
        raise SystemExit("Pacote SRD legado 5.2.1 não encontrado; migração cancelada.")

    target_catalog = package_root / "1.0.1" / "catalog.zip"
    if target_catalog.is_file():
        current = json.loads(root_manifest_path.read_text(encoding="utf-8"))
        if current.get("schemaVersion") == 2 and current.get("version") == "1.0.1":
            print("Pacote SRD 5.2.1 ZIP v1.0.1 já publicado.")
            return 0
        raise SystemExit("Já existe catalog.zip v1.0.1, mas o manifesto não corresponde.")

    legacy_manifest = json.loads(root_manifest_path.read_text(encoding="utf-8"))
    legacy_records = json.loads(gzip.decompress(legacy_catalog_path.read_bytes()).decode("utf-8"))
    normalized_records = normalize_legacy_source_aliases(
        legacy_records,
        legacy_manifest["source"],
    )
    payload = json.dumps(
        normalized_records,
        ensure_ascii=False,
        separators=(",", ":"),
    ).encode("utf-8")
    with tempfile.TemporaryDirectory(prefix="srd-spell-zip-") as temporary:
        input_json = Path(temporary) / "catalog.json"
        input_json.write_bytes(payload)
        result = build_package(
            input_json=input_json,
            output_root=root,
            edition=legacy_manifest["edition"],
            package_id=legacy_manifest["packageId"],
            title=legacy_manifest["title"],
            source=legacy_manifest["source"],
            version="1.0.1",
            attribution_file=attribution_path if attribution_path.is_file() else None,
        )

    readme_path = package_root / "README.md"
    if readme_path.is_file():
        readme = readme_path.read_text(encoding="utf-8")
        readme = re.sub(r"(?m)^- Versão: .*?$", "- Versão: 1.0.1", readme)
        readme = re.sub(r"(?m)^- Esquema: .*?$", "- Esquema: 2", readme)
        readme = re.sub(r"(?m)^- Registros: .*?$", f"- Registros: {result['recordCount']}", readme)
        readme = re.sub(r"(?m)^- Catálogo: .*?$", "- Catálogo: 1.0.1/catalog.zip", readme)
        readme = re.sub(r"(?m)^- Tamanho compactado: .*?$", f"- Tamanho compactado: {result['compressedBytes']} bytes", readme)
        readme = re.sub(r"(?m)^- SHA-256: .*?$", f"- SHA-256: {result['sha256']}", readme)
        readme_path.write_text(readme, encoding="utf-8")

    print(json.dumps(result, ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
