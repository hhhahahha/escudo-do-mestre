package br.com.escudodomestre

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

private val SpellBg = Color(0xFF101010)
private val SpellPanel = Color(0xFF191919)
private val SpellCardColor = Color(0xFF202020)
private val SpellRaised = Color(0xFF292929)
private val SpellInk = Color(0xFFF2F0EA)
private val SpellMuted = Color(0xFFAAA69D)
private val SpellGold = Color(0xFFD6C9A8)
private val SpellRed = Color(0xFFE58A82)

private data class LibrarySpell(
    val id: String,
    val name: String,
    val level: Int,
    val school: String,
    val castingTime: String,
    val range: String,
    val components: String,
    val duration: String,
    val classes: String,
    val description: String,
    val source: String,
    val custom: Boolean = false,
    val areaOfEffect: String? = null,
    val damageOrHealing: String? = null,
    val savingThrow: String? = null,
    val attack: String? = null,
    val mechanics: String? = null,
    val higherLevels: String? = null
)

private fun starterSpells(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo em português" else "SRD 5.1, resumo em português"
    return if (edition == "5.5e") listOf(
        LibrarySpell("55-elementalismo", "Elementalismo", 0, "Transmutação", "1 ação", "9 m", "V, S", "Instantânea", "Druida, Feiticeiro, Mago", "Você manifesta um pequeno efeito elemental controlado, como uma chama, uma brisa, vapor ou uma pequena alteração de água ou terra.", source),
        LibrarySpell("55-orbe-cromatico", "Orbe Cromático", 1, "Evocação", "1 ação", "27 m", "V, S, M", "Instantânea", "Feiticeiro, Mago", "Você lança uma esfera de energia de um tipo elemental escolhido. Ao atingir o alvo, ela causa dano do tipo correspondente.", source),
        LibrarySpell("55-sussurros", "Sussurros Dissonantes", 1, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo", "Uma melodia inquietante invade a mente de uma criatura, causando dano psíquico e podendo forçá-la a se afastar.", source),
        LibrarySpell("55-sopro", "Sopro Dracônico", 2, "Transmutação", "1 ação bônus", "Toque", "V, S, M", "Concentração, até 1 minuto", "Feiticeiro, Mago", "A criatura tocada recebe a capacidade de expelir energia elemental em uma área curta, causando dano do tipo escolhido.", source),
        LibrarySpell("55-hex", "Hex", 1, "Necromancia", "1 ação bônus", "27 m", "V, S, M", "Concentração, até 1 hora", "Bruxo", "Você amaldiçoa uma criatura. Seus ataques causam dano necrótico adicional, e uma característica é escolhida para prejudicar testes do alvo.", source),
        LibrarySpell("55-golpe-divino", "Golpe Divino", 1, "Abjuração", "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto", "Paladino", "A próxima vez que você acertar uma criatura com um ataque corpo a corpo, o golpe recebe dano radiante adicional.", source),
        LibrarySpell("55-raio-nauseante", "Raio Nauseante", 1, "Necromancia", "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Mago", "Um raio esverdeado atinge uma criatura, causando dano de veneno e podendo deixá-la debilitada pela náusea.", source)
    ) else listOf(
        LibrarySpell("5e-armadura", "Armadura Arcana", 1, "Abjuração", "1 ação", "Toque", "V, S, M", "8 horas", "Mago", "Você protege uma criatura voluntária que não esteja usando armadura. Sua Classe de Armadura passa a ser 13 + modificador de Destreza.", source),
        LibrarySpell("5e-bola-fogo", "Bola de Fogo", 3, "Evocação", "1 ação", "45 m", "V, S, M", "Instantânea", "Feiticeiro, Mago", "Uma explosão flamejante irrompe em um ponto escolhido, atingindo criaturas na área e causando dano de fogo. Um teste de Destreza reduz o dano.", source),
        LibrarySpell("5e-escudo", "Escudo Arcano", 1, "Abjuração", "1 reação", "Pessoal", "V, S", "1 rodada", "Feiticeiro, Mago", "Uma barreira invisível protege você, aumenta sua Classe de Armadura e bloqueia Mísseis Mágicos até o início do seu próximo turno.", source),
        LibrarySpell("5e-misseis", "Mísseis Mágicos", 1, "Evocação", "1 ação", "36 m", "V, S", "Instantânea", "Feiticeiro, Mago", "Você cria três dardos de energia que atingem criaturas à sua escolha. Cada dardo causa dano de energia e acerta automaticamente.", source),
        LibrarySpell("5e-invisibilidade", "Invisibilidade", 2, "Ilusão", "1 ação", "Toque", "V, S, M", "Concentração, até 1 hora", "Bardo, Feiticeiro, Mago, Bruxo", "Uma criatura tocada fica invisível até a magia terminar ou até realizar uma ação que revele sua posição.", source),
        LibrarySpell("5e-curar", "Curar Ferimentos", 1, "Evocação", "1 ação", "Toque", "V, S", "Instantânea", "Bardo, Clérigo, Druida, Paladino, Patrulheiro", "Uma criatura tocada recupera pontos de vida. A cura aumenta quando a magia é conjurada usando um espaço de círculo superior.", source),
        LibrarySpell("5e-detectar", "Detectar Magia", 1, "Adivinhação", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos", "Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Mago", "Você percebe a presença de magia nas proximidades e pode identificar uma aura mágica visível e sua escola.", source)
    )
}


private fun LibrarySpell.withCompleteRules(): LibrarySpell = when (id) {
    "5e-armadura" -> copy(
        mechanics = "A Classe de Armadura base do alvo passa a ser 13 + seu modificador de Destreza. A magia termina se o alvo vestir uma armadura ou se você encerrá-la com uma ação."
    )
    "5e-bola-fogo" -> copy(
        components = "V, S, M (pequena bola de guano de morcego e enxofre)",
        areaOfEffect = "Esfera de 6 m de raio",
        damageOrHealing = "8d6 de dano de fogo; metade em sucesso",
        savingThrow = "Destreza; falha: dano total. Sucesso: metade do dano.",
        mechanics = "O fogo contorna esquinas e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados. Todas as criaturas na área fazem o teste de resistência.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 3º."
    )
    "5e-escudo" -> copy(
        castingTime = "1 reação, ao ser atingido por um ataque ou escolhido por Mísseis Mágicos",
        mechanics = "+5 de bônus na CA, inclusive contra o ataque que acionou a reação. Você não sofre dano de Mísseis Mágicos durante a duração."
    )
    "5e-misseis" -> copy(
        damageOrHealing = "Cada dardo causa 1d4 + 1 de dano de força; são 3 dardos no espaço de 1º círculo.",
        mechanics = "Os dardos atingem simultaneamente e podem ser direcionados para uma ou várias criaturas. Não exige jogada de ataque nem teste de resistência.",
        higherLevels = "+1 dardo por nível do espaço acima do 1º."
    )
    "5e-invisibilidade" -> copy(
        mechanics = "O alvo e tudo que veste ou carrega ficam invisíveis. A magia termina para o alvo quando ele ataca ou conjura uma magia.",
        higherLevels = "Você pode escolher uma criatura adicional para cada nível do espaço acima do 2º."
    )
    "5e-curar" -> copy(
        damageOrHealing = "Cura de 1d8 + seu modificador de habilidade de conjuração.",
        mechanics = "Não afeta mortos-vivos nem constructos.",
        higherLevels = "+1d8 de cura por nível do espaço acima do 1º."
    )
    "5e-detectar" -> copy(
        areaOfEffect = "Raio de 9 m centrado em você",
        mechanics = "Com uma ação, você identifica uma aura ao redor de uma criatura ou objeto visível que contenha magia e descobre sua escola, se houver. A detecção é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma fina camada de chumbo ou 90 cm de madeira ou terra."
    )
    "55-elementalismo" -> copy(
        mechanics = "Truque de utilidade. Os efeitos são pequenos e controlados; a magia não causa dano direto nem cria objetos valiosos."
    )
    "55-orbe-cromatico" -> copy(
        components = "V, S, M (diamante de 50 PO ou mais)",
        damageOrHealing = "3d8 de dano ácido, frio, fogo, elétrico, veneno ou trovejante (tipo escolhido)",
        attack = "Ataque mágico à distância.",
        mechanics = "Se pelo menos dois dados d8 mostrarem o mesmo resultado, a esfera pode saltar para outro alvo a até 9 m do primeiro. Cada salto exige novo ataque e nova rolagem de dano; uma criatura não pode ser atingida mais de uma vez pela mesma conjuração.",
        higherLevels = "+1d8 de dano por nível do espaço acima do 1º; o número máximo de saltos é igual ao nível do espaço usado."
    )
    "55-sussurros" -> copy(
        damageOrHealing = "3d6 de dano psíquico; metade em sucesso",
        savingThrow = "Sabedoria; falha: sofre o dano e usa a Reação para se afastar pelo caminho mais seguro. Sucesso: sofre metade e não se afasta.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 1º."
    )
    "55-sopro" -> copy(
        components = "V, S, M (pimenta picante)",
        areaOfEffect = "Cone de 4,5 m, produzido pela criatura tocada",
        damageOrHealing = "3d6 de dano ácido, frio, fogo, elétrico ou veneno",
        savingThrow = "Destreza; metade do dano em sucesso.",
        mechanics = "A criatura usa uma ação para exalar o elemento escolhido. A magia não concede um ataque extra automático ao conjurador.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 2º."
    )
    "55-hex" -> copy(
        damageOrHealing = "+1d6 de dano necrótico sempre que você acerta o alvo com um ataque.",
        mechanics = "Escolha uma habilidade para impor desvantagem nos testes do alvo. Se ele chegar a 0 PV antes do fim da magia, você pode usar uma ação bônus em um turno posterior para transferir a maldição para outra criatura.",
        higherLevels = "Espaço de 3º ou 4º círculo: concentração até 8 horas. Espaço de 5º círculo ou superior: concentração até 24 horas."
    )
    "55-golpe-divino" -> copy(
        name = "Favor Divino",
        school = "Transmutação",
        castingTime = "1 ação bônus",
        components = "V, S",
        duration = "1 minuto",
        description = "Você invoca poder sagrado para fortalecer seus ataques com armas.",
        damageOrHealing = "+1d4 de dano radiante sempre que você acerta com um ataque usando uma arma.",
        mechanics = "O benefício permanece até o fim da magia. Não exige jogada de ataque adicional nem teste de resistência do alvo."
    )
    "55-raio-nauseante" -> copy(
        damageOrHealing = "2d8 de dano de veneno",
        attack = "Ataque mágico à distância.",
        mechanics = "Em um acerto, o alvo também fica com a condição Envenenado até o fim do seu próximo turno.",
        higherLevels = "+1d8 de dano por nível do espaço acima do 1º."
    )
    else -> this
}

private fun extraStarterSpells(edition: String): List<LibrarySpell> {
    val srd = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun spell(
        id: String, name: String, level: Int, school: String, castingTime: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, upcast: String? = null,
        source: String = srd
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = castingTime,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = upcast
    )

    return if (edition == "5.5e") listOf(
        spell(
            "55-destruicao-divina", "Destruição Divina", 1, "Evocação",
            "1 ação bônus, imediatamente após acertar um alvo", "Pessoal", "V", "Instantânea",
            "Paladino", "Após acertar uma criatura com uma arma corpo a corpo ou um Golpe Desarmado, você canaliza energia radiante no ataque.",
            damage = "2d8 de dano radiante adicional; +1d8 se o alvo for um corruptor ou morto-vivo.",
            rules = "A magia é conjurada como ação bônus imediatamente após o acerto. Não exige concentração nem teste de resistência do alvo.",
            upcast = "+1d8 de dano radiante por nível do espaço acima do 1º."
        ),
        spell(
            "55-bola-fogo", "Bola de Fogo", 3, "Evocação", "1 ação", "45 m",
            "V, S, M (pequena bola de guano de morcego e enxofre)", "Instantânea",
            "Feiticeiro, Mago", "Um clarão explode no ponto escolhido e envolve a área em chamas.",
            area = "Esfera de 6 m de raio",
            damage = "8d6 de dano de fogo; metade em sucesso",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "O fogo contorna esquinas e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        )
    ) else listOf(
        spell(
            "5e-acalmar-emocoes", "Acalmar Emoções", 2, "Encantamento", "1 ação", "18 m",
            "V, S", "Concentração, até 1 minuto", "Bardo, Clérigo",
            "Você tenta suprimir emoções intensas em humanoides dentro da área.",
            area = "Esfera de 6 m de raio",
            save = "Carisma; a criatura pode resistir ao efeito.",
            rules = "Escolha suprimir as condições Amedrontado e Enfeitiçado ou tornar os alvos indiferentes a criaturas hostis. A indiferença termina quando o alvo é atacado ou ferido, ou quando presencia seus aliados sendo feridos."
        ),
        spell(
            "5e-adivinhacao", "Adivinhação", 4, "Adivinhação", "1 ação (ou ritual)", "Pessoal",
            "V, S, M (incenso e oferenda de pelo menos 25 PO, consumidos)", "Instantânea", "Clérigo",
            "Você consulta uma divindade ou servo divino sobre um objetivo, evento ou atividade específica que ocorrerá nos próximos 7 dias.",
            rules = "O Mestre oferece uma resposta verdadeira, possivelmente breve ou enigmática. Cada conjuração adicional antes de terminar um descanso longo após a primeira tem uma chance cumulativa de 25% de não receber resposta."
        ),
        spell(
            "5e-ajuda", "Ajuda", 2, "Abjuração", "1 ação", "9 m",
            "V, S, M (pequena tira de tecido branco)", "8 horas", "Clérigo, Paladino",
            "Você fortalece até três criaturas dentro do alcance.",
            damage = "Os PV atuais e o máximo de PV de cada alvo aumentam em 5.",
            rules = "O aumento nos PV máximos permanece pela duração; os PV atuais também aumentam em 5 quando a magia é conjurada.",
            upcast = "+5 PV atuais e máximos por nível do espaço acima do 2º."
        ),
        spell(
            "5e-alarme", "Alarme", 1, "Abjuração", "1 minuto (ou ritual)", "9 m",
            "V, S, M (pequeno sino e fio de prata)", "8 horas", "Patrulheiro, Mago",
            "Você protege uma porta, janela ou área e recebe um alerta quando uma criatura entra nela ou a toca.",
            area = "Área de até 6 m cúbicos",
            rules = "O alerta pode ser mental, quando você estiver a até 1,5 km, ou sonoro, como um sino audível a até 18 m. A magia é configurada para detectar criaturas de tamanho Miúdo ou maior."
        ),
        spell(
            "5e-aliado-planar", "Aliado Planar", 6, "Conjuração", "10 minutos", "18 m",
            "V, S", "Instantânea", "Clérigo",
            "Você pede ajuda a uma entidade extraplanar: um celestial, corruptor ou elemental.",
            rules = "A entidade pode aceitar ou recusar. Se aceitar, negocia uma tarefa e pagamento; a magia não garante obediência gratuita nem define um preço fixo."
        ),
        spell(
            "5e-aljava-veloz", "Aljava Veloz", 5, "Transmutação", "1 ação bônus", "Toque",
            "V, S, M (aljava com munição)", "Concentração, até 1 minuto", "Patrulheiro",
            "Você transforma uma aljava para produzir munição mágica durante a conjuração.",
            rules = "Em cada um dos seus turnos, você pode usar uma ação bônus para realizar dois ataques com uma arma que use munição da aljava. A munição criada desaparece quando a magia termina. A magia termina se a aljava deixar sua posse.",
            source = "Livro de referência enviado pelo usuário, resumo mecânico em português"
        ),
        spell(
            "5e-alterar-forma", "Alterar Forma", 9, "Transmutação", "1 ação", "Pessoal",
            "V, S, M (argola de jade valendo pelo menos 1.500 PO)", "Concentração, até 1 hora", "Druida, Mago",
            "Você assume a forma de outra criatura que já tenha visto, respeitando o limite de nível de desafio da magia.",
            rules = "A forma escolhida não pode ser constructo nem morto-vivo. Você conserva tendência, valores de Inteligência, Sabedoria e Carisma e as proficiências indicadas pela magia; as estatísticas físicas passam a ser as da nova forma. Ao chegar a 0 PV, você retorna à forma normal e aplica as regras de dano excedente da magia."
        ),
        spell(
            "5e-alterar-se", "Alterar-se", 2, "Transmutação", "1 ação", "Pessoal",
            "V, S", "Concentração, até 1 hora", "Feiticeiro, Mago",
            "Você transforma seu corpo e escolhe uma adaptação física enquanto a magia durar.",
            rules = "Escolha uma opção: Adaptação Aquática (respirar debaixo d'água e deslocamento de natação igual ao terrestre); Mudar Aparência (alterar aparência, voz e características físicas sem mudar tamanho); ou Armas Naturais (ataques desarmados mágicos que causam 1d6 + modificador de Força, com +1 nas jogadas de ataque e dano)."
        ),
        spell(
            "5e-amizade", "Amizade", 0, "Encantamento", "1 ação", "Pessoal",
            "S, M (pequena quantidade de maquiagem)", "Concentração, até 1 minuto", "Bardo, Feiticeiro, Bruxo, Mago",
            "Você ganha vantagem em testes de Carisma direcionados a uma criatura não hostil escolhida.",
            rules = "Quando a magia termina, a criatura percebe que foi influenciada magicamente e pode se tornar hostil."
        ),
        spell(
            "5e-amizade-animal", "Amizade Animal", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (um punhado de comida)", "24 horas", "Druida, Patrulheiro",
            "Você convence uma besta que possa ver dentro do alcance a não atacar você.",
            save = "Sabedoria; uma besta com Inteligência 4 ou superior não é afetada.",
            rules = "Se você ou seus companheiros ferirem a besta, a magia termina.",
            upcast = "Afeta uma besta adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-ampliar-plantas", "Ampliar Plantas", 3, "Transmutação", "1 ação ou 8 horas", "45 m",
            "V, S", "Instantânea", "Bardo, Druida, Patrulheiro",
            "Você canaliza vitalidade nas plantas de uma região, tornando o terreno difícil ou enriquecendo a terra.",
            area = "Uso de 1 ação: plantas em um raio de 30 m. Uso de 8 horas: região de até 800 m de raio.",
            rules = "Com 1 ação, plantas tornam a área difícil de atravessar: cada 1,5 m de deslocamento custa 6 m. Você pode excluir áreas. Com 8 horas, as plantas da região ficam enriquecidas por 1 ano e produzem o dobro da colheita normal."
        ),
        spell(
            "5e-ancora-planar", "Âncora Planar", 5, "Abjuração", "1 hora", "18 m",
            "V, S, M (joia de pelo menos 1.000 PO, consumida)", "24 horas", "Bardo, Clérigo, Druida, Mago",
            "Você tenta prender um celestial, corruptor, elemental ou fada que esteja dentro do alcance durante toda a conjuração.",
            save = "Carisma; falha: a criatura fica obrigada a servir durante a duração.",
            rules = "A criatura precisa estar presente durante a conjuração. O vínculo pode ser negociado e não é um serviço gratuito.",
            upcast = "A duração aumenta para 10 dias com espaço de 6º círculo, 30 dias com 7º, 180 dias com 8º e 1 ano e 1 dia com 9º."
        ),
        spell(
            "5e-andar-agua", "Andar na Água", 3, "Transmutação", "1 ação (ou ritual)", "9 m",
            "V, S, M (rolha)", "1 hora", "Clérigo, Druida, Patrulheiro, Feiticeiro",
            "Você concede a até dez criaturas voluntárias a capacidade de atravessar superfícies líquidas como se fossem sólidas.",
            rules = "A magia permite atravessar água, ácido, lama, neve, areia movediça e lava. O calor ou outros perigos da superfície ainda podem causar dano normalmente."
        ),
        spell(
            "5e-animar-mortos", "Animar Mortos", 3, "Necromancia", "1 minuto", "3 m",
            "V, S, M (gota de sangue, pedaço de carne e pilha de ossos)", "Instantânea", "Clérigo, Mago",
            "Você anima uma pilha de ossos ou o cadáver de um humanoide Pequeno ou Médio, criando um esqueleto ou zumbi.",
            rules = "A criatura fica sob seu controle por 24 horas. Você pode usar outra conjuração para reafirmar seu controle antes do fim da duração.",
            upcast = "Cada nível do espaço acima do 3º permite animar ou reafirmar o controle sobre dois mortos-vivos adicionais."
        ),
        spell(
            "5e-banquete-herois", "Banquete de Heróis", 6, "Conjuração", "10 minutos", "9 m",
            "V, S, M (tigela adornada com gemas de pelo menos 1.000 PO, consumida)", "Instantânea", "Clérigo, Druida",
            "Você cria um banquete mágico para até doze criaturas; os efeitos começam após a refeição.",
            rules = "Após comer, os participantes são curados de doenças e venenos, ficam imunes a veneno e à condição Amedrontado, têm vantagem em testes de resistência de Sabedoria e aumentam seus PV máximos em 2d10; recuperam a mesma quantidade de PV. Os benefícios duram 24 horas."
        ),
        spell(
            "5e-barreira-laminas", "Barreira de Lâminas", 6, "Evocação", "1 ação", "24 m",
            "V, S", "Concentração, até 10 minutos", "Clérigo",
            "Você cria uma muralha de lâminas giratórias e afiadas em um formato escolhido.",
            area = "Parede reta de até 30 m × 6 m × 1,5 m, ou anel de 6 m de diâmetro e 6 m de altura.",
            damage = "6d10 de dano cortante",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "Uma criatura faz o teste quando entra na área pela primeira vez em um turno ou começa seu turno nela."
        ),
        spell(
            "5e-bencao", "Bênção", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (aspersão de água benta)", "Concentração, até 1 minuto", "Clérigo, Paladino",
            "Até três criaturas escolhidas recebem uma bênção que melhora ataques e resistências.",
            rules = "Sempre que um alvo fizer uma jogada de ataque ou teste de resistência, pode adicionar 1d4 ao resultado.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-aura-magica-nystul", "Aura Mágica de Nystul", 2, "Ilusão", "1 ação", "Toque",
            "V, S, M (pequeno quadrado de seda)", "24 horas", "Mago",
            "Você altera a aura mágica percebida de uma criatura ou objeto, ocultando sua natureza ou fazendo-o parecer mágico.",
            rules = "Aura Falsa: muda como efeitos de detecção percebem o alvo. Máscara: altera como magias e efeitos que detectam tipos de criatura ou alinhamento interpretam o alvo. Repetir a magia diariamente por 30 dias pode tornar o efeito permanente, conforme as regras da magia."
        ),
        spell(
            "5e-boca-encantada", "Boca Encantada", 2, "Ilusão", "1 minuto (ou ritual)", "9 m",
            "V, S, M (favo de mel e pó de jade de pelo menos 10 PO, consumidos)", "Até ser dissipada", "Bardo, Mago",
            "Você implanta uma mensagem em um objeto para ser pronunciada quando uma condição de ativação ocorrer.",
            rules = "A mensagem pode ter até 25 palavras, ser reproduzida em até 10 minutos e ser ouvida a até 9 m. Uma boca mágica aparece no objeto e fala com o mesmo volume da sua voz."
        ),
        spell(
            "5e-bola-fogo-controlavel", "Bola de Fogo Controlável", 7, "Evocação", "1 ação", "45 m",
            "V, S, M (pequena bola de guano de morcego e enxofre)", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Você cria uma conta brilhante de fogo que pode acumular energia até ser detonada.",
            area = "Esfera de 6 m de raio quando detonada",
            damage = "12d6 de dano de fogo na detonação; aumenta em 1d6 ao fim de cada turno completo em que não detonar.",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "A conta pode ser movida até 9 m com uma ação. Se for tocada ou atingida antes da detonação, a criatura envolvida faz o teste de resistência; a explosão incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados."
        )
    )
}


private fun nextBatchStarterSpells(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português"
        else "SRD 5.1, resumo mecânico em português"

    fun spell(
        id: String, name: String, level: Int, school: String, castingTime: String,
        range: String, components: String, duration: String, classes: String,
        description: String, area: String? = null, damage: String? = null,
        save: String? = null, attack: String? = null, rules: String? = null,
        upcast: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = castingTime,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = upcast
    )

    return if (edition == "5.5e") listOf(
        spell(
            "55-aura-da-vida", "Aura da Vida", 4, "Abjuração", "1 ação", "Pessoal",
            "V", "Concentração, até 10 minutos", "Clérigo, Paladino",
            "Uma aura protetora irradia de você e mantém aliados vivos diante de energia necrótica.",
            area = "Emanação de 9 m centrada em você",
            damage = "Você e aliados na aura recebem Resistência a dano necrótico; PV máximos não podem ser reduzidos. Aliado com 0 PV no início do turno recupera 1 PV.",
            rules = "Os benefícios se aplicam enquanto a criatura estiver dentro da aura."
        ),
        spell(
            "55-enfeiticar-monstro", "Enfeitiçar Monstro", 4, "Encantamento", "1 ação", "27 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta encantar uma criatura que não seja humanoide e fazê-la considerar você um aliado.",
            save = "Sabedoria; a criatura tem vantagem no teste se você ou seus aliados estiverem lutando contra ela.",
            rules = "Em uma falha, o alvo fica Enfeitiçado por você durante a duração. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Você pode escolher uma criatura adicional por nível do espaço acima do 4º."
        ),
        spell(
            "55-golpe-enredador", "Golpe Enredador", 1, "Conjuração",
            "1 ação bônus, imediatamente após acertar uma criatura com uma arma", "Pessoal",
            "V", "Concentração, até 1 minuto", "Patrulheiro",
            "Vinhas agarradoras surgem no alvo atingido e tentam prendê-lo.",
            damage = "1d6 de dano perfurante no início de cada turno do alvo enquanto estiver Enredado.",
            save = "Força; criaturas Grandes ou maiores têm vantagem. Falha: condição Enredado.",
            rules = "O alvo ou uma criatura ao alcance pode usar uma ação para fazer Atletismo (Força) contra sua CD de magia. Em sucesso, a magia termina.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-faca-de-gelo", "Faca de Gelo", 1, "Conjuração", "1 ação", "18 m",
            "V, S, M (uma gota de água ou um pedaço de gelo)", "Instantânea",
            "Druida, Feiticeiro, Mago", "Você lança um fragmento de gelo que explode em estilhaços congelantes.",
            area = "Esfera de 1,5 m de raio centrada no ponto de impacto",
            damage = "1d10 perfurante no acerto; explosão causa 2d6 de dano de frio",
            save = "Destreza para evitar o dano de frio; metade em sucesso.",
            attack = "Ataque mágico à distância contra uma criatura ou objeto.",
            rules = "O fragmento explode após atingir o alvo ou errar, afetando criaturas próximas.",
            upcast = "+1d6 de dano de frio por nível do espaço acima do 1º."
        ),
        spell(
            "55-espinho-mental", "Espinho Mental", 2, "Adivinhação", "1 ação", "27 m",
            "V, S", "Concentração, até 1 hora", "Feiticeiro, Bruxo, Mago",
            "Você perfura a mente de uma criatura com energia psíquica e acompanha sua localização.",
            damage = "3d8 de dano psíquico; metade em sucesso",
            save = "Sabedoria; falha: dano total e você conhece a localização do alvo enquanto ambos estiverem no mesmo plano.",
            rules = "O vínculo de localização permanece mesmo se o alvo ficar invisível, mas é bloqueado por cobertura total.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "55-forca-fantasmagorica", "Força Fantasmagórica", 2, "Ilusão", "1 ação", "18 m",
            "V, S, M (um pouco de lã)", "Concentração, até 1 minuto", "Bardo, Feiticeiro, Mago",
            "Você cria uma ilusão na mente de uma criatura que só ela consegue perceber.",
            area = "Fenômeno ilusório de até 3 m cúbicos",
            damage = "2d8 de dano psíquico por turno, quando a ilusão representa um perigo e o alvo está em sua área ou a até 1,5 m dela.",
            save = "Inteligência; em falha, o alvo acredita na ilusão.",
            rules = "A ilusão inclui som, temperatura e outros estímulos. O alvo pode usar a ação Estudar e passar em Investigação (Inteligência) contra sua CD de magia para reconhecer a ilusão e encerrar a magia."
        ),
        spell(
            "55-palavra-de-poder-curar", "Palavra de Poder: Curar", 9, "Encantamento", "1 ação", "18 m",
            "V", "Instantânea", "Bardo, Clérigo",
            "Uma onda de energia curativa restaura completamente uma criatura que você possa ver.",
            damage = "O alvo recupera todos os seus pontos de vida.",
            rules = "Também encerra as condições Enfeitiçado, Amedrontado, Paralisado, Envenenado e Atordoado. Se estiver Caído, pode usar sua Reação para se levantar."
        ),
        spell(
            "55-golpe-abrassador", "Golpe Abrasador", 1, "Evocação",
            "1 ação bônus, imediatamente após acertar com arma corpo a corpo ou Golpe Desarmado",
            "Pessoal", "V", "1 minuto", "Paladino",
            "O golpe acerta com fogo mágico e deixa o alvo queimando.",
            damage = "1d6 de dano de fogo adicional no acerto e 1d6 de fogo no início de cada turno do alvo até a magia terminar.",
            save = "Constituição no final do dano contínuo; sucesso encerra a magia.",
            rules = "A magia termina antes se o alvo obtiver sucesso no teste de resistência.",
            upcast = "+1d6 em todo o dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-explosao-feiticeira", "Explosão Feiticeira", 0, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro",
            "Você dispara energia arcana instável contra uma criatura ou objeto.",
            damage = "1d8 de dano ácido, frio, fogo, elétrico, veneno, psíquico ou trovejante (à sua escolha).",
            attack = "Ataque mágico à distância.",
            rules = "Quando qualquer d8 mostrar 8, role outro d8 e some ao dano. O número máximo de dados adicionais é igual ao seu modificador de conjuração.",
            upcast = "Truque: 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17, antes dos dados extras por resultado 8."
        ),
        spell(
            "55-fagulha-estelar", "Fagulha Estelar", 0, "Evocação", "1 ação", "18 m",
            "V, S", "Instantânea", "Bardo, Druida",
            "Você lança um ponto de luz estelar contra uma criatura ou objeto.",
            damage = "1d8 de dano radiante.",
            attack = "Ataque mágico à distância.",
            rules = "Em um acerto, o alvo emite Luz Fraca em um raio de 3 m e não pode se beneficiar da condição Invisível até o fim do seu próximo turno.",
            upcast = "O dano aumenta para 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17."
        ),
        spell(
            "55-invocar-dragao", "Invocar Dragão", 5, "Conjuração", "1 ação", "9 m",
            "V, S, M (objeto com imagem de dragão valendo pelo menos 500 PO)", "Concentração, até 1 hora",
            "Mago", "Você invoca um espírito dracônico que assume forma física e luta ao seu lado.",
            damage = "O espírito causa dano do tipo escolhido entre ácido, frio, fogo, elétrico ou veneno, conforme seu bloco de estatísticas.",
            rules = "O espírito aparece em um espaço desocupado dentro do alcance, obedece seus comandos verbais e age na iniciativa imediatamente depois de você. O poder do espírito melhora com o nível do espaço usado."
        ),
        spell(
            "55-tsunami", "Tsunami", 8, "Conjuração", "1 minuto", "90 m",
            "V, S, M (uma gota de água)", "Concentração, até 6 rodadas", "Druida",
            "Você ergue uma muralha colossal de água que avança pelo campo de batalha.",
            area = "Parede de até 90 m de comprimento, 90 m de altura e 15 m de espessura",
            damage = "6d10 de dano de concussão no primeiro impacto; o dano diminui em 1d10 a cada rodada seguinte.",
            save = "Força para resistir ao impacto e ser arrastado pela onda.",
            rules = "A parede se move para longe de você no início dos seus turnos, carregando criaturas em seu interior. Criaturas que falham no teste são arrastadas; as regras de movimento e dano da parede se aplicam a cada rodada."
        ),
        spell(
            "55-esfera-vitriol", "Esfera Vitriólica", 4, "Evocação", "1 ação", "45 m",
            "V, S, M (uma gota de bile)", "Instantânea", "Feiticeiro, Mago",
            "Uma esfera de ácido luminoso explode no ponto escolhido.",
            area = "Esfera de 6 m de raio",
            damage = "10d4 de dano ácido na falha e mais 5d4 no final do próximo turno do alvo.",
            save = "Destreza; falha: dano total e dano posterior. Sucesso: metade do dano inicial.",
            rules = "A explosão afeta todas as criaturas na área.",
            upcast = "+2d4 de dano inicial por nível do espaço acima do 4º."
        ),
        spell(
            "55-maos-flamejantes", "Mãos Flamejantes", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Chamas irrompem de suas mãos em um cone diante de você.",
            area = "Cone de 4,5 m",
            damage = "3d6 de dano de fogo",
            save = "Destreza; metade do dano em sucesso.",
            rules = "Objetos inflamáveis na área que não estejam sendo vestidos ou carregados podem pegar fogo.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-enfeiticar-pessoa", "Enfeitiçar Pessoa", 1, "Encantamento", "1 ação", "9 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta encantar um humanoide que possa ver dentro do alcance.",
            save = "Sabedoria; o alvo tem vantagem no teste se você ou seus aliados estiverem lutando contra ele.",
            rules = "Em uma falha, o humanoide fica Enfeitiçado por você. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Você pode escolher um humanoide adicional por nível do espaço acima do 1º."
        ),
        spell(
            "55-misseis-magicos", "Mísseis Mágicos", 1, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você cria três dardos de força que atingem automaticamente criaturas escolhidas.",
            damage = "Cada dardo causa 1d4 + 1 de dano de força; três dardos no espaço de 1º círculo.",
            rules = "Os dardos atingem simultaneamente e podem ser divididos entre vários alvos. Não exigem jogada de ataque nem teste de resistência.",
            upcast = "+1 dardo por nível do espaço acima do 1º."
        ),
        spell(
            "55-onda-trovejante", "Onda Trovejante", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Bardo, Druida, Feiticeiro, Mago",
            "Uma onda de força trovejante explode ao seu redor.",
            area = "Cubo de 4,5 m originado em você",
            damage = "2d8 de dano trovejante",
            save = "Constituição; falha: dano total e empurrão de 3 m. Sucesso: metade do dano sem empurrão.",
            rules = "O estrondo pode ser ouvido a até 90 m.",
            upcast = "+1d8 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-passo-nebuloso", "Passo Nebuloso", 2, "Conjuração", "1 ação bônus", "Pessoal",
            "V", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você se envolve brevemente em névoa prateada e se teletransporta.",
            area = "Teleporte de até 9 m para um espaço desocupado que você possa ver.",
            rules = "O destino precisa estar visível e desocupado."
        ),
        spell(
            "55-teia", "Teia", 2, "Conjuração", "1 ação", "18 m",
            "V, S, M (um pedaço de teia de aranha)", "Concentração, até 1 hora", "Feiticeiro, Mago",
            "Você cria uma massa de teias espessas e pegajosas que dificulta o movimento.",
            area = "Cubo de 6 m",
            save = "Destreza para evitar ficar Enredado; a criatura pode usar uma ação e teste de Força para escapar.",
            rules = "A área é Terreno Difícil e levemente obscurecida. As teias precisam estar ancoradas ou empilhadas; são inflamáveis."
        ),
        spell(
            "55-relampago", "Relâmpago", 3, "Evocação", "1 ação", "Pessoal",
            "V, S, M (pele e um bastão de vidro)", "Instantânea", "Feiticeiro, Mago",
            "Um raio elétrico percorre uma linha reta a partir de você.",
            area = "Linha de 30 m de comprimento e 1,5 m de largura",
            damage = "8d6 de dano elétrico",
            save = "Destreza; metade do dano em sucesso.",
            rules = "O raio incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        ),
        spell(
            "55-voo", "Voo", 3, "Transmutação", "1 ação", "Toque",
            "V, S, M (uma pena de asa)", "Concentração, até 10 minutos",
            "Feiticeiro, Bruxo, Mago", "Você toca uma criatura voluntária e concede a ela deslocamento de voo.",
            damage = "O alvo recebe deslocamento de voo de 18 m.",
            rules = "Quando a magia termina, o alvo cai se ainda estiver no ar.",
            upcast = "Você pode escolher uma criatura adicional por nível do espaço acima do 3º."
        )
    ) else listOf(
        spell(
            "5e-flecha-acida", "Flecha Ácida", 2, "Evocação", "1 ação", "27 m",
            "V, S, M (folha de ruibarbo em pó e estômago de víbora)", "Instantânea",
            "Druida, Mago", "Uma flecha verde de ácido atinge um alvo e respinga corrosão.",
            damage = "4d4 de dano ácido imediato e 2d4 no final do próximo turno do alvo; em erro, metade do dano inicial.",
            attack = "Ataque mágico à distância.",
            rules = "Em um erro, não há dano posterior.",
            upcast = "+1d4 no dano inicial e posterior por nível do espaço acima do 2º."
        ),
        spell(
            "5e-respingos-acidos", "Respingos Ácidos", 0, "Conjuração", "1 ação", "18 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você cria uma bolha de ácido que explode em uma pequena esfera.",
            area = "Esfera de 1,5 m de raio; pode escolher duas criaturas a até 1,5 m uma da outra.",
            damage = "1d6 de dano ácido",
            save = "Destreza; falha: dano total.",
            upcast = "Truque: 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17."
        ),
        spell(
            "5e-desventura", "Desventura", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (uma gota de sangue)", "Concentração, até 1 minuto", "Bardo, Clérigo",
            "Você enfraquece a sorte de até três criaturas que possa ver.",
            save = "Carisma; falha: o alvo subtrai 1d4 de suas jogadas de ataque e testes de resistência.",
            rules = "A penalidade se aplica a cada jogada de ataque ou teste de resistência até a magia terminar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-maos-flamejantes", "Mãos Flamejantes", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Feiticeiro, Mago", "Chamas irrompem de suas mãos em um cone diante de você.",
            area = "Cone de 4,5 m", damage = "3d6 de dano de fogo",
            save = "Destreza; metade do dano em sucesso.",
            rules = "Objetos inflamáveis na área que não estejam sendo vestidos ou carregados podem pegar fogo.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "5e-enfeiticar-pessoa", "Enfeitiçar Pessoa", 1, "Encantamento", "1 ação", "9 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta encantar um humanoide que possa ver dentro do alcance.",
            save = "Sabedoria; o alvo tem vantagem no teste se você ou seus aliados estiverem lutando contra ele.",
            rules = "Em uma falha, o humanoide fica Enfeitiçado por você. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Afeta um humanoide adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-comando", "Comando", 1, "Encantamento", "1 ação", "18 m",
            "V", "1 rodada", "Clérigo, Paladino",
            "Você profere uma palavra de comando a uma criatura que possa ver.",
            save = "Sabedoria; em falha, o alvo cumpre a ordem em seu próximo turno.",
            rules = "Ordens típicas incluem Aproximar-se, Largar, Fugir, Deitar ou Parar. A ordem não pode causar dano direto ao alvo.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-fogo-das-fadas", "Fogo das Fadas", 1, "Evocação", "1 ação", "18 m",
            "V", "Concentração, até 1 minuto", "Bardo, Druida",
            "Luz colorida envolve objetos e criaturas dentro de uma área.",
            area = "Cubo de 6 m",
            save = "Destreza; falha: o alvo fica delineado por luz e não se beneficia de Invisibilidade.",
            rules = "Ataques contra uma criatura delineada têm vantagem se o atacante puder vê-la."
        ),
        spell(
            "5e-palavra-curativa", "Palavra Curativa", 1, "Evocação", "1 ação bônus", "18 m",
            "V", "Instantânea", "Bardo, Clérigo, Druida",
            "Você profere uma palavra breve que restaura a vitalidade de uma criatura.",
            damage = "Cura 1d4 + seu modificador de conjuração.",
            rules = "Não afeta mortos-vivos nem constructos.",
            upcast = "+1d4 de cura por nível do espaço acima do 1º."
        ),
        spell(
            "5e-heroismo", "Heroísmo", 1, "Encantamento", "1 ação", "Toque",
            "V, S", "Concentração, até 1 minuto", "Bardo, Paladino",
            "Você inspira coragem em uma criatura voluntária.",
            damage = "Ganha pontos de vida temporários iguais ao seu modificador de conjuração no início de cada turno.",
            rules = "O alvo fica imune à condição Amedrontado enquanto a magia durar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-onda-trovejante", "Onda Trovejante", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Bardo, Druida, Feiticeiro, Mago",
            "Uma onda de força trovejante explode ao seu redor.",
            area = "Cubo de 4,5 m originado em você", damage = "2d8 de dano trovejante",
            save = "Constituição; falha: dano total e empurrão de 3 m. Sucesso: metade sem empurrão.",
            rules = "O estrondo pode ser ouvido a até 90 m.",
            upcast = "+1d8 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "5e-cegueira-surdez", "Cegueira/Surdez", 2, "Necromancia", "1 ação", "9 m",
            "V", "1 minuto", "Bardo, Clérigo, Feiticeiro, Mago",
            "Você priva uma criatura da visão ou da audição.",
            save = "Constituição; falha: o alvo fica Cego ou Surdo (à sua escolha).",
            rules = "O alvo repete o teste de resistência ao final de cada um de seus turnos.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 2º."
        ),
        spell(
            "5e-detectar-pensamentos", "Detectar Pensamentos", 2, "Adivinhação", "1 ação", "Pessoal",
            "V, S, M (uma moeda de cobre)", "Concentração, até 1 minuto",
            "Bardo, Feiticeiro, Mago", "Você percebe pensamentos superficiais de criaturas próximas e pode sondar mais profundamente.",
            area = "Raio de 9 m centrado em você",
            save = "Sabedoria para resistir à sondagem profunda.",
            rules = "Pensamentos superficiais podem ser lidos sem teste. A sondagem revela raciocínio, estado emocional e algo que domine a mente do alvo; o alvo percebe a sondagem e pode encerrar o efeito."
        ),
        spell(
            "5e-aquecer-metal", "Aquecer Metal", 2, "Transmutação", "1 ação", "18 m",
            "V, S, M (um pedaço de ferro e uma chama)", "Concentração, até 1 minuto",
            "Bardo, Druida", "Você aquece um objeto metálico manufaturado que possa ver.",
            damage = "2d8 de dano de fogo ao alvo que esteja segurando ou vestindo o objeto.",
            save = "Constituição para evitar desvantagem em jogadas de ataque e testes de habilidade até o início do próximo turno do conjurador.",
            rules = "O alvo pode largar o objeto, se puder. Você pode usar uma ação bônus em turnos posteriores para causar o dano novamente.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "5e-imobilizar-pessoa", "Imobilizar Pessoa", 2, "Encantamento", "1 ação", "18 m",
            "V, S, M (uma pequena peça reta de ferro)", "Concentração, até 1 minuto",
            "Bardo, Clérigo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta paralisar um humanoide que possa ver.",
            save = "Sabedoria; falha: condição Paralisado.",
            rules = "O alvo repete o teste de resistência ao final de cada um de seus turnos.",
            upcast = "Afeta um humanoide adicional por nível do espaço acima do 2º."
        ),
        spell(
            "5e-passo-nebuloso", "Passo Nebuloso", 2, "Conjuração", "1 ação bônus", "Pessoal",
            "V", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você se envolve brevemente em névoa prateada e se teletransporta.",
            area = "Teleporte de até 9 m para um espaço desocupado que você possa ver.",
            rules = "O destino precisa estar visível e desocupado."
        ),
        spell(
            "5e-raios-escaldantes", "Raio Escaldante", 2, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você dispara três raios de fogo contra alvos à sua escolha.",
            damage = "Cada raio causa 2d6 de dano de fogo.",
            attack = "Três ataques mágicos à distância, um por raio.",
            rules = "Os raios podem atingir um mesmo alvo ou vários alvos.",
            upcast = "+1 raio por nível do espaço acima do 2º."
        ),
        spell(
            "5e-estilhacar", "Estilhaçar", 2, "Evocação", "1 ação", "18 m",
            "V, S, M (uma lasca de mica)", "Instantânea", "Bardo, Feiticeiro, Bruxo, Mago",
            "Um ruído estridente explode em um ponto escolhido.",
            area = "Esfera de 3 m de raio",
            damage = "3d8 de dano trovejante",
            save = "Constituição; metade do dano em sucesso.",
            rules = "Criaturas feitas de material inorgânico têm desvantagem no teste. Objetos não mágicos na área também sofrem dano.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "5e-contramagica", "Contramágica", 3, "Abjuração", "1 reação, ao ver uma criatura conjurando magia", "18 m",
            "S", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você tenta interromper uma magia no instante em que ela é conjurada.",
            save = "Teste de habilidade usando seu modificador de conjuração contra CD 10 + o círculo da magia, se ela for de 4º círculo ou superior.",
            rules = "Magias de 3º círculo ou inferior são interrompidas automaticamente. Em sucesso no teste, uma magia de círculo superior também é interrompida."
        ),
        spell(
            "5e-dissipar-magia", "Dissipar Magia", 3, "Abjuração", "1 ação", "36 m",
            "V, S", "Instantânea", "Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo, Mago",
            "Você encerra efeitos mágicos ativos em uma criatura, objeto ou efeito.",
            rules = "Magias de 3º círculo ou inferior terminam automaticamente. Para cada magia de círculo superior, faça um teste de habilidade de conjuração contra CD 10 + o círculo da magia.",
            upcast = "Magias em andamento de círculo igual ou inferior ao espaço usado terminam automaticamente."
        ),
        spell(
            "5e-voo", "Voo", 3, "Transmutação", "1 ação", "Toque",
            "V, S, M (uma pena de asa)", "Concentração, até 10 minutos",
            "Feiticeiro, Bruxo, Mago", "Você toca uma criatura voluntária e concede a ela deslocamento de voo.",
            damage = "O alvo recebe deslocamento de voo de 18 m.",
            rules = "Quando a magia termina, o alvo cai se ainda estiver no ar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 3º."
        ),
        spell(
            "5e-aceleracao", "Aceleração", 3, "Transmutação", "1 ação", "9 m",
            "V, S, M (uma lasca de raiz de alcaçuz)", "Concentração, até 1 minuto",
            "Feiticeiro, Mago", "Você acelera uma criatura voluntária, tornando seus movimentos e reflexos sobre-humanos.",
            rules = "O alvo recebe o dobro do deslocamento, +2 na CA, vantagem em testes de resistência de Destreza e uma ação adicional por turno, limitada a Ataque (um ataque com arma), Disparada, Desengajar, Esconder-se ou Usar Objeto. Quando a magia termina, o alvo não pode se mover nem realizar ações até o fim do próximo turno.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 3º."
        ),
        spell(
            "5e-relampago", "Relâmpago", 3, "Evocação", "1 ação", "Pessoal",
            "V, S, M (pele e bastão de vidro)", "Instantânea", "Feiticeiro, Mago",
            "Um raio elétrico percorre uma linha reta a partir de você.",
            area = "Linha de 30 m de comprimento e 1,5 m de largura",
            damage = "8d6 de dano elétrico",
            save = "Destreza; metade do dano em sucesso.",
            rules = "O raio incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        ),
        spell(
            "5e-cone-de-frio", "Cone de Frio", 5, "Evocação", "1 ação", "Pessoal",
            "V, S, M (um pequeno cone de vidro ou cristal)", "Instantânea",
            "Druida, Feiticeiro, Mago", "Uma explosão de ar congelante irrompe de suas mãos.",
            area = "Cone de 18 m",
            damage = "8d8 de dano de frio",
            save = "Constituição; metade do dano em sucesso.",
            rules = "Líquidos não mágicos na área que não estejam sendo carregados ou vestidos congelam.",
            upcast = "+1d8 de dano por nível do espaço acima do 5º."
        )
    )
}

@Composable
fun SpellLibraryScreen(edition: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("escudo_spell_libraries", Context.MODE_PRIVATE) }
    val gson = remember { Gson() }
    val customKey = if (edition == "5.5e") "custom_spells_55e" else "custom_spells_5e"
    val listType = remember { object : TypeToken<List<LibrarySpell>>() {}.type }
    val customSpells = remember(edition) { mutableStateListOf<LibrarySpell>() }
    var search by remember(edition) { mutableStateOf("") }
    var selectedLevel by remember(edition) { mutableStateOf<Int?>(null) }
    var expandedId by remember(edition) { mutableStateOf<String?>(null) }
    var showAddDialog by remember(edition) { mutableStateOf(false) }
    var deleteTarget by remember(edition) { mutableStateOf<LibrarySpell?>(null) }

    LaunchedEffect(edition) {
        val loaded = runCatching {
            gson.fromJson<List<LibrarySpell>>(prefs.getString(customKey, "[]"), listType)
        }.getOrNull().orEmpty().filter { it.custom }
        customSpells.clear()
        customSpells.addAll(loaded)
    }

    fun persistCustom() {
        prefs.edit().putString(customKey, gson.toJson(customSpells.toList())).apply()
    }

    val allSpells = remember(edition, customSpells.toList()) {
        (starterSpells(edition).map { it.withCompleteRules() } + extraStarterSpells(edition) + nextBatchStarterSpells(edition) + customSpells).sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
    }
    val filteredSpells = allSpells.filter { spell ->
        (selectedLevel == null || spell.level == selectedLevel) &&
            (search.isBlank() || spell.name.contains(search, true) ||
                spell.school.contains(search, true) || spell.classes.contains(search, true) ||
                spell.description.contains(search, true) ||
                listOfNotNull(spell.areaOfEffect, spell.damageOrHealing, spell.savingThrow,
                    spell.attack, spell.mechanics, spell.higherLevels).any { it.contains(search, true) })
    }

    BackHandler { onBack() }

    Column(Modifier.fillMaxSize().background(SpellBg).padding(horizontal = 16.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Voltar", tint = SpellInk)
            }
            Column(Modifier.weight(1f)) {
                Text("Biblioteca de Magias", color = SpellInk, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("D&D $edition • ${allSpells.size} magias cadastradas", color = SpellMuted, fontSize = 11.sp)
            }
            IconButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Outlined.Add, contentDescription = "Adicionar magia", tint = SpellGold)
            }
        }

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = SpellMuted) },
            placeholder = { Text("Buscar por nome, escola ou classe...", fontSize = 12.sp) },
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(10.dp))
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            CircleChip("Todos", selectedLevel == null) { selectedLevel = null }
            (0..9).forEach { level ->
                CircleChip(if (level == 0) "Truques" else "${level}º círculo", selectedLevel == level) {
                    selectedLevel = if (selectedLevel == level) null else level
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.MenuBook, contentDescription = null, tint = SpellGold, modifier = Modifier.size(17.dp))
            Spacer(Modifier.width(7.dp))
            Text("${filteredSpells.size} resultado(s)", color = SpellMuted, fontSize = 11.sp)
            Spacer(Modifier.weight(1f))
            Text("Toque em uma magia para expandir", color = SpellMuted, fontSize = 10.sp)
        }
        Spacer(Modifier.height(8.dp))

        if (filteredSpells.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Nenhuma magia encontrada", color = SpellInk, fontWeight = FontWeight.SemiBold)
                    Text("Ajuste a busca ou cadastre uma magia.", color = SpellMuted, fontSize = 11.sp)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { showAddDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = SpellGold, contentColor = SpellBg)
                    ) { Text("Adicionar magia") }
                }
            }
        } else {
            Column(
                Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                filteredSpells.forEach { spell ->
                    SpellEntryCard(
                        spell = spell,
                        expanded = expandedId == spell.id,
                        onClick = { expandedId = if (expandedId == spell.id) null else spell.id },
                        onDelete = if (spell.custom) ({ deleteTarget = spell }) else null
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "Catálogo inicial de referência. Use + para cadastrar magias adicionais; os registros personalizados ficam separados por edição e disponíveis offline.",
                    color = SpellMuted, fontSize = 10.sp, lineHeight = 14.sp,
                    modifier = Modifier.padding(horizontal = 3.dp, vertical = 6.dp)
                )
                Text(
                    "Referências: SRD 5.1 (5e) e SRD 5.2.1 (base 5.5e), Creative Commons BY 4.0. Textos apresentados como resumos em português.",
                    color = SpellMuted, fontSize = 9.sp, lineHeight = 13.sp,
                    modifier = Modifier.padding(horizontal = 3.dp, vertical = 4.dp)
                )
                Spacer(Modifier.height(16.dp))
            }
        }
    }

    if (showAddDialog) {
        AddSpellDialog(
            edition = edition,
            onDismiss = { showAddDialog = false },
            onSave = { spell ->
                customSpells.add(spell)
                persistCustom()
                showAddDialog = false
                search = ""
                selectedLevel = null
                expandedId = spell.id
            }
        )
    }

    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Excluir magia personalizada?", color = SpellInk) },
            text = { Text("${target.name} será removida desta biblioteca.", color = SpellMuted) },
            confirmButton = {
                TextButton(onClick = {
                    customSpells.removeAll { it.id == target.id }
                    persistCustom()
                    deleteTarget = null
                    if (expandedId == target.id) expandedId = null
                }) { Text("Excluir", color = SpellRed) }
            },
            dismissButton = { TextButton(onClick = { deleteTarget = null }) { Text("Cancelar", color = SpellMuted) } },
            containerColor = SpellPanel
        )
    }
}

@Composable
private fun CircleChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(50)).clickable(onClick = onClick),
        color = if (selected) SpellGold else SpellRaised,
        contentColor = if (selected) SpellBg else SpellInk,
        shape = RoundedCornerShape(50)
    ) {
        Text(label, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp), fontSize = 10.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
    }
}

@Composable
private fun SpellEntryCard(spell: LibrarySpell, expanded: Boolean, onClick: () -> Unit, onDelete: (() -> Unit)?) {
    Card(
        modifier = Modifier.fillMaxWidth().border(1.dp, SpellGold.copy(alpha = if (expanded) 0.42f else 0.12f), RoundedCornerShape(17.dp)),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = SpellCardColor)
    ) {
        Column(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(13.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(spell.name, color = SpellInk, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        (if (spell.level == 0) "Truque" else "${spell.level}º círculo") + " • ${spell.school} • ${spell.classes}",
                        color = SpellMuted, fontSize = 10.sp, maxLines = 2, overflow = TextOverflow.Ellipsis
                    )
                }
                if (onDelete != null) {
                    IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Outlined.DeleteOutline, contentDescription = "Excluir magia personalizada", tint = SpellRed, modifier = Modifier.size(18.dp))
                    }
                }
                Text(if (expanded) "⌃" else "⌄", color = SpellGold, fontSize = 20.sp, modifier = Modifier.padding(horizontal = 5.dp))
            }
            if (expanded) {
                Spacer(Modifier.height(10.dp))
                Divider(color = SpellGold.copy(alpha = 0.18f))
                Spacer(Modifier.height(9.dp))
                SpellDetail("Tempo de conjuração", spell.castingTime)
                SpellDetail("Alcance", spell.range)
                SpellDetail("Componentes", spell.components)
                SpellDetail("Duração", spell.duration)
                spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { SpellDetail("Área", it) }
                spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { SpellDetail("Dano / cura", it) }
                spell.attack?.takeIf { it.isNotBlank() }?.let { SpellDetail("Ataque", it) }
                spell.savingThrow?.takeIf { it.isNotBlank() }?.let { SpellDetail("Resistência", it) }
                spell.mechanics?.takeIf { it.isNotBlank() }?.let {
                    Spacer(Modifier.height(5.dp))
                    Text("Efeitos e regras", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(it, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                }
                spell.higherLevels?.takeIf { it.isNotBlank() }?.let {
                    Spacer(Modifier.height(5.dp))
                    Text("Em níveis superiores", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(it, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                }
                Spacer(Modifier.height(7.dp))
                Text("Descrição", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(spell.description, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(6.dp))
                Text("Fonte: ${spell.source}", color = SpellMuted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
private fun SpellDetail(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
        Text("$label: ", color = SpellMuted, fontSize = 10.sp)
        Text(value, color = SpellInk, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun AddSpellDialog(edition: String, onDismiss: () -> Unit, onSave: (LibrarySpell) -> Unit) {
    var name by remember { mutableStateOf("") }
    var level by remember { mutableStateOf("1") }
    var school by remember { mutableStateOf("") }
    var castingTime by remember { mutableStateOf("1 ação") }
    var spellRange by remember { mutableStateOf("") }
    var components by remember { mutableStateOf("V, S") }
    var duration by remember { mutableStateOf("Instantânea") }
    var classes by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var damage by remember { mutableStateOf("") }
    var attack by remember { mutableStateOf("") }
    var savingThrow by remember { mutableStateOf("") }
    var mechanics by remember { mutableStateOf("") }
    var higherLevels by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    val validLevel = level.toIntOrNull()?.takeIf { it in 0..9 }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nova magia • D&D $edition", color = SpellInk) },
        text = {
            Column(
                Modifier.fillMaxWidth().heightIn(max = 560.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                SpellInput("Nome da magia", name, { name = it })
                SpellInput("Círculo (0 a 9)", level, { level = it.filter(Char::isDigit).take(1) })
                SpellInput("Escola", school, { school = it })
                SpellInput("Tempo de conjuração", castingTime, { castingTime = it })
                SpellInput("Alcance", spellRange, { spellRange = it })
                SpellInput("Componentes", components, { components = it })
                SpellInput("Duração", duration, { duration = it })
                SpellInput("Classes", classes, { classes = it })
                SpellInput("Área de efeito", area, { area = it })
                SpellInput("Dano ou cura", damage, { damage = it })
                SpellInput("Tipo de ataque", attack, { attack = it })
                SpellInput("Teste de resistência", savingThrow, { savingThrow = it })
                SpellInput("Efeitos e regras", mechanics, { mechanics = it }, singleLine = false)
                SpellInput("Em níveis superiores", higherLevels, { higherLevels = it }, singleLine = false)
                SpellInput("Descrição", description, { description = it }, singleLine = false)
                Text("Esta magia será salva somente na biblioteca D&D $edition.", color = SpellMuted, fontSize = 9.sp)
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank() && validLevel != null && school.isNotBlank() && description.isNotBlank(),
                onClick = {
                    onSave(
                        LibrarySpell(
                            id = "custom-${System.currentTimeMillis()}",
                            name = name.trim(),
                            level = validLevel ?: 1,
                            school = school.trim(),
                            castingTime = castingTime.trim(),
                            range = spellRange.trim(),
                            components = components.trim(),
                            duration = duration.trim(),
                            classes = classes.trim().ifBlank { "Não especificadas" },
                            description = description.trim(),
                            source = "Personalizada pelo usuário",
                            custom = true,
                            areaOfEffect = area.trim().ifBlank { null },
                            damageOrHealing = damage.trim().ifBlank { null },
                            savingThrow = savingThrow.trim().ifBlank { null },
                            attack = attack.trim().ifBlank { null },
                            mechanics = mechanics.trim().ifBlank { null },
                            higherLevels = higherLevels.trim().ifBlank { null }
                        )
                    )
                }
            ) { Text("Salvar", color = SpellGold) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar", color = SpellMuted) } },
        containerColor = SpellPanel
    )
}

@Composable
private fun SpellInput(label: String, value: String, onValueChange: (String) -> Unit, singleLine: Boolean = true) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label, fontSize = 11.sp) },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3
    )
}
