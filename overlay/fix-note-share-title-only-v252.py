#!/usr/bin/env python3
"""Add a title-only note-sharing option for inline boxes (EDM2.0 v2.52)."""
from pathlib import Path
import re
import sys

MAIN_ACTIVITY = Path("app/src/main/java/br/com/escudodomestre/MainActivity.kt")
GRADLE_FILE = Path("app/build.gradle.kts")

SHARE_BLOCK = r'''private fun buildNoteShareText(note: Note, boxesTitleOnly: Boolean = false): String = buildString {
    append(note.title.ifBlank { "Nota sem título" })
    val markers = splitValues(note.markers)
    if (markers.isNotEmpty()) append("\n\nMarcadores: ").append(markers.joinToString(", "))
    normalizePages(note).forEachIndexed { index, page ->
        append("\n\n--- Página ").append(index + 1).append(" ---\n")
        val boxesById = page.boxes.orEmpty().associateBy { it.id }
        val orderedContent = buildString {
            page.blocks.orEmpty().forEach { block ->
                when (block.kind) {
                    "image" -> if (!boxesTitleOnly) append("\n[Imagem do conteúdo anexada]\n")
                    "box" -> boxesById[block.boxId]?.let { box ->
                        append("\n▣ ").append(box.title.ifBlank { "Caixa" })
                        if (!boxesTitleOnly && box.text.isNotBlank()) append("\n").append(box.text)
                        if (!boxesTitleOnly && box.image.isNotBlank()) append("\n[Imagem anexada]")
                        append("\n")
                    }
                    else -> append(block.text)
                }
            }
        }.ifBlank { page.body }.trim()
        if (orderedContent.isNotBlank()) append(orderedContent)
        page.boxes.orEmpty().filterNot { box -> page.blocks.orEmpty().any { it.kind == "box" && it.boxId == box.id } }.forEach { box ->
            if (box.title.isNotBlank() || (!boxesTitleOnly && (box.text.isNotBlank() || box.image.isNotBlank()))) {
                append("\n\n▣ ").append(box.title.ifBlank { "Caixa" })
                if (!boxesTitleOnly && box.text.isNotBlank()) append("\n").append(box.text)
                if (!boxesTitleOnly && box.image.isNotBlank()) append("\n[Imagem anexada]")
            }
        }
        if (!boxesTitleOnly) {
            val imageCount = (if (index == 0 && note.coverGallery.orEmpty().isNotEmpty()) note.coverGallery.size
                else if (page.image.ifBlank { if (index == 0) note.cover else "" }.isNotBlank()) 1 else 0) +
                page.blocks.orEmpty().count { it.kind == "image" && it.image.isNotBlank() } +
                page.boxes.orEmpty().count { it.image.isNotBlank() } +
                if (index == 0 && note.paperBackgroundImage.orEmpty().isNotBlank()) 1 else 0
            if (imageCount > 0) {
                if (orderedContent.isNotBlank()) append("\n")
                append("[").append(imageCount).append(if (imageCount == 1) " imagem anexada]" else " imagens anexadas]")
            }
        }
    }
    append("\n\nCompartilhado pelo ESCUDO DO MESTRE")
}

/** Let the user choose between the complete note and a text-only list of box titles. */
private fun shareNotesWithOtherApps(context: Context, notes: List<Note>) {
    if (notes.isEmpty()) return
    val options = arrayOf(
        "Compartilhar conteúdo completo (texto e imagens)",
        "Compartilhar somente títulos das caixinhas (texto)"
    )
    android.app.AlertDialog.Builder(context)
        .setTitle(if (notes.size == 1) "Compartilhar nota" else "Compartilhar notas")
        .setItems(options) { _, selected ->
            launchNoteShareWithOtherApps(context, notes, boxesTitleOnly = selected == 1)
        }
        .setNegativeButton("Cancelar", null)
        .show()
}

/** Use Android's native share sheet; file copying and attachment preparation stay off the UI thread. */
private fun launchNoteShareWithOtherApps(context: Context, notes: List<Note>, boxesTitleOnly: Boolean) {
    if (notes.isEmpty()) return
    val appContext = context.applicationContext
    boxImageCopyExecutor.execute {
        val prepared = runCatching {
            cleanupExpiredSharedImages(appContext)
            val imageUris = mutableListOf<Uri>()
            val noteTexts = mutableListOf<String>()
            var imageIndex = 0
            notes.forEach { note ->
                noteTexts += buildNoteShareText(note, boxesTitleOnly = boxesTitleOnly)
                if (!boxesTitleOnly) {
                    collectNoteShareImages(note).forEach { image ->
                        val uri = copyNoteImageForSharing(appContext, image.source, imageIndex++)
                            ?: error("Não foi possível preparar ${image.label.lowercase()} para compartilhar.")
                        imageUris += uri
                    }
                }
            }
            val subject = if (notes.size == 1) notes.first().title.ifBlank { "Nota do ESCUDO DO MESTRE" }
                else "${notes.size} notas do ESCUDO DO MESTRE"
            val sharedText = noteTexts.joinToString("\n\n====================\n\n")
            val sendIntent = when (imageUris.size) {
                0 -> Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, sharedText)
                }
                1 -> Intent(Intent.ACTION_SEND).apply {
                    type = "image/*"
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, sharedText)
                    putExtra(Intent.EXTRA_STREAM, imageUris.first())
                    clipData = android.content.ClipData.newUri(appContext.contentResolver, subject, imageUris.first())
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                else -> Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                    type = "image/*"
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, sharedText)
                    putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(imageUris))
                    val clip = android.content.ClipData.newUri(appContext.contentResolver, subject, imageUris.first())
                    imageUris.drop(1).forEach { clip.addItem(android.content.ClipData.Item(it)) }
                    clipData = clip
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
            }
            Intent.createChooser(sendIntent, "Compartilhar nota")
        }
        coverImageMainHandler.post {
            prepared.onSuccess { chooser ->
                runCatching { context.startActivity(chooser) }
                    .onFailure { error ->
                        Toast.makeText(context, "Não foi possível abrir o compartilhamento: ${error.message ?: "erro"}", Toast.LENGTH_LONG).show()
                    }
            }.onFailure { error ->
                Toast.makeText(context, "Não foi possível compartilhar a nota: ${error.message ?: "erro"}", Toast.LENGTH_LONG).show()
            }
        }
    }
}

'''

def patch_main_activity(source: str) -> str:
    marker = "private fun buildNoteShareText(note: Note): String = buildString {"
    end_marker = "/** Share one inline box independently, attaching its original image when present. */"
    if "boxesTitleOnly: Boolean" in source and "Compartilhar somente títulos das caixinhas (texto)" in source:
        return source
    start = source.find(marker)
    end = source.find(end_marker, start)
    if start < 0 or end < 0:
        raise SystemExit("Bloco de compartilhamento de notas não encontrado; arquivo não foi alterado.")
    return source[:start] + SHARE_BLOCK + source[end:]

def bump_version(gradle_source: str) -> str:
    code = re.search(r"versionCode\s*=\s*(\d+)", gradle_source)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', gradle_source)
    if code and name and code.group(1) == "155" and name.group(1) == "2.52":
        return gradle_source
    if not code or not name or code.group(1) != "154" or name.group(1) != "2.51":
        raise SystemExit("Gradle não está na v2.51 esperada; versão não alterada.")
    gradle_source = re.sub(r"versionCode\s*=\s*154", "versionCode = 155", gradle_source, count=1)
    gradle_source = re.sub(r'versionName\s*=\s*"2\.51"', 'versionName = "2.52"', gradle_source, count=1)
    return gradle_source

def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("Uso: fix-note-share-title-only-v252.py <diretório-do-projeto>")
    project = Path(sys.argv[1])
    main_path = project / MAIN_ACTIVITY
    gradle_path = project / GRADLE_FILE
    if not main_path.is_file() or not gradle_path.is_file():
        raise SystemExit("MainActivity.kt ou app/build.gradle.kts não encontrado.")
    main_source = patch_main_activity(main_path.read_text(encoding="utf-8"))
    gradle_source = bump_version(gradle_path.read_text(encoding="utf-8"))
    main_path.write_text(main_source, encoding="utf-8")
    gradle_path.write_text(gradle_source, encoding="utf-8")
    print("EDM2.0 v2.52: compartilhamento de notas com opção de enviar somente títulos das caixinhas.")

if __name__ == "__main__":
    main()
