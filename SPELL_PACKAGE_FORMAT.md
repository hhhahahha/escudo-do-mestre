# Formato e ciclo de vida das bibliotecas opcionais de magia

**Formato atual:** pacotes ZIP versionados, um livro/suplemento por pacote, separados por edição.  
**Schema atual:** 2. Pacotes antigos schema 1/GZIP continuam aceitos para migração e compatibilidade.

## Objetivo

O APK não deve carregar os catálogos oficiais de D&D. O aplicativo mantém a interface, o modelo de dados, a pesquisa e o leitor de pacotes. Cada usuário baixa somente os livros e suplementos que pretende usar.

Sem pacotes oficiais instalados, o aplicativo continua funcional e a Biblioteca de Magias mostra a orientação para instalar um livro em Configurações. Magias personalizadas permanecem armazenadas separadamente e não dependem de pacotes oficiais.

## Organização publicada

A hierarquia é sempre **edição → livro/suplemento → versão → pacote ZIP**:

```text
packages/spells/
├── 55e/
│   ├── index.json
│   └── srd-5-2-1/
│       ├── manifest.json
│       ├── ATTRIBUTION.txt
│       ├── 1.0.0/
│       │   └── catalog.json.gz       # legado, schema 1
│       └── 1.0.1/
│           ├── manifest.json
│           └── catalog.zip          # atual, schema 2
└── 5e/
    └── index.json
```

- `55e` identifica D&D 5.5e (2024); `5e` identifica D&D 5e (2014).
- Cada livro e cada suplemento recebe seu próprio `packageId`, manifesto, versão e arquivo ZIP.
- Um catálogo nunca mistura as edições 2014 e 2024.
- Um índice lista somente pacotes publicados de verdade.
- A presença de uma fonte no catálogo de auditoria não significa que seus direitos permitem redistribuição pública. Fontes comerciais exigem verificação de licença antes da publicação.

## Estrutura do ZIP schema 2

Cada pacote ZIP contém exatamente um arquivo na raiz:

```text
catalog.zip
└── catalog.json
```

O `catalog.json` é um array UTF-8 de objetos `LibrarySpell`. Não incluir pastas extras, relatórios de auditoria, executáveis, caminhos absolutos ou arquivos adicionais dentro do ZIP.

O manifesto declara:

| Campo | Significado |
|---|---|
| `edition` | `5e` ou `5.5e` |
| `packageId` | Identificador estável do livro/suplemento |
| `title` / `source` | Nome exibido e origem bibliográfica |
| `version` | Versão imutável do pacote |
| `schemaVersion` | `2` para ZIP; `1` para GZIP legado |
| `recordCount` | Quantidade exata de magias |
| `compressedBytes` | Tamanho exato do arquivo ZIP |
| `sha256` | SHA-256 dos bytes do ZIP |
| `packageUrl` | URL HTTPS do ZIP versionado |

O índice tem `edition`, `schemaVersion` e `packages`. O índice e os manifestos schema 1 continuam sendo aceitos para que instalações antigas não parem de funcionar; o gerador novo sempre publica schema 2.

## Instalação e armazenamento no Android

O aplicativo baixa o pacote escolhido por HTTPS para o armazenamento privado:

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

Fluxo de instalação:
1. Baixar e validar o índice/manifesto do pacote escolhido.
2. Baixar somente o ZIP daquele livro ou suplemento.
3. Conferir tamanho e SHA-256 antes de abrir o arquivo.
4. Ler o ZIP em fluxo, aceitando somente a entrada `catalog.json`, sem extrair uma segunda cópia permanente para o armazenamento.
5. Validar quantidade de registros, IDs não vazios e únicos, registros não personalizados e prefixos de edição.
6. Gravar o arquivo compactado e manifesto; ativar a nova versão por `AtomicFile` somente após a validação.
7. Carregar o catálogo quando a Biblioteca ou o seletor de magia for aberto e mantê-lo disponível offline.

A leitura em memória ocorre somente para bibliotecas instaladas e quando a funcionalidade D&D é usada. Pacotes não instalados não ocupam espaço no dispositivo nem são carregados na memória. Ao remover um pacote, somente aquele livro/suplemento e seu cache são removidos. As magias personalizadas permanecem intactas.

## Compatibilidade com o formato anterior

O instalador continua aceitando manifestos schema 1 e arquivos `catalog.json.gz` já instalados. Novas publicações usam schema 2 e `catalog.zip`. A migração do SRD 5.2.1 mantém a versão GZIP 1.0.0 para instalações existentes e publica a versão ZIP 1.0.1. A versão antiga mantém o manifesto na raiz do pacote; o pacote ZIP novo também grava um manifesto dentro de sua pasta de versão.

## Estado de publicação e limites

- D&D 5.5e: SRD 5.2.1, 338 registros do catálogo atual, migração para ZIP 1.0.1 planejada pelo workflow de publicação.
- D&D 5e (2014): índice independente, ainda sem pacote público nesta atualização.
- Os 338 registros não afirmam cobertura integral do SRD 5.2.1.
- Outros livros e suplementos serão publicados individualmente somente depois da auditoria por fonte e da confirmação de licença de redistribuição.
- A auditoria completa do catálogo fica no pipeline de CI; o botão de exportação de catálogos deixa de fazer parte da interface de produção para permitir que o R8 remova os dados estáticos sem referências de runtime.
