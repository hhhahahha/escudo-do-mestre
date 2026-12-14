#!/usr/bin/env python3
"""Connect verified official spell packages after all legacy catalog migrations."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

# Catalog files may be sizable. The installed GZIP/JSON package must be read on IO,
# never decompressed synchronously during Compose recomposition.
imports_anchor = "import com.google.gson.reflect.TypeToken\n"
for import_line in (
    "import kotlinx.coroutines.Dispatchers\n",
    "import kotlinx.coroutines.withContext\n",
):
    if import_line not in source:
        if source.count(imports_anchor) != 1:
            raise SystemExit("Import anchor for package loading was not unique.")
        source = source.replace(imports_anchor, imports_anchor + import_line, 1)

# The library screen starts with the embedded catalog, then replaces it when a
# verified package has finished loading off the main thread.
custom_state = '    val customSpells = remember(edition) { mutableStateListOf<LibrarySpell>() }'
package_state = custom_state + '''
    var packagedCatalog by remember(edition) { mutableStateOf<List<LibrarySpell>?>(null) }
    LaunchedEffect(context, edition) {
        packagedCatalog = withContext(Dispatchers.IO) {
            OfficialSpellPackageStore.load(context, edition)
        }
    }'''
if "var packagedCatalog by remember(edition)" not in source:
    if source.count(custom_state) != 1:
        raise SystemExit("Unique custom-spell state anchor not found.")
    source = source.replace(custom_state, package_state, 1)

old_library_list = '''val allSpells = remember(edition, customSpells.toList()) {
        deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)'''
new_library_list = '''val allSpells = remember(edition, customSpells.toList(), packagedCatalog) {
        deduplicateSpellEntries((packagedCatalog ?: baseSpellCatalog(edition)) + customSpells)'''
if old_library_list in source:
    source = source.replace(old_library_list, new_library_list, 1)
elif new_library_list not in source:
    raise SystemExit("Library screen package state was not connected to allSpells.")

# The v2.24 editor optimization already calls loadSpellCollectionCatalog on
# Dispatchers.Default. Keep that background loader and make its catalog source
# package-aware instead of replacing the optimized picker state.
old_catalog_line = "deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)"
new_catalog_line = "deduplicateSpellEntries((OfficialSpellPackageStore.load(context, edition) ?: baseSpellCatalog(edition)) + customSpells)"
if new_catalog_line not in source:
    if source.count(old_catalog_line) != 1:
        raise SystemExit(
            "Expected one remaining picker catalog expression after the library screen update; "
            f"found {source.count(old_catalog_line)}."
        )
    source = source.replace(old_catalog_line, new_catalog_line, 1)

if source.count("var packagedCatalog by remember(edition)") != 1:
    raise SystemExit("Asynchronous package load in the main library screen is incomplete.")
if "packagedCatalog ?: baseSpellCatalog(edition)" not in source:
    raise SystemExit("Embedded-catalog fallback missing from main library screen.")
if new_catalog_line not in source:
    raise SystemExit("The collection picker does not read the verified official package.")
if "private data class SpellCollectionCatalogCacheEntry" not in source:
    raise SystemExit("The v2.24 spell catalog cache was not applied before package integration.")
if "spells = withContext(Dispatchers.Default)" not in source:
    raise SystemExit("The picker is not using the v2.24 background catalog loader.")
path.write_text(source, encoding="utf-8")
print("Pacotes oficiais integrados às duas telas com carregamento fora da thread principal e fallback embutido.")
