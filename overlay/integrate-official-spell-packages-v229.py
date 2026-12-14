#!/usr/bin/env python3
"""Connect verified official spell packages after all legacy catalog migrations."""
from pathlib import Path
import sys

if len(sys.argv) != 3:
    raise SystemExit("Usage: integrate-official-spell-packages-v229.py SpellLibrary.kt MainActivity.kt")

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
main_path = Path(sys.argv[2])
main_source = main_path.read_text(encoding="utf-8")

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

# Expose package management from the app's existing Settings dialog, not the spell catalog.
settings_state = '    var showSettingsDialog by remember { mutableStateOf(false) }'
settings_state_new = settings_state + '\n    var showOfficialSpellPackagesDialog by remember { mutableStateOf(false) }'
if "var showOfficialSpellPackagesDialog by remember" not in main_source:
    if main_source.count(settings_state) != 1:
        raise SystemExit("Unique Settings dialog state anchor not found in MainActivity.kt.")
    main_source = main_source.replace(settings_state, settings_state_new, 1)

account_section = '                    Text("Conta e sincronização", color = Accent, fontWeight = FontWeight.SemiBold)'
settings_entry = """                    OutlinedButton(
                        onClick = {
                            showSettingsDialog = false
                            showOfficialSpellPackagesDialog = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Gerenciar pacotes de magias")
                    }
                    HorizontalDivider(color = Accent.copy(alpha = 0.20f))
""" + account_section
if "Text(\"Gerenciar pacotes de magias\")" not in main_source:
    if main_source.count(account_section) != 1:
        raise SystemExit("Unique Settings account section anchor not found in MainActivity.kt.")
    main_source = main_source.replace(account_section, settings_entry, 1)

settings_screen_call = """    if (showOfficialSpellPackagesDialog) {
        OfficialSpellPackageSettingsDialog(
            onDismiss = { showOfficialSpellPackagesDialog = false }
        )
    }
"""
if "OfficialSpellPackageSettingsDialog(" not in main_source:
    main_function_end = "\\n}\\n\\n\\n@OptIn(ExperimentalFoundationApi::class)"
    marker = main_function_end.replace("\\\\n", "\\n")
    position = main_source.rfind(marker)
    if position < 0:
        raise SystemExit("MainActivity composable end anchor not found for package settings dialog.")
    main_source = main_source[:position] + "\\n" + settings_screen_call + main_source[position:]

if "var showOfficialSpellPackagesDialog by remember" not in main_source:
    raise SystemExit("Package settings dialog state was not added.")
if 'Text("Gerenciar pacotes de magias")' not in main_source:
    raise SystemExit("Settings entry for official spell packages is missing.")
if "OfficialSpellPackageSettingsDialog(" not in main_source:
    raise SystemExit("Package manager dialog is not opened from Settings.")
main_path.write_text(main_source, encoding="utf-8")

path.write_text(source, encoding="utf-8")
print("Pacotes oficiais conectados à Biblioteca e o gerenciador foi movido para Configurações.")
