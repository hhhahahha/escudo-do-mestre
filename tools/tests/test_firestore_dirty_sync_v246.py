#!/usr/bin/env python3
"""Regression checks for differential, backpressured Firestore sync in v2.46."""
from pathlib import Path
import base64
import unittest
import zlib

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-firestore-dirty-sync-v246.py.zlib.b64"
CONTINUATION_PATCH = ROOT / "overlay" / "fix-firestore-sync-continuation-v246.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"


def patch_source() -> str:
    encoded = PATCH.read_text(encoding="ascii").strip()
    compressed = base64.b64decode(encoded, validate=True)
    return zlib.decompress(compressed).decode("utf-8")


class FirestoreDirtySyncV246Tests(unittest.TestCase):
    def test_compressed_patch_is_complete_base64_and_valid_zlib(self):
        encoded = PATCH.read_text(encoding="ascii").strip()
        self.assertGreater(len(encoded), 0)
        self.assertEqual(len(encoded) % 4, 0, "v2.46 patch Base64 was truncated")
        compressed = base64.b64decode(encoded, validate=True)
        source = zlib.decompress(compressed).decode("utf-8")
        self.assertIn("CLOUD_SYNC_NOTES_PER_CYCLE", source)

    def test_incremental_patch_runs_after_v245_and_bumps_release(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn("fix-firestore-sync-coalescing-v245.py", apply)
        self.assertIn("fix-firestore-dirty-sync-v246.py.zlib.b64", apply)
        self.assertLess(
            apply.index("fix-firestore-sync-coalescing-v245.py"),
            apply.index("fix-firestore-dirty-sync-v246.py.zlib.b64"),
        )
        self.assertIn("versionCode = 149", apply)
        self.assertIn('versionName = "2.46"', apply)
        self.assertIn("release-notes-v2.46.txt", apply)
        self.assertIn("fix-firestore-sync-continuation-v246.py", apply)
        self.assertLess(
            apply.index("fix-firestore-dirty-sync-v246.py.zlib.b64"),
            apply.index("fix-firestore-sync-continuation-v246.py"),
        )

    def test_continuation_queues_latest_version_without_forward_reference(self):
        continuation = CONTINUATION_PATCH.read_text(encoding="utf-8")
        self.assertIn("cloudSnapshotRequests.trySend(nextRequest)", continuation)
        self.assertIn("cloudWriteVersion.get()", continuation)
        self.assertIn("source = source.replace(old, new, 1)", continuation)
        self.assertIn("writer = source[start:end]", continuation)
        self.assertIn('if "scheduleCloudSnapshot(uid)" in writer', continuation)

    def test_patch_skips_unchanged_notes_and_limits_each_sync_cycle(self):
        patch = patch_source()
        for token in (
            "CLOUD_SYNC_NOTES_PER_CYCLE = 2",
            "CLOUD_SYNC_DELETES_PER_CYCLE = 10",
            "private data class CloudNoteSyncStamp(",
            "val pendingNotes = localNotes.withIndex().filter",
            "val notesForThisCycle = pendingNotes.take(CLOUD_SYNC_NOTES_PER_CYCLE)",
            "remote.updatedAt < currentVersion",
            "remote.position != indexed.index",
            "withContext(NonCancellable)",
            "cloudRemoteNoteStamps[note.id] = CloudNoteSyncStamp(syncUpdatedAt, index)",
            "cloudRemoteMarkersJson",
            "delay(1_200)",
            "if (firebaseAuth.currentUser?.uid == uid) scheduleCloudSnapshot(uid)",
            "notesCollection.orderBy(FieldPath.documentId()).limit(1)",
            "notesCollection.orderBy(FieldPath.documentId()).startAfter(lastRemoteDocument).limit(1)",
            "local.updatedAt == cloud.updatedAt && local.copy(updatedAt = cloud.updatedAt) != cloud",
        ):
            self.assertIn(token, patch)
        self.assertIn("Old second remote-ID scan remains inside pushCloudSnapshot.", patch)
        self.assertIn("Two-document cloud paging remains after v2.46 patch.", patch)

    def test_workflow_checks_incremental_sync_and_v246_artifacts(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "fix-firestore-dirty-sync-v246.py.zlib.b64",
            "CLOUD_SYNC_NOTES_PER_CYCLE = 2",
            "CLOUD_SYNC_DELETES_PER_CYCLE = 10",
            "private data class CloudNoteSyncStamp(",
            "val notesForThisCycle = pendingNotes.take(CLOUD_SYNC_NOTES_PER_CYCLE)",
            "cloudRemoteNoteStamps.putAll(cloudLoad.second)",
            "remote.position != indexed.index",
            "cloudSnapshotRequests.trySend(nextRequest)",
            "val nextRequest = CloudSnapshotRequest(",
            "version = cloudWriteVersion.get()",
            "versionCode = 149",
            'versionName = "2.46"',
            "EDM2.0-APK-v2.46",
            "EDM2.0-PROJETO-FONTE-v2.46",
            "path: EDM2.0-PROJETO-FONTE-v2.46.zip",
        ):
            self.assertIn(token, workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
