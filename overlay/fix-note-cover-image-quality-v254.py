#!/usr/bin/env python3
"""Restore full-resolution note cover decoding while keeping thumbnail caps (v2.54)."""
from pathlib import Path
import re
import sys

MAIN_ACTIVITY = Path("app/src/main/java/br/com/escudodomestre/MainActivity.kt")
GRADLE_FILE = Path("app/build.gradle.kts")


def replace_once(source: str, old: str, new: str, label: str) -> str:
    count = source.count(old)
    if count == 0 and new in source:
        return source
    if count != 1:
        raise SystemExit(f"{label}: esperado exatamente um trecho, encontrado {count}.")
    return source.replace(old, new, 1)


def replace_in_section(source: str, start_marker: str, end_marker: str,
                       old: str, new: str, label: str) -> str:
    start = source.find(start_marker)
    if start < 0:
        raise SystemExit(f"{label}: início da seção não encontrado.")
    end = source.find(end_marker, start + len(start_marker))
    if end < 0:
        raise SystemExit(f"{label}: fim da seção não encontrado.")
    section = source[start:end]
    section = replace_once(section, old, new, label)
    return source[:start] + section + source[end:]


def patch_main_activity(source: str) -> str:
    required_after = (
        "maxDecodeSide: Int = 2048",
        "maxDecodeSide.coerceIn(256, 2048)",
        "coerceIn(256, 2048).coerceAtMost(safeMaxDecodeSide)",
    )
    if all(source.count(token) >= 2 for token in (required_after[0],)) and all(
        token in source for token in required_after[1:]
    ):
        # Idempotent check also verifies that preview-specific caps remain present.
        if "maxDecodeSide = 512" not in source or "maxDecodeSide = 384" not in source:
            raise SystemExit("Os limites das miniaturas foram alterados inesperadamente.")
        return source

    source = replace_once(
        source,
        "private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String, maxDecodeSide: Int = 768) {",
        "private fun loadCoverBitmapAsync(context: Context, view: ImageView, source: String, maxDecodeSide: Int = 2048) {",
        "Limite padrão do carregador da capa",
    )
    source = replace_once(
        source,
        "val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 768)",
        "val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 2048)",
        "Limite solicitado de decodificação da capa",
    )
    source = replace_once(
        source,
        "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 768).coerceAtMost(safeMaxDecodeSide)",
        "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 2048).coerceAtMost(safeMaxDecodeSide)",
        "Limite real de decodificação da capa",
    )

    source = replace_in_section(
        source,
        "@Composable\nprivate fun CoverImage(",
        "/** Draws the selected photo across the note page",
        "maxDecodeSide: Int = 768",
        "maxDecodeSide: Int = 2048",
        "Padrão de resolução do componente CoverImage",
    )
    source = replace_in_section(
        source,
        "private fun PaperBackgroundImageLayer(",
        "private data class PaperToneChoice",
        "maxDecodeSide: Int = 768",
        "maxDecodeSide: Int = 2048",
        "Padrão de resolução da imagem de fundo",
    )

    required = (
        "maxDecodeSide: Int = 2048",
        "val safeMaxDecodeSide = maxDecodeSide.coerceIn(256, 2048)",
        "val decodeSide = (max(view.width, view.height) * 2).coerceIn(256, 2048).coerceAtMost(safeMaxDecodeSide)",
    )
    missing = [token for token in required if token not in source]
    if missing:
        raise SystemExit("Correção de resolução incompleta: " + "; ".join(missing))
    if "maxDecodeSide = 512" not in source or "maxDecodeSide = 384" not in source:
        raise SystemExit("Os limites de memória das miniaturas não foram preservados.")
    if 'val cacheKey = "$source|$decodeSide"' not in source:
        raise SystemExit("A chave do cache não separa miniaturas de imagens em resolução completa.")
    return source


def bump_version(source: str) -> str:
    code = re.search(r"versionCode\s*=\s*(\d+)", source)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', source)
    if code and name and code.group(1) == "157" and name.group(1) == "2.54":
        return source
    if not code or not name or code.group(1) != "156" or name.group(1) != "2.53":
        raise SystemExit("Gradle não está na v2.53 esperada; versão não alterada.")
    source = re.sub(r"versionCode\s*=\s*156", "versionCode = 157", source, count=1)
    source = re.sub(r'versionName\s*=\s*"2\.53"', 'versionName = "2.54"', source, count=1)
    return source


def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("Uso: fix-note-cover-image-quality-v254.py <diretório-do-projeto>")
    project = Path(sys.argv[1])
    main_path = project / MAIN_ACTIVITY
    gradle_path = project / GRADLE_FILE
    if not main_path.is_file() or not gradle_path.is_file():
        raise SystemExit("MainActivity.kt ou app/build.gradle.kts não encontrado.")
    main_source = patch_main_activity(main_path.read_text(encoding="utf-8"))
    gradle_source = bump_version(gradle_path.read_text(encoding="utf-8"))
    main_path.write_text(main_source, encoding="utf-8")
    gradle_path.write_text(gradle_source, encoding="utf-8")
    print("EDM2.0 v2.54: capa da nota decodificada em até 2048 px; miniaturas continuam limitadas.")


if __name__ == "__main__":
    main()
