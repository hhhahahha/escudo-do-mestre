#!/usr/bin/env python3
from pathlib import Path
import sys

main_path = Path(sys.argv[1])
source = main_path.read_text(encoding="utf-8")

imports = (
    "import androidx.compose.foundation.gestures.detectTapGestures\n",
    "import androidx.compose.ui.text.buildAnnotatedString\n",
    "import androidx.compose.ui.text.SpanStyle\n",
    "import androidx.compose.ui.text.TextLayoutResult\n",
)
for line in imports:
    if line not in source:
        anchor = "import androidx.compose.foundation.gestures.detectVerticalDragGestures\n" if "detectTapGestures" in line else "import androidx.compose.ui.text.TextStyle\n"
        if anchor not in source:
            raise SystemExit(f"Import anchor não encontrado: {anchor.strip()}")
        source = source.replace(anchor, anchor + line, 1)

old_formatter = '''private fun formatCollectedSpellText(spell: LibrarySpell, edition: String): String = buildList<String> {
    add("D&D " + edition + " • " + (if (spell.level == 0) "Truque" else spell.level.toString() + "º círculo") + " • " + spell.school)
    spell.englishName?.takeIf { it.isNotBlank() && !it.equals(spell.name, true) }?.let { add("Nome original: " + it) }
    add("Fonte: " + spell.source)
    add("Tempo de conjuração: " + spell.castingTime)
    if (spell.ritual) add("Ritual: Sim")
    add("Alcance: " + spell.range)
    add("Componentes: " + spell.components)
    add("Duração: " + spell.duration)
    add("Classes: " + spell.classes)
    spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { add("Área: " + it) }
    spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { add("Dano / cura: " + it) }
    spell.attack?.takeIf { it.isNotBlank() }?.let { add("Ataque: " + it) }
    spell.savingThrow?.takeIf { it.isNotBlank() }?.let { add("Teste de resistência: " + it) }
    add("Descrição\n" + spell.description)
    spell.mechanics?.takeIf { it.isNotBlank() }?.let { add("Efeitos e regras\n" + it) }
    spell.statBlock?.takeIf { it.isNotBlank() }?.let { add("Bloco de estatísticas\n" + it) }
    spell.higherLevels?.takeIf { it.isNotBlank() }?.let { add("Em níveis superiores\n" + it) }
}.joinToString("\n\n")'''
new_formatter = '''private fun formatCollectedSpellText(spell: LibrarySpell, edition: String): String = buildList<String> {
    add("D&D " + edition + " • " + (if (spell.level == 0) "Truque" else spell.level.toString() + "º círculo") + " • " + spell.school)
    add("Conjuração: " + spell.castingTime)
    if (spell.ritual) add("Ritual")
    add("Alcance: " + spell.range)
    add("Componentes: " + spell.components)
    add("Duração: " + spell.duration)
    add("Classes: " + spell.classes)
    spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { add("Área: " + it) }
    spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { add("Dano / cura: " + it) }
    spell.attack?.takeIf { it.isNotBlank() }?.let { add("Ataque: " + it) }
    spell.savingThrow?.takeIf { it.isNotBlank() }?.let { add("Teste de resistência: " + it) }
    add("Descrição\n" + spell.description)
    spell.mechanics?.takeIf { it.isNotBlank() }?.let { add("Efeitos e regras\n" + it) }
    spell.statBlock?.takeIf { it.isNotBlank() }?.let { add("Bloco de estatísticas\n" + it) }
    spell.higherLevels?.takeIf { it.isNotBlank() }?.let { add("Em níveis superiores\n" + it) }
}.joinToString("\n\n")'''
if source.count(old_formatter) != 1:
    raise SystemExit("Formatador v2.15 não encontrado de forma única.")
source = source.replace(old_formatter, new_formatter, 1)

composables = r'''

private val spellDiceHighlightRegex = Regex(
    "(?i)(?<![A-Za-z0-9_])(?:[+-]?\\s*(?:[0-9]+\\s*)?d\\s*[0-9]+)(?:\\s*[+-]\\s*(?:(?:[0-9]+\\s*)?d\\s*[0-9]+|[0-9]+))*(?![A-Za-z0-9_])"
)

@Composable
private fun SpellMetaCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier.clip(RoundedCornerShape(11.dp)).background(Card).padding(horizontal = 10.dp, vertical = 9.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Ink, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SpellNoteSection(label: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Card).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp),
        content = {
            Text(label.uppercase(Locale.ROOT), color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            content()
        }
    )
}

@Composable
private fun DiceAwareSpellText(value: String, onRoll: (String) -> Unit, color: Color = Ink) {
    var textLayout by remember(value) { mutableStateOf<TextLayoutResult?>(null) }
    val styledText = remember(value) {
        buildAnnotatedString {
            append(value)
            spellDiceHighlightRegex.findAll(value).forEach { match ->
                addStyle(
                    SpanStyle(color = Accent, fontWeight = FontWeight.Bold, background = Accent.copy(alpha = 0.13f)),
                    match.range.first,
                    match.range.last + 1
                )
            }
        }
    }
    Text(
        text = styledText,
        modifier = Modifier.pointerInput(value) {
            detectTapGestures { tapOffset ->
                val characterOffset = textLayout?.getOffsetForPosition(tapOffset)
                val expression = characterOffset?.let { findDiceExpressionAt(value, it) }
                if (expression != null) onRoll(expression)
            }
        },
        onTextLayout = { textLayout = it },
        style = TextStyle(color = color, fontSize = 13.sp, lineHeight = 20.sp)
    )
}

@Composable
private fun CollectedSpellNoteContent(
    spell: LibrarySpell,
    edition: String,
    onRollDice: (String) -> Unit
) {
    val spellLevel = if (spell.level == 0) "Truque" else spell.level.toString() + "º círculo"
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "D&D " + edition,
                modifier = Modifier.clip(RoundedCornerShape(50)).background(Accent.copy(alpha = 0.13f))
                    .padding(horizontal = 9.dp, vertical = 5.dp),
                color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold
            )
            Text(spellLevel + "  •  " + spell.school, color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            if (spell.ritual) {
                Text(
                    "RITUAL",
                    modifier = Modifier.clip(RoundedCornerShape(50)).background(CardRaised)
                        .padding(horizontal = 8.dp, vertical = 5.dp),
                    color = Ink, fontSize = 9.sp, fontWeight = FontWeight.Bold
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(7.dp), modifier = Modifier.fillMaxWidth()) {
            SpellMetaCard("CONJURAÇÃO", spell.castingTime, Modifier.weight(1f))
            SpellMetaCard("ALCANCE", spell.range, Modifier.weight(1f))
            SpellMetaCard("DURAÇÃO", spell.duration, Modifier.weight(1f))
        }

        SpellNoteSection("COMPONENTES") { Text(spell.components, color = Ink, fontSize = 12.sp, lineHeight = 18.sp) }
        SpellNoteSection("CLASSES") { Text(spell.classes, color = Ink, fontSize = 12.sp, lineHeight = 18.sp) }

        spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { area ->
            SpellNoteSection("ÁREA") { Text(area, color = Ink, fontSize = 12.sp, lineHeight = 18.sp) }
        }
        spell.attack?.takeIf { it.isNotBlank() }?.let { attack ->
            SpellNoteSection("ATAQUE") { DiceAwareSpellText(attack, onRollDice) }
        }
        spell.savingThrow?.takeIf { it.isNotBlank() }?.let { save ->
            SpellNoteSection("TESTE DE RESISTÊNCIA") { Text(save, color = Ink, fontSize = 12.sp, lineHeight = 18.sp) }
        }
        spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { damage ->
            SpellNoteSection("DANO / CURA") {
                Text("Toque nos dados destacados para rolar", color = Muted, fontSize = 10.sp)
                DiceAwareSpellText(damage, onRollDice)
            }
        }

        SpellNoteSection("DESCRIÇÃO") { DiceAwareSpellText(spell.description, onRollDice) }
        spell.mechanics?.takeIf { it.isNotBlank() }?.let { mechanics ->
            SpellNoteSection("EFEITOS E REGRAS") { DiceAwareSpellText(mechanics, onRollDice) }
        }
        spell.statBlock?.takeIf { it.isNotBlank() }?.let { statBlock ->
            SpellNoteSection("BLOCO DE ESTATÍSTICAS") { DiceAwareSpellText(statBlock, onRollDice) }
        }
        spell.higherLevels?.takeIf { it.isNotBlank() }?.let { higher ->
            SpellNoteSection("EM NÍVEIS SUPERIORES") { DiceAwareSpellText(higher, onRollDice) }
        }
    }
}
'''
page_anchor = "data class NotePage(\n"
if source.count(page_anchor) != 1:
    raise SystemExit("Âncora para os componentes visuais não encontrada de forma única.")
source = source.replace(page_anchor, composables + "\n" + page_anchor, 1)

old_dialog_content = '''                    if (dialogBox.collectedSpell != null) {
                        Text(
                            "MAGIA COLECIONADA • D&D " + dialogBox.collectedSpellEdition.orEmpty(),
                            color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold
                        )
                    }
                    TextButton(onClick = { showSpellCollectionPicker = true }) {
                        Text(
                            if (dialogBox.collectedSpell == null) "Colecionar magia da biblioteca" else "Trocar magia colecionada",
                            color = Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold
                        )
                    }
                    HorizontalDivider(color = Accent.copy(alpha = 0.25f))
                    BasicTextField(
                        value = dialogBox.text,
                        onValueChange = { updateBox(boxTarget.first, dialogBox.copy(text = it)) },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 130.dp, max = 300.dp),
                        textStyle = TextStyle(color = Ink, fontSize = 14.sp, lineHeight = 21.sp),
                        cursorBrush = SolidColor(Accent),
                        decorationBox = { inner ->
                            Box {
                                if (dialogBox.text.isEmpty()) Text("Escreva aqui...", color = Muted, fontSize = 14.sp)
                                inner()
                            }
                        }
                    )'''
new_dialog_content = '''                    if (dialogBox.collectedSpell != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("MAGIA DA BIBLIOTECA", color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                TextButton(onClick = { showSpellCollectionPicker = true }) {
                                    Text("Trocar", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                }
                                TextButton(onClick = {
                                    updateBox(boxTarget.first, dialogBox.copy(collectedSpell = null, collectedSpellEdition = ""))
                                }) {
                                    Text("Editar texto", color = Muted, fontSize = 11.sp)
                                }
                            }
                        }
                        CollectedSpellNoteContent(
                            spell = dialogBox.collectedSpell,
                            edition = dialogBox.collectedSpellEdition,
                            onRollDice = ::rollInlineDice
                        )
                    } else {
                        TextButton(onClick = { showSpellCollectionPicker = true }) {
                            Text("Colecionar magia da biblioteca", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                        HorizontalDivider(color = Accent.copy(alpha = 0.25f))
                        BasicTextField(
                            value = dialogBox.text,
                            onValueChange = { updateBox(boxTarget.first, dialogBox.copy(text = it)) },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 130.dp, max = 300.dp)
                                .clip(RoundedCornerShape(12.dp)).background(Card).padding(12.dp),
                            textStyle = TextStyle(color = Ink, fontSize = 14.sp, lineHeight = 21.sp),
                            cursorBrush = SolidColor(Accent),
                            decorationBox = { inner ->
                                Box {
                                    if (dialogBox.text.isEmpty()) Text("Escreva aqui...", color = Muted, fontSize = 14.sp)
                                    inner()
                                }
                            }
                        )
                    }'''
if source.count(old_dialog_content) != 1:
    raise SystemExit("Conteúdo antigo da caixinha não encontrado de forma única.")
source = source.replace(old_dialog_content, new_dialog_content, 1)

main_path.write_text(source, encoding="utf-8")
print("Design de magia e rolagem de dados aplicada.")
