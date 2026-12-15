#!/usr/bin/env python3
"""Regression tests: release builds stay unminified until catalog extraction is safe."""
from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from enable_spell_catalog_shrinking import disable_release_minification


class ReleaseMinificationSafetyTests(unittest.TestCase):
    def _assert_release_is_unminified(self, gradle: Path) -> None:
        disable_release_minification(gradle)
        source = gradle.read_text(encoding="utf-8")
        self.assertIn("isMinifyEnabled = false", source)
        self.assertNotIn("proguardFiles(", source)

    def test_disables_direct_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text('android { buildTypes { release { isMinifyEnabled = true } } }', encoding="utf-8")
            self._assert_release_is_unminified(gradle)

    def test_disables_get_by_name_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text('android { buildTypes { getByName("release") { isMinifyEnabled = true; proguardFiles("rules.pro") } } }', encoding="utf-8")
            self._assert_release_is_unminified(gradle)

    def test_disables_create_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text('android { buildTypes { create("release") { } } }', encoding="utf-8")
            self._assert_release_is_unminified(gradle)

    def test_is_idempotent(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "build.gradle.kts"
            gradle.write_text('android { buildTypes { getByName("release") { isMinifyEnabled = true } } }', encoding="utf-8")
            self._assert_release_is_unminified(gradle)
            first = gradle.read_text(encoding="utf-8")
            disable_release_minification(gradle)
            self.assertEqual(first, gradle.read_text(encoding="utf-8"))


if __name__ == "__main__":
    unittest.main(verbosity=2)
