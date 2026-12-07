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
    val custom: Boolean = false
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
        (starterSpells(edition) + customSpells).sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
    }
    val filteredSpells = allSpells.filter { spell ->
        (selectedLevel == null || spell.level == selectedLevel) &&
            (search.isBlank() || spell.name.contains(search, true) ||
                spell.school.contains(search, true) || spell.classes.contains(search, true) ||
                spell.description.contains(search, true))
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
    var description by remember { mutableStateOf("") }
    val validLevel = level.toIntOrNull()?.takeIf { it in 0..9 }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nova magia • D&D $edition", color = SpellInk) },
        text = {
            Column(
                Modifier.fillMaxWidth().heightIn(max = 490.dp).verticalScroll(rememberScrollState()),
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
                            custom = true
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
