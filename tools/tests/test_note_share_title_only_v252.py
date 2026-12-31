#!/usr/bin/env python3
"""Tests for text-only sharing of inline-box titles (EDM2.0 v2.52)."""
from pathlib import Path
import importlib.util
import unittest

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-note-share-title-only-v252.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.52.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

SPEC = importlib.util.spec_from_file_location("note_share_v252", PATCH)
MODULE = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(MODULE)

BASE_SHARE_SOURCE = '''private fun buildNoteShareText(note: Note): String = buildString {
    // Original note sharing implementation is replaced as a single block.
}

/** Share one inline box independently, attaching its original image when present. */
private fun shareBoxWithOtherApps(context: Context, box: NoteBox) {}
'''


class NoteShareTitleOnlyV252Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")

    def test_share_menu_offers_complete_and_title_only_modes(self):
        patched = MODULE.patch_main_activity(BASE_SHARE_SOURCE)
        self.assertIn('"Compartilhar conteúdo completo (texto e imagens)"', patched)
        self.assertIn('"Compartilhar somente títulos das caixinhas (texto)"', patched)
        self.assertIn('.setNegativeButton("Cancelar", null)', patched)
        self.assertIn('boxesTitleOnly = selected == 1', patched)

    def test_title_only_mode_keeps_box_titles_and_omits_box_contents_and_images(self):
        patched = MODULE.patch_main_activity(BASE_SHARE_SOURCE)
        self.assertIn('append("\\n▣ ").append(box.title.ifBlank { "Caixa" })', patched)
        self.assertIn('if (!boxesTitleOnly && box.text.isNotBlank())', patched)
        self.assertIn('if (!boxesTitleOnly && box.image.isNotBlank())', patched)
        self.assertIn('if (!boxesTitleOnly) {', patched)
        self.assertIn('if (!boxesTitleOnly) {\n                    collectNoteShareImages(note)', patched)
        self.assertIn('type = "text/plain"', patched)

    def test_complete_share_remains_default_and_keeps_image_attachments(self):
        patched = MODULE.patch_main_activity(BASE_SHARE_SOURCE)
        self.assertIn('boxesTitleOnly: Boolean = false', patched)
        self.assertIn('if (!boxesTitleOnly && box.text.isNotBlank()) append("\\n").append(box.text)', patched)
        self.assertIn('collectNoteShareImages(note).forEach { image ->', patched)
        self.assertIn('Intent.ACTION_SEND_MULTIPLE', patched)
        self.assertIn('Intent.EXTRA_STREAM', patched)

    def test_individual_box_share_section_is_not_removed(self):
        patched = MODULE.patch_main_activity(BASE_SHARE_SOURCE)
        self.assertIn('private fun shareBoxWithOtherApps(context: Context, box: NoteBox)', patched)

    def test_patch_is_idempotent(self):
        once = MODULE.patch_main_activity(BASE_SHARE_SOURCE)
        twice = MODULE.patch_main_activity(once)
        self.assertEqual(once, twice)

    def test_version_bump_is_guarded_and_idempotent(self):
        gradle = 'versionCode = 154\nversionName = "2.51"\n'
        bumped = MODULE.bump_version(gradle)
        self.assertIn('versionCode = 155', bumped)
        self.assertIn('versionName = "2.52"', bumped)
        self.assertEqual(MODULE.bump_version(bumped), bumped)
        with self.assertRaises(SystemExit):
            MODULE.bump_version('versionCode = 153\nversionName = "2.50"\n')

    def test_overlay_release_notes_and_ci_are_integrated_after_v251(self):
        self.assertIn('fix-note-spell-coleric-smite-v251.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertIn('fix-note-share-title-only-v252.py" "$PROJECT_DIR"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-coleric-smite-v251.py"),
            self.apply.index("fix-note-share-title-only-v252.py"),
        )
        self.assertIn("EDM2.0 v2.53", self.notes)
        self.assertIn("fix-note-spell-missing-entries-v253.py", self.workflow)
        for token in (
            "fix-note-share-title-only-v252.py",
            "versionCode = 156",
            'versionName = "2.53"',
            "EDM2.0-APK-v2.53",
            "EDM2.0-PROJETO-FONTE-v2.53",
        ):
            with self.subTest(token=token):
                self.assertIn(token, self.workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
