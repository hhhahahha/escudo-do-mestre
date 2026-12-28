#!/usr/bin/env python3
"""Validate the v2.49 spell-catalog repair and advance the Android version."""
from pathlib import Path
import re
import sys


REQUIRED_ALIASES = (
    '"encontrarfamiliar" to "findfamiliar"',
    '"convocarfamiliar" to "findfamiliar"',
    '"fomedahadar" to "hungerofhadar"',
)

REQUIRED_CATALOG_ENTRIES = (
    'id = "5e-fome-de-hadar"',
    'id = "55-fome-de-hadar"',
    '"5e-fome-de-hadar" to ("Hunger of Hadar" to "Fome de Hadar")',
    '"55-fome-de-hadar" to ("Hunger of Hadar" to "Fome de Hadar")',
    'englishName = "Hunger of Hadar"',
)


def validate_spell_catalog(path: Path) -> None:
    source = path.read_text(encoding="utf-8")
    missing = [token for token in REQUIRED_ALIASES + REQUIRED_CATALOG_ENTRIES if token not in source]
    if missing:
        raise SystemExit("Catálogo v2.49 incompleto: " + ", ".join(missing))

    start = source.find("private fun auditedCoreSpellAdditions(")
    five_e = source.find('"5e" -> listOf(', start)
    five_five = source.find('"5.5e" -> listOf(', five_e)
    if min(start, five_e, five_five) < 0:
        raise SystemExit("Listas de adições centrais 5e/5.5e não encontradas.")
    core_five_e = source[five_e:five_five]
    end = source.find("\n}", five_five)
    core_five_five = source[five_five:end if end >= 0 else len(source)]
    if 'id = "5e-fome-de-hadar"' not in core_five_e:
        raise SystemExit("Fome de Hadar 2014 não está na lista 5e.")
    if 'id = "55-fome-de-hadar"' not in core_five_five:
        raise SystemExit("Fome de Hadar 2024 não está na lista 5.5e.")

    if "auditedCoreSpellAdditions(edition)" not in source:
        raise SystemExit("As adições auditadas não estão ligadas ao catálogo carregado.")
    if ".withCanonicalPtBrName()" not in source:
        raise SystemExit("A canonicalização dos nomes PT-BR não está ativa.")


def bump_version(path: Path) -> None:
    gradle = path.read_text(encoding="utf-8")
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle)

    if code and name and code.group(1) == "152" and name.group(1) == "2.49":
        return
    if not code or not name or code.group(1) != "151" or name.group(1) != "2.48":
        raise SystemExit("Gradle não está na v2.48 esperada; versão não alterada.")

    gradle = re.sub(r"versionCode\s*=\s*151", "versionCode = 152", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.48"', 'versionName = "2.49"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-catalog-v249.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    validate_spell_catalog(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.49: Fome de Hadar 2014/2024 e aliases de Encontrar Familiar validados.")


if __name__ == "__main__":
    main()
