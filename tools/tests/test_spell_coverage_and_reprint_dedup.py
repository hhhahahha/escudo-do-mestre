#!/usr/bin/env python3
"""Regression tests for missing PHB spells, translation aliases and identical reprints."""
from pathlib import Path
import re
import unittest

ROOT = Path(__file__).resolve().parents[2]
LIBRARY = ROOT / "overlay" / "SpellLibrary.kt"


class SpellCoverageAndReprintDedupTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.source = LIBRARY.read_text(encoding="utf-8")

    def test_witch_bolt_and_crown_of_madness_exist_in_both_editions(self):
        expected = {
            "5e-raio-de-bruxa": ("Raio de Bruxa", "Witch Bolt", "Player's Handbook (2014)", "1d12"),
            "5e-coroa-da-loucura": ("Coroa da Loucura", "Crown of Madness", "Player's Handbook (2014)", "humanoide"),
            "55-raio-de-bruxa": ("Raio de Bruxa", "Witch Bolt", "Player's Handbook (2024)", "2d12"),
            "55-coroa-da-loucura": ("Coroa da Loucura", "Crown of Madness", "Player's Handbook (2024)", "não Humanoide"),
        }
        for spell_id, (name, english, source, rule_marker) in expected.items():
            with self.subTest(spell_id=spell_id):
                self.assertEqual(self.source.count(f'id = "{spell_id}"'), 1)
                start = self.source.index(f'id = "{spell_id}"')
                entry = self.source[start:start + 2600]
                self.assertIn(f'name = "{name}"', entry)
                self.assertIn(f'englishName = "{english}"', entry)
                self.assertIn(f'source = "{source}"', entry)
                self.assertIn(rule_marker, entry)

    def test_2014_and_2024_witch_bolt_mechanics_are_not_mixed(self):
        old_start = self.source.index('id = "5e-raio-de-bruxa"')
        old = self.source[old_start:old_start + 2600]
        new_start = self.source.index('id = "55-raio-de-bruxa"')
        new = self.source[new_start:new_start + 2600]
        self.assertIn('range = "9 m"', old)
        self.assertIn('damageOrHealing = "1d12', old)
        self.assertIn('Você pode usar sua ação para causar 1d12', old)
        self.assertIn('range = "18 m"', new)
        self.assertIn('damageOrHealing = "2d12', new)
        self.assertIn('ação bônus para causar 1d12', new)

    def test_mind_sliver_translation_variants_resolve_to_one_spell_identity(self):
        self.assertIn('"55-farpas-mentais" to ("Mind Sliver" to "Talho Mental")', self.source)
        self.assertIn('"supp-tce-mindsliver" to ("Mind Sliver" to "Farpas Mentais")', self.source)
        alias_section = self.source.split("private val spellIdentityAliases = mapOf(", 1)[1].split("\n)", 1)[0]
        aliases = dict(re.findall(r'"([^"]+)"\\s+to\\s+"([^"]+)"', alias_section))
        for alias in ("talhomental", "farpasmentais", "lasquemental"):
            with self.subTest(alias=alias):
                self.assertEqual(aliases.get(alias), "mindsliver")

    def test_witch_bolt_and_crown_of_madness_translation_aliases_are_searchable(self):
        alias_section = self.source.split("private val spellIdentityAliases = mapOf(", 1)[1].split("\n)", 1)[0]
        aliases = dict(re.findall(r'"([^"]+)"\\s+to\\s+"([^"]+)"', alias_section))
        self.assertEqual(aliases.get("raiodebruxa"), "witchbolt")
        self.assertEqual(aliases.get("raiodabruxa"), "witchbolt")
        self.assertEqual(aliases.get("coroadaloucura"), "crownofmadness")

    def test_identical_eepc_xge_reprints_share_one_card_and_keep_both_sources(self):
        start = self.source.index("private val identicalEepcXgeReprintSlugs")
        end = self.source.index("private fun spellDeduplicationKey", start)
        identity_block = self.source[start:end]
        for slug in ("controlflames", "dustdevil", "skywrite", "snillocssnowballswarm"):
            with self.subTest(slug=slug):
                self.assertIn(f'"{slug}"', identity_block)

        start = self.source.index("private fun List<LibrarySpell>.withSeparatedEepcReprints")
        end = self.source.index("private fun auditedCoreSpellAdditions", start)
        merge = self.source[start:end]
        self.assertIn('Elemental Evil Player\'s Companion (EEPC); Xanathar\'s Guide to Everything (XGE)', merge)
        self.assertIn('spell.id.removePrefix("supp-xge-") in identicalEepcXgeReprintSlugs', merge)
        self.assertIn('return normalizedXge + eepcEntries', merge)

    def test_reprint_entries_requested_in_screenshots_are_present_once_as_xge_cards(self):
        for slug in ("dustdevil", "skywrite", "snillocssnowballswarm"):
            with self.subTest(slug=slug):
                self.assertEqual(self.source.count(f'"supp-xge-{slug}" to ('), 1)
                self.assertIn(f'"supp-xge-{slug}"', self.source)
        merge = self.source.split("private fun List<LibrarySpell>.withSeparatedEepcReprints", 1)[1]
        self.assertIn('spell.id.removePrefix("supp-xge-") in identicalEepcXgeReprintSlugs', merge)


if __name__ == "__main__":
    unittest.main(verbosity=2)
