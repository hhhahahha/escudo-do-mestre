# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório oficial:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão identificada:** EDM2.0 v1.96  
**versionCode:** 97  
**Último commit funcional analisado:** `589922639b` — “Add official supplement spells to 5e and 5.5e libraries”

**HEAD atual após a documentação:** `82aad712c9` — “Link project continuity documentation from README”. Os commits entre esses dois pontos adicionaram somente documentação; não alteraram o código Android, o overlay, o pacote-base ou o workflow.

## Situação

O repositório principal está ativo e é a fonte oficial de continuidade do projeto. A compilação automática mais recente, executada após o commit `589922639b` em 8 de dezembro de 2026, terminou com **sucesso** no workflow “Build EDM2.0 APK”.

A versão 1.96 registra:
- Consolidação de nomes alternativos e entradas repetidas nas bibliotecas de D&D 5e e D&D 5.5e.
- Preservação dos campos mecânicos mais completos durante a deduplicação.
- Separação dos catálogos das duas edições e preservação das magias adicionais cadastradas.
- Inclusão das três magias SRD 5.2.1 indicadas nas notas: Ilusão Programada, Transporte via Plantas e Projetar Imagem.

**Limite importante:** as notas da versão 1.96 dizem que a conferência de completude cobre os catálogos SRD 5.1 (2014) e SRD 5.2.1 (2024), não todos os livros suplementares publicados. O commit mais recente menciona magias de suplementos oficiais; portanto, não declarar a cobertura de todos os suplementos como completa sem uma auditoria específica, fonte por fonte.

## Estrutura real de distribuição e atualização

Este repositório não contém a árvore Android completa descompactada na raiz. O workflow usa `EDM2.0.zip` como projeto-base, extrai o conteúdo e aplica as alterações versionadas em `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: pacote-base usado pela compilação automatizada.
- `overlay/SpellLibrary.kt`: implementação da biblioteca de magias que substitui o arquivo correspondente no projeto extraído.
- `overlay/spell-libraries.patch`: alterações de integração da tela de bibliotecas na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch, substitui a biblioteca, atualiza atribuição/notas e configura a versão Android.
- `overlay/release-notes-v1.96.txt`: notas da versão atual.
- `.github/workflows/android.yml`: auditoria, compilação, verificação da assinatura e geração dos artefatos.

**Não editar apenas o conteúdo de um pacote gerado.** Mudanças que precisem sobreviver às próximas compilações devem entrar no projeto-base e/ou no overlay, conforme o arquivo afetado. Uma alteração feita somente no resultado extraído pode desaparecer na execução seguinte.

## Pipeline de compilação

O workflow é acionado por push na branch `main` ou manualmente. Ele:
1. Extrai `EDM2.0.zip`.
2. Aplica `overlay/apply-update.sh`.
3. Verifica arquivos obrigatórios, marcadores da biblioteca e regras de compatibilidade dos XMLs/widgets.
4. Configura Java 17 e Gradle 8.9.
5. Usa o segredo `ANDROID_SIGNING_BUNDLE` para preparar a assinatura, sem expor seu conteúdo.
6. Executa `gradle assembleRelease` e verifica a assinatura do APK.
7. Salva o APK e o ZIP do projeto-fonte como artefatos da execução.

## Próxima regra de continuidade

Antes de qualquer alteração:
1. Ler este arquivo, `ARCHITECTURE.md`, `DECISIONS.md`, `TASKS.md` e `AI_INSTRUCTIONS.md`.
2. Conferir o último commit de `main` e o resultado da execução mais recente do workflow.
3. Identificar se a mudança pertence ao projeto-base, ao overlay, ao workflow ou à documentação.
4. Fazer a menor alteração coerente e validar antes de considerar a tarefa concluída.
5. Atualizar notas, estado e tarefas quando a alteração mudar o comportamento ou a versão do aplicativo.
