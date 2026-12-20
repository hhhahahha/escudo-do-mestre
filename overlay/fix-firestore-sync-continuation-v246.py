#!/usr/bin/env python3
"""Keep v2.46 continuation independent of the later local function declaration."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

old = "if (firebaseAuth.currentUser?.uid == uid) scheduleCloudSnapshot(uid)"
new = """if (firebaseAuth.currentUser?.uid == uid) {
                            val nextRequest = CloudSnapshotRequest(
                                uid = uid,
                                version = cloudWriteVersion.get()
                            )
                            val queueResult = cloudSnapshotRequests.trySend(nextRequest)
                            if (queueResult.isFailure && isCurrentSnapshot()) {
                                cloudSyncMessage = "Não foi possível enfileirar a próxima etapa. Os dados locais continuam salvos."
                            }
                        }"""
count = source.count(old)
if count != 1:
    raise SystemExit(f"Esperava uma referência local posterior a scheduleCloudSnapshot; encontrei {count}.")
source = source.replace(old, new, 1)

for required in (
    "cloudSnapshotRequests.trySend(nextRequest)",
    "CloudSnapshotRequest(",
    "cloudWriteVersion.get()",
):
    if required not in source:
        raise SystemExit(f"Continuação Firestore v2.46 ausente: {required}")
start = source.index("    fun pushCloudSnapshot(")
end = source.index("    fun scheduleCloudSnapshot(", start)
writer = source[start:end]
if "scheduleCloudSnapshot(uid)" in writer:
    raise SystemExit("A chamada local com declaração posterior ainda existe no writer.")

path.write_text(source, encoding="utf-8")
print("Firestore v2.46 continuation now enqueues a lightweight current-version request directly.")
