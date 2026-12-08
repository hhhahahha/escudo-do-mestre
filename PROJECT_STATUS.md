# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Último merge em `main`:** `18ac4ecfdaa6ed54c0c27c59c49c31cd95c9eb09`  
**PRs integrados:** [#3](https://github.com/hhhahahha/escudo-do-mestre/pull/3) · [#4](https://github.com/hhhahahha/escudo-do-mestre/pull/4) · [#5](https://github.com/hhhahahha/escudo-do-mestre/pull/5) · [#6](https://github.com/hhhahahha/escudo-do-mestre/pull/6) · [#7](https://github.com/hhhahahha/escudo-do-mestre/pull/7) · [#8](https://github.com/hhhahahha/escudo-do-mestre/pull/8)

## Situação

A correção da biblioteca está integrada à branch `main`. Os workflows **#289, #290, #291 e #292** concluíram com sucesso após os PRs #4 a #7. No workflow #293, após o PR #8, compilação, assinatura e empacotamento foram concluídos; o encerramento do job segue em andamento.

Etapas confirmadas:
- Extração e auditoria do projeto.
- Configuração Gradle.
- Compilação Kotlin e construção do APK assinado.
- Verificação do APK e da assinatura.
- Empacotamento e salvamento dos artefatos.

## Biblioteca de magias

Após a deduplicação atual:
- D&D 5e (2014): **485 magias únicas**.
- D&D 5.5e (2024): **566 magias únicas**.

A atualização adiciona 15 magias oficiais de D&D Beyond Drops somente à 5.5e; substitui os 215 marcadores genéricos de classe por mapeamentos específicos; e dá regras individualizadas às 92 entradas que antes exibiam progressão genérica em níveis superiores.

Também completa os registros de *Ravenous Void* (Vazio Voraz), *Life Transference* (Transferência de Vida), *Galder's Tower* (Torre de Galder) e *Galder's Speedy Courier*, além de aplicar erratas de Xanathar a quatro magias.

A compilação passou, mas isso não equivale a teste de jogabilidade em dispositivo. Permanecem a revisão editorial magia por magia, a remoção das declarações redundantes no código e a auditoria separada do conteúdo *D&D: World of Warcraft*.

## Revisão editorial em andamento

Cinco lotes de revisão foram integrados à branch `main`: 17, 11, 9, 10 e 10 campos mecânicos novos, respectivamente. Os lotes 3 e 5 também ampliaram duas fichas que já tinham uma nota parcial. Os PRs #4 a #8 foram integrados; os builds #289 a #292 passaram. O lote 6, na branch `spell-mechanics-batch-06`, acrescenta regras a mais dez magias. A recontagem corrigida partiu de 89 pendências reais no grupo de 94 registros: após os lotes 1 a 5, restam 32 na `main`; o lote 6 reduz o saldo projetado para **22 magias sem regras mecânicas individualizadas**.

As alterações preservam a edição 5e/2014, não criam uma nova versão do aplicativo e mantêm os campos opcionais ausentes quando não se aplicam.

## Artefatos gerados

- Último conjunto totalmente confirmado: workflow #292, artefatos `EDM2.0-APK-v1.96` e `EDM2.0-PROJETO-FONTE-v1.96`.
- Workflow #293: APK assinado e projeto-fonte empacotado; encerramento do job ainda em andamento.

Os artefatos confirmados estão na página do [workflow #292](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48146995520).

## Arquitetura de atualização

A raiz do repositório não é a árvore Android extraída. O workflow usa `EDM2.0.zip` como projeto-base e aplica as alterações persistentes de `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: projeto-base utilizado na compilação.
- `overlay/SpellLibrary.kt`: fonte canônica da biblioteca.
- `overlay/spell-libraries.patch`: integração da tela na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch e substitui os arquivos overlay.
- `.github/workflows/android.yml`: validação, compilação, assinatura e geração dos artefatos.

## Próxima etapa

Continuar a revisão editorial das fichas, limpar os duplicados no código-fonte sem fundir edições diferentes e investigar o catálogo crossover separadamente. Não declarar teste em dispositivo físico quando somente a CI foi executada.
