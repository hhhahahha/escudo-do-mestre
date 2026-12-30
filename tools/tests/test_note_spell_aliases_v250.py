#!/usr/bin/env python3
"""Regression tests for Thorn Whip and cross-edition cantrip aliases."""
from collections import Counter
from pathlib import Path
import re
import unittest
import importlib.util
import tempfile

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
PATCH = ROOT / "overlay" / "fix-note-spell-aliases-v250.py"
APPLY = ROOT / "overlay" / "apply-update.sh"
NOTES = ROOT / "overlay" / "release-notes-v2.50.txt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"


class NoteSpellAliasesV250Tests(unittest.TestCase):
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

    def test_thorn_whip_exists_as_two_separate_edition_records(self):
        start = self.spells.index("private fun auditedCoreSpellAdditions(")
        five_e = self.spells.index('"5e" -> listOf(', start)
        five_five = self.spells.index('"5.5e" -> listOf(', five_e)
        end = self.spells.index("\n}", five_five)
        records_2014 = self.spells[five_e:five_five]
        records_2024 = self.spells[five_five:end]

        self.assertIn('id = "5e-chicote-de-espinhos"', records_2014)
        self.assertIn('id = "55-chicote-de-espinhos"', records_2024)
        for token in (
            'level = 0',
            'school = "Transmutação"',
            'castingTime = "1 ação"',
            'range = "9 m"',
            'duration = "Instantânea"',
            'attack = "Ataque mágico corpo a corpo"',
            'englishName = "Thorn Whip"',
        ):
            with self.subTest(token=token):
                self.assertIn(token, records_2014)
                self.assertIn(token, records_2024)

        self.assertIn('classes = "Druida, Artífice"', records_2014)
        self.assertIn('classes = "Druida"', records_2024)
        self.assertIn("Se for Grande ou menor, você o puxa até 3 m em sua direção.", records_2014)
        self.assertIn("Se for Grande ou menor, você o puxa até 3 m em sua direção.", records_2024)
        self.assertIn('"Player\'s Handbook (2014); Tasha\'s Cauldron of Everything"', records_2014)
        self.assertIn('"Player\'s Handbook (2024), p. 333"', records_2024)

    def test_thorn_whip_and_cross_edition_variants_share_canonical_identities(self):
        expected = {
            "chicotedeespinhos": "thornwhip",
            "rajadamistica": "eldritchblast",
            "raiomistico": "eldritchblast",
            "globosdeluz": "dancinglights",
            "luzesdancantes": "dancinglights",
            "produzirchamas": "produceflame",
            "criarchamas": "produceflame",
            "consertar": "mending",
            "reparar": "mending",
            "ataquecerteiro": "truestrike",
            "golpecerteiro": "truestrike",
            "jatovenenoso": "poisonspray",
            "rajadadeveneno": "poisonspray",
            "artedruidica": "druidcraft",
            "druidismo": "druidcraft",
            "vinculotelepatico": "telepathicbond",
            "vinculotelepaticoderary": "telepathicbond",
        }
        for note_name, identity in expected.items():
            with self.subTest(note_name=note_name):
                self.assertEqual(self.aliases.get(note_name), identity)

    def test_canonical_english_names_are_available_for_both_editions(self):
        canonical_start = self.spells.index("private val canonicalPtBrSpellNames")
        canonical_end = self.spells.index("\n)\n\nprivate val explicitRitualSpellIds", canonical_start)
        canonical = self.spells[canonical_start:canonical_end]
        for token in (
            '"5e-chicote-de-espinhos" to ("Thorn Whip" to "Chicote de Espinhos")',
            '"55-chicote-de-espinhos" to ("Thorn Whip" to "Chicote de Espinhos")',
            '"5e-rajada-mistica" to ("Eldritch Blast" to "Rajada Mística")',
            '"55-rajada-mistica" to ("Eldritch Blast" to "Raio Místico")',
            '"5e-ataque-certeiro" to ("True Strike" to "Ataque Certeiro")',
            '"5e-consertar" to ("Mending" to "Consertar")',
            '"55-consertar" to ("Mending" to "Reparar")',
            '"55-druidismo" to ("Druidcraft" to "Druidismo")',
        ):
            with self.subTest(token=token):
                self.assertIn(token, canonical)

        keys = re.findall(r'^\s*"([^"]+)"\s+to\s+\(', canonical, re.MULTILINE)
        duplicates = sorted(key for key, count in Counter(keys).items() if count > 1)
        self.assertEqual(duplicates, [])

    def test_v250_overlay_and_ci_are_after_v249(self):
        self.assertIn('fix-note-spell-catalog-v249.py" "$SPELLS" "$GRADLE"', self.apply)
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
        self.assertIn("EDM2.0 v2.50", self.notes)
        self.assertIn("sem reescrever o texto original", self.notes.lower())
        for token in (
            "fix-note-spell-aliases-v250.py",
            "versionCode = 155",
            'versionName = "2.52"',
            "EDM2.0-APK-v2.52",
            "EDM2.0-PROJETO-FONTE-v2.52",
        ):
            with self.subTest(token=token):
                self.assertIn(token, self.workflow)

    def test_alias_map_contains_no_duplicate_keys(self):
        keys = re.findall(r'^\s*"([^"]+)"\s+to\s+"[^"]+"', self.alias_block, re.MULTILINE)
        duplicates = sorted(key for key, count in Counter(keys).items() if count > 1)
        self.assertEqual(duplicates, [])


    def test_identical_legacy_alias_duplicates_are_removed_but_conflicts_fail(self):
        spec = importlib.util.spec_from_file_location("spell_alias_v250", PATCH)
        module = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(module)
        with tempfile.TemporaryDirectory() as tmp:
            catalog = Path(tmp) / "SpellLibrary.kt"
            catalog.write_text(
                'private val spellIdentityAliases = mapOf(\n'
                '    "teletransporte" to "teleport",\n'
                '    "teletransporte" to "teleport",\n'
                ')\n\nprivate fun spellIdentityKey(spell: LibrarySpell): String = ""\n',
                encoding="utf-8",
            )
            module.deduplicate_alias_map(catalog)
            cleaned = catalog.read_text(encoding="utf-8")
            self.assertEqual(cleaned.count('"teletransporte" to "teleport"'), 1)

            catalog.write_text(
                'private val spellIdentityAliases = mapOf(\n'
                '    "teletransporte" to "teleport",\n'
                '    "teletransporte" to "teleportationcircle",\n'
                ')\n\nprivate fun spellIdentityKey(spell: LibrarySpell): String = ""\n',
                encoding="utf-8",
            )
            with self.assertRaises(SystemExit):
                module.deduplicate_alias_map(catalog)


if __name__ == "__main__":
    unittest.main(verbosity=2)
