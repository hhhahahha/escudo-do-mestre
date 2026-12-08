# Histórico de versões documentado

Este arquivo resume apenas as versões e mudanças que foram confirmadas nos arquivos de notas e commits consultados. Para o detalhe de cada versão, consultar os arquivos `overlay/release-notes-vX.YY.txt`.

## EDM2.0 v1.96 — versionCode 97

- Completa o conjunto de magias ausentes do SRD 5.2.1 indicado nas notas: Ilusão Programada, Transporte via Plantas e Projetar Imagem.
- Consolida nomes alternativos e registros repetidos nas bibliotecas 5e e 5.5e, preservando os campos mecânicos mais completos.
- Mantém as duas edições separadas e preserva magias adicionais já cadastradas.
- O escopo de auditoria de completude declarado nas notas é SRD 5.1 e SRD 5.2.1; não equivale a uma auditoria de todos os suplementos oficiais.

Commits relevantes em 8 de dezembro de 2026:
- `319e69e507`: completa SRD 5.2.1 e consolida magias por identidade.
- `429bf59e3e`: corrige aliases e nomes alternativos.
- `0039a65d0e`: ajusta a consolidação de magias duplicadas.
- `0ad7e8fed8`: deduplica a biblioteca entre nomes localizados e entradas personalizadas.
- `589922639b`: adiciona magias de suplementos oficiais às bibliotecas 5e e 5.5e.

## Correção de dados da biblioteca de magias — em validação\n\n- Adiciona 15 magias oficiais de D&D Beyond Drops à edição 5.5e, mantendo-as fora da 5e 2014.\n- Substitui 215 placeholders de classes por listas específicas de cada suplemento.\n- Substitui 92 instruções genéricas de níveis superiores por regras verificadas e individualizadas.\n- Completa as fichas de Vazio Voraz (*Ravenous Void*), Transferência de Vida (*Life Transference*) e Torre de Galder (*Galder's Tower*).\n- Completa os detalhes de Mensageiro Veloz de Galder e aplica erratas oficiais do *Xanathar's Guide to Everything* a *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.\n- Aguardando compilação e verificação CI; ainda não é uma release Android numerada.\n\n## EDM2.0 v1.95 — versionCode 96

- Otimiza a rolagem das bibliotecas.
- Renderiza apenas os cartões próximos da área visível.
- Mantém o catálogo-base em cache por edição e reduz filtros repetidos ao abrir/fechar magias.
- Preserva descrições, regras e entradas personalizadas de ambas as edições.

## Histórico anterior

As notas incrementais das versões 1.66 a 1.94 estão em `overlay/release-notes-v1.66.txt` até `overlay/release-notes-v1.94.txt`. Consultar esses arquivos antes de reconstruir detalhes históricos ou atribuir uma mudança a uma versão específica.

## Regra para próximas versões

Ao publicar uma nova versão:
1. Criar `overlay/release-notes-vX.YY.txt`.
2. Atualizar a lógica de aplicação das notas em `overlay/apply-update.sh`.
3. Sincronizar `versionCode` e `versionName` no Gradle-base e nas verificações do workflow.
4. Atualizar este changelog e `PROJECT_STATUS.md`.
5. Registrar o commit e o resultado da compilação.
