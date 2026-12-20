#!/usr/bin/env python3
"""Regression checks for serialized Firestore writes in v2.45."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-firestore-sync-coalescing-v245.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

class FirestoreSyncLifecycleV245Tests(unittest.TestCase):
    def test_v245_patch_runs_after_v244_and_bumps_release(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn("fix-firestore-write-memory-v244.py.zlib.b64", apply)
        self.assertIn("fix-firestore-sync-coalescing-v245.py", apply)
        self.assertLess(apply.index("fix-firestore-write-memory-v244.py.zlib.b64"),
                        apply.index("fix-firestore-sync-coalescing-v245.py"))
        self.assertIn("versionCode = 149", apply)
        self.assertIn('versionName = "2.46"', apply)
        self.assertIn("release-notes-v2.45.txt", apply)
        self.assertIn("release-notes-v2.46.txt", apply)

    def test_patch_uses_non_cancellable_writes_and_a_conflated_worker(self):
        patch = PATCH.read_text(encoding="utf-8")
        for token in (
            "Channel.CONFLATED",
            "withContext(NonCancellable)",
            "cloudSnapshotRequests.trySend(request)",
            "val latestCloudNotes = rememberUpdatedState(notes)",
            "val latestCloudMarkers = rememberUpdatedState(savedMarkers)",
            "val localNotes = latestCloudNotes.value.toList()",
            "val localMarkers = latestCloudMarkers.value.toList()",
            "pushCloudSnapshot(request.uid, localNotes, localMarkers, request.version).join()",
            "cloudSnapshotBuildJob?.cancel()",
        ):
            self.assertIn(token, patch)
        self.assertIn("count != 3", patch)
        self.assertNotIn("notes: List<Note>", patch)
        self.assertNotIn("markers: List<String>", patch)

    def test_workflow_checks_runtime_guards_and_v245_artifacts(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "fix-firestore-sync-coalescing-v245.py",
            "Channel<CloudSnapshotRequest>(Channel.CONFLATED)",
            "withContext(NonCancellable) {",
            "val latestCloudNotes = rememberUpdatedState(notes)",
            "val latestCloudMarkers = rememberUpdatedState(savedMarkers)",
            "val localNotes = latestCloudNotes.value.toList()",
            "val localMarkers = latestCloudMarkers.value.toList()",
            "versionCode = 149",
            'versionName = "2.46"',
            "EDM2.0-APK-v2.46",
            "EDM2.0-PROJETO-FONTE-v2.46",
            "path: EDM2.0-PROJETO-FONTE-v2.46.zip",
            "printf '::add-mask::%s\\n' \"$STORE_PASSWORD\"",
            "printf '::add-mask::%s\\n' \"$KEY_ALIAS\"",
            "printf '::add-mask::%s\\n' \"$KEY_PASSWORD\"",
        ):
            self.assertIn(token, workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
