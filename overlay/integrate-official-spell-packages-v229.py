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

# The note-box picker also loads its selected edition asynchronously. Its sync
# catalog loader is called only inside Dispatchers.IO.
old_picker = '    val spells = remember(context, edition) { loadSpellCollectionCatalog(context, edition) }'
new_picker = '''    var spells by remember(context, edition) { mutableStateOf<List<LibrarySpell>>(emptyList()) }
    var catalogLoading by remember(context, edition) { mutableStateOf(true) }
    LaunchedEffect(context, edition) {
        catalogLoading = true
        try {
            spells = withContext(Dispatchers.IO) {
                loadSpellCollectionCatalog(context, edition)
            }
        } finally {
            catalogLoading = false
        }
    }'''
if old_picker in source:
    source = source.replace(old_picker, new_picker, 1)
elif new_picker not in source:
    raise SystemExit("Unique picker catalog state anchor not found.")

picker_start = source.find("fun SpellCollectionPickerDialog(")
empty_index = source.find("if (filteredSpells.isEmpty()) {", picker_start)
loading_block = '''if (catalogLoading) {
                    Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                        Text("Carregando biblioteca...", color = SpellMuted, fontSize = 12.sp)
                    }
                } else if (filteredSpells.isEmpty()) {'''
if picker_start < 0 or empty_index < 0:
    raise SystemExit("Picker empty-state block not found.")
if source[empty_index:empty_index + len(loading_block)] != loading_block:
    source = source[:empty_index] + loading_block + source[empty_index + len("if (filteredSpells.isEmpty()) {"):]

# The picker loader runs on Dispatchers.IO and may synchronously read the local package.
old_catalog_line = "deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)"
new_catalog_line = "deduplicateSpellEntries((OfficialSpellPackageStore.load(context, edition) ?: baseSpellCatalog(edition)) + customSpells)"
if new_catalog_line not in source:
    if source.count(old_catalog_line) != 1:
        raise SystemExit(
            "Expected one remaining synchronous picker catalog expression; "
            f"found {source.count(old_catalog_line)}."
        )
    source = source.replace(old_catalog_line, new_catalog_line, 1)

if source.count("var packagedCatalog by remember(edition)") != 1:
    raise SystemExit("Asynchronous package load in the main library screen is incomplete.")
if "packagedCatalog ?: baseSpellCatalog(edition)" not in source:
    raise SystemExit("Embedded-catalog fallback missing from main library screen.")
if "withContext(Dispatchers.IO) {\n                loadSpellCollectionCatalog(context, edition)" not in source:
    raise SystemExit("Picker still loads the official catalog synchronously.")
if "if (catalogLoading)" not in source:
    raise SystemExit("Picker loading state is missing.")
path.write_text(source, encoding="utf-8")
print("Pacotes oficiais integrados às duas telas com carregamento fora da thread principal e fallback embutido.")
