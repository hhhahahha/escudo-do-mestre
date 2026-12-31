#!/usr/bin/env python3
"""Regression tests for exact alternate Portuguese spell recognition in note lists."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
PATCH = ROOT / "overlay" / "fix-note-spell-aliases-v248.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.48.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"


class NoteSpellAliasesV248Tests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.spells = SPELLS.read_text(encoding="utf-8")
        cls.patch = PATCH.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")
        cls.notes = NOTES.read_text(encoding="utf-8")

    def test_three_note_spell_names_map_to_their_existing_catalog_identities(self):
        expected = {
            '"raiodaenfermidade" to "rayofsickness"': "Raio da Enfermidade → Raio Nauseante",
            '"praga" to "blight"': "Praga → Malogro",
            '"enervacao" to "enervation"': "Enervação → Drenar Vitalidade",
        }
        for token, label in expected.items():
            with self.subTest(spell=label):
                self.assertIn(token, self.spells)

    def test_recognition_index_publishes_canonical_english_identity(self):
        self.assertIn("identity, ", self.patch)
        self.assertIn("englishIdentity.orEmpty()) + translatedAliases)", self.patch)
        self.assertIn(
            "return (listOf(spell.name, spell.englishName.orEmpty(), identity, englishIdentity.orEmpty()) + translatedAliases)",
            self.workflow,
        )

    def test_patch_is_applied_after_v247_and_bumps_the_android_version(self):
        self.assertIn('duplicate-note-action-v247.py" "$MAIN" "$GRADLE"', self.apply)
        self.assertIn('fix-note-spell-aliases-v248.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("duplicate-note-action-v247.py"),
            self.apply.index("fix-note-spell-aliases-v248.py"),
        )
        self.assertIn("release-notes-v2.48.txt", self.apply)
        self.assertIn('fix-note-spell-catalog-v249.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-aliases-v248.py"),
            self.apply.index("fix-note-spell-catalog-v249.py"),
        )
        self.assertIn('fix-note-spell-aliases-v250.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-catalog-v249.py"),
            self.apply.index("fix-note-spell-aliases-v250.py"),
        )
        self.assertIn('fix-note-spell-coleric-smite-v251.py" "$SPELLS" "$GRADLE"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-aliases-v250.py"),
            self.apply.index("fix-note-spell-coleric-smite-v251.py"),
        )
        self.assertIn('fix-note-share-title-only-v252.py" "$PROJECT_DIR"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-coleric-smite-v251.py"),
            self.apply.index("fix-note-share-title-only-v252.py"),
        )
        self.assertIn('fix-note-share-title-only-v252.py" "$PROJECT_DIR"', self.apply)
        self.assertLess(
            self.apply.index("fix-note-spell-coleric-smite-v251.py"),
            self.apply.index("fix-note-share-title-only-v252.py"),
        )
        for token in (
            "versionCode = 157",
            'versionName = "2.54"',
            "EDM2.0-APK-v2.54",
            "EDM2.0-PROJETO-FONTE-v2.54",
        ):
            with self.subTest(token=token):
                self.assertIn(token, self.workflow)

    def test_build_validates_all_three_aliases_in_the_generated_catalog(self):
        for token in (
            '"praga" to "blight"',
            '"raiodaenfermidade" to "rayofsickness"',
            '"enervacao" to "enervation"',
            "Aliases de magias ausentes do catálogo",
        ):
            with self.subTest(token=token):
                self.assertIn(token, self.patch)
        self.assertIn("englishIdentity.orEmpty()", self.patch)

    def test_release_notes_preserve_note_text_and_spell_rules(self):
        self.assertIn("EDM2.0 v2.48", self.notes)
        self.assertIn("O texto original da nota não é alterado", self.notes)
        self.assertIn("não altera círculo, regras", self.notes)


if __name__ == "__main__":
    unittest.main(verbosity=2)
