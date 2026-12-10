# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 9 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão-base em `main`:** EDM2.0 v1.99 / versionCode 100  
**Branch de integração em revisão:** `integration/supplement-audit-main-2026-12-09`  
**Último commit em `main`:** `e40008810a6f9a21bc26e47837092c74db769be6` (correção Kotlin após o PR #20)  
**PRs integrados:** [#3](https://github.com/hhhahahha/escudo-do-mestre/pull/3) · [#4](https://github.com/hhhahahha/escudo-do-mestre/pull/4) · [#5](https://github.com/hhhahahha/escudo-do-mestre/pull/5) · [#6](https://github.com/hhhahahha/escudo-do-mestre/pull/6) · [#7](https://github.com/hhhahahha/escudo-do-mestre/pull/7) · [#8](https://github.com/hhhahahha/escudo-do-mestre/pull/8) · [#9](https://github.com/hhhahahha/escudo-do-mestre/pull/9) · [#11](https://github.com/hhhahahha/escudo-do-mestre/pull/11) · [#18](https://github.com/hhhahahha/escudo-do-mestre/pull/18) · [#19](https://github.com/hhhahahha/escudo-do-mestre/pull/19) · [#20](https://github.com/hhhahahha/escudo-do-mestre/pull/20)

## Situação

A versão v1.99 está integrada à `main`. O workflow **#305** concluiu com sucesso a compilação Kotlin/Android, a verificação da assinatura e o empacotamento do APK e do projeto-fonte. A atualização editorial seguinte está isolada na branch `fix/spell-library-content-audit-2026-12-09` e aguarda integração e novo build.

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

Os lotes editoriais anteriores foram integrados à branch `main` e seus builds CI documentados. A branch de trabalho `spell-contextual-rules-dec-2026`, baseada no lote 8, fecha o subconjunto de Xanathar acompanhado pela auditoria: uma verificação estática encontrou 94 identificadores `supp-xge-` e 94 casos correspondentes, todos atribuindo conteúdo ao campo `mechanics`.

Essa branch também amplia as regras de Portal/Portão em ambas as edições, esclarece que a criatura nomeada não fica sob controle nem se torna aliada automaticamente, corrige a lista de classes do registro 2014 e completa Esfera Vitriólica e Muralha de Luz. O trabalho ainda não foi integrado à `main` e não tem build CI confirmado.

O lote adicional desta revisão foi limitado à 5.5e e não alterou registros 2014. Corrige ou amplia Flecha Ácida, Mensageiro Animal, Queda Suave, Convocar Familiar, Forma Gasosa, Respingos Ácidos e Círculo da Morte com base no SRD 5.2.1. A auditoria identificou e tratou as três entradas 5.5e sem regra mecânica explícita no campo próprio; a revisão editorial dos demais registros continua pendente.

Uma segunda rodada, também limitada à 5.5e e sem alterações na edição 2014, completa Marca do Caçador, Imagem Espelhada, Esfera Flamejante, Raio Lunar, Padrão Hipnótico e Medo conforme o SRD 5.2.1.

Uma terceira rodada, também exclusiva da 5.5e, alinha Comando, Santuário, Passos Largos, Passos sem Pegadas, Localizar Objeto, Muralha de Vento, Caminhar Sobre as Águas e Vínculo Planar às regras de 2024. Foram corrigidas classes, duração, comandos, efeitos de área, detalhes de movimento, restrições e progressões.

Uma quarta rodada, exclusiva da 5.5e, atualiza Escuridão, Visão no Escuro, Luz do Dia, Sugestão, Encontrar Montaria e Muralha de Fogo. Uma quinta rodada completa Contramágica, Convocar Familiar, Encontrar Montaria, Animar Mortos e Animar Objetos. A conferência final também corrigiu Santuário para manter o encerramento do efeito e limitar o teste de cada atacante a uma vez por turno.

As alterações não criam uma nova versão do aplicativo e mantêm os campos opcionais ausentes quando não se aplicam. A branch ainda precisa de build CI e testes no aplicativo.

## Artefatos gerados

- Último conjunto totalmente confirmado: workflow #303, artefatos `EDM2.0-APK-v1.98` e `EDM2.0-PROJETO-FONTE-v1.98`.

Os artefatos confirmados estão na página do [workflow #303](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48173953966). A candidata v1.99 ainda aguarda integração e build.

## Arquitetura de atualização

A raiz do repositório não é a árvore Android extraída. O workflow usa `EDM2.0.zip` como projeto-base e aplica as alterações persistentes de `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: projeto-base utilizado na compilação.
- `overlay/SpellLibrary.kt`: fonte canônica da biblioteca.
- `overlay/spell-libraries.patch`: integração da tela na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch e substitui os arquivos overlay.
- `.github/workflows/android.yml`: validação, compilação, assinatura e geração dos artefatos.

## Evolução arquitetural planejada

A biblioteca oficial ainda está embutida em `overlay/SpellLibrary.kt`. Foi registrada a direção de migrá-la para pacotes de dados compactados e opcionais, baixáveis por edição, com consulta offline, atualização validada por versão/hash e remoção pelo usuário. As magias personalizadas deverão permanecer independentes. **Esse fluxo ainda não foi implementado** e não deve ser apresentado como recurso disponível.

## Próxima etapa

Revisar e integrar a branch `fix/spell-library-content-audit-2026-12-09`, executar o workflow Android e verificar o resultado real. Continuar a revisão editorial da biblioteca 5.5e, limpar os duplicados no código-fonte sem fundir edições diferentes e investigar o catálogo crossover separadamente. Não declarar teste em dispositivo físico quando somente a CI foi executada.


Uma sexta rodada da auditoria 5.5e revisa Conjurar Animais, Conjurar Elemental, Conjurar Elementais Menores e Conjurar Celestial, além de adicionar Conjurar Feérico, que ainda não constava no catálogo. As duplicatas de Conjurar Animais e Conjurar Elemental também foram atualizadas.

Uma sétima rodada revisa Compulsão, Tentáculos Negros, Névoa Mortal, Dominar Monstro e Dominar Pessoa, completando gatilhos de turno, testes de resistência, movimento, dano persistente, comandos e regras de Reação.

Uma oitava rodada detalha Globo de Invulnerabilidade, Desintegrar, Inverter a Gravidade, Jaula de Força, Tempestade de Fogo e Terremoto. As correções incluem barreiras contra magia, regras de desintegração, fuga de prisões, ignição e efeitos de fissuras e colapso estrutural. Todos esses lotes permaneceram restritos aos registros `55-`; nenhum deles alterou fichas 2014.

A branch `spell-contextual-rules-dec-2026` foi integrada pelo PR #11; suas alterações editoriais estão na `main`, embora não tenham sido validadas em build próprio. A nova branch `fix/spell-library-content-audit-2026-12-09` prepara a rodada seguinte de conteúdo e nomenclatura; ainda aguarda revisão, integração e CI. A biblioteca opcional compactada continua sendo uma proposta arquitetural, ainda não implementada.


## Nona rodada — padronização de nomes e dados de magias

Foi iniciada uma revisão de nomes PT-BR baseada no glossário inglês–português do SRD 5.1/5.2.1. Corrigidos nomes desatualizados ou literais em registros 2014 e 2024 sem fundir as edições. O nome original em inglês foi incluído como alias pesquisável nos registros ajustados.

As 15 magias D&D Beyond Drops receberam traduções editoriais e mantêm o título original pesquisável. Cinco fichas 2014 tiveram as regras contextuais completadas; cinco situações da 5.5e tiveram dano, salvaguarda ou ataque movidos para os campos estruturados apropriados.

Esta rodada ainda exige compilação Android e revisão manual do diff antes de ser considerada validada.
A segunda conferência de nomenclatura acrescenta 24 equivalências inglês–português do SRD; o catálogo mantém o inglês pesquisável. A regra de Sonho foi ampliada com o funcionamento do mensageiro e a condição do alvo adormecido.
A rodada passa a totalizar 160 nomes/aliases normalizados. A documentação distingue explicitamente o glossário editorial do Pocket DM das traduções oficiais da Wizards e identifica os D&D Beyond Drops como traduções editoriais.


## Décima rodada — branch em preparação

A branch `fix/spell-library-kotlin-ptbr-197` corrige a falha de compilação Kotlin identificada no workflow #301, detalha o bloco de estatísticas de Animar Objetos e amplia para 190 o mapa acumulado de nomes/aliases PT-BR e inglês. A proposta prepara o app para EDM2.0 v1.97 / versionCode 98. Ela ainda depende de revisão, integração na `main` e resultado positivo do workflow; até essa confirmação, não há APK v1.97 validado.


## Décima primeira rodada — correção de Identificar 2024

A branch `fix/identify-2024-data-198` corrige o componente material e amplia o texto de regras de **Identificar**, conforme o SRD 5.2.1. A versão candidata passa a EDM2.0 v1.98 / versionCode 99. A compilação e a assinatura desta nova candidata permanecem pendentes da CI após a integração.


## Décima segunda rodada — revisão de regras da 5.5e

A branch `fix/spell-review-1.99` corrige três registros comparados ao SRD 5.2.1: **Aprimorar Atributo**, **Aumentar/Reduzir** e **Banquete de Heróis**. A edição 2014 não foi modificada. O overlay, as notas incrementais e o workflow foram preparados para EDM2.0 v1.99 / versionCode 100; a validação Android desta candidata depende da integração e do workflow da `main`.


## Atualização de 9 de dezembro de 2026 — revisão suplementar

A base `main` está em EDM2.0 v1.99 / versionCode 100; o workflow #305 concluiu com sucesso. A branch `fix/spell-library-content-audit-2026-12-09` acrescenta 18 regras mecânicas de *Arcana Unleashed* e amplia o mapa de nomes inglês/PT-BR para 291 pares, incluindo registros de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn*. As mudanças preservam os IDs.

A branch ainda aguarda integração e build próprio. As regras de outras magias de *Forgotten Realms: Heroes of Faerûn*, a cobertura integral dos suplementos e a limpeza das declarações duplicadas permanecem pendentes. Não declarar a biblioteca completa antes da comparação individual com as fontes oficiais e dos testes funcionais.


## Continuidade da auditoria de suplementos — Tasha's Cauldron of Everything

A branch `audit/tashas-cauldron-individual-review-2026-12-09`, baseada na branch de conteúdo `fix/spell-library-content-audit-2026-12-09`, acrescenta regras individualizadas às 21 entradas TCE do catálogo. Os metadados de nomes e classes foram conferidos, os componentes materiais foram detalhados e o workflow recebeu assertions para proteger os 21 overrides.

A revisão ainda não está integrada nem possui build CI confirmado. Os nove blocos completos de estatísticas das magias de invocação não foram incorporados ao visualizador. Também permanece uma decisão de deduplicação para Lâmina do Desastre, que aparece com regras de Tasha e em uma reimpressão 2024 de FRHOF. As referências públicas permitem cotejo mecânico, mas não certificação literal contra o texto integral licenciado.


## Continuidade da auditoria de suplementos — Wildemount

Na branch `audit/tashas-cauldron-individual-review-2026-12-09), a rodada seguinte à revisão TCE acrescenta regras mecânicas individualizadas às 15 entradas de *Explorer's Guide to Wildemount*. A rodada também detalha componentes consumidos, corrige mapeamentos de classes de Cronurgia/Graviturgia e adiciona assertions para proteger as correções.

A branch ainda não está integrada e o build Android precisa ser executado após integração. As regras foram cotejadas com referências secundárias públicas; a conferência literal contra o texto licenciado permanece pendente.


## Continuidade da auditoria de suplementos — Fizban's Treasury of Dragons

Na branch `audit/tashas-cauldron-individual-review-2026-12-09`, a auditoria individual das sete magias de *Fizban's Treasury of Dragons* acrescenta os efeitos detalhados e suas progressões. O bloco de estatísticas de Invocar Espírito Dracônico também foi incorporado à ficha para que a magia não dependa de um bloco externo ausente no visualizador.

A documentação e o workflow foram atualizados com assertions. A branch ainda não tem build Android confirmado; a cópia de referência consultada não substitui o texto licenciado para conferência editorial final.


## Continuidade da auditoria de suplementos — Acquisitions Incorporated

A branch de auditoria adiciona regras individualizadas às sete magias de *Acquisitions Incorporated*. As taxas e a regra geral dos componentes de realeza foram documentadas; as classes seguem a alocação tradicional do suplemento, com a liberdade opcional de aprovação pelo Mestre registrada no relatório.

A branch ainda não foi integrada nem possui build Android confirmado. O próximo lote permanece em outros suplementos ainda cadastrados sem regras individuais.


## Continuidade da auditoria de suplementos — Strixhaven

A branch atual acrescenta regras individualizadas às cinco magias de *Strixhaven: A Curriculum of Chaos*. Foram conferidos os mapeamentos de classes, componentes, salvaguardas, restrições de teleporte e efeitos combinados de dano/cura. O workflow passou a exigir a presença dos cinco overrides.

A branch permanece sem build Android confirmado até integração e execução da CI.


## Continuidade da auditoria de suplementos — The Book of Many Things

A branch atual acrescenta regras individualizadas às três magias BMT. A ficha do Espírito da Morte agora inclui o bloco completo do Espírito Ceifador, que faltava para que o conjurador pudesse usar a invocação sem consultar um segundo registro externo. As outras duas magias receberam seus gatilhos, danos, salvaguardas e progressões.

As alterações ainda aguardam integração e CI Android.


## Continuidade da auditoria — suplementos menores

A branch `audit/tashas-cauldron-individual-review-2026-12-09` agora inclui revisão individual de dez magias provenientes de *Guildmasters' Guide to Ravnica*, *Astral Adventurer's Guide*, *Icewind Dale: Rime of the Frostmaiden*, *Lost Laboratory of Kwalish* e *Planescape: Adventures in the Multiverse*. Os efeitos, componentes, condições, destinos, progressões e classes foram documentados, e o workflow protege os dez registros.

Criar Magen agora apresenta os blocos de Demos, Galvan e Hypnos Magen dentro da ficha da magia. A branch ainda não foi integrada à `main`.


## Continuidade da auditoria — fechamento de Arcana Unleashed

A branch agora contém regras individualizadas para todas as **33/33 magias de Arcana Unleashed** do catálogo. Esta rodada completou as 13 que faltavam e acrescentou os blocos completos de estatísticas do Familiar de Batalha e do Espírito Vegetal, além de componentes, salvaguardas, danos, condições e progressões.

O workflow recebeu assertions para impedir que os novos overrides ou blocos sejam removidos. A branch ainda não foi integrada e não há build Android confirmado.


## Continuidade da auditoria — Forgotten Realms: Heroes of Faerûn e Eberron

A branch atual recebeu regras individualizadas para as 19 magias de *Forgotten Realms: Heroes of Faerûn* e para *Servo Homúnculo* de *Eberron: Forge of the Artificer*. O registro Eberron agora contém também o bloco de estatísticas da criatura. As versões de Magia de Círculo foram incluídas nas quatro fichas correspondentes.

A colisão de nome entre as duas versões de Lâmina do Desastre foi resolvida na deduplicação: FRHOF 2024 tem precedência explícita e mantém 10d6 de força/crítico com 18–20. O workflow recebeu assertions para os 20 registros e detalhes críticos. A branch ainda não foi integrada e precisa executar CI Android para confirmar compilação, assinatura e pacote do projeto-fonte.


## Consolidação da cobertura de suplementos — 9 de dezembro de 2026

A revisão desta branch fecha o inventário de **230 registros suplementares**: 94 registros de Xanathar com casos de dados verificados, 15 D&D Beyond Drops com mecânica nos próprios registros e 121 overrides individuais em outros 14 grupos de suplementos. A lista e a forma de cobertura estão detalhadas em `SPELL_AUDIT.md`.

O workflow foi ampliado para proteger cada lote de magias e agora pode executar em pull requests para a branch-base de auditoria. Ainda não há confirmação de compilação, assinatura ou artefatos desta atualização. Os três blocos de criatura usados por Criar Magen também permanecem como pendência separada.


## Atualização — nove blocos de invocação de Tasha (9 de dezembro de 2026)

A branch `audit/tashas-cauldron-individual-review-2026-12-09` recebeu os nove blocos de estatísticas de `Tasha's Cauldron of Everything`: Espírito Aberrante, Espírito Bestial, Espírito Celestial, Espírito Construto, Espírito Elemental, Espírito Feérico, Espírito Ínfero, Espírito das Sombras e Espírito Morto-Vivo.

O modelo `LibrarySpell` agora possui o campo opcional `statBlock`, renderizado em seção própria na ficha expandida e pesquisável junto dos demais dados. O campo é opcional e não altera registros personalizados anteriores. Os blocos incluem fórmulas de escalonamento, seis atributos, sentidos, idiomas, resistências/imunidades, traços, ações e variantes de forma.

As verificações do workflow foram ampliadas para exigir os nove IDs, nove títulos e os campos de Desafio e Bônus de Proficiência. A compilação Android, assinatura e empacotamento foram validados no workflow 48366134373. A PR #27 foi integrada à branch de conteúdo; a consolidação dessa branch com a main está na PR #29.


## Atualização — Demos, Galvan e Hypnos Magen (9 de dezembro de 2026)

A ficha de **Criar Magen** agora apresenta, em uma seção de estatísticas própria, as três criaturas que a magia pode criar: Demos Magen, Galvan Magen e Hypnos Magen. Cada bloco inclui CA, PV e fórmula de dados de vida, seis atributos, deslocamento, imunidades, sentidos, idiomas, Desafio/XP, bônus de proficiência, características e ações. Galvan inclui voo, ataque elétrico e descarga em linha; Hypnos inclui telepatia, Chicote Psíquico e Sugestão.

A implementação reutiliza o campo opcional `statBlock` e o componente de exibição já criado para as nove invocações de Tasha. Assim, as três fichas são consultáveis ao expandir **Criar Magen**, sem uma nova tela de criaturas ou alteração da navegação principal. Assertions foram adicionadas ao workflow para exigir os três títulos, os valores de Desafio/XP e as ações especiais.

Os valores foram conferidos com páginas públicas de referência para as fichas de *Icewind Dale: Rime of the Frostmaiden*. Essas referências secundárias não substituem o cotejo literal com o livro licenciado. O workflow [48368367763](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48368367763) concluiu com sucesso: auditoria estática, compilação do APK assinado, verificação da assinatura e empacotamento do projeto-fonte.


## Atualização — limpeza de cinco duplicatas da biblioteca 5.5e (9 de dezembro de 2026)

Na branch `integration/supplement-audit-main-2026-12-09`, foram consolidadas cinco entradas 5.5e que apareciam duas vezes em lotes diferentes: Nuvem Incendiária, Nevasca, Conjurar Elemental, Telecinese e Muralha de Pedra. Foram preservadas as versões com regras mais completas e removidas as declarações parciais.

A mesma rodada corrigiu a ficha de Nuvem Incendiária, incluiu os efeitos de controle preciso de Telecinese e completou as dimensões, regras de cerco, suporte e resistência estrutural de Muralha de Pedra. O nome canônico em inglês e português de Nuvem Incendiária também foi incluído no mapa de pesquisa.

As assertions do workflow agora exigem exatamente uma declaração de cada uma dessas cinco magias e verificam pontos críticos das regras. Esta é uma limpeza localizada; não significa que todas as duplicatas do catálogo foram removidas.

A consolidação principal segue na PR #29. O workflow anterior da PR #29 (48370105097) passou na compilação e assinatura antes desta rodada; o novo commit, com a deduplicação e assertions adicionais, ainda precisa de CI própria.


## Correção em andamento — preservação de magias personalizadas

Foi corrigida na branch de integração da PR #29 uma colisão entre o catálogo oficial e magias criadas pelo usuário: nomes iguais não devem causar deduplicação entre origens diferentes. A rotina agora mantém a entrada oficial e a personalizada separadas e seleciona a personalizada após o salvamento. O workflow contém assertions para essa proteção; a nova execução Android e o teste funcional no aplicativo ainda estão pendentes.


## Atualização — segunda leva de deduplicação 5.5e (9 de dezembro de 2026)

A auditoria comparou os campos estruturados das duas declarações de Desintegrar, Inverter a Gravidade, Dominar Monstro, Terremoto e Tentáculos Negros. As regras, salvaguardas, áreas e progressões aplicáveis eram equivalentes. Foi preservada uma declaração canônica por ID e removida a cópia redundante.

O workflow foi ampliado para exigir uma única chamada de catálogo do tipo `sp` para cada um desses IDs e nenhuma chamada secundária do tipo `s`. Esta etapa não altera a biblioteca 2014 nem declara a deduplicação de todo o catálogo concluída. O novo commit ainda depende de CI Android própria.


## Atualização — terceira leva de deduplicação 5.5e (9 de dezembro de 2026)

A terceira leva da limpeza removeu as declarações secundárias de Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais. As fichas remanescentes preservam os detalhes mecânicos mais extensos; foram incorporados os elementos que estavam apenas nas cópias redundantes: retorno ao plano de origem/ao plano de conjuração em Banimento, possibilidade de percepção do sensor em Clarividência e resposta limitada ao conhecimento da entidade em Comunhão.

O workflow agora verifica que cada ID possui somente uma declaração e exige a presença desses detalhes. A limpeza geral de duplicatas permanece em andamento; as edições 2014 e 2024 não são fundidas.


## Atualização — quarta leva de deduplicação 5.5e (9 de dezembro de 2026)

A quarta leva consolidou cinco IDs adicionais: Explosão Solar, Ressurreição Verdadeira, Animar Objetos, Animar Mortos e Encontrar Montaria. As declarações secundárias foram removidas depois de combinar os campos distintos das fichas.

Explosão Solar mantém o componente fogo/pedra solar e a regra de Constituição que reduz o dano à metade e evita a cegueira em sucesso. Ressurreição Verdadeira mantém água benta e diamantes consumidos, cura completa, restauração do corpo/membros e possibilidade de restaurar uma criatura que morreu-viva à forma não-morta-viva. Animar Objetos preserva o bloco detalhado de Objeto Animado e seu dano por tamanho; Animar Mortos preserva os comandos detalhados e a progressão; Encontrar Montaria recebe a fórmula de CA/PV e voo por nível do espaço junto de sua ficha completa.

O workflow agora exige uma única declaração de cada ID e verifica detalhes críticos. A limpeza da biblioteca 5.5e foi concluída para os 20 pares identificados nesta auditoria de duplicações locais; ainda restam grupos duplicados na biblioteca 2014. O novo commit precisa concluir a CI Android antes de ser considerado validado.


## Atualização — primeira leva de deduplicação da biblioteca 2014 (9 de dezembro de 2026)

Foram consolidadas as duplicatas 2014 de Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais. As cópias redundantes foram removidas após comparar os campos e preservar/mesclar os detalhes mais completos.

As regras foram cotejadas com o Basic Rules/SRD 5.1 oficial: Banimento ganhou o retorno correto do alvo e progressão; Piscar passou a refletir o retorno ao espaço escolhido e os limites de percepção/interação no Etéreo; Clarividência passou a usar 1,6 km e componentes de foco específicos; Comunhão recebeu o limite de conhecimento, respostas e chance cumulativa de não resposta; Conjurar Animais recebeu o comportamento completo, desaparecimento e progressão por espaços superiores.

O workflow agora exige uma única declaração por ID e verifica os detalhes críticos. O build da consolidação prévia 5.5e (workflow 48372433496) passou; este lote 2014 ainda depende de CI própria.


## Atualização — segunda leva de deduplicação e correção 2014 (9 de dezembro de 2026)

Foram consolidados cinco IDs adicionais da biblioteca 2014: Desintegrar, Nuvem Incendiária, Terremoto, Compulsão e Conjurar Elemental. As correções não foram feitas apenas por comparação entre cópias: as regras foram cotejadas com as descrições do Basic Rules/SRD 5.1 da Wizards/D&D Beyond.

As correções críticas são: sucesso na salvaguarda de Desintegrar evita o dano; Nuvem Incendiária usa Destreza e tem gatilhos ao surgir, entrar ou terminar o turno na área; Terremoto é Evocação e inclui salvaguardas de Constituição para concentração e Destreza para queda/fissuras, além dos danos estruturais; Compulsão inclui sucesso automático de criaturas que não podem ser Enfeitiçadas; Conjurar Elemental recebe os componentes específicos de cada elemento, ND, comportamento e progressão por espaço.

O workflow passou a exigir uma declaração única por ID e verificar os efeitos críticos. A validação do commit atual permanece pendente até conclusão da CI Android.


## Atualização — conclusão da deduplicação local da biblioteca 2014 (9 de dezembro de 2026)

A revisão desta rodada consolidou as 12 declarações redundantes que ainda permaneciam na biblioteca 2014: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água. Foi preservada uma única entrada de catálogo por ID, sem misturar as edições 2014 e 2024.

Também foram completadas regras de Telecinese e Muralha de Pedra, restaurada a Concentração correta de Globo de Invulnerabilidade por até 1 minuto, detalhadas as regras de Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro e Parar o Tempo, corrigida a condição de Tentáculos Negros para Impedido e completado o bloco de Animar Objetos, incluindo o retorno à forma original e a transferência do dano excedente. Imobilizar Monstro recebeu o componente material descrito no SRD.

A varredura estática da branch encontrou 867 chamadas de catálogo s(...)/sp(...) e nenhum ID repetido. O workflow Android agora falha se uma duplicata for reintroduzida e verifica os 17 IDs 2014 auditados, além dos detalhes mecânicos críticos desta rodada.

A PR #29 continua aberta e mergeável. A validação final depende da execução do workflow Android no commit atualizado, incluindo compilação, verificação de assinatura e empacotamento dos artefatos. Ainda permanecem pendentes testes funcionais no aplicativo e cotejo editorial literal com os livros licenciados e erratas.


## Diagnóstico da falha de compilação e correção (9 de dezembro de 2026)

Os workflows 48373573961 e 48373828854 passaram pela auditoria estática, mas falharam em compileReleaseKotlin por uma chamada de Banimento que usava `up` em vez de `higher`, nome aceito pela assinatura local de nextSpellBatch. Na versão atualmente consultada da branch, a chamada usa `higher`; uma varredura das chamadas de catálogo contra os parâmetros dos helpers locais não encontrou outros argumentos nomeados incompatíveis. Foi adicionada uma assertion ao workflow para proteger a forma correta.

A causa foi corrigida no código atual, mas isso ainda não equivale a build aprovado: falta uma execução Android posterior à correção, incluindo assinatura e empacotamento.

## Correção de regras após conferência com SRD 2014 (9 de dezembro de 2026)

Uma segunda comparação com o texto oficial identificou três imprecisões introduzidas durante a rodada anterior e elas já foram corrigidas na biblioteca:
- Globo de Invulnerabilidade mantém Concentração por até 1 minuto; a anotação que removia Concentração foi revertida.
- Raio Solar cega até o início do próximo turno do conjurador, sem teste adicional para encerrar essa cegueira.
- Dominar Monstro usa a ação do conjurador para assumir controle total e preciso. A Reação do conjurador só é necessária para fazer o alvo usar uma Reação.

Terremoto 2014 foi conferido como Evocação e sua descrição foi completada com os efeitos específicos de fissuras e dano/colapso de estruturas. A versão 2024 continua como registro separado e não deve herdar a escola ou os efeitos da versão 2014.

As assertions do workflow agora protegem essas três correções. A varredura local da biblioteca continua em 867 declarações e zero IDs repetidos. Ainda falta uma execução Android verde no commit atual; as execuções anteriores não validam essas correções posteriores.
Fonte: D&D Beyond, Basic Rules 2014, seção de magias: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells

## Comparação de branch e separação de regras 2014/2024 (9 de dezembro de 2026)

A branch spell-contextual-rules-dec-2026 foi revisada, mas não foi mesclada. Ela está divergente: 39 commits à frente e 79 atrás da integração. A comparação de chamadas canônicas encontrou 36 IDs com diferenças de conteúdo (21 da biblioteca 2014 e 15 da 5.5e), sem IDs exclusivos adicionados ou removidos. A branch antiga tem 909 chamadas de catálogo, 42 a mais do que as 867 chamadas atuais; a integração mantém 867 IDs únicos e nenhuma duplicata.

A comparação com as fontes oficiais revelou duas misturas adicionais de edição, já corrigidas:
- **Ressurreição Verdadeira:** 2014 exige água benta e diamantes; 2024 exige apenas diamantes de 25.000 PO ou mais. A ficha 2024 cura contágios mágicos, sem importar a regra de curar todas as doenças de 2014. Ambas registram a restauração de órgãos/membros e a criação de um corpo quando o original não existe, com a exigência de pronunciar o nome.
- **Explosão Solar:** 2014 usa fogo e um pedaço de pedra-do-sol; 2024 usa somente um pedaço de pedra-do-sol.

O workflow agora protege as duas versões de Ressurreição Verdadeira e os dois componentes de Explosão Solar separadamente. O catálogo estático passou; CI Android no commit atual e testes funcionais continuam pendentes.
Fontes: D&D Beyond, Basic Rules 2014 e Basic Rules 2024, descrições de Sunburst e True Resurrection.


## Estado corrente da integração — 9 de dezembro de 2026

A integração atual está na branch `integration/supplement-audit-main-2026-12-09`, proposta na [PR #29](https://github.com/hhhahahha/escudo-do-mestre/pull/29), aberta e ainda não mesclada à `main`. A branch preserva 867 declarações de catálogo sem IDs repetidos e os nove blocos de invocação de Tasha.

O workflow 408 terminou como falha, mas a consulta ao GitHub retornou zero jobs e zero check runs, sem logs de compilação. A inspeção do arquivo revelou conteúdo inválido depois do final do workflow: trechos soltos, comandos fora do bloco `run`, verificações antigas repetidas e uma assertion obsoleta para Globo de Invulnerabilidade. O arquivo foi reconstruído a partir do único fluxo completo, preservando suas verificações estáticas e as etapas de build, assinatura e empacotamento.

A correção de estrutura foi enviada nesta branch. **Naquele registro histórico ainda não havia build Android verde após o reparo.** A pendência foi posteriormente resolvida pelos workflows #48378740646, #48610715740 e #48611411657, todos concluídos com sucesso. O teste funcional em dispositivo Android e o cotejo editorial final de fontes licenciadas continuam pendentes.


## Atualização confirmada — 10 de dezembro de 2026

A execução #48378740646 do GitHub Actions, associada ao commit `79a0b97ed9dc566e6f7356d2e89377d733f338fa` da branch `integration/supplement-audit-main-2026-12-09`, foi concluída com sucesso. O job `build` passou por auditoria estática, preparação de assinatura, configuração do Gradle, `compileReleaseKotlin`, geração do APK, verificação da assinatura, empacotamento do projeto-fonte e upload dos artefatos.

- APK `EDM2.0-APK-v1.99`: 15.254.656 bytes; assinatura APK v2 verificada.
- Projeto-fonte `EDM2.0-PROJETO-FONTE-v1.99`: 1.144.011 bytes.
- [Download do APK no GitHub Actions](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48378740646/artifacts/16322064229).
- [Download do projeto-fonte no GitHub Actions](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48378740646/artifacts/16322673886).

A auditoria estrutural confirma 867 declarações e 867 IDs únicos em `overlay/SpellLibrary.kt`. A PR #29 continua aberta, sem merge na `main`. Ainda pendem o teste funcional em dispositivo/emulador e a revisão editorial integral do suplemento *D&D: World of Warcraft Gameplay Expansion*. A seção correspondente de `SPELL_AUDIT.md` contém o inventário nominal preliminar e suas limitações.


## Segundo build Android confirmado — 10 de dezembro de 2026

O workflow de push **#48610715740** no commit `14332c55e22974df0df3af375433189e5bf0e27d` terminou com sucesso após as atualizações de documentação. O log confirma `compileReleaseKotlin`, `BUILD SUCCESSFUL`, verificação de assinatura APK v2 e geração dos artefatos.

- APK `EDM2.0-APK-v1.99`: 15.254.670 bytes; SHA-256 `fbed0408b4d59541ca5f1960db648daf1b81b426b3413e5b4d4f52e12ec9d24c`.
- Projeto-fonte `EDM2.0-PROJETO-FONTE-v1.99`: 1.144.140 bytes; SHA-256 `cac743f287a4b98cd710ea186926456f0073324c4fea03ee84f32d5e7fe951fb`.
- [APK v1.99 — execução #48610715740](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48610715740/artifacts/16434429306).
- [Projeto-fonte v1.99 — execução #48610715740](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48610715740/artifacts/16435218247).

O inventário World of Warcraft foi corrigido para 10 magias Death Knight, 13 Demon Hunter e 44 nas sete listas restantes. Permanece uma divergência entre contagem nominal (67), subtotais publicados por classe (68) e uma ferramenta comunitária (69); a revisão final depende de cotejo licenciado.


## Validação completa do head atual — 10 de dezembro de 2026

A execução de push **#48611411657** e a execução de pull request **#48611428996** foram concluídas com sucesso no commit `3031a16e9ae1dbb07d4020a4a96167f20df44a20`. Ambas passaram pela auditoria estática, compilação Android, verificação da assinatura do APK e empacotamento dos artefatos.

- Log do build: `compileReleaseKotlin` concluído; `BUILD SUCCESSFUL in 1m 19s`.
- Assinatura APK v2: verificada como válida.
- APK v1.99: 15.254.666 bytes; SHA-256 `3bc2e5c8b227ff7fe22aea76c64e047bb7c68c7b7b92675e3e168d92ed40e325`.
- Projeto-fonte v1.99: 1.144.140 bytes; SHA-256 `a51badcd6967423214da4853b8ffca2716a689aa9668d6f6bec113ad08f5152d`.
- [APK v1.99 — execução #48611411657](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48611411657/artifacts/16435323287).
- [Projeto-fonte v1.99 — execução #48611411657](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48611411657/artifacts/16435483195).

O catálogo continua em 867 declarações e 867 IDs únicos. A PR #29 permanece aberta e sem merge na `main`; a branch está 81 commits à frente e zero atrás da base. O teste funcional em Android e a conferência editorial integral das magias WoW continuam pendentes.


## Expansão da conferência de metadados WoW — 10 de dezembro de 2026

A conferência pública foi ampliada de três para **sete listas de classe do D&D Beyond** e passou a registrar **29 entradas**. Os metadados resumidos de círculo, escola, componentes, conjuração, duração, alcance/área e salvaguarda/efeito foram confrontados nos índices de Sorcerer/Evoker, Druid, Cleric, Paladin, Ranger, Wizard e Warlock.

A pesquisa identificou uma divergência de indexação: Mass Polymorph consta no índice geral como 9º círculo, mas não apareceu na página de lista padrão de Wizard. As listas comuns de Paladino e Patrulheiro também não expõem as magias exclusivas de Death Knight e Demon Hunter. Portanto, as 23 entradas exclusivas continuam pendentes de cotejo na seção dedicada do livro. Nenhuma regra completa foi inferida com base apenas nos resumos do índice.


## Reconciliação do inventário de magias WoW — 10 de dezembro de 2026

A contagem foi ampliada de 67 para **69 registros candidatos**. As 67 entradas das listas de classe fecham em 10 Death Knight, 13 Demon Hunter e 44 das outras sete listas. O subtotal de 17 Sorcerer em uma tabela comunitária era incompatível com a própria lista nominal, que contém 16. A diferença até 69 é explicada por dois registros fora das listas comuns: **Arcane Pulse** e **Entropic Embrace**, ambos presentes no índice geral público do D&D Beyond e associados por referências comunitárias às linhagens Nightborne e Void Elf.

O índice público confirma metadados resumidos de Arcane Pulse (truque, Evocação, V/S, ação, 1 rodada, pessoal 10 pés, Constituição/força) e Entropic Embrace (1º círculo, Necromancia, V, Reação*, 1 minuto, pessoal, necrótico). A classificação exata de acesso continua pendente: a discussão pública no D&D Beyond aponta possível conflito entre as linhagens élficas e as listas Wizard/Warlock. Mass Polymorph é uma reimpressão de Xanathar, portanto 69 registros não equivalem a 69 magias inéditas.

Nenhuma dessas 69 entradas foi acrescentada ao Kotlin: os índices não fornecem texto mecânico integral suficiente para completar as fichas. O próximo trabalho é conferir os dois registros élficos e realizar o cotejo mecânico integral com o exemplar licenciado.

## Fechamento dos metadados públicos das listas WoW — 10 de dezembro de 2026

A conferência dos índices públicos foi ampliada de **29 para 44 entradas**: todos os títulos candidatos das sete listas de classe padrão agora têm metadados resumidos registrados em `SPELL_AUDIT.md`. A divisão conferida é Evoker/Sorcerer 16, Druid 9, Cleric 6, Paladin 3, Ranger 3, Wizard 4 (com a ressalva de Mass Polymorph) e Warlock 3.

Os 15 metadados acrescentados cobrem as dez entradas Evoker/Sorcerer que faltavam, Moonfire/Regrowth/Tranquility de Druid e Apotheosis/Void Eruption de Cleric. A tabela agora identifica a lista/classe e preserva componentes, conjuração, duração/concentração, alcance/área e categoria de salvaguarda/efeito tal como exibidos no índice, inclusive asteriscos não explicados.

Arcane Pulse e Entropic Embrace continuam fora dessas 44 listas e aparecem em seção separada como registros ligados a linhagens élficas, com acesso a confirmar. A revisão mecânica integral e a inclusão no Kotlin continuam pendentes de consulta ao texto licenciado; nenhum resumo de índice foi tratado como descrição completa.