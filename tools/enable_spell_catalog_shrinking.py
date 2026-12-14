#!/usr/bin/env python3
"""Enable R8 shrinking so unused embedded D&D catalog code/data leaves the APK."""
from __future__ import annotations

import re
import sys
from pathlib import Path


PROGUARD_RULES = """# Keep Gson-backed spell/package models and persisted JSON field names.
-keepattributes Signature,*Annotation*
-keep class br.com.escudodomestre.LibrarySpell { *; }
-keep class br.com.escudodomestre.ActiveOfficialSpellPackage { *; }
-keep class br.com.escudodomestre.OfficialSpellPackage* { *; }
"""


def _find_block(source: str, name: str) -> tuple[int, int]:
    match = re.search(r"\b" + re.escape(name) + r"\s*\{", source)
    if not match:
        raise ValueError(f"Bloco Gradle '{name}' não encontrado.")

    opening = source.find("{", match.start())
    depth = 0
    quote: str | None = None
    triple = False
    escaped = False
    line_comment = False
    block_comment = False
    index = opening
    while index < len(source):
        char = source[index]
        nxt = source[index:index + 2]
        if line_comment:
            if char == "\n":
                line_comment = False
        elif block_comment:
            if nxt == "*/":
                block_comment = False
                index += 1
        elif quote:
            if triple:
                if source[index:index + 3] == quote * 3:
                    quote = None
                    triple = False
                    index += 2
            elif escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == quote:
                quote = None
        elif nxt == "//":
            line_comment = True
            index += 1
        elif nxt == "/*":
            block_comment = True
            index += 1
        elif char in ('"', "'"):
            quote = char
            triple = char == '"' and source[index:index + 3] == '"""'
            if triple:
                index += 2
        elif char == "{":
            depth += 1
        elif char == "}":
            depth -= 1
            if depth == 0:
                return opening, index + 1
        index += 1

    raise ValueError(f"Bloco Gradle '{name}' não foi fechado.")


def enable_catalog_shrinking(gradle_path: Path) -> None:
    source = gradle_path.read_text(encoding="utf-8")
    opening, end = _find_block(source, "release")
    block = source[opening:end]

    minify_pattern = re.compile(r"\b(?:isMinifyEnabled|minifyEnabled)\s*=\s*(?:true|false)\b")
    if minify_pattern.search(block):
        block = minify_pattern.sub(
            lambda match: re.sub(r"(?:true|false)$", "true", match.group(0)),
            block,
            count=1,
        )
    else:
        indent_match = re.search(r"(?m)^(\s*)release\s*\{", source)
        indent = (indent_match.group(1) if indent_match else "") + "        "
        block = block[:-1] + f"\n{indent}isMinifyEnabled = true\n" + block[-1:]

    if "proguard-rules.pro" not in block:
        indent_match = re.search(r"(?m)^(\s*)release\s*\{", source)
        indent = (indent_match.group(1) if indent_match else "") + "        "
        block = block[:-1] + (
            f'\n{indent}proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")\n'
            + block[-1:]
        )

    gradle_path.write_text(source[:opening] + block + source[end:], encoding="utf-8")

    rules_path = gradle_path.parent / "proguard-rules.pro"
    existing = rules_path.read_text(encoding="utf-8") if rules_path.exists() else ""
    missing = [line for line in PROGUARD_RULES.splitlines() if line and line not in existing]
    if missing:
        rules_path.write_text(
            existing.rstrip() + ("\n\n" if existing.strip() else "") + "\n".join(missing) + "\n",
            encoding="utf-8",
        )


def main() -> int:
    if len(sys.argv) != 2:
        raise SystemExit("Uso: enable-spell-catalog-shrinking.py app/build.gradle.kts")
    enable_catalog_shrinking(Path(sys.argv[1]))
    print("R8 habilitado; catálogos não referenciados podem ser removidos do APK.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
