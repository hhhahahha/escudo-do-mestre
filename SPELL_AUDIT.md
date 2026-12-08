# Auditoria da biblioteca de magias

**Data:** 8 de dezembro de 2026  
**Código auditado:** `overlay/SpellLibrary.kt`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Integrações:** PRs #3, #4, #5 e #6; último merge `e816b4c8883819bf82be009387ed7f4a493cc846`

## 1. Contagem após as alterações

| Edição | Declarações no código | Únicas após deduplicação |
|---|---:|---:|
| D&D 5e (2014) | 535 | **485** |
| D&D 5.5e (2024) | 614 | **566** |
| Total por edição | 1.149 | **1.051** |

O total mantém as versões de 2014 e 2024 separadas. As 15 magias de D&D Beyond Drops foram adicionadas somente à 5.5e. Magias personalizadas salvas localmente não estão incluídas.

## 2. Duplicatas ainda presentes no código-fonte

A deduplicação de execução impede que as cópias apareçam repetidas na interface, mas as declarações redundantes ainda não foram removidas do Kotlin.

- D&D 5e: 50 grupos de duplicatas e 50 declarações excedentes.
- D&D 5.5e: 47 grupos de duplicatas e 48 declarações excedentes.

A limpeza continua pendente. Não fundir versões 2014 e 2024 quando as regras forem diferentes, nem apagar cópias sem preservar os campos mecânicos mais completos.

## 3. D&D Beyond Drops incorporadas à 5.5e

As 15 magias abaixo foram adicionadas em `ddbDrops2026SpellBatch("5.5e")`:

### Maio de 2026
- Astral Flood
- Buzzing Bee
- Insidious Rhythm
- Leomund's Lamentable Belaborment
- Sticks to Snakes

### Junho de 2026
- Searing Orb
- Tortoise Shell
- Void Star

### Setembro de 2026
- Conjure Tools
- Feign Interest
- Pinky Swear
- Quick Clothier

### Dezembro de 2026
- Bolster from Death
- Chilling Fog
- Conjure Vermin

Cada entrada recebeu nível, escola, tempo, alcance, componentes, duração, classes, resumo em português e os campos mecânicos aplicáveis. As entradas são exclusivas da biblioteca 5.5e.

## 4. Correções de campos genéricos

A varredura identificou:
- **215 entradas** com o texto provisório “Conforme a lista de classes da fonte oficial”.
- **92 entradas** com a instrução genérica “O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte”.

O helper `withVerifiedSupplementData()` substitui as 215 frases de classe por mapeamentos específicos: 94 registros com o prefixo interno `supp-xge-` usam listas por classe; os outros 121 IDs recebem mapeamentos específicos de suplemento. O prefixo é um identificador legado do catálogo, não uma prova isolada do livro de origem. As três primeiras rodadas confirmaram que 26 entradas desse grupo pertencem a *Elemental Evil Player's Companion* (EEPC), e corrigiram os respectivos campos de fonte.

As 92 instruções vagas de níveis superiores agora têm regras individualizadas no mapa `verifiedSupplementUpcasting`, incluindo aumentos de dano, alvos adicionais, alcance, capacidade de invocações e outras progressões.

Esses mapeamentos removem os placeholders exibidos, mas ainda precisam de revisão editorial individual contra as fontes originais. Campos opcionais como jogada de ataque, teste de resistência, área ou dano devem ficar ausentes quando realmente não se aplicarem à magia.

## 5. Magias das capturas

- **Vazio Voraz** é *Ravenous Void*, de *Explorer's Guide to Wildemount*. Não é *Void Star*, que é uma magia diferente do D&D Beyond Drops.
- **Transferência de Vida** é *Life Transference*, de *Xanathar's Guide to Everything*: o conjurador sofre 4d8 de dano necrótico não redutível e o alvo recupera o dobro do dano sofrido. O dano ao conjurador aumenta em 1d8 por espaço acima do 3º.
- **Torre de Galder** é *Galder's Tower*, de *Lost Laboratory of Kwalish*. O registro inclui estrutura, espaços, encerramento e condição de permanência.
- *Galder's Speedy Courier* recebeu detalhes de componente material consumido e condições de entrega.
- Também foram aplicadas erratas de Xanathar a *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.

## 6. Cobertura de fontes e pendências

O código contém magias de Xanathar, Tasha, Wildemount, Fizban, Ravnica, Acquisitions Incorporated, Spelljammer, Book of Many Things, Strixhaven, Icewind Dale, Lost Laboratory of Kwalish, Planescape, *Arcana Unleashed*, *Forgotten Realms: Heroes of Faerûn* e *Eberron: Forge of the Artificer*.

A presença de registros por fonte não prova cobertura integral nem precisão editorial completa. *D&D: World of Warcraft Gameplay Expansion* anuncia 60+ magias e continua exigindo auditoria separada.

## 7. Validação técnica

- PR #3 integrado à branch `main`.
- Workflow **Build EDM2.0 APK #290**: **sucesso** após o PR #5. O PR #6 foi integrado e seu workflow #291 está em execução.
- Compilação Kotlin e construção do APK assinado: sucesso.
- Verificação do APK e da assinatura: sucesso.
- Empacotamento e salvamento do APK e do projeto-fonte: sucesso.
- Não foi executado teste em dispositivo físico.

## 8. Próximas ações

1. Continuar a revisão individual das magias que ainda não têm regras mecânicas detalhadas; a varredura após o lote 4 encontra 15 entradas restantes no subconjunto inicialmente identificado.
2. Remover as declarações redundantes no código Kotlin sem fundir edições.
3. Auditar as magias de *D&D: World of Warcraft* separadamente.
4. Testar pesquisa, filtros, detalhes, rolagem, aliases e persistência das magias personalizadas.


## 9. Revisão individual de Elemental Evil Player's Companion — lote 1

A primeira rodada foi preparada na branch `spell-metadata-xge-rules-batch-01`. Foram acrescentados resumos mecânicos individualizados e corrigida a atribuição de fonte para 17 magias de *Elemental Evil Player's Companion* (EEPC) que antes não tinham conteúdo no campo `mechanics` e estavam agrupadas no código sob o prefixo legado `supp-xge-`. A revisão usa as páginas oficiais de magias do D&D Beyond como referência, com sínteses originais em português:

- [Definhamento Horrendo de Abi-Dalzim](https://www.dndbeyond.com/spells/2367-abi-dalzims-horrid-wilting)
- [Vínculo Bestial](https://www.dndbeyond.com/spells/2370-beast-bond)
- [Controlar Chamas](https://www.dndbeyond.com/spells/2374-control-flames)
- [Controlar Ventos](https://www.dndbeyond.com/spells/2375-control-winds)
- [Prender à Terra](https://www.dndbeyond.com/spells/2377-earthbind)
- [Investidura do Gelo](https://www.dndbeyond.com/spells/2387-investiture-of-ice)
- [Investidura da Pedra](https://www.dndbeyond.com/spells/2388-investiture-of-stone)
- [Investidura do Vento](https://www.dndbeyond.com/spells/2389-investiture-of-wind)
- [Vórtice Aquático](https://www.dndbeyond.com/spells/2390-maelstrom)
- [Pedra Mágica](https://www.dndbeyond.com/spells/2391-magic-stone)
- [Moldar Terra](https://www.dndbeyond.com/spells/2394-mold-earth)
- [Proteção Primordial](https://www.dndbeyond.com/spells/2395-primordial-ward)
- [Pirotecnia](https://www.dndbeyond.com/spells/2396-pyrotechnics)
- [Moldar Água](https://www.dndbeyond.com/spells/2397-shape-water)
- [Vento Protetor](https://www.dndbeyond.com/spells/2407-warding-wind)
- [Esfera Aquática](https://www.dndbeyond.com/spells/2408-watery-sphere)
- [Redemoinho](https://www.dndbeyond.com/spells/2409-whirlwind)

Os campos detalhados agora registram, quando aplicável, áreas, dados de dano, testes, condições, deslocamentos, limites de criaturas, opções de efeito e formas de encerrar ou escapar. **Restam 46 das 63 entradas** originalmente identificadas sem mecânicas detalhadas. A revisão editorial completa continua pendente, e este lote ainda depende de compilação após integração.


## 10. Revisão editorial de magias — lote 2

A segunda rodada acrescenta resumos mecânicos a 11 registros adicionais e corrige a atribuição de fonte de oito deles para *Elemental Evil Player's Companion* (EEPC). As entradas cobertas são:

- Absorver Elementos (*Absorb Elements*)
- Criar Fogueira (*Create Bonfire*)
- Mordida Gélida (*Frostbite*)
- Rajada (*Gust*)
- Onda de Maré (*Tidal Wave*)
- Estouro Trovejante (*Thunderclap*)
- Investidura das Chamas (*Investiture of Flame*)
- Imolação (*Immolation*)
- Aurora (*Dawn*)
- Passo Distante (*Far Step*)
- Inimigos por Toda Parte (*Enemies Abound*)

As regras adicionadas detalham resistências reativas e dano no próximo ataque, gatilhos de dano em áreas persistentes, escalonamento de truques por nível de personagem, empurrões, quedas, propagação de água, efeitos de luz e cegueira, teleporte recorrente e confusão entre aliados e inimigos.

Fontes oficiais consultadas no D&D Beyond:
- [Absorb Elements](https://www.dndbeyond.com/spells/2368-absorb-elements)
- [Create Bonfire](https://www.dndbeyond.com/spells/2373-create-bonfire)
- [Frostbite](https://www.dndbeyond.com/spells/2382-frostbite)
- [Gust](https://www.dndbeyond.com/spells/2383-gust)
- [Tidal Wave](https://www.dndbeyond.com/spells/2402-tidal-wave)
- [Thunderclap](https://www.dndbeyond.com/spells/2401-thunderclap)
- [Investiture of Flame](https://www.dndbeyond.com/spells/2386-investiture-of-flame)
- [Immolation](https://www.dndbeyond.com/spells/2385-immolation)
- [D&D Beyond — Warlock 201, Far Step](https://www.dndbeyond.com/posts/1487-warlock-201-the-best-spells-for-warlocks)
- [D&D Beyond — Basic Rules 2014, spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)

Após este lote, a varredura encontra **35 entradas restantes** do subconjunto original que ainda precisam de regras mecânicas detalhadas. Uma entrada desse subconjunto já possuía uma regra individualizada antes dos dois lotes; por isso o saldo não é apenas 63 menos 17 menos 11. Absorver Elementos também recebeu um resumo mais detalhado neste lote, mas já tinha um campo mecânico inicial preenchido e não fazia parte das pendências detectadas. A revisão editorial continua em andamento.


## 11. Revisão editorial de magias — lote 3 (integrado)

A terceira rodada acrescenta regras mecânicas a dez registros que antes não tinham conteúdo próprio no campo `mechanics`:

- Cerimônia (*Ceremony*): detalha os ritos de expiação, água benta, maioridade, dedicação, rito fúnebre e casamento.
- Criar Homúnculo (*Create Homunculus*): registra o custo de PV do conjurador, a criação do construto e a transferência temporária de Dados de Vida para seus PV.
- Bosque Druídico (*Druid Grove*): descreve névoa sólida, vegetação agarradora, guardiões arbóreos, efeito adicional e dissipação por partes.
- Encontrar Montaria Superior (*Find Greater Steed*): detalha formas disponíveis, tipo de criatura, vínculo, telepatia, partilha de magias e recuperação.
- Infestação (*Infestation*): registra dano venenoso, deslocamento aleatório, bloqueio de rota e escalonamento de truque.
- Escuridão Enlouquecedora (*Maddening Darkness*): detalha a esfera de escuridão, limites de visão/luz e dano psíquico por turno.
- Aperto Terrestre de Maximilian (*Maximilian's Earthen Grasp*): corrige a fonte para EEPC e detalha captura, dano, condição Contido, escape e reposicionamento da mão.
- Prisão Mental (*Mental Prison*): registra o teste de Inteligência, resistência a Enfeitiçado, contenção ilusória e dano ao romper a prisão.
- Toque dos Mortos (*Toll the Dead*): distingue o dado de dano conforme os PV atuais do alvo e registra o escalonamento por nível de personagem.
- Palavra Radiante (*Word of Radiance*): registra o alvo selecionável em curta emanação, teste de Constituição e escalonamento do truque.

A auditoria estática confirma 94 registros no conjunto com identificador legado `supp-xge-`, 41 casos de regras individuais no helper e **25 entradas restantes** sem campo mecânico próprio. Não há casos duplicados entre as regras adicionadas e não foram encontrados campos obrigatórios literais vazios.

Fontes de referência consultadas:
- [Maximilian's Earthen Grasp — D&D Beyond](https://www.dndbeyond.com/spells/2392-maximilians-earthen-grasp)
- [Xanathar's Guide to Everything — D&D Beyond, artigo sobre magias](https://www.dndbeyond.com/posts/107-new-spells-appearing-in-d-ds-xanathars-guide-to-everything)
- [D&D Beyond — índice de magias com Toll the Dead e Word of Radiance](https://www.dndbeyond.com/spells?page=49)
- [D&D Beyond — artigo sobre alterações e incorporação de magias](https://www.dndbeyond.com/posts/1762-4-key-changes-to-spells-in-the-2024-players)

A mudança foi integrada à branch `main` pelo PR #6 (`e816b4c8883819bf82be009387ed7f4a493cc846`). O workflow #291, que compila a versão após essa integração, está em execução. Não há teste em dispositivo físico registrado.


## 12. Revisão editorial de magias — lote 4 (em validação)

A quarta rodada acrescenta regras mecânicas individualizadas para dez registros adicionais:

- Guardião da Natureza (*Guardian of Nature*): diferencia os benefícios de Fera Primitiva e Grande Árvore.
- Inundação de Energia Negativa (*Negative Energy Flood*): detalha dano, teste de Constituição, criação de zumbi e PV temporários concedidos a mortos-vivos.
- Grito Psíquico (*Psychic Scream*): registra alvos máximos, imunidade de criaturas com Inteligência baixa, dano, Atordoado e repetição do teste.
- Sombra de Moil (*Shadow of Moil*): descreve obscurecimento, alteração de luz, resistência radiante e dano de retaliação.
- Radiação Nauseante (*Sickening Radiance*): descreve área, dano recorrente, Exaustão e luz que impede Invisibilidade.
- Aprimorar Perícia (*Skill Empowerment*): registra Expertise e a restrição contra duplicação de bônus de proficiência.
- Armadilha (*Snare*): detalha preparação, ocultação, ativação, suspensão, condição Contido e formas de escapar.
- Golpe do Vento de Aço (*Steel Wind Strike*): detalha ataques mágicos contra até cinco alvos e teleporte após os golpes.
- Estática Sináptica (*Synaptic Static*): registra dano em área e penalidades aleatórias a ataques, testes de atributo e Concentração.
- Golpe de Zéfiro (*Zephyr Strike*): registra movimento sem ataques de oportunidade e o ataque fortalecido de uso único.

A validação estática confirma 94 registros no grupo com identificador legado `supp-xge-`, 51 casos individuais de regras no helper, nenhum caso duplicado e nenhum campo obrigatório literal vazio. A varredura encontra **15 entradas restantes** sem mecânicas detalhadas. O lote está na branch `spell-mechanics-batch-04` e aguarda revisão de PR e compilação após integração.
