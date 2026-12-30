#!/usr/bin/env python3
"""Regression tests for Wrathful Smite and the Paladin note spell list."""
from collections import Counter
from pathlib import Path
import re
import unittest

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
PATCH = ROOT / "overlay" / "fix-note-spell-coleric-smite-v251.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.51.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"


class ColericSmiteV251Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.spells = SPELLS.read_text(encoding="utf-8")
        cls.patch = PATCH.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")

        alias_start = cls.spells.index("private val spellIdentityAliases = mapOf(")
        alias_end = cls.spells.index("\n)\n\nprivate fun spellIdentityKey", alias_start)
        cls.alias_block = cls.spells[alias_start:alias_end]
        cls.aliases = dict(re.findall(r'^\s*"([^"]+)"\s+to\s+"([^"]+)"', cls.alias_block, re.MULTILINE))

        canonical_start = cls.spells.index("private val canonicalPtBrSpellNames")
        canonical_end = cls.spells.index("\n)\n\nprivate val explicitRitualSpellIds", canonical_start)
        cls.canonical_block = cls.spells[canonical_start:canonical_end]

    def test_both_editions_have_separate_wrathful_smite_records(self):
        self.assertIn('p(\n            "5e-golpe-colerico"', self.spells)
        self.assertIn('id = "55-golpe-colerico"', self.spells)
        self.assertIn('"5e-golpe-colerico" to ("Wrathful Smite" to "Destruição Colérica")', self.canonical_block)
        self.assertIn('"55-golpe-colerico" to ("Wrathful Smite" to "Destruição Colérica")', self.canonical_block)

    def test_2014_rules_are_preserved(self):
        start = self.spells.index('p(\n            "5e-golpe-colerico"')
        end = self.spells.index("\n        ),", start) + len("\n        ),")
        spell = self.spells[start:end]
        self.assertIn('"Destruição Colérica", 1, "Evocação"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('damage = "1d6 de dano psíquico adicional"', spell)
        self.assertIn('save = "Sabedoria; falha: o alvo fica Amedrontado"', spell)

    def test_2024_rules_match_revised_wrathful_smite(self):
        start = self.spells.index('id = "55-golpe-colerico"')
        end = self.spells.index("\n        ),", start) + len("\n        ),")
        spell = self.spells[start:end]
        for token in (
            'school = "Necromancia"',
            'castingTime = "Ação Bônus, imediatamente após acertar uma criatura com uma arma corpo a corpo ou um Ataque Desarmado"',
            'range = "Pessoal"',
            'components = "V"',
            'duration = "1 minuto"',
            'classes = "Paladino"',
            'damageOrHealing = "1d6 de dano necrótico adicional."',
            'savingThrow = "Sabedoria; falha: o alvo fica Amedrontado."',
            "source = \"Player's Handbook (2024), p. 343\"",
            'higherLevels = "O dano necrótico aumenta em 1d6 por nível do espaço acima do 1º."',
            'englishName = "Wrathful Smite"',
        ):
            with self.subTest(token=token):
                self.assertIn(token, spell)
        self.assertNotIn("Concentração", spell)
        self.assertIn("Ao final de cada um dos turnos dele", spell)

    def test_both_portuguese_names_recognize_the_same_spell(self):
        self.assertEqual(self.aliases.get("golpecolerico"), "wrathfulsmite")
        self.assertEqual(self.aliases.get("destruicaocolerica"), "wrathfulsmite")

    def test_other_spells_in_the_paladin_note_are_still_in_the_catalog(self):
        expected_ids = (
            "55-bencao",
            "55-comando",
            "55-curar-ferimentos",
            "55-favor-divino",
            "55-escudo-fe",
            "55-golpe-trovejante",
            "55-perdicao",
            "55-marca-do-cacador",
        )
        for spell_id in expected_ids:
            with self.subTest(spell_id=spell_id):
                self.assertIn(f'"{spell_id}"', self.spells)
        self.assertEqual(self.aliases.get("golpetrovejante"), "thunderoussmite")

    def test_alias_and_canonical_maps_have_no_duplicate_keys(self):
        alias_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+"[^"]+"', self.alias_block, re.MULTILINE)
        canonical_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+\(', self.canonical_block, re.MULTILINE)
        self.assertEqual(sorted(key for key, count in Counter(alias_keys).items() if count > 1), [])
        self.assertEqual(sorted(key for key, count in Counter(canonical_keys).items() if count > 1), [])

    def test_v251_overlay_and_ci_are_integrated_after_v250(self):
        self.assertIn('fix-note-spell-aliases-v250.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertIn('fix-note-spell-coleric-smite-v251.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-aliases-v250.py"),
            self.apply.index("fix-note-spell-coleric-smite-v251.py"),
        )
        self.assertIn("EDM2.0 v2.51", self.notes)
        self.assertIn("fix-note-spell-coleric-smite-v251.py", self.workflow)
        self.assertIn("fix-note-share-title-only-v252.py", self.workflow)
        self.assertIn("fix-note-share-title-only-v252.py", self.workflow)
        self.assertIn("versionCode = 155", self.workflow)
        self.assertIn('versionName = "2.52"', self.workflow)
        self.assertIn("EDM2.0-APK-v2.52", self.workflow)
        self.assertIn("EDM2.0-PROJETO-FONTE-v2.52", self.workflow)


if __name__ == "__main__":
    unittest.main(verbosity=2)
