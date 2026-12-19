#!/usr/bin/env python3
"""Reduce note-image peak memory and release Android image views in EDM2.0 v2.41."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

required = (
    "maxDecodeSide: Int = 1024",
    "maxDecodeSide = 512",
    "maxDecodeSide = 384",
    "onRelease = { imageView ->",
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1024)",
    "Executors.newFixedThreadPool(1)",
    "Bitmap.Config.RGB_565",
    "object : LruCache<String, Bitmap>(1 * 1024)",
)
if all(token in source for token in required):
    print("v2.41 note-image memory safeguards already present; no changes needed.")
    raise SystemExit(0)


def replace_once(old: str, new: str, label: str) -> None:
    global source
    count = source.count(old)
    if count != 1:
        raise SystemExit(f"{label}: expected exactly 1 occurrence, found {count}.")
    source = source.replace(old, new, 1)


def replace_in_section(start_marker: str, end_marker: str, old: str, new: str, label: str, expected: int = 1) -> None:
    global source
    start = source.find(start_marker)
    if start < 0:
        raise SystemExit(f"{label}: start marker not found.")
    end = source.find(end_marker, start + len(start_marker))
    if end < 0:
        raise SystemExit(f"{label}: end marker not found.")
    section = source[start:end]
    count = section.count(old)
    if count != expected:
        raise SystemExit(f"{label}: expected {expected} occurrence(s), found {count}.")
    section = section.replace(old, new)
    source = source[:start] + section + source[end:]


# One decode worker per image category limits simultaneous full-resolution allocations.
replace_once(
    'private val coverImageExecutor = Executors.newFixedThreadPool(2) { runnable ->',
    'private val coverImageExecutor = Executors.newFixedThreadPool(1) { runnable ->',
    "Cover/inline image worker limit",
)
replace_once(
    'private val boxThumbnailExecutor = Executors.newFixedThreadPool(2) { runnable ->',
    'private val boxThumbnailExecutor = Executors.newFixedThreadPool(1) { runnable ->',
    "Box thumbnail worker limit",
)

# Keep strong bitmap caches small. ImageViews own only the currently displayed bitmap.
replace_once(
    'val maxKb = minOf(8 * 1024, (Runtime.getRuntime().maxMemory() / 32L / 1024L).toInt())',
    'val maxKb = minOf(4 * 1024, (Runtime.getRuntime().maxMemory() / 48L / 1024L).toInt())',
    "Cover bitmap cache budget",
)
replace_once(
    'object : LruCache<String, Bitmap>(maxKb.coerceAtLeast(3 * 1024)) {',
    'object : LruCache<String, Bitmap>(maxKb.coerceAtLeast(1024)) {',
    "Cover bitmap cache minimum",
)
cache_marker = 'object : LruCache<String, Bitmap>(2 * 1024) {'
cache_count = source.count(cache_marker)
if cache_count != 2:
    raise SystemExit(f"Expected two 2 MB inline/box caches, found {cache_count}.")
source = source.replace(cache_marker, 'object : LruCache<String, Bitmap>(1 * 1024) {')

# Prefer RGB_565 for JPEG photographs (no alpha channel), retaining ARGB_8888 for transparency.
replace_in_section(
    'private fun decodeCoverBitmap(',
    'private fun loadCoverBitmapAsync(',
    '    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n    var sample = 1',
    '    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '    val preferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '        Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888\n'
    '    var sample = 1',
    "Cover JPEG decode format",
)
replace_in_section(
    'private fun decodeCoverBitmap(',
    'private fun loadCoverBitmapAsync(',
    '        inPreferredConfig = Bitmap.Config.ARGB_8888',
    '        inPreferredConfig = preferredConfig',
    "Cover bitmap config",
)

replace_in_section(
    'private fun decodeInlineImageBitmap(',
    'private fun requestInlineImageAsync(',
    '    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '    val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1536)',
    '    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '    val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1024)\n'
    '    val preferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '        Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Inline decode resolution and format",
)
replace_in_section(
    'private fun decodeInlineImageBitmap(',
    'private fun requestInlineImageAsync(',
    '        inPreferredConfig = Bitmap.Config.ARGB_8888',
    '        inPreferredConfig = preferredConfig',
    "Inline bitmap config",
)

# Box previews are small; use half-size color storage for JPEG thumbnails too.
replace_in_section(
    'private fun decodeBoxThumbnail(',
    'private fun decodeSampledProfileImage(',
    '        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)\n        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null',
    '        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)\n        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '        val preferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '            Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Cloud box JPEG decode format",
)
replace_in_section(
    'private fun decodeBoxThumbnail(',
    'private fun decodeSampledProfileImage(',
    '            BitmapFactory.decodeFile(filePath, bounds)\n            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null',
    '            BitmapFactory.decodeFile(filePath, bounds)\n            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '            val preferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '                Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "File box JPEG decode format",
)
replace_in_section(
    'private fun decodeBoxThumbnail(',
    'private fun decodeSampledProfileImage(',
    '                BitmapFactory.decodeStream(it, null, bounds)\n            }\n            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null',
    '                BitmapFactory.decodeStream(it, null, bounds)\n            }\n            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null\n'
    '            val preferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '                Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Content box JPEG decode format",
)
replace_in_section(
    'private fun decodeBoxThumbnail(',
    'private fun decodeSampledProfileImage(',
    'inPreferredConfig = Bitmap.Config.ARGB_8888',
    'inPreferredConfig = preferredConfig',
    "Box thumbnail bitmap config",
    expected=3,
)

# Bound cover decoding by use case: note cards and card backgrounds are previews, not full-screen images.
replace_once(
    'private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String) {',
    'private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String, maxDecodeSide: Int = 1024) {',
    "Cover loader max-side parameter",
)
replace_once(
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 1024)',
    '    val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 1024)\n'
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(192, safeMaxDecodeSide)',
    "Cover decode cap by use case",
)

cover_start = '@Composable\nprivate fun CoverImage('
cover_end = '/** Draws the selected photo across the note page'
start = source.find(cover_start)
end = source.find(cover_end, start)
if start < 0 or end < 0:
    raise SystemExit("CoverImage composable section not found.")
cover = source[start:end]

old_signature = '    fitInside: Boolean = false\n) {'
new_signature = '    fitInside: Boolean = false,\n    maxDecodeSide: Int = 1024\n) {'
if cover.count(old_signature) != 1:
    raise SystemExit("CoverImage signature marker not found exactly once.")
cover = cover.replace(old_signature, new_signature, 1)

for old, new, expected, label in (
    ('loadCoverBitmapAsync(ctx, imageView, currentUri)', 'loadCoverBitmapAsync(ctx, imageView, currentUri, maxDecodeSide)', 1, 'Cover layout decode request'),
    ('loadCoverBitmapAsync(context, view, uri)', 'loadCoverBitmapAsync(context, view, uri, maxDecodeSide)', 2, 'Cover update decode requests'),
):
    count = cover.count(old)
    if count != expected:
        raise SystemExit(f"{label}: expected {expected} occurrence(s), found {count}.")
    cover = cover.replace(old, new)

release_anchor = '        },\n        modifier = modifier\n    )\n}'
release_block = '''        },
        onRelease = { imageView ->
            // A disposed LazyGrid card must not keep its decoded bitmap alive.
            imageView.setOnClickListener(null)
            imageView.setOnLongClickListener(null)
            imageView.setImageDrawable(null)
            imageView.setTag(R.id.cover_image_uri, null)
            imageView.setTag(R.id.cover_image_request, null)
            imageView.setTag(R.id.cover_matrix_params, null)
        },
        modifier = modifier
    )
}'''
if cover.count(release_anchor) != 1:
    raise SystemExit("CoverImage AndroidView release anchor not found exactly once.")
cover = cover.replace(release_anchor, release_block, 1)
source = source[:start] + cover + source[end:]

# Make decorative page backgrounds use a smaller bitmap than the main page image.
replace_once(
    '    centerColor: Color = Color.Transparent\n) {\n    if (uri.isBlank()) return',
    '    centerColor: Color = Color.Transparent,\n    maxDecodeSide: Int = 768\n) {\n    if (uri.isBlank()) return',
    "Paper background decode budget",
)
replace_in_section(
    '@Composable\nprivate fun PaperBackgroundImageLayer(',
    'private data class PaperToneChoice',
    '            fitInside = false,\n            modifier = Modifier.matchParentSize()',
    '            fitInside = false,\n            maxDecodeSide = maxDecodeSide,\n            modifier = Modifier.matchParentSize()',
    "Paper background passes decode budget",
)

# All note-card media are previews: smaller covers and much smaller paper-background images.
replace_in_section(
    'private fun NoteCard(',
    '@OptIn(ExperimentalLayoutApi::class)',
    '                    centerColor = notePaperColor\n',
    '                    centerColor = notePaperColor,\n                    maxDecodeSide = 384\n',
    "Note-card background preview cap",
)
replace_in_section(
    'private fun NoteCard(',
    '@OptIn(ExperimentalLayoutApi::class)',
    '                            fitInside = true,\n                            modifier = Modifier.fillMaxSize()',
    '                            fitInside = true,\n                            maxDecodeSide = 512,\n                            modifier = Modifier.fillMaxSize()',
    "List-mode cover preview cap",
)
replace_in_section(
    'private fun NoteCard(',
    '@OptIn(ExperimentalLayoutApi::class)',
    '                            fitInside = true,\n                            modifier = Modifier.fillMaxWidth().aspectRatio(coverRatio)',
    '                            fitInside = true,\n                            maxDecodeSide = 512,\n                            modifier = Modifier.fillMaxWidth().aspectRatio(coverRatio)',
    "Grid-mode cover preview cap",
)

# The editor's horizontal gallery uses thumbnails; do not decode them at full-page resolution.
replace_once(
    '                                        fitInside = true,\n                                        modifier = Modifier.size(width = 82.dp, height = 96.dp)',
    '                                        fitInside = true,\n                                        maxDecodeSide = 384,\n                                        modifier = Modifier.size(width = 82.dp, height = 96.dp)',
    "Editor gallery thumbnail cap",
)

# Avoid needless TextView relayouts when a late image result no longer matches the active spans.
replace_once(
    '''        editable.getSpans(0, editable.length, NoteInlineImageSpan::class.java)
            .filter { span ->
                span.block.image == imageSource &&
                    span.drawable.bounds.width() == targetWidth &&
                    span.drawable.bounds.height() == targetHeight
            }
            .forEach { it.setBitmap(resources, bitmap) }
        requestLayout()
        invalidate()''',
    '''        var refreshed = false
        editable.getSpans(0, editable.length, NoteInlineImageSpan::class.java)
            .filter { span ->
                span.block.image == imageSource &&
                    span.drawable.bounds.width() == targetWidth &&
                    span.drawable.bounds.height() == targetHeight
            }
            .forEach {
                it.setBitmap(resources, bitmap)
                refreshed = true
            }
        if (refreshed) {
            requestLayout()
            invalidate()
        }''',
    "Inline image reflow only when active spans changed",
)

path.write_text(source, encoding="utf-8")
print(f"v2.41 note-image memory safeguards applied to {path}")