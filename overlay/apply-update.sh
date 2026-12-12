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
if [ ! -s "$PROJECT_DIR/SRD_ATTRIBUTION.txt" ]; then
  cp "$OVERLAY_DIR/SRD_ATTRIBUTION.txt" "$PROJECT_DIR/SRD_ATTRIBUTION.txt"
fi
# Aplicar somente as notas incrementais ainda ausentes no projeto-base.
# A nota v1.68 é mantida porque continua sendo uma dependência ativa do overlay.
for version in 68 {74..99}; do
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

for release in 2.00 2.01 2.02 2.03 2.04 2.05 2.06 2.07 2.08 2.09 2.10 2.11 2.12 2.13 2.14; do
  note="$OVERLAY_DIR/release-notes-v${release}.txt"
  if [ ! -s "$note" ]; then
    echo "::error::Nota de versão obrigatória ausente: $note"
    exit 1
  fi
  if ! grep -Fq "EDM2.0 v${release}" "$NOTES"; then
    cat "$note" >> "$NOTES"
  fi
done

if ! grep -Fq 'versionCode = 115' "$GRADLE"; then
  sed -i -E 's/versionCode = [0-9]+/versionCode = 114/' "$GRADLE"
fi
if ! grep -Fq 'versionName = "2.14"' "$GRADLE"; then
  sed -i -E 's/versionName = "[^"]+"/versionName = "2.13"/' "$GRADLE"
fi