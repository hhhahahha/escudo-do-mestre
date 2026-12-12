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
    add("Descrição\\n" + spell.description)
    spell.mechanics?.takeIf { it.isNotBlank() }?.let { add("Efeitos e regras\\n" + it) }
    spell.statBlock?.takeIf { it.isNotBlank() }?.let { add("Bloco de estatísticas\\n" + it) }
    spell.higherLevels?.takeIf { it.isNotBlank() }?.let { add("Em níveis superiores\\n" + it) }
}.joinToString("\\n\\n")
'''

start_anchor = "private fun formatCollectedSpellText("
end_anchor = chr(10) + chr(10) + "private fun NoteBox.withCollectedSpell"
formatter_start = source.index(start_anchor)
formatter_end = source.index(end_anchor, formatter_start)
source = source[:formatter_start] + new_formatter + source[formatter_end:]

composables = r'''

private val spellDiceHighlightRegex = Regex(
    "(?i)(?<![A-Za-z0-9_])(?:[+-]?\\s*(?:[0-9]+\\s*)?d\\s*[0-9]+)(?:\\s*[+-]\\s*(?:(?:[0-9]+\\s*)?d\\s*[0-9]+|[0-9]+))*(?![A-Za-z0-9_])"
)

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
private fun SpellInfoLine(label: String, value: String, onRollDice: (String) -> Unit) {
    val fullText = label.uppercase(Locale.ROOT) + "  " + value
    val labelEnd = label.length
    var textLayout by remember(fullText) { mutableStateOf<TextLayoutResult?>(null) }
    val styledText = remember(fullText, labelEnd) {
        buildAnnotatedString {
            pushStyle(SpanStyle(color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold))
            append(label.uppercase(Locale.ROOT))
            pop()
            append("  ")
            val valueStart = length
            append(value)
            spellDiceHighlightRegex.findAll(value).forEach { match ->
                addStyle(
                    SpanStyle(color = Accent, fontWeight = FontWeight.Bold, background = Accent.copy(alpha = 0.13f)),
                    valueStart + match.range.first,
                    valueStart + match.range.last + 1
                )
            }
        }
    }
    Text(
        text = styledText,
        modifier = Modifier.fillMaxWidth().pointerInput(fullText) {
            detectTapGestures { tapOffset ->
                val characterOffset = textLayout?.getOffsetForPosition(tapOffset)
                val expression = characterOffset?.let { findDiceExpressionAt(fullText, it) }
                if (expression != null) onRollDice(expression)
            }
        },
        onTextLayout = { textLayout = it },
        style = TextStyle(color = Ink, fontSize = 13.sp, lineHeight = 20.sp)
    )
    HorizontalDivider(color = Muted.copy(alpha = 0.16f), thickness = 0.6.dp)
}

@Composable
private fun SpellLongSection(label: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(top = 5.dp, bottom = 3.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(label.uppercase(Locale.ROOT), color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        content()
        HorizontalDivider(color = Muted.copy(alpha = 0.16f), thickness = 0.6.dp)
    }
}

@Composable
private fun CollectedSpellNoteContent(
    spell: LibrarySpell,
    edition: String,
    onRollDice: (String) -> Unit
) {
    val spellLevel = if (spell.level == 0) "Truque" else spell.level.toString() + "º círculo"
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 5.dp),
            horizontalArrangement = Arrangement.spacedBy(7.dp),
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

        SpellInfoLine("Conjuração", spell.castingTime, onRollDice)
        SpellInfoLine("Alcance", spell.range, onRollDice)
        SpellInfoLine("Componentes", spell.components, onRollDice)
        SpellInfoLine("Duração", spell.duration, onRollDice)
        SpellInfoLine("Classes", spell.classes, onRollDice)
        spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { SpellInfoLine("Área", it, onRollDice) }
        spell.attack?.takeIf { it.isNotBlank() }?.let { SpellInfoLine("Ataque", it, onRollDice) }
        spell.savingThrow?.takeIf { it.isNotBlank() }?.let { SpellInfoLine("Teste de resistência", it, onRollDice) }

        spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { damage ->
            SpellLongSection("Dano / cura") { DiceAwareSpellText(damage, onRollDice) }
        }
        SpellLongSection("Descrição") { DiceAwareSpellText(spell.description, onRollDice) }
        spell.mechanics?.takeIf { it.isNotBlank() }?.let { mechanics ->
            SpellLongSection("Efeitos e regras") { DiceAwareSpellText(mechanics, onRollDice) }
        }
        spell.statBlock?.takeIf { it.isNotBlank() }?.let { statBlock ->
            SpellLongSection("Bloco de estatísticas") { DiceAwareSpellText(statBlock, onRollDice) }
        }
        spell.higherLevels?.takeIf { it.isNotBlank() }?.let { higher ->
            SpellLongSection("Em níveis superiores") { DiceAwareSpellText(higher, onRollDice) }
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
