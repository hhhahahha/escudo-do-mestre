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
# GNU patch can leave an .orig snapshot beside MainActivity.kt; it is not source and must not ship.
rm -f "$MAIN.orig"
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


# Atalhos de rolagem rápida no editor (helper comprimido para manter o overlay leve).
python3 - "$OVERLAY_DIR/enhance-note-roll-controls.py.zlib.b64" "$MAIN" <<'PYROLL'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-roll-controls.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYROLL

# Segunda etapa: gaveta vertical, botões quadrados e atalhos adicionais.
python3 - "$OVERLAY_DIR/enhance-note-roll-controls-v219.py.zlib.b64" "$MAIN" <<'PYROLL219'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-roll-controls-v219.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYROLL219

# Terceira etapa: hit-testing estrito, histórico persistente e controles de rolagem rápida.
python3 - "$OVERLAY_DIR/enhance-note-roll-controls-v220.py.zlib.b64" "$MAIN" <<'PYROLL220'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-roll-controls-v220.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYROLL220

# Preservar a rolagem genérica usada por caixinhas e atalhos antigos.
# A v2.20 introduz rollNoteDice para expressões no corpo da nota, com bônus
# próprio e exclusão de d20. Os outros fluxos devem continuar sem esse bônus.
python3 - "$MAIN" <<'PYROLLCOMPAT'
from pathlib import Path
import re
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

def extract_local_function(text, name):
    pattern = re.compile(r"(?m)^    fun " + re.escape(name) + r"\s*\([^\n]*\)\s*\{")
    matches = list(pattern.finditer(text))
    if len(matches) != 1:
        raise SystemExit(f"Esperada uma declaração local de {name}; encontradas {len(matches)}.")
    match = matches[0]
    opening = text.find("{", match.start(), match.end())
    depth = 0
    closing = None
    for index in range(opening, len(text)):
        char = text[index]
        if char == "{":
            depth += 1
        elif char == "}":
            depth -= 1
            if depth == 0:
                closing = index
                break
    if closing is None:
        raise SystemExit(f"Bloco Kotlin de {name} não foi fechado.")
    newline = text.find("\n", closing)
    end = len(text) if newline < 0 else newline + 1
    return match.start(), end, text[match.start():end]

inline_start, inline_end, inline_block = extract_local_function(source, "rollInlineDice")
note_start, note_end, note_block = extract_local_function(source, "rollNoteDice")

if inline_start > note_start:
    source = source[:inline_start] + source[inline_end:]
    note_start, _, _ = extract_local_function(source, "rollNoteDice")
    source = source[:note_start] + inline_block + source[note_start:]

inline_start, _, _ = extract_local_function(source, "rollInlineDice")
note_start, _, _ = extract_local_function(source, "rollNoteDice")
if inline_start >= note_start:
    raise SystemExit("Não foi possível posicionar rollInlineDice antes de rollNoteDice.")

path.write_text(source, encoding="utf-8")
print("Ordem local corrigida: rollInlineDice vem antes de rollNoteDice.")
PYROLLCOMPAT

# Preferências de rolagem rápida começam desativadas em instalações sem escolha salva.
# Não sobrescrever valores já escolhidos pelo usuário em versões anteriores.
python3 - "$MAIN" <<'PYROLLDEFAULTS'
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
preferences = (
    "quick_roll_buttons_enabled",
    "note_inline_rolls_enabled",
    "spell_box_damage_rolls_enabled",
    "note_damage_bonus_enabled",
)
for key in preferences:
    enabled_default = f'getBoolean("{key}", true)'
    disabled_default = f'getBoolean("{key}", false)'
    count = source.count(enabled_default)
    if count != 2:
        raise SystemExit(f"Esperadas duas leituras do padrão ativo para {key}; encontradas {count}.")
    source = source.replace(enabled_default, disabled_default)
    if enabled_default in source or source.count(disabled_default) != 2:
        raise SystemExit(f"Falha ao aplicar padrão desativado a {key}.")
path.write_text(source, encoding="utf-8")
print("As quatro preferências de rolagem agora começam desativadas; escolhas salvas foram preservadas.")
PYROLLDEFAULTS


# Reconhecer magias escritas nas notas e permitir convertê-las em caixinhas.
python3 - "$OVERLAY_DIR/enhance-note-spell-recognition.py.zlib.b64" "$MAIN" <<'PYSPELLRECOG'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-spell-recognition.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYSPELLRECOG

# Caixinhas já inseridas usam U+FFFC; não devem receber o sublinhado amarelo de itens desconhecidos.
python3 - "$MAIN" <<'PYSPELLPLACEHOLDER'
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")
old = "                if (contentStart < contentEnd) {"
new = r'                if (contentStart < contentEnd && text.substring(contentStart, contentEnd) != "\uFFFC") {'
if new not in source:
    if source.count(old) != 1:
        raise SystemExit("Bloco do detector de magias não encontrado para excluir caixinhas.")
    source = source.replace(old, new, 1)
path.write_text(source, encoding="utf-8")
PYSPELLPLACEHOLDER

# Aliases de tradução, sugestões amarelas e confirmação de uma única magia provável.
python3 - "$OVERLAY_DIR/enhance-note-spell-recognition-v223.py.zlib.b64" "$MAIN" "$SPELLS" <<'PYSPELLRECOGV223'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-spell-recognition-v223.py"
main_path, spell_path = sys.argv[2], sys.argv[3]
sys.argv = [script_name, main_path, spell_path]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYSPELLRECOGV223


# Reduzir o custo de abertura de notas extensas: cache do catálogo, indexação
# em segundo plano, sugestões sob demanda e renderização leve das caixinhas.
python3 - "$OVERLAY_DIR/enhance-note-editor-performance-v224.py.zlib.b64" "$MAIN" "$SPELLS" <<'PYPERFV224'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-editor-performance-v224.py"
main_path, spell_path = sys.argv[2], sys.argv[3]
sys.argv = [script_name, main_path, spell_path]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYPERFV224

# Ampliar a busca com todas as traduções da biblioteca e garantir uma sugestão
# provável para qualquer marcação amarela enquanto houver catálogo carregado.
python3 - "$OVERLAY_DIR/enhance-note-spell-search-v225.py.zlib.b64" "$MAIN" "$SPELLS" <<'PYSPELLSEARCH225'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "enhance-note-spell-search-v225.py"
main_path, spell_path = sys.argv[2], sys.argv[3]
sys.argv = [script_name, main_path, spell_path]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYSPELLSEARCH225


# Reaplicar o reconhecimento após recriar o texto da nota e permitir até três sugestões ao tocar uma marcação amarela.
python3 - "$OVERLAY_DIR/note-spell-suggestions-v226.patch.zlib.b64" "$PROJECT_DIR" <<'PYSPELLSUGGEST226'
from pathlib import Path
import base64
import subprocess
import sys
import zlib

patch_path = Path(sys.argv[1])
project_dir = Path(sys.argv[2])
main_path = project_dir / "app/src/main/java/br/com/escudodomestre/MainActivity.kt"
required = (
    "private fun findBestNoteSpellSuggestions(",
    "fun refreshSpellRecognition(catalogIndex: NoteSpellCatalogIndex)",
    "val candidates = mention.suggestions.ifEmpty",
    "editor.refreshSpellRecognition(noteSpellCatalogIndex)",
)
source = main_path.read_text(encoding="utf-8")
if not all(token in source for token in required):
    patch_text = zlib.decompress(base64.b64decode(patch_path.read_text(encoding="ascii"))).decode("utf-8")
    subprocess.run(
        ["patch", "--batch", "--forward", "--fuzz=0", "-p1"],
        input=patch_text,
        text=True,
        cwd=project_dir,
        check=True,
    )
    source = main_path.read_text(encoding="utf-8")
if not all(token in source for token in required):
    raise SystemExit("Correção de reconhecimento/sugestões v2.26 incompleta.")
PYSPELLSUGGEST226

# Aplicar controles locais para ativar/desativar cada livro e suplemento.
python3 "$OVERLAY_DIR/integrate-spell-library-source-toggles.py" "$SPELLS" "$MAIN"

# Limites de memória, decodificação de imagens e cancelamento de snapshots de nuvem.
python3 "$OVERLAY_DIR/fix-note-cover-delete-stability-v234.py" "$MAIN"

# Limitar picos de memória ao navegar entre notas que contêm imagens.
python3 "$OVERLAY_DIR/fix-note-image-memory-v240.py" "$MAIN"

# Debounced profile autosave, durable local checkpoints and Android lifecycle flush.
python3 - "$OVERLAY_DIR/performance-autosave-v236.py.zlib.b64" "$PROJECT_DIR" <<'PYAUTOSAVE236'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "performance-autosave-v236.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYAUTOSAVE236

# Reconcile local and cloud notes without discarding newer drafts; force-save magic boxes.
python3 - "$OVERLAY_DIR/fix-durable-note-sync-v237.py.zlib.b64" "$PROJECT_DIR" <<'PYDURABLE237'
from pathlib import Path
import base64
import sys
import zlib
payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "fix-durable-note-sync-v237.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYDURABLE237

# Prevent memory spikes when several note cards and editor images are loaded.
python3 "$OVERLAY_DIR/fix-note-image-memory-v241.py" "$MAIN"

# Cancel stale note-image work and persist Android crash diagnostics for the next launch.
python3 - "$OVERLAY_DIR/fix-note-image-memory-v242.py.zlib.b64" "$MAIN" "$PROJECT_DIR/app/src/main/res/values/ids.xml" <<'PYV242'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "fix-note-image-memory-v242.py"
sys.argv = [script_name, sys.argv[2], sys.argv[3]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYV242

# Replace full-notebook JSON snapshots with atomically switched, streamed per-note files.
python3 - "$OVERLAY_DIR/fix-note-persistence-v243.py.zlib.b64" "$PROJECT_DIR" <<'PYV243'
from pathlib import Path
import base64
import sys
import zlib

patch_path = Path(sys.argv[1])
payload = zlib.decompress(base64.b64decode(patch_path.read_text(encoding="ascii")))
script_name = str(patch_path.with_name("fix-note-persistence-v243.py"))
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYV243

# Bound Firestore reads and writes; one note is serialized and acknowledged at a time.
python3 - "$OVERLAY_DIR/fix-firestore-write-memory-v244.py.zlib.b64" "$MAIN" <<'PYV244'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii")))
script_name = "fix-firestore-write-memory-v244.py"
sys.argv = [script_name, sys.argv[2]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYV244

# Keep in-flight Firestore writes alive until acknowledgement and coalesce pending snapshots.
python3 "$OVERLAY_DIR/fix-firestore-sync-coalescing-v245.py" "$MAIN"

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

for release in 2.00 2.01 2.02 2.03 2.04 2.05 2.06 2.07 2.08 2.09 2.10 2.11 2.12 2.13 2.14 2.15 2.16 2.17 2.18 2.19 2.20 2.21 2.22 2.23 2.24 2.25 2.26 2.27 2.28 2.29 2.30; do
  note="$OVERLAY_DIR/release-notes-v${release}.txt"
  if [ ! -s "$note" ]; then
    echo "::error::Nota de versão obrigatória ausente: $note"
    exit 1
  fi
  if ! grep -Fq "EDM2.0 v${release}" "$NOTES"; then
    cat "$note" >> "$NOTES"
  fi
done

if ! grep -Fq "EDM2.0 v2.35" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.35.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.36" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.36.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.37" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.37.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.38" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.38.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.39" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.39.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.40" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.40.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.41" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.41.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.42" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.42.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.43" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.43.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.44" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.44.txt" >> "$NOTES"
fi
if ! grep -Fq "EDM2.0 v2.45" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.45.txt" >> "$NOTES"
fi

# v2.45 keeps each Firestore Task acknowledged before the next mutation can be queued.
sed -i -E 's/versionCode = [0-9]+/versionCode = 148/' "$GRADLE"
sed -i -E 's/versionName = "[^"]+"/versionName = "2.45"/' "$GRADLE"

# v2.46: retire Firestore automatic reads/writes and remove its SDK from the APK.
# Keep Firebase Auth only for local profile separation; local notes and ZIP backup remain.
python3 - "$OVERLAY_DIR/disable-firestore-auto-sync-v246.py.zlib.b64" "$MAIN" "$GRADLE" <<'PYLOCALONLY246'
from pathlib import Path
import base64
import sys
import zlib

payload = zlib.decompress(base64.b64decode(Path(sys.argv[1]).read_text(encoding="ascii").strip(), validate=True))
script_name = "disable-firestore-auto-sync-v246.py"
sys.argv = [script_name, sys.argv[2], sys.argv[3]]
namespace = {"__name__": "__main__", "__file__": script_name}
exec(compile(payload, script_name, "exec"), namespace)
PYLOCALONLY246

if ! grep -Fq "EDM2.0 v2.46" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.46.txt" >> "$NOTES"
fi

# v2.47: duplicate notes from both the open editor and the long-press selection menu.
python3 "$OVERLAY_DIR/duplicate-note-action-v247.py" "$MAIN" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.47" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.47.txt" >> "$NOTES"
fi

# v2.48: recognize the original/alternate Portuguese names used in spell lists.
python3 "$OVERLAY_DIR/fix-note-spell-aliases-v248.py" "$SPELLS" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.48" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.48.txt" >> "$NOTES"
fi

# v2.49: add the missing spell to both editions and recognize the Portuguese familiar names.
python3 "$OVERLAY_DIR/fix-note-spell-catalog-v249.py" "$SPELLS" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.49" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.49.txt" >> "$NOTES"
fi

# v2.50: add Thorn Whip to both editions and recognize alternate Portuguese cantrip names.
python3 "$OVERLAY_DIR/fix-note-spell-aliases-v250.py" "$SPELLS" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.50" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.50.txt" >> "$NOTES"
fi

# v2.51: add the 2024 Wrathful Smite version and recognize Golpe Colérico in both editions.
python3 "$OVERLAY_DIR/fix-note-spell-coleric-smite-v251.py" "$SPELLS" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.51" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.51.txt" >> "$NOTES"
fi

# v2.52: offer plain-text sharing with only the titles of inline boxes.
python3 "$OVERLAY_DIR/fix-note-share-title-only-v252.py" "$PROJECT_DIR"
if ! grep -Fq "EDM2.0 v2.52" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.52.txt" >> "$NOTES"
fi

# v2.53: restore missing Ray of Sickness and Gentle Repose entries; recognize Definhar.
python3 "$OVERLAY_DIR/fix-note-spell-missing-entries-v253.py" "$SPELLS" "$GRADLE"
if ! grep -Fq "EDM2.0 v2.53" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.53.txt" >> "$NOTES"
fi

# v2.54: decode the main note cover at display resolution instead of the old 768px thumbnail cap.
python3 "$OVERLAY_DIR/fix-note-cover-image-quality-v254.py" "$PROJECT_DIR"
if ! grep -Fq "EDM2.0 v2.54" "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v2.54.txt" >> "$NOTES"
fi





