#!/usr/bin/env python3
"""Recognize common Portuguese spell-name variants in note spell lists."""
from __future__ import annotations

from pathlib import Path
import re
import sys


def replace_once(source: str, old: str, new: str, label: str) -> str:
    count = source.count(old)
    if count != 1:
        raise SystemExit(f"{label}: esperado exatamente 1 ponto, encontrado {count}.")
    return source.replace(old, new, 1)


def patch_note_recognition(main_path: Path) -> None:
    source = main_path.read_text(encoding="utf-8")
    aliases = (
        '    "raiodaenfermidade" to "rayofsickness",',
        '    "praga" to "blight",',
        '    "enervacao" to "enervation",',
    )
    anchor = '    "muralhadeforca" to "wallofforce"\n)'
    if all(alias in source for alias in aliases):
        pass
    else:
        if anchor not in source:
            raise SystemExit("Mapa de traduções do reconhecedor de magias não encontrado.")
        source = replace_once(
            source,
            anchor,
            '    "muralhadeforca" to "wallofforce",\n' + "\n".join(aliases) + "\n)",
            "adicionar aliases de magia",
        )
    for alias in aliases:
        if alias not in source:
            raise SystemExit(f"Alias de magia não foi aplicado: {alias}")
    main_path.write_text(source, encoding="utf-8")


def patch_spell_alias_index(spell_path: Path) -> None:
    source = spell_path.read_text(encoding="utf-8")
    old = "return (listOf(spell.name, spell.englishName.orEmpty()) + translatedAliases)"
    new = (
        "return (listOf(spell.name, spell.englishName.orEmpty(), identity, "
        "englishIdentity.orEmpty()) + translatedAliases)"
    )
    if new not in source:
        source = replace_once(source, old, new, "incluir identidade canônica no índice")
    if new not in source:
        raise SystemExit("O índice de aliases não inclui as identidades canônicas.")
    spell_path.write_text(source, encoding="utf-8")


def patch_gradle(gradle_path: Path) -> None:
    gradle = gradle_path.read_text(encoding="utf-8")
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle)
    if code and name and code.group(1) == "151" and name.group(1) == "2.48":
        return
    if not code or not name or code.group(1) != "150" or name.group(1) != "2.47":
        raise SystemExit("Gradle não está na versão 2.47 esperada; versão não alterada.")
    gradle = re.sub(r"versionCode\s*=\s*150", "versionCode = 151", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.47"', 'versionName = "2.48"', gradle, count=1)
    gradle_path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 4:
        raise SystemExit("Uso: fix-note-spell-aliases-v248.py <MainActivity.kt> <SpellLibrary.kt> <app/build.gradle.kts>")
    main_path, spell_path, gradle_path = map(Path, sys.argv[1:])
    if not all(path.is_file() for path in (main_path, spell_path, gradle_path)):
        raise SystemExit("Um dos arquivos MainActivity.kt, SpellLibrary.kt ou Gradle não foi encontrado.")
    patch_note_recognition(main_path)
    patch_spell_alias_index(spell_path)
    patch_gradle(gradle_path)
    print("EDM2.0 v2.48: aliases de Raio da Enfermidade, Praga e Enervação reconhecidos sem alterar o texto da nota.")


if __name__ == "__main__":
    main()
