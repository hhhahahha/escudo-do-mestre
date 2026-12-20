#!/usr/bin/env python3
"""Regression checks for streamed, crash-safe per-note persistence in v2.43."""
from pathlib import Path
import base64
import unittest
import zlib

ROOT = Path(__file__).resolve().parents[2]
HELPER_B64 = ROOT / "overlay" / "NoteStorage.kt.zlib.b64"
PATCH_B64 = ROOT / "overlay" / "fix-note-persistence-v243.py.zlib.b64"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

def decompress(path: Path) -> str:
    return zlib.decompress(base64.b64decode(path.read_text(encoding="ascii"))).decode("utf-8")

class NotePersistenceV243Tests(unittest.TestCase):
    def test_v243_patch_runs_after_v242_and_installs_helper(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn("fix-note-image-memory-v242.py.zlib.b64", apply)
        self.assertIn("fix-note-persistence-v243.py.zlib.b64", apply)
        self.assertLess(apply.index("fix-note-image-memory-v242.py.zlib.b64"), apply.index("fix-note-persistence-v243.py.zlib.b64"))
        self.assertIn("NoteStorage.kt.zlib.b64", decompress(PATCH_B64))

    def test_storage_streams_one_note_and_switches_generation_after_success(self):
        helper = decompress(HELPER_B64)
        for token in (
            "object NoteStorage", "AtomicFile(target)", "gson.toJson(note, writer)",
            "atomic.finishWrite(output)", "generationKey(storageKey)",
            "editor.commit()", "oldGeneration", "if (!shouldCommit())", "readNoteSummaries"
        ):
            self.assertIn(token, helper)
        self.assertNotIn("gson.toJson(notes)", helper)
        self.assertNotIn("gson.toJson(notesSnapshot)", helper)

    def test_all_automatic_notebook_saves_use_file_store(self):
        patch = decompress(PATCH_B64)
        for token in (
            "NoteStorage.writeNotes(", "NoteStorage.readNotes(",
            "Regular autosave", "Background checkpoint", "Periodic checkpoint",
            "Account switch checkpoint", "Cloud merge local checkpoint",
            "gson.toJson(backup, manifestWriter)",
            "NoteStorage.readNoteObject", "NoteStorage.readNoteSummaries"
        ):
            self.assertIn(token, patch)

    def test_workflow_rejects_regression_to_monolithic_json(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "NoteStorage.kt.zlib.b64", "fix-note-persistence-v243.py.zlib.b64",
            "gson.toJson(note, writer)", "AtomicFile(target)",
            "NoteStorage.writeNotes(", "NoteStorage.",
            "versionCode = 148", 'versionName = "2.45"', "EDM2.0-APK-v2.45"
        ):
            self.assertIn(token, workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
