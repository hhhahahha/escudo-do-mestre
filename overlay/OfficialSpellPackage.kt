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
import java.util.zip.ZipInputStream

data class OfficialSpellPackageIndex(
    val edition: String,
    val schemaVersion: Int,
    val packages: List<OfficialSpellPackageDescriptor>
)

data class OfficialSpellPackageDescriptor(
    val packageId: String,
    val title: String,
    val source: String,
    val manifestUrl: String
)

data class OfficialSpellPackageManifest(
    val edition: String,
    val packageId: String,
    val title: String,
    val source: String,
    val version: String,
    val schemaVersion: Int,
    val recordCount: Int,
    val compressedBytes: Long,
    val sha256: String,
    val packageUrl: String
)

data class OfficialSpellPackageInstallResult(
    val edition: String,
    val packageId: String,
    val title: String,
    val version: String,
    val recordCount: Int,
    val compressedBytes: Long
)

data class OfficialSpellPackageUpdateInfo(
    val packageId: String,
    val title: String,
    val installedVersion: String?,
    val availableVersion: String,
    val recordCount: Int,
    val updateAvailable: Boolean
)

data class OfficialSpellPackageInstalledInfo(
    val descriptor: OfficialSpellPackageDescriptor,
    val installedVersion: String
)

private data class ActiveOfficialSpellPackage(
    val edition: String,
    val packageId: String,
    val version: String,
    val schemaVersion: Int,
    val sha256: String
)

/**
 * Store for independently downloadable source packages.
 * Local layout: official_spell_packages/{55e|5e}/{packageId}/{version}/...
 * Every book/supplement has its own active pointer and can be updated or removed alone.
 */
object OfficialSpellPackageStore {
    const val CURRENT_SCHEMA_VERSION = 2
    private const val LEGACY_SCHEMA_VERSION = 1

    private const val MAX_INDEX_BYTES = 256 * 1024
    private const val MAX_MANIFEST_BYTES = 256 * 1024
    private const val MAX_COMPRESSED_BYTES = 64L * 1024 * 1024
    private const val MAX_UNCOMPRESSED_BYTES = 128L * 1024 * 1024
    private const val MAX_PACKAGES = 300
    private const val CONNECT_TIMEOUT_MS = 15_000
    private const val READ_TIMEOUT_MS = 30_000

    private val gson = Gson()
    private val spellListType = object : TypeToken<List<LibrarySpell>>() {}.type
    private val loadedCatalogs = mutableMapOf<String, List<LibrarySpell>>()

    /** Backward-compatible name: this now returns the edition's package index URL. */
    fun manifestUrl(edition: String): String = indexUrl(edition)

    fun indexUrl(edition: String): String {
        requireSupportedEdition(edition)
        return "https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/${editionKey(edition)}/index.json"
    }

    fun manifestUrl(edition: String, packageId: String): String {
        requireSupportedEdition(edition)
        requirePackageId(packageId)
        return "https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/${editionKey(edition)}/$packageId/manifest.json"
    }

    suspend fun availablePackages(edition: String): List<OfficialSpellPackageDescriptor> =
        withContext(Dispatchers.IO) {
            requireSupportedEdition(edition)
            val bytes = downloadBytes(indexUrl(edition), MAX_INDEX_BYTES.toLong())
            val index = gson.fromJson(
                String(bytes, Charsets.UTF_8),
                OfficialSpellPackageIndex::class.java
            ) ?: error("O índice de pacotes está vazio.")
            validateIndex(index, edition)
            index.packages
        }

    fun installedPackages(
        context: Context,
        edition: String
    ): List<OfficialSpellPackageInstalledInfo> {
        requireSupportedEdition(edition)
        val directory = editionDirectory(context, edition)
        val packageDirectories = directory.listFiles()
            ?.filter { it.isDirectory }
            ?.sortedBy { it.name }
            .orEmpty()

        return packageDirectories.mapNotNull { packageDirectory ->
            runCatching {
                val packageId = packageDirectory.name
                requirePackageId(packageId)
                val active = readActivePointer(context, edition, packageId)
                    ?: error("Ponteiro ativo ausente.")
                check(active.edition == edition && active.packageId == packageId)
                check(active.schemaVersion in LEGACY_SCHEMA_VERSION..CURRENT_SCHEMA_VERSION)
                val manifestFile = File(File(packageDirectory, active.version), "manifest.json")
                check(manifestFile.isFile)
                val manifest = parseManifest(manifestFile.readBytes())
                validateManifest(manifest, edition, packageId)
                check(manifest.version == active.version)
                check(manifest.schemaVersion == active.schemaVersion)
                check(manifest.sha256.equals(active.sha256, ignoreCase = true))
                OfficialSpellPackageInstalledInfo(
                    descriptor = descriptorFromManifest(manifest),
                    installedVersion = active.version
                )
            }.getOrNull()
        }
    }

    fun installedVersion(context: Context, edition: String, packageId: String): String? {
        requireSupportedEdition(edition)
        requirePackageId(packageId)
        return runCatching {
            readActivePointer(context, edition, packageId)?.version
        }.getOrNull()
    }

    suspend fun checkForUpdates(
        context: Context,
        edition: String,
        descriptor: OfficialSpellPackageDescriptor
    ): OfficialSpellPackageUpdateInfo = withContext(Dispatchers.IO) {
        validateDescriptor(descriptor, edition)
        val manifest = parseManifest(
            downloadBytes(descriptor.manifestUrl, MAX_MANIFEST_BYTES.toLong())
        )
        validateManifest(manifest, edition, descriptor.packageId)
        check(manifest.title == descriptor.title && manifest.source == descriptor.source) {
            "O manifesto não corresponde ao livro/suplemento anunciado no índice."
        }
        val installed = installedVersion(context, edition, descriptor.packageId)
        OfficialSpellPackageUpdateInfo(
            packageId = descriptor.packageId,
            title = manifest.title,
            installedVersion = installed,
            availableVersion = manifest.version,
            recordCount = manifest.recordCount,
            updateAvailable = installed != manifest.version
        )
    }

    suspend fun downloadAndInstall(
        context: Context,
        expectedEdition: String,
        descriptor: OfficialSpellPackageDescriptor
    ): OfficialSpellPackageInstallResult = withContext(Dispatchers.IO) {
        validateDescriptor(descriptor, expectedEdition)
        val manifest = parseManifest(
            downloadBytes(descriptor.manifestUrl, MAX_MANIFEST_BYTES.toLong())
        )
        validateManifest(manifest, expectedEdition, descriptor.packageId)
        check(manifest.title == descriptor.title && manifest.source == descriptor.source) {
            "O manifesto não corresponde ao livro/suplemento selecionado."
        }

        val compressed = downloadBytes(manifest.packageUrl, MAX_COMPRESSED_BYTES)
        check(compressed.size.toLong() == manifest.compressedBytes) {
            "O tamanho do pacote baixado não corresponde ao manifesto."
        }
        check(sha256(compressed).equals(manifest.sha256, ignoreCase = true)) {
            "Falha na verificação SHA-256 do pacote."
        }
        val spells = decodeAndValidateCatalog(compressed, manifest)

        val packageDirectory = packageDirectory(context, expectedEdition, descriptor.packageId)
        val activePointer = readActivePointer(context, expectedEdition, descriptor.packageId)
        if (activePointer?.version == manifest.version) {
            check(activePointer.sha256.equals(manifest.sha256, ignoreCase = true)) {
                "Uma versão publicada não pode ser sobrescrita com conteúdo diferente."
            }
            return@withContext installResult(manifest, compressed.size.toLong(), spells.size)
        }

        val versionDirectory = File(packageDirectory, manifest.version)
        if (versionDirectory.exists()) {
            check(versionDirectory.deleteRecursively()) {
                "Não foi possível limpar uma tentativa anterior de instalação incompleta."
            }
        }
        check(versionDirectory.canonicalFile.parentFile == packageDirectory.canonicalFile) {
            "Versão de pacote inválida."
        }
        check(versionDirectory.mkdirs() || versionDirectory.isDirectory) {
            "Não foi possível criar o diretório do pacote."
        }

        writeAtomically(File(versionDirectory, catalogFileName(manifest.schemaVersion)), compressed)
        writeAtomically(
            File(versionDirectory, "manifest.json"),
            gson.toJson(manifest).toByteArray(Charsets.UTF_8)
        )

        val newPointer = ActiveOfficialSpellPackage(
            edition = expectedEdition,
            packageId = descriptor.packageId,
            version = manifest.version,
            schemaVersion = manifest.schemaVersion,
            sha256 = manifest.sha256.lowercase()
        )
        writeAtomically(
            File(packageDirectory, "active.json"),
            gson.toJson(newPointer).toByteArray(Charsets.UTF_8)
        )

        invalidateCachedCatalog(expectedEdition)
        installResult(manifest, compressed.size.toLong(), spells.size)
    }

    /** Returns every valid installed source package. Null means none are installed. */
    fun load(context: Context, edition: String): List<LibrarySpell>? {
        requireSupportedEdition(edition)
        synchronized(loadedCatalogs) {
            loadedCatalogs[edition]?.let { return it }
            val directories = editionDirectory(context, edition).listFiles()
                ?.filter { it.isDirectory }
                ?.sortedBy { it.name }
                .orEmpty()

            val catalogs = directories.mapNotNull { directory ->
                runCatching { loadPackage(context, edition, directory.name) }.getOrNull()
            }
            if (catalogs.isEmpty()) return null

            val combined = catalogs.flatten()
            loadedCatalogs[edition] = combined
            return combined
        }
    }

    /** Removes one source package only. Other books and all custom spells remain untouched. */
    fun remove(context: Context, edition: String, packageId: String) {
        requireSupportedEdition(edition)
        requirePackageId(packageId)
        val directory = packageDirectory(context, edition, packageId)
        if (directory.exists() && !directory.deleteRecursively()) {
            throw IOException("Não foi possível remover o pacote $packageId de D&D $edition.")
        }
        invalidateCachedCatalog(edition)
    }

    private fun loadPackage(
        context: Context,
        edition: String,
        packageId: String
    ): List<LibrarySpell> {
        requirePackageId(packageId)
        val active = readActivePointer(context, edition, packageId)
            ?: error("Ponteiro ativo ausente.")
        check(active.edition == edition && active.packageId == packageId)
        check(active.schemaVersion in LEGACY_SCHEMA_VERSION..CURRENT_SCHEMA_VERSION)

        val versionDirectory = File(packageDirectory(context, edition, packageId), active.version)
        val manifestFile = File(versionDirectory, "manifest.json")
        check(manifestFile.isFile)

        val manifest = parseManifest(manifestFile.readBytes())
        validateManifest(manifest, edition, packageId)
        check(manifest.version == active.version)
        check(manifest.schemaVersion == active.schemaVersion)
        check(manifest.sha256.equals(active.sha256, ignoreCase = true))
        val catalogFile = File(versionDirectory, catalogFileName(manifest.schemaVersion))
        check(catalogFile.isFile)

        val compressed = catalogFile.readBytes()
        check(compressed.size.toLong() == manifest.compressedBytes)
        check(sha256(compressed).equals(manifest.sha256, ignoreCase = true))
        return decodeAndValidateCatalog(compressed, manifest)
    }

    private fun catalogFileName(schemaVersion: Int): String = when (schemaVersion) {
        LEGACY_SCHEMA_VERSION -> "catalog.json.gz"
        CURRENT_SCHEMA_VERSION -> "catalog.zip"
        else -> error("Versão de pacote incompatível: $schemaVersion")
    }

    private fun invalidateCachedCatalog(edition: String) {
        synchronized(loadedCatalogs) {
            loadedCatalogs.remove(edition)
        }
        // Also invalidate the combined selector cache created by the v2.24 overlay.
        invalidateSpellCollectionCatalogCache(edition)
    }

    private fun editionDirectory(context: Context, edition: String): File =
        File(File(context.filesDir, "official_spell_packages"), editionKey(edition))

    private fun packageDirectory(context: Context, edition: String, packageId: String): File {
        requirePackageId(packageId)
        val editionDirectory = editionDirectory(context, edition)
        val directory = File(editionDirectory, packageId)
        check(directory.canonicalFile.parentFile == editionDirectory.canonicalFile) {
            "Identificador de pacote inválido."
        }
        return directory
    }

    private fun readActivePointer(
        context: Context,
        edition: String,
        packageId: String
    ): ActiveOfficialSpellPackage? {
        val file = File(packageDirectory(context, edition, packageId), "active.json")
        if (!file.isFile) return null
        return gson.fromJson(
            file.readText(Charsets.UTF_8),
            ActiveOfficialSpellPackage::class.java
        )
    }

    private fun validateIndex(index: OfficialSpellPackageIndex, expectedEdition: String) {
        check(index.edition == expectedEdition) { "O índice pertence a outra edição." }
        check(index.schemaVersion in LEGACY_SCHEMA_VERSION..CURRENT_SCHEMA_VERSION) {
            "Versão de índice incompatível."
        }
        check(index.packages.size <= MAX_PACKAGES) { "O índice contém pacotes demais." }
        val ids = HashSet<String>()
        index.packages.forEach { descriptor ->
            validateDescriptor(descriptor, expectedEdition)
            check(ids.add(descriptor.packageId)) {
                "O índice contém o pacote duplicado ${descriptor.packageId}."
            }
        }
    }

    private fun validateDescriptor(
        descriptor: OfficialSpellPackageDescriptor,
        expectedEdition: String
    ) {
        requireSupportedEdition(expectedEdition)
        requirePackageId(descriptor.packageId)
        check(descriptor.title.isNotBlank() && descriptor.title.length <= 120) {
            "Título de pacote inválido."
        }
        check(descriptor.source.isNotBlank() && descriptor.source.length <= 120) {
            "Fonte de pacote inválida."
        }
        requireHttpsUrl(descriptor.manifestUrl)
    }

    private fun validateManifest(
        manifest: OfficialSpellPackageManifest,
        expectedEdition: String,
        expectedPackageId: String
    ) {
        check(manifest.edition == expectedEdition) { "O pacote pertence a outra edição." }
        check(manifest.packageId == expectedPackageId) {
            "O pacote pertence a outro livro/suplemento."
        }
        requirePackageId(manifest.packageId)
        check(manifest.title.isNotBlank() && manifest.title.length <= 120) {
            "Título de pacote inválido."
        }
        check(manifest.source.isNotBlank() && manifest.source.length <= 120) {
            "Fonte de pacote inválida."
        }
        check(manifest.schemaVersion in LEGACY_SCHEMA_VERSION..CURRENT_SCHEMA_VERSION) {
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
        fun readLimited(input: java.io.InputStream): String {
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
            return String(output.toByteArray(), Charsets.UTF_8)
        }

        val json = when (manifest.schemaVersion) {
            LEGACY_SCHEMA_VERSION ->
                GZIPInputStream(ByteArrayInputStream(compressed)).use { readLimited(it) }
            CURRENT_SCHEMA_VERSION ->
                ZipInputStream(ByteArrayInputStream(compressed)).use { archive ->
                    val entry = archive.nextEntry
                        ?: error("O ZIP do catálogo está vazio.")
                    check(!entry.isDirectory && entry.name == "catalog.json") {
                        "O ZIP deve conter somente o arquivo catalog.json na raiz."
                    }
                    val contents = readLimited(archive)
                    archive.closeEntry()
                    check(archive.nextEntry == null) {
                        "O ZIP contém arquivos extras não permitidos."
                    }
                    contents
                }
            else -> error("Versão de formato de catálogo incompatível.")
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

    private fun descriptorFromManifest(
        manifest: OfficialSpellPackageManifest
    ): OfficialSpellPackageDescriptor = OfficialSpellPackageDescriptor(
        packageId = manifest.packageId,
        title = manifest.title,
        source = manifest.source,
        manifestUrl = manifestUrl(manifest.edition, manifest.packageId)
    )

    private fun parseManifest(bytes: ByteArray): OfficialSpellPackageManifest =
        gson.fromJson(
            String(bytes, Charsets.UTF_8),
            OfficialSpellPackageManifest::class.java
        ) ?: error("O servidor retornou um manifesto vazio.")

    private fun installResult(
        manifest: OfficialSpellPackageManifest,
        compressedBytes: Long,
        recordCount: Int
    ) = OfficialSpellPackageInstallResult(
        edition = manifest.edition,
        packageId = manifest.packageId,
        title = manifest.title,
        version = manifest.version,
        recordCount = recordCount,
        compressedBytes = compressedBytes
    )

    private fun editionKey(edition: String): String =
        if (edition == "5.5e") "55e" else "5e"

    private fun requireSupportedEdition(edition: String) {
        require(edition == "5e" || edition == "5.5e") {
            "Edição de biblioteca não suportada: $edition"
        }
    }

    private fun requirePackageId(packageId: String) {
        require(packageId.matches(Regex("[a-z0-9][a-z0-9-]{0,63}"))) {
            "Identificador de pacote inválido: $packageId"
        }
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
                    check(total <= maxBytes) {
                        "O arquivo baixado excede o limite permitido."
                    }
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
        require(
            parsed.protocol.equals("https", ignoreCase = true) &&
                !parsed.host.isNullOrBlank()
        ) {
            "Pacotes oficiais só podem ser baixados por HTTPS."
        }
    }

    private fun sha256(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { byte ->
            "%02x".format(byte)
        }

    private fun writeAtomically(target: File, bytes: ByteArray) {
        val parent = target.parentFile ?: error("Destino sem diretório pai.")
        check(parent.exists() || parent.mkdirs()) {
            "Não foi possível criar o diretório de destino."
        }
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
