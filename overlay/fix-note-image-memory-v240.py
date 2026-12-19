#!/usr/bin/env python3
"""Apply conservative image-memory limits to the note editor."""

from pathlib import Path
import sys

path = Path(sys.argv[1])
source = path.read_text(encoding="utf-8")


def replace_once(old: str, new: str, label: str) -> None:
    global source
    old_count = source.count(old)
    new_count = source.count(new)
    if old_count == 1:
        source = source.replace(old, new, 1)
    elif old_count == 0 and new_count == 1:
        return
    else:
        raise SystemExit(
            f"{label}: esperado exatamente um trecho antigo ou novo; "
            f"encontrados antigo={old_count}, novo={new_count}."
        )


def replace_twice(old: str, new: str, label: str) -> None:
    global source
    old_count = source.count(old)
    new_count = source.count(new)
    if old_count == 2:
        source = source.replace(old, new)
    elif old_count == 0 and new_count == 2:
        return
    else:
        raise SystemExit(
            f"{label}: esperado exatamente dois caches antigos ou novos; "
            f"encontrados antigo={old_count}, novo={new_count}."
        )


required_before = (
    "override fun onTrimMemory(level: Int)",
    "private val coverImageExecutor = Executors.newFixedThreadPool(2)",
    "object : LruCache<String, Bitmap>(2 * 1024) {",
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1536)",
    "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 1024)",
)
required_after = (
    "private val coverImageExecutor = Executors.newSingleThreadExecutor",
    "object : LruCache<String, Bitmap>(1 * 1024) {",
    "val maxKb = minOf(4 * 1024, (Runtime.getRuntime().maxMemory() / 64L / 1024L).toInt())",
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1024)",
    "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768)",
    "object : LruCache<String, Float>(96) {}",
    "decodeSampledProfileImage(context, uri, 512)",
    "decodeSampledProfileImage(context, uri, 1024)",
)

if all(token in source for token in required_after):
    print("v2.40 note image-memory limits already applied.")
    raise SystemExit(0)

missing = [token for token in required_before if token not in source]
if missing:
    raise SystemExit("A base v2.34 image-memory safeguard is missing: " + "; ".join(missing))

# Allow only one bitmap decode at a time, limiting the peak memory from overlapping decodes.
replace_once(
    "private val coverImageExecutor = Executors.newFixedThreadPool(2)",
    "private val coverImageExecutor = Executors.newSingleThreadExecutor",
    "Image decode executor",
)

# Halve the thumbnail/inline bitmap cache budgets.
replace_twice(
    "object : LruCache<String, Bitmap>(2 * 1024) {",
    "object : LruCache<String, Bitmap>(1 * 1024) {",
    "Bitmap caches",
)

# Reduce the full cover cache from 8 MB to 4 MB and scale it against a smaller heap share.
replace_once(
    "val maxKb = minOf(8 * 1024, (Runtime.getRuntime().maxMemory() / 32L / 1024L).toInt())",
    "val maxKb = minOf(4 * 1024, (Runtime.getRuntime().maxMemory() / 64L / 1024L).toInt())",
    "Cover bitmap cache budget",
)

# Bound full-page and inline image decode dimensions.
replace_once(
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1536)",
    "val requestedMaxSide = max(targetWidth, targetHeight).coerceIn(72, 1024)",
    "Inline image decode cap",
)
replace_once(
    "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 1024)",
    "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768)",
    "Cover image decode cap",
)

# Keep small profile/crop images from being decoded at unnecessarily high resolutions.
replace_once(
    "private val imageAspectRatioCache: LruCache<String, Float> by lazy {\n    object : LruCache<String, Float>(128) {}",
    "private val imageAspectRatioCache: LruCache<String, Float> by lazy {\n    object : LruCache<String, Float>(96) {}",
    "Image ratio cache",
)
replace_once(
    "decodeSampledProfileImage(context, uri, 768)",
    "decodeSampledProfileImage(context, uri, 512)",
    "Profile image decode cap",
)
replace_once(
    "decodeSampledProfileImage(context, uri, 2048)",
    "decodeSampledProfileImage(context, uri, 1024)",
    "Profile crop decode cap",
)

missing_after = [token for token in required_after if token not in source]
if missing_after:
    raise SystemExit("Image-memory hardening incomplete: " + "; ".join(missing_after))

path.write_text(source, encoding="utf-8")
print("v2.40 note image-memory limits applied.")
