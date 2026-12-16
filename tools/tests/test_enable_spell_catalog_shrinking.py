#!/usr/bin/env python3
"""Tests for enabling release-time R8 shrinking of the optional spell catalog."""
from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from enable_spell_catalog_shrinking import enable_catalog_shrinking


class EnableCatalogShrinkingTests(unittest.TestCase):
    def _assert_release_is_shrunk(self, gradle: Path) -> None:
        enable_catalog_shrinking(gradle)
        source = gradle.read_text(encoding="utf-8")
        self.assertIn("isMinifyEnabled = true", source)
        self.assertIn('"proguard-rules.pro"', source)
        rules = (gradle.parent / "proguard-rules.pro").read_text(encoding="utf-8")
        self.assertIn("LibrarySpell", rules)
        self.assertIn("ActiveOfficialSpellPackage", rules)

    def test_enables_direct_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text(
                'android {\n    buildTypes {\n        release {\n'
                '            isMinifyEnabled = false\n'
                '            signingConfig = signingConfigs.getByName("release")\n'
                '        }\n    }\n}\n',
                encoding="utf-8",
            )
            self._assert_release_is_shrunk(gradle)

    def test_enables_get_by_name_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text(
                'android {\n    buildTypes {\n        getByName("release") {\n'
                '            isMinifyEnabled = false\n'
                '        }\n    }\n}\n',
                encoding="utf-8",
            )
            self._assert_release_is_shrunk(gradle)

    def test_enables_create_release_block(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "app" / "build.gradle.kts"
            gradle.parent.mkdir(parents=True)
            gradle.write_text(
                'android {\n    buildTypes {\n        create("release") {\n'
                '            signingConfig = signingConfigs.getByName("release")\n'
                '        }\n    }\n}\n',
                encoding="utf-8",
            )
            self._assert_release_is_shrunk(gradle)

    def test_is_idempotent(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            gradle = Path(temporary) / "build.gradle.kts"
            gradle.write_text(
                'android { buildTypes { getByName("release") { isMinifyEnabled = false } } }\n',
                encoding="utf-8",
            )
            self._assert_release_is_shrunk(gradle)
            first = gradle.read_text(encoding="utf-8")
            enable_catalog_shrinking(gradle)
            self.assertEqual(first, gradle.read_text(encoding="utf-8"))
            self.assertEqual(
                1,
                gradle.read_text(encoding="utf-8").count('"proguard-rules.pro"'),
            )


if __name__ == "__main__":
    unittest.main(verbosity=2)
