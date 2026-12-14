package br.com.escudodomestre

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * Optional official spell-library packages.
 *
 * Package ZIP layout:
 *   manifest.json
 *   spells.json
 *
 * The package is edition-scoped, SHA-256 checked, ID-unique and installed by
 * directory swap. Personal spells remain in SharedPreferences and are never
 * read from or deleted by this store.
 */
internal object SpellLibraryPackageStore {
    private const val SCHEMA_VERSION = 1
    private const val MAX_PACKAGE_BYTES = 32 * 1024 * 1024
    private const val MAX_PAYLOAD_BYTES = 24 * 1024 * 1024
    private const val MANIFEST_FILE = "manifest.json"
    private const val PAYLOAD_FILE = "spells.json"

    internal data class Manifest(
        val schemaVersion: Int? = null,
        val edition: String? = null,
        val packageVersion: String? = null,
        val spellCount: Int? = null,
        val payloadSha256: String? = null
    )

    private val listType = object : TypeToken<List<LibrarySpell>>() {}.type

    private fun packageRoot(context: Context): File =
        File(context.filesDir, "spell-library-packages")

    private fun editionDirectory(context: Context, edition: String): File {
        require(edition == "5e" || edition == "5.5e") { "Edição inválida: $edition" }
        return File(packageRoot(context), edition)
    }

    private fun sha256(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }

    private fun readLimited(input: java.io.InputStream, maxBytes: Int): ByteArray {
        val output = ByteArrayOutputStream()
        val buffer = ByteArray(8192)
        var total = 0
        while (true) {
            val count = input.read(buffer)
            if (count < 0) break
            total += count
            require(total <= maxBytes) { "Arquivo de pacote excede o limite permitido." }
            output.write(buffer, 0, count)
        }
        return output.toByteArray()
    }

    private fun parseAndValidate(
        manifestBytes: ByteArray,
        payloadBytes: ByteArray,
        expectedEdition: String
    ): List<LibrarySpell> {
        require(payloadBytes.size <= MAX_PAYLOAD_BYTES) { "Catálogo excede o tamanho permitido." }
        val manifest = Gson().fromJson(String(manifestBytes, Charsets.UTF_8), Manifest::class.java)
            ?: error("Manifesto ausente ou inválido.")
        require(manifest.schemaVersion == SCHEMA_VERSION) { "Versão de esquema incompatível." }
        require(manifest.edition == expectedEdition) { "O pacote pertence a outra edição." }
        require(!manifest.packageVersion.isNullOrBlank()) { "Versão do pacote ausente." }
        require(manifest.spellCount != null && manifest.spellCount >= 0) { "Contagem de magias inválida." }
        require(manifest.payloadSha256?.matches(Regex("[0-9a-f]{64}")) == true) { "SHA-256 inválido." }
        require(sha256(payloadBytes) == manifest.payloadSha256) { "Falha na verificação SHA-256." }

        val spells: List<LibrarySpell> =
            Gson().fromJson(String(payloadBytes, Charsets.UTF_8), listType)
                ?: error("Lista de magias ausente.")
        require(spells.size == manifest.spellCount) { "A contagem de magias não corresponde ao manifesto." }
        require(spells.all { it.id.isNotBlank() && !it.custom }) {
            "Pacotes oficiais não podem conter magias personalizadas ou IDs vazios."
        }
        require(spells.map { it.id }.toSet().size == spells.size) { "O pacote contém IDs duplicados." }
        return spells
    }

    /** Returns null when no valid optional package is installed; caller should use the built-in fallback. */
    fun load(context: Context, edition: String): List<LibrarySpell>? = runCatching {
        val directory = editionDirectory(context, edition)
        val manifest = File(directory, MANIFEST_FILE)
        val payload = File(directory, PAYLOAD_FILE)
        require(manifest.isFile && payload.isFile) { "Pacote oficial não instalado." }
        require(manifest.length() <= 64 * 1024 && payload.length() <= MAX_PAYLOAD_BYTES) {
            "Pacote instalado excede o tamanho permitido."
        }
        parseAndValidate(manifest.readBytes(), payload.readBytes(), edition)
    }.getOrNull()

    /**
     * Installs a downloaded ZIP. Call from an IO/background thread.
     * Only manifest.json and spells.json are accepted; path traversal is rejected.
     */
    fun installZip(context: Context, edition: String, archive: File): Int {
        require(archive.isFile && archive.length() in 1..MAX_PACKAGE_BYTES.toLong()) {
            "Arquivo ZIP ausente ou maior que o limite permitido."
        }
        val staging = File(packageRoot(context), ".$edition-staging")
        val active = editionDirectory(context, edition)
        val backup = File(packageRoot(context), ".$edition-backup")
        packageRoot(context).mkdirs()
        staging.deleteRecursively()
        backup.deleteRecursively()
        require(staging.mkdirs()) { "Não foi possível preparar a instalação." }

        try {
            var manifestBytes: ByteArray? = null
            var payloadBytes: ByteArray? = null
            ZipInputStream(FileInputStream(archive)).use { zip ->
                while (true) {
                    val entry = zip.nextEntry ?: break
                    require(!entry.isDirectory && entry.name !in listOf(".", "..") &&
                        !entry.name.contains("/") && !entry.name.contains("\\") &&
                        entry.name in setOf(MANIFEST_FILE, PAYLOAD_FILE)) {
                        "O ZIP contém um caminho ou arquivo não permitido."
                    }
                    val bytes = readLimited(
                        zip,
                        if (entry.name == MANIFEST_FILE) 64 * 1024 else MAX_PAYLOAD_BYTES
                    )
                    if (entry.name == MANIFEST_FILE) {
                        require(manifestBytes == null) { "Manifesto duplicado no ZIP." }
                        manifestBytes = bytes
                    } else {
                        require(payloadBytes == null) { "Catálogo duplicado no ZIP." }
                        payloadBytes = bytes
                    }
                    zip.closeEntry()
                }
            }
            val manifest = manifestBytes ?: error("Manifesto ausente no ZIP.")
            val payload = payloadBytes ?: error("Catálogo ausente no ZIP.")
            val spells = parseAndValidate(manifest, payload, edition)
            File(staging, MANIFEST_FILE).writeBytes(manifest)
            File(staging, PAYLOAD_FILE).writeBytes(payload)

            if (active.exists()) require(active.renameTo(backup)) { "Não foi possível preservar o pacote anterior." }
            if (!staging.renameTo(active)) {
                if (backup.exists()) backup.renameTo(active)
                error("Não foi possível ativar o novo pacote.")
            }
            backup.deleteRecursively()
            return spells.size
        } catch (error: Throwable) {
            staging.deleteRecursively()
            if (!active.exists() && backup.exists()) backup.renameTo(active)
            throw error
        }
    }

    /** Downloads and atomically installs one ZIP package. Call from an IO/background thread. */
    fun downloadAndInstall(context: Context, edition: String, packageUrl: String): Int {
        require(packageUrl.startsWith("https://", ignoreCase = true)) { "O pacote oficial deve ser baixado por HTTPS." }
        val temporary = File(context.cacheDir, "spell-library-$edition-download.tmp")
        val connection = (URL(packageUrl).openConnection() as HttpURLConnection).apply {
            connectTimeout = 15_000
            readTimeout = 45_000
            instanceFollowRedirects = true
            requestMethod = "GET"
        }
        try {
            connection.connect()
            require(connection.responseCode in 200..299) { "Download do pacote falhou: HTTP ${connection.responseCode}." }
            connection.inputStream.use { input ->
                FileOutputStream(temporary).use { output ->
                    val buffer = ByteArray(8192)
                    var total = 0
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        require(total <= MAX_PACKAGE_BYTES) { "Pacote baixado excede o limite permitido." }
                        output.write(buffer, 0, count)
                    }
                }
            }
            return installZip(context, edition, temporary)
        } finally {
            connection.disconnect()
            temporary.delete()
        }
    }

    /** Creates a release ZIP from the current built-in catalog for publishing a package. */
    fun exportZip(edition: String, spells: List<LibrarySpell>, packageVersion: String, destination: File) {
        require(edition == "5e" || edition == "5.5e")
        require(packageVersion.isNotBlank())
        require(spells.all { !it.custom && it.id.isNotBlank() })
        require(spells.map { it.id }.toSet().size == spells.size) { "O catálogo contém IDs duplicados." }
        val payload = Gson().toJson(spells).toByteArray(Charsets.UTF_8)
        require(payload.size <= MAX_PAYLOAD_BYTES)
        val manifest = Manifest(
            schemaVersion = SCHEMA_VERSION,
            edition = edition,
            packageVersion = packageVersion,
            spellCount = spells.size,
            payloadSha256 = sha256(payload)
        )
        destination.parentFile?.mkdirs()
        ZipOutputStream(FileOutputStream(destination)).use { zip ->
            zip.putNextEntry(ZipEntry(MANIFEST_FILE))
            zip.write(Gson().toJson(manifest).toByteArray(Charsets.UTF_8))
            zip.closeEntry()
            zip.putNextEntry(ZipEntry(PAYLOAD_FILE))
            zip.write(payload)
            zip.closeEntry()
        }
    }
}
