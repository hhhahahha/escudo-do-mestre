#!/usr/bin/env bash
set -euo pipefail
PROJECT_DIR="$1"
OVERLAY_DIR="$GITHUB_WORKSPACE/overlay"
patch --batch --forward -d "$PROJECT_DIR" -p1 < "$OVERLAY_DIR/spell-libraries.patch"
mkdir -p "$PROJECT_DIR/app/src/main/java/br/com/escudodomestre"
cp "$OVERLAY_DIR/SpellLibrary.kt" "$PROJECT_DIR/app/src/main/java/br/com/escudodomestre/SpellLibrary.kt"
cp "$OVERLAY_DIR/SRD_ATTRIBUTION.txt" "$PROJECT_DIR/SRD_ATTRIBUTION.txt"
cat "$OVERLAY_DIR/release-notes-v1.66.txt" >> "$PROJECT_DIR/EDM2.0_RELEASE_NOTES.txt"
sed -i 's/versionCode = 66/versionCode = 67/' "$PROJECT_DIR/app/build.gradle.kts"
sed -i 's/versionName = "1.65"/versionName = "1.66"/' "$PROJECT_DIR/app/build.gradle.kts"
