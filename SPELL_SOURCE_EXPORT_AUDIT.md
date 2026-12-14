# Auditoria e exportação real dos catálogos por fonte

A CI prepara um teste JVM que chama diretamente `writeAuditedSpellSourceJsonZip` no catálogo Kotlin executado em runtime. O teste lê o ZIP gerado, confere os índices 5.5e/5e, os JSONs por fonte, contagens, IDs únicos, edição, níveis, campos obrigatórios, homogeneidade da fonte e exclusão de magias personalizadas.

Em seguida, `tools/audit_spell_export.py` realiza uma auditoria independente sobre cada JSON real. Nomes repetidos em fontes diferentes são apenas alertas de possíveis reimpressões/variantes: nenhuma ficha é removida automaticamente. Placeholders e campos mecânicos vazios também são sinalizados para revisão editorial.

A CI guarda somente `report.json` e `report.md` no artefato `EDM2.0-AUDITORIA-CATALOGOS-POR-FONTE`. O ZIP completo é temporário e não é publicado em `packages/spells/`. A exportação local pelo aplicativo continua disponível.

A aprovação estrutural não certifica a cobertura integral do livro, a conferência de cada regra com a publicação original nem direitos de redistribuição. Cada fonte exige revisão de licença própria.
