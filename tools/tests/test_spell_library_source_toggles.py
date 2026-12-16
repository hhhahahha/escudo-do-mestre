#!/usr/bin/env python3
"""Regression checks for per-source spell library switches."""
from __future__ import annotations
import unittest
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
LIBRARY = ROOT / "overlay" / "SpellLibrary.kt"
INTEGRATOR = ROOT / "overlay" / "integrate-spell-library-source-toggles.py"
APPLY = ROOT / "overlay" / "apply-update.sh"

class SpellLibrarySourceToggleTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.library = LIBRARY.read_text(encoding="utf-8")
        cls.integrator = INTEGRATOR.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")

    def test_switch_state_is_saved_per_edition(self):
        self.assertIn("disabled_spell_sources_", self.library)
        self.assertIn('if (edition == "5.5e") "55e" else "5e"', self.library)
        self.assertIn("putStringSet(key, disabled.toSet())", self.library)

    def test_reprints_remain_when_at_least_one_source_is_enabled(self):
        self.assertIn('source.split(";")', self.library)
        self.assertIn("reimpresso", self.library)
        self.assertIn("sources.any { source -> source !in disabledSources }", self.library)

    def test_custom_spells_are_never_filtered(self):
        self.assertIn("if (spell.custom) return true", self.library)
        self.assertIn("enabledBaseSpells + customSpells", self.integrator)

    def test_settings_use_individual_checkboxes_for_both_editions(self):
        self.assertIn("options.forEach { option ->", self.library)
        self.assertIn("Checkbox(", self.library)
        self.assertIn("setSpellLibrarySourceEnabled(", self.library)
        self.assertIn("D&D 5e • 2014", self.library)
        self.assertIn("D&D 5.5e • 2024", self.library)

    def test_picker_cache_is_invalidated_by_source_switches(self):
        self.assertIn("disabledSourcesKey", self.integrator)
        self.assertIn("rememberDisabledSpellSources(context, edition)", self.integrator)
        self.assertIn("loadSpellCollectionCatalog(appContext, edition, disabledSources)", self.integrator)
        self.assertIn("picker_state = source[edition_position:search_position]", self.integrator)

    def test_old_package_manager_is_removed_from_build(self):
        for marker in ("OfficialSpellPackageStore", "writeAuditedSpellSourceJsonZip", "ZipOutputStream", "application/zip"):
            self.assertNotIn(marker, self.library)
        self.assertIn("integrate-spell-library-source-toggles.py", self.apply)
        self.assertNotIn("integrate-official-spell-packages-v229.py", self.apply)

if __name__ == "__main__":
    unittest.main(verbosity=2)
