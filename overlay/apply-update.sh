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
if [ ! -s "$PROJECT_DIR/SRD_ATTRIBUTION.txt" ]; then
  cp "$OVERLAY_DIR/SRD_ATTRIBUTION.txt" "$PROJECT_DIR/SRD_ATTRIBUTION.txt"
fi
# Aplicar somente as notas incrementais ainda ausentes no projeto-base.
# A nota v1.68 é mantida porque continua sendo uma dependência ativa do overlay.
for version in 68 {74..96}; do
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

if ! grep -Fq 'versionCode = 97' "$GRADLE"; then
  sed -i -E 's/versionCode = [0-9]+/versionCode = 97/' "$GRADLE"
fi
if ! grep -Fq 'versionName = "1.96"' "$GRADLE"; then
  sed -i -E 's/versionName = "[^"]+"/versionName = "1.96"/' "$GRADLE"
fi