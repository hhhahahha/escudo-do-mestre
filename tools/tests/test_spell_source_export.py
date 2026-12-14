#!/usr/bin/env python3
"""Regression checks for the in-app source-by-source JSON export."""
from __future__ import annotations

import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
SPELL_LIBRARY = ROOT / "overlay" / "SpellLibrary.kt"
PACKAGE_UI = ROOT / "overlay" / "OfficialSpellPackageSettings.kt"
INTEGRATION = ROOT / "overlay" / "integrate-official-spell-packages-v229.py"


class AuditedSpellSourceExportTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        cls.library = SPELL_LIBRARY.read_text(encoding="utf-8")
        cls.ui = PACKAGE_UI.read_text(encoding="utf-8")
        cls.integration = INTEGRATION.read_text(encoding="utf-8")

    def test_exports_both_editions_from_embedded_audited_catalog(self) -> None:
        self.assertIn('listOf("5.5e", "5e").forEach { edition ->', self.library)
        self.assertIn("baseSpellCatalog(edition)", self.library)
        self.assertIn("!spell.custom && spell.source.isNotBlank()", self.library)

    def test_groups_by_canonical_source_and_preserves_source_aliases(self) -> None:
        self.assertIn(
            ".groupBy { spell -> canonicalAuditedSpellSource(spell.source) }",
            self.library,
        )
        self.assertIn("sourceAliases = entries.map", self.library)
        self.assertIn('spell.copy(source = source)', self.library)

    def test_writes_a_json_file_and_index_for_each_edition(self) -> None:
        self.assertIn('ZipEntry("$editionKey/$relativeFile")', self.library)
        self.assertIn('ZipEntry("$editionKey/index.json")', self.library)
        self.assertIn("recordCount = recordCount", self.library)
        self.assertIn("publicationNote =", self.library)

    def test_settings_exposes_user_selected_zip_export(self) -> None:
        self.assertIn('CreateDocument("application/zip")', self.ui)
        self.assertIn("writeAuditedSpellSourceJsonZip(it)", self.ui)
        self.assertIn("Exportar JSONs por livro", self.ui)
        self.assertIn(
            "import androidx.activity.compose.rememberLauncherForActivityResult",
            self.integration,
        )
        self.assertIn(
            "import androidx.activity.result.contract.ActivityResultContracts",
            self.integration,
        )


if __name__ == "__main__":
    unittest.main(verbosity=2)
