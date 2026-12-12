#!/usr/bin/env bash
set -euo pipefail
PROJECT_DIR="$1"
OVERLAY_DIR="$GITHUB_WORKSPACE/overlay"
MAIN="$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/MainActivity.kt"
SPELLS="$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/SpellLibrary.kt"
GRADLE="$PROJECT_DIR/app/build.gradle.kts"
NOTES="$PROJECT_DIR/EDM2.0_RELEASE_NOTES.txt"

if ! grep -Fq 'var spellLibraryEdition by remember' "$MAIN"; then
  patch --batch --forward -d "$PROJECT_DIR" -p1 < "$OVERLAY_DIR/spell-libraries.patch" || echo "::warning::Patch de interface parcialmente aplicado; as verificações seguintes confirmarão os componentes obrigatórios."
fi
mkdir -p "$(dirname "$SPELLS")"
# Sempre substituir pela versão atual para incorporar os campos mecânicos.
cp "$OVERLAY_DIR/SpellLibrary.kt" "$SPELLS"

# Enquanto uma biblioteca estiver aberta, gestos laterais não navegam para outras abas.
python3 - "$MAIN" <<'PYFIX'
from pathlib import Path
import sys
path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
old_key = ".pointerInput(drawerState, showDiceDrawer) {"
new_key = ".pointerInput(drawerState, showDiceDrawer, spellLibraryEdition) {"
if old_key in source:
    source = source.replace(old_key, new_key, 1)
elif new_key not in source:
    raise SystemExit("Gesto global da tela principal não encontrado.")
old_guard = "if (drawerState.isClosed && !showDiceDrawer) {"
new_guard = "if (spellLibraryEdition == null && drawerState.isClosed && !showDiceDrawer) {"
if old_guard in source:
    source = source.replace(old_guard, new_guard, 1)
elif new_guard not in source:
    raise SystemExit("Condição do gesto global não encontrada.")
path.write_text(source, encoding="utf-8")
PYFIX
python3 - "$MAIN" "$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/NoteWidgetConfigureActivity.kt" "$PROJECT_DIR/android.yml" <<'PYPRUNE'
from pathlib import Path
import sys

main_path, config_path, stale_workflow_path = map(Path, sys.argv[1:])
source = main_path.read_text(encoding="utf-8")

def remove_between(text, start_marker, end_marker, label):
    count = text.count(start_marker)
    if count == 0:
        return text, False
    if count != 1:
        raise SystemExit(f"{label}: marcador inicial ambíguo ({count}).")
    start = text.index(start_marker)
    end = text.find(end_marker, start)
    if end < 0:
        raise SystemExit(f"{label}: marcador final não encontrado.")
    return text[:start] + text[end:], True

source, removed_dice_helper = remove_between(
    source,
    "private fun appendDiceTerm(current: String, sides: Int): String {",
    "/** Returns the full dice expression under a tapped character",
    "appendDiceTerm"
)
source, removed_legacy_textures = remove_between(
    source,
    "/** Fine grain and irregular dark/light stains, inspired by the distressed-paper reference. */",
    "@Composable\nprivate fun PaperTextureSample(",
    "texturas antigas"
)

for import_line in (
    "import androidx.compose.ui.graphics.StrokeCap\n",
    "import androidx.compose.ui.graphics.drawscope.rotate\n",
):
    if source.count(import_line) > 1:
        raise SystemExit(f"Import duplicado inesperado: {import_line.strip()}")
    source = source.replace(import_line, "")
main_path.write_text(source, encoding="utf-8")

config = config_path.read_text(encoding="utf-8")
unused_gravity = "import android.view.Gravity\n"
if config.count(unused_gravity) > 1:
    raise SystemExit("Import Gravity duplicado na tela de configuração do widget.")
config_path.write_text(config.replace(unused_gravity, ""), encoding="utf-8")

removed_stale_workflow = stale_workflow_path.exists()
if removed_stale_workflow:
    stale_workflow_path.unlink()

print(
    "Limpeza do código: "
    f"appendDiceTerm={removed_dice_helper}; "
    f"texturas antigas={removed_legacy_textures}; "
    f"android.yml obsoleto={removed_stale_workflow}"
)
PYPRUNE

# Remover apenas IDs sem consumidores; os elementos visuais permanecem.
python3 - "$PROJECT_DIR/app/src/main/res/layout/widget_note.xml" <<'PYWIDGETIDS'
from pathlib import Path
import sys
import xml.etree.ElementTree as ET

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
unused_ids = (
    '    android:id="@+id/widget_note_root"\n',
    '        android:id="@+id/widget_note_separator"\n',
)
for line in unused_ids:
    count = source.count(line)
    if count != 1:
        raise SystemExit(f"ID redundante do widget não encontrado de forma única: {line.strip()} ({count})")
    source = source.replace(line, "", 1)

ET.fromstring(source)
path.write_text(source, encoding="utf-8")
print("Limpeza de recursos: removidos os IDs não referenciados widget_note_root e widget_note_separator; estrutura visual mantida.")
PYWIDGETIDS

python3 - "$MAIN" <<'PYNOTESPELL'
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
if "private fun formatCollectedSpellText(" in source:
    print("Coleção de magias nas caixinhas já aplicada.")
    raise SystemExit(0)

old_box = """data class NoteBox(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "Nova caixa",
    val text: String = "",
    val image: String = ""
)"""
new_box = """data class NoteBox(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "Nova caixa",
    val text: String = "",
    val image: String = "",
    // A collected spell is a snapshot, so later library edits do not silently change this note.
    val collectedSpell: LibrarySpell? = null,
    val collectedSpellEdition: String = ""
)"""
if source.count(old_box) != 1:
    raise SystemExit("Modelo NoteBox não encontrado de forma única.")
source = source.replace(old_box, new_box, 1)

format_helper = """
private fun formatCollectedSpellText(spell: LibrarySpell, edition: String): String = buildList<String> {
    add("D&D " + edition + " • " + (if (spell.level == 0) "Truque" else spell.level.toString() + "º círculo") + " • " + spell.school)
    spell.englishName?.takeIf { it.isNotBlank() && !it.equals(spell.name, true) }?.let { add("Nome original: " + it) }
    add("Fonte: " + spell.source)
    add("Tempo de conjuração: " + spell.castingTime)
    if (spell.ritual) add("Ritual: Sim")
    add("Alcance: " + spell.range)
    add("Componentes: " + spell.components)
    add("Duração: " + spell.duration)
    add("Classes: " + spell.classes)
    spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { add("Área: " + it) }
    spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { add("Dano / cura: " + it) }
    spell.attack?.takeIf { it.isNotBlank() }?.let { add("Ataque: " + it) }
    spell.savingThrow?.takeIf { it.isNotBlank() }?.let { add("Teste de resistência: " + it) }
    add("Descrição\\n" + spell.description)
    spell.mechanics?.takeIf { it.isNotBlank() }?.let { add("Efeitos e regras\\n" + it) }
    spell.statBlock?.takeIf { it.isNotBlank() }?.let { add("Bloco de estatísticas\\n" + it) }
    spell.higherLevels?.takeIf { it.isNotBlank() }?.let { add("Em níveis superiores\\n" + it) }
}.joinToString("\\n\\n")

private fun NoteBox.withCollectedSpell(spell: LibrarySpell, edition: String): NoteBox = copy(
    title = spell.name,
    text = formatCollectedSpellText(spell, edition),
    collectedSpell = spell,
    collectedSpellEdition = edition
)

"""
page_anchor = "data class NotePage(\n"
if source.count(page_anchor) != 1:
    raise SystemExit("Ponto de inserção do formatador da magia não encontrado.")
source = source.replace(page_anchor, format_helper + page_anchor, 1)

state_anchor = '    var boxDialogTarget by remember(note.id) { mutableStateOf<Pair<Int, String>?>(null) }\n'
if source.count(state_anchor) != 1:
    raise SystemExit("Estado de edição das caixinhas não encontrado.")
source = source.replace(state_anchor, state_anchor +
'''    var showSpellCollectionPicker by remember(note.id) { mutableStateOf(false) }
    var pendingSpellCollection by remember(note.id) { mutableStateOf<Pair<LibrarySpell, String>?>(null) }
''', 1)

button_anchor = '''                        TextButton(onClick = { boxDialogTarget = null }) { Text("Concluir", color = Accent, fontWeight = FontWeight.SemiBold) }
                    }
                    HorizontalDivider(color = Accent.copy(alpha = 0.25f))
                    BasicTextField(
                        value = dialogBox.text,'''
button_replacement = '''                        TextButton(onClick = { boxDialogTarget = null }) { Text("Concluir", color = Accent, fontWeight = FontWeight.SemiBold) }
                    }
                    if (dialogBox.collectedSpell != null) {
                        Text(
                            "MAGIA COLECIONADA • D&D " + dialogBox.collectedSpellEdition.orEmpty(),
                            color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold
                        )
                    }
                    TextButton(onClick = { showSpellCollectionPicker = true }) {
                        Text(
                            if (dialogBox.collectedSpell == null) "Colecionar magia da biblioteca" else "Trocar magia colecionada",
                            color = Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold
                        )
                    }
                    HorizontalDivider(color = Accent.copy(alpha = 0.25f))
                    BasicTextField(
                        value = dialogBox.text,'''
if source.count(button_anchor) != 1:
    raise SystemExit("Barra de título da caixinha não encontrada de forma única.")
source = source.replace(button_anchor, button_replacement, 1)

picker_ui = """
    if (showSpellCollectionPicker) {
        SpellCollectionPickerDialog(
            onDismissRequest = { showSpellCollectionPicker = false },
            onSpellSelected = { selectedSpell, edition ->
                val target = boxTarget
                val currentBox = target?.let { pair ->
                    pages.getOrNull(pair.first)?.boxes?.firstOrNull { it.id == pair.second }
                }
                if (target != null && currentBox != null) {
                    val existingTextIsPersonal = currentBox.text.isNotBlank() &&
                        (currentBox.collectedSpell == null ||
                            currentBox.text != formatCollectedSpellText(currentBox.collectedSpell, currentBox.collectedSpellEdition.orEmpty()))
                    showSpellCollectionPicker = false
                    if (existingTextIsPersonal) {
                        pendingSpellCollection = selectedSpell to edition
                    } else {
                        updateBox(target.first, currentBox.withCollectedSpell(selectedSpell, edition))
                    }
                } else {
                    showSpellCollectionPicker = false
                }
            }
        )
    }

    pendingSpellCollection?.let { pending ->
        val selectedSpell = pending.first
        val edition = pending.second
        AlertDialog(
            onDismissRequest = { pendingSpellCollection = null },
            title = { Text("Substituir o conteúdo da caixinha?", color = Ink) },
            text = {
                Text(
                    "Ao colecionar " + selectedSpell.name + ", o texto atual será substituído pelas informações da magia. A imagem da caixinha será mantida.",
                    color = Muted
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val target = boxDialogTarget
                    val currentBox = target?.let { pair ->
                        pages.getOrNull(pair.first)?.boxes?.firstOrNull { it.id == pair.second }
                    }
                    if (target != null && currentBox != null) {
                        updateBox(target.first, currentBox.withCollectedSpell(selectedSpell, edition))
                    }
                    pendingSpellCollection = null
                }) { Text("Substituir", color = Accent) }
            },
            dismissButton = {
                TextButton(onClick = { pendingSpellCollection = null }) { Text("Cancelar", color = Muted) }
            },
            containerColor = Panel
        )
    }

"""
paper_anchor = "    if (showPaperDialog) {\n        AlertDialog("
if source.count(paper_anchor) != 1:
    raise SystemExit("Ponto de inserção do seletor de magias não encontrado.")
source = source.replace(paper_anchor, picker_ui + paper_anchor, 1)

path.write_text(source, encoding="utf-8")
print("Coleção de magias nas caixinhas aplicada.")
PYNOTESPELL

python3 "$OVERLAY_DIR/enhance-collected-spell-notes.py" "$MAIN"

if [ ! -s "$PROJECT_DIR/SRD_ATTRIBUTION.txt" ]; then
  cp "$OVERLAY_DIR/SRD_ATTRIBUTION.txt" "$PROJECT_DIR/SRD_ATTRIBUTION.txt"
fi
# Aplicar somente as notas incrementais ainda ausentes no projeto-base.
# A nota v1.68 é mantida porque continua sendo uma dependência ativa do overlay.
for version in 68 {71..99}; do
  note="$OVERLAY_DIR/release-notes-v1.${version}.txt"
  marker="EDM2.0 v1.${version}"
  if [ ! -s "$note" ]; then
    echo "::error::Nota de versão obrigatória ausente: $note"
    exit 1
  fi
  if ! grep -Fq "$marker" "$NOTES"; then
    cat "$note" >> "$NOTES"
  fi
done

for release in 2.00 2.01 2.02 2.03 2.04 2.05 2.06 2.07 2.08 2.09 2.10 2.11 2.12 2.13 2.14 2.15 2.16 2.17; do
  note="$OVERLAY_DIR/release-notes-v${release}.txt"
  if [ ! -s "$note" ]; then
    echo "::error::Nota de versão obrigatória ausente: $note"
    exit 1
  fi
  if ! grep -Fq "EDM2.0 v${release}" "$NOTES"; then
    cat "$note" >> "$NOTES"
  fi
done

if ! grep -Fq 'versionCode = 118' "$GRADLE"; then
  sed -i -E 's/versionCode = [0-9]+/versionCode = 118/' "$GRADLE"
fi
if ! grep -Fq 'versionName = "2.17"' "$GRADLE"; then
  sed -i -E 's/versionName = "[^"]+"/versionName = "2.17"/' "$GRADLE"
fi