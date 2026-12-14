# Formato dos pacotes oficiais da Biblioteca de Magias

**Esquema:** 1  
**Primeira edição-alvo:** D&D 5.5e (2024)  
**Estado:** infraestrutura inicial implementada; pacote de produção, publicação e interface de download ainda pendentes.

## Objetivo

Retirar gradualmente os dados oficiais do APK sem misturá-los às magias personalizadas. A migração começa pela 5.5e; a edição 2014 terá pacote independente depois que o primeiro fluxo estiver estável.

## Arquivo distribuído

Cada edição recebe um ZIP independente, baixado por HTTPS, com exatamente dois arquivos na raiz:

- `manifest.json`
- `spells.json`

O manifesto usa estes campos:

| Campo | Tipo | Regra |
|---|---|---|
| `schemaVersion` | inteiro | Deve ser `1` |
| `edition` | texto | `5.5e` ou `5e`; deve corresponder à edição solicitada |
| `packageVersion` | texto | Versão não vazia do catálogo |
| `spellCount` | inteiro | Quantidade exata de registros no payload |
| `payloadSha256` | texto | SHA-256 hexadecimal minúsculo de `spells.json` |

O payload é uma lista JSON de objetos compatíveis com `LibrarySpell`. Todos os registros devem ser oficiais (`custom=false)), ter ID não vazio e IDs únicos dentro do pacote. O arquivo não pode conter magias personalizadas.

## Fluxo implementado

A infraestrutura está em `overlay/SpellLibraryPackageStore.kt`:

1. Exporta o catálogo oficial em ZIP com manifesto e hash.
2. Baixa um ZIP por HTTPS quando chamada em uma thread de I/O.
3. Limita o ZIP a 32 MiB, o manifesto a 64 KiB e o payload a 24 MiB.
4. Rejeita entradas extras, caminhos internos, duplicatas, edição incompatível, esquema desconhecido, contagem divergente, IDs repetidos e hash incorreto.
5. Extrai para diretório temporário privado do aplicativo.
6. Só ativa o pacote depois de validar todos os dados; preserva e restaura o diretório anterior se a troca falhar.
7. Lê o pacote instalado e verifica novamente o manifesto e o hash.
8. Se não houver pacote válido, a biblioteca incorporada ao APK continua como fallback.
9. As magias personalizadas permanecem no armazenamento próprio do aplicativo e são combinadas depois do catálogo oficial.

A Biblioteca de Magias e o seletor “Colecionar magia” já consultam o leitor de pacote antes de usar o catálogo incorporado.

## Limites desta etapa

- Ainda não existe ZIP oficial publicado em Releases nem URL de produção configurada.
- Ainda não há botão/tela de download ou atualização nas configurações.
- A chamada de rede deve ser executada em thread de I/O; a integração com WorkManager/estado de progresso ainda falta.
- A remoção explícita de pacote ainda não foi ligada à interface.
- A exportação existe como API Kotlin, mas ainda precisa entrar no pipeline de publicação e gerar artefatos versionados.
- Testes automatizados de ZIP válido/inválido, falha de rede, hash incorreto, atualização, rollback, remoção e modo offline ainda precisam ser adicionados.
- A edição 2014 continua embutida até a primeira edição completar os testes.

## Garantias de compatibilidade

Um pacote inválido nunca substitui o catálogo ativo. Um pacote de uma edição nunca pode ser instalado na outra. O fallback embutido permanece disponível durante a migração. Atualizar ou remover o pacote oficial não deve modificar as magias personalizadas.
