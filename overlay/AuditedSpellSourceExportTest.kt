package br.com.escudodomestre

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.io.File

class AuditedSpellSourceExportTest {
    @Test
    fun exportsTheRuntimeCatalogForBothEditions() {
        val output = ByteArrayOutputStream()
        val summaries = writeAuditedSpellSourceJsonZip(output)
        val archive = output.toByteArray()

        assertTrue("O exportador Kotlin gerou um ZIP vazio.", archive.size > 4)
        assertEquals("O exportador precisa incluir as duas edições.", setOf("5.5e", "5e"), summaries.map { it.edition }.toSet())
        assertTrue("Uma edição foi exportada sem registros.", summaries.all { it.recordCount > 0 })
        assertTrue("Uma edição foi exportada sem fontes.", summaries.all { it.sourceCount > 0 })
        assertEquals("Assinatura ZIP inválida.", 0x50, archive[0].toInt() and 0xff)
        assertEquals("Assinatura ZIP inválida.", 0x4b, archive[1].toInt() and 0xff)

        val outputPath = System.getenv("SPELL_EXPORT_OUTPUT")
        assertTrue("SPELL_EXPORT_OUTPUT não foi definido na CI.", !outputPath.isNullOrBlank())
        val target = File(outputPath!!)
        target.parentFile?.mkdirs()
        target.writeBytes(archive)
        assertTrue("O ZIP temporário não foi persistido.", target.isFile && target.length() > 4)
    }
}
