package br.com.escudodomestre

import android.content.Context
import android.util.AtomicFile
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.zip.GZIPInputStream

/**
 * Public manifest for an edition-specific official spell package.
 *
 * The package payload is a GZIP-compressed UTF-8 JSON array of LibrarySpell records.
 * packageUrl must be an HTTPS URL and sha256 is calculated over the compressed bytes.
 */
data class OfficialSpellPackageManifest(
    val edition: String,
    val version: String,
    val schemaVersion: Int,
    val recordCount: Int,
    val compressedBytes: Long,
    val sha256: String,
    val packageUrl: String
)

data class OfficialSpellPackageInstallResult(
    val edition: String,
    val version: String,
    val recordCount: Int,
    val compressedBytes: Long
)

data class OfficialSpellPackageUpdateInfo(
    val edition: String,
    val installedVersion: String?,
    val availableVersion: String,
    val recordCount: Int,
    val updateAvailable: Boolean
)

private data class ActiveOfficialSpellPackage(
    val edition: String,
    val version: String,
    val schemaVersion: Int,
    val sha256: String
)

/**
 * Offline-first reader and atomic installer for official spell data packages.
 *
 * Custom spells are deliberately not read, written, or removed here. They remain in the
 * existing SharedPreferences stores custom_spells_5e and custom_spells_55e.
 */
object OfficialSpellPackageStore {
    const val CURRENT_SCHEMA_VERSION = 1

    private const val MAX_MANIFEST_BYTES = 256 * 1024
    private const val MAX_COMPRESSED_BYTES = 64L * 1024 * 1024
    private const val MAX_UNCOMPRESSED_BYTES = 128L * 1024 * 1024
    private const val CONNECT_TIMEOUT_MS = 15_000
    private const val READ_TIMEOUT_MS = 30_000

    private val gson = Gson()
    private val spellListType = object : TypeToken<List<LibrarySpell>>() {}.type

    /** Returns the active package version without loading its catalog. */
    fun installedVersion(context: Context, edition: String): String? {
        requireSupportedEdition(edition)
        return runCatching { readActivePointer(context, edition)?.version }.getOrNull()
    }

    /**
     * Stable manifest location for each independently published edition package.
     * The files are not considered available until their manifests are published on main.
     */
    fun manifestUrl(edition: String): String {
        requireSupportedEdition(edition)
        val packageEdition = if (edition == "5.5e") "55e" else "5e"
        return "https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/$packageEdition/manifest.json"
    }

    /** Downloads and validates only the manifest, without downloading the catalog payload. */
    suspend fun checkForUpdates(
        context: Context,
        edition: String,
        manifestUrl: String = manifestUrl(edition)
    ): OfficialSpellPackageUpdateInfo = withContext(Dispatchers.IO) {
        requireSupportedEdition(edition)
        requireHttpsUrl(manifestUrl)
        val manifestBytes = downloadBytes(manifestUrl, MAX_MANIFEST_BYTES.toLong())
        val manifest = gson.fromJson(
            String(manifestBytes, Charsets.UTF_8),
            OfficialSpellPackageManifest::class.java
        ) ?: error("O servidor retornou um manifesto vazio.")
        validateManifest(manifest, edition)

        val installed = installedVersion(context, edition)
        OfficialSpellPackageUpdateInfo(
            edition = edition,
            installedVersion = installed,
            availableVersion = manifest.version,
            recordCount = manifest.recordCount,
            updateAvailable = installed != manifest.version
        )
    }

    /**
     * Loads and verifies the active package. Returns null when no package is installed or
     * when its pointer, manifest, compressed payload, hash, schema, or records are invalid.
     * Callers should then use the embedded catalog as a safe fallback.
     */
    private val loadedCatalogs = mutableMapOf<String, List<LibrarySpell>>()

    fun load(context: Context, edition: String): List<LibrarySpell>? {
        requireSupportedEdition(edition)
        synchronized(loadedCatalogs) {
            loadedCatalogs[edition]?.let { return it }
            val loaded = runCatching {
                val active = readActivePointer(context, edition) ?: return@runCatching null
                check(active.edition == edition)
                check(active.schemaVersion == CURRENT_SCHEMA_VERSION)

                val versionDirectory = File(editionDirectory(context, edition), active.version)
                val manifestFile = File(versionDirectory, "manifest.json")
                val catalogFile = File(versionDirectory, "catalog.json.gz")
                check(manifestFile.isFile && catalogFile.isFile)

                val manifest = gson.fromJson(
                    manifestFile.readText(Charsets.UTF_8),
                    OfficialSpellPackageManifest::class.java
                ) ?: error("Manifesto local vazio ou inválido.")

                validateManifest(manifest, edition)
                check(manifest.version == active.version)
                check(manifest.sha256.equals(active.sha256, ignoreCase = true))

                val compressed = catalogFile.readBytes()
                check(compressed.size.toLong() == manifest.compressedBytes)
                check(sha256(compressed).equals(manifest.sha256, ignoreCase = true))

                decodeAndValidateCatalog(compressed, manifest)
            }.getOrNull() ?: return null
            loadedCatalogs[edition] = loaded
            return loaded
        }
    }

    private fun invalidateCachedCatalog(edition: String) {
        synchronized(loadedCatalogs) {
            loadedCatalogs.remove(edition)
        }
    }

    /**
     * Downloads a small manifest and its GZIP catalog off the main thread. The active pointer
     * changes only after the new package has passed every validation step. The previous active
     * package remains usable if download, decompression, parsing, or validation fails.
     */
    suspend fun downloadAndInstall(
        context: Context,
        expectedEdition: String,
        manifestUrl: String
    ): OfficialSpellPackageInstallResult = withContext(Dispatchers.IO) {
        requireSupportedEdition(expectedEdition)
        requireHttpsUrl(manifestUrl)

        val manifestBytes = downloadBytes(manifestUrl, MAX_MANIFEST_BYTES.toLong())
        val manifest = gson.fromJson(
            String(manifestBytes, Charsets.UTF_8),
            OfficialSpellPackageManifest::class.java
        ) ?: error("O servidor retornou um manifesto vazio.")

        validateManifest(manifest, expectedEdition)
        val compressed = downloadBytes(manifest.packageUrl, MAX_COMPRESSED_BYTES)
        check(compressed.size.toLong() == manifest.compressedBytes) {
            "O tamanho do pacote baixado não corresponde ao manifesto."
        }
        check(sha256(compressed).equals(manifest.sha256, ignoreCase = true)) {
            "Falha na verificação SHA-256 do pacote."
        }

        // Decode and validate before touching the currently active package pointer.
        val spells = decodeAndValidateCatalog(compressed, manifest)

        val currentPointer = readActivePointer(context, expectedEdition)
        if (currentPointer?.version == manifest.version) {
            check(currentPointer.sha256.equals(manifest.sha256, ignoreCase = true)) {
                "Uma versão publicada não pode ser sobrescrita com conteúdo diferente."
            }
            return@withContext OfficialSpellPackageInstallResult(
                edition = expectedEdition,
                version = manifest.version,
                recordCount = spells.size,
                compressedBytes = compressed.size.toLong()
            )
        }

        val editionDirectory = editionDirectory(context, expectedEdition)
        val versionDirectory = File(editionDirectory, manifest.version)
        if (versionDirectory.exists()) {
            check(versionDirectory.deleteRecursively()) {
                "Não foi possível limpar uma tentativa anterior de instalação incompleta."
            }
        }
        check(versionDirectory.canonicalFile.parentFile == editionDirectory.canonicalFile) {
            "Versão de pacote inválida."
        }
        if (!versionDirectory.exists()) {
            check(versionDirectory.mkdirs()) { "Não foi possível criar o diretório do pacote." }
        }
        check(versionDirectory.isDirectory) { "O destino do pacote não é um diretório." }

        writeAtomically(
            File(versionDirectory, "catalog.json.gz"),
            compressed
        )
        writeAtomically(
            File(versionDirectory, "manifest.json"),
            gson.toJson(manifest).toByteArray(Charsets.UTF_8)
        )

        val activePointer = ActiveOfficialSpellPackage(
            edition = expectedEdition,
            version = manifest.version,
            schemaVersion = manifest.schemaVersion,
            sha256 = manifest.sha256.lowercase()
        )
        writeAtomically(
            File(editionDirectory, "active.json"),
            gson.toJson(activePointer).toByteArray(Charsets.UTF_8)
        )

        invalidateCachedCatalog(expectedEdition)

        OfficialSpellPackageInstallResult(
            edition = expectedEdition,
            version = manifest.version,
            recordCount = spells.size,
            compressedBytes = compressed.size.toLong()
        )
    }

    /**
     * Removes only the downloaded official package for this edition. Custom spell preferences
     * are stored elsewhere and are intentionally untouched.
     */
    fun remove(context: Context, edition: String) {
        requireSupportedEdition(edition)
        val directory = editionDirectory(context, edition)
        if (directory.exists() && !directory.deleteRecursively()) {
            throw IOException("Não foi possível remover o pacote oficial de $edition.")
        }
        invalidateCachedCatalog(edition)
    }

    private fun readActivePointer(
        context: Context,
        edition: String
    ): ActiveOfficialSpellPackage? {
        val file = File(editionDirectory(context, edition), "active.json")
        if (!file.isFile) return null
        return gson.fromJson(
            file.readText(Charsets.UTF_8),
            ActiveOfficialSpellPackage::class.java
        )
    }

    private fun editionDirectory(context: Context, edition: String): File {
        requireSupportedEdition(edition)
        val key = if (edition == "5.5e") "55e" else "5e"
        return File(File(context.filesDir, "official_spell_packages"), key)
    }

    private fun requireSupportedEdition(edition: String) {
        require(edition == "5e" || edition == "5.5e") {
            "Edição de biblioteca não suportada: $edition"
        }
    }

    private fun validateManifest(
        manifest: OfficialSpellPackageManifest,
        expectedEdition: String
    ) {
        check(manifest.edition == expectedEdition) { "O pacote pertence a outra edição." }
        check(manifest.schemaVersion == CURRENT_SCHEMA_VERSION) {
            "Versão de esquema do pacote incompatível."
        }
        check(manifest.version.matches(Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,39}"))) {
            "Versão de pacote inválida."
        }
        check(manifest.recordCount > 0) { "O manifesto não declara registros." }
        check(manifest.compressedBytes in 1..MAX_COMPRESSED_BYTES) {
            "Tamanho comprimido inválido."
        }
        check(manifest.sha256.matches(Regex("[A-Fa-f0-9]{64}"))) {
            "SHA-256 inválido."
        }
        requireHttpsUrl(manifest.packageUrl)
    }

    private fun decodeAndValidateCatalog(
        compressed: ByteArray,
        manifest: OfficialSpellPackageManifest
    ): List<LibrarySpell> {
        val json = GZIPInputStream(ByteArrayInputStream(compressed)).use { input ->
            val output = ByteArrayOutputStream()
            val buffer = ByteArray(8 * 1024)
            var total = 0L
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                total += read
                check(total <= MAX_UNCOMPRESSED_BYTES) {
                    "O catálogo descompactado excede o limite permitido."
                }
                output.write(buffer, 0, read)
            }
            String(output.toByteArray(), Charsets.UTF_8)
        }

        val spells = gson.fromJson<List<LibrarySpell>>(json, spellListType)
            ?: error("O catálogo descompactado está vazio.")
        check(spells.isNotEmpty())
        check(spells.size == manifest.recordCount) {
            "A quantidade de magias não corresponde ao manifesto."
        }

        val ids = HashSet<String>(spells.size)
        spells.forEach { spell ->
            check(spell.id.isNotBlank()) { "O pacote contém uma magia sem ID." }
            check(ids.add(spell.id)) { "ID duplicado no pacote: ${spell.id}" }
            check(!spell.custom) { "Pacotes oficiais não podem conter magias personalizadas." }
            if (manifest.edition == "5e") {
                check(!spell.id.startsWith("55-")) {
                    "O pacote 2014 contém um ID exclusivo de 2024: ${spell.id}"
                }
            } else {
                check(!spell.id.startsWith("5e-")) {
                    "O pacote 2024 contém um ID exclusivo de 2014: ${spell.id}"
                }
            }
        }
        return spells
    }

    private fun downloadBytes(urlValue: String, maxBytes: Long): ByteArray {
        requireHttpsUrl(urlValue)
        val connection = (URL(urlValue).openConnection() as HttpURLConnection).apply {
            connectTimeout = CONNECT_TIMEOUT_MS
            readTimeout = READ_TIMEOUT_MS
            instanceFollowRedirects = true
            setRequestProperty("Accept", "application/json, application/octet-stream")
            setRequestProperty("User-Agent", "Escudo-do-Mestre-SpellLibrary")
        }

        try {
            val status = connection.responseCode
            check(status in 200..299) { "Download do pacote falhou (HTTP $status)." }
            check(connection.url.protocol.equals("https", ignoreCase = true)) {
                "O redirecionamento do pacote não permaneceu em HTTPS."
            }
            connection.inputStream.use { input ->
                val output = ByteArrayOutputStream()
                val buffer = ByteArray(8 * 1024)
                var total = 0L
                while (true) {
                    val read = input.read(buffer)
                    if (read < 0) break
                    total += read
                    check(total <= maxBytes) { "O arquivo baixado excede o limite permitido." }
                    output.write(buffer, 0, read)
                }
                return output.toByteArray()
            }
        } finally {
            connection.disconnect()
        }
    }

    private fun requireHttpsUrl(value: String) {
        val parsed = URL(value)
        require(parsed.protocol.equals("https", ignoreCase = true) && !parsed.host.isNullOrBlank()) {
            "Pacotes oficiais só podem ser baixados por HTTPS."
        }
    }

    private fun sha256(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { byte ->
            "%02x".format(byte)
        }

    private fun writeAtomically(target: File, bytes: ByteArray) {
        val parent = target.parentFile ?: error("Destino sem diretório pai.")
        check(parent.exists() || parent.mkdirs()) { "Não foi possível criar o diretório de destino." }

        val atomicFile = AtomicFile(target)
        var stream: FileOutputStream? = null
        try {
            stream = atomicFile.startWrite()
            stream.write(bytes)
            stream.flush()
            atomicFile.finishWrite(stream)
        } catch (failure: Throwable) {
            if (stream != null) atomicFile.failWrite(stream)
            throw failure
        }
    }
}
