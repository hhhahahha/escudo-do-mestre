#!/usr/bin/env python3
"""Validate Thorn Whip and cross-edition cantrip aliases for EDM2.0 v2.50."""
from collections import Counter
from pathlib import Path
import re
import sys


REQUIRED_ALIASES = (
    '"chicotedeespinhos" to "thornwhip"',
    '"rajadamistica" to "eldritchblast"',
    '"raiomistico" to "eldritchblast"',
    '"globosdeluz" to "dancinglights"',
    '"luzesdancantes" to "dancinglights"',
    '"produzirchamas" to "produceflame"',
    '"criarchamas" to "produceflame"',
    '"consertar" to "mending"',
    '"reparar" to "mending"',
    '"ataquecerteiro" to "truestrike"',
    '"golpecerteiro" to "truestrike"',
    '"jatovenenoso" to "poisonspray"',
    '"rajadadeveneno" to "poisonspray"',
    '"artedruidica" to "druidcraft"',
    '"druidismo" to "druidcraft"',
    '"vinculotelepatico" to "telepathicbond"',
    '"vinculotelepaticoderary" to "telepathicbond"',
)

REQUIRED_CANONICAL = (
    '"5e-chicote-de-espinhos" to ("Thorn Whip" to "Chicote de Espinhos")',
    '"55-chicote-de-espinhos" to ("Thorn Whip" to "Chicote de Espinhos")',
    '"5e-rajada-mistica" to ("Eldritch Blast" to "Rajada Mística")',
    '"55-rajada-mistica" to ("Eldritch Blast" to "Raio Místico")',
    '"55-luzes-dancantes" to ("Dancing Lights" to "Luzes Dançantes")',
    '"5e-produzir-chamas" to ("Produce Flame" to "Criar Chamas")',
    '"55-produzir-chamas" to ("Produce Flame" to "Criar Chamas")',
    '"5e-consertar" to ("Mending" to "Consertar")',
    '"55-consertar" to ("Mending" to "Reparar")',
    '"5e-ataque-certeiro" to ("True Strike" to "Ataque Certeiro")',
    '"5e-jato-venenoso" to ("Poison Spray" to "Rajada de Veneno")',
    '"55-jato-venenoso" to ("Poison Spray" to "Rajada de Veneno")',
    '"55-druidismo" to ("Druidcraft" to "Druidismo")',
)

REQUIRED_SPELL_FIELDS = (
    'id = "5e-chicote-de-espinhos"',
    'id = "55-chicote-de-espinhos"',
    'level = 0',
    'school = "Transmutação"',
    'castingTime = "1 ação"',
    'range = "9 m"',
    'duration = "Instantânea"',
    'damageOrHealing = "1d6 de dano perfurante;',
    'attack = "Ataque mágico corpo a corpo"',
    'englishName = "Thorn Whip"',
)


def deduplicate_alias_map(path: Path) -> None:
    """Remove repeated legacy aliases only when every copy has the same identity."""
    source = path.read_text(encoding="utf-8")
    start = source.find("private val spellIdentityAliases = mapOf(")
    end = source.find("\n)\n\nprivate fun spellIdentityKey", start)
    if start < 0 or end < 0:
        raise SystemExit("Mapa de aliases de identidade não encontrado.")

    block = source[start:end]
    seen = {}
    cleaned = []
    pattern = re.compile(r'^(\\s*)"([^"]+)"\\s+to\\s+"([^"]+)"(,?)    source = path.read_text(encoding="utf-8")
    alias_start = source.find("private val spellIdentityAliases = mapOf(")
    alias_end = source.find("\n)\n\nprivate fun spellIdentityKey", alias_start)
    canonical_start = source.find("private val canonicalPtBrSpellNames")
    canonical_end = source.find("\n)\n\nprivate val explicitRitualSpellIds", canonical_start)
    if min(alias_start, alias_end, canonical_start, canonical_end) < 0:
        raise SystemExit("Mapas de identidade PT-BR não encontrados.")

    aliases = source[alias_start:alias_end]
    canonical = source[canonical_start:canonical_end]

    missing = [token for token in REQUIRED_ALIASES if token not in aliases]
    if missing:
        raise SystemExit("Aliases de truques ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_CANONICAL if token not in canonical]
    if missing:
        raise SystemExit("Identidades canônicas de truques ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_SPELL_FIELDS if token not in source]
    if missing:
        raise SystemExit("Ficha de Chicote de Espinhos incompleta: " + ", ".join(missing))

    five_e = source.find('"5e-chicote-de-espinhos"')
    five_five = source.find('"55-chicote-de-espinhos"')
    if five_e < 0 or five_five < 0 or five_e == five_five:
        raise SystemExit("As fichas 2014 e 2024 de Chicote de Espinhos não estão separadas.")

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

    if code and name and code.group(1) == "153" and name.group(1) == "2.50":
        return
    if not code or not name or code.group(1) != "152" or name.group(1) != "2.49":
        raise SystemExit("Gradle não está na v2.49 esperada; versão não alterada.")

    gradle = re.sub(r"versionCode\s*=\s*152", "versionCode = 153", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.49"', 'versionName = "2.50"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-aliases-v250.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    deduplicate_alias_map(spell_path)
    validate_catalog(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.50: Chicote de Espinhos e aliases alternativos dos truques validados.")


if __name__ == "__main__":
    main()
)
    for line in block.splitlines():
        match = pattern.match(line)
        if match is None:
            cleaned.append(line)
            continue
        indent, alias, identity, comma = match.groups()
        previous = seen.get(alias)
        if previous is not None:
            if previous != identity:
                raise SystemExit(
                    f"Alias legado conflitante: {alias} aponta para {previous} e {identity}."
                )
            continue
        seen[alias] = identity
        cleaned.append(line)

    updated_block = "\n".join(cleaned)
    source = source[:start] + updated_block + source[end:]
    path.write_text(source, encoding="utf-8")


def validate_catalog(path: Path) -> None:
    source = path.read_text(encoding="utf-8")
    alias_start = source.find("private val spellIdentityAliases = mapOf(")
    alias_end = source.find("\n)\n\nprivate fun spellIdentityKey", alias_start)
    canonical_start = source.find("private val canonicalPtBrSpellNames")
    canonical_end = source.find("\n)\n\nprivate val explicitRitualSpellIds", canonical_start)
    if min(alias_start, alias_end, canonical_start, canonical_end) < 0:
        raise SystemExit("Mapas de identidade PT-BR não encontrados.")

    aliases = source[alias_start:alias_end]
    canonical = source[canonical_start:canonical_end]

    missing = [token for token in REQUIRED_ALIASES if token not in aliases]
    if missing:
        raise SystemExit("Aliases de truques ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_CANONICAL if token not in canonical]
    if missing:
        raise SystemExit("Identidades canônicas de truques ausentes: " + ", ".join(missing))

    missing = [token for token in REQUIRED_SPELL_FIELDS if token not in source]
    if missing:
        raise SystemExit("Ficha de Chicote de Espinhos incompleta: " + ", ".join(missing))

    five_e = source.find('"5e-chicote-de-espinhos"')
    five_five = source.find('"55-chicote-de-espinhos"')
    if five_e < 0 or five_five < 0 or five_e == five_five:
        raise SystemExit("As fichas 2014 e 2024 de Chicote de Espinhos não estão separadas.")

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

    if code and name and code.group(1) == "153" and name.group(1) == "2.50":
        return
    if not code or not name or code.group(1) != "152" or name.group(1) != "2.49":
        raise SystemExit("Gradle não está na v2.49 esperada; versão não alterada.")

    gradle = re.sub(r"versionCode\s*=\s*152", "versionCode = 153", gradle, count=1)
    gradle = re.sub(r'versionName\s*=\s*"2\.49"', 'versionName = "2.50"', gradle, count=1)
    path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: fix-note-spell-aliases-v250.py <SpellLibrary.kt> <app/build.gradle.kts>")
    spell_path, gradle_path = map(Path, sys.argv[1:])
    if not spell_path.is_file() or not gradle_path.is_file():
        raise SystemExit("SpellLibrary.kt ou app/build.gradle.kts não encontrado.")
    validate_catalog(spell_path)
    bump_version(gradle_path)
    print("EDM2.0 v2.50: Chicote de Espinhos e aliases alternativos dos truques validados.")


if __name__ == "__main__":
    main()
