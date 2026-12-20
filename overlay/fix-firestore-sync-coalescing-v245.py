#!/usr/bin/env python3
"""Prevent cancelled Firestore Tasks from becoming an unbounded offline write queue."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

# Firebase Tasks are not cancelled when the coroutine waiting for them is cancelled.
# Keep the current mutation inside a NonCancellable section until Firestore acknowledges it.
if "import kotlinx.coroutines.NonCancellable" not in source:
    anchor = "import kotlinx.coroutines.Job"
    if source.count(anchor) != 1:
        raise SystemExit("Import de Job não encontrado de forma única.")
    source = source.replace(anchor, anchor + "\nimport kotlinx.coroutines.NonCancellable", 1)
if "import kotlinx.coroutines.channels.Channel" not in source:
    anchor = "import kotlinx.coroutines.NonCancellable"
    source = source.replace(anchor, anchor + "\nimport kotlinx.coroutines.channels.Channel", 1)

# A conflated queue retains at most one pending snapshot while one acknowledged write
# is in flight. New autosaves replace the pending snapshot rather than spawning writers.
if "private data class CloudSnapshotRequest(" not in source:
    anchor = "/** Small account-local bookmarks shown above the home grid and along the editor edge. */\ndata class QuickRibbonNote("
    if source.count(anchor) != 1:
        raise SystemExit("Ponto de inserção de CloudSnapshotRequest não encontrado.")
    model = """\nprivate data class CloudSnapshotRequest(\n    val uid: String,\n    val version: Long\n)\n\n"""
    source = source.replace(anchor, model + anchor, 1)

if "val cloudSnapshotRequests = remember { Channel<CloudSnapshotRequest>(Channel.CONFLATED) }" not in source:
    anchor = "    val cloudWriteVersion = remember { AtomicLong(0L) }\n"
    if source.count(anchor) != 1:
        raise SystemExit("Versão de sincronização não encontrada.")
    source = source.replace(anchor, anchor + "    val cloudSnapshotRequests = remember { Channel<CloudSnapshotRequest>(Channel.CONFLATED) }\n    val latestCloudNotes = rememberUpdatedState(notes)\n    val latestCloudMarkers = rememberUpdatedState(savedMarkers)\n", 1)

old_cancel = "        cloudSnapshotBuildJob?.cancel()\n"
count = source.count(old_cancel)
if count != 3:
    raise SystemExit(f"Esperava 3 cancelamentos perigosos do writer; encontrei {count}.")
source = source.replace(old_cancel, "")
old_state = "    var cloudSnapshotBuildJob by remember { mutableStateOf<Job?>(null) }\n"
if source.count(old_state) != 1:
    raise SystemExit("Estado antigo cloudSnapshotBuildJob não encontrado.")
source = source.replace(old_state, "", 1)

replacements = [
    (
        "                    notesCollection.document(note.id).set(payload).awaitFirestoreTask()",
        "                    withContext(NonCancellable) {\n                        notesCollection.document(note.id).set(payload).awaitFirestoreTask()\n                    }",
    ),
    (
        "                    deleteBatch.commit().awaitFirestoreTask()",
        "                    withContext(NonCancellable) { deleteBatch.commit().awaitFirestoreTask() }",
    ),
]
for old, new in replacements:
    if source.count(old) != 1:
        raise SystemExit(f"Chamada de escrita Firestore não encontrada de forma única: {old}")
    source = source.replace(old, new, 1)

old_metadata = """                userRoot.collection("metadata").document("main").set(
                    mapOf(
                        "markersJson" to gson.toJson(localMarkers),
                        "updatedAt" to System.currentTimeMillis()
                    )
                ).awaitFirestoreTask()"""
new_metadata = """                withContext(NonCancellable) {
                    userRoot.collection("metadata").document("main").set(
                        mapOf(
                            "markersJson" to gson.toJson(localMarkers),
                            "updatedAt" to System.currentTimeMillis()
                        )
                    ).awaitFirestoreTask()
                }"""
if source.count(old_metadata) != 1:
    raise SystemExit("Gravação de metadados Firestore não encontrada de forma única.")
source = source.replace(old_metadata, new_metadata, 1)

start_marker = "    fun scheduleCloudSnapshot(uid: String, immediate: Boolean = false) {"
end_marker = "    LaunchedEffect(cloudUserId, activeAppName, notesLoaded) {"
if source.count(start_marker) != 1:
    raise SystemExit("Função scheduleCloudSnapshot não encontrada de forma única.")
start = source.index(start_marker)
end = source.index(end_marker, start)
if end < 0:
    raise SystemExit("Ponto de inserção do worker não encontrado.")
replacement = """    fun scheduleCloudSnapshot(uid: String, immediate: Boolean = false) {
        val version = cloudWriteVersion.incrementAndGet()
        // Cancel only the debounce timer. The active Firestore Task must finish before
        // the writer can release its mutex; queued snapshots are conflated to the latest.
        cloudWriteJob?.cancel()
        cloudWriteJob = appScope.launch {
            if (!immediate) delay(700)
            if (version == cloudWriteVersion.get() && firebaseAuth.currentUser?.uid == uid) {
                val request = CloudSnapshotRequest(uid = uid, version = version)
                val result = cloudSnapshotRequests.trySend(request)
                if (result.isFailure && version == cloudWriteVersion.get()) {
                    cloudSyncMessage = "Não foi possível enfileirar a sincronização. Os dados locais continuam salvos."
                }
            }
        }
    }

    LaunchedEffect(cloudSnapshotRequests) {
        for (request in cloudSnapshotRequests) {
            if (request.version != cloudWriteVersion.get() || firebaseAuth.currentUser?.uid != request.uid) {
                continue
            }
            // Keep the conflated queue lightweight: only copy the current notebook when
            // this request reaches the front, never while an older write is still waiting.
            val localNotes = latestCloudNotes.value.toList()
            val localMarkers = latestCloudMarkers.value.toList()
            pushCloudSnapshot(request.uid, localNotes, localMarkers, request.version).join()
        }
    }

"""
source = source[:start] + replacement + source[end:]

for forbidden in ("cloudSnapshotBuildJob", "cloudSnapshotBuildJob?.cancel()"):
    if forbidden in source:
        raise SystemExit(f"Estado/cancelamento antigo permaneceu: {forbidden}")
for required in (
    "Channel<CloudSnapshotRequest>(Channel.CONFLATED)",
    "val latestCloudNotes = rememberUpdatedState(notes)",
    "val latestCloudMarkers = rememberUpdatedState(savedMarkers)",
    "withContext(NonCancellable) {",
    "val localNotes = latestCloudNotes.value.toList()",
    "val localMarkers = latestCloudMarkers.value.toList()",
    "pushCloudSnapshot(request.uid, localNotes, localMarkers, request.version).join()",
    "val result = cloudSnapshotRequests.trySend(request)",
):
    if required not in source:
        raise SystemExit(f"Proteção de sincronização v2.45 ausente: {required}")

path.write_text(source, encoding="utf-8")
print("Sincronização Firestore v2.45: Task in-flight não é abandonada; snapshots pendentes são coalescidos e um único worker aguarda cada confirmação.")
