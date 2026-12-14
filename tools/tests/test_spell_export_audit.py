from __future__ import annotations

import json
import sys
import tempfile
import unittest
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from audit_spell_export import audit_archive, canonical


def sample_records(edition: str, source: str):
    prefix = "55" if edition == "5.5e" else "5e"
    return [{
        "id": f"{prefix}-spell-one",
        "name": "Magia de teste",
        "level": 1,
        "school": "Abjuração",
        "castingTime": "1 ação",
        "range": "Toque",
        "components": "V, S",
        "duration": "Instantânea",
        "classes": "Mago",
        "description": "Descrição de teste.",
        "mechanics": "Regra mecânica de teste.",
        "source": source,
        "custom": False,
    }]


def write_archive(path: Path, corrupt_source: bool = False):
    with zipfile.ZipFile(path, "w", compression=zipfile.ZIP_DEFLATED) as archive:
        for folder, edition in (("55e", "5.5e"), ("5e", "5e")):
            source = "Livro de Teste"
            records = sample_records(edition, source)
            if corrupt_source and edition == "5e":
                records[0]["source"] = "Outra Fonte"
            report = {
                "edition": edition,
                "source": source,
                "checkedRecords": 1,
                "errorCount": 0,
                "warningCount": 0,
                "status": "APROVADO",
                "issues": [],
            }
            index = {
                "edition": edition,
                "schemaVersion": 1,
                "recordCount": 1,
                "sourceCount": 1,
                "auditStatus": "APROVADO",
                "errorCount": 0,
                "warningCount": 0,
                "sources": [{
                    "source": source,
                    "sourceAliases": [source],
                    "file": "livro-de-teste.json",
                    "recordCount": 1,
                    "auditFile": "livro-de-teste.audit.json",
                    "auditStatus": "APROVADO",
                    "errorCount": 0,
                    "warningCount": 0,
                }],
            }
            edition_audit = {
                "edition": edition,
                "schemaVersion": 1,
                "checkedRecords": 1,
                "sourceCount": 1,
                "errorCount": 0,
                "warningCount": 0,
                "status": "APROVADO",
                "sources": [report],
            }
            for name, payload in (
                (f"{folder}/index.json", index),
                (f"{folder}/audit.json", edition_audit),
                (f"{folder}/livro-de-teste.json", records),
                (f"{folder}/livro-de-teste.audit.json", report),
            ):
                archive.writestr(name, json.dumps(payload, ensure_ascii=False))


class SpellExportAuditTests(unittest.TestCase):
    def test_canonicalizes_srd_source_aliases_by_rules_edition(self):
        self.assertEqual("SRD 5.1 (2014)", canonical("SRD 5.1, resumo mecânico em português"))
        self.assertEqual("SRD 5.1 (2014)", canonical("SRD 5.1"))
        self.assertEqual("SRD 5.2.1 (2024)", canonical("SRD 5.2.1, resumo em português"))
        self.assertEqual("SRD 5.2.1 (2024)", canonical("SRD 5.2.1 (2024)"))

    def test_accepts_valid_two_edition_archive(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "valid.zip"
            write_archive(path)
            result = audit_archive(path)
            self.assertEqual("APROVADO", result["status"])
            self.assertEqual(2, result["recordCount"])
            self.assertEqual(2, result["sourceCount"])
            self.assertEqual(0, result["errorCount"])

    def test_detects_source_mismatch_independently(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "invalid.zip"
            write_archive(path, corrupt_source=True)
            result = audit_archive(path)
            self.assertEqual("REPROVADO", result["status"])
            self.assertGreater(result["independentErrorCount"], 0)


if __name__ == "__main__":
    unittest.main()
