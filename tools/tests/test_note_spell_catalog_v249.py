#!/usr/bin/env python3
"""Regression tests for Fome de Hadar and Find Familiar note recognition."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
PATCH = ROOT / "overlay" / "fix-note-spell-catalog-v249.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.49.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"


class NoteSpellCatalogV249Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.spells = SPELLS.read_text(encoding="utf-8")
        cls.patch = PATCH.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")

    def test_both_familiar_names_resolve_to_the_same_canonical_identity(self):
        self.assertIn('"encontrarfamiliar" to "findfamiliar"', self.spells)
        self.assertIn('"convocarfamiliar" to "findfamiliar"', self.spells)
        self.assertIn('"5e-encontrar-familiar" to ("Find Familiar" to "Encontrar Familiar")', self.spells)
        self.assertIn('"55-encontrar-familiar" to ("Find Familiar" to "Encontrar Familiar")', self.spells)

    def test_hunger_of_hadar_exists_in_both_editions(self):
        start = self.spells.index("private fun auditedCoreSpellAdditions(")
        five_e = self.spells.index('"5e" -> listOf(', start)
        five_five = self.spells.index('"5.5e" -> listOf(', five_e)
        end = self.spells.index("\n}", five_five)
        core_five_e = self.spells[five_e:five_five]
        core_five_five = self.spells[five_five:end]

        self.assertIn('id = "5e-fome-de-hadar"', core_five_e)
        self.assertIn('id = "55-fome-de-hadar"', core_five_five)
        for token in (
            'level = 3',
            'range = "45 m"',
            'duration = "Concentração, até 1 minuto"',
            'classes = "Bruxo"',
            'englishName = "Hunger of Hadar"',
        ):
            with self.subTest(token=token):
                self.assertIn(token, core_five_e)
                self.assertIn(token, core_five_five)

        self.assertIn('areaOfEffect = "Esfera de 6 m de raio"', core_five_e)
        self.assertIn('areaOfEffect = "Esfera de Escuridão de 6 m de raio"', core_five_five)

    def test_edition_specific_upcasting_is_preserved(self):
        self.assertIn(
            'higherLevels = "Ambos os tipos de dano aumentam em 1d6 por nível do espaço acima do 3º."',
            self.spells,
        )
        self.assertIn(
            'higherLevels = "À sua escolha, o dano frio ou o dano ácido aumenta em 1d6 por nível do espaço acima do 3º."',
            self.spells,
        )

    def test_spell_aliases_and_catalog_are_checked_before_version_bump(self):
        for token in (
            '"encontrarfamiliar" to "findfamiliar"',
            '"convocarfamiliar" to "findfamiliar"',
            '"fomedahadar" to "hungerofhadar"',
            'id = "5e-fome-de-hadar"',
            'id = "55-fome-de-hadar"',
            "versionCode = 152",
            'versionName = "2.49"',
        ):
            with self.subTest(token=token):
                self.assertIn(token, self.patch)

    def test_v249_and_v250_overlay_order_and_current_release(self):
        self.assertIn('fix-note-spell-aliases-v248.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertIn('fix-note-spell-catalog-v249.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-aliases-v248.py"),
            self.apply.index("fix-note-spell-catalog-v249.py"),
        )
        self.assertIn("EDM2.0 v2.49", self.notes)
        self.assertIn("não é reescrito", self.notes)
        self.assertIn("fix-note-spell-catalog-v249.py", self.workflow)
        self.assertIn("fix-note-spell-aliases-v250.py", self.workflow)
        self.assertIn("fix-note-spell-coleric-smite-v251.py", self.workflow)
        self.assertIn("fix-note-share-title-only-v252.py", self.workflow)
        self.assertIn("fix-note-share-title-only-v252.py", self.workflow)
        self.assertIn("versionCode = 156", self.workflow)
        self.assertIn('versionName = "2.53"', self.workflow)
        self.assertIn("EDM2.0-APK-v2.53", self.workflow)
        self.assertIn("EDM2.0-PROJETO-FONTE-v2.53", self.workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
