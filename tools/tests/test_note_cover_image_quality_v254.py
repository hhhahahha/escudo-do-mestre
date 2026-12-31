#!/usr/bin/env python3
"""Regression tests for full-resolution note cover rendering (EDM2.0 v2.54)."""
from pathlib import Path
import importlib.util
import unittest

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-note-cover-image-quality-v254.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.54.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

SPEC = importlib.util.spec_from_file_location("cover_quality_v254", PATCH)
MODULE = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(MODULE)

BASE = r'''private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String, maxDecodeSide: Int = 768) {
    val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 768)
    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768).coerceAtMost(safeMaxDecodeSide)
    val cacheKey = "$source|$decodeSide"
}
@Composable
private fun CoverImage(
    uri: String,
    fitInside: Boolean = false,
    maxDecodeSide: Int = 768
) {}
/** Draws the selected photo across the note page, behind its content, never as the cover image. */
private fun PaperBackgroundImageLayer(
    uri: String,
    maxDecodeSide: Int = 768
) {}
private data class PaperToneChoice(val id: String, val label: String, val color: Color)
private fun NoteCard() {
    CoverImage(uri = "x", maxDecodeSide = 512)
    CoverImage(uri = "x", maxDecodeSide = 384)
}
'''

class CoverImageQualityV254Tests(unittest.TestCase):
    def test_editor_cover_can_decode_full_resolution(self):
        patched = MODULE.patch_main_activity(BASE)
        self.assertIn("maxDecodeSide: Int = 2048", patched)
        self.assertIn("maxDecodeSide.coerceIn(256, 2048)", patched)
        self.assertIn("coerceIn(256, 2048).coerceAtMost(safeMaxDecodeSide)", patched)

    def test_thumbnail_memory_caps_are_preserved(self):
        patched = MODULE.patch_main_activity(BASE)
        self.assertIn("maxDecodeSide = 512", patched)
        self.assertIn("maxDecodeSide = 384", patched)

    def test_cache_separates_full_cover_and_thumbnail_resolutions(self):
        patched = MODULE.patch_main_activity(BASE)
        self.assertIn('val cacheKey = "$source|$decodeSide"', patched)

    def test_patch_is_idempotent(self):
        patched = MODULE.patch_main_activity(BASE)
        self.assertEqual(MODULE.patch_main_activity(patched), patched)

    def test_version_bump_is_guarded_and_idempotent(self):
        gradle = 'versionCode = 156\nversionName = "2.53"\n'
        bumped = MODULE.bump_version(gradle)
        self.assertIn("versionCode = 157", bumped)
        self.assertIn('versionName = "2.54"', bumped)
        self.assertEqual(MODULE.bump_version(bumped), bumped)
        with self.assertRaises(SystemExit):
            MODULE.bump_version('versionCode = 155\nversionName = "2.52"\n')

    def test_overlay_release_notes_and_ci_are_integrated_after_v253(self):
        apply = APPLY.read_text(encoding="utf-8")
        notes = NOTES.read_text(encoding="utf-8")
        workflow = WORKFLOW.read_text(encoding="utf-8")
        self.assertIn('fix-note-spell-missing-entries-v253.py" "$SPELLS" "$GRADLE"', apply)
        self.assertIn('fix-note-cover-image-quality-v254.py" "$PROJECT_DIR"', apply)
        self.assertLess(apply.index("fix-note-spell-missing-entries-v253.py"), apply.index("fix-note-cover-image-quality-v254.py"))
        self.assertIn("EDM2.0 v2.54", notes)
        for token in ("fix-note-cover-image-quality-v254.py","versionCode = 157",'versionName = "2.54"',"EDM2.0-APK-v2.54","EDM2.0-PROJETO-FONTE-v2.54"):
            with self.subTest(token=token):
                self.assertIn(token, workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
