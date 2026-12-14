private data class OfficialSpellPackageSettingsEntry(
    val descriptor: OfficialSpellPackageDescriptor,
    val installedVersion: String?
)

@Composable
fun OfficialSpellPackageSettingsDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var exportBusy by remember { mutableStateOf(false) }
    var exportMessage by remember {
        mutableStateOf("Exporte um JSON separado para cada livro ou suplemento auditado.")
    }
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/zip")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                exportBusy = true
                exportMessage = "Preparando os catálogos por fonte..."
                val result = runCatching {
                    withContext(Dispatchers.IO) {
                        val output = context.contentResolver.openOutputStream(uri)
                            ?: error("Não foi possível abrir o arquivo escolhido.")
                        output.use { writeAuditedSpellSourceJsonZip(it) }
                    }
                }
                exportMessage = result.fold(
                    onSuccess = { summaries ->
                        "Exportado: " + summaries.joinToString(" • ") { summary ->
                            "D&D ${summary.edition}: ${summary.sourceCount} fontes, ${summary.recordCount} magias, ${summary.errorCount} erros, ${summary.warningCount} avisos"
                        }
                    },
                    onFailure = { failure ->
                        "Falha na exportação: ${failure.message ?: "erro inesperado"}"
                    }
                )
                exportBusy = false
            }
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Pacotes oficiais de magias", color = SpellInk) },
        text = {
            Column(
                Modifier
                    .fillMaxWidth()
                    .heightIn(max = 560.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "Cada livro e suplemento é um pacote independente. Você pode instalar, atualizar ou remover uma fonte sem baixar ou apagar as demais.",
                    color = SpellMuted,
                    fontSize = 12.sp
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SpellCardColor)
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            "Exportar magias auditadas",
                            color = SpellInk,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                        Text(
                            "Gera um ZIP com um arquivo JSON por livro/fonte, separado entre D&D 5.5e (2024) e D&D 5e (2014). Magias personalizadas e pacotes baixados não entram na exportação.",
                            color = SpellMuted,
                            fontSize = 11.sp,
                            lineHeight = 15.sp
                        )
                        Button(
                            onClick = {
                                exportLauncher.launch("magias-auditadas-por-fonte.zip")
                            },
                            enabled = !exportBusy,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SpellGold,
                                contentColor = SpellBg
                            )
                        ) {
                            Text(
                                if (exportBusy) "Exportando..." else "Exportar JSONs por livro",
                                fontSize = 11.sp
                            )
                        }
                        Text(
                            exportMessage,
                            color = if (exportBusy) SpellGold else SpellMuted,
                            fontSize = 10.sp,
                            lineHeight = 14.sp
                        )
                        Text(
                            "A exportação é local. Revise a licença de cada fonte antes de redistribuir seus arquivos.",
                            color = SpellMuted,
                            fontSize = 9.sp,
                            lineHeight = 13.sp
                        )
                    }
                }
                OfficialSpellPackageEditionSettings(edition = "5.5e")
                OfficialSpellPackageEditionSettings(edition = "5e")
                Text(
                    "As magias personalizadas ficam separadas e não são apagadas ao remover um pacote oficial.",
                    color = SpellMuted,
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Fechar", color = SpellGold) }
        },
        containerColor = SpellPanel,
        titleContentColor = SpellInk,
        textContentColor = SpellInk
    )
}

@Composable
private fun OfficialSpellPackageEditionSettings(edition: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var entries by remember(edition) {
        mutableStateOf<List<OfficialSpellPackageSettingsEntry>>(emptyList())
    }
    var loading by remember(edition) { mutableStateOf(false) }
    var message by remember(edition) {
        mutableStateOf("Carregando a lista de livros e suplementos...")
    }

    val refreshPackages: () -> Unit = {
        scope.launch {
            loading = true
            val availableResult = runCatching {
                withContext(Dispatchers.IO) {
                    OfficialSpellPackageStore.availablePackages(edition)
                }
            }
            val installed = withContext(Dispatchers.IO) {
                OfficialSpellPackageStore.installedPackages(context, edition)
            }
            val installedById = installed.associateBy { it.descriptor.packageId }
            val available = availableResult.getOrDefault(emptyList())
            val merged = (available + installed.map { it.descriptor })
                .distinctBy { it.packageId }
                .sortedBy { it.title.lowercase() }

            entries = merged.map { descriptor ->
                OfficialSpellPackageSettingsEntry(
                    descriptor = descriptor,
                    installedVersion = installedById[descriptor.packageId]?.installedVersion
                )
            }
            message = when {
                availableResult.isSuccess && entries.isEmpty() ->
                    "Ainda não há pacotes publicados para esta edição."
                availableResult.isSuccess ->
                    "Cada fonte pode ser gerenciada separadamente."
                entries.isNotEmpty() ->
                    "Sem conexão com o índice. Pacotes já instalados continuam disponíveis."
                else ->
                    "Não foi possível carregar o índice. O catálogo incorporado continua disponível."
            }
            loading = false
        }
    }

    LaunchedEffect(context, edition) {
        refreshPackages()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SpellCardColor)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "D&D $edition",
                    color = SpellInk,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
                Spacer(Modifier.weight(1f))
                TextButton(
                    onClick = { refreshPackages() },
                    enabled = !loading
                ) {
                    Text("Atualizar lista", color = SpellGold, fontSize = 10.sp)
                }
            }
            Text(message, color = SpellMuted, fontSize = 11.sp, lineHeight = 15.sp)
            if (loading) {
                Text("Consultando livros e suplementos...", color = SpellGold, fontSize = 10.sp)
            }
            if (entries.isEmpty()) {
                Text(
                    "Os pacotes aparecerão aqui conforme cada livro for publicado em arquivo próprio.",
                    color = SpellMuted,
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )
            } else {
                entries.forEach { entry ->
                    OfficialSpellPackageCard(
                        edition = edition,
                        entry = entry,
                        onChanged = { refreshPackages() }
                    )
                }
            }
        }
    }
}

@Composable
private fun OfficialSpellPackageCard(
    edition: String,
    entry: OfficialSpellPackageSettingsEntry,
    onChanged: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val descriptor = entry.descriptor
    var installedVersion by remember(descriptor.packageId, entry.installedVersion) {
        mutableStateOf(entry.installedVersion)
    }
    var busy by remember(descriptor.packageId) { mutableStateOf(false) }
    var message by remember(descriptor.packageId, entry.installedVersion) {
        mutableStateOf(
            entry.installedVersion?.let { "Instalado: v$it. Disponível offline." }
                ?: "Não instalado."
        )
    }
    var showRemoveConfirmation by remember(descriptor.packageId) {
        mutableStateOf(false)
    }

    fun failureMessage(failure: Exception): String {
        val detail = failure.message.orEmpty()
        return when {
            detail.contains("HTTP 404", ignoreCase = true) ||
                detail.contains("Not Found", ignoreCase = true) ->
                "Este pacote ainda não foi publicado."
            detail.contains("SHA-256", ignoreCase = true) ->
                "O pacote foi rejeitado pela verificação de integridade. A versão instalada foi preservada."
            else -> "Não foi possível concluir: ${detail.ifBlank { "erro inesperado" }}"
        }
    }

    fun checkUpdates() {
        scope.launch {
            busy = true
            message = "Consultando a versão publicada..."
            try {
                val result = OfficialSpellPackageStore.checkForUpdates(
                    context = context,
                    edition = edition,
                    descriptor = descriptor
                )
                installedVersion = result.installedVersion
                message = when {
                    !result.updateAvailable ->
                        "v${result.availableVersion} já está atualizado."
                    result.installedVersion == null ->
                        "v${result.availableVersion} disponível (${result.recordCount} magias)."
                    else ->
                        "Atualização v${result.availableVersion} disponível. Instalado: v${result.installedVersion}."
                }
            } catch (failure: Exception) {
                message = failureMessage(failure)
            } finally {
                busy = false
            }
        }
    }

    fun downloadPackage() {
        scope.launch {
            busy = true
            message = "Baixando e validando somente este pacote..."
            try {
                val result = OfficialSpellPackageStore.downloadAndInstall(
                    context = context,
                    expectedEdition = edition,
                    descriptor = descriptor
                )
                val verified = withContext(Dispatchers.IO) {
                    OfficialSpellPackageStore.load(context, edition)
                }
                check(verified != null) {
                    "O pacote foi instalado, mas nenhum catálogo válido foi reaberto."
                }
                installedVersion = result.version
                message = "v${result.version} instalado: ${result.recordCount} magias offline."
                onChanged()
            } catch (failure: Exception) {
                message = failureMessage(failure)
            } finally {
                busy = false
            }
        }
    }

    fun removePackage() {
        scope.launch {
            busy = true
            message = "Removendo somente este livro/suplemento..."
            try {
                withContext(Dispatchers.IO) {
                    OfficialSpellPackageStore.remove(context, edition, descriptor.packageId)
                }
                installedVersion = null
                message = "Pacote removido. Os demais pacotes e as magias personalizadas foram preservados."
                onChanged()
            } catch (failure: Exception) {
                message = failureMessage(failure)
            } finally {
                busy = false
                showRemoveConfirmation = false
            }
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = SpellRaised)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    descriptor.title,
                    color = SpellInk,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    installedVersion?.let { "v$it instalado" } ?: "não instalado",
                    color = if (installedVersion != null) SpellGold else SpellMuted,
                    fontSize = 9.sp
                )
            }
            Text(
                "Fonte: ${descriptor.source}",
                color = SpellMuted,
                fontSize = 10.sp
            )
            Text(message, color = SpellMuted, fontSize = 10.sp, lineHeight = 14.sp)
            if (busy) {
                Text("Operação em andamento...", color = SpellGold, fontSize = 9.sp)
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Button(
                    onClick = { downloadPackage() },
                    enabled = !busy,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SpellGold,
                        contentColor = SpellBg
                    )
                ) { Text("Baixar", fontSize = 10.sp, maxLines = 1) }
                Button(
                    onClick = { checkUpdates() },
                    enabled = !busy,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SpellPanel,
                        contentColor = SpellInk
                    )
                ) { Text("Verificar", fontSize = 10.sp, maxLines = 1) }
                Button(
                    onClick = { showRemoveConfirmation = true },
                    enabled = !busy && installedVersion != null,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SpellPanel,
                        contentColor = SpellRed,
                        disabledContainerColor = SpellPanel,
                        disabledContentColor = SpellMuted
                    )
                ) { Text("Remover", fontSize = 10.sp, maxLines = 1) }
            }
        }
    }

    if (showRemoveConfirmation) {
        AlertDialog(
            onDismissRequest = { if (!busy) showRemoveConfirmation = false },
            title = { Text("Remover pacote?", color = SpellInk) },
            text = {
                Text(
                    "Somente ${descriptor.title} de D&D $edition será removido. Os outros livros e suplementos permanecem instalados. Suas magias personalizadas não serão alteradas.",
                    color = SpellMuted
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { removePackage() },
                    enabled = !busy
                ) { Text("Remover", color = SpellRed) }
            },
            dismissButton = {
                TextButton(
                    onClick = { showRemoveConfirmation = false },
                    enabled = !busy
                ) { Text("Cancelar", color = SpellMuted) }
            },
            containerColor = SpellPanel
        )
    }
}
