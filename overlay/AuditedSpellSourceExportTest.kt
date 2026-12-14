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
    fun exportsRuntimeCatalogsAndAllAuditReportsBySourceAndEdition() {
        val output = ByteArrayOutputStream()
        val summaries = writeAuditedSpellSourceJsonZip(output)
        val bytes = output.toByteArray()
        assertTrue("ZIP vazio", bytes.isNotEmpty())
        assertEquals(setOf("5.5e", "5e"), summaries.map { it.edition }.toSet())

        val files = linkedMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                assertFalse("Entrada ZIP duplicada: ${entry.name}", files.containsKey(entry.name))
                files[entry.name] = zip.readBytes()
                zip.closeEntry()
            }
        }

        val expected = mutableSetOf<String>()
        listOf("55e" to "5.5e", "5e" to "5e").forEach { (folder, edition) ->
            expected += "$folder/index.json"
            expected += "$folder/audit.json"
            val index = json(files, "$folder/index.json")
            val editionAudit = json(files, "$folder/audit.json")
            assertEquals(edition, index.get("edition").asString)
            assertEquals(1, index.get("schemaVersion").asInt)
            assertEquals(edition, editionAudit.get("edition").asString)
            assertEquals(1, editionAudit.get("schemaVersion").asInt)

            val sources = index.getAsJsonArray("sources")
            assertTrue("Edição $edition sem fontes", sources.size() > 0)
            assertEquals(sources.size(), index.get("sourceCount").asInt)
            assertEquals(sources.size(), editionAudit.get("sourceCount").asInt)

            val allIds = mutableSetOf<String>()
            var total = 0
            var errors = 0
            var warnings = 0
            sources.forEach { element ->
                val sourceInfo = element.asJsonObject
                val source = sourceInfo.get("source").asString
                val filename = sourceInfo.get("file").asString
                val auditFilename = sourceInfo.get("auditFile").asString
                assertTrue(filename.endsWith(".json"))
                assertTrue(auditFilename.endsWith(".audit.json"))
                assertTrue("Arquivo de fonte mapeado duas vezes", expected.add("$folder/$filename"))
                assertTrue("Relatório de fonte mapeado duas vezes", expected.add("$folder/$auditFilename"))

                val records = jsonArray(files, "$folder/$filename")
                val sourceAudit = json(files, "$folder/$auditFilename")
                assertEquals(source, sourceAudit.get("source").asString)
                assertEquals(records.size(), sourceInfo.get("recordCount").asInt)
                assertEquals(records.size(), sourceAudit.get("checkedRecords").asInt)
                assertEquals(sourceAudit.get("status").asString, sourceInfo.get("auditStatus").asString)
                assertEquals(sourceAudit.get("errorCount").asInt, sourceInfo.get("errorCount").asInt)
                assertEquals(sourceAudit.get("warningCount").asInt, sourceInfo.get("warningCount").asInt)

                records.forEach { item ->
                    val spell = item.asJsonObject
                    val id = spell.get("id").asString
                    assertTrue("ID vazio em D&D $edition", id.isNotBlank())
                    allIds.add(id) // Repetições são exportadas para que a auditoria por fonte possa classificá-las e apontar os registros.
                    assertFalse("ID 2014 no catálogo 5.5e: $id", edition == "5.5e" && id.startsWith("5e-"))
                    assertFalse("ID 2024 no catálogo 2014: $id", edition == "5e" && id.startsWith("55-"))
                    assertFalse("Magia personalizada exportada: $id", spell.get("custom")?.asBoolean == true)
                    assertEquals("Fonte divergente em $id", source, spell.get("source").asString)
                    assertTrue("Círculo inválido em $id", spell.get("level").asInt in 0..9)
                    listOf("name", "school", "castingTime", "range", "components", "duration", "classes", "description", "source")
                        .forEach { field ->
                            assertTrue("$field vazio em $id", spell.get(field)?.asString?.isNotBlank() == true)
                        }
                }
                total += records.size()
                errors += sourceAudit.get("errorCount").asInt
                warnings += sourceAudit.get("warningCount").asInt
            }

            assertEquals(total, index.get("recordCount").asInt)
            assertTrue("IDs únicos não podem superar a contagem de registros", allIds.size <= total)
            assertEquals(total, editionAudit.get("checkedRecords").asInt)
            assertEquals(errors, editionAudit.get("errorCount").asInt)
            assertEquals(warnings, editionAudit.get("warningCount").asInt)
            val summary = summaries.single { it.edition == edition }
            assertEquals(sources.size(), summary.sourceCount)
            assertEquals(total, summary.recordCount)
            assertEquals(errors, summary.errorCount)
            assertEquals(warnings, summary.warningCount)
        }

        assertEquals("ZIP contém arquivos ausentes dos índices", expected, files.keys)
        System.getenv("SPELL_EXPORT_OUTPUT")?.takeIf { it.isNotBlank() }?.let { path ->
            val target = File(path)
            target.parentFile?.mkdirs()
            target.writeBytes(bytes)
            assertTrue(target.isFile && target.length() > 0)
        }
    }

    private fun json(files: Map<String, ByteArray>, path: String) =
        JsonParser.parseString(String(files[path] ?: error("Arquivo ausente no ZIP: $path"), Charsets.UTF_8)).asJsonObject

    private fun jsonArray(files: Map<String, ByteArray>, path: String) =
        JsonParser.parseString(String(files[path] ?: error("Arquivo ausente no ZIP: $path"), Charsets.UTF_8)).asJsonArray
}
