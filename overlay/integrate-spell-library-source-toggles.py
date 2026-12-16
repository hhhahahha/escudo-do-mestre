#!/usr/bin/env python3
"""Integrate per-source switches into the embedded spell catalog."""
from pathlib import Path
import sys

if len(sys.argv) != 3:
    raise SystemExit("Usage: integrate-spell-library-source-toggles.py SpellLibrary.kt MainActivity.kt")

spell_path = Path(sys.argv[1])
source = spell_path.read_text(encoding="utf-8")
main_path = Path(sys.argv[2])
main_source = main_path.read_text(encoding="utf-8")

old_cache = """private data class SpellCollectionCatalogCacheEntry(
    val customJson: String,
    val spells: List<LibrarySpell>
)"""
new_cache = """private data class SpellCollectionCatalogCacheEntry(
    val customJson: String,
    val disabledSourcesKey: String,
    val spells: List<LibrarySpell>
)"""
if old_cache in source:
    source = source.replace(old_cache, new_cache, 1)
elif "val disabledSourcesKey: String" not in source:
    raise SystemExit("Spell collection cache entry not found.")

old_signature = "fun loadSpellCollectionCatalog(context: Context, edition: String): List<LibrarySpell> {"
new_signature = """fun loadSpellCollectionCatalog(
    context: Context,
    edition: String,
    disabledSources: Set<String> = readDisabledSpellSources(context, edition)
): List<LibrarySpell> {"""
if old_signature in source:
    source = source.replace(old_signature, new_signature, 1)
elif "disabledSources: Set<String> = readDisabledSpellSources(context, edition)" not in source:
    raise SystemExit("Spell collection loader signature not found.")

custom_json_line = '    val customJson = prefs.getString(customKey, "[]") ?: "[]"'
if custom_json_line not in source:
    raise SystemExit("Custom catalog JSON line not found.")
if "val disabledSourcesKey = Gson().toJson(disabledSources.sorted())" not in source:
    source = source.replace(
        custom_json_line,
        custom_json_line + '\n    val disabledSourcesKey = Gson().toJson(disabledSources.sorted())',
        1
    )

old_cache_check = "spellCollectionCatalogCache[edition]?.takeIf { it.customJson == customJson }?.spells"
new_cache_check = "spellCollectionCatalogCache[edition]?.takeIf { it.customJson == customJson && it.disabledSourcesKey == disabledSourcesKey }?.spells"
if old_cache_check in source:
    source = source.replace(old_cache_check, new_cache_check, 1)
elif new_cache_check not in source:
    raise SystemExit("Source-aware cache check not found.")

new_loaded = """val enabledBaseSpells = baseSpellCatalog(edition).filter { isSpellSourceEnabled(it, disabledSources) }
                val loaded = deduplicateSpellEntries(enabledBaseSpells + customSpells)"""
old_loaded_variants = (
    "val loaded = deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)",
)
if new_loaded not in source:
    replaced = False
    for old_loaded in old_loaded_variants:
        if old_loaded in source:
            source = source.replace(old_loaded, new_loaded, 1)
            replaced = True
            break
    if not replaced:
        raise SystemExit("Embedded collection catalog expression not found.")

old_cache_write = "SpellCollectionCatalogCacheEntry(customJson, loaded)"
new_cache_write = "SpellCollectionCatalogCacheEntry(customJson, disabledSourcesKey, loaded)"
if old_cache_write in source:
    source = source.replace(old_cache_write, new_cache_write, 1)
elif new_cache_write not in source:
    raise SystemExit("Source-aware cache write not found.")

picker_start = source.find("fun SpellCollectionPickerDialog(")
if picker_start < 0:
    raise SystemExit("SpellCollectionPickerDialog not found.")
picker_edition = '    var edition by remember { mutableStateOf(if (initialEdition == "5e") "5e" else "5.5e") }'
edition_position = source.find(picker_edition, picker_start)
if edition_position < 0:
    raise SystemExit("Picker edition state not found.")
picker_search_anchor = '    var search by remember(edition) { mutableStateOf("") }'
search_position = source.find(picker_search_anchor, edition_position)
if search_position < 0:
    raise SystemExit("Picker search state not found.")
picker_state = source[edition_position:search_position]
if "val disabledSources = rememberDisabledSpellSources(context, edition)" not in picker_state:
    source = source[:edition_position] + picker_edition + '\n    val disabledSources = rememberDisabledSpellSources(context, edition)' + source[edition_position + len(picker_edition):]

old_picker_effects = (
    """    LaunchedEffect(context, edition, disabledSources) {
        val appContext = context.applicationContext
        spells = withContext(Dispatchers.Default) { loadSpellCollectionCatalog(appContext, edition) }
    }""",
    """    LaunchedEffect(context, edition) {
        val appContext = context.applicationContext
        spells = withContext(Dispatchers.Default) { loadSpellCollectionCatalog(appContext, edition) }
    }""",
)
new_picker_effect = """    LaunchedEffect(context, edition, disabledSources) {
        val appContext = context.applicationContext
        spells = withContext(Dispatchers.Default) {
            loadSpellCollectionCatalog(appContext, edition, disabledSources)
        }
    }"""
if new_picker_effect not in source:
    for old_effect in old_picker_effects:
        if old_effect in source:
            source = source.replace(old_effect, new_picker_effect, 1)
            break
    if new_picker_effect not in source:
        raise SystemExit("Picker reload effect not found.")

if "fun SpellLibrarySourceSettingsDialog(" not in source:
    raise SystemExit("Source settings UI missing.")

settings_state = "    var showSettingsDialog by remember { mutableStateOf(false) }"
settings_state_new = settings_state + "\n    var showSpellLibrarySourcesDialog by remember { mutableStateOf(false) }"
if "var showSpellLibrarySourcesDialog by remember" not in main_source:
    if main_source.count(settings_state) != 1:
        raise SystemExit("Unique Settings dialog state not found.")
    main_source = main_source.replace(settings_state, settings_state_new, 1)

account_section = '                    Text("Conta e sincronização", color = Accent, fontWeight = FontWeight.SemiBold)'
settings_entry = """                    OutlinedButton(
                        onClick = {
                            showSettingsDialog = false
                            showSpellLibrarySourcesDialog = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Bibliotecas de magia")
                    }
                    HorizontalDivider(color = Accent.copy(alpha = 0.20f))
""" + account_section
if 'Text("Bibliotecas de magia")' not in main_source:
    if main_source.count(account_section) != 1:
        raise SystemExit("Unique Settings account section not found.")
    main_source = main_source.replace(account_section, settings_entry, 1)

dialog_call = """    if (showSpellLibrarySourcesDialog) {
        SpellLibrarySourceSettingsDialog(
            onDismiss = { showSpellLibrarySourcesDialog = false }
        )
    }
"""
if "SpellLibrarySourceSettingsDialog(" not in main_source:
    main_end = "\n}\n\n\n@OptIn(ExperimentalFoundationApi::class)"
    position = main_source.rfind(main_end)
    if position < 0:
        raise SystemExit("MainActivity composable end not found.")
    main_source = main_source[:position] + "\n" + dialog_call + main_source[position:]

for required in (
    "var showSpellLibrarySourcesDialog by remember",
    'Text("Bibliotecas de magia")',
    "SpellLibrarySourceSettingsDialog(",
):
    if required not in main_source:
        raise SystemExit("Settings integration incomplete: " + required)

spell_path.write_text(source, encoding="utf-8")
main_path.write_text(main_source, encoding="utf-8")
print("Individual spell source toggles integrated.")
