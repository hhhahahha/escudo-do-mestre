#!/usr/bin/env python3
"""Regression tests for Ray of Sickness, Gentle Repose and Definhar (v2.53)."""
from collections import Counter
from pathlib import Path
import re
import unittest

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
PATCH = ROOT / "overlay" / "fix-note-spell-missing-entries-v253.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.53.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"

class MissingSpellEntriesV253Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.spells = SPELLS.read_text(encoding="utf-8")
        cls.patch = PATCH.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")
        a = cls.spells.index("private val spellIdentityAliases = mapOf(")
        b = cls.spells.index("\n)\n\nprivate fun spellIdentityKey", a)
        cls.alias_block = cls.spells[a:b]
        a = cls.spells.index("private val canonicalPtBrSpellNames")
        b = cls.spells.index("\n)\n\nprivate val explicitRitualSpellIds", a)
        cls.canonical_block = cls.spells[a:b]

    def record(self, spell_id):
        start = self.spells.index(f'id = "{spell_id}"')
        end = self.spells.index("\n        ),", start)
        return self.spells[start:end]

    def test_ray_of_sickness_exists_in_both_editions_with_distinct_rules(self):
        ray14 = self.record("5e-raio-da-doenca")
        ray24 = self.record("55-raio-da-doenca")
        self.assertIn('savingThrow = "Constituição;', ray14)
        self.assertIn("teste de resistência de Constituição", ray14)
        self.assertNotIn("savingThrow =", ray24)
        self.assertIn("fica Envenenado", ray24)
        self.assertIn("englishName = \"Ray of Sickness\"", ray14)
        self.assertIn("englishName = \"Ray of Sickness\"", ray24)

    def test_gentle_repose_exists_as_ritual_in_both_editions(self):
        repose14 = self.record("5e-repouso-gentil")
        repose24 = self.record("55-repouso-gentil")
        self.assertIn("ritual = true", repose14)
        self.assertIn("ritual = true", repose24)
        self.assertIn("pitada de sal", repose14)
        self.assertIn("duas moedas de cobre, consumidas", repose24)
        self.assertIn('classes = "Clérigo, Mago"', repose14)
        self.assertIn('classes = "Clérigo, Paladino, Mago"', repose24)

    def test_definhar_is_an_alias_not_a_duplicate_spell(self):
        self.assertIn('"definhar" to "blight"', self.alias_block)
        self.assertIn('"5e-malogro" to ("Blight" to "Malogro")', self.canonical_block)
        self.assertIn('"55-malogro" to ("Blight" to "Malogro")', self.canonical_block)
        self.assertIn('id = "5e-malogro"', self.spells)
        self.assertIn('id = "55-malogro"', self.spells)
        self.assertIn("A magia não afeta mortos-vivos nem constructos", self.record("5e-malogro"))
        self.assertIn("falha automaticamente", self.record("55-malogro"))
        self.assertNotIn('id = "5e-definhar"', self.spells)
        self.assertNotIn('id = "55-definhar"', self.spells)

    def test_user_names_resolve_to_the_spell_identities(self):
        expected = {
            "raiodadoenca": "rayofsickness",
            "repousogentil": "gentlerepose",
            "repousotranquilo": "gentlerepose",
            "definhar": "blight",
        }
        aliases = dict(re.findall(r'^\s*"([^"]+)"\s+to\s+"([^"]+)"', self.alias_block, re.MULTILINE))
        for key, value in expected.items():
            with self.subTest(key=key):
                self.assertEqual(aliases.get(key), value)

    def test_identity_maps_have_no_duplicate_keys(self):
        alias_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+"[^"]+"', self.alias_block, re.MULTILINE)
        canonical_keys = re.findall(r'^\s*"([^"]+)"\s+to\s+\(', self.canonical_block, re.MULTILINE)
        self.assertEqual(sorted(k for k,n in Counter(alias_keys).items() if n > 1), [])
        self.assertEqual(sorted(k for k,n in Counter(canonical_keys).items() if n > 1), [])

    def test_v253_patch_and_ci_are_integrated_after_v252(self):
        self.assertIn('fix-note-share-title-only-v252.py" "$PROJECT_DIR"', self.apply)
        self.assertIn('fix-note-spell-missing-entries-v253.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(self.apply.index("fix-note-share-title-only-v252.py"), self.apply.index("fix-note-spell-missing-entries-v253.py"))
        self.assertIn("EDM2.0 v2.53", self.notes)
        self.assertIn("fix-note-cover-image-quality-v254.py", self.workflow)
        for token in ("fix-note-spell-missing-entries-v253.py","versionCode = 157",'versionName = "2.54"',"EDM2.0-APK-v2.54","EDM2.0-PROJETO-FONTE-v2.54"):
            with self.subTest(token=token):
                self.assertIn(token, self.workflow)

if __name__ == "__main__":
    unittest.main(verbosity=2)
