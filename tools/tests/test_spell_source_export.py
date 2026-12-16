#!/usr/bin/env python3
"""Regression checks for source-by-source audit and optional D&D package UI."""
from __future__ import annotations

import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
SPELL_LIBRARY = ROOT / "overlay" / "SpellLibrary.kt"
PACKAGE_UI = ROOT / "overlay" / "OfficialSpellPackageSettings.kt"
PACKAGE_STORE = ROOT / "overlay" / "OfficialSpellPackage.kt"
INTEGRATION = ROOT / "overlay" / "integrate-official-spell-packages-v229.py"


class AuditedSpellSourceExportTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        cls.library = SPELL_LIBRARY.read_text(encoding="utf-8")
        cls.ui = PACKAGE_UI.read_text(encoding="utf-8")
        cls.store = PACKAGE_STORE.read_text(encoding="utf-8")
        cls.integration = INTEGRATION.read_text(encoding="utf-8")

    def test_exports_both_editions_from_embedded_audited_catalog(self) -> None:
        # Audit/export is a CI-only operation. The static catalog may remain in
        # source for audit tests, but must not be connected to production runtime.
        self.assertIn('listOf("5.5e", "5e").forEach { edition ->', self.library)
        self.assertIn("baseSpellCatalog(edition)", self.library)
        self.assertIn('baseSpellCatalog(edition).filter { spell -> !spell.custom }', self.library)
        self.assertIn("spell.source.isBlank()", self.library)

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

    def test_export_contains_per_source_and_per_edition_audit_reports(self) -> None:
        self.assertIn("AuditedSpellSourceAuditReport", self.library)
        self.assertIn("AuditedSpellEditionAuditReport", self.library)
        self.assertIn('ZipEntry("$editionKey/$auditFile")', self.library)
        self.assertIn('ZipEntry("$editionKey/audit.json")', self.library)
        self.assertIn('"missing-$field"', self.library)
        self.assertIn('"invalid-level"', self.library)
        self.assertIn('"duplicate-id"', self.library)
        self.assertIn('"edition-id-mismatch"', self.library)
        self.assertIn('"duplicate-name-in-source"', self.library)

    def test_audit_status_and_findings_remain_in_ci_export(self) -> None:
        self.assertIn("auditStatus = editionReport.status", self.library)
        self.assertIn("errorCount = errorCount", self.library)
        self.assertIn("warningCount = warningCount", self.library)
        self.assertIn("issues = issues", self.library)
        # The production package manager no longer renders the audit exporter.
        self.assertNotIn("Exportar magias auditadas", self.ui)
        self.assertNotIn("writeAuditedSpellSourceJsonZip", self.ui)

    def test_settings_manage_optional_libraries_without_embedded_catalog_export(self) -> None:
        self.assertIn("Bibliotecas de D&D", self.ui)
        self.assertIn('OfficialSpellPackageEditionSettings(edition = "5.5e")', self.ui)
        self.assertIn('OfficialSpellPackageEditionSettings(edition = "5e")', self.ui)
        self.assertNotIn('CreateDocument("application/zip")', self.ui)
        self.assertNotIn("Exportar JSONs por livro", self.ui)
        self.assertNotIn("writeAuditedSpellSourceJsonZip(it)", self.ui)
        self.assertNotIn(
            "import androidx.activity.compose.rememberLauncherForActivityResult",
            self.integration,
        )
        self.assertNotIn(
            "import androidx.activity.result.contract.ActivityResultContracts",
            self.integration,
        )

    def test_package_changes_invalidate_the_combined_picker_cache(self) -> None:
        self.assertIn(
            "internal fun invalidateSpellCollectionCatalogCache(edition: String)",
            self.integration,
        )
        self.assertIn(
            "invalidateSpellCollectionCatalogCache(edition)",
            self.store,
        )

    def test_runtime_library_uses_only_installed_packages_and_custom_spells(self) -> None:
        self.assertIn(
            "deduplicateSpellEntries((packagedCatalog ?: emptyList()) + customSpells)",
            self.integration,
        )
        self.assertIn(
            "deduplicateSpellEntries((OfficialSpellPackageStore.load(context, edition) ?: emptyList()) + customSpells)",
            self.integration,
        )
        self.assertNotIn(
            "baseSpellCatalog(edition) + (packagedCatalog ?: emptyList()) + customSpells",
            self.integration,
        )
        # The migration script keeps the old expression as a guarded replacement
        # anchor; the generated SpellLibrary.kt runtime source is checked by CI.
        self.assertIn(
            'old_catalog_line = "deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)"',
            self.integration,
        )
        self.assertIn("Biblioteca não instalada", self.integration)
        self.assertIn("Verificando os pacotes instalados...", self.integration)


if __name__ == "__main__":
    unittest.main(verbosity=2)
