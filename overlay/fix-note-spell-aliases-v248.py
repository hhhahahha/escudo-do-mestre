#!/usr/bin/env python3
"""Make alternate Portuguese spell names exact note-recognition aliases."""
from pathlib import Path
import re
import sys


REQUIRED_ALIASES = (
    '"praga" to "blight"',
    '"raiodaenfermidade" to "rayofsickness"',
    '"enervacao" to "enervation"',
)

OLD_INDEX_RETURN = "return (listOf(spell.name, spell.englishName.orEmpty()) + translatedAliases)"
NEW_INDEX_RETURN = (
    "return (listOf(spell.name, spell.englishName.orEmpty(), identity, "
    "englishIdentity.orEmpty()) + translatedAliases)"
)


def patch_spell_index(path: Path) -> None:
    source = path.read_text(encoding="utf-8")
    missing = [alias for alias in REQUIRED_ALIASES if alias not in source]
    if missing:
        raise SystemExit("Aliases de magias ausentes do catálogo: " + ", ".join(missing))
    if NEW_INDEX_RETURN not in source:
        if source.count(OLD_INDEX_RETURN) != 1:
            raise SystemExit("Retorno do índice de aliases de magias não encontrado de forma única.")
        source = source.replace(OLD_INDEX_RETURN, NEW_INDEX_RETURN, 1)
    if NEW_INDEX_RETURN not in source:
        raise SystemExit("O índice de reconhecimento ainda não publica as identidades canônicas.")
    path.write_text(source, encoding="utf-8")


def bump_version(path: Path) -> None:
    gradle = path.read_text(encoding="utf-8")
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle)
    if code and name and code.group(1) == "151" and name.group(1) == "2.48":
        return
    if not code or not name or code.group(1) != "150" or name.group(1) != "2.47":
        raise SystemExit("Gradle não está na v2.47 esperada; versão não alterada.")
    gradle = re.sub(r"versionCode\s*=\s*150", "versionCode = 151", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.47"', 'versionName = "2.48"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-aliases-v248.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    patch_spell_index(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.48: Raio da Enfermidade, Praga e Enervação agora são reconhecidas como magias exatas.")


if __name__ == "__main__":
    main()
