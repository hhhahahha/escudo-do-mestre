#!/usr/bin/env python3
"""Reduce note-image peak memory and release Android image views in EDM2.0 v2.41."""
from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")

required_after = (
    "private val coverImageExecutor = Executors.newSingleThreadExecutor",
    "private val boxThumbnailExecutor = Executors.newFixedThreadPool(1)",
    "maxKb.coerceAtLeast(1024)",
    "maxDecodeSide: Int = 768",
    "maxDecodeSide = 512",
    "maxDecodeSide = 384",
    "onRelease = { imageView ->",
    "Bitmap.Config.RGB_565",
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1024)",
    "var refreshed = false",
)
if all(token in source for token in required_after):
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


# v2.40 already serializes cover/inline decoding and bounds the large image caches.
# Serialize box-thumbnail decoding too, and remove the cache's 3 MB minimum on small heaps.
replace_once(
    'private val boxThumbnailExecutor = Executors.newFixedThreadPool(2) { runnable ->',
    'private val boxThumbnailExecutor = Executors.newFixedThreadPool(1) { runnable ->',
    "Box thumbnail worker limit",
)
replace_once(
    'object : LruCache<String, Bitmap>(maxKb.coerceAtLeast(3 * 1024)) {',
    'object : LruCache<String, Bitmap>(maxKb.coerceAtLeast(1024)) {',
    "Cover cache minimum budget",
)

# JPEG images do not have transparency. RGB_565 halves the pixel memory for photos;
# PNG/WebP/etc retain ARGB_8888 so transparent pixels remain correct.
replace_in_section(
    'private fun decodeBoxThumbnail(',
    '/** Store a compact square avatar',
    'inPreferredConfig = Bitmap.Config.ARGB_8888',
    'inPreferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '                Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Box thumbnail JPEG config",
    expected=3,
)
replace_in_section(
    'private fun decodeInlineImageBitmap(',
    'private fun requestInlineImageAsync(',
    'inPreferredConfig = Bitmap.Config.ARGB_8888',
    'inPreferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '            Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Inline image JPEG config",
)
replace_in_section(
    'private fun decodeCoverBitmap(',
    'private fun loadCoverBitmapAsync(',
    'inPreferredConfig = Bitmap.Config.ARGB_8888',
    'inPreferredConfig = if (bounds.outMimeType?.equals("image/jpeg", ignoreCase = true) == true)\n'
    '            Bitmap.Config.RGB_565 else Bitmap.Config.ARGB_8888',
    "Cover image JPEG config",
)

# The base cover decode is capped at 768 px by v2.40. Allow smaller per-use previews
# without changing the resolution used by the full editor or image viewer.
replace_once(
    'private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String) {',
    'private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String, maxDecodeSide: Int = 768) {',
    "Cover loader max-side parameter",
)
replace_once(
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768)',
    '    val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 768)\n'
    '    val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768).coerceAtMost(safeMaxDecodeSide)',
    "Cover decode cap by use case",
)

cover_start = '@Composable\nprivate fun CoverImage('
cover_end = '/** Draws the selected photo across the note page'
start = source.find(cover_start)
end = source.find(cover_end, start)
if start < 0 or end < 0:
    raise SystemExit("CoverImage composable section not found.")
cover = source[start:end]

replace_signature_old = '    fitInside: Boolean = false\n) {'
replace_signature_new = '    fitInside: Boolean = false,\n    maxDecodeSide: Int = 768\n) {'
if cover.count(replace_signature_old) != 1:
    raise SystemExit("CoverImage signature marker not found exactly once.")
cover = cover.replace(replace_signature_old, replace_signature_new, 1)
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
            // Release the decoded bitmap and listeners when a lazy note card is disposed.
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

# Background images in the note list are decorative previews, not full-page media.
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

# List/grid note cards are only previews: constrain covers to 512 px and paper backgrounds to 384 px.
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

# The cover-gallery strip is also thumbnails, so avoid decoding each image as a full-page image.
replace_once(
    '                                        fitInside = true,\n                                        modifier = Modifier.size(width = 82.dp, height = 96.dp)',
    '                                        fitInside = true,\n                                        maxDecodeSide = 384,\n                                        modifier = Modifier.size(width = 82.dp, height = 96.dp)',
    "Editor gallery thumbnail cap",
)

# A late image result should not force a layout pass after its span was removed from the editor.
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

missing = [token for token in required_after if token not in source]
if missing:
    raise SystemExit("Image-memory hardening incomplete: " + "; ".join(missing))

path.write_text(source, encoding="utf-8")
print(f"v2.41 note-image memory safeguards applied to {path}")
