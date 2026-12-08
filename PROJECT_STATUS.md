# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Último commit documentado em `main`:** `c3259c33e77acf0812b2965bdf785128593dd2de`  
**PR integrado:** [#3](https://github.com/hhhahahha/escudo-do-mestre/pull/3)

## Situação

A correção da biblioteca está integrada à branch `main`. O workflow **Build EDM2.0 APK #288** concluiu com sucesso em 8 de dezembro de 2026.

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

A primeira rodada de revisão individual de magias da Elemental Evil Player's Companion foi preparada na branch `spell-metadata-xge-rules-batch-01`. Foram acrescentadas regras mecânicas detalhadas a **17 das 63 entradas** que antes não tinham um resumo próprio de efeitos e regras. Permanecem 46 entradas desse grupo para revisão. A rodada está em revisão de código; ainda não foi validada por uma nova compilação do APK.

As alterações preservam a edição 5e/2014, não criam uma nova versão do aplicativo e mantêm os campos opcionais ausentes quando não se aplicam.

## Artefatos gerados

- APK assinado: workflow #288, artefato `EDM2.0-APK-v1.96`.
- Projeto-fonte: workflow #284, artefato `EDM2.0-PROJETO-FONTE-v1.96`.

Os artefatos estão disponíveis na página do [workflow #284](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48142447858).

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
