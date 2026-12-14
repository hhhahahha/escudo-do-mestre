# Gerador de pacotes de magias por livro/suplemento

O gerador cria um pacote independente a partir de uma lista JSON de objetos `LibrarySpell` já extraídos e auditados. Ele não consulta livros, não copia texto protegido e não inventa fichas.

Exemplo:

```bash
python3 tools/build_spell_package.py \
  --input-json /caminho/catalogo-auditado.json \
  --edition 5.5e \
  --package-id xanathars-guide-2024 \
  --title "Xanathar's Guide to Everything" \
  --source "Xanathar's Guide to Everything" \
  --version 1.0.0
```

O comando cria ou atualiza:

- `packages/spells/55e/index.json` ou `packages/spells/5e/index.json`;
- um diretório por fonte, com `manifest.json`;
- um diretório por versão, com `catalog.json.gz` e seu manifesto de cópia local.

O índice existente é preservado e recebe apenas a entrada do pacote criado/atualizado. Cada versão publicada é imutável: reutilizar a mesma versão com conteúdo diferente é rejeitado. Para alterar o conteúdo, informe uma nova versão.

Validações aplicadas: campos mínimos do modelo `LibrarySpell`, círculo 0–9, IDs não vazios e únicos, mesma fonte em todos os registros, ausência de magias personalizadas, separação dos prefixos de IDs 2014/2024 e limites de tamanho. O GZIP usa timestamp zero para gerar o mesmo hash quando a entrada não muda.

Antes de gerar o pacote, exporte somente os registros da fonte escolhida e conclua sua revisão mecânica. Não coloque o catálogo inteiro da edição em um pacote de suplemento.

## Exportação dos catálogos auditados no aplicativo

Em **Configurações → Gerenciar pacotes de magias → Exportar JSONs por livro**, o aplicativo abre o seletor de arquivos do Android e grava um ZIP com os catálogos incorporados:

```text
55e/
  index.json
  <fonte>.json
5e/
  index.json
  <fonte>.json
```

Cada arquivo `<fonte>.json` é um array JSON de objetos `LibrarySpell`, pronto para ser usado como entrada de `build_spell_package.py`. Os índices registram os nomes de fonte, aliases encontrados e a quantidade de registros. Os arquivos são ordenados de forma estável por círculo e nome.

A exportação lê somente `baseSpellCatalog(edition)`: não inclui magias personalizadas nem pacotes externos instalados. O ZIP é criado localmente no dispositivo e não publica nada automaticamente. Antes de transformar uma exportação em pacote público, confirme a licença e os direitos de redistribuição daquela fonte; a presença de uma magia no catálogo do aplicativo não concede esses direitos.


## Auditoria real da exportação por fonte na CI

O workflow executa um teste JVM que chama diretamente `writeAuditedSpellSourceJsonZip` no catálogo Kotlin já compilado. O teste grava um ZIP temporário e confere as duas edições, índices, arquivos por fonte, contagens, homogeneidade da origem, campos obrigatórios, IDs e exclusão das magias personalizadas.

Em seguida, `tools/audit_spell_export.py` lê os JSONs reais e sinaliza IDs duplicados ou de outra edição, campos incompletos, nomes coincidentes em fontes diferentes (possíveis reimpressões/variantes), placeholders e mecânicas ausentes. Coincidência de nome gera alerta, nunca exclusão automática.

A CI guarda somente o relatório JSON/Markdown como artefato. O ZIP completo não é anexado nem publicado como pacote. A auditoria estrutural não substitui a conferência de cobertura nem a revisão de licença de cada publicação.
