# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório oficial:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão identificada:** EDM2.0 v1.96  
**versionCode:** 97  
**Último commit funcional analisado:** `589922639b` — “Add official supplement spells to 5e and 5.5e libraries”

**Branch de correção de dados:** `audit/spell-data-completion-dec-2026`. As mudanças de catálogo estão em revisão nessa branch; ainda aguardam compilação CI antes de serem consideradas validadas.

## Situação

O repositório principal está ativo e é a fonte oficial de continuidade do projeto. A compilação automática do código v1.96, executada após o commit `589922639b` em 8 de dezembro de 2026, terminou com sucesso no workflow “Build EDM2.0 APK”.

A versão 1.96 registra:
- Consolidação de nomes alternativos e entradas repetidas nas bibliotecas 5e e 5.5e.
- Preservação dos campos mecânicos mais completos durante a deduplicação.
- Separação das duas edições e preservação das magias adicionais cadastradas.
- Inclusão das três magias SRD 5.2.1 indicadas nas notas: Ilusão Programada, Transporte via Plantas e Projetar Imagem.

## Auditoria de magias

A auditoria está documentada em [SPELL_AUDIT.md](SPELL_AUDIT.md).

Contagem atual após a deduplicação aplicada em tempo de execução:
- D&D 5e: **485 magias únicas**.
- D&D 5.5e: **551 magias únicas**.

Foram identificados 15 conteúdos oficiais de D&D Beyond Drops ausentes do catálogo 5.5e. A expansão crossover *D&D: World of Warcraft* anuncia 60+ magias adicionais e precisa de auditoria separada. Também permanecem declarações duplicadas no arquivo-fonte, embora sejam ocultadas pela deduplicação em tempo de execução.

**Não declarar a biblioteca completa** antes de integrar as 15 magias ausentes, auditar o conteúdo crossover que for incluído e limpar/testar as declarações duplicadas.

## Estrutura real de distribuição e atualização

O repositório não contém a árvore Android completa descompactada na raiz. O workflow usa `EDM2.0.zip` como projeto-base, extrai o conteúdo e aplica as alterações versionadas em `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: pacote-base usado pela compilação automatizada.
- `overlay/SpellLibrary.kt`: biblioteca de magias aplicada ao projeto extraído.
- `overlay/spell-libraries.patch`: alterações de integração da tela de bibliotecas na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch, substitui a biblioteca, atualiza atribuição/notas e configura a versão Android.
- `overlay/release-notes-v1.96.txt`: notas da versão atual.
- `.github/workflows/android.yml`: auditoria, compilação, verificação da assinatura e geração dos artefatos.

Mudanças que precisem sobreviver às próximas compilações devem entrar no projeto-base e/ou no overlay, conforme o arquivo afetado. Uma alteração feita somente no resultado extraído pode desaparecer na execução seguinte.

## Pipeline de compilação

O workflow é acionado por push na branch `main` ou manualmente. Ele extrai `EDM2.0.zip`, aplica `overlay/apply-update.sh`, verifica arquivos e marcadores, configura Java 17 e Gradle 8.9, usa o segredo `ANDROID_SIGNING_BUNDLE`, executa `gradle assembleRelease`, verifica a assinatura e salva APK e ZIP do projeto-fonte como artefatos.

## Regra de continuidade

Antes de qualquer alteração, ler este arquivo, `ARCHITECTURE.md`, `DECISIONS.md`, `TASKS.md`, `AI_INSTRUCTIONS.md` e `SPELL_AUDIT.md`; conferir o último commit e o workflow; identificar a fonte persistente da alteração; fazer mudanças pequenas; e atualizar o estado e as tarefas ao concluir.
