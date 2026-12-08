# Instruções para assistentes de IA — Escudo do Mestre

Este arquivo é o ponto de entrada para qualquer conversa ou agente que trabalhe no projeto.

## Antes de começar

1. Confirmar que o repositório é `hhhahahha/escudo-do-mestre` e que a branch usada parte do estado atual de `main`.
2. Ler `PROJECT_STATUS.md`, `ARCHITECTURE.md`, `DECISIONS.md`, `TASKS.md`, `SPELL_AUDIT.md` e, se a tarefa envolver mudanças anteriores, `CHANGELOG.md`.
3. Conferir o último commit, os arquivos afetados e a execução mais recente de `.github/workflows/android.yml`.
4. Não pedir ao usuário novamente informações que já constem nos documentos ou no histórico disponível.

## Regras para alterar o código

- Fazer primeiro uma leitura do código existente. Não inventar nomes de arquivos, classes, funções ou caminhos.
- Localizar a origem persistente da mudança: projeto-base, overlay, workflow ou documentação.
- Para a biblioteca de magias, tratar `overlay/SpellLibrary.kt` como a fonte canônica aplicada pelo script.
- Usar `SPELL_AUDIT.md` como referência de contagens, duplicatas conhecidas e fontes oficiais pendentes; conferir novamente o código antes de cada alteração.
- Preservar separação entre D&D 5e e D&D 5.5e.
- Antes de inserir uma magia, conferir catálogo, aliases e registros personalizados da edição relevante.
- Deduplicar por identidade da magia, não por correspondência simples de texto. Considerar nomes originais, traduções, aliases, acentos e diferenças entre edições.
- Em conflitos, preservar os dados mecânicos mais completos e não apagar informações específicas de uma edição.
- Preservar os campos do modelo `LibrarySpell`, incluindo área de efeito, dano/cura, teste de resistência, ataque, mecânicas e efeitos em níveis superiores.
- Não substituir catálogos completos por listas parciais nem remover magias adicionais ou personalizadas sem instrução explícita.
- Para novas magias de suplementos, identificar a fonte e a edição, verificar a licença aplicável e registrar limites de cobertura. Não prometer que todos os suplementos foram cobertos sem auditoria.\n- Ao manter `withVerifiedSupplementData()`, manter completos os mapeamentos de classes e de níveis superiores; não permitir que reapareçam textos genéricos como “conforme a lista oficial” ou “consulte a regra da fonte”.\n- Ao adicionar D&D Beyond Drops, manter as entradas em `ddbDrops2026SpellBatch()` e limitar as novas entradas ao ruleset 5.5e, salvo fonte oficial em contrário.\n- Tratar `higherLevels = null` como correto somente quando a fonte não trouxer escalonamento; sempre verificar a magia na fonte antes de remover ou preencher esse campo.
- Preservar `overlay/SRD_ATTRIBUTION.txt`.

## Regras para o pipeline

- O workflow extrai `EDM2.0.zip` e aplica `overlay/apply-update.sh`. Mudanças feitas apenas no resultado temporário não persistem na próxima execução.
- Ao mudar versão, atualizar de forma coerente as notas, `apply-update.sh`, configuração Gradle e verificações de `android.yml`.
- Não expor nem alterar credenciais de assinatura. `ANDROID_SIGNING_BUNDLE` é segredo do GitHub Actions.
- Depois de mudanças relevantes, executar ou acompanhar o workflow e reportar o resultado real: sucesso, falha ou ainda não executado.
- Não declarar que o aplicativo foi testado em dispositivo físico se apenas a compilação CI foi executada.

## Forma de trabalhar

- Preferir mudanças pequenas e focadas, uma área por vez.
- Não misturar refatoração ampla com correções pontuais.
- Não editar em paralelo os mesmos arquivos em conversas diferentes.
- Informar os caminhos alterados, a justificativa, os testes executados e as pendências.
- Atualizar `PROJECT_STATUS.md`, `TASKS.md` e `SPELL_AUDIT.md` quando a auditoria, as pendências ou os catálogos mudarem. Atualizar `CHANGELOG.md` quando houver nova versão.
- Ao encerrar, deixar instruções objetivas para a próxima conversa continuar sem reconstruir todo o histórico.

## Divisão de responsabilidades entre conversas

Conversas especializadas podem cuidar de planejamento, interface, conteúdo/bibliotecas, correções e releases. Todas devem consultar estes mesmos documentos e trabalhar a partir do mesmo repositório. A divisão em conversas não cria fontes de verdade separadas.
