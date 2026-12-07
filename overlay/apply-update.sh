#!/usr/bin/env bash
set -euo pipefail
PROJECT_DIR="$1"
OVERLAY_DIR="$GITHUB_WORKSPACE/overlay"
MAIN="$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/MainActivity.kt"
SPELLS="$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/SpellLibrary.kt"
GRADLE="$PROJECT_DIR/app/build.gradle.kts"
NOTES="$PROJECT_DIR/EDM2.0_RELEASE_NOTES.txt"

if ! grep -Fq 'var spellLibraryEdition by remember' "$MAIN"; then
  patch --batch --forward -d "$PROJECT_DIR" -p1 < "$OVERLAY_DIR/spell-libraries.patch"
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
if ! grep -Fq 'EDM2.0 v1.68' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.68.txt" >> "$NOTES"
fi
if ! grep -Fq 'versionCode = 74' "$GRADLE"; then
  sed -i \
    -e 's/versionCode = 73/versionCode = 74/' \
    -e 's/versionCode = 72/versionCode = 74/' \
    -e 's/versionCode = 71/versionCode = 74/' \
    -e 's/versionCode = 70/versionCode = 74/' \
    -e 's/versionCode = 69/versionCode = 74/' \
    -e 's/versionCode = 68/versionCode = 74/' \
    -e 's/versionCode = 67/versionCode = 74/' \
    -e 's/versionCode = 66/versionCode = 74/' \
    "$GRADLE"
fi
if ! grep -Fq 'versionName = "1.73"' "$GRADLE"; then
  sed -i \
    -e 's/versionName = "1.72"/versionName = "1.73"/' \
    -e 's/versionName = "1.71"/versionName = "1.73"/' \
    -e 's/versionName = "1.70"/versionName = "1.73"/' \
    -e 's/versionName = "1.69"/versionName = "1.73"/' \
    -e 's/versionName = "1.68"/versionName = "1.73"/' \
    -e 's/versionName = "1.67"/versionName = "1.73"/' \
    -e 's/versionName = "1.66"/versionName = "1.73"/' \
    -e 's/versionName = "1.65"/versionName = "1.73"/' \
    "$GRADLE"
fi