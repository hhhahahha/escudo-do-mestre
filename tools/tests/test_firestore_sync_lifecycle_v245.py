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
        self.assertIn("versionCode = 148", apply)
        self.assertIn('versionName = "2.45"', apply)
        self.assertIn("release-notes-v2.45.txt", apply)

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

    def test_workflow_checks_local_only_v246_after_historical_patches(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "fix-firestore-sync-coalescing-v245.py",
            "disable-firestore-auto-sync-v246.py.zlib.b64",
            "FirebaseAuth.getInstance(activeFirebaseApp)",
            "NoteStorage.writeNotes(",
            "Perfil e notas salvos neste aparelho",
            "versionCode = 150",
            'versionName = "2.47"',
            "EDM2.0-APK-v2.47",
            "EDM2.0-PROJETO-FONTE-v2.47",
            "path: EDM2.0-PROJETO-FONTE-v2.47.zip",
            "firebase-firestore",
            "Modo local-only perdeu recursos locais",
        ):
            self.assertIn(token, workflow)
        self.assertNotIn("Channel<CloudSnapshotRequest>(Channel.CONFLATED)", workflow)
        self.assertNotIn("Perfil salvo automaticamente na nuvem.", workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
