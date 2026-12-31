#!/usr/bin/env python3
"""Validate Ray of Sickness, Gentle Repose and Definhar aliases for v2.53."""
from collections import Counter
from pathlib import Path
import re
import sys

REQUIRED_ALIASES = (
    '"raiodadoenca" to "rayofsickness"',
    '"repousogentil" to "gentlerepose"',
    '"repousotranquilo" to "gentlerepose"',
    '"definhar" to "blight"',
)
REQUIRED_CANONICAL = (
    '"5e-raio-da-doenca" to ("Ray of Sickness" to "Raio da Enfermidade")',
    '"55-raio-da-doenca" to ("Ray of Sickness" to "Raio da Enfermidade")',
    '"5e-repouso-gentil" to ("Gentle Repose" to "Repouso Gentil")',
    '"55-repouso-gentil" to ("Gentle Repose" to "Repouso Gentil")',
)
REQUIRED_FIELDS = (
    'id = "5e-raio-da-doenca"',
    'id = "55-raio-da-doenca"',
    'id = "5e-repouso-gentil"',
    'id = "55-repouso-gentil"',
    'id = "5e-malogro"',
    'id = "55-malogro"',
    'englishName = "Ray of Sickness"',
    'englishName = "Gentle Repose"',
    'ritual = true',
)

def extract_record(source: str, spell_id: str) -> str:
    marker = f'id = "{spell_id}"'
    start = source.find(marker)
    if start < 0:
        raise SystemExit(f"Registro ausente: {spell_id}")
    # The next LibrarySpell terminates the record; all required fields are before it.
    end = source.find("\n        ),", start)
    if end < 0:
        raise SystemExit(f"Fim do registro não encontrado: {spell_id}")
    return source[start:end]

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
    for token in REQUIRED_ALIASES:
        if token not in aliases:
            raise SystemExit("Alias ausente: " + token)
    for token in REQUIRED_CANONICAL:
        if token not in canonical:
            raise SystemExit("Nome canônico ausente: " + token)
    for token in REQUIRED_FIELDS:
        if token not in source:
            raise SystemExit("Campo de magia ausente: " + token)

    ray14 = extract_record(source, "5e-raio-da-doenca")
    ray24 = extract_record(source, "55-raio-da-doenca")
    for token in (
        'level = 1', 'school = "Necromancia"', 'castingTime = "1 ação"',
        'range = "18 m"', 'components = "V, S"', 'duration = "Instantânea"',
        'classes = "Feiticeiro, Mago"', 'damageOrHealing = "2d8 de dano de veneno."',
        'attack = "Ataque mágico à distância"', 'englishName = "Ray of Sickness"',
    ):
        if token not in ray14 or token not in ray24:
            raise SystemExit("Campo comum de Ray of Sickness ausente: " + token)
    if 'savingThrow = "Constituição;' not in ray14 or "teste de resistência de Constituição" not in ray14:
        raise SystemExit("A regra de resistência de Ray of Sickness 2014 não foi preservada.")
    if "fica Envenenado" not in ray24 or "savingThrow =" in ray24:
        raise SystemExit("A regra de Ray of Sickness 2024 deve aplicar Envenenado no acerto sem resistência.")

    repose14 = extract_record(source, "5e-repouso-gentil")
    repose24 = extract_record(source, "55-repouso-gentil")
    common_repose = (
        'level = 2', 'school = "Necromancia"', 'castingTime = "1 ação"',
        'range = "Toque"', 'duration = "10 dias"', 'ritual = true',
        'englishName = "Gentle Repose"',
    )
    for token in common_repose:
        if token not in repose14 or token not in repose24:
            raise SystemExit("Campo comum de Gentle Repose ausente: " + token)
    if 'classes = "Clérigo, Mago"' not in repose14:
        raise SystemExit("Classes de Gentle Repose 2014 incorretas.")
    if "pitada de sal" not in repose14 or "cada olho" not in repose14:
        raise SystemExit("Componentes de Gentle Repose 2014 incorretos.")
    if 'classes = "Clérigo, Paladino, Mago"' not in repose24:
        raise SystemExit("Classes de Gentle Repose 2024 incorretas.")
    if "duas moedas de cobre, consumidas" not in repose24:
        raise SystemExit("Componentes de Gentle Repose 2024 incorretos.")

    # Definhar is an alternate display name for the existing Blight/Malogro entry,
    # not a second spell record.
    if '"5e-malogro" to ("Blight" to "Malogro")' not in canonical:
        raise SystemExit("Registro canônico 2014 de Blight/Malogro foi removido.")
    if '"55-malogro" to ("Blight" to "Malogro")' not in canonical:
        raise SystemExit("Registro canônico 2024 de Blight/Malogro foi removido.")

    blight14 = extract_record(source, "5e-malogro")
    blight24 = extract_record(source, "55-malogro")
    if "A magia não afeta mortos-vivos nem constructos" not in blight14:
        raise SystemExit("A regra de Blight 2014 sobre mortos-vivos e constructos está ausente.")
    if "faz o teste com Desvantagem" not in blight14 or "dano máximo" not in blight14:
        raise SystemExit("A regra de Blight 2014 para plantas mágicas está incompleta.")
    if "falha automaticamente" not in blight24:
        raise SystemExit("A regra de Blight 2024 para criaturas Planta está ausente.")

    alias_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+"[^"]+"', aliases, re.MULTILINE)
    duplicate_aliases = sorted(k for k, n in Counter(alias_keys).items() if n > 1)
    if duplicate_aliases:
        raise SystemExit("Aliases duplicados: " + ", ".join(duplicate_aliases))
    canonical_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+\(', canonical, re.MULTILINE)
    duplicate_canonical = sorted(k for k, n in Counter(canonical_keys).items() if n > 1)
    if duplicate_canonical:
        raise SystemExit("IDs canônicos duplicados: " + ", ".join(duplicate_canonical))

def bump_version(path: Path) -> None:
    gradle = path.read_text(encoding="utf-8")
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle)
    if code and name and code.group(1) == "156" and name.group(1) == "2.53":
        return
    if not code or not name or code.group(1) != "155" or name.group(1) != "2.52":
        raise SystemExit("Gradle não está na v2.52 esperada; versão não alterada.")
    gradle = re.sub(r"versionCode\s*=\s*155", "versionCode = 156", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.52"', 'versionName = "2.53"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")

def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-missing-entries-v253.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    validate_catalog(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.53: Ray of Sickness, Gentle Repose e Definhar validados em 5e/5.5e.")

if __name__ == "__main__":
    main()
