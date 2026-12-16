# Formato e ciclo de vida das bibliotecas opcionais de magia

**Formato da candidata 2.39:** pacotes ZIP schema 2, independentes por livro/suplemento e edição. O leitor continua aceitando GZIP schema 1 para instalações antigas.

## Objetivo e separação

O APK mantém interface, modelos, pesquisa e leitor de pacotes, mas não deve manter o catálogo oficial completo como fallback. O usuário baixa somente as fontes que pretende usar. Sem pacotes D&D instalados, o aplicativo continua funcional e a Biblioteca informa que falta instalar um livro em Configurações.

A hierarquia é **edição → livro/suplemento → versão → pacote**. Nunca misturar registros 2014 e 2024 no mesmo pacote, nem agrupar livros diferentes em um catálogo só.

```text
packages/spells/
├── 55e/
│   ├── index.json
│   └── srd-5-2-1/
│       ├── manifest.json
│       ├── 1.0.0/catalog.json.gz   # legado, schema 1
│       └── 1.0.1/
│           ├── manifest.json
│           └── catalog.zip         # atual, schema 2
└── 5e/
    └── index.json                  # edição 2014, independente
```

## ZIP schema 2

Cada arquivo `catalog.zip` contém exatamente um arquivo na raiz:

```text
catalog.zip
└── catalog.json
```

O `catalog.json` é um array UTF-8 de objetos `LibrarySpell`. Não incluir pastas extras, relatórios, executáveis, caminhos absolutos ou outros arquivos no pacote.

O manifesto por livro/suplemento declara:

| Campo | Significado |
|---|---|
| `edition` | `5e` ou `5.5e` |
| `packageId` | Identificador estável e exclusivo da fonte |
| `title` / `source` | Nome exibido e origem bibliográfica |
| `version` | Versão imutável do pacote |
| `schemaVersion` | `2` para ZIP atual; `1` para GZIP legado |
| `recordCount` | Quantidade exata de registros |
| `compressedBytes` | Tamanho exato do arquivo compactado |
| `sha256` | SHA-256 dos bytes compactados |
| `packageUrl` | URL HTTPS do pacote versionado |

O índice da edição contém `edition`, `schemaVersion` e `packages`. Cada entrada aponta para o manifesto de um único livro/suplemento. O índice só pode listar pacotes cujos arquivos realmente foram publicados.

## Instalação e armazenamento

Os pacotes ficam no armazenamento privado do aplicativo:

```text
filesDir/official_spell_packages/
  55e/
    <packageId>/
      <version>/
        manifest.json
        catalog.zip
      active.json
  5e/
    <packageId>/
      <version>/
        manifest.json
        catalog.zip
      active.json
```

Fluxo:
1. Buscar o índice e o manifesto usando HTTPS.
2. Baixar apenas o pacote selecionado.
3. Conferir tamanho e SHA-256 antes de interpretar o arquivo.
4. Ler o ZIP em fluxo, aceitando somente a entrada `catalog.json`; não manter uma segunda cópia descompactada permanente.
5. Validar edição, fonte, quantidade, IDs não vazios e únicos e ausência de registros personalizados.
6. Gravar a versão compactada e o manifesto; ativar somente após validação, usando `AtomicFile`.
7. Carregar o catálogo sob demanda e mantê-lo disponível offline.

Pacotes legados schema 1 continuam sendo lidos de `catalog.json.gz`. As novas publicações usam ZIP schema 2. Uma atualização inválida não substitui a versão ativa. A remoção apaga somente o pacote selecionado e seu cache.

A Biblioteca combina todos os pacotes oficiais instalados da edição com as magias personalizadas locais. Não usa um catálogo oficial embutido como fallback. As magias personalizadas permanecem nos armazenamentos `custom_spells_5e` e `custom_spells_55e`, nunca dentro dos pacotes oficiais.

## Auditoria técnica e exportação

O exportador Kotlin do catálogo auditado permanece disponível para o teste JVM, mas não é chamado pela interface de produção. Isso permite que R8 descarte os dados estáticos não referenciados no APK de release.

O workflow `.github/workflows/spell-export-audit.yml` prepara `AuditedSpellSourceExportTest.kt`, executa o exportador real em build de teste e audita o ZIP produzido de forma independente. Auditoria estrutural não equivale a revisão de regras, cobertura integral de um livro ou autorização de redistribuição.

Fontes comerciais só podem ser publicadas após confirmação independente da licença e dos direitos de redistribuição. Um registro presente no catálogo de auditoria não é, por si só, autorização para distribuí-lo.

## Estado da migração inicial

- **D&D 5.5e (2024):** migração candidata do SRD 5.2.1 existente, GZIP 1.0.0 para ZIP 1.0.1. O catálogo atual contém 338 registros; isso não afirma cobertura integral do SRD.
- **D&D 5e (2014):** índice separado, sem pacote nesta migração.
- **Demais livros e suplementos:** publicação individual após revisão por fonte e confirmação de licença.
- **Validação:** CI deve confirmar o pacote, o APK e a ausência do marcador do catálogo no DEX. Instalação, atualização, remoção, preservação de magias personalizadas e consulta offline também precisam ser testadas em aparelho Android.
