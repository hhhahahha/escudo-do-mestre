#!/usr/bin/env python3
"""Regression checks for per-source spell library switches."""
from __future__ import annotations
import re
import unittest
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
LIBRARY = ROOT / "overlay" / "SpellLibrary.kt"
INTEGRATOR = ROOT / "overlay" / "integrate-spell-library-source-toggles.py"
APPLY = ROOT / "overlay" / "apply-update.sh"

class SpellLibrarySourceToggleTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.library = LIBRARY.read_text(encoding="utf-8")
        cls.integrator = INTEGRATOR.read_text(encoding="utf-8")
        cls.apply = APPLY.read_text(encoding="utf-8")

    def test_switch_state_is_saved_per_edition(self):
        self.assertIn("disabled_spell_sources_", self.library)
        self.assertIn('if (edition == "5.5e") "55e" else "5e"', self.library)
        self.assertIn("putStringSet(key, disabled.toSet())", self.library)

    def test_reprints_remain_when_at_least_one_source_is_enabled(self):
        self.assertIn('source.split(";")', self.library)
        self.assertIn("reimpresso", self.library)
        self.assertIn("sources.any { source -> source !in disabledSources }", self.library)

    def test_custom_spells_are_never_filtered(self):
        self.assertIn("if (spell.custom) return true", self.library)
        self.assertIn("enabledBaseSpells + customSpells", self.integrator)

    def test_settings_use_individual_checkboxes_for_both_editions(self):
        self.assertIn("options.forEach { option ->", self.library)
        self.assertIn("Checkbox(", self.library)
        self.assertIn("setSpellLibrarySourceEnabled(", self.library)
        self.assertIn("D&D 5e • 2014", self.library)
        self.assertIn("D&D 5.5e • 2024", self.library)

    def test_picker_cache_is_invalidated_by_source_switches(self):
        self.assertIn("disabledSourcesKey", self.integrator)
        self.assertIn("rememberDisabledSpellSources(context, edition)", self.integrator)
        self.assertIn("loadSpellCollectionCatalog(appContext, edition, disabledSources)", self.integrator)
        self.assertIn("picker_state = source[edition_position:search_position]", self.integrator)

    def test_old_package_manager_is_removed_from_build(self):
        for marker in ("OfficialSpellPackageStore", "writeAuditedSpellSourceJsonZip", "ZipOutputStream", "application/zip"):
            self.assertNotIn(marker, self.library)
        self.assertIn("integrate-spell-library-source-toggles.py", self.apply)
        self.assertNotIn("integrate-official-spell-packages-v229.py", self.apply)

    def test_note_spell_aliases_resolve_alternate_names_from_character_sheets(self):
        alias_section = self.library.split("private val spellIdentityAliases = mapOf(", 1)[1].split("\n)", 1)[0]
        aliases = dict(re.findall(r'"([^"]+)"\s+to\s+"([^"]+)"', alias_section))
        expected = {
            "prestidigitacao": "prestidigitacaoarcana",
            "rajadadefogo": "raiodefogo",
            "passosempegadas": "passosemrastro",
            "verinvisibilidade": "veroinvisivel",
            "contramagica": "contramagia",
            "pisaremdimensao": "piscar",
        }
        for user_spelling, catalog_identity in expected.items():
            with self.subTest(spelling=user_spelling):
                self.assertEqual(aliases.get(user_spelling), catalog_identity)

        self.assertIn('"5e-chicote-de-espinhos"', self.library)
        self.assertIn('"55-chicote-de-espinhos"', self.library)
        self.assertIn('englishName = "Thorn Whip"', self.library)
        self.assertIn("private fun spellMatchesNameAlias", self.library)
        self.assertIn("spellIdentityAliases[normalizedQuery]", self.library)
        self.assertGreaterEqual(self.library.count("spellMatchesNameAlias(spell, search)"), 2)

    def test_latest_note_screenshot_spell_names_resolve_to_canonical_identities(self):
        alias_section = self.library.split("private val spellIdentityAliases = mapOf(", 1)[1].split("\n)", 1)[0]
        aliases = dict(re.findall(r'"([^"]+)"\s+to\s+"([^"]+)"', alias_section))
        expected_aliases = {
            "muralhadefogo": "walloffire",
            "tentaculosnegros": "evardsblacktentacles",
            "chuvademeteoros": "meteorswarm",
            "nevoamortal": "cloudkill",
            "conhecimentolendario": "legendlore",
            "ligacaotelepticaderary": "telepathicbond",
            "mentevazia": "mindblank",
            "limparamente": "mindblank",
            "visaoverdadeira": "trueseeing",
            "visaodaverdade": "trueseeing",
            "carneparapedra": "fleshtostone",
            "decarneparapedra": "fleshtostone",
            "teletransporte": "teleport",
            "teleporte": "teleport",
            "invertergravidade": "reversegravity",
            "inverteragravidade": "reversegravity",
            "invertergravida": "reversegravity",
            "lendasehistorias": "legendlore",
            "vinculotelepatica": "telepathicbond",
            "ligacaotelepatica": "telepathicbond",
            "esferaresiliente": "otilukesresilientsphere",
            "esferaresilientedeotiluke": "otilukesresilientsphere",
            "espadademordenkainen": "mordenkainenssword",
            "espadaarcana": "mordenkainenssword",
            "golpeflamejante": "flamestrike",
            "colunadechamas": "flamestrike",
            "auradevida": "auraoflife",
            "auradavida": "auraoflife",
            "palavraderecordacao": "wordofrecall",
            "palavraderegresso": "wordofrecall",
            "golpetrovejante": "thunderoussmite",
            "destruicaoestrondosa": "thunderoussmite",
            "dominarbesta": "dominatebeast",
            "dominarfera": "dominatebeast",
            "golpebanidor": "banishingsmite",
            "destruicaobanidora": "banishingsmite",
            "toquegelido": "chilltouch",
            "laminadechamas": "greenflameblade",
            "saltolongo": "jump",
            "salto": "jump",
            "misseismagicos": "magicmissile",
            "chicotedeespinhos": "thornwhip",
            "rajadamistica": "eldritchblast",
            "raiomistico": "eldritchblast",
            "consertar": "mending",
            "reparar": "mending",
            "ataquecerteiro": "truestrike",
            "golpecerteiro": "truestrike",
            "produzirchamas": "produceflame",
            "jatovenenoso": "poisonspray",
        }
        for note_name, identity in expected_aliases.items():
            with self.subTest(note_name=note_name):
                self.assertEqual(aliases.get(note_name), identity)

        canonical_entries = (
            '"5e-muralha-fogo" to ("Wall of Fire" to "Muralha de Fogo")',
            '"55-muralha-fogo" to ("Wall of Fire" to "Muralha de Fogo")',
            "\"5e-tentaculos-negros\" to (\"Evard's Black Tentacles\" to \"Tentáculos Negros\")",
            "\"55-tentaculos-negros\" to (\"Evard's Black Tentacles\" to \"Tentáculos Negros\")",
            '"55-vinculo-telepatico" to ("Telepathic Bond" to "Vínculo Telepático de Rary")',
            '"5e-conhecimento-lendario" to ("Legend Lore" to "Lendas e Histórias")',
            '"55-conhecimento-lendario" to ("Legend Lore" to "Lendas e Histórias")',
        )
        for entry in canonical_entries:
            with self.subTest(canonical_entry=entry):
                self.assertIn(entry, self.library)

        for spell_id in (
            "5e-muralha-fogo", "55-muralha-fogo",
            "5e-tentaculos-negros", "55-tentaculos-negros",
            "5e-vinculo-telepatico", "55-vinculo-telepatico",
            "5e-nevoa-mortal", "55-nevoa-mortal",
            "5e-chuva-meteoros", "55-chuva-meteoros",
            "5e-srd-limpar-a-mente", "55-srd-limpar-a-mente",
            "5e-visao-verdadeira", "55-visao-verdadeira",
            "5e-transformar-em-pedra", "55-transformar-em-pedra",
            "5e-teletransporte", "55-teletransporte",
        ):
            with self.subTest(spell_id=spell_id):
                self.assertIn(f'"{spell_id}"', self.library)

    def test_flame_strike_is_selectable_in_both_srd_editions(self):
        self.assertIn("flameStrikeCoreSpell(edition)", self.library)
        for spell_id in ("5e-coluna-chamas", "55-coluna-chamas"):
            with self.subTest(spell_id=spell_id):
                self.assertIn(f'"{spell_id}"', self.library)
        self.assertIn('englishName = "Flame Strike"', self.library)
        self.assertIn('"4d6 de dano de fogo + 4d6 de dano radiante"', self.library)
        self.assertIn('"5d6 de dano de fogo + 5d6 de dano radiante"', self.library)
        self.assertIn('Escolha dano de fogo ou radiante', self.library)
        self.assertIn('+1d6 de dano de fogo e +1d6 de dano radiante', self.library)

    def test_every_spell_from_the_note_exists_in_both_edition_catalogs(self):
        expected_ids = (
            "5e-mao-magica", "55-mao-magica",
            "5e-prestidigitacao", "55-prestidigitacao",
            "5e-luzes-dancantes", "55-luzes-dancantes",
            "5e-raio-de-fogo", "55-raio-de-fogo",
            "5e-escudo", "55-escudo",
            "5e-detectar", "55-detectar-magia",
            "5e-identificacao", "55-identificar",
            "5e-disfarcar-se", "55-disfarcar-se",
            "5e-queda-suave", "55-queda-suave",
            "5e-invisibilidade", "55-invisibilidade",
            "5e-sem-rastros", "55-sem-rastros",
            "5e-ver-invisibilidade", "55-ver-invisibilidade",
            "5e-nuvem-adagas", "55-nuvem-adagas",
            "5e-contramagica", "55-contramagica",
            "5e-dissipar-magia", "55-dissipar-magia",
            "5e-piscar", "55-piscar",
        )
        for spell_id in expected_ids:
            with self.subTest(spell_id=spell_id):
                self.assertIn(f'"{spell_id}"', self.library)

    def test_2024_phb_paladin_spell_records_missing_from_picker_are_present(self):
        start = self.library.index("private fun playerHandbook2024SpellBatch(edition: String)")
        end = self.library.index("/** Official 2024 Basic Rules", start)
        batch = self.library[start:end]
        expected = (
            ("55-golpe-trovejante", "Thunderous Smite", "Evocação", "Paladino"),
            ("55-manto-cruzado", "Crusader's Mantle", "Evocação", "Paladino"),
            ("55-aura-pureza", "Aura of Purity", "Abjuração", "Clérigo, Paladino"),
            ("55-golpe-banidor", "Banishing Smite", "Conjuração", "Paladino"),
            ("55-onda-destrutiva", "Destructive Wave", "Evocação", "Paladino"),
            ("55-circulo-poder", "Circle of Power", "Abjuração", "Clérigo, Paladino, Mago"),
        )
        for spell_id, english_name, school, classes in expected:
            with self.subTest(spell_id=spell_id):
                self.assertIn(f'id = "{spell_id}"', batch)
                self.assertIn(f'englishName = "{english_name}"', batch)
                self.assertIn(f'school = "{school}"', batch)
                self.assertIn(f'classes = "{classes}"', batch)
                self.assertIn('source = "Player\'s Handbook (2024)"', batch)

        # The 2014 PHB entries remain separately available and are not overwritten.
        self.assertIn('"5e-circulo-poder"', self.library)
        self.assertIn('"5e-manto-cruzado"', self.library)
        self.assertIn('"5e-aura-pureza"', self.library)
        self.assertIn('"5e-golpe-banidor"', self.library)
        self.assertIn('"5e-onda-destrutiva"', self.library)
        self.assertIn('"5e-golpe-trovejante"', self.library)

    def test_2024_phb_new_smiterules_are_not_the_2014_pre_hit_concentration_versions(self):
        start = self.library.index('id = "55-golpe-trovejante"')
        end = self.library.index('id = "55-manto-cruzado"', start)
        thunderous = self.library[start:end]
        self.assertIn("imediatamente após acertar", thunderous)
        self.assertIn('duration = "Instantânea"', thunderous)
        self.assertNotIn("Concentração", thunderous)
        self.assertIn('+1d6 de dano trovejante por nível do espaço acima do 1º.', thunderous)
        self.assertIn('salvaguarda de Força', thunderous)
        self.assertIn('3 m para longe de você', thunderous)

        start = self.library.index('id = "55-golpe-banidor"')
        end = self.library.index('id = "55-onda-destrutiva"', start)
        banishing = self.library[start:end]
        self.assertIn("5d10 de dano de força", banishing)
        self.assertIn("50 Pontos de Vida ou menos", banishing)
        self.assertIn("semiplano inofensivo", banishing)
        self.assertIn('duration = "Concentração, até 1 minuto"', banishing)

    def test_note_aliases_cover_canonical_names_after_edition_specific_overrides(self):
        alias_section = self.library.split("private val spellIdentityAliases = mapOf(", 1)[1].split("\n)", 1)[0]
        aliases = dict(re.findall(r'"([^"]+)"\s+to\s+"([^"]+)"', alias_section))
        for alias, identity in {
            "lendasehistorias": "legendlore",
            "vinculotelepatica": "telepathicbond",
            "esferaresiliente": "otilukesresilientsphere",
            "espadademordenkainen": "mordenkainenssword",
        }.items():
            with self.subTest(alias=alias):
                self.assertEqual(aliases.get(alias), identity)

    def test_v246_build_increments_android_version_and_artifact_names(self):
        self.assertIn("versionCode = 148", self.apply)
        self.assertIn('versionName = "2.45"', self.apply)
        self.assertIn('release-notes-v2.43.txt', self.apply)
        self.assertIn('release-notes-v2.44.txt', self.apply)
        self.assertIn('release-notes-v2.45.txt', self.apply)
        self.assertIn('release-notes-v2.46.txt', self.apply)
        self.assertIn('duplicate-note-action-v247.py', self.apply)
        self.assertIn('release-notes-v2.47.txt', self.apply)
        self.assertIn('fix-note-spell-aliases-v248.py', self.apply)
        self.assertIn('release-notes-v2.48.txt', self.apply)
        workflow = (ROOT / ".github" / "workflows" / "android.yml").read_text(encoding="utf-8")
        self.assertIn("versionCode = 155", workflow)
        self.assertIn('versionName = "2.52"', workflow)
        self.assertIn("EDM2.0-APK-v2.52", workflow)
        self.assertIn("EDM2.0-PROJETO-FONTE-v2.52", workflow)
        self.assertNotIn("versionCode = 146", self.apply)
        self.assertNotIn('versionName = "2.43"', self.apply)

    def test_v241_image_memory_patch_is_integrated_and_bounded(self):
        patch_path = ROOT / "overlay" / "fix-note-image-memory-v241.py"
        self.assertTrue(patch_path.is_file())
        patch = patch_path.read_text(encoding="utf-8")
        self.assertIn('python3 "$OVERLAY_DIR/fix-note-image-memory-v241.py" "$MAIN"', self.apply)
        for marker in (
            "maxDecodeSide = 512",
            "maxDecodeSide = 384",
            "onRelease = { imageView ->",
            "Bitmap.Config.RGB_565",
            "Executors.newFixedThreadPool(1)",
            "coerceIn(72, 1024)",
            "maxKb.coerceAtLeast(1024)",
            "refreshed = true",
        ):
            with self.subTest(marker=marker):
                self.assertIn(marker, patch)

        workflow = (ROOT / ".github" / "workflows" / "android.yml").read_text(encoding="utf-8")
        for marker in (
            "fix-note-image-memory-v241.py",
            "maxDecodeSide = 512",
            "maxDecodeSide = 384",
            "onRelease = { imageView ->",
            "Bitmap.Config.RGB_565",
        ):
            with self.subTest(workflow_marker=marker):
                self.assertIn(marker, workflow)

    def test_note_spell_recognition_pipeline_keeps_yellow_suggestions_connected(self):
        for patch in (
            "enhance-note-spell-recognition-v223.py.zlib.b64",
            "enhance-note-spell-search-v225.py.zlib.b64",
            "note-spell-suggestions-v226.patch.zlib.b64",
        ):
            self.assertIn(patch, self.apply)

    def test_sudden_awakening_is_available_in_both_catalogs_as_ua_playtest(self):
        start = self.library.index("private fun unearthedArcana2017SpellBatch")
        end = self.library.index("private fun baseSpellCatalog", start)
        batch = self.library[start:end]

        self.assertNotIn('if (edition != "5e") return emptyList()', batch)
        self.assertNotIn('if (edition == "5.5e")', batch)
        self.assertIn('id = "supp-ua-starter-spells-sudden-awakening"', batch)
        self.assertIn('name = "Despertar Súbito"', batch)
        self.assertIn('englishName = "Sudden Awakening"', batch)
        self.assertIn('level = 1', batch)
        self.assertIn('school = "Encantamento"', batch)
        self.assertIn('castingTime = "1 ação bônus"', batch)
        self.assertIn('range = "3 m"', batch)
        self.assertIn('components = "V"', batch)
        self.assertIn('duration = "Instantânea"', batch)
        self.assertIn('classes = "Bardo, Patrulheiro, Feiticeiro, Mago"', batch)
        self.assertIn('source = "Unearthed Arcana: Starter Spells (2017)"', batch)
        self.assertIn("unearthedArcana2017SpellBatch(edition)", self.library)
        self.assertIn("sem gastar deslocamento", batch)

if __name__ == "__main__":
    unittest.main(verbosity=2)
