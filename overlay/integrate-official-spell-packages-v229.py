#!/usr/bin/env python3
"""Connect verified independent official spell packages after legacy catalog migrations."""
from pathlib import Path
import sys

if len(sys.argv) != 3:
    raise SystemExit("Usage: integrate-official-spell-packages-v229.py SpellLibrary.kt MainActivity.kt")

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
main_path = Path(sys.argv[2])
main_source = main_path.read_text(encoding="utf-8")

imports_anchor = "import com.google.gson.reflect.TypeToken\n"
for import_line in (
    "import kotlinx.coroutines.Dispatchers\n",
    "import kotlinx.coroutines.withContext\n",
):
    if import_line not in source:
        if source.count(imports_anchor) != 1:
            raise SystemExit("Import anchor for package loading was not unique.")
        source = source.replace(imports_anchor, imports_anchor + import_line, 1)

custom_state = '    val customSpells = remember(edition) { mutableStateListOf<LibrarySpell>() }'
package_state = custom_state + '''
    var packagedCatalog by remember(edition) { mutableStateOf<List<LibrarySpell>?>(null) }
    var catalogLoaded by remember(edition) { mutableStateOf(false) }
    LaunchedEffect(context, edition) {
        packagedCatalog = withContext(Dispatchers.IO) {
            OfficialSpellPackageStore.load(context, edition)
        }
        catalogLoaded = true
    }'''
if "var packagedCatalog by remember(edition)" not in source:
    if source.count(custom_state) != 1:
        raise SystemExit("Unique custom-spell state anchor not found.")
    source = source.replace(custom_state, package_state, 1)

old_library_list = '''val allSpells = remember(edition, customSpells.toList()) {
        deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)'''
new_library_list = '''val allSpells = remember(edition, customSpells.toList(), packagedCatalog) {
        deduplicateSpellEntries((packagedCatalog ?: emptyList()) + customSpells)'''
if old_library_list in source:
    source = source.replace(old_library_list, new_library_list, 1)
elif new_library_list not in source:
    raise SystemExit("Library screen package state was not connected to allSpells.")

old_catalog_line = "deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)"
new_catalog_line = "deduplicateSpellEntries((OfficialSpellPackageStore.load(context, edition) ?: emptyList()) + customSpells)"
if new_catalog_line not in source:
    if source.count(old_catalog_line) != 1:
        raise SystemExit(
            "Expected one remaining picker catalog expression after package integration; "
            f"found {source.count(old_catalog_line)}."
        )
    source = source.replace(old_catalog_line, new_catalog_line, 1)

# Note recognition and the note-box picker must not keep the embedded catalog alive.
loader_start = source.find("fun loadSpellCollectionCatalog(")
loader_end = source.find("/** Search-and-select dialog", loader_start)
if loader_start < 0 or loader_end < 0:
    raise SystemExit("The spell collection catalog loader could not be located.")
package_only_loader = """fun loadSpellCollectionCatalog(context: Context, edition: String): List<LibrarySpell> {
    val prefs = context.getSharedPreferences("escudo_spell_libraries", Context.MODE_PRIVATE)
    val customKey = if (edition == "5.5e") "custom_spells_55e" else "custom_spells_5e"
    val listType = object : TypeToken<List<LibrarySpell>>() {}.type
    val customSpells = runCatching {
        Gson().fromJson<List<LibrarySpell>>(prefs.getString(customKey, "[]") ?: "[]", listType)
    }.getOrNull().orEmpty().filter { it.custom }

    val installedOfficialSpells = OfficialSpellPackageStore.load(context, edition).orEmpty()
    return deduplicateSpellEntries(installedOfficialSpells + customSpells)
        .sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
}

"""
source = source[:loader_start] + package_only_loader + source[loader_end:]

if source.count("var packagedCatalog by remember(edition)") != 1:
    raise SystemExit("Asynchronous package load in the main library screen is incomplete.")
if "deduplicateSpellEntries((packagedCatalog ?: emptyList()) + customSpells)" not in source:
    raise SystemExit("The library screen is still referencing an embedded fallback catalog.")
if "OfficialSpellPackageStore.load(context, edition).orEmpty()" not in package_only_loader:
    raise SystemExit("The note-box picker does not read installed source packages.")
if "private data class SpellCollectionCatalogCacheEntry" not in source:
    raise SystemExit("The v2.24 spell catalog cache was not applied before package integration.")
if "spells = withContext(Dispatchers.Default)" not in source:
    raise SystemExit("The picker is not using the v2.24 background catalog loader.")

# Explain that the official catalog is optional and absent until a source package is installed.
empty_old = "Text(\"Nenhuma magia encontrada\", color = SpellInk, fontWeight = FontWeight.SemiBold)\n                    Text(\"Ajuste a busca ou cadastre uma magia.\", color = SpellMuted, fontSize = 11.sp)"
empty_new = "Text(\n                        if (!catalogLoaded) \"Carregando bibliotecas...\" else if (allSpells.isEmpty()) \"Biblioteca não instalada\" else \"Nenhuma magia encontrada\",\n                        color = SpellInk,\n                        fontWeight = FontWeight.SemiBold\n                    )\n                    Text(\n                        if (!catalogLoaded) \"Verificando os pacotes instalados...\"\n                        else if (allSpells.isEmpty()) \"Instale um livro ou suplemento em Configurações → Gerenciar pacotes de magias para consultar o catálogo offline.\"\n                        else \"Ajuste a busca ou cadastre uma magia.\",\n                        color = SpellMuted,\n                        fontSize = 11.sp\n                    )"
if empty_old in source:
    source = source.replace(empty_old, empty_new, 1)
elif empty_new not in source:
    raise SystemExit("The optional-library empty state could not be applied.")

footer_old = '"Catálogo inicial de referência. Use + para cadastrar magias adicionais; os registros personalizados ficam separados por edição e disponíveis offline."'
footer_new = '"Os pacotes instalados ficam disponíveis offline. Use + para cadastrar magias próprias, que permanecem separadas por edição."'
if footer_old in source:
    source = source.replace(footer_old, footer_new, 1)
elif footer_new not in source:
    raise SystemExit("The spell-library footer still describes an embedded catalog.")

# Replace the edition-wide manager with the source-by-source manager.
ui_start_marker = "@Composable\nfun OfficialSpellPackageSettingsDialog("
ui_end_marker = "@Composable\nprivate fun CircleChip"
ui_start = source.find(ui_start_marker)
ui_end = source.find(ui_end_marker, ui_start + len(ui_start_marker)) if ui_start >= 0 else -1
if ui_start < 0 or ui_end < 0:
    raise SystemExit("The existing official-package settings section could not be located.")
ui_path = Path(__file__).with_name("OfficialSpellPackageSettings.kt")
if not ui_path.is_file():
    raise SystemExit("Independent book/supplement package settings UI is missing.")
package_ui = ui_path.read_text(encoding="utf-8").strip() + "\n\n"
if "private const val OFFICIAL_PACKAGE_REMOVE_NOTICE" not in package_ui:
    package_ui = (
        'private const val OFFICIAL_PACKAGE_REMOVE_NOTICE = '
        '"Suas magias personalizadas não serão alteradas."\n\n'
        + package_ui
    )
source = source[:ui_start] + package_ui + source[ui_end:]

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
if 'Text("Gerenciar pacotes de magias")' not in main_source:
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
    main_function_end = "\n}\n\n\n@OptIn(ExperimentalFoundationApi::class)"
    position = main_source.rfind(main_function_end)
    if position < 0:
        raise SystemExit("MainActivity composable end anchor not found for package settings dialog.")
    main_source = main_source[:position] + "\n" + settings_screen_call + main_source[position:]

if "var showOfficialSpellPackagesDialog by remember" not in main_source:
    raise SystemExit("Package settings dialog state was not added.")
if 'Text("Gerenciar pacotes de magias")' not in main_source:
    raise SystemExit("Settings entry for official spell packages is missing.")
if "OfficialSpellPackageSettingsDialog(" not in main_source:
    raise SystemExit("Package manager dialog is not opened from Settings.")

main_path.write_text(main_source, encoding="utf-8")
path.write_text(source, encoding="utf-8")
print("Pacotes oficiais separados por livro/suplemento e edição foram conectados às Configurações.")
