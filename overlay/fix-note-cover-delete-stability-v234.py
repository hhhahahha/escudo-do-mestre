#!/usr/bin/env python3
"""Apply the v2.34 cover-gallery persistence and memory-safety fixes."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

# Some base APK source snapshots already contain the v2.34 safeguards. In that case,
# do not duplicate model fields, dialogs or lifecycle hooks during the overlay build.
already_applied = (
    'val coverGalleryCleared: Boolean = false' in source
    and 'val isCurrentCoverImage = activePageIndex == 0 && pages.firstOrNull()?.image == uriToView' in source
    and 'pendingCoverImageRemoval?.let { imageUri ->' in source
    and 'if (cloud.coverGalleryCleared) emptyList() else mergedGallery.ifEmpty { localGallery }' in source
    and 'TRIM_MEMORY_RUNNING_LOW' in source
    and 'cloudSnapshotBuildJob' in source
    and 'decodeSampledProfileImage' in source
)
if already_applied:
    print("v2.34 cover deletion and stability safeguards already present; no duplicate patch needed.")
    raise SystemExit(0)


def replace_once(old: str, new: str, label: str) -> None:
    global source
    count = source.count(old)
    if count != 1:
        raise SystemExit(f"{label}: esperado exatamente 1 trecho, encontrado {count}.")
    source = source.replace(old, new, 1)


# An empty gallery can mean either "legacy note" or "the user removed the last cover".
replace_once(
    '    val paperBackgroundImage: String = "",\n    // Creation time keeps the newest notes at the top without changing when edited.\n    val createdAt: Long = System.currentTimeMillis()\n)',
    '    val paperBackgroundImage: String = "",\n    // Creation time keeps the newest notes at the top without changing when edited.\n    val createdAt: Long = System.currentTimeMillis(),\n    // Distinguishes a deliberately cleared cover gallery from legacy notes not yet migrated.\n    val coverGalleryCleared: Boolean = false\n)',
    "Note model marker",
)

# Cloud serialization must not silently restore the old cover after deletion.
replace_once(
    '        val pageImage = page.image.ifBlank { if (index == 0) note.cover else "" }',
    '        val pageImage = if (index == 0 && note.coverGalleryCleared) ""\n            else page.image.ifBlank { if (index == 0) note.cover else "" }',
    "Cloud page serialization",
)
replace_once(
    '    val mergedPages = cloud.pages.orEmpty().map { cloudPage ->',
    '    val mergedPages = cloud.pages.orEmpty().mapIndexed { pageIndex, cloudPage ->',
    "Cloud page merge index",
)
replace_once(
    '            image = cloudImage ?: localPage?.image?.takeIf { it.isNotBlank() } ?: cloudPage.image,',
    '            image = if (cloud.coverGalleryCleared && pageIndex == 0) ""\n                else cloudImage ?: localPage?.image?.takeIf { it.isNotBlank() } ?: cloudPage.image,',
    "Cloud page merge removal guard",
)
replace_once(
    '    val gallery = mergedGallery.ifEmpty { localGallery }',
    '    val gallery = if (cloud.coverGalleryCleared) emptyList() else mergedGallery.ifEmpty { localGallery }',
    "Cloud gallery merge removal guard",
)
replace_once(
    '        cover = gallery.firstOrNull() ?: mergedPages.firstOrNull()?.image?.takeIf { it.isNotBlank() }\n            ?: local?.cover?.takeIf { it.isNotBlank() } ?: cloud.cover,',
    '        cover = if (cloud.coverGalleryCleared) "" else gallery.firstOrNull()\n            ?: mergedPages.firstOrNull()?.image?.takeIf { it.isNotBlank() }\n            ?: local?.cover?.takeIf { it.isNotBlank() } ?: cloud.cover,',
    "Cloud legacy cover merge removal guard",
)

# Local migration preserves an intentional deletion while still migrating old notes.
replace_once(
    '                val gallery = old.coverGallery.orEmpty().filter { it.isNotBlank() }.ifEmpty {\n                    listOf(legacyCover).filter { it.isNotBlank() }\n                }.distinct().take(MAX_COVER_GALLERY_IMAGES)',
    '                val gallery = if (old.coverGalleryCleared) emptyList() else\n                    old.coverGallery.orEmpty().filter { it.isNotBlank() }.ifEmpty {\n                        listOf(legacyCover).filter { it.isNotBlank() }\n                    }.distinct().take(MAX_COVER_GALLERY_IMAGES)',
    "Local gallery migration guard",
)
replace_once(
    '                    if (index == 0 && gallery.isNotEmpty()) page.copy(image = gallery.first())\n                    else page.copy(boxes = page.boxes.orEmpty())',
    '                    if (index == 0 && old.coverGalleryCleared) page.copy(image = "", boxes = page.boxes.orEmpty())\n                    else if (index == 0 && gallery.isNotEmpty()) page.copy(image = gallery.first())\n                    else page.copy(boxes = page.boxes.orEmpty())',
    "Local page migration guard",
)
replace_once(
    '                    cover = gallery.firstOrNull() ?: legacyCover,',
    '                    cover = if (old.coverGalleryCleared) "" else gallery.firstOrNull() ?: legacyCover,',
    "Local cover migration guard",
)

# Editor state retains the explicit deletion marker.
replace_once(
    '    var coverGallery by remember(note.id) {\n        mutableStateOf(note.coverGallery.orEmpty().filter { it.isNotBlank() }.ifEmpty {\n            listOf(pages.firstOrNull()?.image.orEmpty()).filter { it.isNotBlank() }\n        }.distinct().take(MAX_COVER_GALLERY_IMAGES))\n    }',
    '    var coverGallery by remember(note.id) {\n        mutableStateOf(if (note.coverGalleryCleared) emptyList() else\n            note.coverGallery.orEmpty().filter { it.isNotBlank() }.ifEmpty {\n                listOf(pages.firstOrNull()?.image.orEmpty()).filter { it.isNotBlank() }\n            }.distinct().take(MAX_COVER_GALLERY_IMAGES))\n    }\n    var coverGalleryCleared by remember(note.id) { mutableStateOf(note.coverGalleryCleared) }\n    var pendingCoverImageRemoval by remember(note.id) { mutableStateOf<String?>(null) }',
    "Editor cover gallery state",
)
replace_once(
    '        val safeGallery = (coverGallery.ifEmpty { listOf(pages.firstOrNull()?.image.orEmpty()).filter { it.isNotBlank() } })\n            .filter { it.isNotBlank() }.distinct().take(MAX_COVER_GALLERY_IMAGES)',
    '        val safeGallery = (if (coverGallery.isEmpty() && !coverGalleryCleared) {\n            listOf(pages.firstOrNull()?.image.orEmpty()).filter { it.isNotBlank() }\n        } else coverGallery).filter { it.isNotBlank() }.distinct().take(MAX_COVER_GALLERY_IMAGES)',
    "Current note gallery source",
)
replace_once(
    '                image = if (index == 0 && safeGallery.isNotEmpty()) safeGallery.first() else page.image',
    '                image = when {\n                    index == 0 && coverGalleryCleared -> ""\n                    index == 0 && safeGallery.isNotEmpty() -> safeGallery.first()\n                    else -> page.image\n                }',
    "Current note first page image",
)
replace_once(
    '            cover = safeGallery.firstOrNull() ?: first.image,\n            coverGallery = safeGallery,',
    '            cover = if (coverGalleryCleared) "" else safeGallery.firstOrNull() ?: first.image,\n            coverGallery = safeGallery,\n            coverGalleryCleared = coverGalleryCleared,',
    "Current note cover fields",
)
replace_once(
    'LaunchedEffect(title, pages, coverGallery, selectedLinks, markerSnapshot, pinned, archived, paperTone, paperStyle, paperTexture, paperBackgroundImage, imageAdjusting, showInlineImageSizeDialog)',
    'LaunchedEffect(title, pages, coverGallery, coverGalleryCleared, selectedLinks, markerSnapshot, pinned, archived, paperTone, paperStyle, paperTexture, paperBackgroundImage, imageAdjusting, showInlineImageSizeDialog)',
    "Autosave observes gallery deletion marker",
)

# New cover/gallery images reset the deletion marker.
replace_once(
    '                            coverGallery = (listOf(privateCopy) + coverGallery.filterNot { it == privateCopy }).take(MAX_COVER_GALLERY_IMAGES)\n                            pendingCaretAfterReset = -1',
    '                            coverGallery = (listOf(privateCopy) + coverGallery.filterNot { it == privateCopy }).take(MAX_COVER_GALLERY_IMAGES)\n                            coverGalleryCleared = false\n                            pendingCaretAfterReset = -1',
    "Single cover picker clears deletion marker",
)
replace_once(
    '                    coverGallery = limited\n                    if (firstUri != null && pages.isNotEmpty()) {',
    '                    coverGallery = limited\n                    if (limited.isNotEmpty()) coverGalleryCleared = false\n                    if (firstUri != null && pages.isNotEmpty()) {',
    "Gallery picker clears deletion marker",
)
replace_once(
    '                                coverGallery = (listOf(localUri) + coverGallery.filterNot { it == localUri }).take(MAX_COVER_GALLERY_IMAGES)\n                                Toast.makeText(context, "Imagem definida como capa.", Toast.LENGTH_SHORT).show()',
    '                                coverGallery = (listOf(localUri) + coverGallery.filterNot { it == localUri }).take(MAX_COVER_GALLERY_IMAGES)\n                                coverGalleryCleared = false\n                                Toast.makeText(context, "Imagem definida como capa.", Toast.LENGTH_SHORT).show()',
    "Dropped cover clears deletion marker",
)
replace_once(
    '            coverGallery = gallery.distinct().take(MAX_COVER_GALLERY_IMAGES)\n        }',
    '            coverGallery = gallery.distinct().take(MAX_COVER_GALLERY_IMAGES)\n            coverGalleryCleared = false\n        }',
    "Adjusted cover clears deletion marker",
)

# Recognize the first page's image even if a legacy note's gallery list is out of sync.
start_token = '                            if (coverGallery.contains(uriToView)) {'
start = source.find(start_token)
if start < 0:
    raise SystemExit("Image viewer gallery menu block not found.")
open_brace = source.find("{", start)
depth = 0
end = None
for index in range(open_brace, len(source)):
    if source[index] == "{":
        depth += 1
    elif source[index] == "}":
        depth -= 1
        if depth == 0:
            end = index + 1
            break
if end is None:
    raise SystemExit("Image viewer gallery menu block has unbalanced braces.")
old_block = source[start:end]
first_item = old_block.find("                                DropdownMenuItem(")
second_item = old_block.find("                                DropdownMenuItem(", first_item + 1)
if first_item < 0 or second_item < 0:
    raise SystemExit("Could not isolate set-cover menu item.")
set_cover_item = old_block[first_item:second_item]
set_cover_item = set_cover_item.replace(
    '                                        coverGallery = reordered.distinct().take(MAX_COVER_GALLERY_IMAGES)',
    '                                        coverGallery = reordered.distinct().take(MAX_COVER_GALLERY_IMAGES)\n                                        coverGalleryCleared = false',
    1,
)
new_block = '''                            val isCurrentCoverImage = activePageIndex == 0 && pages.firstOrNull()?.image == uriToView
                            val isCoverGalleryImage = coverGallery.contains(uriToView) || isCurrentCoverImage
                            if (isCoverGalleryImage) {
                                if (coverGallery.contains(uriToView)) {
'''
new_block += set_cover_item
new_block += '''                                }
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Outlined.DeleteOutline, contentDescription = null, tint = Danger) },
                                    text = { Text(if (isCurrentCoverImage) "Excluir imagem da capa" else "Remover da galeria", fontSize = 12.sp) },
                                    onClick = {
                                        imageOverflowExpanded = false
                                        pendingCoverImageRemoval = uriToView
                                    }
                                )
                            }'''
source = source[:start] + new_block + source[end:]

# Confirm removal, then synchronously clear page 1 so autosave cannot restore the image.
viewer_end = '    val boxTarget = boxDialogTarget'
if source.count(viewer_end) != 1:
    raise SystemExit("Image viewer closing anchor not found exactly once.")
removal_dialog = '''    pendingCoverImageRemoval?.let { imageUri ->
        AlertDialog(
            onDismissRequest = { pendingCoverImageRemoval = null },
            title = { Text("Excluir imagem da capa?", color = Ink) },
            text = {
                Text(
                    "A imagem será removida da capa e da galeria desta nota. O arquivo original será preservado caso esteja sendo usado em outro lugar.",
                    color = Muted
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    pendingCoverImageRemoval = null
                    val isPrimaryCover = pages.firstOrNull()?.image == imageUri || coverGallery.firstOrNull() == imageUri
                    val remaining = coverGallery.filterNot { it == imageUri }
                    coverGallery = remaining
                    coverGalleryCleared = remaining.isEmpty()
                    if (isPrimaryCover && pages.isNotEmpty()) {
                        val replacement = remaining.firstOrNull().orEmpty()
                        val firstPageId = pages[0].id
                        pages = pages.toMutableList().also { list ->
                            list[0] = list[0].copy(
                                image = replacement,
                                imageScale = 1f,
                                imageOffsetX = 0f,
                                imageOffsetY = 0f,
                                imageAspectRatio = if (replacement.isBlank()) 1.7778f else list[0].imageAspectRatio
                            )
                        }
                        if (replacement.isNotBlank()) {
                            val appContext = context.applicationContext
                            coverImageExecutor.execute {
                                val ratio = readImageAspectRatio(appContext, Uri.parse(replacement))
                                coverImageMainHandler.post {
                                    val currentIndex = pages.indexOfFirst { it.id == firstPageId }
                                    if (currentIndex >= 0 && pages[currentIndex].image == replacement) {
                                        pages = pages.toMutableList().also { list ->
                                            list[currentIndex] = list[currentIndex].copy(imageAspectRatio = ratio)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (viewingImageUri == imageUri) viewingImageUri = null
                    viewingFloatingImageId = null
                    imageOverflowExpanded = false
                }) { Text("Excluir", color = Danger) }
            },
            dismissButton = {
                TextButton(onClick = { pendingCoverImageRemoval = null }) { Text("Cancelar", color = Muted) }
            },
            containerColor = Panel,
            titleContentColor = Ink,
            textContentColor = Ink
        )
    }

'''
source = source.replace(viewer_end, removal_dialog + viewer_end, 1)

# Bound concurrent decodes and bitmap caches to reduce peak heap usage on mobile devices.
replace_once(
    'private val coverImageExecutor = Executors.newFixedThreadPool(3)',
    'private val coverImageExecutor = Executors.newFixedThreadPool(2) { runnable ->\n    Thread(runnable, "escudo-cover-image").apply {\n        isDaemon = true\n        priority = Thread.NORM_PRIORITY - 1\n    }\n}',
    "Cover image executor bound",
)
cache_count = source.count('object : LruCache<String, Bitmap>(4 * 1024) {')
if cache_count != 2:
    raise SystemExit(f"Expected two 4 MB bitmap caches, found {cache_count}.")
source = source.replace('object : LruCache<String, Bitmap>(4 * 1024) {', 'object : LruCache<String, Bitmap>(2 * 1024) {')
replace_once(
    'private val coverBitmapCache: LruCache<String, Bitmap> by lazy {\n    val maxKb = minOf(16 * 1024, (Runtime.getRuntime().maxMemory() / 16L / 1024L).toInt())',
    'private val coverBitmapCache: LruCache<String, Bitmap> by lazy {\n    val maxKb = minOf(8 * 1024, (Runtime.getRuntime().maxMemory() / 32L / 1024L).toInt())',
    "Cover bitmap cache budget",
)
replace_once(
    '    val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 2048)',
    '    val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1536)',
    "Inline image decode cap",
)
replace_once(
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(320, 1440)',
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 1024)',
    "Cover image decode cap",
)
replace_once(
    '    // A 1440px\n    // ceiling is ample for the full-screen viewer while reducing peak RAM.',
    '    // A 1024px\n    // ceiling is ample for the full-screen viewer while reducing peak RAM.',
    "Cover image decode comment",
)
replace_once(
    'private val imageAspectRatioCache: LruCache<String, Float> by lazy {\n    object : LruCache<String, Float>(256) {}',
    'private val imageAspectRatioCache: LruCache<String, Float> by lazy {\n    object : LruCache<String, Float>(128) {}',
    "Image ratio cache bound",
)

# Avoid full-resolution profile decodes for 256/512px avatars.
helper_anchor = 'private fun encodeProfilePhoto(context: Context, uriString: String): String? = runCatching {'
helper = '''private fun decodeSampledProfileImage(context: Context, uri: Uri, maxSide: Int): Bitmap? = runCatching {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
    var sample = 1
    while (max(bounds.outWidth, bounds.outHeight) / sample > maxSide) sample *= 2
    val options = BitmapFactory.Options().apply {
        inSampleSize = sample.coerceAtLeast(1)
        inPreferredConfig = Bitmap.Config.ARGB_8888
    }
    context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) }
}.getOrNull()

'''
replace_once(helper_anchor, helper + helper_anchor, "Sampled profile image helper")
profile_decode = '    val source = context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) }\n        ?: return null'
if source.count(profile_decode) != 2:
    raise SystemExit(f"Expected two full-size profile decodes, found {source.count(profile_decode)}.")
source = source.replace(profile_decode, '    val source = decodeSampledProfileImage(context, uri, 768) ?: return null', 1)
replace_once(
    profile_decode,
    '    val source = decodeSampledProfileImage(context, uri, 2048) ?: return null',
    "Profile crop bounded decode",
)

# Only decode cloud photos up to the maximum size that is uploaded.
replace_once(
    '    while (max(bounds.outWidth, bounds.outHeight) / sample > CLOUD_IMAGE_MAX_SIDE * 2) sample *= 2',
    '    while (max(bounds.outWidth, bounds.outHeight) / sample > CLOUD_IMAGE_MAX_SIDE) sample *= 2',
    "Cloud image decode cap",
)

# Cancel previous full-notebook media encoding when a newer autosave arrives.
replace_once(
    '    var cloudWriteJob by remember { mutableStateOf<Job?>(null) }',
    '    var cloudWriteJob by remember { mutableStateOf<Job?>(null) }\n    var cloudSnapshotBuildJob by remember { mutableStateOf<Job?>(null) }',
    "Cloud snapshot job state",
)
replace_once(
    '        cloudWriteVersion.incrementAndGet()\n        cloudWriteJob?.cancel()\n        activeAppName = appName',
    '        cloudWriteVersion.incrementAndGet()\n        cloudWriteJob?.cancel()\n        cloudSnapshotBuildJob?.cancel()\n        activeAppName = appName',
    "Account switch cancels cloud encoding",
)
replace_once(
    '            cloudWriteVersion.incrementAndGet()\n            cloudWriteJob?.cancel()\n            cloudUserId = auth.currentUser?.uid',
    '            cloudWriteVersion.incrementAndGet()\n            cloudWriteJob?.cancel()\n            cloudSnapshotBuildJob?.cancel()\n            cloudUserId = auth.currentUser?.uid',
    "Auth change cancels cloud encoding",
)
replace_once(
    '    ) {\n        val userRoot = firestore.collection("users").document(uid)\n        val notesCollection = userRoot.collection("notes")\n        appScope.launch {',
    '    ): Job {\n        val userRoot = firestore.collection("users").document(uid)\n        val notesCollection = userRoot.collection("notes")\n        return appScope.launch {',
    "Cloud snapshot returns cancellable job",
)
replace_once(
    '        cloudWriteJob?.cancel()\n        cloudWriteJob = appScope.launch {\n            delay(1_100)\n            if (version == cloudWriteVersion.get() && firebaseAuth.currentUser?.uid == uid) {\n                pushCloudSnapshot(uid, localNotes, localMarkers, version)\n            }\n        }',
    '        cloudWriteJob?.cancel()\n        cloudSnapshotBuildJob?.cancel()\n        cloudWriteJob = appScope.launch {\n            delay(2_200)\n            if (version == cloudWriteVersion.get() && firebaseAuth.currentUser?.uid == uid) {\n                cloudSnapshotBuildJob = pushCloudSnapshot(uid, localNotes, localMarkers, version)\n            }\n        }',
    "Cloud snapshot debounce and cancellation",
)
replace_once(
    '''                localNotes.mapIndexedNotNull { index, note ->
                    val json = gson.toJson(noteForCloud(context, note))
                    if (json.toByteArray(Charsets.UTF_8).size <= 800_000) {
                        note.id to mapOf(
                            "json" to json,
                            "position" to index,
                            "updatedAt" to System.currentTimeMillis()
                        )
                    } else null
                }''',
    '''                localNotes.mapIndexedNotNull { index, note ->
                    runCatching {
                        val json = gson.toJson(noteForCloud(context, note))
                        if (json.toByteArray(Charsets.UTF_8).size <= 800_000) {
                            note.id to mapOf(
                                "json" to json,
                                "position" to index,
                                "updatedAt" to System.currentTimeMillis()
                            )
                        } else null
                    }.getOrNull()
                }''',
    "Cloud snapshot guards individual note encoding",
)
replace_once(
    '                                    "Sincronização concluída, mas $oversizedCount ficha(s) excedem o limite da nuvem."',
    '                                    "Sincronização concluída, mas $oversizedCount ficha(s) não puderam ser sincronizadas por tamanho ou mídia inválida."',
    "Cloud sync error message",
)
replace_once(
    '                cloudSyncMessage = "Sincronizando. $oversizedCount ficha(s) são grandes demais para a nuvem."',
    '                cloudSyncMessage = "Sincronizando. $oversizedCount ficha(s) excedem o limite ou têm mídia inválida."',
    "Cloud sync progress message",
)

# Release bitmap caches when Android reports memory pressure.
trim_anchor = '    override fun onNewIntent(intent: Intent) {'
trim_code = '''    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= android.content.ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW) {
            synchronized(coverBitmapCache) { coverBitmapCache.evictAll() }
            synchronized(inlineImageCache) { inlineImageCache.evictAll() }
            synchronized(boxThumbnailCache) { boxThumbnailCache.evictAll() }
            synchronized(imageAspectRatioCache) { imageAspectRatioCache.evictAll() }
        }
    }

'''
replace_once(trim_anchor, trim_code + trim_anchor, "Activity memory trim hook")

path.write_text(source, encoding="utf-8")
print(f"v2.34 fixes applied to {path}")
