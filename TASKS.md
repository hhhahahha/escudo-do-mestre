# Quadro de continuidade

**Revisado em:** 9 de dezembro de 2026  
**Versão-base em `main`:** EDM2.0 v1.99 / versionCode 100  
**Atualização de conteúdo em revisão:** `fix/spell-library-content-audit-2026-12-09`  
**Último build confirmado em `main`:** workflow #305, sucesso (v1.99)  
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

- [ ] Integrar/revisar a branch `spell-contextual-rules-dec-2026` e executar o workflow Android; confirmar build antes de declarar validação.
- [ ] Continuar a revisão editorial da biblioteca 5.5e, confrontando classes, componentes, descrição, efeitos, exceções e progressões com as fontes de 2024.
- [ ] Planejar e implementar a biblioteca oficial como pacote compacto opcional: download sob demanda, leitura offline, verificação de versão/hash, atualização atômica e remoção sem apagar magias personalizadas.
- [ ] Separar os dados da biblioteca 5.5e do Kotlin/APK; validar tamanho real do pacote e testar download, falha de rede, atualização e remoção antes de publicar.
- [ ] Remover 50 declarações redundantes na fonte 5e e 48 na fonte 5.5e, preservando dados completos e diferenças entre edições.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion*, separando o conteúdo crossover.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em dispositivo ou emulador.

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


## Rodada 14 — correção pós-build #306 (9 de dezembro de 2026)

- [x] Consultar o log do workflow #306 e identificar a causa da falha Kotlin.
- [x] Remover a segunda cópia do bloco de código em `overlay/SpellLibrary.kt`, preservando o catálogo completo com as 291 equivalências e as 20 regras suplementares.
- [x] Verificar estaticamente que há somente uma declaração de pacote, uma definição de `LibrarySpell`, uma função de deduplicação e um componente de tela.
- [ ] Integrar a correção e executar novo build Android; verificar APK assinado e pacote-fonte.


## Rodada 15 — completar magias FRHOF (9 de dezembro de 2026)

- [x] Acrescentar regras mecânicas a Manto Lunar de Alustriel, Esferas Radiantes de Elminster, Maré da Ruína, Lança Prateada de Laeral, Escudo Cacofônico, Armadura da Morte, Canto Fúnebre e Sinostodweômero de Simbul.
- [x] Preencher os campos estruturados de área, dano/cura, ataque e salvaguarda quando aplicáveis.
- [x] Preservar as 291 equivalências PT-BR/inglês e as regras existentes de Arcana Unleashed.
- [ ] Revisar as demais magias FRHOF contra o livro licenciado.
- [ ] Integrar esta branch e confirmar compilação, assinatura e empacotamento do APK.


## Rodada 16 — fechamento do mapa Kotlin de nomes (9 de dezembro de 2026)

- [x] Localizar a causa do erro de sintaxe em `canonicalPtBrSpellNames` pelo log do workflow #310.
- [x] Mover o parêntese de fechamento para depois das 291 equivalências.
- [x] Validar que não há IDs duplicados e que a última equivalência permanece dentro do mapa.
- [x] Preservar as 28 regras mecânicas e as oito fichas FRHOF da rodada 15.
- [ ] Integrar a correção e confirmar build Android, APK assinado e pacote-fonte.


## Rodada 17 — fechar o subconjunto FRHOF (9 de dezembro de 2026)

- [x] Completar Retaliação, Lâmina do Desastre, Conjurar Construtos, Homúnculos Prestativos de Deryan, Evasão de Elminster, Estrela Sagrada de Mystra, Infusão Elemental de Songal, Clarão de Fogo Mágico, Tempestade de Fogo Mágico, Víbora de Syluné e Afastamento.
- [x] Confirmar 19/19 registros FRHOF com overrides mecânicos específicos.
- [x] Manter 20 overrides de Arcana Unleashed e 291 equivalências inglês/PT-BR.
- [ ] Integrar a branch e confirmar novo build Android, assinatura e artefatos.
- [ ] Prosseguir à revisão individual dos demais suplementos.


## Rodada 18 — completar a lista expandida de Paladino 2014 (11 de dezembro de 2026)

- [x] Comparar a lista 2014 com a lista expandida de suplementos oficiais contemplados pelo catálogo (53 magias).
- [x] Adicionar 16 magias ausentes no lote isolado `paladin2014SpellBatch`, carregado somente para a edição `5e`.
- [x] Corrigir a atribuição de classe de Localizar Objeto, Proteção contra Veneno e Detectar Veneno e Doença para incluir Paladino.
- [x] Corrigir a atribuição de classe de Repouso Tranquilo, Prece de Cura e Vínculo de Proteção para incluir Paladino nas opções adicionais de Tasha.
- [x] Confirmar a classe Paladino nas três adições de Xanathar e nas duas magias novas de Tasha.
- [x] Preservar a separação dos registros `5e-` e `55-`.
- [x] Registrar a conferência de 53 magias em `PALADIN_2014_AUDIT.md`.
- [x] Fazer segunda auditoria cruzada: confirmar 45 magias do PHB 2014, três de Xanathar e cinco de Tasha (53 no total), sem faltantes, inclusões indevidas ou duplicações.
- [x] Confirmar que Vínculo de Proteção (*Warding Bond*) é adição opcional válida de Tasha para Paladino.
- [x] Separar Zona da Verdade (*Zone of Truth*) de Santuário (*Sanctuary*) e reforçar as assertions do workflow para impedir atribuição incorreta.
- [x] Comparar a página de referência de 47 entradas e identificar as sete magias suplementares não exibidas: Repouso Tranquilo, Prece de Cura, Vínculo Protetor, Sudário Espiritual, Encontrar Montaria Superior, Arma Sagrada e Invocar Celestial.
- [x] Confirmar Cerimônia já presente na página e separar Onda Trovejante de Destruição Trovejante; Onda Trovejante não é magia geral de Paladino.
- [x] Acrescentar assertion de CI para impedir Onda Trovejante na lista geral de Paladino 2014.


- [x] Adicionar assertions do workflow para os 53 IDs e as atribuições de classe corrigidas.
- [ ] Executar a CI da pull request e confirmar compilação Kotlin, assinatura e APK.
- [ ] Testar pesquisa PT-BR/inglês, filtro de classe e detalhes no dispositivo ou emulador.
