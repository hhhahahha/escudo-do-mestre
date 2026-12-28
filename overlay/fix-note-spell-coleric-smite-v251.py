#!/usr/bin/env python3
"""Validate the 2014/2024 Wrathful Smite records and aliases for v2.51."""
from collections import Counter
from pathlib import Path
import re
import sys


REQUIRED_ALIASES = (
    '"golpecolerico" to "wrathfulsmite"',
    '"destruicaocolerica" to "wrathfulsmite"',
    '"golpetrovejante" to "thunderoussmite"',
    '"destruicaoestrondosa" to "thunderoussmite"',
)

REQUIRED_CANONICAL = (
    '"5e-golpe-colerico" to ("Wrathful Smite" to "Destruição Colérica")',
    '"55-golpe-colerico" to ("Wrathful Smite" to "Destruição Colérica")',
)

REQUIRED_2024_FIELDS = (
    'id = "55-golpe-colerico"',
    'name = "Destruição Colérica"',
    'level = 1',
    'school = "Necromancia"',
    'castingTime = "Ação Bônus, imediatamente após acertar uma criatura com uma arma corpo a corpo ou um Ataque Desarmado"',
    'range = "Pessoal"',
    'components = "V"',
    'duration = "1 minuto"',
    'classes = "Paladino"',
    'source = "Player\\'s Handbook (2024), p. 343"',
    'damageOrHealing = "1d6 de dano necrótico adicional."',
    'savingThrow = "Sabedoria; falha: o alvo fica Amedrontado."',
    'higherLevels = "O dano necrótico aumenta em 1d6 por nível do espaço acima do 1º."',
    'englishName = "Wrathful Smite"',
)


def validate_catalog(path: Path) -> None:
    source = path.read_text(encoding="utf-8")
    alias_start = source.find("private val spellIdentityAliases = mapOf(")
    alias_end = source.find("\n)\n\nprivate fun spellIdentityKey", alias_start)
    canonical_start = source.find("private val canonicalPtBrSpellNames")
    canonical_end = source.find("\n)\n\nprivate val explicitRitualSpellIds", canonical_start)
    if min(alias_start, alias_end, canonical_start, canonical_end) < 0:
        raise SystemExit("Mapas de identidade de magias não encontrados.")

    aliases = source[alias_start:alias_end]
    canonical = source[canonical_start:canonical_end]

    missing = [token for token in REQUIRED_ALIASES if token not in aliases]
    if missing:
        raise SystemExit("Aliases de Golpe Colérico/Trovejante ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_CANONICAL if token not in canonical]
    if missing:
        raise SystemExit("Nomes canônicos de Wrathful Smite ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_2024_FIELDS if token not in source]
    if missing:
        raise SystemExit("Ficha 2024 de Golpe Colérico incompleta: " + ", ".join(missing))

    old_id = source.find('p(\n            "5e-golpe-colerico"')
    if old_id < 0:
        raise SystemExit("Ficha original 2014 de Wrathful Smite não foi preservada.")
    old_record = source[old_id:source.find("\n        ),", old_id) + len("\n        ),")]
    for token in (
        '"Destruição Colérica", 1, "Evocação"',
        '"Concentração, até 1 minuto"',
        'damage = "1d6 de dano psíquico adicional"',
        'save = "Sabedoria; falha: o alvo fica Amedrontado"',
    ):
        if token not in old_record:
            raise SystemExit("Regras 2014 de Golpe Colérico foram alteradas ou incompletas: " + token)

    ids = (
        "55-bencao",
        "55-comando",
        "55-curar-ferimentos",
        "55-favor-divino",
        "55-escudo-fe",
        "55-golpe-colerico",
        "55-golpe-trovejante",
        "55-perdicao",
        "55-marca-do-cacador",
    )
    missing_ids = [spell_id for spell_id in ids if f'"{spell_id}"' not in source]
    if missing_ids:
        raise SystemExit("Outras magias da nota do Paladino não encontradas: " + ", ".join(missing_ids))

    alias_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+"[^"]+"', aliases, re.MULTILINE)
    duplicate_aliases = sorted(key for key, count in Counter(alias_keys).items() if count > 1)
    if duplicate_aliases:
        raise SystemExit("Chaves de alias duplicadas: " + ", ".join(duplicate_aliases))

    canonical_keys = [
        match.group(1)
        for match in re.finditer(r'^\s*"([^"]+)"\s+to\s+\(', canonical, re.MULTILINE)
    ]
    duplicate_canonical = sorted(key for key, count in Counter(canonical_keys).items() if count > 1)
    if duplicate_canonical:
        raise SystemExit("IDs duplicados no mapa canônico: " + ", ".join(duplicate_canonical))


def bump_version(path: Path) -> None:
    gradle = path.read_text(encoding="utf-8")
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle)
    if code and name and code.group(1) == "154" and name.group(1) == "2.51":
        return
    if not code or not name or code.group(1) != "153" or name.group(1) != "2.50":
        raise SystemExit("Gradle não está na v2.50 esperada; versão não alterada.")
    gradle = re.sub(r"versionCode\s*=\s*153", "versionCode = 154", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.50"', 'versionName = "2.51"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-coleric-smite-v251.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    validate_catalog(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.51: Golpe Colérico 2014/2024 e equivalências validadas.")


if __name__ == "__main__":
    main()
