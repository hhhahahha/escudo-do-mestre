#!/usr/bin/env python3
"""Regression tests for build_spell_package.py."""
from __future__ import annotations

import zipfile
import json
import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from build_spell_package import PackageBuildError, build_package


def sample_spell(spell_id: str = "55-sample", source: str = "Livro Básico") -> dict:
    return {
        "id": spell_id,
        "name": "Magia de teste",
        "level": 1,
        "school": "Abjuração",
        "castingTime": "1 ação",
        "range": "Toque",
        "components": "V, S",
        "duration": "Instantânea",
        "classes": "Mago",
        "description": "Registro sintético usado somente em teste automatizado.",
        "source": source,
        "custom": False,
    }


class BuildSpellPackageTests(unittest.TestCase):
    def setUp(self) -> None:
        self.temporary = tempfile.TemporaryDirectory()
        self.root = Path(self.temporary.name)
        self.input_path = self.root / "input.json"
        self.output_root = self.root / "packages"

    def tearDown(self) -> None:
        self.temporary.cleanup()

    def write_input(self, spells: list[dict]) -> None:
        self.input_path.write_text(
            json.dumps(spells, ensure_ascii=False), encoding="utf-8"
        )

    def build(self, spells: list[dict] | None = None, **overrides):
        self.write_input(spells or [sample_spell()])
        args = {
            "input_json": self.input_path,
            "output_root": self.output_root,
            "edition": "5.5e",
            "package_id": "phb-2024",
            "title": "Livro Básico 2024",
            "source": "Livro Básico",
            "version": "1.0.0",
            "repository": "hhhahahha/escudo-do-mestre",
            "attribution_file": None,
        }
        args.update(overrides)
        return build_package(**args)

    def test_builds_versioned_package_and_manifest(self) -> None:
        result = self.build()
        with zipfile.ZipFile(Path(result["catalog"]), "r") as archive:
            self.assertEqual(archive.namelist(), ["catalog.json"])
            decoded = json.loads(archive.read("catalog.json").decode("utf-8"))
        self.assertEqual(decoded[0]["id"], "55-sample")

        manifest = json.loads(Path(result["manifest"]).read_text(encoding="utf-8"))
        self.assertEqual(manifest["packageId"], "phb-2024")
        self.assertEqual(manifest["recordCount"], 1)
        self.assertEqual(manifest["schemaVersion"], 2)
        self.assertEqual(manifest["sha256"], result["sha256"])
        self.assertTrue(
            manifest["packageUrl"].endswith("/phb-2024/1.0.0/catalog.zip")
        )

    def test_rebuild_is_deterministic(self) -> None:
        first = self.build()
        first_bytes = Path(first["catalog"]).read_bytes()
        second = self.build()
        second_bytes = Path(second["catalog"]).read_bytes()
        self.assertEqual(first_bytes, second_bytes)
        self.assertEqual(first["sha256"], second["sha256"])

    def test_index_preserves_other_packages(self) -> None:
        self.build()
        other_input = self.root / "other.json"
        other_input.write_text(
            json.dumps([sample_spell("55-other", source="Xanathar")]),
            encoding="utf-8",
        )
        build_package(
            input_json=other_input,
            output_root=self.output_root,
            edition="5.5e",
            package_id="xanathars",
            title="Xanathar",
            source="Xanathar",
            version="1.0.0",
        )
        index = json.loads(
            (self.output_root / "55e" / "index.json").read_text(encoding="utf-8")
        )
        self.assertEqual(
            {entry["packageId"] for entry in index["packages"]},
            {"phb-2024", "xanathars"},
        )

    def test_rejects_duplicate_ids(self) -> None:
        with self.assertRaisesRegex(PackageBuildError, "ID duplicado"):
            self.build([sample_spell(), sample_spell()])

    def test_rejects_mixed_sources(self) -> None:
        with self.assertRaisesRegex(PackageBuildError, "não à fonte selecionada"):
            self.build([sample_spell(source="Outro Suplemento")])

    def test_rejects_custom_spells(self) -> None:
        custom = sample_spell()
        custom["custom"] = True
        with self.assertRaisesRegex(PackageBuildError, "personalizadas"):
            self.build([custom])

    def test_rejects_wrong_edition_ids(self) -> None:
        with self.assertRaisesRegex(PackageBuildError, "exclusivo de 2024"):
            self.build(
                [sample_spell("55-wrong")],
                edition="5e",
                package_id="phb-2014",
                title="Livro Básico 2014",
            )

    def test_rejects_same_version_with_different_data(self) -> None:
        self.build()
        changed = sample_spell()
        changed["description"] = "Texto diferente na mesma versão."
        with self.assertRaisesRegex(PackageBuildError, "já existe com conteúdo diferente"):
            self.build([changed])

    def test_separates_editions(self) -> None:
        self.build()
        self.build(
            [sample_spell("5e-sample")],
            edition="5e",
            package_id="phb-2014",
            title="Livro Básico 2014",
        )
        self.assertTrue((self.output_root / "55e" / "index.json").is_file())
        self.assertTrue((self.output_root / "5e" / "index.json").is_file())


if __name__ == "__main__":
    unittest.main(verbosity=2)
