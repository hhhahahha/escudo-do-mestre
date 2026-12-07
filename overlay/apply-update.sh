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
if ! grep -Fq 'fun SpellLibraryScreen(edition: String' "$SPELLS" 2>/dev/null; then
  cp "$OVERLAY_DIR/SpellLibrary.kt" "$SPELLS"
fi
if [ ! -s "$PROJECT_DIR/SRD_ATTRIBUTION.txt" ]; then
  cp "$OVERLAY_DIR/SRD_ATTRIBUTION.txt" "$PROJECT_DIR/SRD_ATTRIBUTION.txt"
fi
if ! grep -Fq 'EDM2.0 v1.66' "$NOTES"; then
  cat "$OVERLAY_DIR/release-notes-v1.66.txt" >> "$NOTES"
fi
if ! grep -Fq 'versionCode = 67' "$GRADLE"; then
  sed -i 's/versionCode = 66/versionCode = 67/' "$GRADLE"
fi
if ! grep -Fq 'versionName = "1.66"' "$GRADLE"; then
  sed -i 's/versionName = "1.65"/versionName = "1.66"/' "$GRADLE"
fi
