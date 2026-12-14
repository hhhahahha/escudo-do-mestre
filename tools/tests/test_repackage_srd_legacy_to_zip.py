#!/usr/bin/env python3
"""Tests for the legacy SRD catalog source-label migration."""
from __future__ import annotations

import sys
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from repackage_srd_legacy_to_zip import normalize_legacy_source_aliases


class LegacySourceAliasMigrationTests(unittest.TestCase):
    def test_known_srd_display_alias_is_normalized_to_manifest_source(self) -> None:
        records = [
            {
                "id": "55-save-the-dying",
                "name": "Poupar os Moribundos",
                "source": "SRD 5.2.1 (2024), resumo mecânico em português",
                "description": "Texto que não pode ser alterado.",
            }
        ]
        normalized = normalize_legacy_source_aliases(records, "SRD 5.2.1")
        self.assertEqual(normalized[0]["source"], "SRD 5.2.1")
        self.assertEqual(normalized[0]["description"], records[0]["description"])
        self.assertEqual(records[0]["source"], "SRD 5.2.1 (2024), resumo mecânico em português")

    def test_known_combined_source_aliases_are_normalized(self) -> None:
        records = [{"id": "55-acid-bubble", "source": (
            "SRD 5.2.1, resumo mecânico em português; "
            "SRD 5.2.1 (2024), resumo mecânico em português"
        )}]
        normalized = normalize_legacy_source_aliases(records, "SRD 5.2.1")
        self.assertEqual(normalized[0]["source"], "SRD 5.2.1")

    def test_exact_basic_rules_source_alias_is_normalized(self) -> None:
        records = [{"id": "55-stone-shape", "source": "Basic Rules 2024 / SRD 5.2.1"}]
        normalized = normalize_legacy_source_aliases(records, "SRD 5.2.1")
        self.assertEqual(normalized[0]["source"], "SRD 5.2.1")

    def test_unknown_source_is_not_silently_rewritten(self) -> None:
        records = [{"id": "other", "source": "Outro suplemento"}]
        normalized = normalize_legacy_source_aliases(records, "SRD 5.2.1")
        self.assertEqual(normalized, records)


if __name__ == "__main__":
    unittest.main(verbosity=2)
