#!/usr/bin/env python3
"""Regression anchors for the v2.40 source-verified 2024 spell reviews."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[2]
SPELLS = ROOT / "overlay" / "SpellLibrary.kt"
WORKFLOW = ROOT / ".github" / "workflows" / "android.yml"
INVENTORY = ROOT / "SRD_5_2_1_INVENTORY.md"


class V240ReviewedSpellRegressionTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.source = SPELLS.read_text(encoding="utf-8")
        cls.workflow = WORKFLOW.read_text(encoding="utf-8")
        cls.inventory = INVENTORY.read_text(encoding="utf-8")

    def test_dissonant_whispers_reaction_and_scaling_are_preserved(self):
        self.assertIn('"55-sussurros"', self.source)
        self.assertIn('deve usar imediatamente a Reação, se disponível, para se mover o mais longe possível', self.source)
        self.assertIn('+1d6 de dano por nível do espaço acima do 1º.', self.source)
        self.assertIn('Movimento reativo completo de Sussurros Dissonantes ausente', self.workflow)

    def test_meld_into_stone_2024_uses_force_damage_and_2024_movement(self):
        self.assertIn('id = "55-fundir-pedra"', self.source)
        self.assertIn('source = "Basic Rules 2024 / SRD 5.2.1"', self.source)
        self.assertIn('Toque a pedra e use 1,5 m de deslocamento para entrar nela.', self.source)
        self.assertIn('6d6 de dano de força.', self.source)
        self.assertIn('causa 50 de dano de força.', self.source)
        self.assertIn('fica Caído.', self.source)

    def test_message_2024_uses_no_verbal_component_and_2024_barriers(self):
        self.assertIn('s("55-mensagem","Mensagem",0,"Transmutação","1 ação","36 m","V, S, M (um pequeno fio de cobre)","1 rodada"', self.source)
        self.assertIn('components = "S, M (um fio de cobre)"', self.source)
        self.assertIn('classes = "Bardo, Druida, Feiticeiro, Mago"', self.source)
        self.assertIn('Silêncio mágico, 30 cm de pedra, metal ou madeira, ou uma fina folha de chumbo bloqueiam a magia.', self.source)

    def test_mind_spike_2024_matches_srd_level_school_and_casting(self):
        start = self.source.index('"55-espinho-mental", "Espinho Mental", 2, "Adivinhação"')
        end = self.source.index('"55-forca-fantasmagorica"', start)
        spell = self.source[start:end]
        self.assertIn('"36 m"', spell)
        self.assertIn('"S", "Concentração, até 1 hora"', spell)
        self.assertIn('"Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn('3d8 de dano psíquico; metade em sucesso', spell)
        self.assertIn('+1d8 de dano por nível do espaço acima do 2º.', spell)
        self.assertIn('o alvo não pode se esconder de você', spell)
        self.assertNotIn('cobertura total', spell)
        self.assertNotIn('"55-espinho-mental" -> copy(', self.source)

    def test_charm_monster_2024_range_is_30_feet(self):
        self.assertIn(
            '"55-enfeiticar-monstro", "Enfeitiçar Monstro", 4, "Encantamento", "1 ação", "9 m",',
            self.source,
        )
        self.assertIn(
            'até a magia terminar ou até você ou seus aliados causarem dano a ele',
            self.source,
        )

    def test_mending_2024_does_not_claim_construct_repair(self):
        self.assertIn('s("55-consertar","Reparar",0,"Transmutação","1 minuto","Toque","V, S, M (duas pedras magnéticas)","Instantânea"', self.source)
        self.assertIn('classes = "Bardo, Clérigo, Druida, Feiticeiro, Mago"', self.source)
        self.assertIn('A magia pode reparar fisicamente um item mágico, mas não restaura a magia dele.', self.source)
        helper_start = self.source.index("private fun LibrarySpell.withAuditedCoreSpellRules2026()")
        helper_end = self.source.index("private fun LibrarySpell.withAlphabeticalSpellBatch5Rules2026()", helper_start)
        helper = self.source[helper_start:helper_end]
        case_start = helper.index('"55-consertar" -> copy(')
        case_end = helper.index('"5e-mensagem" -> copy(', case_start)
        mending_override = helper[case_start:case_end]
        self.assertNotIn("Constructo", mending_override)


    def test_bestow_curse_2024_uses_all_four_srd_options_and_upcasting(self):
        start = self.source.index('"55-maldicao" -> copy(')
        end = self.source.index('"55-conjurar-celestial" -> copy(', start)
        spell = self.source[start:end]
        self.assertIn("Desvantagem em testes de atributo e salvaguardas", spell)
        self.assertIn("Desvantagem em jogadas de ataque contra você", spell)
        self.assertIn("salvaguarda de Sabedoria no início de cada um dos turnos dele ou é forçado a usar a ação Esquivar", spell)
        self.assertIn("1d8 de dano necrótico adicional", spell)
        self.assertIn("sempre que você causar dano ao alvo com uma jogada de ataque ou uma magia", spell)
        self.assertIn("Com espaço de 4º círculo", spell)
        self.assertIn("Concentração por até 10 minutos", spell)
        self.assertIn("espaço de 5º ou 6º círculo", spell)
        self.assertIn("não exige Concentração e dura 8 horas", spell)
        self.assertIn("espaço de 7º ou 8º círculo", spell)
        self.assertIn("dura até ser dissipada", spell)
        self.assertNotIn("Desvantagem em testes de resistência para manter Concentração", spell)

    def test_shining_smite_2024_matches_srd_duration_light_and_upcast(self):
        start = self.source.index('s("55-golpe-brilhante"')
        end = self.source.index('s("55-alterar-se"', start)
        spell = self.source[start:end]

        self.assertIn('"Golpe Brilhante",2,"Transmutação"', spell)
        self.assertIn('"1 ação bônus, imediatamente após acertar um alvo com arma corpo a corpo ou Ataque Desarmado"', spell)
        self.assertIn('"Pessoal","V","Concentração, até 1 minuto","Paladino"', spell)
        self.assertIn("2d6 de dano radiante adicional", spell)
        self.assertIn("+1d6 por nível do espaço acima do 2º", spell)
        self.assertIn("Luz Plena em raio de 1,5 m", spell)
        self.assertIn("ataques contra ele têm Vantagem", spell)
        self.assertIn("não pode se beneficiar da condição Invisível", spell)

    def test_shocking_grasp_2024_matches_srd_and_keeps_2014_metal_armor_rule_separate(self):
        start = self.source.index('s("55-toque-chocante"')
        end = self.source.index('s("55-resistencia"', start)
        modern = self.source[start:end]
        self.assertIn('"Toque Chocante",0,"Evocação","1 ação","Toque","V, S","Instantânea","Feiticeiro, Mago"', modern)
        self.assertIn("1d8 de dano elétrico", modern)
        self.assertIn("Ataque mágico corpo a corpo", modern)
        self.assertIn("não pode realizar Ataques de Oportunidade até o início do próximo turno dele", modern)
        self.assertIn("2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17", modern)
        self.assertNotIn("Vantagem no ataque se o alvo estiver usando armadura de metal", modern)

        start = self.source.index('s("5e-toque-chocante"')
        end = self.source.index('s("5e-ataque-certeiro"', start)
        legacy = self.source[start:end]
        self.assertIn("Vantagem se o alvo usar armadura de metal", legacy)

        self.assertIn('"55-toque-chocante" to ("Shocking Grasp" to "Toque Chocante")', self.source)
        self.assertIn('"5e-toque-chocante" to ("Shocking Grasp" to "Toque Chocante")', self.source)

    def test_silence_2024_matches_srd_and_keeps_creature_deafened_rule_precise(self):
        start = self.source.index('s("55-silencio"')
        end = self.source.index('s("55-crescimento-espinhos"', start)
        spell = self.source[start:end]
        self.assertIn('"Silêncio",2,"Ilusão","1 ação ou ritual","36 m","V, S","Concentração, até 10 minutos","Bardo, Clérigo, Patrulheiro"', spell)

        start = self.source.index('"5e-silencio", "55-silencio" -> copy(')
        end = self.source.index('"5e-sugestao" -> copy(', start)
        silence = self.source[start:end]
        self.assertIn("Esfera de 6 m de raio", silence)
        self.assertIn("Nenhum som pode ser criado dentro da esfera ou atravessá-la.", silence)
        self.assertIn("Criaturas e objetos inteiramente dentro dela são imunes a dano trovejante; criaturas ficam Surdas enquanto permanecerem inteiramente na área.", silence)
        self.assertIn("É impossível conjurar magia com componente Verbal dentro da esfera.", silence)
        self.assertIn("Pode ser conjurada como ritual.", silence)

        self.assertIn('"5e-silencio" to ("Silence" to "Silêncio")', self.source)
        self.assertIn('"55-silencio" to ("Silence" to "Silêncio")', self.source)

    def test_silent_image_2024_uses_magic_action_and_study_action_separately_from_2014(self):
        start = self.source.index('s("55-imagem-silenciosa"')
        end = self.source.index('s("55-servo-invisivel"', start)
        modern = self.source[start:end]

        self.assertIn('"Imagem Silenciosa",1,"Ilusão","1 ação","18 m","V, S, M (um pouco de lã)","Concentração, até 10 minutos","Bardo, Feiticeiro, Mago"', modern)
        self.assertIn("Cubo de até 4,5 m de lado", modern)
        self.assertIn("Com uma Ação Mágica", modern)
        self.assertIn("ação Estudar", modern)
        self.assertIn("teste de Inteligência (Investigação)", modern)
        self.assertIn("contra sua CD de magia", modern)
        self.assertIn("objetos e criaturas podem atravessá-la", modern)
        self.assertNotIn("Com uma ação,", modern)
        self.assertNotIn("usar uma ação e um teste de Investigação", modern)

        start = self.source.index('s("5e-imagem-silenciosa"')
        end = self.source.index('s("5e-sono"', start)
        legacy = self.source[start:end]
        self.assertIn("A imagem não produz som, cheiro ou temperatura", legacy)
        self.assertIn('"5e-imagem-silenciosa" to ("Silent Image" to "Imagem Silenciosa")', self.source)
        self.assertIn('"55-imagem-silenciosa" to ("Silent Image" to "Imagem Silenciosa")', self.source)

    def test_simulacrum_2024_matches_srd_and_keeps_2014_materials_separate(self):
        start = self.source.index('s("55-simulacro"')
        end = self.source.index('s("55-simbolo"', start)
        modern = self.source[start:end]

        self.assertIn('"Simulacro",7,"Ilusão","12 horas","Toque","V, S, M (rubi em pó no valor mínimo de 1.500 PO, consumido)","Até ser dissipada","Mago"', modern)
        self.assertIn("Besta ou Humanoide", modern)
        self.assertIn("permaneça a até 3 m de você durante toda a conjuração", modern)
        self.assertIn("mesmo tamanho", modern)
        self.assertIn("metade do máximo de PV", modern)
        self.assertIn("não pode conjurar esta magia", modern)
        self.assertIn("É Amigável a você e às criaturas que designar", modern)
        self.assertIn("Não pode ganhar níveis nem realizar Descansos Curtos ou Longos", modern)
        self.assertIn("repará-lo durante um Descanso Longo seu", modern)
        self.assertIn("100 PO por PV recuperado", modern)
        self.assertIn("permanecer a até 1,5 m de você durante o reparo", modern)
        self.assertIn("retorna à forma de neve e derrete", modern)
        self.assertIn("qualquer simulacro criado anteriormente por ela é destruído instantaneamente", modern)
        self.assertNotIn("laboratório alquímico", modern)
        self.assertNotIn("parte do corpo", modern)
        self.assertNotIn("não recupera espaços de magia gastos", modern)

        start = self.source.index('s("5e-simulacro"')
        end = self.source.index('s("5e-simbolo"', start)
        legacy = self.source[start:end]
        self.assertIn("parte do corpo da criatura", legacy)
        self.assertIn("rubi em pó no valor de 1.500 PO", legacy)

        start = self.source.index('"5e-simulacro" -> copy(')
        end = self.source.index('"5e-mudanca-plano"', start)
        legacy_override = self.source[start:end]
        self.assertIn("não ter equipamento", legacy_override)
        self.assertIn("não recupera espaços de magia gastos", legacy_override)
        self.assertIn("laboratório alquímico", legacy_override)

        self.assertIn('"5e-simulacro" to ("Simulacrum" to "Simulacro")', self.source)
        self.assertIn('"55-simulacro" to ("Simulacrum" to "Simulacro")', self.source)

    def test_sleep_2024_repeats_wisdom_save_after_next_turn_and_preserves_2014_pool(self):
        start = self.source.index('s("55-sono"')
        end = self.source.index('\n    )\n}', start)
        modern = self.source[start:end]
        self.assertIn('"Sono",1,"Encantamento","1 ação","18 m","V, S, M (uma pitada de areia ou pétalas de rosa)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago"', modern)
        self.assertIn("Esfera de 1,5 m de raio", modern)

        start = self.source.index('"55-sono" -> copy(')
        end = self.source.index('"5e-simulacro" -> copy(', start)
        modern_rules = self.source[start:end]
        self.assertIn("Ao término desse turno, repete a salvaguarda", modern_rules)
        self.assertIn("Incapacitada até o fim do próximo turno dela", modern_rules)
        self.assertIn("se falhar novamente, fica Inconsciente pela duração", modern_rules)
        self.assertIn("se sofrer dano", modern_rules)
        self.assertIn("usar uma ação para sacudi-lo", modern_rules)
        self.assertIn("Criaturas que não dormem, como Elfos", modern_rules)
        self.assertIn("imunes à condição Exaustão", modern_rules)
        self.assertIn("Exige Concentração", modern_rules)

        start = self.source.index('"5e-sono" -> copy(')
        end = self.source.index('"55-sono" -> copy(', start)
        legacy_rules = self.source[start:end]
        self.assertIn("Role 5d8", legacy_rules)
        self.assertIn("ordem crescente de PV atuais", legacy_rules)
        self.assertIn("Mortos-Vivos e criaturas imunes a Enfeitiçado não são afetados", legacy_rules)
        self.assertNotIn("salvaguarda de Sabedoria", legacy_rules)

        self.assertIn('"5e-sono" to ("Sleep" to "Sono")', self.source)
        self.assertIn('"55-sono" to ("Sleep" to "Sono")', self.source)

    def test_sleet_storm_2024_and_2014_keep_area_and_concentration_rules_separate(self):
        start = self.source.index('s("55-tempestade-granizo"')
        end = self.source.index('s("55-guardioes-espirituais"', start)
        modern = self.source[start:end]
        self.assertIn('"Nevasca",3,"Conjuração","1 ação","45 m","V, S, M (um guarda-chuva em miniatura)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago"', modern)
        self.assertIn("Cilindro de 6 m de raio e 12 m de altura", modern)
        self.assertIn("Pesadamente Obscurecida", modern)
        self.assertIn("chamas expostas se apagam", modern)
        self.assertIn("Terreno Difícil", modern)
        self.assertIn("entre na área pela primeira vez em um turno ou comece seu turno nela", modern)
        self.assertIn('save="Destreza; falha: Caído', modern)
        self.assertIn("em falha, fica Caída e perde a Concentração", modern)
        self.assertNotIn("dano de concussão", modern)
        self.assertNotIn("salvaguarda de Constituição", modern)

        start = self.source.index('s("5e-tempestade-granizo"')
        end = self.source.index('s("5e-espiritos-guardioes"', start)
        legacy = self.source[start:end]
        self.assertIn('"Tempestade de Granizo", 3, "Conjuração"', legacy)
        self.assertIn("Cilindro de 12 m de raio e 6 m de altura", legacy)
        self.assertIn("salvaguarda de Destreza", legacy)
        self.assertIn("Se começar seu turno na área enquanto estiver Concentrando", legacy)
        self.assertIn("salvaguarda de Constituição contra sua CD de magia", legacy)
        self.assertIn("perde a Concentração", legacy)
        self.assertNotIn("dano = ", legacy)
        self.assertIn('"5e-tempestade-granizo" to ("Sleet Storm" to "Tempestade de Granizo")', self.source)
        self.assertIn('"55-tempestade-granizo" to ("Sleet Storm" to "Nevasca")', self.source)

    def test_slow_2024_and_2014_keep_spell_failure_rules_separate(self):
        start = self.source.index('s("55-lentidao"')
        end = self.source.index('s("55-vinculo-protetor"', start)
        modern = self.source[start:end]
        self.assertIn('"Lentidão",3,"Transmutação","1 ação","36 m","V, S, M (uma gota de melaço)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago"', modern)
        self.assertIn("até seis criaturas", modern)
        self.assertIn("Cubo de 12 m", modern)
        self.assertIn("Sabedoria; falha: o alvo sofre os efeitos da magia; repete a salvaguarda no fim de cada turno e encerra o efeito em sucesso", modern)
        self.assertIn("-2 na CA e nos testes de resistência de Destreza", modern)
        self.assertIn("não pode realizar Reações", modern)
        self.assertIn("uma ação ou uma ação bônus, não ambas", modern)
        self.assertIn("só pode fazer um ataque se usar a ação Atacar", modern)
        self.assertIn("25% de chance", modern)
        self.assertNotIn("role 1d20", modern)
        self.assertNotIn("11 ou mais", modern)

        start = self.source.index('s("5e-lentidao"')
        end = self.source.index('\n    )\n}', start)
        legacy = self.source[start:end]
        self.assertIn("Sabedoria; falha: efeitos da magia; repete a salvaguarda no fim de cada turno e encerra o efeito em sucesso", legacy)
        self.assertIn("não pode fazer mais de um ataque corpo a corpo ou à distância, independentemente de habilidades ou itens mágicos", legacy)
        self.assertIn("Se tentar conjurar uma magia com tempo de conjuração de 1 ação, role 1d20", legacy)
        self.assertIn("com 11 ou mais, a magia não surte efeito até o próximo turno", legacy)
        self.assertIn("deve usar sua ação para completar a conjuração", legacy)
        self.assertIn("a magia é desperdiçada", legacy)
        self.assertNotIn("25% de chance", legacy)

        self.assertIn('"5e-lentidao" to ("Slow" to "Lentidão")', self.source)
        self.assertIn('"55-lentidao" to ("Slow" to "Lentidão")', self.source)

    def test_sorcerous_burst_2024_matches_srd_damage_types_dice_cascade_and_scaling(self):
        start = self.source.index('"55-explosao-feiticeira", "Explosão Feiticeira"')
        end = self.source.index('"55-fagulha-estelar"', start)
        spell = self.source[start:end]

        self.assertIn('0, "Evocação", "1 ação", "36 m"', spell)
        self.assertIn('"V, S", "Instantânea", "Feiticeiro"', spell)
        self.assertIn("1d8 de dano ácido, frio, fogo, elétrico, veneno, psíquico ou trovejante", spell)
        self.assertIn("Ataque mágico à distância", spell)
        self.assertIn("Quando qualquer d8 mostrar 8, role outro d8 e some ao dano", spell)
        self.assertIn("número máximo de dados adicionais é igual ao seu modificador de conjuração", spell)
        self.assertIn("2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17", spell)
        self.assertIn("antes dos dados extras por resultado 8", spell)
        self.assertIn('"55-explosao-feiticeira" to ("Sorcerous Burst" to "Explosão Feiticeira")', self.source)

    def test_spare_the_dying_2024_range_and_2014_touch_exceptions_stay_separate(self):
        start = self.source.index('s("55-poupar-moribundos"')
        end = self.source.index('s("55-taumaturgia"', start)
        modern = self.source[start:end]

        self.assertIn('"Acudir os Moribundos",0,"Necromancia","1 ação","4,5 m","V, S","Instantânea","Clérigo, Druida"', modern)
        self.assertIn("tenha 0 PV e ainda esteja viva", modern)
        self.assertIn("Ela fica Estável, sem recuperar pontos de vida", modern)
        self.assertIn("O alcance dobra nos níveis 5 (9 m), 11 (18 m) e 17 (36 m)", modern)

        start = self.source.index('s("5e-poupar-moribundos"')
        legacy = self.source[start:start + 700]
        self.assertIn('"Poupar os Moribundos",0,"Necromancia","1 ação","Toque","V, S","Instantânea","Clérigo"', legacy)
        self.assertIn("criatura viva com 0 pontos de vida", legacy)
        self.assertIn("O alvo fica Estável", legacy)
        self.assertIn("não recupera pontos de vida", legacy)
        self.assertIn("não afeta Mortos-Vivos nem Constructos", legacy)
        self.assertNotIn("O alcance dobra", legacy)

        self.assertIn('"5e-poupar-moribundos" to ("Spare the Dying" to "Acudir os Moribundos")', self.source)
        self.assertIn('"55-poupar-moribundos" to ("Spare the Dying" to "Acudir os Moribundos")', self.source)

    def test_speak_with_animals_2024_influence_and_2014_favor_remain_separate(self):
        start = self.source.index('s("55-falar-animais"')
        end = self.source.find('\n        s("', start + 1)
        branch_end = self.source.find('\n    ) else listOf(', start)
        if end == -1 or (branch_end != -1 and branch_end < end):
            end = branch_end
        self.assertGreater(end, start)
        modern = self.source[start:end]
        self.assertIn('"Falar com Animais",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro, Bruxo"', modern)
        self.assertIn("compreender e se comunicar verbalmente com Bestas", modern)
        self.assertIn("opções de perícia da ação Influenciar", modern)
        self.assertIn("locais e monstros próximos", modern)
        self.assertIn("percebeu no último dia", modern)
        self.assertNotIn("Concentração", modern)
        self.assertNotIn("Vantagem em testes de Carisma", modern)
        self.assertNotIn("pequeno favor", modern)

        start = self.source.index('s("5e-falar-com-animais"')
        end = self.source.find('\n        s("', start + 1)
        branch_end = self.source.find('\n    )\n}', start)
        if end == -1 or (branch_end != -1 and branch_end < end):
            end = branch_end
        self.assertGreater(end, start)
        legacy = self.source[start:end]
        self.assertIn('"Falar com Animais",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro"', legacy)
        self.assertIn("percebem ou perceberam no último dia", legacy)
        self.assertIn("A critério do Mestre", legacy)
        self.assertIn("pequeno favor", legacy)
        self.assertNotIn("Concentração", legacy)
        self.assertNotIn("Vantagem em testes de Carisma", legacy)
        self.assertNotIn("Influenciar", legacy)

        self.assertIn('"5e-falar-com-animais" to ("Speak with Animals" to "Falar com Animais")', self.source)
        self.assertIn('"55-falar-animais" to ("Speak with Animals" to "Falar com Animais")', self.source)

    def test_speak_with_dead_2024_and_2014_preserve_corpse_limits_and_hostility_wording(self):
        start = self.source.index('s("55-falar-mortos"')
        end = self.source.find('        s("', start + 1)
        branch_end = self.source.find('    ) else listOf(', start)
        if end == -1 or (branch_end != -1 and branch_end < end):
            end = branch_end
        self.assertGreater(end, start)
        modern = self.source[start:end]
        self.assertIn('"Falar com os Mortos",3,"Necromancia","1 ação","3 m","V, S, M (incenso aceso)","10 minutos","Bardo, Clérigo, Mago"', modern)
        self.assertIn("precisa ter boca", modern)
        self.assertIn("era Morto-Vivo quando morreu", modern)
        self.assertIn("últimos 10 dias", modern)
        self.assertIn("até cinco perguntas", modern)
        self.assertIn("incluindo os idiomas que conhecia", modern)
        self.assertIn("breves, enigmáticas ou repetitivas", modern)
        self.assertIn("antagonista em relação a ele", modern)
        self.assertIn("espírito animador", modern)
        self.assertIn("não pode especular sobre eventos futuros", modern)

        start = self.source.index('s("5e-falar-mortos"')
        end = self.source.find('        s("', start + 1)
        branch_end = self.source.find('    )\n}', start)
        if end == -1 or (branch_end != -1 and branch_end < end):
            end = branch_end
        self.assertGreater(end, start)
        legacy = self.source[start:end]
        self.assertIn('"Falar com os Mortos",3,"Necromancia","1 ação","3 m","V, S, M (incenso aceso)","10 minutos","Bardo, Clérigo, Mago"', legacy)
        self.assertIn("precisa ainda ter boca", legacy)
        self.assertIn("não pode ser Morto-Vivo", legacy)
        self.assertIn("últimos 10 dias", legacy)
        self.assertIn("até cinco perguntas", legacy)
        self.assertIn("hostil a ele", legacy)
        self.assertIn("espírito animador", legacy)
        self.assertIn("não pode especular sobre eventos futuros", legacy)
        self.assertNotIn("antagonista em relação", legacy)

        self.assertIn('"5e-falar-mortos" to ("Speak with Dead" to "Falar com os Mortos")', self.source)
        self.assertIn('"55-falar-mortos" to ("Speak with Dead" to "Falar com os Mortos")', self.source)

    def test_speak_with_plants_2024_and_2014_keep_plant_effects_separate(self):
        start = self.source.index('s("55-falar-plantas"')
        end = self.source.index('s("55-imagem-maior"', start)
        modern = self.source[start:end]
        self.assertIn('"Falar com Plantas",3,"Transmutação","1 ação","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro"', modern)
        self.assertIn("Emanação imóvel de 9 m", modern)
        self.assertIn("eventos ocorridos na área da magia no último dia", modern)
        self.assertIn("criaturas que passaram por ali, o clima e outras circunstâncias", modern)
        self.assertIn("Terreno Difícil causado pelo crescimento de plantas", modern)
        self.assertIn("terreno normal onde haja plantas em Terreno Difícil", modern)
        self.assertIn("não podem arrancar suas raízes e se deslocar", modern)
        self.assertIn("galhos, gavinhas e caules para você", modern)
        self.assertIn("se comunicar com ela como se compartilhassem um idioma comum", modern)
        self.assertNotIn("A critério do Mestre", modern)
        self.assertNotIn("Emaranhar", modern)
        self.assertNotIn("capacidade mágica de influenciá-la", modern)

        start = self.source.index('s("5e-falar-plantas"')
        end = self.source.index('s("5e-imagem-maior"', start)
        legacy = self.source[start:end]
        self.assertIn('"Falar com Plantas",3,"Transmutação","1 ação","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro"', legacy)
        self.assertIn("Raio de 9 m centrado em você", legacy)
        self.assertIn("eventos ocorridos na área no último dia", legacy)
        self.assertIn("A critério do Mestre", legacy)
        self.assertIn("realizar outras tarefas em seu benefício", legacy)
        self.assertIn("mover livremente galhos, gavinhas e caules", legacy)
        self.assertIn("não recebe capacidade mágica de influenciá-la", legacy)
        self.assertIn("plantas criadas por Emaranhar libertem uma criatura Contida", legacy)
        self.assertNotIn("Emanação imóvel", legacy)

        self.assertIn('"5e-falar-plantas" to ("Speak with Plants" to "Falar com Plantas")', self.source)
        self.assertIn('"55-falar-plantas" to ("Speak with Plants" to "Falar com Plantas")', self.source)

    def test_srd_5_2_1_inventory_counts_reconcile_to_339_entries(self):
        rows = [
            line for line in self.inventory.splitlines()
            if line.startswith("|")
            and line.count("|") == 7
            and "---" not in line
            and "Nome original no SRD" not in line
        ]
        self.assertEqual(len(rows), 339)
        self.assertEqual(sum("| Revisada |" in line for line in rows), 143)
        self.assertEqual(
            sum("| ID candidato mapeado; cotejo pendente |" in line for line in rows),
            50,
        )
        self.assertEqual(sum("| Pendente de mapeamento |" in line for line in rows), 146)
        self.assertIn("| Títulos com pelo menos um ID candidato localizado no catálogo 2024 | **193** |", self.inventory)
        self.assertIn("| Fichas restantes para revisão integral | **196** |", self.inventory)

    def test_faerie_fire_2024_outlines_objects_automatically_and_creatures_on_failed_save(self):
        start = self.source.index('"55-fogo-das-fadas", "55-fogo-fadas" -> copy(')
        end = self.source.index("else -> this", start)
        spell = self.source[start:end]
        self.assertIn("Objetos no Cubo ficam delineados", spell)
        self.assertIn("Cada criatura no Cubo também fica delineada se falhar", spell)
        self.assertIn("emitem Penumbra em um raio de 3 m", spell)
        self.assertIn("não podem se beneficiar da condição Invisível", spell)
        self.assertIn("Jogadas de ataque contra uma criatura ou objeto afetado têm Vantagem", spell)

    def test_2024_spells_shared_by_srd_and_phb_keep_both_source_attributions(self):
        shared_source = (
            "SRD 5.2.1 (2024), resumo mecânico em português; "
            "reimpresso em Player's Handbook (2024)"
        )
        meteor_start = self.source.index('"55-chuva-meteoros", "55-chuva-de-meteoros" -> copy(')
        meteor_end = self.source.index('"supp-xge-mindspike" -> copy(', meteor_start)
        self.assertIn(shared_source, self.source[meteor_start:meteor_end])

        minor_start = self.source.index('"55-ilusao-menor" -> copy(')
        minor_end = self.source.index("else -> this", minor_start)
        self.assertIn(shared_source, self.source[minor_start:minor_end])

        mind_blank_start = self.source.index('id = "55-mente-em-branco"')
        mind_blank_end = self.source.index("        ),", mind_blank_start)
        self.assertIn(shared_source, self.source[mind_blank_start:mind_blank_end])

    def test_calm_emotions_2024_matches_srd_humanoid_targets_and_effects(self):
        start = self.source.index('s("55-acalmar-emocoes"')
        end = self.source.index('s("55-cone-frio"', start)
        spell = self.source[start:end]
        self.assertIn("Humanoides em uma Esfera de raio de 6 m", spell)
        self.assertIn("centrada em um ponto que escolha dentro do alcance", spell)
        self.assertIn("Escolha um dos efeitos para cada Humanoide que falhar", spell)
        self.assertIn("Imune às condições Enfeitiçado e Amedrontado", spell)
        self.assertIn("suprimida durante a duração, sem ser encerrada", spell)
        self.assertIn("Indiferente às criaturas de sua escolha às quais é Hostil", spell)
        self.assertIn("testemunhar seus aliados sofrerem dano", spell)
        self.assertIn("a atitude do alvo retorna ao normal", spell)
        self.assertIn("o alvo pode escolher falhar", spell)


    def test_chain_lightning_2024_includes_visible_initial_target_and_objects(self):
        start = self.source.index('sp("55-relampago-encadeado"')
        end = self.source.index('sp("55-circulo-da-morte"', start)
        spell = self.source[start:end]
        self.assertIn("alvo que possa ver dentro do alcance", spell)
        self.assertIn("Três raios saltam do alvo inicial para até três outros alvos", spell)
        self.assertIn("cada um a até 9 m do alvo inicial", spell)
        self.assertIn("podem ser criaturas ou objetos", spell)
        self.assertIn("cada alvo só pode ser atingido por um dos raios", spell)
        self.assertIn("10d8 de dano elétrico em falha ou metade em sucesso", spell)
        self.assertIn("Um raio adicional salta do alvo inicial", spell)


    def test_clairvoyance_2024_matches_srd_range_focus_and_sensor_rules(self):
        start = self.source.index('sp("55-clarividencia"')
        end = self.source.index('sp("55-nuvem-mortifera"', start)
        spell = self.source[start:end]
        self.assertIn('"10 minutos", "1,6 km"', spell)
        self.assertIn("chifre adornado para ouvir ou olho de vidro para ver", spell)
        self.assertIn("local familiar que já tenha visitado ou visto", spell)
        self.assertIn("local óbvio que ainda não conheça", spell)
        self.assertIn("Sensor intangível e invulnerável", spell)
        self.assertIn("Como ação bônus, você pode alternar entre visão e audição", spell)
        self.assertIn("orbe luminoso do tamanho aproximado de seu punho", spell)


    def test_acid_arrow_2024_identity_is_not_the_2014_melf_spell(self):
        self.assertIn('"5e-flecha-acida" to ("Melf\'s Acid Arrow" to "Flecha Ácida de Melf")', self.source)
        self.assertIn('"55-flecha-acida" to ("Acid Arrow" to "Flecha Ácida")', self.source)
        self.assertIn('s("55-flecha-acida","Flecha Ácida",2,"Evocação","1 ação","27 m"', self.source)
        self.assertIn('4d4 de ácido imediato e 2d4 no final do próximo turno', self.source)
        self.assertIn('+1d4 no dano inicial e posterior por nível acima do 2º.', self.source)

    def test_aid_2024_matches_srd_targets_hit_points_and_scaling(self):
        self.assertIn('s("55-auxilio","Auxílio",2,"Abjuração","1 ação","9 m"', self.source)
        self.assertIn('"Bardo, Clérigo, Druida, Paladino, Patrulheiro"', self.source)
        self.assertIn('Cada alvo aumenta seus PV atuais e seu máximo de PV em 5.', self.source)
        self.assertIn('O aumento de PV de cada alvo cresce em 5 por nível do espaço acima do 2º.', self.source)

    def test_alarm_2024_includes_touch_or_entry_trigger_and_exempt_creatures(self):
        self.assertIn('Escolha uma porta, uma janela ou uma área de até um Cubo de 6 m dentro do alcance.', self.source)
        self.assertIn('sempre que uma criatura tocar ou entrar na área protegida', self.source)
        self.assertIn('escolha quais criaturas não acionam o alarme', self.source)
        self.assertIn('alarme audível', self.source)
        self.assertIn('alarme mental', self.source)
        self.assertIn('desperta você se estiver dormindo', self.source)

    def test_alter_self_2024_preserves_change_appearance_and_natural_weapon_limits(self):
        self.assertIn('não muda estatísticas, tamanho nem forma básica do corpo', self.source)
        self.assertIn('garras (Cortante), presas (Perfurante), chifres (Perfurante) ou cascos (Contundente)', self.source)
        self.assertIn('Quando usar um Ataque Desarmado para causar dano com a nova estrutura', self.source)
        self.assertIn('usa o modificador do atributo de conjuração nas jogadas de ataque e dano, não Força', self.source)
        self.assertIn('pode usar uma Ação Mágica para alterar a aparência novamente', self.source)

    def test_animal_friendship_2024_charm_ends_when_caster_or_ally_deals_damage(self):
        self.assertIn('s("55-amizade-animal","Amizade Animal",1,"Encantamento","1 ação","9 m"', self.source)
        self.assertIn('"Bardo, Druida, Patrulheiro"', self.source)
        self.assertIn('Sabedoria; falha: a Besta recebe a condição Enfeitiçado.', self.source)
        self.assertIn('A magia termina se você ou um aliado causar dano ao alvo.', self.source)
        self.assertIn('Você pode escolher uma Besta adicional por nível do espaço acima do 1º.', self.source)


    def _completed_core_overrides(self):
        start = self.source.index("private fun LibrarySpell.withCompletedSpellRules()")
        end = self.source.index("private fun LibrarySpell.withCompletedSupplementMechanics()", start)
        return self.source[start:end]

    def test_augury_2024_uses_indifference_and_no_answer_chance(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-augurio" -> copy(')
        end = helper.index('"55-banimento" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Indifference (nem bom nem mau)', spell)
        self.assertIn('não considera circunstâncias', spell)
        self.assertIn('chance cumulativa de 25% por conjuração após a primeira de não receber resposta', spell)
        self.assertNotIn('leituras aleatórias', spell)

    def test_banishment_2024_replaces_2014_native_plane_rule(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-banimento" -> copy(')
        end = helper.index('"55-barreira-laminas" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('M (um pentáculo)', spell)
        self.assertIn('semiplano inofensivo', spell)
        self.assertIn('fica Incapacitada', spell)
        self.assertIn('Aberração, Celestial, Elemental, criatura Feérica ou Corruptor', spell)
        self.assertIn('local aleatório em um plano associado ao seu tipo de criatura', spell)
        self.assertIn('uma criatura adicional por nível do espaço acima do 4º', spell)
        self.assertNotIn('nativa de outro plano', spell)

    def test_blade_barrier_2024_uses_force_damage_three_quarters_cover_and_difficult_terrain(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-barreira-laminas" -> copy(')
        end = helper.index('"55-bencao" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('6d10 de dano de força', spell)
        self.assertIn('Cobertura de Três Quartos', spell)
        self.assertIn('Terreno Difícil', spell)
        self.assertIn('1,5 m de espessura', spell)
        self.assertIn('entra no espaço da parede ou termina seu turno nele', spell)
        self.assertIn('Uma criatura faz esse teste apenas uma vez por turno', spell)
        self.assertNotIn('6d10 cortante', spell)
        self.assertNotIn('cobertura total', spell)

    def test_bless_2024_uses_holy_symbol_component_and_adds_d4(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-bencao" -> copy(')
        end = helper.index('"55-bom-fruto" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('símbolo sagrado avaliado em pelo menos 5 PO', spell)
        self.assertIn('soma 1d4 ao resultado', spell)
        self.assertIn('uma criatura adicional por nível do espaço acima do 1º', spell)
        self.assertNotIn('gota de água benta', spell)

    def test_goodberry_2024_matches_school_range_duration_and_bonus_action(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-bom-fruto" -> copy(')
        end = helper.index('"55-bordao-magico" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('school = "Conjuração"', spell)
        self.assertIn('range = "Pessoal"', spell)
        self.assertIn('duration = "24 horas"', spell)
        self.assertIn('Dez bagas aparecem em sua mão', spell)
        self.assertIn('Ação Bônus', spell)
        self.assertIn('nutrição suficiente para sustentá-la por um dia', spell)
        self.assertIn('bagas não consumidas desaparecem', spell)

    def test_shillelagh_2024_does_not_grant_magic_property(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-bordao-magico" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('dado de dano passa a ser d8', spell)
        self.assertIn('escolhe entre dano de força ou o tipo normal da arma', spell)
        self.assertIn('atributo de conjuração no lugar de Força', spell)
        self.assertNotIn('A arma se torna mágica', spell)

    def test_aura_of_life_and_barkskin_2024_already_match_srd(self):
        aura_start = self.source.index('"55-aura-da-vida"')
        aura = self.source[aura_start:aura_start + 1500]
        self.assertIn('"Concentração, até 10 minutos"', aura)
        self.assertIn('Resistência a dano necrótico', aura)
        self.assertIn('PV máximos não podem ser reduzidos', aura)
        self.assertIn('0 PV no início do turno recupera 1 PV', aura)

        bark_start = self.source.index('s("55-casca-arvore"')
        bark = self.source[bark_start:bark_start + 700]
        self.assertIn('"1 ação bônus","Toque"', bark)
        self.assertIn('"1 hora"', bark)
        self.assertIn('"Druida, Patrulheiro"', bark)
        self.assertIn('CA do alvo passa a ser 17', bark)
        self.assertNotIn('Concentração,', bark.split('rules=')[0])


    def test_befuddlement_2024_repeat_save_and_end_conditions_match_srd(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-embotamento", "55-enfraquecer-intelecto" -> copy(')
        end = helper.index('"55-malogro", "55-murchar" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('10d12 de dano psíquico', spell)
        self.assertIn('não pode conjurar magias nem realizar a ação Mágica', spell)
        self.assertIn('Ao final de cada período de 30 dias', spell)
        self.assertIn('Restauração Maior, Curar ou Desejo', spell)

    def test_black_tentacles_2024_matches_srd_area_and_escape_action(self):
        start = self.source.index('sp("55-tentaculos-negros"')
        spell = self.source[start:start + 1800]
        self.assertIn('"27 m"', spell)
        self.assertIn('"Mago"', spell)
        self.assertIn('Quadrado de 6 m de lado', spell)
        self.assertIn('Terreno Difícil', spell)
        self.assertIn('3d6 de dano contundente', spell)
        self.assertIn('Força (Atletismo)', spell)
        self.assertIn('cada criatura só faz esse teste uma vez por turno', spell)

    def test_blight_2024_plant_creatures_automatically_fail(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-malogro", "55-murchar" -> copy(')
        end = helper.index('"55-cegueira-surdez" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('criatura do tipo Planta falha automaticamente', spell)
        self.assertIn('planta não mágica que não seja uma criatura', spell)
        self.assertIn('apenas murcha e morre', spell)
        self.assertIn('1d8 por nível do espaço acima do 4º', spell)
        self.assertNotIn('Desvantagem', spell)
        self.assertNotIn('não afeta mortos-vivos nem constructos', spell)

    def test_blindness_deafness_2024_uses_120_foot_range(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-cegueira-surdez" -> copy(')
        end = helper.index('"55-piscar" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('range = "36 m"', spell)
        self.assertIn('Cega ou Surda', spell)
        self.assertIn('Ao final de cada um dos turnos dela', spell)
        self.assertIn('uma criatura adicional por nível do espaço acima do 2º', spell)

    def test_blink_2024_uses_d6_and_ethereal_return_rules(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-piscar" -> copy(')
        end = helper.index('"55-nublar", "55-desfoque" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('role 1d6', spell)
        self.assertIn('resultado de 4 a 6', spell)
        self.assertIn('Plano Etéreo', spell)
        self.assertIn('no início do seu próximo turno', spell)
        self.assertIn('não houver espaço desocupado nesse alcance', spell)
        self.assertNotIn('role 1d20', spell)

    def test_blur_2024_only_blindsight_or_truesight_bypass(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-nublar", "55-desfoque" -> copy(')
        end = helper.index('"55-convocar-relampagos", "55-invocar-relampago" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Visão às Cegas ou Visão Verdadeira', spell)
        self.assertNotIn('não dependa da visão', spell)
        self.assertNotIn('consiga perceber ilusões', spell)

    def test_burning_hands_2024_matches_srd(self):
        start = self.source.index('"55-maos-flamejantes"')
        spell = self.source[start:start + 1500]
        self.assertIn('"Cone de 4,5 m"', spell)
        self.assertIn('"3d6 de dano de fogo"', spell)
        self.assertIn('Destreza; metade do dano em sucesso.', spell)
        self.assertIn('Objetos inflamáveis', spell)
        self.assertIn('+1d6 de dano por nível do espaço acima do 1º.', spell)

    def test_call_lightning_2024_has_correct_cloud_height_and_magic_action(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-convocar-relampagos", "55-invocar-relampago" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('18 m de raio e 3 m de altura', spell)
        self.assertIn('a até 1,5 m do ponto escolhido', spell)
        self.assertIn('3d10 de dano elétrico por raio', spell)
        self.assertIn('Ação Mágica', spell)
        self.assertIn('ao ar livre durante uma tempestade', spell)
        self.assertIn('1d10 por nível do espaço acima do 3º', spell)
        self.assertNotIn('Cilindro de 18 m de altura e 18 m de raio', spell)



    def test_charm_person_2024_damage_ends_charm_and_target_is_friendly(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-enfeiticar-pessoa" -> copy(')
        end = helper.index('"55-toque-arrepiante" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Um Humanoide que você possa ver', spell)
        self.assertIn('Vantagem se você ou seus aliados estiverem lutando', spell)
        self.assertIn('até que você ou seus aliados causem dano a ele', spell)
        self.assertIn('A criatura Enfeitiçada é Amigável a você', spell)
        self.assertIn('sabe que foi Enfeitiçado por você', spell)

    def test_chill_touch_2024_does_not_include_grasping_spectral_hand(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-toque-arrepiante" -> copy(')
        end = helper.index('"55-orbe-cromatico" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('ataque mágico corpo a corpo', spell)
        self.assertIn('1d10 de dano necrótico', spell)
        self.assertIn('não pode recuperar Pontos de Vida até o final do seu próximo turno', spell)
        self.assertNotIn('mão espectral se agarra', spell)

    def test_chromatic_orb_2024_has_duplicate_d8_leap_and_slot_limits(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-orbe-cromatico" -> copy(')
        end = helper.index('"55-clone" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('diamante avaliado em pelo menos 50 PO', spell)
        self.assertIn('3d8 de dano ácido, frio, fogo, elétrico, veneno ou trovejante', spell)
        self.assertIn('dois ou mais dados d8', spell)
        self.assertIn('a até 9 m do alvo atingido', spell)
        self.assertIn('espaço de 2º círculo ou superior', spell)
        self.assertIn('no máximo um número de vezes igual ao nível do espaço gasto', spell)
        self.assertIn('Uma criatura só pode ser alvo uma vez por conjuração', spell)

    def test_clone_2024_flesh_is_target_not_material_component(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-clone" -> copy(')
        end = helper.index('"55-nuvem-mortifera", "55-nevoa-mortal" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('diamante avaliado em pelo menos 1.000 PO, consumido pela magia', spell)
        self.assertIn('recipiente selável avaliado em pelo menos 2.000 PO', spell)
        self.assertNotIn('carne da criatura, consumida', spell)
        self.assertIn('pelo menos 1 polegada cúbica de sua carne', spell)
        self.assertIn('alma está em outro lugar', spell)

    def test_cloudkill_aliases_share_srd_trigger_and_movement_rules(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-nuvem-mortifera", "55-nevoa-mortal" -> copy(')
        end = helper.index('"55-leque-colorido", "55-leque-cromatico" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Esfera de 6 m de raio', spell)
        self.assertIn('Pesadamente Obscurecida', spell)
        self.assertIn('5d8 de dano de veneno', spell)
        self.assertIn('quando a esfera se move para o espaço dela', spell)
        self.assertIn('quando entra na esfera ou quando termina seu turno nela', spell)
        self.assertIn('Uma criatura faz esse teste apenas uma vez por turno', spell)
        self.assertIn('se move 3 m para longe de você', spell)
        self.assertNotIn('mais pesada que o ar', spell)

    def test_color_spray_aliases_use_constitution_save_not_hit_point_pool(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-leque-colorido", "55-leque-cromatico" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('Cone de 4,5 m originado em você', spell)
        self.assertIn('teste de resistência de Constituição', spell)
        self.assertIn('fica Cega até o final do seu próximo turno', spell)
        self.assertNotIn('6d10', spell)
        self.assertNotIn('pontos de vida atuais', spell)

    def test_circle_of_death_2024_matches_srd_range_component_and_scaling(self):
        start = self.source.index('sp("55-circulo-da-morte"')
        spell = self.source[start:start + 1000]
        self.assertIn('"45 m"', spell)
        self.assertIn('pérola negra triturada de pelo menos 500 PO', spell)
        self.assertIn('Esfera de 18 m de raio', spell)
        self.assertIn('8d8 de dano necrótico', spell)
        self.assertIn('+2d8 de dano por nível do espaço acima do 6º', spell)

    def test_command_2024_all_five_options_and_upcast_match_srd(self):
        start = self.source.index('s("55-comando"')
        spell = self.source[start:start + 1600]
        for option in ('Aproximar', 'Largar', 'Fugir', 'Deitar', 'Parar'):
            self.assertIn(option, spell)
        self.assertIn('mais curta e direta', spell)
        self.assertIn('1,5 m', spell)
        self.assertIn('não realiza ação nem ação bônus', spell)
        self.assertIn('criatura adicional por nível do espaço acima do 1º', spell)




    def test_commune_2024_uses_incense_and_cumulative_no_answer_chance(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-comunhao" -> copy(')
        end = helper.index('"55-confusao" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('components = "V, S, M (incenso)"', spell)
        self.assertIn('até três perguntas', spell)
        self.assertIn('resposta correta para cada uma', spell)
        self.assertIn('chance cumulativa de 25% por conjuração após a primeira de não receber resposta', spell)
        self.assertNotIn('água benta', spell)
        self.assertNotIn('água profana', spell)

    def test_commune_with_nature_2024_lists_all_five_facts_and_scope(self):
        first = self.source.index('sp("55-comunhao-com-natureza"')
        second = self.source.index('s("55-comunhao-natureza"')
        for start in (first, second):
            spell = self.source[start:start + 1500]
            self.assertIn('4,8 km ao ar livre', spell)
            self.assertIn('90 m em cavernas', spell)
            self.assertIn('A magia não funciona onde a natureza foi substituída por construções', spell)
            for phrase in ('povoados', 'portais planares', 'ND 10', 'planta, mineral ou Besta', "corpos d'água"):
                self.assertIn(phrase, spell)

    def test_comprehend_languages_2024_preserves_touch_and_reading_limits(self):
        start = self.source.index('s("55-compreender-idiomas"')
        spell = self.source[start:start + 900]
        self.assertIn('"Pessoal"', spell)
        self.assertIn('"1 hora"', spell)
        self.assertIn('fuligem e sal', spell)
        self.assertIn('Ao tocar a superfície', spell)
        self.assertIn('uma página por minuto', spell)
        self.assertIn('não decifra códigos', spell)
        self.assertIn('mensagens secretas', spell)

    def test_compulsion_2024_uses_bonus_action_horizontal_direction_and_repeat_save(self):
        start = self.source.index('s("55-compulsao"')
        spell = self.source[start:start + 1300]
        self.assertIn('"9 m"', spell)
        self.assertIn('ação bônus', spell)
        self.assertIn('direção horizontal', spell)
        self.assertIn('caminho mais seguro', spell)
        self.assertIn('repete o teste de Sabedoria', spell)
        self.assertIn('em sucesso, a magia termina para ele', spell)

    def test_cone_of_cold_2024_includes_druid_and_full_damage_rule(self):
        start = self.source.index('s("55-cone-frio"')
        spell = self.source[start:start + 1100]
        self.assertIn('"Druida, Feiticeiro, Mago"', spell)
        self.assertIn('"Cone de 18 m."', spell)
        self.assertIn('"8d8 de frio."', spell)
        self.assertIn('Constituição; metade em sucesso.', spell)
        self.assertIn('estátua congelada', spell)
        self.assertIn('+1d8 por nível do espaço acima do 5º', spell)

    def test_confusion_2024_has_full_d10_table_and_radius_upcast(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-confusao" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('Esfera de 3 m de raio', spell)
        self.assertIn('não pode realizar Ações Bônus nem Reações', spell)
        self.assertIn('rola 1d10 no início', spell)
        self.assertIn('1 norte, 2 leste, 3 sul, 4 oeste', spell)
        self.assertIn('2–6: não se move nem realiza ações', spell)
        self.assertIn('7–8: não se move e realiza a ação Atacar', spell)
        self.assertIn('9–10: escolhe seu comportamento', spell)
        self.assertIn('Ao final de cada um dos seus turnos', spell)
        self.assertIn('raio da esfera aumenta em 1,5 m', spell)
        self.assertNotIn('quando a magia surge ou quando começam seu turno', spell)

    def test_conjure_animals_2024_matches_pack_movement_and_once_per_turn_trigger(self):
        start = self.source.index('sp("55-conjurar-animais"')
        spell = self.source[start:start + 1900]
        self.assertIn('"18 m"', spell)
        self.assertIn('Matilha Grande', spell)
        self.assertIn('Concentração, até 10 minutos', spell)
        self.assertIn('mover a matilha até 9 m', spell)
        self.assertIn('a até 3 m de uma criatura', spell)
        self.assertIn('Cada criatura só faz o teste uma vez por turno', spell)
        self.assertIn('Vantagem em testes de resistência de Força', spell)
        self.assertIn('+1d10 de dano por nível do espaço acima do 3º', spell)

    def test_conjure_celestial_2024_matches_cylinder_lights_and_movement(self):
        start = self.source.index('s("55-conjurar-celestial"')
        spell = self.source[start:start + 1900]
        self.assertIn('"27 m"', spell)
        self.assertIn('Cilindro de 3 m de raio e 12 m de altura', spell)
        self.assertIn('Luz Curativa', spell)
        self.assertIn('Luz Solarizante', spell)
        self.assertIn('pode mover o cilindro até 9 m', spell)
        self.assertIn('Uma criatura só pode ser afetada uma vez por turno', spell)
        self.assertIn('+1d12 para a cura e para o dano por nível do espaço acima do 7º', spell)




    def test_conjure_elemental_2024_uses_one_d8_slot_scaling(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-conjurar-elemental" -> copy(')
        end = helper.index('"55-conjurar-feerico" -> copy(', start)
        self.assertIn('1d8 por nível do espaço acima do 5º', helper[start:end])
        self.assertNotIn('2d8 por nível do espaço acima do 5º', helper[start:end])
        declaration = self.source.index('s("55-conjurar-elemental"')
        spell = self.source[declaration:declaration + 1700]
        self.assertIn('"Druida, Mago"', spell)
        self.assertIn('8d8', spell)
        self.assertIn('4d8 adicionais', spell)
        self.assertIn('condição Contido', spell)

    def test_conjure_fey_2024_uses_one_d12_slot_scaling(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-conjurar-feerico" -> copy(')
        end = helper.index('"55-conjurar-elementais-menores" -> copy(', start)
        self.assertIn('1d12 por nível do espaço acima do 6º', helper[start:end])
        self.assertNotIn('2d12 por nível do espaço acima do 6º', helper[start:end])
        declaration = self.source.index('s("55-conjurar-feerico"')
        spell = self.source[declaration:declaration + 1500]
        self.assertIn('"Druida"', spell)
        self.assertIn('"18 m"', spell)
        self.assertIn('3d12', spell)
        self.assertIn('Amedrontado', spell)
        self.assertIn('ação bônus', spell)

    def test_conjure_minor_elementals_2024_uses_one_d8_slot_scaling(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-conjurar-elementais-menores" -> copy(')
        end = helper.index('"55-contato-extraplanar" -> copy(', start)
        self.assertIn('1d8 por nível do espaço acima do 4º', helper[start:end])
        self.assertNotIn('2d8 por nível do espaço acima do 4º', helper[start:end])
        declaration = self.source.index('s("55-conjurar-elementais-menores"')
        spell = self.source[declaration:declaration + 1200]
        self.assertIn('Emanação de 4,5 m', spell)
        self.assertIn('+2d8 de dano ácido, frio, fogo ou elétrico', spell)
        self.assertIn('Terreno Difícil', spell)

    def test_conjure_woodland_beings_2024_uses_druid_ranger_and_once_per_turn(self):
        declaration = self.source.index('s("55-conjurar-seres-floresta"')
        spell = self.source[declaration:declaration + 1500]
        self.assertIn('"Druida, Patrulheiro"', spell)
        self.assertIn('Emanação de 3 m', spell)
        self.assertIn('5d8 de dano de força', spell)
        self.assertIn('save="Sabedoria;', spell)
        self.assertIn('uma vez por turno', spell)
        self.assertIn('Desengajar como ação bônus', spell)
        self.assertIn('+1d8 de dano por nível do espaço acima do 4º', spell)

    def test_contact_other_plane_2024_has_dc15_and_exact_failure_effect(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-contato-extraplanar" -> copy(')
        end = helper.index('"55-contingencia" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Inteligência CD 15', spell)
        self.assertIn('até cinco perguntas', spell)
        self.assertIn('Em sucesso', spell)
        self.assertIn('6d6 de dano psíquico', spell)
        self.assertIn('fica Incapacitado até concluir um Descanso Longo', spell)
        self.assertIn('Restauração Maior conjurada em você encerra esse efeito', spell)

    def test_contagion_2024_matches_three_successes_or_failures_and_poisoned_gate(self):
        declaration = self.source.index('s("55-contagio"')
        spell = self.source[declaration:declaration + 1900]
        self.assertIn('"7 dias"', spell)
        self.assertIn('11d8 de dano necrótico', spell)
        self.assertIn('três sucessos ou três falhas', spell)
        self.assertIn('Três sucessos encerram a magia', spell)
        self.assertIn('três falhas fazem a condição durar 7 dias', spell)
        self.assertIn('novo teste de Constituição', spell)

    def test_contingency_2024_triggers_on_first_occurrence_whether_wanted_or_not(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-contingencia" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('magia de 5º círculo ou inferior', spell)
        self.assertIn('tempo de conjuração de uma ação', spell)
        self.assertIn('gasta os espaços de magia de ambas', spell)
        self.assertIn('imediatamente após o gatilho acontecer pela primeira vez, queira você ou não', spell)
        self.assertIn('afeta somente você', spell)
        self.assertIn('encerra a anterior', spell)
        self.assertIn('componente material deixar de estar com você', spell)

    def test_continual_flame_2024_material_cost_and_light_radii_match_srd(self):
        declaration = self.source.index('s("55-chama-continua"')
        spell = self.source[declaration:declaration + 1000]
        self.assertIn('pó de rubi no valor de 50 PO ou mais, consumido', spell)
        self.assertIn('"Até ser dissipada"', spell)
        self.assertIn('Luz plena em raio de 6 m e penumbra por mais 6 m', spell)
        self.assertIn('não produz calor nem consome combustível', spell)
        self.assertIn('Pode ser coberta ou escondida, mas não apagada', spell)



    def test_control_water_2024_has_official_classes_and_four_effects(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-controlar-agua" -> copy(')
        end = helper.index('"55-criar-destruir-agua" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('Clérigo, Druida, Mago', self.source[self.source.index('s("55-controlar-agua"'):self.source.index('s("55-controlar-agua"') + 400])
        self.assertIn('uma mistura de água e poeira', spell)
        for effect in ('Inundação:', 'Separar Água:', 'Redirecionar Fluxo:', 'Redemoinho:'):
            self.assertIn(effect, spell)
        self.assertIn('25% de chance de virar', spell)
        self.assertIn('2d8 de dano contundente', spell)
        self.assertIn('Força (Atletismo)', spell)

    def test_control_weather_2024_matches_five_mile_radius_and_outdoor_limit(self):
        start = self.source.index('s("55-controlar-clima"')
        spell = self.source[start:start + 1800]
        self.assertIn('"Clérigo, Druida, Mago"', spell)
        self.assertIn('Raio de 8 km centrado em você', spell)
        self.assertIn('termina antecipadamente se entrar em um recinto fechado', spell)
        self.assertIn('1d4 × 10 minutos', spell)
        self.assertIn('Precipitação:', spell)
        self.assertIn('Temperatura:', spell)
        self.assertIn('Vento:', spell)

    def test_counterspell_2024_uses_constitution_save_and_does_not_expend_slot(self):
        start = self.source.index('sp("55-contramagica"')
        spell = self.source[start:start + 1300]
        self.assertIn('Constituição; falha: a magia se dissipa sem efeito', spell)
        self.assertIn('ação, ação bônus ou Reação usada para conjurá-la é desperdiçada', spell)
        self.assertIn('esse espaço não é gasto', spell)
        self.assertIn('Feiticeiro, Bruxo, Mago', spell)

    def test_create_food_and_water_2024_matches_quantities_and_spoilage(self):
        start = self.source.index('s("55-criar-comida-agua"')
        spell = self.source[start:start + 1100]
        self.assertIn('45 pounds', spell) if '45 pounds' in spell else self.assertIn('20 kg de comida e 114 litros', spell)
        self.assertIn('114 litros de água fresca', spell)
        self.assertIn('estraga após 24 horas', spell)
        self.assertIn('"Clérigo, Paladino"', spell)

    def test_create_or_destroy_water_2024_uses_sand_and_upcasts_quantity_or_cube(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-criar-destruir-agua" -> copy(')
        end = helper.index('"55-criar-mortos-vivos" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('uma mistura de água e areia', spell)
        self.assertIn('38 litros', spell)
        self.assertIn('Cubo de 9 m', spell)
        self.assertIn('38 litros adicionais', spell)
        self.assertIn('aumenta em 1,5 m', spell)
        self.assertNotIn('apenas 38 litros', spell)

    def test_create_undead_2024_has_corpse_size_control_and_updated_upcast_types(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-criar-mortos-vivos" -> copy(')
        end = helper.index('"55-criacao" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('150 PO para cada cadáver', spell)
        self.assertIn('Humanoides Médios ou Pequenos', spell)
        self.assertIn('só pode conjurar esta magia à noite', spell)
        self.assertIn('Esquivar e só se move para evitar dano', spell)
        self.assertIn('continua a segui-la até completar a tarefa', spell)
        self.assertIn('Carniçais Vorazes ou Aparições', spell)
        self.assertIn('duas Múmias', spell)
        self.assertNotIn('Carniçais Grandes', spell)

    def test_creation_2024_uses_paintbrush_materials_table_and_cube_scaling(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-criacao" -> copy(')
        end = helper.index('"55-curar-ferimentos" -> copy(', start)
        spell = helper[start:end]
        self.assertIn('M (um pincel)', spell)
        self.assertIn('Cubo de 1,5 m', spell)
        self.assertIn('Pendor das Sombras', spell)
        self.assertIn('Matéria vegetal: 24 horas', spell)
        self.assertIn('Pedra ou cristal: 12 horas', spell)
        self.assertIn('Metais preciosos: 1 hora', spell)
        self.assertIn('Gemas: 10 minutos', spell)
        self.assertIn('Adamantina ou mitral: 1 minuto', spell)
        self.assertIn('aumenta em 1,5 m', spell)

    def test_cure_wounds_2024_does_not_exclude_undead_or_constructs(self):
        helper = self._completed_core_overrides()
        start = helper.index('"55-curar-ferimentos" -> copy(')
        end = helper.index('    else -> this', start)
        spell = helper[start:end]
        self.assertIn('2d8 + seu modificador de atributo de conjuração', spell)
        self.assertNotIn('não tem efeito sobre Mortos-Vivos', spell)
        self.assertNotIn('nem Constructos', spell)
        declaration = self.source.index('s("55-curar-ferimentos"')
        self.assertIn('2d8 para cada nível do espaço acima do 1º', self.source[declaration:declaration + 1000])

    def test_dancing_lights_2024_matches_srd_light_radius_spacing_and_movement(self):
        start = self.source.index('s("55-luzes-dancantes"')
        end = self.source.index('s("55-mensagem"', start)
        spell = self.source[start:end]
        self.assertIn('"Ilusão","1 ação","36 m"', spell)
        self.assertIn('"V, S, M (um pouco de fósforo)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Bardo, Feiticeiro, Mago"', spell)
        self.assertIn("até quatro luzes do tamanho de tochas", spell)
        self.assertIn("uma única forma brilhante de tamanho Médio e vagamente humanoide", spell)
        self.assertIn("Penumbra em um raio de 3 m", spell)
        self.assertIn("Ação Bônus", spell)
        self.assertIn("até 18 m", spell)
        self.assertIn("a até 6 m de outra luz criada por esta magia", spell)
        self.assertIn("desaparece se sair do alcance da magia", spell)
        self.assertNotIn("cubo de 9 m", spell)
        self.assertNotIn("distrair observadores", spell)
        self.assertNotIn("marcar um caminho", spell)

    def test_darkness_2024_matches_srd_object_emission_and_light_dispelling(self):
        start = self.source.index('s("55-escuridao"')
        end = self.source.index('s("55-visao-no-escuro"', start)
        spell = self.source[start:end]
        self.assertIn('"Escuridão",2,"Evocação","1 ação","18 m"', spell)
        self.assertIn('"V, M (pele de morcego e um pedaço de carvão)"', spell)
        self.assertIn('"Concentração, até 10 minutos"', spell)
        self.assertIn('"Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn('Esfera de 4,5 m de raio', spell)
        self.assertIn('Emanação de 4,5 m a partir do objeto escolhido', spell)
        self.assertIn('objeto que não esteja sendo vestido ou carregado', spell)
        self.assertIn('Visão no Escuro não atravessa a escuridão', spell)
        self.assertIn('luz não mágica não a ilumina', spell)
        self.assertIn('cobrir o objeto com algo opaco', spell)
        self.assertIn('Luz Plena ou Penumbra criada por magia de 2º círculo ou inferior', spell)
        self.assertIn('essa outra magia é dissipada', spell)

    def test_darkvision_2024_both_catalog_ids_match_srd_45m_rule(self):
        expected = (
            '"Visão no Escuro",2,"Transmutação","1 ação","Toque",'
            '"V, S, M (uma cenoura seca)","8 horas",'
            '"Druida, Patrulheiro, Feiticeiro, Mago"'
        )
        for spell_id in ("55-visao-no-escuro", "55-visao-noturna"):
            start = self.source.index(f's("{spell_id}"')
            end = self.source.index("),", start) + 2
            spell = self.source[start:end]
            self.assertIn(expected, spell)
            self.assertIn("alcance de 45 m", spell)
        self.assertIn('"visaonoescuro" to "darkvision"', self.source)
        self.assertIn('"visaonoturna" to "darkvision"', self.source)

    def test_daylight_2024_both_catalog_ids_match_srd_sunlight_and_dispelling(self):
        expected = (
            '"Luz do Dia",3,"Evocação","1 ação","18 m","V, S","1 hora",'
            '"Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro"'
        )
        for spell_id in ("55-luz-do-dia", "55-luz-dia"):
            start = self.source.index(f's("{spell_id}"')
            end = self.source.index("),", start) + 2
            spell = self.source[start:end]
            self.assertIn(expected, spell)
            self.assertIn("Esfera de 18 m de raio", spell)
            self.assertIn("Emanação de 18 m a partir do objeto escolhido", spell)
            self.assertIn("penumbra por mais 18 m", spell.lower())
            self.assertIn("objeto que não esteja sendo vestido ou carregado", spell)
            self.assertIn("Luz Plena equivalente à luz solar", spell)
            self.assertIn("cobrir o objeto com algo opaco", spell)
            self.assertIn("Escuridão criada por magia de 3º círculo ou inferior", spell)
            self.assertIn("essa outra magia é dissipada", spell)
        self.assertIn('"55-luz-do-dia" to ("Daylight" to "Luz do Dia")', self.source)
        self.assertIn('"55-luz-dia" to ("Daylight" to "Luz do Dia")', self.source)

    def test_death_ward_2024_uses_unrestricted_zero_hp_clause(self):
        start = self.source.index('s("55-protecao-morte"')
        end = self.source.index("),", start) + 2
        spell = self.source[start:end]
        self.assertIn('"Proteção contra a Morte",4,"Abjuração","1 ação","Toque","V, S","8 horas","Clérigo, Paladino"', spell)
        self.assertIn("Na primeira vez em que o alvo seria reduzido a 0 PV antes do fim da magia", spell)
        self.assertIn("em vez disso fica com 1 PV, e a magia termina", spell)
        self.assertIn("Se a magia ainda estiver ativa quando o alvo for sujeito a um efeito que o mataria instantaneamente sem causar dano", spell)
        self.assertIn("esse efeito é negado contra o alvo, e a magia termina", spell)
        self.assertNotIn("sem ser morto instantaneamente", spell)

    def test_delayed_blast_fireball_2024_both_ids_match_srd_accumulation_and_explosion(self):
        declarations = (
            ('sp("55-bola-fogo-retardada"', '55-bola-fogo-retardada'),
            ('s("55-bola-fogo-adiavel"', '55-bola-fogo-adiavel'),
        )
        for declaration, spell_id in declarations:
            start = self.source.index(declaration)
            end = self.source.index("),", start) + 2
            spell = self.source[start:end]
            self.assertIn('"Bola de Fogo', spell)
            self.assertIn('7,"Evocação","1ação","45m"', "".join(spell.split()))
            self.assertIn('"Concentração, até 1 minuto"', spell)
            self.assertIn('"Feiticeiro, Mago"', spell)
            self.assertIn('"V, S, M (', spell)
            self.assertNotIn("pequena bola", spell.lower())
        start = self.source.index('"55-bola-fogo-retardada", "55-bola-fogo-adiavel" -> copy(')
        end = self.source.index('"55-espada-arcana" -> copy(', start)
        override = self.source[start:end]
        self.assertIn('areaOfEffect = "Esfera de 6 m de raio"', override)
        self.assertIn('12d6 de dano de fogo inicial; +1d6 no final de cada turno seu enquanto a magia não terminar', override)
        self.assertIn('Destreza; falha: dano de fogo acumulado total. Sucesso: metade do dano.', override)
        self.assertIn('Quando a magia termina, a conta explode', override)
        self.assertIn('Se uma criatura tocar a conta antes do fim da magia', override)
        self.assertIn('arremessar a conta até 12 m', override)
        self.assertIn('entrar no espaço de uma criatura ou colidir com um objeto sólido', override)
        self.assertIn('objetos inflamáveis na explosão que não estejam sendo vestidos ou carregados começam a queimar', override.lower())
        self.assertIn('O dano-base aumenta em 1d6 por nível do espaço acima do 7º.', override)
        self.assertIn('"55-bola-fogo-retardada" to ("Delayed Blast Fireball" to "Bola de Fogo Adiável")', self.source)
        self.assertIn('"55-bola-fogo-adiavel" to ("Delayed Blast Fireball" to "Bola de Fogo Adiável")', self.source)

    def test_detect_spells_2024_match_srd_page_123_and_regressions(self):
        start = self.source.index('s("55-detectar-bem-mal"')
        end = self.source.index('s("55-retirada-expedita"', start)
        detect_evil = self.source[start:end]
        self.assertIn('"Detectar o Bem e o Mal",1,"Adivinhação","1 ação","Pessoal","V, S","Concentração, até 10 minutos","Clérigo, Paladino"', detect_evil)
        self.assertIn("Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-Vivos", detect_evil)
        self.assertIn("magia Consagrar está ativa no local e onde", detect_evil)
        self.assertIn("30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo", detect_evil)

        start = self.source.index('s("55-detectar-magia"')
        end = self.source.index('s("55-visao-noturna"', start)
        detect_magic = self.source[start:end]
        self.assertIn('"1 ação ou ritual"', detect_magic)
        self.assertIn('"Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo, Mago"', detect_magic)
        self.assertIn('area="Raio de 9 m centrado em você."', detect_magic)
        self.assertIn("usar a Ação Mágica", detect_magic)
        self.assertIn("Se o efeito foi criado por uma magia, você aprende a escola dessa magia", detect_magic)
        self.assertIn("30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo", detect_magic)
        self.assertNotIn("metal comum", detect_magic)

        start = self.source.index('s("55-detectar-veneno-doenca"')
        end = self.source.index('s("55-purificar-alimentos"', start)
        detect_poison = self.source[start:end]
        self.assertIn('"1 ação ou ritual"', detect_poison)
        self.assertIn('"V, S, M (uma folha de teixo)"', detect_poison)
        self.assertIn('"Clérigo, Druida, Paladino, Patrulheiro"', detect_poison)
        self.assertIn("presença e a localização de venenos, criaturas venenosas ou peçonhentas e contágios mágicos a até 9 m", detect_poison)
        self.assertIn("Identifica o tipo de veneno, criatura ou contágio em cada caso", detect_poison)
        self.assertIn("30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo", detect_poison)


    def test_detect_thoughts_2024_matches_srd_sense_read_and_deep_probe_rules(self):
        start = self.source.index('s("55-detectar-pensamentos"')
        end = self.source.index('s("55-polimorfia"', start)
        spell = self.source[start:end]
        self.assertIn('"Detectar Pensamentos",2,"Adivinhação","1 ação","Pessoal","V, S, M (uma moeda de cobre)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago"', spell)
        self.assertIn("Sentir Pensamentos:", spell)
        self.assertIn("conheçam idiomas ou sejam telepáticas, mas não lê o conteúdo", spell)
        self.assertIn("Ler Pensamentos:", spell)
        self.assertIn("escolha uma criatura que possa ver ou cuja presença tenha detectado", spell)
        self.assertIn("Se ela não conhecer idiomas nem for telepática, você não aprende nada", spell)
        self.assertIn("pode usar a Ação Mágica para sondar mais fundo", spell)
        self.assertIn("o alvo faz um teste de resistência de Sabedoria", spell)
        self.assertIn("o alvo sabe que você sondou sua mente", spell)
        self.assertIn("teste de Inteligência (Arcana) contra sua CD de magia", spell)
        self.assertIn("30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo", spell)

    def test_dimension_door_2024_matches_srd_range_willing_creature_and_failure(self):
        start = self.source.index('s("55-porta-dimensional"')
        end = self.source.index('s("55-disfarcar-se"', start)
        spell = self.source[start:end]
        self.assertIn('"Porta Dimensional",4,"Conjuração","1 ação","150 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("possa ver, visualizar ou descrever indicando distância e direção", spell)
        self.assertIn("Pode levar uma criatura voluntária próxima", spell)
        self.assertIn("A criatura voluntária deve estar a até 1,5 m de você", spell)
        self.assertIn("aparece em um espaço a até 1,5 m do destino", spell)
        self.assertIn("cada viajante sofre 4d6 de dano de força e o teletransporte falha", spell)
        self.assertIn('"55-porta-dimensional" -> copy(', self.source)
        self.assertIn("4d6 de dano de força a cada criatura transportada se o destino estiver ocupado ou totalmente preenchido por objetos.", self.source)


    def test_demiplane_2024_matches_srd_room_exit_and_known_links(self):
        start = self.source.index('s("55-semiplano"')
        end = self.source.index('s("55-muralha-espinhos"', start)
        spell = self.source[start:end]
        self.assertIn('"Semiplano",8,"Conjuração","1 ação","18 m","S","1 hora","Feiticeiro, Bruxo, Mago"', spell)

        helper = self.source.index("private fun LibrarySpell.withAlphabeticalSpellBatch14Rules2026()")
        helper_end = self.source.index("private fun LibrarySpell.withAlphabeticalSpellBatch15Rules2026()", helper)
        helper_block = self.source[helper:helper_end]
        case_start = helper_block.index('"55-semiplano" -> copy(')
        override = helper_block[case_start:]
        self.assertIn("porta sombria Média", override)
        self.assertIn("sala vazia de 9 m em cada dimensão", override)
        self.assertIn("objetos no semiplano permanecem lá", override)
        self.assertIn("Criaturas também permanecem, a menos que escolham sair pela porta quando ela desaparece", override)
        self.assertIn("surgem Caídas nos espaços desocupados mais próximos", override)
        self.assertIn("semiplano criado por uma conjuração anterior desta magia", override)
        self.assertIn("conhecer a natureza e o conteúdo de um semiplano criado por outra criatura", override)

    def test_disguise_self_2024_matches_physical_illusion_limits_and_study_action(self):
        start = self.source.index('s("55-disfarcar-se"')
        end = self.source.index('s("55-emaranhar"', start)
        spell = self.source[start:end]
        self.assertIn('"Disfarçar-se",1,"Ilusão","1 ação","Pessoal","V, S","1 hora","Bardo, Feiticeiro, Mago"', spell)
        self.assertIn("até 30 cm mais alto ou mais baixo", spell)
        self.assertIn("mais pesado ou mais leve", spell)
        self.assertIn("mesma disposição básica de membros", spell)
        self.assertIn("não resiste à inspeção física", spell)
        self.assertIn("objetos atravessam partes ilusórias", spell)
        self.assertIn("Ação de Estudar", spell)
        self.assertIn("teste de Inteligência (Investigação) contra sua CD de magia", spell)

    def test_disintegrate_2024_matches_visible_target_force_damage_and_upcast(self):
        start = self.source.index('sp("55-desintegrar"')
        end = self.source.index('sp("55-bola-fogo-retardada"', start)
        spell = self.source[start:end]
        self.assertIn('"Desintegrar",6,"Transmutação","1 ação","18 m"', spell)
        self.assertIn('"Feiticeiro, Mago"', spell)
        self.assertIn("um alvo que você possa ver", spell)
        self.assertIn("10d6 + 40 de dano de força", spell)
        self.assertIn("teste de resistência de Destreza", spell)
        self.assertIn("são desintegrados em pó cinzento", spell)
        self.assertIn("só pode ser restaurada por Ressurreição Verdadeira ou Desejo", spell)
        self.assertIn("objeto não mágico Grande ou menor", spell)
        self.assertIn("Cubo de 3 m de lado", spell)
        self.assertIn("+3d6 de dano por nível do espaço acima do 6º", spell)

    def test_dispel_evil_and_good_2024_matches_srd_dismissal_destinations(self):
        start = self.source.index('s("55-dissipar-bem-mal"')
        end = self.source.index('s("55-praga-insetos"', start)
        spell = self.source[start:end]
        self.assertIn('"Dissipar o Bem e o Mal",5,"Abjuração","1 ação","Pessoal","V, S, M (prata e ferro em pó)","Concentração, até 1 minuto","Clérigo, Paladino"', spell)
        self.assertIn("Celestiais, Elementais, Fadas, Corruptores e Mortos-Vivos", spell)
        self.assertIn("Desvantagem nas jogadas de ataque contra você", spell)
        self.assertIn("Ação Mágica", spell)
        self.assertIn("criatura Possuída ou com a condição Enfeitiçado ou Amedrontado", spell)
        self.assertIn("salvaguarda de Carisma", spell)
        self.assertIn("se ainda não estiver nele", spell)
        self.assertIn("Mortos-Vivos que estejam fora de seu plano natal são enviados ao Shadowfell", spell)
        self.assertIn("Fadas são enviadas ao Feywild", spell)
        self.assertIn('save="Carisma; falha:', spell)


    def test_dispel_magic_2024_includes_ranger_and_upcast_automatic_dispel(self):
        start = self.source.index('s("55-dissipar-magia"')
        end = self.source.index(') else listOf(', start)
        spell = self.source[start:end]
        self.assertIn('"Dissipar Magia",3,"Abjuração","1 ação","36 m","V, S","Instantânea","Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("Magias de 3º círculo ou inferior terminam", spell)
        self.assertIn("CD 10 + o círculo da magia", spell)
        self.assertIn("Em sucesso, a magia termina", spell)
        self.assertIn("encerra automaticamente uma magia no alvo", spell)
        self.assertIn("igual ou inferior ao nível do espaço usado", spell)


    def test_divination_2024_is_present_and_matches_question_scope_and_repeat_chance(self):
        start = self.source.index("private fun srd2024MissingOfficialSpellBatch")
        end = self.source.index("private fun baseSpellCatalog", start)
        batch = self.source[start:end]
        self.assertIn('id = "55-divinacao"', batch)
        self.assertIn('name = "Adivinhação"', batch)
        self.assertIn('englishName = "Divination"', batch)
        self.assertIn('level = 4', batch)
        self.assertIn('school = "Adivinhação"', batch)
        self.assertIn('castingTime = "1 ação ou ritual"', batch)
        self.assertIn('components = "V, S, M (incenso no valor de 25 PO ou mais, consumido)"', batch)
        self.assertIn('classes = "Clérigo, Druida, Mago"', batch)
        self.assertIn("objetivo, evento ou atividade específica que ocorrerá em até sete dias", batch)
        self.assertIn("chance cumulativa de 25%", batch)
        self.assertIn("srd2024MissingOfficialSpellBatch(edition)", self.source)

    def test_divine_favor_and_divine_smite_2024_match_srd_paladin_entries(self):
        start = self.source.index('s("55-favor-divino"')
        end = self.source.index('s("55-escrita-ilusoria"', start)
        favor = self.source[start:end]
        self.assertIn('"Favor Divino",1,"Transmutação","1 ação bônus","Pessoal","V, S","1 minuto","Paladino"', favor)
        self.assertIn("+1d4 de dano radiante adicional", favor)
        self.assertIn("Não exige Concentração", favor)

        start = self.source.index('LibrarySpell("55-golpe-divino"')
        smite = self.source[start:start + 1300]
        self.assertIn('"Destruição Divina", 1, "Evocação"', smite)
        self.assertIn("imediatamente após acertar", smite)
        self.assertIn("2d8 de dano radiante adicional", smite)
        self.assertIn("+1d8 se o alvo for um corruptor ou morto-vivo", smite)
        self.assertIn("+1d8 de dano radiante por nível do espaço acima do 1º", smite)

    def test_divine_word_2024_matches_hit_point_table_and_planar_ejection(self):
        start = self.source.index('s("55-palavra-divina"')
        end = self.source.index('s("55-muralha-prismatica"', start)
        spell = self.source[start:end]
        self.assertIn('"Palavra Sagrada",7,"Evocação","1 ação bônus","9 m","V","Instantânea","Clérigo"', spell)
        self.assertIn("a tabela aplica-se a alvos com 50 PV ou menos", spell)
        self.assertIn("41–50 PV: Surda por 1 minuto", spell)
        self.assertIn("31–40 PV: Cega e Surda por 10 minutos", spell)
        self.assertIn("21–30 PV: Cega, Surda e Atordoada por 1 hora", spell)
        self.assertIn("20 PV ou menos: morre", spell)
        self.assertIn("Independentemente dos PV atuais", spell)
        self.assertIn("não podem retornar ao plano atual por 24 horas", spell)
        self.assertIn("Desejo", spell)

    def test_dominate_beast_2024_matches_ranger_commands_reactions_and_upcasting(self):
        start = self.source.index('s("55-dominar-besta"')
        end = self.source.index('s("55-guardiao-fe"', start)
        spell = self.source[start:end]
        self.assertIn('"Dominar Besta",4,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Druida, Patrulheiro, Feiticeiro"', spell)
        self.assertIn("o alvo fica Enfeitiçado pela duração", spell)
        self.assertIn("emitir comandos sem gastar ação", spell)
        self.assertIn("priorizando a própria proteção", spell)
        self.assertIn("também deve gastar sua própria Reação", spell)
        self.assertIn("Sempre que o alvo sofrer dano", spell)
        self.assertIn("5º círculo: Concentração até 10 minutos", spell)
        self.assertIn("6º: até 1 hora", spell)
        self.assertIn("7º ou superior: até 8 horas", spell)
        self.assertNotIn("assume controle preciso", spell)

    def test_dominate_monster_2024_matches_charm_commands_reaction_and_upcast(self):
        start = self.source.index('sp("55-dominar-monstro"')
        end = self.source.index('sp("55-terremoto"', start)
        spell = self.source[start:end]
        self.assertIn('"Dominar Monstro",8,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 hora","Bardo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("o alvo fica Enfeitiçado", spell)
        self.assertIn("mantém um elo telepático", spell)
        self.assertIn("emitir comandos sem gastar ação", spell)
        self.assertIn("priorizando a própria proteção", spell)
        self.assertIn("também deve gastar sua própria Reação", spell)
        self.assertIn("a Concentração pode durar até 8 horas", spell)

    def test_dream_2024_matches_trance_awake_target_and_terrifying_dream(self):
        start = self.source.index('s("55-sonho"')
        end = self.source.index('s("55-circulo-teletransporte"', start)
        spell = self.source[start:end]
        self.assertIn('"Sonho",5,"Ilusão","1 minuto","Especial","V, S, M (um punhado de areia)","8 horas","Bardo, Bruxo, Mago"', spell)
        self.assertIn("fica Incapacitado e seu Deslocamento é 0", spell)
        self.assertIn("enquanto permanecer adormecido", spell)
        self.assertIn("moldar o ambiente, criando paisagens, objetos e imagens", spell)
        self.assertIn("se lembra perfeitamente do sonho ao acordar", spell)
        self.assertIn("Se o alvo estiver acordado", spell)
        self.assertIn("esperar até o alvo dormir", spell)
        self.assertIn("mensagem de até dez palavras", spell)
        self.assertIn("3d6 de dano psíquico ao acordar", spell)

    def test_druidcraft_2024_matches_all_four_effects_and_sensory_cube(self):
        start = self.source.index('s("55-druidismo"')
        end = self.source.index('s("55-mao-magica"', start)
        spell = self.source[start:end]
        self.assertIn('"Druidismo",0,"Transmutação","1 ação","9 m","V, S","Instantânea","Druida"', spell)
        self.assertIn("Sussurre aos espíritos da natureza", spell)
        self.assertIn("Sensor do Tempo", spell)
        self.assertIn("próximas 24 horas", spell)
        self.assertIn("dura 1 rodada", spell)
        self.assertIn("Florescimento", spell)
        self.assertIn("Efeito Sensorial", spell)
        self.assertIn("Cubo de 1,5 m", spell)
        self.assertIn("Brincadeira com Fogo", spell)
        self.assertIn("fogueira", spell)

    def test_earthquake_2024_matches_srd_fissures_structures_and_collapse(self):
        start = self.source.index('sp("55-terremoto"')
        end = self.source.index('sp("55-explosao-solar"', start)
        spell = self.source[start:end]
        self.assertIn('"Terremoto",8,"Transmutação","1 ação","150 m","V, S, M (uma pedra fraturada)","Concentração, até 1 minuto","Clérigo, Druida, Feiticeiro"', spell)
        self.assertIn('area="Círculo de 30 m de raio; o solo torna-se Terreno Difícil."', spell)
        self.assertIn("cada criatura no chão na área faz o teste", spell)
        self.assertIn("1d6 fissuras", spell)
        self.assertIn("não podem ficar sob estruturas", spell)
        self.assertIn("profundidade de 1d10 × 3 m, largura de 3 m", spell)
        self.assertIn("acompanha a borda enquanto ela se abre", spell)
        self.assertIn("sofrem 50 de dano contundente", spell)
        self.assertIn("12d6 contundente", spell)
        self.assertIn("Soterradas", spell)
        self.assertIn("Força (Atletismo) CD 20", spell)


    def test_eldritch_blast_2024_targets_creature_or_object_and_scales_beams(self):
        start = self.source.index("private fun srd2024MissingOfficialSpellBatch")
        end = self.source.index("private fun baseSpellCatalog", start)
        batch = self.source[start:end]
        start = batch.index('id = "55-rajada-mistica"')
        spell = batch[start:]
        self.assertIn('name = "Rajada Mística"', spell)
        self.assertIn('englishName = "Eldritch Blast"', spell)
        self.assertIn('level = 0', spell)
        self.assertIn('school = "Evocação"', spell)
        self.assertIn('classes = "Bruxo"', spell)
        self.assertIn('range = "36 m"', spell)
        self.assertIn("criatura ou objeto dentro do alcance", spell)
        self.assertIn("1d10 de dano de força por feixe", spell)
        self.assertIn("Dois feixes no nível 5, três feixes no nível 11 e quatro feixes no nível 17", spell)
        self.assertIn("jogada de ataque separada", spell)

    def test_elementalism_2024_includes_all_five_effects_and_area_limits(self):
        start = self.source.index('"55-elementalismo" -> copy(')
        end = self.source.index('"55-orbe-cromatico" -> copy(', start)
        spell = self.source[start:end]
        self.assertIn('englishName = "Elementalism"', spell)
        self.assertIn("Chamar o Ar", spell)
        self.assertIn("Chamar a Terra", spell)
        self.assertIn("Chamar o Fogo", spell)
        self.assertIn("Chamar a Água", spell)
        self.assertIn("Esculpir Elemento", spell)
        self.assertIn("Cubo de 1,5 m", spell)
        self.assertIn("quadrado de 1,5 m", spell)
        self.assertIn("Cubo de 30 cm", spell)
        self.assertIn("não afeta o que estiver sendo mantido aberto", spell)
        self.assertIn("aroma permanece por 1 minuto", spell)
        self.assertIn("evaporando em 1 minuto", spell)
        self.assertIn("a forma dura 1 hora", spell)


    def test_enhance_ability_2024_matches_srd_components_targets_and_upcasting(self):
        start = self.source.index('s("55-aprimorar-habilidade"')
        end = self.source.index('s("55-ampliar-reduzir"', start)
        spell = self.source[start:end]
        self.assertIn('"Aprimorar Atributo",2,"Transmutação","1 ação","Toque","V, S, M (um pelo ou uma pena)","Concentração, até 1 hora","Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro, Mago"', spell)
        self.assertIn("Você toca uma criatura e escolhe Força, Destreza, Inteligência, Sabedoria ou Carisma", spell)
        self.assertIn("Vantagem em testes de atributo que usem o atributo escolhido", spell)
        self.assertIn("+1 criatura por nível do espaço acima do 2º", spell)
        self.assertIn("um atributo diferente para cada alvo", spell)
        self.assertNotIn("de uma Besta", spell)
        self.assertNotIn("Constituição é uma opção", spell)


    def test_enhance_ability_2024_matches_five_abilities_and_slot_upcast(self):
        start = self.source.index('s("55-aprimorar-habilidade"')
        end = self.source.index('s("55-ampliar-reduzir"', start)
        spell = self.source[start:end]
        self.assertIn('"Aprimorar Atributo",2,"Transmutação","1 ação","Toque","V, S, M (um pelo ou uma pena)","Concentração, até 1 hora","Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro, Mago"', spell)
        for ability in ("Força", "Destreza", "Inteligência", "Sabedoria", "Carisma"):
            self.assertIn(ability, spell)
        self.assertIn("Vantagem em testes de atributo", spell)
        self.assertIn("+1 criatura por nível do espaço acima do 2º", spell)
        self.assertIn("atributo diferente para cada alvo", spell)

    def test_enlarge_reduce_2024_matches_object_target_and_both_effects(self):
        start = self.source.index('s("55-ampliar-reduzir"')
        end = self.source.index('s("55-detectar-armadilhas"', start)
        spell = self.source[start:end]
        self.assertIn('"Aumentar/Reduzir",2,"Transmutação","1 ação","9 m","V, S, M (uma pitada de ferro em pó)","Concentração, até 1 minuto","Bardo, Druida, Feiticeiro, Mago"', spell)
        self.assertIn("objeto alvo não pode estar sendo vestido nem carregado", spell)
        self.assertIn("criatura involuntária", spell)
        self.assertIn("Vantagem em testes de Força e salvaguardas de Força", spell)
        self.assertIn("Desvantagem em testes de Força e salvaguardas de Força", spell)
        self.assertIn("causam 1d4 de dano adicional", spell)
        self.assertIn("causam 1d4 de dano a menos", spell)
        self.assertIn("Qualquer item que ela solte volta imediatamente ao tamanho normal", spell)
        self.assertIn("armas arremessadas e munições voltam ao tamanho normal", spell)

    def test_ensnaring_strike_2024_exists_and_matches_ranger_restrain_damage_escape(self):
        start = self.source.index("private fun srd2024MissingOfficialSpellBatch")
        end = self.source.index("private fun baseSpellCatalog", start)
        batch = self.source[start:end]
        spell_start = batch.index('id = "55-golpe-constritor"')
        spell = batch[spell_start:]
        self.assertIn('name = "Golpe Constritor"', spell)
        self.assertIn('englishName = "Ensnaring Strike"', spell)
        self.assertIn('level = 1', spell)
        self.assertIn('school = "Conjuração"', spell)
        self.assertIn('castingTime = "Ação Bônus, imediatamente após acertar uma criatura com um ataque usando arma"', spell)
        self.assertIn('range = "Pessoal"', spell)
        self.assertIn('components = "V"', spell)
        self.assertIn('duration = "Concentração, até 1 minuto"', spell)
        self.assertIn('classes = "Patrulheiro"', spell)
        self.assertIn("criaturas Grandes ou maiores têm Vantagem", spell)
        self.assertIn("condição Contido", spell)
        self.assertIn("1d6 de dano perfurante no início de cada um de seus turnos", spell)
        self.assertIn("Força (Atletismo) contra sua CD de magia", spell)
        self.assertIn("O dano aumenta em 1d6 por nível do espaço acima do 1º", spell)

    def test_entangle_2024_uses_restrained_condition_and_athletics_escape(self):
        start = self.source.index('s("55-emaranhar"')
        end = self.source.index('s("55-medo"', start)
        spell = self.source[start:end]
        self.assertIn('"Emaranhar",1,"Conjuração","1 ação","27 m","V, S","Concentração, até 1 minuto","Druida, Patrulheiro"', spell)
        self.assertIn("Quadrado de 6 m", spell)
        self.assertIn("Terreno Difícil", spell)
        self.assertIn("Força; falha: condição Contido", spell)
        self.assertIn("Todas as criaturas, exceto você, na área quando a magia é conjurada", spell)
        self.assertIn("teste de Força (Atletismo) contra sua CD de magia", spell)
        self.assertIn("Uma criatura Contida pode usar uma ação", spell)
        self.assertIn("As plantas desaparecem quando a magia termina", spell)
        self.assertNotIn("Enredado", spell)

    def test_enthrall_2024_is_mapped_and_applies_perception_penalty_except_combatants(self):
        start = self.source.index('s("55-cativar"')
        end = self.source.index('s("55-mesclar-pedra"', start)
        spell = self.source[start:end]
        self.assertIn('"Cativar",2,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Bardo, Bruxo"', spell)
        self.assertIn('englishName = "Enthrall"', spell)
        self.assertIn("Criaturas escolhidas que você possa ver a até 18 m", spell)
        self.assertIn("Sabedoria; sucesso: a criatura não sofre o efeito", spell)
        self.assertIn("Criaturas com as quais você ou seus aliados estejam lutando são automaticamente bem-sucedidas", spell)
        self.assertIn("Em falha, o alvo sofre uma penalidade de –10 em testes de Sabedoria (Percepção)", spell)
        self.assertIn("Percepção Passiva pela duração", spell)

    def test_etherealness_2024_matches_border_plane_movement_and_shunting(self):
        start = self.source.index('s("55-eterealidade"')
        end = self.source.index('s("55-esfera-congelante"', start)
        spell = self.source[start:end]
        self.assertIn('"Eterealidade",7,"Conjuração","1 ação","Pessoal","V, S","Até 8 horas","Bardo, Clérigo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("Fronteira Etérea", spell)
        self.assertIn("mover-se verticalmente custa o dobro do deslocamento", spell)
        self.assertIn("em tons de cinza e não enxerga além de 18 m", spell)
        self.assertIn("Só pode afetar e ser afetado", spell)
        self.assertIn("espaço desocupado mais próximo", spell)
        self.assertIn("dano de força igual ao dobro do número de pés que foi deslocado", spell)
        self.assertIn("termina imediatamente se conjurada no Plano Etéreo", spell)
        self.assertIn("até três criaturas voluntárias", spell)
        self.assertIn("Para cada nível do espaço de magia acima do 7º", spell)
        self.assertNotIn("no total, incluindo você", spell)
        self.assertIn("a até 3 m de você", spell)

    def test_expeditious_retreat_2024_takes_dash_when_cast_and_bonus_action_later(self):
        start = self.source.index('s("55-retirada-expedita"')
        end = self.source.index('s("55-vida-falsa"', start)
        spell = self.source[start:end]
        self.assertIn('"Retirada Acelerada",1,"Transmutação","1 ação bônus","Pessoal","V, S","Concentração, até 10 minutos","Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("Ao conjurar a magia, você realiza imediatamente a ação Disparada", spell)
        self.assertIn("como uma Ação Bônus em cada um dos seus turnos", spell)

    def test_eyebite_2024_matches_three_effects_and_repeat_magic_action(self):
        start = self.source.index('s("55-olhar-maligno"')
        end = self.source.index('s("55-transformar-em-pedra"', start)
        spell = self.source[start:end]
        self.assertIn('"Olhar Voraz",6,"Necromancia","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("criatura que você possa ver a até 18 m de você", spell)
        self.assertIn("salvaguarda de Sabedoria", spell)
        self.assertIn("Sono: o alvo fica Inconsciente", spell)
        self.assertIn("outra criatura usar uma ação para despertá-lo", spell)
        self.assertIn("Pânico: o alvo fica Amedrontado", spell)
        self.assertIn("ação Disparada", spell)
        self.assertIn("a pelo menos 18 m de você onde não possa vê-lo", spell)
        self.assertIn("Náusea: o alvo fica Envenenado", spell)
        self.assertIn("Ação Mágica para afetar outra criatura", spell)
        self.assertIn("obtido sucesso na salvaguarda contra esta conjuração", spell)

    def test_enlarge_reduce_2024_matches_srd_size_saves_and_equipment_rules(self):
        start = self.source.index('s("55-ampliar-reduzir"')
        end = self.source.index('s("55-detectar-armadilhas"', start)
        spell = self.source[start:end]
        self.assertIn('"Aumentar/Reduzir",2,"Transmutação","1 ação","9 m","V, S, M (uma pitada de ferro em pó)","Concentração, até 1 minuto","Bardo, Druida, Feiticeiro, Mago"', spell)
        self.assertIn("uma criatura ou objeto que possa ver dentro do alcance", spell)
        self.assertIn("não pode estar sendo vestido nem carregado", spell)
        self.assertIn("criatura involuntária pode fazer a salvaguarda", spell)
        self.assertIn("Tudo o que uma criatura afetada estiver vestindo ou carregando muda de tamanho junto com ela", spell)
        self.assertIn("Qualquer item que ela solte volta imediatamente ao tamanho normal", spell)
        self.assertIn("armas arremessadas e munições voltam ao tamanho normal logo após acertarem ou errarem", spell)
        self.assertIn("Vantagem em testes de Força e salvaguardas de Força", spell)
        self.assertIn("Desvantagem em testes de Força e salvaguardas de Força", spell)
        self.assertIn("causam 1d4 de dano adicional ao acertar", spell)
        self.assertIn("causam 1d4 de dano a menos ao acertar (mínimo 1)", spell)


    def test_fabricate_2024_matches_material_size_skill_and_quality_limits(self):
        start = self.source.index('id = "55-fabricar"')
        end = self.source.index('id = "55-bola-fogo"', start)
        spell = self.source[start:end]
        self.assertIn('name = "Fabricar"', spell)
        self.assertIn('englishName = "Fabricate"', spell)
        self.assertIn('level = 4', spell)
        self.assertIn('school = "Transmutação"', spell)
        self.assertIn('classes = "Mago"', spell)
        self.assertIn('castingTime = "10 minutos"', spell)
        self.assertIn('range = "36 m"', spell)
        self.assertIn('components = "V, S"', spell)
        self.assertIn('duration = "Instantânea"', spell)
        self.assertIn("matérias-primas que possa ver no alcance", spell)
        self.assertIn("produtos acabados do mesmo material", spell)
        self.assertIn("objeto Grande ou menor", spell)
        self.assertIn("Cubo de 3 m de lado", spell)
        self.assertIn("oito Cubos de 1,5 m conectados", spell)
        self.assertIn("objeto não pode ser maior que Médio", spell)
        self.assertIn("Cubo de 1,5 m", spell)
        self.assertIn("A qualidade do objeto depende da qualidade da matéria-prima", spell)
        self.assertIn("Criaturas e itens mágicos não podem ser criados", spell)
        self.assertIn("proficiente com as Ferramentas de Artesão", spell)

    def test_fireball_2024_matches_8d6_area_save_and_scaling(self):
        start = self.source.index('id = "55-bola-fogo"')
        end = self.source.index('id = "55-tempestade-fogo"', start)
        spell = self.source[start:end]
        self.assertIn('englishName = "Fireball"', spell)
        self.assertIn('level = 3', spell)
        self.assertIn('classes = "Feiticeiro, Mago"', spell)
        self.assertIn('range = "45 m"', spell)
        self.assertIn('components = "V, S, M (uma bola de guano de morcego e enxofre)"', spell)
        self.assertIn('areaOfEffect = "Esfera de 6 m de raio."', spell)
        self.assertIn('damageOrHealing = "8d6 de dano de fogo."', spell)
        self.assertIn("Destreza; falha: dano total. Sucesso: metade do dano.", spell)
        self.assertIn("A explosão contorna esquinas", spell)
        self.assertIn('"55-bola-fogo" to ("Fireball" to "Bola de Fogo")', self.source)
        self.assertIn("+1d6 de dano por nível do espaço acima do 3º", spell)

    def test_fire_storm_2024_matches_ten_contiguous_cubes_and_7d10(self):
        start = self.source.index('id = "55-tempestade-fogo"')
        end = self.source.index('id = "55-voar"', start)
        spell = self.source[start:end]
        self.assertIn('englishName = "Fire Storm"', spell)
        self.assertIn('level = 7', spell)
        self.assertIn('classes = "Clérigo, Druida, Feiticeiro"', spell)
        self.assertIn('range = "45 m"', spell)
        self.assertIn("Até dez Cubos de 3 m de lado", spell)
        self.assertIn("cada um contíguo a pelo menos outro", spell)
        self.assertIn('damageOrHealing = "7d10 de dano de fogo."', spell)
        self.assertIn("Destreza; falha: dano total. Sucesso: metade do dano.", spell)
        self.assertIn("Objetos inflamáveis", spell)

    def test_fly_2024_matches_touch_willing_target_hover_and_upcast(self):
        start = self.source.index('id = "55-voar"')
        end = self.source.index("private fun baseSpellCatalog", start)
        spell = self.source[start:end]
        self.assertIn('englishName = "Fly"', spell)
        self.assertIn('level = 3', spell)
        self.assertIn('classes = "Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn('range = "Toque"', spell)
        self.assertIn('duration = "Concentração, até 10 minutos"', spell)
        self.assertIn("criatura voluntária", spell)
        self.assertIn("Deslocamento de Voo de 18 m e pode pairar", spell)
        self.assertIn("o alvo cai se ainda estiver no ar", spell)
        self.assertIn("uma criatura adicional como alvo por nível do espaço acima do 3º", spell)

    def test_faerie_fire_2024_outlines_objects_and_creatures_and_grants_attack_advantage(self):
        start = self.source.index('sp("55-fogo-das-fadas"')
        end = self.source.index('sp("55-pressentir-futuro"', start)
        spell = self.source[start:end]
        self.assertIn('"Fogo das Fadas", 1, "Evocação", "1 ação", "18 m"', spell)
        self.assertIn('"Bardo, Druida"', spell)
        self.assertIn("Objetos e criaturas afetados emitem Penumbra em um raio de 3 m", spell)
        self.assertIn("não podem se beneficiar da condição Invisível", spell)
        self.assertIn("Jogadas de ataque contra uma criatura ou objeto afetado têm Vantagem", spell)

    def test_faithful_hound_2024_matches_bark_truesight_bite_and_magic_action_move(self):
        start = self.source.index('s("55-cao-fiel"')
        end = self.source.index('s("55-assassino-fantasmagorico"', start)
        spell = self.source[start:end]
        self.assertIn('"Cão Fiel de Mordenkainen",4,"Conjuração","1 ação","9 m"', spell)
        self.assertIn('"Mago"', spell)
        self.assertIn("O cão late alto", spell)
        self.assertIn("Somente você vê o cão", spell)
        self.assertIn("intangível e invulnerável", spell)
        self.assertIn("Visão Verdadeira a até 9 m", spell)
        self.assertIn("4d8 de dano de força", spell)
        self.assertIn("separados por mais de 91 m", spell)
        self.assertIn("ação Mágica para movê-lo até 9 m", spell)

    def test_false_life_2024_has_sorcerer_wizard_and_instantaneous_duration(self):
        start = self.source.index('s("55-vida-falsa"')
        end = self.source.index('s("55-armadura-arcana"', start)
        spell = self.source[start:end]
        self.assertIn('"Vitalidade Vazia",1,"Necromancia","1 ação","Pessoal"', spell)
        self.assertIn('"Instantânea","Feiticeiro, Mago"', spell)
        self.assertIn("2d4 + 4 pontos de vida temporários", spell)
        self.assertIn("5 PV temporários adicionais por nível do espaço acima do 1º", spell)
        self.assertIn("duram até serem perdidos ou até você concluir um Descanso Longo", spell)
        self.assertIn("não se acumulam", spell)
        self.assertIn("escolha entre manter os atuais ou receber os novos", spell)
        self.assertNotIn("a magia terminar", spell)

    def test_fear_and_feather_fall_2024_match_save_escape_and_five_targets(self):
        start = self.source.index('s("55-medo"')
        end = self.source.index('s("55-encontrar-familiar"', start)
        block = self.source[start:end]
        fear_end = block.index('s("55-queda-suave"')
        fear = block[:fear_end]
        feather = block[fear_end:]
        self.assertIn('"Medo",3,"Ilusão","1 ação","Pessoal"', fear)
        self.assertIn("Cone de 9 m", fear)
        self.assertIn("a criatura usa a ação Disparada", fear)
        self.assertIn("pelo caminho mais seguro", fear)
        self.assertIn("pode repetir o teste", fear)
        self.assertIn('"Queda Suave",1,"Transmutação"', feather)
        self.assertIn("Até cinco criaturas em queda", feather)
        self.assertIn("18 m por rodada", feather)
        self.assertIn("não sofre dano da queda", feather)

    def test_find_familiar_2024_matches_forms_types_telepathy_and_touch_delivery(self):
        start = self.source.index('s("55-encontrar-familiar"')
        end = self.source.index('s("55-raio-de-fogo"', start)
        spell = self.source[start:end]
        self.assertIn('"Convocar Familiar",1,"Conjuração","1 hora ou ritual","3 m"', spell)
        self.assertIn('"Mago"', spell)
        self.assertIn("incenso aceso no valor de 10 PO ou mais, consumido", spell)
        self.assertIn("Celestial, Feérico ou Ínfero", spell)
        self.assertIn("ND 0", spell)
        self.assertIn("a até 30 m de você", spell)
        self.assertIn("usa sua Reação no momento da conjuração", spell)
        self.assertIn("Você não pode ter mais de um familiar", spell)

    def test_find_steed_2024_matches_full_otherworldly_steed_stat_block_and_actions(self):
        start = self.source.index('sp("55-encontrar-montaria"')
        spell = self.source[start:start + 5200]
        self.assertIn('"Encontrar Montaria",2,"Conjuração","1 ação","9 m","V, S","Instantânea","Paladino"', spell)
        self.assertIn("em um espaço desocupado dentro do alcance", spell)
        self.assertIn("Se você já tiver uma montaria criada por esta magia, ela é substituída pela nova", spell)
        self.assertIn("Celestial, Feérico ou Corruptor", spell)
        self.assertIn("alinhamento Neutro", spell)
        self.assertIn("CA 10 + nível do espaço", spell)
        self.assertIn("PV 5 + 10 por nível, com um Dado de Vida d10 por nível", spell)
        self.assertIn("For 18 (+4), Des 12 (+1), Con 14 (+2), Int 6 (-2), Sab 12 (+1), Car 8 (-1)", spell)
        self.assertIn("Salvaguardas: For +4, Des +1, Con +2, Int -2, Sab +1, Car -1", spell)
        self.assertIn("ND inexistente (0 XP); Bônus de Proficiência igual ao seu", spell)
        self.assertIn("telepatia a 1,6 km somente com você", spell)
        self.assertIn("compartilha sua iniciativa", spell)
        self.assertIn("passa a agir por conta própria para protegê-lo", spell)
        self.assertIn("Vínculo Vital", spell)
        self.assertIn("Pancada Sobrenatural: ataque mágico corpo a corpo", spell)
        self.assertIn("Toque Curativo (Healing Touch)", spell)
        self.assertIn("Passo Feérico (Fey Step)", spell)
        self.assertIn("espaço desocupado à sua escolha a até 18 m de onde ela está", spell)
        self.assertIn("Olhar Terrível (Fell Glare)", spell)
        self.assertIn("salvaguarda de Sabedoria contra sua CD de magia", spell)
        self.assertIn("cada uma recupera o uso após Descanso Longo", spell)

    def test_find_traps_2024_defines_trap_and_general_danger_without_location(self):
        start = self.source.index('s("55-detectar-armadilhas"')
        end = self.source.index('s("55-lamina-flamejante"', start)
        spell = self.source[start:end]
        self.assertIn('"Encontrar Armadilhas",2,"Adivinhação","1 ação","36 m","V, S","Instantânea","Clérigo, Druida, Patrulheiro"', spell)
        self.assertIn("dentro do alcance e da linha de visão", spell)
        self.assertIn("objeto ou mecanismo criado para causar dano ou perigo", spell)
        self.assertIn("Alarme, Glifo de Proteção ou um fosso mecânico", spell)
        self.assertIn("não revela fraquezas naturais", spell)
        self.assertIn("não sua localização", spell)
        self.assertIn("natureza geral do perigo", spell)

    def test_find_the_path_2024_requires_familiarity_and_identifies_each_direct_path(self):
        start = self.source.index('s("55-encontrar-caminho"')
        end = self.source.index('s("55-barreira-laminas"', start)
        spell = self.source[start:end]
        self.assertIn('"Encontrar o Caminho",6,"Adivinhação","1 minuto","Pessoal"', spell)
        self.assertIn('"Bardo, Clérigo, Druida"', spell)
        self.assertIn("ser familiarizado com o destino", spell)
        self.assertIn("outro plano, for móvel ou não for específico", spell)
        self.assertIn("sabe a distância e a direção até ele", spell)
        self.assertIn("escolha de caminhos ao longo da rota", spell)
        self.assertIn("qual deles é o mais direto", spell)

    def test_fire_bolt_and_fire_shield_2024_match_attack_scaling_light_and_retaliation(self):
        start = self.source.index('s("55-raio-de-fogo"')
        end = self.source.index('s("55-esfera-flamejante"', start)
        block = self.source[start:end]
        shield = block[block.index('s("55-escudo-de-fogo"'):]
        bolt = block[:block.index('s("55-escudo-de-fogo"')]
        self.assertIn('"Raio de Fogo",0,"Evocação","1 ação","36 m"', bolt)
        self.assertIn('"Feiticeiro, Mago"', bolt)
        self.assertIn("1d10 de dano de fogo", bolt)
        self.assertIn("2d10 no nível 5, 3d10 no 11 e 4d10 no 17", bolt)
        self.assertIn("objeto inflamável atingido", bolt)
        self.assertIn('"Escudo de Fogo",4,"Evocação","1 ação","Pessoal"', shield)
        self.assertIn('"Druida, Feiticeiro, Mago"', shield)
        self.assertIn("10 minutos", shield)
        self.assertIn("escudo quente concede Resistência a dano de frio", shield)
        self.assertIn("escudo frio concede Resistência a dano de fogo", shield)
        self.assertIn("Luz Plena em um raio de 3 m e Penumbra por mais 3 m", shield)
        self.assertIn("2d8 de fogo ou frio", shield)

    def test_flame_blade_and_flame_strike_2024_match_damage_light_and_slot_progression(self):
        start = self.source.index('s("55-lamina-flamejante"')
        end = self.source.index('s("55-marca-incandescente"', start)
        blade = self.source[start:end]
        self.assertIn('"Lâmina Flamejante",2,"Evocação","1 ação bônus","Pessoal"', blade)
        self.assertIn('"Druida, Feiticeiro"', blade)
        self.assertIn("3d6 + seu modificador de atributo de conjuração", blade)
        self.assertIn("cimitarra", blade)
        flame = self.source.index('s("55-coluna-chamas"')
        strike = self.source[flame:flame+1100]
        self.assertIn('"Coluna de Chamas",5,"Evocação"', strike)
        self.assertIn("5d6 de dano de fogo e 5d6 de dano radiante", strike)
        self.assertIn("+1d6 de dano de fogo e +1d6 de dano radiante por nível do espaço acima do 5º", strike)

    def test_flaming_sphere_and_flesh_to_stone_2024_match_area_damage_and_saves(self):
        start = self.source.index('s("55-esfera-flamejante"')
        end = self.source.index('s("55-nevoa"', start)
        sphere = self.source[start:end]
        self.assertIn('"Esfera Flamejante",2,"Conjuração","1 ação","18 m"', sphere)
        self.assertIn('"Druida, Feiticeiro, Mago"', sphere)
        self.assertIn("2d6 de dano de fogo", sphere)
        self.assertIn("mova a esfera até 9 m", sphere)
        self.assertIn("passar por barreiras de até 1,5 m", sphere)
        self.assertIn("saltar vãos de até 3 m", sphere)
        self.assertIn("+1d6 de dano por nível de espaço acima do 2º", sphere)
        fleshStart = self.source.index('s("55-transformar-em-pedra"')
        flesh = self.source[fleshStart:fleshStart+1700]
        self.assertIn('"Carne para Pedra",6,"Transmutação"', flesh)
        self.assertIn("Três sucessos", flesh)
        self.assertIn("três falhas", flesh)
        self.assertIn("Constructos têm sucesso automático", flesh)

    def test_floating_disk_2024_matches_weight_distance_and_vertical_restriction(self):
        start = self.source.index('s("55-disco-flutuante"')
        end = self.source.index('s("55-boca-magica"', start)
        spell = self.source[start:end]
        self.assertIn('"Disco Flutuante",1,"Conjuração","1 ação (ritual)","9 m"', spell)
        self.assertIn("Disco de 90 cm de diâmetro, flutuando a 90 cm do chão", spell)
        self.assertIn("sustenta até 227 kg", spell)
        self.assertIn("a até 6 m", spell)
        self.assertIn("desníveis de 3 m ou mais", spell)
        self.assertIn("a mais de 30 m de você", spell)

    def test_fog_cloud_2024_is_heavily_obscured_until_strong_wind_disperses_it(self):
        start = self.source.index('s("55-nevoa"')
        end = self.source.index('s("55-forma-gasosa"', start)
        spell = self.source[start:end]
        self.assertIn('"Névoa Obscurecente",1,"Conjuração","1 ação","36 m"', spell)
        self.assertIn("Esfera de 6 m de raio", spell)
        self.assertIn("Pesadamente Obscurecida", spell)
        self.assertIn("vento forte", spell)
        self.assertNotIn("vento moderado", spell)
        self.assertIn("+6 m de raio por nível acima do 1º", spell)

    def test_forbiddance_2024_matches_area_planar_travel_creature_types_and_password(self):
        start = self.source.index('s("55-proibicao"')
        end = self.source.index('s("55-guardioes-protecao"', start)
        spell = self.source[start:end]
        self.assertIn('"Proibição",6,"Abjuração","10 minutos ou ritual","Toque"', spell)
        self.assertIn("Clérigo", spell)
        self.assertIn("Até 3.720 m² de piso e 9 m de altura", spell)
        self.assertIn("não podem se teleportar para dentro da área", spell)
        self.assertIn("viagem planar", spell)
        self.assertIn("Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos", spell)
        self.assertIn("5d10 de dano radiante ou necrótico", spell)
        self.assertIn("senha que evita o dano", spell)
        self.assertIn("30 dias", spell)

    def test_guards_and_wards_2024_matches_layout_password_four_effects_and_dispel_rules(self):
        start = self.source.index('s("55-guardioes-protecao"')
        end = self.source.index('s("55-aura-sagrada"', start)
        spell = self.source[start:end]
        self.assertIn('"Proteger Fortaleza",6,"Abjuração","1 hora","Toque"', spell)
        self.assertIn('"V, S, M (bastão de prata no valor mínimo de 10 PO)","24 horas","Bardo, Mago"', spell)
        self.assertIn("Até 232 m² de piso e 6 m de altura", spell)
        self.assertIn("100 quadrados contíguos de 1,5 m", spell)
        self.assertIn("25 quadrados contíguos de 3 m", spell)
        self.assertIn("senha em voz alta a até 1,5 m da área protegida", spell)
        self.assertIn("Pesadamente Obscurecidos", spell)
        self.assertIn("50% de chance", spell)
        self.assertIn("Tranca Arcana", spell)
        self.assertIn("até dez portas", spell)
        self.assertIn("teias preenchem as escadas de cima a baixo", spell)
        self.assertIn("voltam a crescer em 10 minutos", spell)
        self.assertIn("Efeito mágico adicional (escolha um)", spell)
        self.assertIn("Luzes Dançantes em quatro corredores", spell)
        self.assertIn("Boca Mágica em dois locais", spell)
        self.assertIn("Nuvem Fétida em dois locais", spell)
        self.assertIn("vapores retornam em 10 minutos", spell)
        self.assertIn("Lufada de Vento contínua", spell)
        self.assertIn("Sugestão em um quadrado de 1,5 m", spell)
        self.assertIn("Dissipar Magia não afeta Proteger Fortaleza", spell)
        self.assertIn("se todos os quatro forem dissipados, a magia termina", spell)
        self.assertIn("diariamente por 365 dias sobre a mesma área", spell)

    def test_forcecage_2024_matches_cage_box_escape_ethereal_and_no_dispel(self):
        start = self.source.index('sp("55-gaiola-de-forca"')
        end = self.source.index('sp("55-inverter-gravidade"', start)
        spell = self.source[start:end]
        self.assertIn('"Gaiola de Força",7,"Evocação","1 ação","30 m"', spell)
        self.assertIn('"Concentração, até 1 hora"', spell)
        self.assertIn("pó de rubi de pelo menos 1.500 PO, consumido", spell)
        self.assertIn("Gaiola de até 6 m de lado ou caixa sólida de até 3 m de lado", spell)
        self.assertIn("teste de Carisma", spell)
        self.assertIn("Plano Etéreo", spell)
        self.assertIn("Dissipar Magia não a encerra", spell)
        self.assertIn("prisão imóvel e invisível", spell.lower())
        self.assertIn("Criaturas completamente dentro ficam presas", spell)
        self.assertIn("parcialmente dentro ou grandes demais são empurradas para fora", spell)
        self.assertIn("Na forma de jaula, as barras permitem a passagem de matéria e magias", spell)
        self.assertIn("na forma de caixa sólida, nenhuma matéria atravessa", spell)
        self.assertIn("magias não podem ser conjuradas para dentro ou para fora", spell)
        self.assertIn("não pode sair por meios não mágicos", spell)
        self.assertIn("teste de Carisma", spell)
        self.assertIn("sucesso permite sair", spell)
        self.assertIn("falha desperdiça a magia ou efeito", spell)
        self.assertIn("se estende ao Plano Etéreo", spell)

        override_start = self.source.index('"55-gaiola-de-forca", "55-jaula-forca" -> copy(')
        override_end = self.source.index('"5e-bola-fogo-retardada"', override_start)
        override = self.source[override_start:override_end]
        self.assertIn("barras de 1,3 cm de diâmetro espaçadas 1,3 cm", override)
        self.assertIn("Caixa sólida: cubo de até 3 m de lado", override)
        self.assertIn('"55-gaiola-de-forca" to ("Forcecage" to "Cárcere de Energia")', self.source)
        self.assertIn('"55-jaula-forca" to ("Forcecage" to "Cárcere de Energia")', self.source)


    def test_foresight_2024_uses_d20_tests_and_keeps_2014_rules_separate(self):
        for spell_id in ("55-previsao", "55-sexto-sentido"):
            start = self.source.index(f's("{spell_id}"')
            foresight = self.source[start:start + 850]
            self.assertIn('"Sexto Sentido", 9, "Adivinhação", "1 minuto", "Toque"', foresight)
            self.assertIn('"Bardo, Druida, Bruxo, Mago"', foresight)
            self.assertIn("criatura voluntária", foresight)
            self.assertIn("Vantagem em todos os Testes de D20", foresight)
            self.assertIn("outras criaturas têm Desvantagem nas jogadas de ataque contra ele", foresight)
            self.assertIn("A magia termina antes se você a conjurar novamente", foresight)
            self.assertNotIn("não pode ser surpreendido", foresight)
            self.assertNotIn("Vantagem em jogadas de ataque, testes de habilidade e testes de resistência", foresight)

        self.assertIn('"55-previsao" to ("Foresight" to "Sexto Sentido")', self.source)
        self.assertIn('"55-sexto-sentido" to ("Foresight" to "Sexto Sentido")', self.source)

        legacy_start = self.source.index('"5e-previsao" -> copy(')
        modern_start = self.source.index('"55-previsao", "55-sexto-sentido" -> copy(', legacy_start)
        legacy = self.source[legacy_start:modern_start]
        modern_end = self.source.index('"5e-santuario-privado"', modern_start)
        modern = self.source[modern_start:modern_end]
        self.assertIn("não pode ser Surpreendido", legacy)
        self.assertIn("Vantagem em jogadas de ataque, testes de habilidade e testes de resistência", legacy)
        self.assertNotIn("Vantagem em todos os Testes de D20", legacy)
        self.assertIn("Vantagem em todos os Testes de D20", modern)
        self.assertIn("A magia termina antes se você a conjurar novamente", modern)

    def test_freedom_of_movement_2024_matches_class_and_core_benefits(self):
        start = self.source.index('s("55-liberdade-movimento"')
        end = self.source.index('s("55-pele-de-pedra"', start)
        freedom = self.source[start:end]
        self.assertIn('"Liberdade de Movimento",4,"Abjuração","1 ação","Toque"', freedom)
        self.assertIn("Deslocamento de Natação igual ao seu Deslocamento", freedom)
        self.assertIn("gastar 1,5 m de deslocamento", freedom)

    def test_freezing_sphere_2024_matches_water_ice_restrained_globe_and_upcast(self):
        start = self.source.index('s("55-esfera-congelante"')
        end = self.source.index('s("55-rajada-vento"', start)
        spell = self.source[start:end]
        self.assertIn('"Esfera Congelante de Otiluke",6,"Evocação","1 ação","90 m"', spell)
        self.assertIn('"Feiticeiro, Mago"', spell)
        self.assertIn("Esfera de 18 m de raio", spell)
        self.assertIn("10d6 de dano de frio", spell)
        self.assertIn("congela uma camada de 15 cm em uma área quadrada de 9 m de lado", spell)
        self.assertIn("ficam Contidas no gelo", spell)
        self.assertIn("pode ser lançado ou arremessado com funda", spell)
        self.assertIn("+1d6 de dano por nível do espaço acima do 6º", spell)

    def test_acid_splash_2014_and_2024_keep_distinct_target_rules(self):
        modern = self.source[
            self.source.index('s("55-bolha-acida"'):
            self.source.index('s("55-perdicao"', self.source.index('s("55-bolha-acida"'))
        ]
        self.assertIn('"Bolha Ácida", 0, "Evocação"', modern)
        self.assertIn('"1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Mago"', modern)
        self.assertIn("Esfera de 1,5 m de raio", modern)
        self.assertIn("cada criatura na área", modern)
        self.assertIn("teste de resistência de Destreza", modern)
        self.assertIn("1d6 de dano ácido", modern)
        self.assertIn("níveis de personagem 5, 11 e 17", modern)

        legacy_start = self.source.index('"5e-respingos-acidos", "Borrifo Ácido"')
        legacy_end = self.source.index('"5e-desventura"', legacy_start)
        legacy = self.source[legacy_start:legacy_end]
        self.assertIn('"Conjuração"', legacy)
        self.assertIn("uma ou duas criaturas", legacy)
        self.assertIn("possa ver", legacy)
        self.assertIn("até 1,5 m uma da outra", legacy)
        self.assertIn("não exige jogada de ataque", legacy)
        self.assertIn("teste de resistência de Destreza", legacy)
        self.assertIn("2d6 no nível 5", legacy)

        secondary_start = self.source.index('sp("55-respingos-acidos"')
        secondary_end = self.source.index('sp("55-olho-arcano"', secondary_start)
        secondary = self.source[secondary_start:secondary_end]
        self.assertIn("Esfera de 1,5 m de raio", secondary)
        self.assertIn("cada criatura na área", secondary)
        self.assertIn("teste de resistência de Destreza", secondary)

        self.assertIn('"5e-respingos-acidos" to ("Acid Splash" to "Borrifo Ácido")', self.source)
        self.assertIn('"55-bolha-acida" to ("Acid Splash" to "Bolha Ácida")', self.source)
        self.assertIn('"55-respingos-acidos" to ("Acid Splash" to "Bolha Ácida")', self.source)

    def test_animate_dead_2024_matches_srd_control_duration_reassertion_and_upcast(self):
        start = self.source.index('sp("55-animar-mortos"')
        end = self.source.index('sp("55-encontrar-montaria"', start)
        spell = self.source[start:end]
        self.assertIn('"Animar Mortos",3,"Necromancia","1 minuto","3 m"', spell)
        self.assertIn('"V, S, M (gota de sangue, pedaço de carne e pitada de pó de osso)"', spell)
        self.assertIn('"Instantânea"', spell)
        self.assertIn("Humanoide Médio ou Pequeno", spell)
        self.assertIn("Esqueleto", spell)
        self.assertIn("Zumbi", spell)
        self.assertIn("ação bônus para comandar mentalmente", spell)
        self.assertIn("a até 18 m", spell)
        self.assertIn("a mesma ordem", spell)
        self.assertIn("usa Esquivar", spell)
        self.assertIn("obedece por 24 horas", spell)
        self.assertIn("reafirma o controle de até quatro criaturas", spell)
        self.assertIn("duas criaturas mortas-vivas adicionais por nível do espaço acima do 3º", spell)
        self.assertIn("cadáver ou pilha de ossos diferente", spell)


    def test_animate_objects_2024_matches_srd_targets_command_stat_block_and_upcast(self):
        start = self.source.index('sp("55-animar-objetos"')
        end = self.source.index('sp("55-animar-mortos"', start)
        spell = self.source[start:end]
        self.assertIn('"Animar Objetos",5,"Transmutação","1 ação","36 m","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago"', spell)
        self.assertIn("objetos não mágicos", spell)
        self.assertIn("Médio ou menor conta como 1; Grande, 2; Enorme, 3", spell)
        self.assertIn("não pode estar sendo vestido ou carregado", spell)
        self.assertIn("não pode estar fixado a uma superfície", spell)
        self.assertIn("não pode ser Colossal", spell)
        self.assertNotIn("não pode ser usado", spell)
        self.assertIn("Pancada: Médio ou menor 1d4 + 3", spell)
        self.assertIn("Grande 2d6 + 3 + modificador de conjuração", spell)
        self.assertIn("Enorme 2d12 + 3 + modificador de conjuração", spell)
        self.assertIn("bônus igual ao seu modificador de ataque mágico, alcance 1,5 m", spell)
        self.assertIn("Objeto Animado", spell)
        self.assertIn("PV 10 (Médio ou menor), 20 (Grande) ou 40 (Enorme)", spell)
        self.assertIn("Percepção às Cegas 9 m", spell)
        self.assertIn("Bônus de Proficiência igual ao seu", spell)
        self.assertIn("compartilham sua iniciativa", spell)
        self.assertIn("ação bônus, comande mentalmente", spell)
        self.assertIn("a até 150 m", spell)
        self.assertIn("usam Esquivar", spell)
        self.assertIn("retorna à forma de objeto e o dano excedente é transferido", spell)
        self.assertIn("Pancada aumenta por nível acima do 5º: +1d4", spell)


    def test_bane_2024_applies_penalty_only_after_failed_charisma_save(self):
        start = self.source.index('sp("55-desventura"')
        end = self.source.index('sp("55-banimento"', start)
        spell = self.source[start:end]
        self.assertIn('"Perdição", 1, "Encantamento"', spell)
        self.assertIn('"1 ação", "9 m"', spell)
        self.assertIn('"V, S, M (uma gota de sangue)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Bardo, Clérigo, Bruxo"', spell)
        self.assertIn("Até três criaturas à sua escolha", spell)
        self.assertIn("que você possa ver dentro do alcance", spell)
        self.assertIn("teste de resistência de Carisma", spell)
        self.assertIn("As que falharem", spell)
        self.assertIn("Cada criatura que falhar no teste subtrai 1d4", spell)
        self.assertIn("jogada de ataque ou teste de resistência", spell)
        self.assertIn("antes do fim da magia", spell)
        self.assertIn("uma criatura adicional por nível do espaço acima do 1º", spell)
        self.assertIn('"55-desventura" to ("Bane" to "Perdição")', self.source)
        self.assertIn('"55-perdicao" to ("Bane" to "Perdição")', self.source)


    def test_beacon_of_hope_2024_matches_targets_saving_throws_and_healing(self):
        start = self.source.index('sp("55-sinal-de-esperanca"')
        end = self.source.index('sp("55-tentaculos-negros"', start)
        spell = self.source[start:end]
        self.assertIn('"Sinal de Esperança", 3, "Abjuração"', spell)
        self.assertIn('"1 ação", "9 m"', spell)
        self.assertIn('"V, S"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Clérigo"', spell)
        self.assertIn("qualquer número de criaturas que possa ver dentro do alcance", spell)
        self.assertIn("Vantagem em testes de resistência de Sabedoria e contra a morte", spell)
        self.assertIn("recuperam o máximo possível de PV sempre que receberem cura", spell)
        self.assertIn('"55-sinal-de-esperanca" to ("Beacon of Hope" to "Sinal de Esperança")', self.source)
        self.assertIn('"55-farol-esperanca" to ("Beacon of Hope" to "Sinal de Esperança")', self.source)


    def test_dragons_breath_2024_keeps_willing_target_and_elemental_cone_rules(self):
        base_start = self.source.index('LibrarySpell("55-sopro"')
        base_end = self.source.index('LibrarySpell("55-hex"', base_start)
        base = self.source[base_start:base_end]
        self.assertIn('"Sopro Dracônico", 2, "Transmutação"', base)
        self.assertIn('"1 ação bônus", "Toque"', base)
        self.assertIn('"V, S, M"', base)
        self.assertIn('"Concentração, até 1 minuto"', base)
        self.assertIn('"Feiticeiro, Mago"', base)
        self.assertIn("criatura voluntária", base)

        override_start = self.source.index('"55-sopro" -> copy(')
        override_end = self.source.index('"55-hex" -> copy(', override_start)
        override = self.source[override_start:override_end]
        self.assertIn("V, S, M (pimenta picante)", override)
        self.assertIn("Cone de 4,5 m", override)
        self.assertIn("3d6 de dano ácido, frio, fogo, elétrico ou veneno", override)
        self.assertIn("Destreza; metade do dano em sucesso", override)
        self.assertIn("Ação Mágica", override)
        self.assertIn("Cada criatura na área", override)
        self.assertIn("+1d6 de dano por nível do espaço acima do 2º", override)
        self.assertIn('"55-sopro" to ("Dragon\'s Breath" to "Sopro de Dragão")', self.source)


    def test_feather_fall_2024_matches_reaction_trigger_five_targets_and_safe_landing(self):
        start = self.source.index('s("55-queda-suave"')
        end = self.source.index('s("55-encontrar-familiar"', start)
        spell = self.source[start:end]
        self.assertIn('"Queda Suave",1,"Transmutação"', spell)
        self.assertIn('"1 reação, quando você ou uma criatura que possa ver a até 18 m cai"', spell)
        self.assertIn('"18 m","V, M (pena ou penugem)","1 minuto"', spell)
        self.assertIn('"Bardo, Feiticeiro, Mago"', spell)
        self.assertIn("Até cinco criaturas em queda dentro do alcance", spell)
        self.assertIn("18 m por rodada", spell)
        self.assertIn("não sofre dano da queda", spell)
        self.assertIn("a magia termina para ela", spell)

    def test_fire_bolt_2024_matches_ranged_spell_attack_damage_burning_and_scaling(self):
        start = self.source.index('s("55-raio-de-fogo"')
        end = self.source.index('s("55-escudo-de-fogo"', start)
        spell = self.source[start:end]
        self.assertIn('"Raio de Fogo",0,"Evocação","1 ação","36 m","V, S","Instantânea","Feiticeiro, Mago"', spell)
        self.assertIn("contra uma criatura ou objeto dentro do alcance", spell)
        self.assertIn("ataque mágico à distância", spell)
        self.assertIn("1d10 de dano de fogo", spell)
        self.assertIn("objeto inflamável atingido", spell)
        self.assertIn("não esteja sendo vestido ou carregado", spell)
        self.assertIn("2d10 no nível 5, 3d10 no 11 e 4d10 no 17", spell)
        self.assertIn('"55-raio-de-fogo" to ("Fire Bolt" to "Raio de Fogo")', self.source)


    def test_fear_2024_matches_cone_save_drop_dash_and_line_of_sight_repeat(self):
        start = self.source.index('s("55-medo"')
        end = self.source.index('s("55-queda-suave"', start)
        spell = self.source[start:end]
        self.assertIn('"Medo",3,"Ilusão","1 ação","Pessoal"', spell)
        self.assertIn('"V, S, M (uma pena branca)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Bardo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("Cone de 9 m", spell)
        self.assertIn("Sabedoria; falha: Amedrontado e larga o que estiver segurando", spell)
        self.assertIn("usa a ação Disparada", spell)
        self.assertIn("se afasta de você pelo caminho mais seguro", spell)
        self.assertIn("a menos que não haja para onde se mover", spell)
        self.assertIn("terminar o turno em um espaço de onde não tenha linha de visão para você", spell)
        self.assertIn("pode repetir o teste; em sucesso, a magia termina para ela", spell)


    def test_fire_shield_2024_matches_light_opposite_resistance_and_melee_retribution(self):
        start = self.source.index('s("55-escudo-de-fogo"')
        end = self.source.index('s("55-esfera-flamejante"', start)
        spell = self.source[start:end]
        self.assertIn('"Escudo de Fogo",4,"Evocação","1 ação","Pessoal"', spell)
        self.assertIn('"V, S, M (fósforo ou vaga-lume)"', spell)
        self.assertIn('"10 minutos","Druida, Feiticeiro, Mago"', spell)
        self.assertNotIn("dificulta que criaturas se aproximem", spell)
        self.assertIn("Luz Plena em um raio de 3 m e Penumbra por mais 3 m", spell)
        self.assertIn("escudo quente concede Resistência a dano de frio", spell)
        self.assertIn("escudo frio concede Resistência a dano de fogo", spell)
        self.assertIn("ataque corpo a corpo a até 1,5 m sofre 2d8 de fogo ou frio", spell)
        self.assertIn('"55-escudo-de-fogo" to ("Fire Shield" to "Escudo Ardente")', self.source)
        self.assertIn('"55-escudo-fogo" to ("Fire Shield" to "Escudo Ardente")', self.source)


    def test_find_familiar_2024_matches_forms_telepathy_touch_delivery_and_dismissal(self):
        start = self.source.index('s("55-encontrar-familiar"')
        end = self.source.index('s("55-raio-de-fogo"', start)
        spell = self.source[start:end]
        self.assertIn('"Convocar Familiar",1,"Conjuração","1 hora ou ritual","3 m"', spell)
        self.assertIn('"V, S, M (incenso aceso no valor de 10 PO ou mais, consumido)"', spell)
        self.assertIn('"Instantânea","Mago"', spell)
        self.assertIn("espaço desocupado no alcance", spell)
        self.assertIn("Celestial, Feérico ou Ínfero", spell)
        self.assertIn("outra Besta de ND 0", spell)
        self.assertIn("rola sua própria iniciativa e age em turno próprio, mas não pode atacar", spell)
        self.assertIn("a até 30 m de você, vocês podem se comunicar telepaticamente", spell)
        self.assertIn("Como ação bônus, você pode ver e ouvir pelos sentidos do familiar até o início do seu próximo turno", spell)
        self.assertIn("magia de alcance Toque", spell)
        self.assertIn("usa sua Reação no momento da conjuração", spell)
        self.assertIn("ação Mágica, você pode dispensá-lo temporariamente para um espaço extradimensional", spell)
        self.assertIn("dispensá-lo para sempre", spell)
        self.assertIn("espaço desocupado a até 9 m de você", spell)
        self.assertIn("deixa no espaço tudo o que estiver vestindo ou carregando", spell)
        self.assertIn("Você não pode ter mais de um familiar", spell)


    def test_find_traps_2024_matches_line_of_sight_definition_and_limits(self):
        start = self.source.index('s("55-detectar-armadilhas"')
        end = self.source.index('s("55-lamina-flamejante"', start)
        spell = self.source[start:end]
        self.assertIn('"Encontrar Armadilhas",2,"Adivinhação","1 ação","36 m","V, S","Instantânea"', spell)
        self.assertIn('"Clérigo, Druida, Patrulheiro"', spell)
        self.assertIn("qualquer armadilha dentro do alcance e da linha de visão", spell)
        self.assertIn("objeto ou mecanismo criado para causar dano ou perigo", spell)
        self.assertIn("Alarme", spell)
        self.assertIn("Glifo de Proteção", spell)
        self.assertIn("fosso mecânico", spell)
        self.assertIn("não revela fraquezas naturais", spell)
        self.assertIn("teto instável", spell)
        self.assertIn("sumidouro oculto", spell)
        self.assertIn("revela que uma armadilha está presente, mas não sua localização", spell)
        self.assertIn("natureza geral do perigo", spell)


    def test_finger_of_death_2024_matches_damage_save_zombie_and_aliases(self):
        start = self.source.index('sp("55-dedo-da-morte"')
        end = self.source.index('sp("55-gaiola-de-forca"', start)
        spell = self.source[start:end]
        self.assertIn('"Dedo da Morte",7,"Necromancia","1 ação","18 m","V, S","Instantânea"', spell)
        self.assertIn('"Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("criatura que possa ver", spell)
        self.assertIn("7d8 + 30 de dano necrótico", spell)
        self.assertIn("Constituição; metade do dano em sucesso", spell)
        self.assertIn("Um humanoide morto por esta magia se ergue no início do seu próximo turno como Zumbi", spell)
        self.assertIn("obedece suas ordens verbais", spell)
        self.assertIn('"55-dedo-da-morte" to ("Finger of Death" to "Dedo da Morte")', self.source)
        self.assertIn('"55-dedo-morte" to ("Finger of Death" to "Dedo da Morte")', self.source)


    def test_healing_word_2024_allows_any_creature_and_uses_correct_healing_progression(self):
        start = self.source.index('s("55-palavra-curativa"')
        end = self.source.index('s("55-retaliacao-infernal"', start)
        spell = self.source[start:end]
        self.assertIn('"Palavra Curativa",1,"Abjuração","1 ação bônus","18 m","V","Instantânea","Bardo, Clérigo, Druida"', spell)
        self.assertIn("Uma criatura à sua escolha que você possa ver dentro do alcance", spell)
        self.assertIn("Cura 2d4 + modificador de conjuração", spell)
        self.assertIn("+2d4 por nível acima do 1º", spell)
        self.assertNotIn("Não afeta mortos-vivos", spell)
        self.assertNotIn("Não afeta constructos", spell)
        self.assertNotIn("não afeta mortos-vivos", spell.lower())
        self.assertNotIn("não afeta constructos", spell.lower())


    def test_hellish_rebuke_2024_uses_damage_trigger_and_dexterity_save(self):
        start = self.source.index('s("55-retaliacao-infernal"')
        end = self.source.index('s("55-imobilizar-pessoa"', start)
        spell = self.source[start:end]
        self.assertIn('"Repreensão Diabólica",1,"Evocação"', spell)
        self.assertIn("1 reação", spell)
        self.assertIn("quando", spell)
        self.assertIn("criatura visível a até 18 m causa dano a você", spell)
        self.assertIn('"18 m","V, S","Instantânea","Bruxo"', spell)
        self.assertIn("2d10 de dano de fogo", spell)
        self.assertIn("Destreza; metade do dano em sucesso", spell)
        self.assertIn("A criatura que causou o dano faz o teste", spell)
        self.assertIn("+1d10 por nível acima do 1º", spell)


    def test_fog_cloud_2024_matches_radius_obscuration_wind_and_upcast(self):
        start = self.source.index('s("55-nevoa"')
        end = self.source.index('s("55-forma-gasosa"', start)
        spell = self.source[start:end]
        self.assertIn('"Névoa Obscurecente",1,"Conjuração","1 ação","36 m","V, S","Concentração, até 1 hora"', spell)
        self.assertIn('"Druida, Patrulheiro, Feiticeiro, Mago"', spell)
        self.assertIn("Esfera de 6 m de raio", spell)
        self.assertIn("Pesadamente Obscurecida", spell)
        self.assertIn("dispersada por um vento forte", spell)
        self.assertIn("+6 m de raio por nível acima do 1º", spell)


    def test_grease_2024_triggers_saves_when_created_entered_or_turn_ends(self):
        start = self.source.index('s("55-gordura"')
        end = self.source.index('s("55-raio-guia"', start)
        spell = self.source[start:end]
        self.assertIn('"Graxa",1,"Conjuração","1 ação","18 m"', spell)
        self.assertIn('"V, S, M (pele de porco ou manteiga)","1 minuto"', spell)
        self.assertIn('"Feiticeiro, Mago"', spell)
        self.assertIn("graxa não inflamável", spell)
        self.assertIn("Quadrado de 3 m", spell)
        self.assertIn("Terreno Difícil", spell)
        self.assertIn("quando a graxa surge", spell)
        self.assertIn("cada criatura que esteja na área", spell)
        self.assertIn("Uma criatura que entrar na área ou terminar o turno nela", spell)
        self.assertIn("teste de Destreza ou fica Caída", spell)
        self.assertNotIn("começar o turno", spell)


    def test_guardian_of_faith_2024_triggers_on_entry_and_start_turn_with_save(self):
        start = self.source.index('s("55-guardiao-fe"')
        end = self.source.index('s("55-ferir"', start)
        spell = self.source[start:end]
        self.assertIn('"Guardião da Fé",4,"Conjuração","1 ação","9 m","V","8 horas","Clérigo"', spell)
        self.assertIn("guardião espectral Grande", spell)
        self.assertIn("paira em um espaço desocupado", spell)
        self.assertIn("Ele é invulnerável", spell)
        self.assertIn("pela primeira vez em um turno", spell)
        self.assertIn("ou começar seu turno nessa distância", spell)
        self.assertIn("teste de resistência de Destreza", spell)
        self.assertIn("20 de dano radiante em falha ou metade em sucesso", spell)
        self.assertIn("60 de dano no total", spell)


    def test_guiding_bolt_2024_matches_ranged_attack_radiant_damage_advantage_and_upcast(self):
        start = self.source.index('s("55-raio-guia"')
        end = self.source.index('s("55-palavra-curativa"', start)
        spell = self.source[start:end]
        self.assertIn('"Raio Guia",1,"Evocação","1 ação","36 m","V, S","1 rodada","Clérigo"', spell)
        self.assertIn("criatura dentro do alcance", spell)
        self.assertIn("4d6 de dano radiante", spell)
        self.assertIn("Ataque mágico à distância", spell)
        self.assertIn("A próxima jogada de ataque contra o alvo antes do fim do seu próximo turno tem Vantagem", spell)
        self.assertIn("+1d6 por nível acima do 1º", spell)
        self.assertIn('"55-raio-guia" to ("Guiding Bolt" to "Raio Guia")', self.source)
        self.assertIn('"55-raio-guiador" to ("Guiding Bolt" to "Raio Guia")', self.source)


    def test_flaming_sphere_2024_matches_turn_end_movement_obstacles_fire_and_light(self):
        start = self.source.index('s("55-esfera-flamejante"')
        end = self.source.index('s("55-nevoa"', start)
        spell = self.source[start:end]
        self.assertIn('"Esfera Flamejante",2,"Conjuração","1 ação","18 m"', spell)
        self.assertIn('"V, S, M (uma bola de cera)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Druida, Feiticeiro, Mago"', spell)
        self.assertIn("Esfera de 1,5 m de diâmetro", spell)
        self.assertIn("termine o turno a até 1,5 m da esfera", spell)
        self.assertIn("teste de resistência de Destreza", spell)
        self.assertIn("2d6 de dano de fogo em falha ou metade em sucesso", spell)
        self.assertIn("Como Ação Bônus, mova a esfera até 9 m", spell)
        self.assertIn("se ela entrar no espaço de uma criatura", spell)
        self.assertIn("a esfera para de se mover nesse turno", spell)
        self.assertIn("barreiras de até 1,5 m de altura", spell)
        self.assertIn("saltar vãos de até 3 m de largura", spell)
        self.assertIn("não estiverem sendo vestidos ou carregados", spell)
        self.assertIn("Luz Plena em 6 m e Penumbra por mais 6 m", spell)
        self.assertIn("+1d6 de dano por nível de espaço acima do 2º", spell)


    def test_flesh_to_stone_2024_matches_initial_save_three_successes_failures_and_constructs(self):
        start = self.source.index('s("55-transformar-em-pedra"')
        end = self.source.index('s("55-labia"', start)
        spell = self.source[start:end]
        self.assertIn('"Carne para Pedra",6,"Transmutação","1 ação","18 m"', spell)
        self.assertIn('"V, S, M (uma pena de cocatriz)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Druida, Feiticeiro, Mago"', spell)
        self.assertIn("uma criatura que possa ver", spell)
        self.assertIn("Teste de resistência de Constituição", spell)
        self.assertIn("Em uma falha inicial, o alvo fica Contido", spell)
        self.assertIn("repete o teste no fim de cada turno", spell)
        self.assertIn("Três sucessos encerram a magia", spell)
        self.assertIn("três falhas o deixam Petrificado pela duração", spell)
        self.assertIn("Os resultados não precisam ser consecutivos", spell)
        self.assertIn("Constructos têm sucesso automático", spell)
        self.assertIn("Em um sucesso inicial, o deslocamento do alvo é 0 até o início do seu próximo turno", spell)
        self.assertIn("Se você mantiver a Concentração por toda a duração", spell)
        self.assertIn("Restauração Maior ou magia semelhante", spell)


    def test_gaseous_form_2024_matches_willing_target_flight_resistances_and_limits(self):
        start = self.source.index('s("55-forma-gasosa"')
        end = self.source.index('s("55-gordura"', start)
        spell = self.source[start:end]
        self.assertIn('"Forma Gasosa",3,"Transmutação","1 ação","Toque"', spell)
        self.assertIn('"V, S, M (um pouco de gaze)"', spell)
        self.assertIn('"Concentração, até 1 hora"', spell)
        self.assertIn('"Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("criatura voluntária", spell)
        self.assertIn("junto com tudo o que ela veste e carrega", spell)
        self.assertIn("deslocamento de voo de 3 m e pode pairar", spell)
        self.assertIn("entrar e ocupar o espaço de outra criatura", spell)
        self.assertIn("Resistência a dano Contundente, Perfurante e Cortante", spell)
        self.assertIn("Imunidade à condição Caído", spell)
        self.assertIn("Vantagem em testes de resistência de Força, Destreza e Constituição", spell)
        self.assertIn("Líquidos são tratados como superfícies sólidas", spell)
        self.assertIn("não pode falar, atacar, conjurar magias nem manipular objetos", spell)
        self.assertIn("objetos que estiver carregando ou segurando não podem ser largados, usados ou manipulados", spell)
        self.assertIn("chegar a 0 PV ou usar uma ação Mágica para encerrá-la", spell)
        self.assertIn("uma criatura adicional por nível do espaço acima do 3º", spell)
        self.assertIn('"55-forma-gasosa" to ("Gaseous Form" to "Forma Gasosa")', self.source)


    def test_gate_2024_requires_precise_other_plane_and_preserves_named_creature_rules(self):
        start = self.source.index('s("55-portal"')
        end = self.source.index('s("55-previsao"', start)
        spell = self.source[start:end]
        self.assertIn('"Portal", 9, "Conjuração", "1 ação", "18 m"', spell)
        self.assertIn('"V, S, M (diamante de pelo menos 5.000 PO)"', spell)
        self.assertIn('"Concentração, até 1 minuto"', spell)
        self.assertIn('"Clérigo, Feiticeiro, Bruxo, Mago"', spell)
        self.assertIn("localização precisa em um plano de existência diferente", spell)
        self.assertIn("Abertura circular de 1,5 m a 6 m de diâmetro", spell)
        self.assertIn("orientável em qualquer direção", spell)
        self.assertIn("frente e verso em cada plano", spell)
        self.assertIn("só pode ser atravessada pela frente", spell)
        self.assertIn("espaço desocupado mais próximo do outro lado", spell)
        self.assertIn("Divindades e governantes planares podem impedir", spell)
        self.assertIn("nome exato de uma criatura específica", spell)
        self.assertIn("pseudônimo, título ou apelido não funciona", spell)
        self.assertIn("o portal abre perto dela e a transporta", spell)
        self.assertIn("espaço desocupado mais próximo do seu lado", spell)
        self.assertIn("não lhe dá controle sobre a criatura", spell)
        self.assertIn("não se torna sua aliada nem é obrigada a cooperar", spell)
        self.assertIn("pode ir embora, atacar ou ajudar", spell)
        legacy_start = self.source.index('s("5e-portal"')
        legacy_end = self.source.index(") else listOf(", legacy_start)
        legacy = self.source[legacy_start:legacy_end]
        self.assertIn("outro plano ou local", legacy)
        self.assertNotIn("localização precisa em um plano de existência diferente", legacy)


if __name__ == "__main__":
    unittest.main(verbosity=2)
