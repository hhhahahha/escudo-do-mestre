#!/usr/bin/env python3
"""Inject the JVM test for the real Kotlin catalog exporter into the extracted Android project."""
from pathlib import Path
import re
import shutil
import sys


def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("Uso: prepare-spell-export-audit-test.py PROJECT_DIR")
    project = Path(sys.argv[1]).resolve()
    gradle_file = project / "app" / "build.gradle.kts"
    if not gradle_file.is_file():
        raise SystemExit(f"Gradle app não encontrado: {gradle_file}")

    gradle = gradle_file.read_text(encoding="utf-8")
    if "junit:junit:" not in gradle and "libs.junit" not in gradle:
        anchor = re.search(r"(?m)^dependencies\\s*\\{", gradle)
        if anchor is None:
            raise SystemExit("Bloco dependencies não encontrado no app/build.gradle.kts.")
        gradle = (
            gradle[:anchor.end()]
            + '\\n    testImplementation("junit:junit:4.13.2")'
            + gradle[anchor.end():]
        )
        gradle_file.write_text(gradle, encoding="utf-8")

    source = Path(__file__).with_name("AuditedSpellSourceExportTest.kt")
    if not source.is_file():
        raise SystemExit(f"Teste Kotlin ausente: {source}")
    target = project / "app/src/test/java/br/com/escudodomestre" / source.name
    target.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, target)
    print(f"Teste JVM do exportador real preparado: {target}")


if __name__ == "__main__":
    main()
