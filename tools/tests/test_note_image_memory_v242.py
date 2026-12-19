#!/usr/bin/env python3
"""Regression checks for the v2.42 note-image lifecycle safeguards."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-note-image-memory-v242.py.zlib.b64"
APPLY = ROOT / "overlay" / "apply-update.sh"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

class NoteImageMemoryV242Tests(unittest.TestCase):
    def test_v242_patch_is_applied_after_v241(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn('fix-note-image-memory-v241.py' , apply)
        self.assertIn('fix-note-image-memory-v242.py.zlib.b64' , apply)
        self.assertLess(apply.index('fix-note-image-memory-v241.py'), apply.index('fix-note-image-memory-v242.py.zlib.b64'))
        self.assertIn('"$PROJECT_DIR/app/src/main/res/values/ids.xml"', apply)

    def test_patch_contains_lifecycle_cancellation_and_exit_diagnostics(self):
        import base64, zlib
        patch = zlib.decompress(base64.b64decode(PATCH.read_text(encoding="ascii"))).decode("utf-8")
        for token in (
            "private object AppCrashDiagnostics",
            "ApplicationExitInfo.REASON_LOW_MEMORY",
            "getHistoricalProcessExitReasons",
            "Thread.setDefaultUncaughtExceptionHandler",
            "private class PendingCoverImageLoad",
            "FutureTask<Unit>",
            "coverImageExecutor.remove(task)",
            "releaseCoverImageView(imageView)",
            "cover_image_layout_listener",
            "cover_image_pending_layout",
            "Note cards intentionally avoid decoding paper-background images",
            "Weakly retain pending box thumbnail spans",
            "editorReference.get()",
        ):
            self.assertIn(token, patch)

    def test_workflow_builds_v244_and_checks_runtime_safeguards(self):
        workflow = WORKFLOW.read_text(encoding="utf-8")
        for token in (
            "fix-note-image-memory-v242.py.zlib.b64",
            "private object AppCrashDiagnostics",
            "getHistoricalProcessExitReasons",
            "private class PendingCoverImageLoad",
            "releaseCoverImageView(imageView)",
            "cover_image_layout_listener",
            "cover_image_pending_layout",
            "versionCode = 147",
            'versionName = "2.44"',
            "EDM2.0-APK-v2.44",
        ):
            self.assertIn(token, workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
