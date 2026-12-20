#!/usr/bin/env python3
"""Regression tests for Firestore memory-bounded synchronization in v2.44."""
from pathlib import Path
import base64
import unittest
import zlib

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-firestore-write-memory-v244.py.zlib.b64"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

def patch_source() -> str:
    return zlib.decompress(base64.b64decode(PATCH.read_text(encoding="ascii"))).decode("utf-8")

class FirestoreSyncMemoryV244Tests(unittest.TestCase):
    def test_patch_is_applied_after_local_persistence_v243(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn("fix-note-persistence-v243.py.zlib.b64", apply)
        self.assertIn("fix-firestore-write-memory-v244.py.zlib.b64", apply)
        self.assertLess(apply.index("fix-note-persistence-v243.py.zlib.b64"), apply.index("fix-firestore-write-memory-v244.py.zlib.b64"))
        self.assertIn('versionCode = 149', apply)
        self.assertIn('versionName = "2.46"', apply)
        self.assertIn("release-notes-v2.44.txt", apply)
        self.assertIn("fix-firestore-sync-coalescing-v245.py", apply)
        self.assertIn("release-notes-v2.45.txt", apply)
        self.assertIn("fix-firestore-dirty-sync-v246.py.zlib.b64", apply)
        self.assertIn("release-notes-v2.46.txt", apply)

    def test_firestore_writes_one_note_at_a_time_and_pages_reads(self):
        patch = patch_source()
        for token in (
            "notesCollection.document(note.id).set(payload).awaitFirestoreTask()",
            "staleRemoteIds.chunked(40)",
            "cloudSyncMutex.lock()",
            "cloudSyncMutex.unlock()",
            "notesCollection.limit(1).get()",
            "orderBy(FieldPath.documentId()).limit(2)",
            "startAfter(lastRemoteDocument).limit(2)",
            "page.size() < 2",
        ):
            self.assertIn(token, patch)
        self.assertIn("notesCollection.document(note.id).set(payload).awaitFirestoreTask()", patch)

    def test_cloud_json_is_bounded_during_serialization(self):
        patch = patch_source()
        for token in (
            "CloudLimitedByteArrayOutputStream",
            "CLOUD_NOTE_MAX_JSON_BYTES = 350_000",
            "CLOUD_NOTE_IMAGE_BUDGET_CHARS = 160_000",
            "serializeCloudNoteBounded(note: Note, gson: Gson)",
            "CloudPayloadLimitExceeded",
            "encodedImageChars + encoded.length > CLOUD_NOTE_IMAGE_BUDGET_CHARS",
            "val json = cloudNote?.let { serializeCloudNoteBounded(it, gson) }",
        ):
            self.assertIn(token, patch)

    def test_workflow_checks_firestore_memory_guards_and_v244_artifacts(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "fix-firestore-write-memory-v244.py.zlib.b64",
            "CloudLimitedByteArrayOutputStream",
            "CLOUD_NOTE_MAX_JSON_BYTES = 350_000",
            "notesCollection.document(note.id).set(payload).awaitFirestoreTask()",
            "CLOUD_SYNC_DELETES_PER_CYCLE = 10",
            "notesCollection.orderBy(FieldPath.documentId()).limit(1)",
            "notesCollection.orderBy(FieldPath.documentId()).startAfter(lastRemoteDocument).limit(1)",
            "val deleteIds = staleRemoteIds.take(CLOUD_SYNC_DELETES_PER_CYCLE)",
            "versionCode = 149",
            'versionName = "2.46"',
            "EDM2.0-APK-v2.46",
            "EDM2.0-PROJETO-FONTE-v2.46",
        ):
            self.assertIn(token, workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
