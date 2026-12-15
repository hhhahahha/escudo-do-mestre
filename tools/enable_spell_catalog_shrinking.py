#!/usr/bin/env python3
"""Keep the Android release app unminified until catalog extraction is proven safe."""
from __future__ import annotations

import re
import sys
from pathlib import Path


PROGUARD_RULES = """# Reserved for a future, narrowly scoped catalog-only shrinker.
-keepattributes Signature,*Annotation*
-keep class br.com.escudodomestre.LibrarySpell { *; }
-keep class br.com.escudodomestre.ActiveOfficialSpellPackage { *; }
-keep class br.com.escudodomestre.OfficialSpellPackage* { *; }
"""


def _matching_brace(source: str, opening: int) -> int:
    depth = 0
    quote: str | None = None
    triple = False
    escaped = False
    line_comment = False
    block_comment = False
    i = opening
    while i < len(source):
        ch = source[i]
        pair = source[i:i + 2]
        if line_comment:
            if ch == "\n":
                line_comment = False
        elif block_comment:
            if pair == "*/":
                block_comment = False
                i += 1
        elif quote:
            if triple:
                if source[i:i + 3] == quote * 3:
                    quote = None
                    triple = False
                    i += 2
            elif escaped:
                escaped = False
            elif ch == "\\":
                escaped = True
            elif ch == quote:
                quote = None
        elif pair == "//":
            line_comment = True
            i += 1
        elif pair == "/*":
            block_comment = True
            i += 1
        elif ch in ('"', "'"):
            quote = ch
            triple = ch == '"' and source[i:i + 3] == '"""'
            if triple:
                i += 2
        elif ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth == 0:
                return i
        i += 1
    raise ValueError("Bloco Gradle release não foi fechado.")


def _release_block(source: str) -> tuple[int, int]:
    patterns = (
        r"\bgetByName\s*\(\s*['\"]release['\"]\s*\)\s*\{",
        r"\bcreate\s*\(\s*['\"]release['\"]\s*\)\s*\{",
        r"\brelease\s*\{",
    )
    for pattern in patterns:
        match = re.search(pattern, source)
        if match:
            opening = source.find("{", match.start(), match.end())
            return opening, _matching_brace(source, opening)
    raise ValueError("Bloco Gradle release não encontrado.")


def _remove_proguard_calls(block: str) -> str:
    while True:
        match = re.search(r"\bproguardFiles\s*\(", block)
        if not match:
            return block
        opening = block.find("(", match.start(), match.end())
        depth = 0
        quote: str | None = None
        escaped = False
        i = opening
        while i < len(block):
            ch = block[i]
            if quote:
                if escaped:
                    escaped = False
                elif ch == "\\":
                    escaped = True
                elif ch == quote:
                    quote = None
            elif ch in ('"', "'"):
                quote = ch
            elif ch == "(":
                depth += 1
            elif ch == ")":
                depth -= 1
                if depth == 0:
                    end = i + 1
                    break
            i += 1
        else:
            raise ValueError("Chamada proguardFiles não foi fechada.")
        if end < len(block) and block[end] == ";":
            end += 1
        # Remove the whole line when this call is its only content.
        line_start = block.rfind("\n", 0, match.start()) + 1
        line_end = block.find("\n", end)
        if line_end < 0:
            line_end = len(block)
        if not block[line_start:match.start()].strip() and not block[end:line_end].strip():
            end = line_end + (1 if line_end < len(block) else 0)
            start = line_start
        else:
            start = match.start()
        block = block[:start] + block[end:]


def disable_release_minification(gradle_path: Path) -> None:
    source = gradle_path.read_text(encoding="utf-8")
    opening, closing = _release_block(source)
    block = source[opening + 1:closing]

    minify = re.compile(r"\b(?:isMinifyEnabled|minifyEnabled)\s*=\s*(?:true|false)\b")
    if minify.search(block):
        block = minify.sub("isMinifyEnabled = false", block)
    else:
        block = "\n            isMinifyEnabled = false\n" + block

    block = _remove_proguard_calls(block)
    gradle_path.write_text(source[:opening + 1] + block + source[closing:], encoding="utf-8")

    # Keep the model rules available for a future isolated shrinker, but do not
    # attach them to the whole application release build.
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
        raise SystemExit("Uso: enable_spell_catalog_shrinking.py app/build.gradle.kts")
    disable_release_minification(Path(sys.argv[1]))
    print("R8 global desativado: código do aplicativo e catálogo continuam preservados.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
