#!/usr/bin/env python3
"""Regression tests for bounded image memory in the note editor."""

from __future__ import annotations

import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PATCH = ROOT / "overlay" / "fix-note-image-memory-v240.py"
APPLY = ROOT / "overlay" / "apply-update.sh"


class NoteImageMemoryTests(unittest.TestCase):
    def test_overlay_runs_after_existing_v234_image_safeguards(self):
        apply = APPLY.read_text(encoding="utf-8")
        self.assertIn('fix-note-cover-delete-stability-v234.py" "$MAIN"', apply)
        self.assertIn('fix-note-image-memory-v240.py" "$MAIN"', apply)
        self.assertLess(
            apply.index('fix-note-cover-delete-stability-v234.py" "$MAIN"'),
            apply.index('fix-note-image-memory-v240.py" "$MAIN"'),
        )
        self.assertLess(
            apply.index('fix-note-image-memory-v240.py" "$MAIN"'),
            apply.index('performance-autosave-v236.py.zlib.b64'),
        )

    def test_patch_reduces_parallel_decodes_cache_budgets_and_decode_sizes(self):
        fixture = """\
private val coverImageExecutor = Executors.newFixedThreadPool(2) { runnable ->
    Thread(runnable, "escudo-cover-image").apply {
        isDaemon = true
        priority = Thread.NORM_PRIORITY - 1
    }
}
private val coverBitmapCache: LruCache<String, Bitmap> by lazy {
    val maxKb = minOf(8 * 1024, (Runtime.getRuntime().maxMemory() / 32L / 1024L).toInt())
}
private val firstCache = object : LruCache<String, Bitmap>(2 * 1024) {}
private val secondCache = object : LruCache<String, Bitmap>(2 * 1024) {}
private fun inlineImageBounds() {
    val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1536)
}
private fun coverImageBounds() {
    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 1024)
}
private val imageAspectRatioCache: LruCache<String, Float> by lazy {
    object : LruCache<String, Float>(128) {}
}
private fun profileImage() = decodeSampledProfileImage(context, uri, 768)
private fun profileCrop() = decodeSampledProfileImage(context, uri, 2048)
override fun onTrimMemory(level: Int) {}
"""
        with tempfile.TemporaryDirectory() as directory:
            source = Path(directory) / "MainActivity.kt"
            source.write_text(fixture, encoding="utf-8")

            first = subprocess.run(
                [sys.executable, str(PATCH), str(source)],
                check=True,
                capture_output=True,
                text=True,
            )
            hardened = source.read_text(encoding="utf-8")
            self.assertIn("Executors.newSingleThreadExecutor", hardened)
            self.assertEqual(hardened.count("LruCache<String, Bitmap>(1 * 1024)"), 2)
            self.assertIn("minOf(4 * 1024", hardened)
            self.assertIn("maxMemory() / 64L", hardened)
            self.assertIn("coerceIn(72, 1024)", hardened)
            self.assertIn("coerceIn(256, 768)", hardened)
            self.assertIn("LruCache<String, Float>(96)", hardened)
            self.assertIn("decodeSampledProfileImage(context, uri, 512)", hardened)
            self.assertIn("decodeSampledProfileImage(context, uri, 1024)", hardened)
            self.assertIn("already applied", (first.stdout + first.stderr).lower())

            # A second overlay pass must be harmless.
            second = subprocess.run(
                [sys.executable, str(PATCH), str(source)],
                check=True,
                capture_output=True,
                text=True,
            )
            self.assertIn("already applied", (second.stdout + second.stderr).lower())
            self.assertEqual(hardened, source.read_text(encoding="utf-8"))

    def test_patch_requires_the_existing_memory_safeguards(self):
        with tempfile.TemporaryDirectory() as directory:
            source = Path(directory) / "MainActivity.kt"
            source.write_text("class MainActivity", encoding="utf-8")
            result = subprocess.run(
                [sys.executable, str(PATCH), str(source)],
                capture_output=True,
                text=True,
            )
            self.assertNotEqual(result.returncode, 0)
            self.assertIn("base v2.34 image-memory safeguard is missing", result.stderr)


if __name__ == "__main__":
    unittest.main(verbosity=2)
