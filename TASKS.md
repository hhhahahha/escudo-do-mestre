# Quadro de continuidade

**Revisado em:** 10 de dezembro de 2026  
**Versão-base em `main`:** EDM2.0 v1.99 / versionCode 100  
**Atualização de conteúdo em revisão:** `integration/supplement-audit-main-2026-12-09`  
**Último build confirmado em `main`:** workflow #305, sucesso (v1.99)  
**Último build da branch de integração:** workflow #48378740646, sucesso no commit `79a0b97ed9dc566e6f7356d2e89377d733f338fa`; APK assinado e projeto-fonte empacotado.  
**Último commit em `main`:** `e40008810a6f9a21bc26e47837092c74db769be6` (correção Kotlin após PR #20)

A auditoria detalhada está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído e validado

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Adicionar 15 magias oficiais de D&D Beyond Drops somente à biblioteca 5.5e.
- [x] Substituir 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- [x] Substituir 92 instruções genéricas de níveis superiores por progressões individualizadas.
- [x] Completar os registros de *Ravenous Void*, *Life Transference*, *Galder's Tower* e *Galder's Speedy Courier*.
- [x] Incorporar erratas de Xanathar para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.
- [x] Integrar as correções iniciais em `main` pelo PR #3.
- [x] Integrar o primeiro lote de regras e fontes de magias por meio do PR #4.
- [x] Compilar o APK após o PR #4 no workflow #289.
- [x] Integrar o segundo lote de regras por meio do PR #5.
- [x] Confirmar o build #290 após o PR #5.
- [x] Compilar o APK assinado e verificar a assinatura no workflow #288.
- [x] Gerar e salvar os artefatos APK e projeto-fonte.

## Em andamento — revisão editorial

- A auditoria corrigida partiu de 89 pendências reais no subconjunto `supp-xge-`.
- Os lotes seguintes completaram as fichas em etapas; a branch `spell-contextual-rules-dec-2026` registra o fechamento do subconjunto: 94 identificadores XGE têm casos próprios com conteúdo em `mechanics`.
- A mesma branch detalha os quatro registros Portal/Portão e completa Esfera Vitriólica e Muralha de Luz, além de corrigir a lista de classes do registro 2014.
- Um lote adicional, também restrito à 5.5e, detalha Marca do Caçador, Imagem Espelhada, Esfera Flamejante, Raio Lunar, Padrão Hipnótico e Medo conforme o SRD 5.2.1.
- Um lote posterior, restrito a IDs `55-`, corrige ou amplia Flecha Ácida, Mensageiro Animal, Queda Suave, Convocar Familiar, Forma Gasosa, Respingos Ácidos e Círculo da Morte conforme o SRD 5.2.1.
- Uma terceira rodada 5.5e corrige Comando, Santuário, Passos Largos, Passos sem Pegadas, Localizar Objeto, Muralha de Vento, Caminhar Sobre as Águas e Vínculo Planar conforme as regras de 2024.
- Uma quarta rodada, limitada à 5.5e, corrige Escuridão, Visão no Escuro, Luz do Dia, Sugestão, Encontrar Montaria e Muralha de Fogo conforme o SRD 5.2.1.
- Uma quinta rodada, também exclusiva da 5.5e, completa Contramágica, Convocar Familiar, Encontrar Montaria, Animar Mortos e Animar Objetos; uma conferência final corrige Santuário.
- Uma sexta rodada, exclusiva da 5.5e, completa Conjurar Animais, Conjurar Elemental, Conjurar Elementais Menores e Conjurar Celestial; também adiciona Conjurar Feérico, ausente do catálogo.
- Uma sétima rodada 5.5e corrige Compulsão, Tentáculos Negros, Névoa Mortal, Dominar Monstro e Dominar Pessoa, incluindo as duas declarações duplicadas de algumas magias.
- Uma oitava rodada, limitada à 5.5e, completa Globo de Invulnerabilidade, Desintegrar, Inverter a Gravidade, Jaula de Força, Tempestade de Fogo e Terremoto, incluindo as declarações duplicadas.
- A auditoria estática encontrou e tratou as três entradas 5.5e sem regras mecânicas explícitas no campo próprio. O restante da edição ainda precisa de revisão editorial; esta branch aguarda compilação CI e testes no aplicativo.

## Próximas prioridades

- [x] Validar a compilação Android da branch de integração no workflow #48378740646, incluindo `compileReleaseKotlin`.
- [x] Verificar a assinatura do APK com `apksigner` (esquema v2 aprovado) e publicar os artefatos APK e projeto-fonte.
- [x] Confirmar 867 declarações de catálogo e 867 IDs únicos no `overlay/SpellLibrary.kt`; a auditoria global do workflow impede reintroduzir IDs duplicados.
- [ ] Auditar individualmente as 69 entradas candidatas de *D&D: World of Warcraft Gameplay Expansion* (67 títulos de listas de classe + Arcane Pulse e Entropic Embrace, ligados a linhagens élficas), usando `SPELL_AUDIT.md`; validar acesso, círculo, tempo, alcance, componentes, duração e regras na fonte licenciada antes de cadastrar.
- [ ] Revisar o cotejo editorial de magias suplementares com os livros licenciados e erratas; não considerar assertions textuais como substitutas da revisão mecânica.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em dispositivo ou emulador.
- [ ] Atualizar `main` somente depois da revisão editorial e funcional e da decisão explícita de integração.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.

## Rodada 9 — nomes e fichas

- [x] Padronizar nomes de magias identificadas da 5e/2014 e 5.5e/2024 pelo glossário inglês–português do SRD.
- [x] Manter nome original em inglês pesquisável para os registros normalizados.
- [x] Traduzir editorialmente as 15 magias D&D Beyond Drops e preservar o original em inglês.
- [x] Completar o campo `mechanics` das cinco fichas 2014 sem regras contextualizadas.
- [x] Completar campos estruturados de dano, salvaguarda, ataque e progressão nas fichas 5.5e identificadas.
- [ ] Continuar revisão nominal e editorial de magias de suplementos que não constam do glossário SRD.
- [x] Segunda conferência do glossário: corrigir outros nomes de SRD que ainda usavam literalizações antigas, incluindo Turvar, Esquentar Metal, Tempestade Glacial, Lendas e Histórias, Identificar, Remeter, Terreno Alucinatório, Vínculo Telepático, De Carne para Pedra, Encontrar Armadilhas, Despedaçar, Suplício, Moléstia e Dominar Fera.
- [x] Completar a regra contextual de Sonho, incluindo o alvo acordado, a espera pelo sono, o mensageiro em transe e o limite da mensagem.
- [x] Ampliar a normalização para 160 nomes/aliases PT-BR e registrar que traduções D&D Beyond Drops são editoriais.


## Rodada 10 — correção do build e nomenclatura 5.5e

- [x] Corrigir os argumentos Kotlin incompatíveis em Animar Objetos, Animar Mortos e Convocar Montaria (`rules/up` para `mechanics/higher`).
- [x] Completar os dados do bloco de estatísticas de Animar Objetos com imunidades, sentidos, idiomas e atributos.
- [x] Acrescentar 30 aliases PT-BR/EN da 5.5e, incluindo os nomes da lista SRD consultada.
- [x] Corrigir o título-base de Identify para **Identificar** e manter Blur como **Turvar** para a edição 2024.
- [x] Executar e validar o build assinado v1.97 / versionCode 98; os commits posteriores de v1.98 também foram compilados.
- [ ] Continuar o cotejo das demais magias 5.5e, priorizando campos de dano, salvaguarda, ataque, área, duração e progressão que ainda possam estar incompletos.


## Rodada 11 — revisão de Identificar 2024

- [x] Remover a pena de coruja do componente material; manter a pérola de 100 PO ou mais do SRD 5.2.1.
- [x] Explicitar o toque durante toda a conjuração, o nome da magia criadora do objeto e os efeitos mágicos ativos em itens e criaturas.
- [x] Validar o build assinado v1.98 / versionCode 99 após a integração (workflow #303).
- [ ] Prosseguir a comparação das fichas 5.5e restantes com o SRD 5.2.1.


## Rodada 12 — correções mecânicas 5.5e

- [x] Corrigir **Aprimorar Atributo**: cinco atributos elegíveis, sem Constituição e sem PV temporários; incluir Patrulheiro e Mago e progressão por espaço superior.
- [x] Completar **Aumentar/Reduzir**: lista de classes 2024, salvaguarda, mudança de categoria, itens redimensionados, Ataques Desarmados e campos estruturados de dano.
- [x] Atualizar **Banquete de Heróis** conforme 2024: Bardo/Clérigo/Druida, alcance Pessoal, cubo de 3 m, Resistência a veneno, imunidades a condições e PV máximos/atuais.
- [x] Padronizar aliases em inglês e PT-BR, preservando os IDs internos e a biblioteca 2014.
- [x] Atualizar overlay, nota de versão, assertions do CI e versionCode/versionName para v1.99 / 100.
- [ ] Integrar a atualização e validar o APK assinado e o pacote de projeto-fonte no workflow Android.
- [ ] Prosseguir a revisão editorial das demais magias 5.5e após a validação.


## Rodada 13 — regras suplementares e nomenclatura (9 de dezembro de 2026)

- [x] Criar branch isolada `fix/spell-library-content-audit-2026-12-09`, baseada na `main`.
- [x] Acrescentar `withCompletedSupplementMechanics()` ao pipeline do catálogo.
- [x] Adicionar regras mecânicas individualizadas a 20 registros de *Arcana Unleashed*.
- [x] Ampliar o mapa inglês/PT-BR para 291 pares, preservando os IDs persistentes e a busca em inglês.
- [x] Atualizar *Enervation*, *Negative Energy Flood*, *Wither and Bloom* e *Power Word Pain* conforme os resumos de regras 2024 consultados.
- [x] Padronizar nomes do SRD nas duas edições, incluindo Celeridade, Contramagia, Convocar Relâmpagos, Portal, Âncora Planar, Transição Planar, Forma Etérea, Bolha Ácida, Rajada Prismática, Chuva de Meteoros, Névoa Mortal, Malogro e Muralha de Energia.
- [x] Manter as versões 2014/2024 separadas e preservar as fichas personalizadas.
- [ ] Revisar individualmente as regras restantes de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn* contra o texto integral das fontes.
- [ ] Integrar a branch e confirmar build Android, assinatura e pacote do projeto-fonte.
- [ ] Executar testes funcionais de pesquisa por PT-BR/inglês, expansão de ficha, deduplicação e campos estruturados.
- [ ] Continuar a limpeza dos 50 grupos/48 declarações excedentes sem fundir regras de edições diferentes.


## Rodada 18 — revisão individual de Tasha's Cauldron of Everything (9 de dezembro de 2026)

- [x] Identificar as 21 entradas TCE presentes no catálogo.
- [x] Acrescentar regras mecânicas individualizadas às 21 entradas, incluindo efeitos, alvos, salvaguardas, áreas, danos e progressões.
- [x] Completar os componentes materiais e seus valores mínimos quando aplicáveis.
- [x] Conferir os 21 nomes canônicos inglês/PT-BR e os 21 mapeamentos de classe.
- [x] Registrar a exceção do Bruxo do Patrono Abissal para Invocar Elemental (somente Água).
- [x] Adicionar assertions ao workflow Android para proteger os 21 overrides TCE.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Incorporar os nove blocos completos de estatísticas dos feitiços de invocação.
- [ ] Resolver a precedência da versão de Lâmina do Desastre de Tasha (2014) frente à reimpressão de FRHOF (2024).
- [ ] Prosseguir com Explorer's Guide to Wildemount, Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica e demais fontes suplementares.


## Rodada 19 — revisão individual de Explorer's Guide to Wildemount (9 de dezembro de 2026)

- [x] Identificar as 15 entradas EGW presentes no catálogo.
- [x] Completar as 15 regras mecânicas, incluindo áreas, salvaguardas, danos, condições, duração e gatilhos.
- [x] Corrigir componentes materiais e identificar os que são consumidos.
- [x] Conferir aliases PT-BR/inglês e mapeamentos de classe; refinar as opções de Cronurgia e Graviturgia.
- [x] Corrigir distinção entre testes que reduzem dano e testes que resistem a puxões.
- [x] Adicionar assertions de regressão no workflow Android.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Prosseguir com Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica, Acquisitions Incorporated, Spelljammer e demais fontes.


## Rodada 20 — revisão individual de Fizban's Treasury of Dragons (9 de dezembro de 2026)

- [x] Identificar e revisar as sete entradas FTD do catálogo.
- [x] Completar regras, efeitos, áreas, salvaguardas, componentes e progressões.
- [x] Conferir as classes pela tabela de magias do suplemento.
- [x] Incorporar o bloco de estatísticas do Espírito Dracônico ao registro da magia.
- [x] Proteger os sete overrides com assertions no workflow.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Continuar a revisão individual dos demais suplementos.


## Rodada 21 — revisão individual de Acquisitions Incorporated (9 de dezembro de 2026)

- [x] Revisar individualmente as sete magias AI.
- [x] Conferir lista de classes tradicional do suplemento.
- [x] Completar a regra geral de componentes de realeza e taxas específicas.
- [x] Corrigir alvos, raios, salvaguardas, ataques, efeitos e progressões.
- [x] Adicionar assertions do workflow para os sete overrides.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 22 — revisão individual de Strixhaven: A Curriculum of Chaos (9 de dezembro de 2026)

- [x] Revisar individualmente as cinco magias SCC.
- [x] Conferir os mapeamentos de classes e componentes.
- [x] Completar salvaguardas, alcance, áreas, efeitos e progressões.
- [x] Adicionar assertions de regressão para os cinco registros.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 23 — revisão individual de The Book of Many Things (9 de dezembro de 2026)

- [x] Revisar individualmente as três magias BMT.
- [x] Conferir as listas de classes e os componentes materiais.
- [x] Completar Antagonizar e Leque de Cartas com salvaguardas, efeitos e progressões.
- [x] Incorporar o bloco completo do Espírito Ceifador ao registro de Espírito da Morte.
- [x] Adicionar assertions para os três overrides.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 24 — dez magias de suplementos menores (9 de dezembro de 2026)

- [x] Revisar Codificar Pensamentos (GGR) e preservar o requisito do antecedente Agente Dimir.
- [x] Revisar Bolha de Ar e Criar Leme de Navegação (AAG).
- [x] Revisar Criar Magen e Dedos Gélidos (IDRotF).
- [x] Revisar Bando de Familiares, Mensageiro Veloz de Galder e Torre de Galder (LLK).
- [x] Revisar Selo de Portal e Sentir Portais (Planescape).
- [x] Completar componentes, áreas, condições, salvaguardas e progressões.
- [x] Adicionar assertions para os dez overrides.
- [x] Incorporar os blocos completos de Demos, Galvan e Hypnos Magen à ficha de Criar Magen, em seção própria de estatísticas pesquisável; o aplicativo ainda não possui uma biblioteca de criaturas separada.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 25 — fechamento de Arcana Unleashed (9 de dezembro de 2026)

- [x] Acrescentar regras individualizadas às 13 entradas que ainda faltavam.
- [x] Completar os 33/33 registros do suplemento no helper de mecânicas.
- [x] Incluir o bloco de estatísticas do Familiar de Batalha.
- [x] Incluir o bloco de estatísticas do Espírito Vegetal.
- [x] Conferir a tabela de classes e os componentes de custo elevado/consumidos.
- [x] Adicionar assertions do workflow para os 13 overrides e pontos críticos.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 26 — fechamento de Forgotten Realms: Heroes of Faerûn e Eberron: Forge of the Artificer (9 de dezembro de 2026)

- [x] Revisar individualmente as 19 magias FRHOF.
- [x] Completar a magia Servo Homúnculo de Eberron e incluir seu bloco de estatísticas completo.
- [x] Conferir classes e nomes, inclusive a grafia Wardaway.
- [x] Registrar as variantes de Magia de Círculo de Canto Fúnebre, Maré da Ruína, Infusão Elemental de Songal e Tempestade de Fogo Mágico.
- [x] Resolver a precedência da versão 2024 de Lâmina do Desastre sobre a ficha de Tasha.
- [x] Adicionar assertions do workflow para os 20 registros e detalhes críticos.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 27 — fechamento do inventário de suplementos (9 de dezembro de 2026)

- [x] Contar os 230 registros suplementares únicos por fonte.
- [x] Confirmar 94 casos XGE individualizados no helper de dados verificados.
- [x] Confirmar 15 D&D Beyond Drops com fichas mecânicas no lote próprio.
- [x] Confirmar 121 overrides individualizados nos 14 outros grupos.
- [x] Proteger todas as 33 magias de Arcana Unleashed com assertions do CI.
- [x] Proteger as 19 magias FRHOF e Servo Homúnculo de Eberron com assertions do CI.
- [x] Adicionar execução do workflow em pull requests para permitir validação da branch.
- [x] Executar e validar compilação, assinatura e artefatos da auditoria suplementar na branch de conteúdo (workflows 48368367763 e 48370105097).
- [x] Integrar a PR #27 à branch-base de conteúdo após CI bem-sucedida.
- [x] Completar os blocos de estatísticas separados de Demos Magen, Galvan Magen e Hypnos Magen.
- [ ] Integrar a consolidação à main após a CI mais recente da PR #29.


## Rodada 28 — blocos de estatísticas das nove invocações de Tasha (9 de dezembro de 2026)

- [x] Adicionar o campo opcional `statBlock` ao modelo de magia, preservando a compatibilidade com dados personalizados já salvos.
- [x] Exibir os blocos em seção própria na ficha expandida e incluí-los na pesquisa da biblioteca.
- [x] Completar Espírito Aberrante, Espírito Bestial, Espírito Celestial, Espírito Construto, Espírito Elemental, Espírito Feérico, Espírito Ínfero, Espírito das Sombras e Espírito Morto-Vivo.
- [x] Incluir escalonamento de CA/PV/dano, atributos, sentidos, resistências, imunidades, traços, ações e variantes de cada invocação.
- [x] Adicionar assertions do workflow para os nove IDs, os nove títulos e a integração do novo campo.
- [x] Confirmar o build Android, assinatura e empacotamento do lote de Tasha (workflow 48366134373).
- [x] Integrar a PR #27 à branch-base de conteúdo.
- [ ] Fazer cotejo editorial final com o exemplar licenciado de Tasha's Cauldron of Everything.


## Rodada 29 — blocos de estatísticas de Criar Magen (9 de dezembro de 2026)

- [x] Integrar a ficha completa de Demos Magen à seção de estatísticas da magia Criar Magen.
- [x] Integrar a ficha completa de Galvan Magen, incluindo voo, imunidade elétrica, Toque Eletrizante e Descarga Estática.
- [x] Integrar a ficha completa de Hypnos Magen, incluindo telepatia, Chicote Psíquico e Sugestão.
- [x] Incluir CA, PV e fórmula de dados de vida, atributos, deslocamento, imunidades, sentidos, idiomas, Desafio/XP, bônus de proficiência, características e ações.
- [x] Aplicar os três blocos ao registro pelo pipeline do catálogo sem alterar IDs ou dados personalizados.
- [x] Adicionar assertions do workflow para os três títulos, ND/XP e ações especiais.
- [x] Confirmar compilação Kotlin, assinatura e empacotamento Android dos commits desta rodada (workflow 48368367763, sucesso).
- [ ] Cotejar a tradução e os detalhes finais com o exemplar licenciado de Icewind Dale: Rime of the Frostmaiden.


## Rodada 30 — consolidação de cinco duplicatas 5.5e (9 de dezembro de 2026)

- [x] Consolidar as declarações repetidas de Nuvem Incendiária, Nevasca, Conjurar Elemental, Telecinese e Muralha de Pedra.
- [x] Preservar as versões com dados mecânicos mais completos e remover as cópias parciais.
- [x] Completar a regra de Nuvem Incendiária: esfera de 6 m, 10d8 de fogo, testes recorrentes limitados a uma vez por turno, movimento e dispersão por vento forte.
- [x] Completar Telecinese com o uso de Ação Mágica, alvo Enorme ou menor, salvaguarda de Força, deslocamento, condição Contido e controle preciso de objetos.
- [x] Completar Muralha de Pedra com dimensões, regra de cerco, suporte em pedra, painéis danificáveis e permanência após Concentração integral.
- [x] Acrescentar o nome canônico inglês/PT-BR de Nuvem Incendiária.
- [x] Adicionar assertions para exigir exatamente uma declaração de cada uma das cinco IDs.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Prosseguir para outros grupos duplicados, preservando as diferenças entre as edições.
- [ ] Fazer cotejo literal final com os livros licenciados e erratas.


## Correção de preservação das magias personalizadas — 9 de dezembro de 2026

- [x] Separar a chave de deduplicação por origem (catálogo oficial ou magia personalizada), evitando que uma magia personalizada com nome igual a uma magia oficial desapareça da lista.
- [x] Ao salvar uma magia personalizada, expandir a própria entrada personalizada, e não a entrada oficial homônima.
- [x] Adicionar verificações estáticas no workflow Android para proteger a separação entre as duas origens.
- [ ] Aguardar a nova execução do workflow Android na PR #29 e confirmar APK/assinatura/artefatos.
- [ ] Testar no aplicativo a criação, pesquisa, expansão, edição e exclusão de uma magia personalizada que tenha o mesmo nome de uma magia oficial.


## Rodada 31 — segunda leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar as declarações repetidas de Desintegrar, Inverter a Gravidade, Dominar Monstro, Terremoto e Tentáculos Negros.
- [x] Comparar os campos estruturados de dano, salvaguarda, área, regras e progressão antes de remover as cópias.
- [x] Manter uma única declaração por ID sem alterar a mecânica compartilhada entre as duas cópias.
- [x] Ampliar as assertions para exigir uma declaração canônica e ausência da declaração secundária para cada ID.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Continuar a revisão de outras duplicatas 5.5e e 5e/2014 sem misturar edições.


## Rodada 32 — terceira leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais.
- [x] Preservar as regras completas das declarações mais detalhadas.
- [x] Reunir o retorno do alvo de Banimento nativo do plano, a percepção possível do sensor de Clarividência e o limite de conhecimento da entidade em Comunhão.
- [x] Adicionar assertions para uma única declaração por ID e para os detalhes mecânicos preservados.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Continuar a auditoria das duplicatas restantes, principalmente na biblioteca 2014.


## Rodada 33 — quarta leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar Explosão Solar, Ressurreição Verdadeira, Animar Objetos, Animar Mortos e Encontrar Montaria.
- [x] Preservar o bloco detalhado de Objeto Animado em Animar Objetos e a manutenção de controle/progressão em Animar Mortos.
- [x] Combinar componente, salvaguarda e efeito de cegueira de Explosão Solar.
- [x] Combinar água benta, diamantes consumidos, recriação do corpo, restauração de membros e reversão de morto-vivo em Ressurreição Verdadeira.
- [x] Incorporar a progressão por nível do espaço de Encontrar Montaria à ficha detalhada.
- [x] Adicionar assertions para uma declaração por ID e para os campos mecânicos combinados.
- [ ] Validar o commit atual por CI Android, assinatura e empacotamento.
- [ ] Prosseguir a limpeza de duplicatas restantes na biblioteca 2014.


## Rodada 34 — primeira leva de deduplicação D&D 5e 2014 (9 de dezembro de 2026)

- [x] Consolidar Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais na biblioteca 2014.
- [x] Atualizar Banimento com retorno ao espaço original/mais próximo, banimento extraplanar permanente após a duração integral e progressão por nível do espaço.
- [x] Atualizar Piscar com limites de percepção e interação no Plano Etéreo e escolha/fallback do espaço de retorno.
- [x] Corrigir alcance, foco e sensor de Clarividência.
- [x] Completar perguntas, respostas, conhecimento divino e chance cumulativa de silêncio em Comunhão.
- [x] Completar opções por ND, comportamento, iniciativa, duração e progressão de Conjurar Animais.
- [x] Adicionar assertions de uma declaração por ID e dos campos críticos.
- [ ] Validar CI Android do commit atual, assinatura e empacotamento.
- [ ] Continuar a revisão dos grupos duplicados restantes da edição 2014.


## Rodada 35 — segunda leva de deduplicação e correção D&D 5e 2014 (9 de dezembro de 2026)

- [x] Consolidar Desintegrar, Nuvem Incendiária, Terremoto, Compulsão e Conjurar Elemental.
- [x] Corrigir Desintegrar para não causar dano em sucesso na salvaguarda e completar efeitos sobre criaturas, objetos, criações de força e itens mágicos.
- [x] Corrigir Nuvem Incendiária para salvaguarda de Destreza, gatilhos e movimento corretos.
- [x] Corrigir Terremoto para Evocação e detalhar testes de Concentração, testes de Destreza, fissuras, estruturas e soterramento.
- [x] Completar Compulsão com imunidade a Enfeitiçado, direção horizontal, movimento máximo, teste recorrente e perigo mortal.
- [x] Completar componentes elementais, aparição, comportamento, perda de controle e progressão de Conjurar Elemental.
- [x] Adicionar assertions de uma declaração por ID e de detalhes críticos.
- [ ] Validar CI Android, assinatura e empacotamento do commit atual.


## Rodada 36 — conclusão da deduplicação local da biblioteca 2014 (9 de dezembro de 2026)

- [x] Consolidar as 12 declarações secundárias restantes: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água.
- [x] Manter uma única chamada canônica por ID, preservando a edição e a ficha mais completa.
- [x] Corrigir Telecinese para teste de habilidade contestado, movimento, agarrão telecinético e manipulação de objetos.
- [x] Corrigir Muralha de Pedra com empurrão, teste de escape do cerco, fusão/suporte em pedra e painéis danificáveis.
- [x] Corrigir Globo de Invulnerabilidade para duração de 1 minuto com Concentração e detalhar bloqueio por círculo.
- [x] Completar Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro e Parar o Tempo.
- [x] Corrigir Tentáculos Negros para a condição Impedido e gatilhos de salvaguarda.
- [x] Corrigir Animar Objetos com os perfis por tamanho, sem progressão inexistente por espaços superiores, e transferir o dano excedente ao objeto.
- [x] Atualizar o componente de Imobilizar Monstro.
- [x] Acrescentar auditoria global no workflow Android: falha se houver qualquer ID de catálogo declarado mais de uma vez.
- [x] Proteger os 17 IDs 2014 auditados e as correções mecânicas por assertions.
- [ ] Concluir CI Android, verificação de assinatura e empacotamento do APK/projeto-fonte.
- [ ] Fazer teste funcional no aplicativo e cotejo editorial literal com as fontes licenciadas/erratas.


### Diagnóstico CI — correção do parâmetro de progressão de Banimento

- [x] Identificar a falha de compilação `No parameter with name 'up' found` na chamada 2014 de Banimento.
- [x] Corrigir o argumento para `higher`, conforme a assinatura do helper Kotlin.
- [x] Confirmar por varredura que as chamadas catalogadas não possuem outros argumentos nomeados incompatíveis com os helpers locais.
- [x] Acrescentar assertion CI que protege o parâmetro `higher` de Banimento.
- [ ] Executar e aprovar um novo build Android no commit atual; os workflows 48373573961 e 48373828854 falharam em commits anteriores à correção.

## Conferência adicional com SRD 2014 — correções confirmadas

- [x] Restaurar Concentração, até 1 minuto, em Globo de Invulnerabilidade 2014; a anotação anterior que removia Concentração estava incorreta.
- [x] Remover o teste adicional para encerrar a cegueira em Raio Solar 2014; a condição termina no início do próximo turno do conjurador.
- [x] Corrigir Dominar Monstro: controle total e preciso usa a ação do conjurador; a Reação própria só é gasta quando ele faz o alvo usar uma Reação.
- [x] Confirmar que Terremoto 2014 é Evocação e manter separados os efeitos e a escola das versões 2014/2024.
- [x] Completar a descrição 2014 de Terremoto com fissuras, dano a estruturas e consequências de desabamento.
- [x] Adicionar assertions do workflow para Concentração de Globo, cegueira de Raio Solar e controle total de Dominar Monstro.
- [ ] Obter uma execução Android verde após as alterações mais recentes.

Fonte de conferência: D&D Beyond, Basic Rules 2014, seção de magias: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells

## Comparação da branch contextual e correções finais 2014/2024 — 9 de dezembro de 2026

- [x] Comparar a branch spell-contextual-rules-dec-2026 com a branch de integração antes de mesclar.
- [x] Confirmar divergência: 39 commits exclusivos nela e 79 commits que ela não contém; não mesclar integralmente.
- [x] Comparar os registros canônicos: 36 IDs têm diferenças de conteúdo (21 da biblioteca 2014 e 15 da 5.5e); nenhum ID exclusivo foi adicionado ou removido pela comparação.
- [x] Preservar a biblioteca de integração, que tem 867 declarações e nenhum ID repetido, em vez de reintroduzir as 42 declarações extras da branch antiga.
- [x] Corrigir Ressurreição Verdadeira 2024: componente somente diamantes de 25.000 PO ou mais; cura contágios mágicos, sem importar a cura de todas as doenças da edição 2014; detalhar órgãos/membros e criação de novo corpo.
- [x] Corrigir Ressurreição Verdadeira 2014: manter água benta e diamantes consumidos; registrar alma livre e disposta, cura de doenças, remoção de maldições, restauração não-morta-viva e criação de novo corpo.
- [x] Corrigir Explosão Solar 2024 para usar somente um pedaço de pedra-do-sol; manter fogo e pedra-do-sol na ficha 2014.
- [x] Adicionar assertions CI para componentes e efeitos distintos das duas edições.
- [ ] Obter uma execução Android verde no commit atual e testar o APK em dispositivo/emulador.
- [ ] Continuar o cotejo editorial das demais fichas 5.5e com o SRD 5.2.1 e as fontes licenciadas dos suplementos.


## Rodada 37 — reparo do workflow Android (9 de dezembro de 2026)

- [x] Diagnosticar que o arquivo `.github/workflows/android.yml` continha trechos soltos e blocos antigos repetidos após o fim do workflow válido.
- [x] Restaurar um único documento YAML, preservando as verificações estáticas de catálogo, suplementos, invocações, widgets, XMLs e a etapa de compilação/assinatura.
- [x] Remover a verificação obsoleta que exigia Globo de Invulnerabilidade 2014 sem Concentração; a regra correta é Concentração por até 1 minuto.
- [ ] Confirmar nova execução da CI, obter logs reais e corrigir eventuais falhas restantes de compilação, assinatura ou empacotamento.


## Rodada 38 — corrigir assertion textual de Ressurreição Verdadeira 2014 (9 de dezembro de 2026)

- [x] Examinar a ficha `5e-ressurreicao-verdadeira` após a CI apontar restauração de criatura morta-viva ausente.
- [x] Confirmar que a regra já estava na ficha: “se a criatura era Morta-Viva, restaura sua forma não-morta-viva”.
- [x] Corrigir a assertion para procurar a redação efetivamente usada no campo `rules`, sem alterar a mecânica.
- [ ] Reexecutar a CI para localizar e corrigir eventuais falhas adicionais antes de compilação, assinatura e empacotamento.


## Rodada 39 — validação Android concluída e início da auditoria World of Warcraft (10 de dezembro de 2026)

- [x] Confirmar a execução #48378740646 no commit `79a0b97ed9dc566e6f7356d2e89377d733f338fa`: job `build` concluído com sucesso.
- [x] Confirmar `compileReleaseKotlin` e `BUILD SUCCESSFUL` no log real do job.
- [x] Confirmar que `apksigner verify --verbose` aprovou o esquema de assinatura APK v2.
- [x] Confirmar os artefatos `EDM2.0-APK-v1.99` e `EDM2.0-PROJETO-FONTE-v1.99`; ambos ainda válidos no GitHub Actions.
- [x] Conferir diretamente `overlay/SpellLibrary.kt`: 867 declarações iniciadas por `s(...)`/ `sp(...)`, 867 IDs distintos e nenhuma duplicata.
- [x] Iniciar o inventário cruzado do suplemento *D&D: World of Warcraft Gameplay Expansion*: 67 nomes por nível/classe encontrados em fontes públicas secundárias.
- [x] Corrigir o inventário: 10 magias do Death Knight, 13 do Demon Hunter e 44 das outras sete listas; mover Consume Soul para Demon Hunter e corrigir para Remorseless Winter.
- [ ] Resolver divergência de contagem: um guia lista 67 nomes, mas subtotais publicados por classe somam 68; outra ferramenta declara 69 sem discriminar nomes.
- [ ] Confirmar nomes, disponibilidade por classe/subclasse e total final no livro licenciado; a página oficial pública confirma 60+ magias, mas não expõe as descrições completas.
- [ ] Completar revisão mecânica individual de todas as entradas a partir da referência licenciada.
- [ ] Executar teste funcional em dispositivo/emulador e cotejo editorial final.

Observação de manutenção: o job também emitiu aviso não bloqueante de depreciação do runtime Node.js 20 em `actions/upload-artifact@v4` e `gradle/actions/setup-gradle@v4`. Registrar atualização dessas actions como manutenção separada; não foi causa da falha anterior nem impediu o build atual.


## Rodada 40 — correção do inventário WoW e segundo build verde (10 de dezembro de 2026)

- [x] Revalidar a lista de candidatos do suplemento por fontes públicas independentes.
- [x] Separar 10 magias exclusivas de Death Knight, 13 de Demon Hunter e 44 das outras sete listas.
- [x] Corrigir a atribuição de Consume Soul para Demon Hunter e a grafia para Remorseless Winter.
- [x] Registrar a divergência de contagem 67/68/69 para resolução no cotejo com o livro, sem inserir entradas especulativas.
- [x] Confirmar workflow de push #48610715740 no commit `14332c55e22974df0df3af375433189e5bf0e27d`: build completo, `compileReleaseKotlin`, verificação do APK assinado e dois artefatos publicados.
- [x] Confirmar o evento pull_request #48610723422 concluído com sucesso, com compilação, assinatura e empacotamento.
- [ ] Continuar a revisão editorial integral e o teste funcional no Android.

Artefatos do workflow #48610715740:
- APK v1.99: https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48610715740/artifacts/16434429306
- Projeto-fonte v1.99: https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48610715740/artifacts/16435218247


## Rodada 41 — metadados do índice oficial e validação completa do PR (10 de dezembro de 2026)

- [x] Confirmar o workflow de push #48611411657 no commit `3031a16e9ae1dbb07d4020a4a96167f20df44a20`: auditoria, Gradle, `compileReleaseKotlin`, APK assinado, verificação v2 e pacote-fonte concluídos.
- [x] Confirmar o workflow pull_request #48611428996 no mesmo commit, com todos os passos do job `build` em sucesso.
- [x] Publicar novos artefatos APK v1.99 e projeto-fonte v1.99 a partir do head atual.
- [x] Conferir metadados de 29 magias em sete listas públicas de classe do D&D Beyond: Sorcerer/Evoker, Druid, Cleric, Paladin, Ranger, Wizard e Warlock.
- [x] Corrigir Starfall para duração de 1 rodada e preservar os marcadores de conjuração com asterisco em Divine Shield, Guided Prayer e Serpent Sting.
- [x] Separar metadados indexados de texto completo da magia; nenhum efeito ou regra extensa foi inferido a partir de uma listagem abreviada.
- [x] Cruzar os sete índices públicos de classe com as entradas-base e separar as exclusivas de subclasse; 29 linhas tiveram metadados públicos confirmados.
- [ ] Confrontar os 67 nomes candidatos do suplemento WoW com o índice integral do livro e resolver a diferença de contagem 67/68/69.
- [ ] Completar a revisão mecânica de cada magia com a fonte licenciada.
- [ ] Testar o APK em dispositivo/emulador e a pesquisa, os filtros e a persistência de magias personalizadas.


## Rodada 42 — reconciliação do inventário WoW e magias de linhagem (10 de dezembro de 2026)

- [x] Confirmar que as listas de classe resultam em 67 títulos: 10 Death Knight, 13 Demon Hunter e 44 nas outras sete listas.
- [x] Corrigir a divergência 67/68: o subtotal secundário de Sorcerer indica 17, mas a lista nominal e a lista independente mostram 16.
- [x] Identificar Arcane Pulse e Entropic Embrace no índice geral público do D&D Beyond, com metadados resumidos de conjuração e efeito.
- [x] Reconciliar o inventário ampliado em 69 registros candidatos (67 de listas de classe + 2 ligados a linhagens élficas); Mass Polymorph permanece marcado como reimpressão de Xanathar.
- [x] Registrar a ambiguidade de acesso de Arcane Pulse e Entropic Embrace: associação a linhagens versus marcações de lista de classe; não escolher uma interpretação sem o texto licenciado.
- [x] Confirmar que nenhum dos 69 títulos possui ficha WoW completa em `overlay/SpellLibrary.kt`; não criar fichas mecânicas a partir apenas de metadados.
- [ ] Cotejar as regras integrais dos dois registros élficos com o exemplar licenciado e resolver sua disponibilidade.
- [ ] Revisar alcance, componentes, concentração, salvaguardas, efeitos, exceções e progressões de cada um dos 69 registros com o texto licenciado.
- [ ] Adicionar e validar fichas completas no Kotlin em lotes pequenos, sem placeholders e sem fundir versões.

## Rodada 43 — metadados públicos das 44 listas de classe WoW (10 de dezembro de 2026)

- [x] Conferir no índice oficial público os 15 títulos que faltavam na tabela de metadados.
- [x] Completar os 16 metadados de Evoker/Sorcerer, os nove de Druid e os seis de Cleric; manter as listas de Paladin, Ranger, Wizard e Warlock já conferidas.
- [x] Reestruturar a tabela com classe/lista, nome, círculo, escola, componentes, tempo, duração/concentração, alcance/área e salvaguarda/efeito.
- [x] Preservar asteriscos e categorias abreviadas sem inferir o significado das condições ocultas.
- [x] Marcar Mass Polymorph como associação provisória: consta no índice geral, mas não na lista padrão de Wizard.
- [ ] Cotejar as 44 entradas com o texto licenciado para registrar efeitos completos, gatilhos, exceções, alvos e progressões.
- [ ] Confirmar a classificação e o acesso de Arcane Pulse e Entropic Embrace pelas linhagens élficas.
- [ ] Só depois da revisão integral, preparar a inclusão das fichas WoW no Kotlin em lotes pequenos e com validação CI.