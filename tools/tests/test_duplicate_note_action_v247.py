#!/usr/bin/env python3
"""Regression checks for the v2.47 duplicate-note actions."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "duplicate-note-action-v247.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"
NOTES = ROOT / "overlay" / "release-notes-v2.47.txt"


class DuplicateNoteV247Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.patch = PATCH.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")

    def test_patch_is_integrated_after_local_only_v246(self):
        self.assertIn('duplicate-note-action-v247.py" "$MAIN" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("disable-firestore-auto-sync-v246.py.zlib.b64"),
            self.apply.index("duplicate-note-action-v247.py"),
        )
        self.assertIn("release-notes-v2.47.txt", self.apply)

    def test_duplicate_creates_fresh_note_page_block_and_box_ids(self):
        for marker in (
            "private fun Note.createDuplicateSnapshot(",
            "id = UUID.randomUUID().toString()",
            "box.id to UUID.randomUUID().toString()",
            "id = boxIds[box.id] ?: UUID.randomUUID().toString()",
            "boxIds[oldId] ?: oldId",
        ):
            with self.subTest(marker=marker):
                self.assertIn(marker, self.patch)

    def test_duplicate_preserves_note_content_and_resets_only_lifecycle_flags(self):
        for marker in (
            "pages = duplicatedPages",
            'title = if (originalTitle.isBlank()) "Cópia de nota" else "Cópia de $originalTitle"',
            "archived = false",
            "pinned = false",
            "deletedAt = 0L",
            "createdAt = now",
            "updatedAt = now",
            "Roll history is intentionally not copied",
        ):
            with self.subTest(marker=marker):
                self.assertIn(marker, self.patch)

    def test_open_editor_menu_saves_current_editor_state_and_opens_the_copy(self):
        self.assertIn('text = { Text("Duplicar nota", fontSize = 12.sp) }', self.patch)
        self.assertIn("onDuplicate(currentNote())", self.patch)
        self.assertIn("onDuplicate = { current -> duplicateNote(current, openCopy = true) }", self.patch)
        self.assertIn("if (openCopy) editingNote = duplicate", self.patch)

    def test_long_press_selection_menu_offers_duplicate_for_one_note_only(self):
        self.assertIn("if (!showingTrash && selectedIds.size == 1)", self.patch)
        self.assertIn("selectedNotes.singleOrNull()?.let(onDuplicateNote)", self.patch)
        self.assertIn("onDuplicateNote = { source -> duplicateNote(source) }", self.patch)

    def test_copy_is_saved_with_original_in_one_persistence_checkpoint(self):
        start = self.patch.index("    fun duplicateNote(source: Note, openCopy: Boolean = false) {")
        end = self.patch.index("    fun deleteNotes(ids: Set<String>) {", start)
        duplicate = self.patch[start:end]
        self.assertIn("notes[originalIndex] = savedOriginal", duplicate)
        self.assertIn("notes.add(0, duplicate)", duplicate)
        self.assertIn("persist()", duplicate)
        self.assertEqual(duplicate.count("persist()"), 1)

    def test_release_note_documents_new_feature(self):
        self.assertIn("EDM2.0 v2.47", self.notes)
        self.assertIn("segurar uma nota", self.notes)
        self.assertIn("novos identificadores", self.notes.lower())

    def test_workflow_builds_v247_and_checks_duplicate_note_integration(self):
        for marker in (
            "duplicate-note-action-v247.py",
            "private fun Note.createDuplicateSnapshot(",
            "fun duplicateNote(source: Note, openCopy: Boolean = false)",
            "Duplicar nota",
            "versionCode = 150",
            'versionName = "2.47"',
            "EDM2.0-APK-v2.47",
            "EDM2.0-PROJETO-FONTE-v2.47",
        ):
            with self.subTest(marker=marker):
                self.assertIn(marker, self.workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
