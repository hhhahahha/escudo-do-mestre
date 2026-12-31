#!/usr/bin/env python3
"""Add a safe Duplicate Note action to the editor and selected-note menu."""
from __future__ import annotations

from pathlib import Path
import re
import sys


def replace_once(source: str, old: str, new: str, label: str) -> str:
    count = source.count(old)
    if count != 1:
        raise SystemExit(f"{label}: esperado exatamente 1 ponto de inserção, encontrado {count}.")
    return source.replace(old, new, 1)


def patch_main(main_path: Path) -> None:
    source = main_path.read_text(encoding="utf-8")
    if "private fun Note.createDuplicateSnapshot(" in source:
        required = (
            "fun duplicateNote(source: Note, openCopy: Boolean = false)",
            'onDuplicate = { current -> duplicateNote(current, openCopy = true) }',
            "onDuplicateNote = { source -> duplicateNote(source) }",
            'text = { Text("Duplicar nota", fontSize = 12.sp) }',
        )
        missing = [token for token in required if token not in source]
        if missing:
            raise SystemExit("Patch de duplicação parcialmente aplicado: " + ", ".join(missing))
        return

    source = replace_once(
        source,
        """    val coverGalleryCleared: Boolean = false
)


/** Small account-local bookmarks shown above the home grid and along the editor edge. */""",
        """    val coverGalleryCleared: Boolean = false
)

/**
 * Build a detached copy of a note. Every persisted identity inside the note is renewed,
 * while content, images, collected spells, links, markers and visual settings remain.
 * Roll history is intentionally not copied because it is keyed by the note ID.
 */
private fun Note.createDuplicateSnapshot(now: Long = System.currentTimeMillis()): Note {
    val duplicatedPages = pages.orEmpty().map { page ->
        val boxIds = page.boxes.orEmpty().associate { box ->
            box.id to UUID.randomUUID().toString()
        }
        page.copy(
            id = UUID.randomUUID().toString(),
            blocks = page.blocks.orEmpty().map { block ->
                block.copy(
                    id = UUID.randomUUID().toString(),
                    boxId = block.boxId.takeIf { it.isNotBlank() }?.let { oldId ->
                        boxIds[oldId] ?: oldId
                    }.orEmpty()
                )
            },
            boxes = page.boxes.orEmpty().map { box ->
                box.copy(id = boxIds[box.id] ?: UUID.randomUUID().toString())
            }
        )
    }

    val originalTitle = title.trim()
    return copy(
        id = UUID.randomUUID().toString(),
        title = if (originalTitle.isBlank()) "Cópia de nota" else "Cópia de $originalTitle",
        archived = false,
        pinned = false,
        pages = duplicatedPages,
        deletedAt = 0L,
        createdAt = now,
        updatedAt = now
    )
}

/** Small account-local bookmarks shown above the home grid and along the editor edge. */""",
        "helper to create a deep note copy",
    )

    source = replace_once(
        source,
        """    fun saveNote(updated: Note) {
        val saved = updated.copy(updatedAt = System.currentTimeMillis())
        var markersChanged = false
        splitValues(saved.markers).forEach { marker ->
            if (savedMarkers.none { it.equals(marker, ignoreCase = true) }) {
                savedMarkers.add(marker)
                markersChanged = true
            }
        }
        if (markersChanged) savedMarkers.sortBy { it.lowercase(Locale.ROOT) }
        val index = notes.indexOfFirst { it.id == saved.id }
        if (index >= 0) notes[index] = saved else notes.add(0, saved)
        persist()
    }

    fun deleteNotes(ids: Set<String>) {""",
        """    fun saveNote(updated: Note) {
        val saved = updated.copy(updatedAt = System.currentTimeMillis())
        var markersChanged = false
        splitValues(saved.markers).forEach { marker ->
            if (savedMarkers.none { it.equals(marker, ignoreCase = true) }) {
                savedMarkers.add(marker)
                markersChanged = true
            }
        }
        if (markersChanged) savedMarkers.sortBy { it.lowercase(Locale.ROOT) }
        val index = notes.indexOfFirst { it.id == saved.id }
        if (index >= 0) notes[index] = saved else notes.add(0, saved)
        persist()
    }

    fun duplicateNote(source: Note, openCopy: Boolean = false) {
        val now = System.currentTimeMillis()
        val savedOriginal = source.copy(updatedAt = now)
        val originalIndex = notes.indexOfFirst { it.id == savedOriginal.id }
        if (originalIndex >= 0) notes[originalIndex] = savedOriginal
        else notes.add(0, savedOriginal)

        val duplicate = savedOriginal.createDuplicateSnapshot(now)
        notes.add(0, duplicate)
        splitValues(duplicate.markers).forEach { marker ->
            if (savedMarkers.none { it.equals(marker, ignoreCase = true) }) savedMarkers.add(marker)
        }
        savedMarkers.sortBy { it.lowercase(Locale.ROOT) }
        showingTrash = false
        showingArchived = false
        activeMarker = null
        persist()
        if (openCopy) editingNote = duplicate
        Toast.makeText(context, "Nota duplicada com sucesso.", Toast.LENGTH_SHORT).show()
    }

    fun deleteNotes(ids: Set<String>) {""",
        "function to save the original and create its copy",
    )

    source = replace_once(
        source,
        """                onSave = { updated -> saveNote(updated); editingNote = null },
                onAutoSave = ::saveNote,
                onOpenLinked = { current, targetId ->""",
        """                onSave = { updated -> saveNote(updated); editingNote = null },
                onAutoSave = ::saveNote,
                onDuplicate = { current -> duplicateNote(current, openCopy = true) },
                onOpenLinked = { current, targetId ->""",
        "connect duplicate from the editor",
    )

    source = replace_once(
        source,
        """                onOpenNote = { editingNote = it.copy(coverScale = safeScale(it)) },
                onNewNote = { editingNote = Note() },
                onBulkApplyMarkers = ::applyMarkersToNotes,""",
        """                onOpenNote = { editingNote = it.copy(coverScale = safeScale(it)) },
                onNewNote = { editingNote = Note() },
                onDuplicateNote = { source -> duplicateNote(source) },
                onBulkApplyMarkers = ::applyMarkersToNotes,""",
        "connect duplicate from the closed-note menu",
    )

    source = replace_once(
        source,
        """    onSave: (Note) -> Unit,
    onAutoSave: (Note) -> Unit,
    onOpenLinked: (Note, String) -> Unit
) {""",
        """    onSave: (Note) -> Unit,
    onAutoSave: (Note) -> Unit,
    onDuplicate: (Note) -> Unit,
    onOpenLinked: (Note, String) -> Unit
) {""",
        "EditorScreen duplicate callback",
    )

    source = replace_once(
        source,
        """                        HorizontalDivider()
                        DropdownMenuItem(
                            leadingIcon = { Icon(Icons.Outlined.PushPin, contentDescription = null, tint = Accent) },
                            text = { Text(if (pinned) "Desafixar nota" else "Fixar nota", fontSize = 12.sp) },""",
        """                        HorizontalDivider()
                        DropdownMenuItem(
                            leadingIcon = { Text("▣", color = Accent) },
                            text = { Text("Duplicar nota", fontSize = 12.sp) },
                            onClick = {
                                showMoreMenu = false
                                keyboard?.hide()
                                onDuplicate(currentNote())
                            }
                        )
                        DropdownMenuItem(
                            leadingIcon = { Icon(Icons.Outlined.PushPin, contentDescription = null, tint = Accent) },
                            text = { Text(if (pinned) "Desafixar nota" else "Fixar nota", fontSize = 12.sp) },""",
        "duplicate item in the open-note overflow menu",
    )

    source = replace_once(
        source,
        """    onDeleteMarker: (String) -> Unit,
    onOpenNote: (Note) -> Unit,
    onNewNote: () -> Unit,
    onBulkApplyMarkers: (Set<String>, Set<String>, Boolean) -> Unit,""",
        """    onDeleteMarker: (String) -> Unit,
    onOpenNote: (Note) -> Unit,
    onNewNote: () -> Unit,
    onDuplicateNote: (Note) -> Unit,
    onBulkApplyMarkers: (Set<String>, Set<String>, Boolean) -> Unit,""",
        "NotesHome duplicate callback",
    )

    source = replace_once(
        source,
        """                            if (!showingTrash && selectedIds.size == 1) {
                                DropdownMenuItem(
                                    leadingIcon = { Text("▣", color = Accent) },
                                    text = { Text("Adicionar widget") },""",
        """                            if (!showingTrash && selectedIds.size == 1) {
                                DropdownMenuItem(
                                    leadingIcon = { Text("▣", color = Accent) },
                                    text = { Text("Duplicar nota") },
                                    onClick = {
                                        showSelectionOverflow = false
                                        selectedNotes.singleOrNull()?.let(onDuplicateNote)
                                        selectedIds.clear()
                                    }
                                )
                                DropdownMenuItem(
                                    leadingIcon = { Text("▣", color = Accent) },
                                    text = { Text("Adicionar widget") },""",
        "duplicate item in the held-note selection overflow menu",
    )

    main_path.write_text(source, encoding="utf-8")


def patch_gradle(gradle_path: Path) -> None:
    gradle = gradle_path.read_text(encoding="utf-8")
    code_pattern = r"versionCode\s*=\s*149"
    name_pattern = r'versionName\s*=\s*"2\.46"'
    if not re.search(code_pattern, gradle) or not re.search(name_pattern, gradle):
        if "versionCode = 150" in gradle and 'versionName = "2.47"' in gradle:
            return
        raise SystemExit("Gradle v2.46 não encontrado; a versão não foi alterada.")
    gradle = re.sub(code_pattern, "versionCode = 150", gradle, count=1)
    gradle = re.sub(name_pattern, 'versionName = "2.47"', gradle, count=1)
    gradle_path.write_text(gradle, encoding="utf-8")


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("Uso: duplicate-note-action-v247.py <MainActivity.kt> <app/build.gradle.kts>")
    main_path = Path(sys.argv[1])
    gradle_path = Path(sys.argv[2])
    if not main_path.is_file() or not gradle_path.is_file():
        raise SystemExit("MainActivity.kt ou app/build.gradle.kts não encontrado.")
    patch_main(main_path)
    patch_gradle(gradle_path)
    final = main_path.read_text(encoding="utf-8")
    for token in (
        "private fun Note.createDuplicateSnapshot(",
        "fun duplicateNote(source: Note, openCopy: Boolean = false)",
        'text = { Text("Duplicar nota", fontSize = 12.sp) }',
        "onDuplicate = { current -> duplicateNote(current, openCopy = true) }",
        "onDuplicateNote = { source -> duplicateNote(source) }",
    ):
        if token not in final:
            raise SystemExit(f"Duplicação de notas incompleta: {token}")
    print("EDM2.0 v2.47: duplicação de notas integrada nos dois menus; IDs internos renovados.")


if __name__ == "__main__":
    main()
