#!/usr/bin/env python3
"""Apply official package selection after legacy spell-library migrations."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

old = "deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)"
new = "deduplicateSpellEntries((OfficialSpellPackageStore.load(context, edition) ?: baseSpellCatalog(edition)) + customSpells)"

if source.count(new) == 2:
    print("Leitura dos pacotes oficiais já integrada ao catálogo.")
    raise SystemExit(0)

count = source.count(old)
if count != 2:
    raise SystemExit(
        "Esperadas duas ligações do catálogo oficial à biblioteca personalizada; "
        f"encontradas {count}. O overlay não foi alterado."
    )

source = source.replace(old, new)
if source.count(new) != 2 or old in source:
    raise SystemExit("Falha ao integrar pacote oficial às duas leituras de catálogo.")
path.write_text(source, encoding="utf-8")
print("Catálogo oficial em pacote conectado à Biblioteca e ao seletor de coleção.")
