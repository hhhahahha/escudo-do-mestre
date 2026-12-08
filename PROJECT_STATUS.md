# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Commit atual da atualização:** `bc1ac2b1b6018427b7404677f451d8b7df0a7e46`  
**PR integrado:** [#3](https://github.com/hhhahahha/escudo-do-mestre/pull/3)

## Situação

A correção da biblioteca está integrada à branch `main`. O workflow **Build EDM2.0 APK #284** concluiu com sucesso em 8 de dezembro de 2026.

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

## Artefatos gerados

- APK assinado: workflow #284, artefato `EDM2.0-APK-v1.96`.
- Projeto-fonte: workflow #284, artefato `EDM2.0-PROJETO-FONTE-v1.96`.

Os artefatos estão disponíveis na página do [workflow #284](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48141777064).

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
