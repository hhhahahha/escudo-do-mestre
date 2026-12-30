#!/usr/bin/env python3
"""Regression checks for the v2.46 local-only mode with Firestore removed."""
from pathlib import Path
import base64
import unittest
import zlib

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "disable-firestore-auto-sync-v246.py.zlib.b64"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"
NOTES = ROOT / "overlay" / "release-notes-v2.46.txt"


def patch_source() -> str:
    encoded = PATCH.read_text(encoding="ascii").strip()
    compressed = base64.b64decode(encoded, validate=True)
    return zlib.decompress(compressed).decode("utf-8")


class LocalOnlyV246Tests(unittest.TestCase):
    def test_patch_payload_is_complete_and_applied_after_v245(self):
        encoded = PATCH.read_text(encoding="ascii").strip()
        self.assertGreater(len(encoded), 0)
        self.assertEqual(len(encoded) % 4, 0)
        patch = patch_source()
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn("disable-firestore-auto-sync-v246.py.zlib.b64", apply)
        self.assertLess(
            apply.index("fix-firestore-sync-coalescing-v245.py"),
            apply.index("disable-firestore-auto-sync-v246.py.zlib.b64"),
        )
        self.assertIn('versionCode = 149', patch)
        self.assertIn('versionName = "2.46"', patch)
        self.assertIn("release-notes-v2.46.txt", apply)

    def test_all_automatic_firestore_paths_are_removed(self):
        patch = patch_source()
        for token in (
            "FirebaseFirestore",
            "profileFirestore",
            "cloudSyncMessage",
            "cloudWriteVersion",
            "cloudSnapshotRequests",
            "pushCloudSnapshot(",
            "scheduleCloudSnapshot(",
            "syncProfileToCloud(",
            "profileCloudReadyUid",
            "awaitFirestoreTask",
            "firebase-firestore",
            "remove automatic cloud sync state",
            "automatic cloud profile download effect",
            "automatic cloud profile upload helper",
        ):
            self.assertIn(token, patch)
        self.assertIn("Firestore/auto-sync token remained after removal", patch)

    def test_local_storage_auth_profiles_and_manual_backup_are_preserved(self):
        patch = patch_source()
        for token in (
            "FirebaseAuth.getInstance(activeFirebaseApp)",
            "activeFirebaseUid = auth.currentUser?.uid",
            "NoteStorage.writeNotes(",
            "NoteStorage.readNotes(",
            'ActivityResultContracts.CreateDocument("application/zip")',
            "ActivityResultContracts.OpenDocument()",
            "exportNotesBackup(",
            "importNotesBackup(",
            "saveProfileLocally(",
            "profileSaveExecutor.execute",
            "CLOUD_COVER_PREFIX",
        ):
            self.assertIn(token, patch)
        self.assertIn("Do not delete Firebase's old on-disk cache here", patch)

    def test_release_notes_warn_about_manual_backup_and_legacy_cache(self):
        notes = NOTES.read_text(encoding="utf-8")
        self.assertIn("sem sincronização automática Firestore", notes)
        self.assertIn("NoteStorage/AtomicFile", notes)
        self.assertIn("backup ZIP", notes)
        self.assertIn("Não apaga o cache persistente antigo", notes)

    def test_memory_guard_has_no_orphaned_unconditional_exit(self):
        workflow_lines = WORKFLOW.read_text(encoding="utf-8").splitlines()
        trim_index = next(
            i for i, line in enumerate(workflow_lines)
            if "TRIM_MEMORY_RUNNING_LOW" in line and "$MAIN" in line
        )
        self.assertIn("decodeSampledProfileImage", workflow_lines[trim_index + 1])
        self.assertNotEqual(workflow_lines[trim_index + 1].strip(), "exit 1")
        self.assertNotEqual(workflow_lines[trim_index + 2].strip(), "fi")

    def test_workflow_checks_local_only_runtime_and_v246_artifacts(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "disable-firestore-auto-sync-v246.py.zlib.b64",
            "FirebaseAuth.getInstance(activeFirebaseApp)",
            "NoteStorage.writeNotes(",
            "ActivityResultContracts.CreateDocument",
            "if grep -Fq 'com.google.firebase:firebase-firestore' \"$GRADLE\"",
            "versionCode = 155",
            'versionName = "2.52"',
            "EDM2.0-APK-v2.52",
            "EDM2.0-PROJETO-FONTE-v2.52",
            "path: EDM2.0-PROJETO-FONTE-v2.52.zip",
            "duplicate-note-action-v247.py",
            "fix-note-spell-aliases-v248.py",
            "private fun Note.createDuplicateSnapshot(",
        ):
            self.assertIn(token, workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
