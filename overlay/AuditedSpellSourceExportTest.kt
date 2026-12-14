package br.com.escudodomestre

import com.google.gson.JsonParser
import org.junit.Assert.*
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipInputStream

class AuditedSpellSourceExportTest {
    @Test
    fun exportsTheRuntimeCatalogBySourceAndKeepsEditionsIndependent() {
        val output = ByteArrayOutputStream()
        val summaries = writeAuditedSpellSourceJsonZip(output)
        val bytes = output.toByteArray()
        assertTrue("ZIP vazio", bytes.isNotEmpty())
        assertEquals(setOf("5.5e", "5e"), summaries.map { it.edition }.toSet())

        val files = linkedMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                assertFalse("Entrada duplicada: ${entry.name}", files.containsKey(entry.name))
                files[entry.name] = zip.readBytes()
                zip.closeEntry()
            }
        }

        val expected = mutableSetOf("55e/index.json", "5e/index.json")
        assertTrue(files.keys.containsAll(expected))

        listOf("55e" to "5.5e", "5e" to "5e").forEach { (folder, edition) ->
            val index = JsonParser.parseString(String(files["$folder/index.json"]!!, Charsets.UTF_8)).asJsonObject
            assertEquals(edition, index.get("edition").asString)
            assertEquals(1, index.get("schemaVersion").asInt)

            val sources = index.getAsJsonArray("sources")
            assertEquals(sources.size(), index.get("sourceCount").asInt)
            val ids = mutableSetOf<String>()
            var total = 0

            sources.forEach { element ->
                val sourceInfo = element.asJsonObject
                val source = sourceInfo.get("source").asString
                val filename = sourceInfo.get("file").asString
                assertTrue(filename.endsWith(".json"))
                assertTrue("Arquivo mapeado mais de uma vez", expected.add("$folder/$filename"))

                val records = JsonParser.parseString(
                    String(files["$folder/$filename"]!!, Charsets.UTF_8)
                ).asJsonArray
                assertEquals(records.size(), sourceInfo.get("recordCount").asInt)

                records.forEach { item ->
                    val spell = item.asJsonObject
                    val id = spell.get("id").asString
                    assertTrue("ID vazio no catálogo $edition", id.isNotBlank())
                    ids.add(id)
                    assertFalse(
                        "ID 2014 no catálogo 5.5e: $id",
                        id.startsWith("5e-") && edition == "5.5e"
                    )
                    assertFalse(
                        "ID 2024 no catálogo 2014: $id",
                        id.startsWith("55-") && edition == "5e"
                    )
                    assertFalse(spell.get("custom")?.asBoolean == true)
                    assertEquals("Fonte divergente em $id", source, spell.get("source").asString)
                    assertTrue("Círculo inválido em $id", spell.get("level").asInt in 0..9)
                    listOf("name", "school", "castingTime", "range", "components", "duration", "classes", "description", "source")
                        .forEach { field ->
                            assertTrue(
                                "$field vazio em $id",
                                spell.get(field)?.asString?.isNotBlank() == true
                            )
                        }
                }
                total += records.size()
            }

            assertEquals(total, index.get("recordCount").asInt)
            val summary = summaries.single { it.edition == edition }
            assertEquals(sources.size(), summary.sourceCount)
            assertEquals(total, summary.recordCount)
        }

        assertEquals("ZIP tem arquivos fora dos índices", expected, files.keys)
        System.getenv("SPELL_EXPORT_OUTPUT")?.takeIf { it.isNotBlank() }?.let {
            val target = File(it)
            target.parentFile?.mkdirs()
            target.writeBytes(bytes)
            assertTrue(target.isFile && target.length() > 0)
        }
    }
}
