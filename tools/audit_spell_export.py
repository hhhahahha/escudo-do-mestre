#!/usr/bin/env python3
"""Independently validate the real ZIP emitted by writeAuditedSpellSourceJsonZip."""
from __future__ import annotations

import argparse
import json
import re
import sys
import unicodedata
import zipfile
from pathlib import Path, PurePosixPath

EDITIONS = {"55e": "5.5e", "5e": "5e"}
REQUIRED = ("id", "name", "school", "castingTime", "range", "components", "duration", "classes", "description", "source")
PLACEHOLDERS = (
    "Conforme a lista de classes da fonte oficial",
    "O efeito pode ser ampliado com espaços de círculo superior; consulte",
    "consulte a regra da fonte",
)


class AuditError(ValueError):
    pass


def canonical(value: str) -> str:
    value = re.sub(r",\s*resumo(?: mecânico)? em português$", "", value.strip(), flags=re.I).strip()
    return {
        "SRD 5.1": "SRD 5.1 (2014)",
        "SRD 5.2.1": "SRD 5.2.1 (2024)",
    }.get(value, value)

def normalized(value: str) -> str:
    return "".join(c for c in unicodedata.normalize("NFD", value.casefold()) if unicodedata.category(c) != "Mn")


def read_json(archive: zipfile.ZipFile, path: str):
    try:
        return json.loads(archive.read(path).decode("utf-8"))
    except (KeyError, UnicodeDecodeError, json.JSONDecodeError) as exc:
        raise AuditError(f"JSON inválido ou ausente em {path}: {exc}") from exc


def audit_archive(path: Path) -> dict:
    report = {
        "schemaVersion": 1,
        "status": "failed",
        "publicationEligibility": "license-review-required",
        "publicationNote": "A auditoria estrutural não certifica cobertura bibliográfica nem concede direitos de redistribuição.",
        "editions": [],
        "globalErrors": [],
    }
    try:
        archive = zipfile.ZipFile(path)
    except (OSError, zipfile.BadZipFile) as exc:
        raise AuditError(f"ZIP inválido: {exc}") from exc

    with archive:
        infos = [item for item in archive.infolist() if not item.is_dir()]
        names = [item.filename for item in infos]
        if len(names) != len(set(names)):
            report["globalErrors"].append("Há caminhos ZIP duplicados.")
        for name in names:
            item = PurePosixPath(name)
            if item.is_absolute() or ".." in item.parts or "\\" in name:
                report["globalErrors"].append(f"Caminho inseguro no ZIP: {name}")

        referenced = set()
        for folder, edition in EDITIONS.items():
            index_path = f"{folder}/index.json"
            edition_audit_path = f"{folder}/audit.json"
            referenced.update((index_path, edition_audit_path))
            if index_path not in names or edition_audit_path not in names:
                report["globalErrors"].append(f"Índice/relatório ausente para D&D {edition}.")
                continue

            index = read_json(archive, index_path)
            edition_audit = read_json(archive, edition_audit_path)
            errors, warnings = [], []
            source_reports = []
            if not isinstance(index, dict) or not isinstance(edition_audit, dict):
                report["globalErrors"].append(f"Índice/relatório inválido para D&D {edition}.")
                continue
            if index.get("edition") != edition or edition_audit.get("edition") != edition:
                errors.append("Identificador de edição divergente.")
            if index.get("schemaVersion") != 1 or edition_audit.get("schemaVersion") != 1:
                errors.append("schemaVersion incompatível.")

            sources = index.get("sources")
            if not isinstance(sources, list):
                errors.append("sources não é uma lista.")
                sources = []
            if index.get("sourceCount") != len(sources) or edition_audit.get("sourceCount") != len(sources):
                errors.append("sourceCount divergente.")

            all_ids = {}
            total = 0
            for entry in sources:
                if not isinstance(entry, dict):
                    errors.append("Entrada de fonte inválida.")
                    continue
                source = entry.get("source")
                filename = entry.get("file")
                audit_filename = entry.get("auditFile")
                if not isinstance(source, str) or not source.strip():
                    errors.append("Fonte sem nome.")
                    continue
                for filename_value, suffix in ((filename, ".json"), (audit_filename, ".audit.json")):
                    if not isinstance(filename_value, str) or not filename_value.endswith(suffix):
                        errors.append(f"Nome de arquivo inválido para a fonte {source}.")
                        continue
                    relative = PurePosixPath(filename_value)
                    if relative.is_absolute() or len(relative.parts) != 1 or ".." in relative.parts:
                        errors.append(f"Caminho de fonte inseguro: {filename_value}.")
                        continue
                    referenced.add(f"{folder}/{filename_value}")

                records = read_json(archive, f"{folder}/{filename}")
                source_audit = read_json(archive, f"{folder}/{audit_filename}")
                if not isinstance(records, list) or not isinstance(source_audit, dict):
                    errors.append(f"Conteúdo inválido para a fonte {source}.")
                    continue
                if source_audit.get("source") != source:
                    errors.append(f"Relatório não corresponde à fonte {source}.")
                if entry.get("recordCount") != len(records) or source_audit.get("checkedRecords") != len(records):
                    errors.append(f"Contagem divergente para {source}.")
                for field in ("auditStatus", "errorCount", "warningCount"):
                    report_field = {"auditStatus": "status"}.get(field, field)
                    if entry.get(field) != source_audit.get(report_field):
                        errors.append(f"{field} divergente para {source}.")

                source_errors = []
                source_warnings = []
                ids_in_source = set()
                for position, spell in enumerate(records):
                    label = f"{source}[{position}]"
                    if not isinstance(spell, dict):
                        source_errors.append(f"{label}: registro não é objeto.")
                        continue
                    for field in REQUIRED:
                        if not isinstance(spell.get(field), str) or not spell[field].strip():
                            source_errors.append(f"{label}: campo {field} vazio.")
                    spell_id = spell.get("id")
                    if isinstance(spell_id, str) and spell_id:
                        if spell_id in all_ids:
                            source_errors.append(f"{label}: ID duplicado {spell_id}.")
                        else:
                            all_ids[spell_id] = label
                        ids_in_source.add(spell_id)
                        if folder == "55e" and spell_id.startswith("5e-"):
                            source_errors.append(f"{label}: ID 2014 misturado em 5.5e.")
                        if folder == "5e" and spell_id.startswith("55-"):
                            source_errors.append(f"{label}: ID 2024 misturado em 5e.")
                    level = spell.get("level")
                    if isinstance(level, bool) or not isinstance(level, int) or not 0 <= level <= 9:
                        source_errors.append(f"{label}: círculo inválido.")
                    if spell.get("custom") is True:
                        source_errors.append(f"{label}: magia personalizada exportada.")
                    if spell.get("source") != source:
                        source_errors.append(f"{label}: origem não corresponde ao arquivo.")
                    for placeholder in PLACEHOLDERS:
                        combined = " ".join(str(spell.get(key) or "") for key in ("classes", "description", "mechanics", "higher"))
                        if placeholder.casefold() in combined.casefold():
                            source_warnings.append(f"{spell.get('name') or spell_id}: placeholder editorial.")
                            break
                    if not isinstance(spell.get("mechanics"), str) or not spell["mechanics"].strip():
                        source_warnings.append(f"{spell.get('name') or spell_id}: mecânica detalhada ausente.")

                expected_status = "REPROVADO" if source_errors or source_audit.get("errorCount", 0) else (
                    "REVISAR" if source_warnings or source_audit.get("warningCount", 0) else "APROVADO"
                )
                if source_audit.get("status") not in {"APROVADO", "REVISAR", "REPROVADO"}:
                    source_errors.append(f"{source}: status de auditoria desconhecido.")
                if source_audit.get("errorCount") != sum(1 for issue in source_audit.get("issues", []) if issue.get("severity") == "ERROR"):
                    source_errors.append(f"{source}: contagem de erros inválida.")
                if source_audit.get("status") == "REPROVADO" and source_audit.get("errorCount", 0) == 0:
                    source_errors.append(f"{source}: status reprovado sem erros registrados.")
                catalog_issues = source_audit.get("issues", [])
                if not isinstance(catalog_issues, list):
                    catalog_issues = []
                    source_errors.append(f"{source}: relatório issues não é uma lista.")
                catalog_error_count = sum(
                    1 for issue in catalog_issues
                    if isinstance(issue, dict) and issue.get("severity") == "ERROR"
                )
                catalog_warning_count = sum(
                    1 for issue in catalog_issues
                    if isinstance(issue, dict) and issue.get("severity") == "WARNING"
                )
                if catalog_error_count != source_audit.get("errorCount", 0):
                    source_errors.append(f"{source}: quantidade de erros não corresponde aos detalhes.")
                if catalog_warning_count != source_audit.get("warningCount", 0):
                    source_errors.append(f"{source}: quantidade de avisos não corresponde aos detalhes.")
                combined_status = (
                    "REPROVADO" if catalog_error_count or source_errors
                    else "REVISAR" if catalog_warning_count or source_warnings
                    else "APROVADO"
                )
                source_reports.append({
                    "source": source,
                    "recordCount": len(records),
                    "uniqueIdCount": len(ids_in_source),
                    "errorCount": catalog_error_count,
                    "warningCount": catalog_warning_count,
                    "status": combined_status,
                    "catalogAuditStatus": source_audit.get("status"),
                    "catalogAuditErrorCount": catalog_error_count,
                    "catalogAuditWarningCount": catalog_warning_count,
                    "catalogIssues": catalog_issues,
                    "independentErrors": len(source_errors),
                    "independentWarnings": len(source_warnings),
                    "independentIssueDetails": source_errors + source_warnings,
                })
                errors.extend(f"{source}: {item}" for item in source_errors)
                warnings.extend(f"{source}: {item}" for item in source_warnings)
                total += len(records)

            if index.get("recordCount") != total or edition_audit.get("checkedRecords") != total:
                errors.append("Contagem total de registros divergente.")
            if edition_audit.get("errorCount") != sum(item.get("errorCount", 0) for item in edition_audit.get("sources", [])):
                errors.append("Contagem de erros do relatório agregado divergente.")
            if edition_audit.get("warningCount") != sum(item.get("warningCount", 0) for item in edition_audit.get("sources", [])):
                errors.append("Contagem de avisos do relatório agregado divergente.")

            catalog_error_count = sum(item["catalogAuditErrorCount"] for item in source_reports)
            catalog_warning_count = sum(item["catalogAuditWarningCount"] for item in source_reports)
            independent_error_count = len(errors)
            independent_warning_count = len(warnings)
            report["editions"].append({
                "edition": edition,
                "recordCount": total,
                "sourceCount": len(sources),
                "uniqueIdCount": len(all_ids),
                "errorCount": catalog_error_count,
                "warningCount": catalog_warning_count,
                "catalogAuditErrorCount": catalog_error_count,
                "catalogAuditWarningCount": catalog_warning_count,
                "independentErrorCount": independent_error_count,
                "independentWarningCount": independent_warning_count,
                "status": "REPROVADO" if catalog_error_count or independent_error_count else (
                    "REVISAR" if catalog_warning_count or independent_warning_count else "APROVADO"
                ),
                "sources": source_reports,
                "errors": errors,
                "warnings": warnings[:500],
            })

        extras = sorted(set(names) - referenced)
        if extras:
            report["globalErrors"].extend(f"Arquivo não referenciado pelos índices: {name}" for name in extras)

    report["recordCount"] = sum(item["recordCount"] for item in report["editions"])
    report["sourceCount"] = sum(item["sourceCount"] for item in report["editions"])
    report["errorCount"] = sum(item["catalogAuditErrorCount"] for item in report["editions"])
    report["warningCount"] = sum(item["catalogAuditWarningCount"] for item in report["editions"])
    report["catalogAuditErrorCount"] = sum(item["catalogAuditErrorCount"] for item in report["editions"])
    report["catalogAuditWarningCount"] = sum(item["catalogAuditWarningCount"] for item in report["editions"])
    report["independentErrorCount"] = sum(item["independentErrorCount"] for item in report["editions"]) + len(report["globalErrors"])
    report["independentWarningCount"] = sum(item["independentWarningCount"] for item in report["editions"])
    report["status"] = (
        "REPROVADO" if report["errorCount"] or report["independentErrorCount"] else
        "REVISAR" if report["warningCount"] or report["independentWarningCount"] else
        "APROVADO"
    )
    return report


def render_markdown(report: dict) -> str:
    lines = [
        "# Auditoria independente da exportação real",
        "",
        f"**Estado:** {report['status']} | **Magias:** {report['recordCount']} | **Fontes:** {report['sourceCount']} | **Erros da auditoria:** {report['catalogAuditErrorCount']} | **Erros independentes:** {report['independentErrorCount']} | **Avisos da auditoria:** {report['catalogAuditWarningCount']} | **Avisos independentes:** {report['independentWarningCount']}",
        "",
        "> Aprovação estrutural não certifica cobertura bibliográfica nem licença de redistribuição.",
        "",
    ]
    for edition in report["editions"]:
        lines += [
            f"## D&D {edition['edition']}",
            "",
            f"{edition['recordCount']} magias em {edition['sourceCount']} fontes; {edition['uniqueIdCount']} IDs únicos.",
            "",
            "| Livro/fonte | Magias | IDs únicos | Estado | Erros cat. | Avisos cat. | Erros ind. | Avisos ind. |",
            "|---|---:|---:|---|---:|---:|---:|---:|",
        ]
        for source in edition["sources"]:
            lines.append(
                f"| {source['source']} | {source['recordCount']} | {source['uniqueIdCount']} | "
                f"{source['status']} | {source['errorCount']} | {source['warningCount']} |"
            )
            for issue in source.get("catalogIssues", []):
                if isinstance(issue, dict):
                    severity = issue.get("severity", "INFO")
                    lines.append(
                        f"- [{severity}] {source['source']}: {issue.get('spellName', '')} "
                        f"({issue.get('spellId', '')}): {issue.get('message', '')}"
                    )
            for issue in source.get("independentIssueDetails", []):
                lines.append(f"- [INDEPENDENTE] {source['source']}: {issue}")
        lines.append("")
        if edition["errors"]:
            lines += ["### Erros estruturais", ""] + [f"- {item}" for item in edition["errors"][:100]]
        if edition["warnings"]:
            lines += ["### Alertas editoriais", ""] + [f"- {item}" for item in edition["warnings"][:100]]
    if report["globalErrors"]:
        lines += ["## Erros globais", ""] + [f"- {item}" for item in report["globalErrors"]]
    return "\n".join(lines).rstrip() + "\n"


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--zip", required=True, type=Path)
    parser.add_argument("--json-out", required=True, type=Path)
    parser.add_argument("--markdown-out", required=True, type=Path)
    args = parser.parse_args()
    try:
        report = audit_archive(args.zip)
    except AuditError as exc:
        print(str(exc), file=sys.stderr)
        return 2
    args.json_out.parent.mkdir(parents=True, exist_ok=True)
    args.markdown_out.parent.mkdir(parents=True, exist_ok=True)
    args.json_out.write_text(json.dumps(report, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    args.markdown_out.write_text(render_markdown(report), encoding="utf-8")
    print(render_markdown(report))
    # Findings are data, not a pipeline crash: publish the report so each book can be triaged.
    # Malformed ZIP/JSON still exits nonzero before this point.
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
