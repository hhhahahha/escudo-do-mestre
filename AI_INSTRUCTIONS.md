# Instruções para assistentes de IA — Escudo do Mestre

Este arquivo é o ponto de entrada para qualquer conversa ou agente que trabalhe no projeto.

## Antes de começar

1. Confirmar que o repositório é `hhhahahha/escudo-do-mestre` e que a branch usada parte do estado atual de `main`.
2. Ler sempre apenas `PROJECT_STATUS.md` e `TASKS.md` para conhecer o estado e as pendências atuais. Consultar os demais documentos somente conforme a tarefa: `ARCHITECTURE.md` para estrutura/fluxos; `DECISIONS.md` para regras técnicas permanentes ou conflitos; `SPELL_AUDIT.md` para trabalho na biblioteca de magias; `CHANGELOG.md` para histórico ou novas versões. Não reler todos os documentos por rotina.
3. Conferir o último commit, os arquivos afetados e a execução mais recente de `.github/workflows/android.yml`.
4. Não pedir novamente informações já registradas nos documentos ou no histórico disponível.

## Regras para alterar o código

- Ler o trecho de código afetado e rastrear suas referências em todo o repositório antes de editar ou excluir. Evitar carregar arquivos grandes e históricos completos quando uma busca direcionada basta; não inventar nomes, classes, funções ou caminhos.
- Localizar a origem persistente da mudança: projeto-base, overlay, workflow ou documentação.
- Para a biblioteca de magias, tratar `overlay/SpellLibrary.kt` como fonte canônica aplicada pelo script.
- Usar `SPELL_AUDIT.md` como referência inicial de contagens e pendências; conferir novamente o código antes de cada alteração.
- Preservar a separação entre D&D 5e 2014 e D&D 5.5e 2024.
- Antes de inserir uma magia, verificar catálogo, aliases e registros personalizados da edição relevante.
- Deduplicar por identidade da magia, considerando nomes originais, traduções, aliases, acentos e diferenças reais de regras entre edições.
- Em conflitos, preservar os dados mecânicos mais completos sem apagar informação específica de uma edição.
- Preservar os campos de `LibrarySpell`: área, dano/cura, resistência, ataque, mecânicas e níveis superiores.
- Não substituir catálogos completos por listas parciais nem remover conteúdo personalizado sem instrução explícita.
- Para novas magias, identificar fonte e edição, verificar a licença aplicável e registrar os limites de cobertura.
- Não usar marcadores genéricos no lugar de listas de classes ou regras de níveis superiores. Se uma magia não tiver progressão, deixar o campo de níveis superiores ausente.
- Manter atualizados os mapeamentos de `withVerifiedSupplementData()` e as entradas de `ddbDrops2026SpellBatch()`. Revisar cada classe e regra contra a fonte antes de declarar verificação concluída.
- Preservar `overlay/SRD_ATTRIBUTION.txt`.

## Pipeline de compilação

- O workflow extrai `EDM2.0.zip` e aplica `overlay/apply-update.sh`; mudanças feitas apenas no resultado temporário não persistem.
- Mudanças de versão exigem atualização coerente das notas, script, Gradle e verificações do workflow.
- Não expor nem alterar credenciais de assinatura. `ANDROID_SIGNING_BUNDLE` é segredo do GitHub Actions.
- Depois de mudanças relevantes, executar ou acompanhar o workflow e reportar seu resultado real.
- Não declarar teste em dispositivo físico se somente a CI foi executada.

## Forma de trabalhar

- Antes de apagar um arquivo, conferir referências no código, workflow, scripts e documentação. Preservar dependências ativas; arquivos históricos podem ser removidos da árvore quando forem recuperáveis pelo histórico do Git.
- Preferir mudanças pequenas e focadas.
- Não misturar refatoração ampla com correções pontuais.
- Não editar em paralelo os mesmos arquivos em conversas diferentes.
- Informar caminhos alterados, justificativa, testes executados e pendências.
- Atualizar `PROJECT_STATUS.md`, `TASKS.md` e `SPELL_AUDIT.md` quando auditoria, pendências ou catálogos mudarem.
- Atualizar `CHANGELOG.md` quando uma mudança de versão for criada.
- Deixar instruções objetivas de continuidade ao encerrar.

## Divisão de responsabilidades entre conversas

Conversas especializadas podem cuidar de planejamento, interface, conteúdo/bibliotecas, correções e releases. Todas devem consultar estes mesmos documentos e trabalhar no mesmo repositório. A divisão em conversas não cria fontes da verdade separadas.
