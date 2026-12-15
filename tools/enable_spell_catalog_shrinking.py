#!/usr/bin/env python3
"""Keep release bytecode unminified until catalog extraction is independently verified."""
from __future__ import annotations

import re
import sys
from pathlib import Path


def disable_release_minification(gradle_path: Path) -> None:
    source = gradle_path.read_text(encoding="utf-8")
    patterns = (
        r"(getByName\s*\(\s*['\"]release['\"]\s*\)\s*\{)",
        r"(create\s*\(\s*['\"]release['\"]\s*\)\s*\{)",
        r"(release\s*\{)",
    )
    match = next((re.search(pattern, source) for pattern in patterns if re.search(pattern, source)), None)
    if not match:
        raise SystemExit("Bloco Gradle release não encontrado.")
    start = match.end()
    depth = 1
    end = start
    while end < len(source) and depth:
        if source[end] == "{":
            depth += 1
        elif source[end] == "}":
            depth -= 1
        end += 1
    if depth:
        raise SystemExit("Bloco Gradle release não foi fechado.")
    block = source[start:end - 1]
    minify = re.compile(r"(?m)^[ \t]*(?:isMinifyEnabled|minifyEnabled)\s*=\s*(?:true|false)\s*$")
    if minify.search(block):
        block = minify.sub("            isMinifyEnabled = false", block, count=1)
    else:
        block = "\n            isMinifyEnabled = false\n" + block
    block = re.sub(
        r"(?m)^[ \t]*proguardFiles\([^\n]*\)\s*\n?",
        "",
        block,
    )
    gradle_path.write_text(source[:start] + block + source[end - 1:], encoding="utf-8")


def main() -> int:
    if len(sys.argv) != 2:
        raise SystemExit("Uso: keep_release_unminified.py app/build.gradle.kts")
    disable_release_minification(Path(sys.argv[1]))
    print("R8 desativado temporariamente para preservar a inicialização do aplicativo.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
