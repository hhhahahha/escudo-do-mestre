# Formato e ciclo de vida dos pacotes oficiais de magia

**Estado:** a PR #48 inicia o gerenciador por pacote. A estrutura de publicação e o armazenamento local foram separados por edição e por fonte. O primeiro pacote publicado é o conjunto SRD 5.2.1 para D&D 5.5e; ainda não há pacote 2014 nem pacotes individuais de suplementos publicados nesta árvore.

## Organização exigida

A hierarquia é sempre **edição → livro/suplemento → versão → catálogo**. Nunca agrupar todos os livros de uma edição em um único arquivo GZIP.

```text
packages/spells/
├── 55e/
│   ├── index.json
│   ├── srd-5-2-1/
│   │   ├── manifest.json
│   │   ├── README.md
│   │   └── 1.0.0/catalog.json.gz
│   └── <id-do-livro-ou-suplemento>/
│       ├── manifest.json
│       └── <versao>/catalog.json.gz
└── 5e/
    ├── index.json
    ├── phb-2014/
    │   ├── manifest.json
    │   └── <versao>/catalog.json.gz
    └── <id-do-suplemento>/
        ├── manifest.json
        └── <versao>/catalog.json.gz
```

- `55e` representa D&D 5.5e (2024).
- `5e` representa D&D 5e (2014).
- Cada `packageId` identifica uma fonte individual e é único dentro da edição.
- Livro básico e cada suplemento são pacotes separados.
- Uma publicação adaptada para ambas as edições só pode ter dois pacotes se as fichas 2014 e 2024 tiverem sido conferidas separadamente.
- O arquivo `index.json` lista somente pacotes realmente publicados. Não listar um pacote como disponível antes de seu manifesto e catálogo existirem.

## Índice por edição

Exemplo real resumido:

```json
{
  "edition": "5.5e",
  "schemaVersion": 1,
  "packages": [
    {
      "packageId": "srd-5-2-1",
      "title": "Regras básicas — SRD 5.2.1",
      "source": "SRD 5.2.1",
      "manifestUrl": "https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/55e/srd-5-2-1/manifest.json"
    }
  ]
}
```

Cada entrada contém:
- `packageId`: slug minúsculo estável, com letras, números e hífens.
- `title`: nome exibido ao usuário, normalmente o título do livro/suplemento.
- `source`: fonte bibliográfica associada aos registros do pacote.
- `manifestUrl`: URL HTTPS do manifesto daquele pacote, não de toda a edição.

O índice tem `edition`, `schemaVersion` e `packages`. IDs duplicados, URLs inseguras, edição divergente ou quantidade excessiva de entradas invalidam o índice.

## Manifesto por livro/suplemento

Cada pasta de fonte contém seu próprio `manifest.json`. Os campos obrigatórios são:

| Campo | Regra |
|---|---|
| `edition` | `5e` ou `5.5e`, conforme a edição do pacote |
| `packageId` | Deve coincidir com o ID da pasta e do índice |
| `title` | Título do livro/suplemento |
| `source` | Nome da fonte dos registros |
| `version` | Versão editorial do pacote |
| `schemaVersion` | Esquema de dados suportado; atualmente 1 |
| `recordCount` | Quantidade exata de registros |
| `compressedBytes` | Tamanho exato do GZIP |
| `sha256` | SHA-256 hexadecimal dos bytes compactados |
| `packageUrl` | URL HTTPS do GZIP versionado |

O conteúdo descompactado é um array JSON de objetos compatíveis com `LibrarySpell`. O hash é calculado sobre o arquivo GZIP antes da descompactação.

## Exportação local dos dados auditados

A tela **Configurações → Gerenciar pacotes de magias** oferece a ação **Exportar JSONs por livro**. O aplicativo gera um ZIP local com a estrutura `55e/` e `5e/`; em cada edição há um `index.json` e um array JSON separado para cada valor canônico de `LibrarySpell.source`.

O exportador:
- lê somente o catálogo auditado incorporado de cada edição;
- agrupa registros pela obra/fonte e conserva os rótulos originais em `sourceAliases` no índice;
- normaliza o campo `source` dos registros para o nome canônico do grupo, compatível com o gerador de pacotes;
- exclui magias personalizadas e pacotes externos baixados;
- ordena registros por círculo e nome e grava entradas ZIP com data fixa.

A exportação é feita no dispositivo e não publica arquivos automaticamente. **Não publique um pacote de livro comercial apenas porque ele aparece no catálogo ou no ZIP.** Confirme a licença e os direitos de redistribuição da fonte antes de enviar seus registros ao repositório. O gerador de pacotes continua exigindo uma entrada JSON já revisada e homogênea.

### Relatórios de auditoria incluídos no ZIP

Para cada edição, `audit.json` apresenta o resultado agregado. Cada fonte possui um arquivo `<slug>.audit.json` com a lista de achados daquela fonte, e o `index.json` aponta para esse relatório.

- **ERRO:** campo obrigatório vazio, círculo fora de 0–9, ID repetido no catálogo da edição ou prefixo de ID incompatível com a edição.
- **AVISO:** nomes normalizados repetidos dentro da mesma fonte, que podem indicar reimpressões, variantes ou duplicatas a revisar.
- **APROVADO:** nenhuma ocorrência mecânica encontrada nas verificações implementadas.
- **REVISAR:** não há erros mecânicos, mas existem avisos.
- **REPROVADO:** existe ao menos um erro mecânico.

O relatório é uma auditoria estrutural automatizada, não uma confirmação de fidelidade às regras oficiais, completude de um livro ou autorização de redistribuição. Os achados precisam ser revisados antes de gerar/publicar um pacote.

## Instalação e armazenamento local

O aplicativo mantém um diretório e um ponteiro ativo para cada fonte:

```text
filesDir/official_spell_packages/
  55e/
    srd-5-2-1/
      1.0.0/
        manifest.json
        catalog.json.gz
      active.json
    <packageId>/
      <version>/
      active.json
  5e/
    <packageId>/
      <version>/
      active.json
```

A Biblioteca sempre mantém o catálogo incorporado e soma a ele todos os pacotes válidos instalados da edição selecionada. Isso é necessário porque um pacote individual (como o SRD ou um suplemento) não necessariamente contém todas as magias da edição; instalar um pacote jamais pode fazer as outras magias desaparecerem. As fichas repetidas são reconciliadas pela deduplicação já existente. Magias personalizadas continuam nos armazenamentos locais `custom_spells_5e` e `custom_spells_55e`, sem serem gravadas nos pacotes oficiais.

## Atualização e remoção independentes

Para cada livro/suplemento:
1. Baixar o manifesto por HTTPS e conferir edição, ID, fonte, versão e esquema.
2. Baixar somente o GZIP daquela fonte.
3. Conferir tamanho e SHA-256.
4. Descompactar e validar quantidade, IDs únicos e ausência de registros personalizados.
5. Gravar os arquivos da versão nova.
6. Trocar apenas o `active.json` daquele pacote com `AtomicFile`.
7. Invalidar o cache da edição para recarregar a união de pacotes instalados.

Uma falha mantém o ponteiro anterior. Remover um pacote apaga apenas seu diretório; os demais livros, suplementos e magias personalizadas permanecem intactos.

## Publicação atual

- D&D 5.5e: `packages/spells/55e/index.json`.
- D&D 5e 2014: `packages/spells/5e/index.json` (sem pacotes publicados ainda).
- Pacote disponível: `srd-5-2-1`, v1.0.0, 338 registros SRD existentes no catálogo, 346.181 bytes compactados.
- O conteúdo SRD atual não declara cobertura integral do Livro do Jogador 2024.
- Livros e suplementos adicionais serão publicados em diretórios próprios após auditoria e exportação dos registros da fonte correspondente.
