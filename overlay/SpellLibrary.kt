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
        (starterSpells(edition).map { it.withCompleteRules() } + extraStarterSpells(edition) + customSpells).sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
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
