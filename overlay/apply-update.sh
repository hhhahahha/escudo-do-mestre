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
if ! grep -Fq 'EDM2.0 v1.68' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.68.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.74' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.74.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.75' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.75.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.76' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.76.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.77' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.77.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.78' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.78.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.79' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.79.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.80' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.80.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.81' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.81.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.82' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.82.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.83' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.83.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.84' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.84.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.85' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.85.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.86' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.86.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.87' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.87.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.88' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.88.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.89' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.89.txt" >> "$NOTES"
fi


if ! grep -Fq 'EDM2.0 v1.90' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.90.txt" >> "$NOTES"
fi


if ! grep -Fq 'EDM2.0 v1.91' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.91.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.92' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.92.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.93' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.93.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.94' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.94.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.95' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.95.txt" >> "$NOTES"
fi

if ! grep -Fq 'EDM2.0 v1.96' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.96.txt" >> "$NOTES"
fi

if ! grep -Fq 'versionCode = 97' "$GRADLE"; then
  sed -i -E 's/versionCode = [0-9]+/versionCode = 97/' "$GRADLE"
fi
if ! grep -Fq 'versionName = "1.96"' "$GRADLE"; then
  sed -i -E 's/versionName = "[^"]+"/versionName = "1.96"/' "$GRADLE"
fi