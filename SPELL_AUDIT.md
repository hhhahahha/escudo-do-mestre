# Auditoria da biblioteca de magias

**Data da atualização mais recente:** 12 de dezembro de 2026  
**Código auditado:** `overlay/SpellLibrary.kt`, head final da branch `audit/alphabetical-spell-batch-05-2026-12-12`.  
**Versão candidata:** EDM2.0 v2.17 / versionCode 118.  
**CI atual:** workflow #1487 concluído com sucesso; auditoria estática, APK assinado, verificação da assinatura e projeto-fonte empacotado. PR #41 permanece aberta, sem merge.  
**Escopo:** auditoria individual de magias 2014, 2024 e suplementos, mantendo cada edição e publicação independente.

**Nota de leitura:** as seções 1–8 apresentam o estado técnico atual. As seções seguintes preservam o histórico dos lotes editoriais e os estados de validação registrados em cada data; pendências antigas nesses relatos não substituem o estado atual da CI nem significam que a biblioteca esteja atualmente com duplicatas de ID.

## 1. Contagem após as alterações

| Edição | Declarações no código | Únicas após deduplicação |
|---|---:|---:|
| D&D 5e (2014) | 537 | **487** |
| D&D 5.5e (2024) | 615 | **567** |
| Total por edição | 1.152 | **1.054** |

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

O helper `withVerifiedSupplementData()` substitui as 215 frases de classe por mapeamentos específicos: 94 registros com o prefixo interno `supp-xge-` usam listas por classe; os outros 121 IDs recebem mapeamentos específicos de suplemento. O prefixo é um identificador legado do catálogo, não uma prova isolada do livro de origem. As sete rodadas preparadas até aqui corrigem a atribuição de fonte de 39 entradas para *Elemental Evil Player's Companion* (EEPC), incluindo magias reimpressas em *Xanathar's Guide to Everything*.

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

- A fonte canônica auditada é overlay/SpellLibrary.kt; o workflow extrai EDM2.0.zip e aplica os arquivos de overlay/.
- Workflow #1487: **sucesso**, com auditoria estática, compilação Android, assinatura, verificação e empacotamento do APK e do projeto-fonte.
- Workflow #1480: **sucesso**, incluindo a remoção dos arquivos temporários e a verificação de assinatura.
- PR #41 permanece aberta e não integrada à main.
- O usuário confirmou no aplicativo a coleção de magias nas caixinhas, a rolagem de dados por toque e o novo layout compacto. Isso não substitui uma regressão completa de todos os recursos.

## 8. Próximas ações

1. Continuar a revisão editorial individual das magias de suplementos e erratas ainda não cotejadas.
2. Auditar separadamente o conteúdo de D&D: World of Warcraft Gameplay Expansion, sem classificá-lo como conteúdo oficial de D&D.
3. Testar, em uma regressão direcionada, pesquisa, filtros, detalhes, rolagem, aliases e persistência de magias personalizadas nas duas edições.
4. Manter a assertion global do workflow para impedir que novas declarações de ID duplicadas sejam adicionadas.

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

Os campos detalhados agora registram, quando aplicável, áreas, dados de dano, testes, condições, deslocamentos, limites de criaturas, opções de efeito e formas de encerrar ou escapar. Na auditoria corrigida, o catálogo tinha 89 registros realmente sem mecânicas detalhadas (92 campos brutos vazios, dos quais três já eram cobertos por regras específicas no helper). Após o lote 1, restaram **72 entradas**. A revisão editorial completa continua pendente.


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

Após o lote 2, a varredura encontra **61 entradas restantes** das 89 pendências reais. Absorver Elementos fazia parte das pendências e recebeu regras individualizadas neste lote. A auditoria anterior havia subestimado o total inicial por não separar corretamente o campo `mechanics` do campo `higherLevels` em registros posicionais.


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

A auditoria estática confirma 94 registros no conjunto com identificador legado `supp-xge-`, 41 casos de regras individuais no helper e **52 entradas restantes** das 89 pendências originais. Não há casos duplicados entre as regras adicionadas e não foram encontrados campos obrigatórios literais vazios.

Fontes de referência consultadas:
- [Maximilian's Earthen Grasp — D&D Beyond](https://www.dndbeyond.com/spells/2392-maximilians-earthen-grasp)
- [Xanathar's Guide to Everything — D&D Beyond, artigo sobre magias](https://www.dndbeyond.com/posts/107-new-spells-appearing-in-d-ds-xanathars-guide-to-everything)
- [D&D Beyond — índice de magias com Toll the Dead e Word of Radiance](https://www.dndbeyond.com/spells?page=49)
- [D&D Beyond — artigo sobre alterações e incorporação de magias](https://www.dndbeyond.com/posts/1762-4-key-changes-to-spells-in-the-2024-players)

A mudança foi integrada à branch `main` pelo PR #6 (`e816b4c8883819bf82be009387ed7f4a493cc846`). O workflow #291 concluiu com sucesso, incluindo construção e assinatura do APK. Não há teste em dispositivo físico registrado.


## 12. Revisão editorial de magias — lote 4 (integrado)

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

A validação estática confirma 94 registros no grupo com identificador legado `supp-xge-`, 51 casos individuais de regras no helper, nenhum caso duplicado e nenhum campo obrigatório literal vazio. Após o lote 4, restavam **42 entradas** das 89 pendências iniciais. O PR #7 foi integrado e o workflow #292 concluiu com sucesso.


## 13. Revisão editorial de magias — lote 5 (integrado)

O quinto lote, preparado na branch `spell-mechanics-batch-05`, acrescenta regras mecânicas detalhadas a dez registros que estavam sem conteúdo no campo `mechanics` e amplia um registro que já continha apenas a observação de conjuração ritual:

- Dragão Ilusório (*Illusory Dragon*): medo, movimento do dragão, sopro, resistências da ilusão e formas de identificá-la.
- Metamorfose em Massa (*Mass Polymorph*): seleção de alvos, teste de resistência, limites de forma, PV temporários e condições de retorno.
- Meteoros Minúsculos de Melf (*Melf's Minute Meteors*): seis meteoros, lançamento em ação bônus e explosões individuais.
- Selvageria Primitiva (*Primal Savagery*): ataque mágico corpo a corpo e escalonamento do truque.
- Cárcere da Alma (*Soul Cage*): captura reativa e seis usos possíveis da alma.
- Escrita Celeste (*Skywrite*): descrição ampliada, ritual, duração, dispersão pelo vento e fonte EEPC/XGE.
- Transformação de Tenser (*Tenser's Transformation*): PV temporários, ataques, proficiências, restrição de magia e consequência ao terminar.
- Transmutar Rocha (*Transmute Rock*): transformação de pedra/lama, condições, dano e fuga.
- Muralha de Areia (*Wall of Sand*): dimensões, obscurecimento e custo de movimento.
- Muralha de Água (*Wall of Water*): dimensões, terreno difícil, interação com ataques à distância, fogo e frio.
- Ira da Natureza (*Wrath of Nature*): terreno, ataques de árvores, contenção por rochas e arremesso de pedra.

O lote corrige também a atribuição de fonte de cinco registros para *Elemental Evil Player's Companion* (EEPC), incluindo *Melf's Minute Meteors*, *Transmute Rock*, *Wall of Sand*, *Wall of Water* e *Skywrite* (reimpresso em XGE).

### Contagem corrigida do subconjunto acompanhado

A recontagem da biblioteca-base confirmou 94 magias com o prefixo interno legado `supp-xge-`. Destas, 92 tinham o campo `mechanics` bruto vazio; três já recebiam regras específicas por meio do helper anterior à auditoria, portanto o saldo inicial real era **89 pendências**, não 63. Os lotes preencheram 57 desses campos originalmente vazios (17 + 11 + 9 + 10 + 10), além de expandir duas fichas que já tinham uma nota parcial (`Ceremony` e `Skywrite`). O saldo após o lote 5 é **32 registros sem regras mecânicas individualizadas**.

A verificação estática do lote 5 confirmou 62 casos específicos no helper, sem duplicações e sem campos obrigatórios literais vazios. O PR #8 foi integrado à `main` e o workflow #293 concluiu com sucesso a compilação, assinatura e empacotamento do APK e do projeto-fonte. Não há teste em dispositivo físico registrado.


## 14. Revisão editorial de magias — lote 6 (em validação)

A sexta rodada, preparada na branch `spell-mechanics-batch-06`, acrescenta regras mecânicas detalhadas a dez magias que ainda estavam sem conteúdo no campo `mechanics`:

- Chama Escaldante de Aganazzar (*Aganazzar's Scorcher*): linha de fogo, teste de Destreza e dano.
- Ossos da Terra (*Bones of the Earth*): criação de pilares, interação com criaturas, resistência dos pilares, escombros e aprisionamento sob obstáculos.
- Catapulta (*Catapult*): objeto lançado, trajetória, teste de Destreza e dano ao objeto e ao impacto.
- Sesta Mágica (*Catnap*): criaturas voluntárias, inconsciência, interrupção do efeito e benefício de Descanso Curto.
- Causar Medo (*Cause Fear*): imunidades, teste de Sabedoria, condição Amedrontado e repetição do teste.
- Raio do Caos (*Chaos Bolt*): ataque mágico, tabela de tipos de dano e ricochete entre alvos.
- Enfeitiçar Monstro (*Charm Monster*): teste de Sabedoria, condição Enfeitiçado, duração e encerramento por dano.
- Coroa Estelar (*Crown of Stars*): sete orbes, ataques como ação bônus, dano radiante e emissão de luz.
- Dança Macabra (*Danse Macabre*): animação de cadáveres, bônus de ataque/dano e comando mental.
- Demônio da Poeira (*Dust Devil*): redemoinho, dano e empurrão, movimento como ação bônus e nuvem de detritos.

A fonte de Chama Escaldante de Aganazzar, Ossos da Terra e Demônio da Poeira foi corrigida para *Elemental Evil Player's Companion* (EEPC).

A verificação estática confirma 94 registros no conjunto legado `supp-xge-`, 72 casos específicos no helper, nenhum caso duplicado e nenhum campo obrigatório literal vazio. Após o lote 6, restavam **22 entradas** das 89 pendências reais. O PR #9 foi integrado e o workflow #294 concluiu com sucesso.

Fontes consultadas:
- [Aganazzar's Scorcher — D&D Beyond](https://www.dndbeyond.com/spells/2369-aganazzars-scorcher)
- [Bones of the Earth — D&D Beyond](https://www.dndbeyond.com/spells/2371-bones-of-the-earth)
- [Catapult — D&D Beyond](https://www.dndbeyond.com/spells/2372-catapult)
- [Dust Devil — D&D Beyond](https://www.dndbeyond.com/spells/2376-dust-devil)
- [Catnap — referência de regras](https://dnd5e.wikidot.com/spell:catnap)
- [Cause Fear — referência de regras](https://dnd5e.wikidot.com/spell:cause-fear)
- [Danse Macabre — referência de regras](https://dnd-5e.fandom.com/wiki/Danse_Macabre)
- [Crown of Stars — referência de regras](https://dnd-5e.wikidot.com/spell:crown-of-stars)


## 15. Revisão editorial de magias — lote 7 (em validação)

A sétima rodada, preparada na branch `spell-mechanics-batch-07`, acrescenta regras mecânicas individualizadas a dez magias:

- Tremor Terrestre (*Earth Tremor*): área, teste de Destreza, dano, queda e terreno difícil.
- Flagelo Elemental (*Elemental Bane*): tipo de dano escolhido, dano adicional por turno e perda de Resistência.
- Drenar Vitalidade (*Enervation*): dano inicial, drenagem sustentada, recuperação de PV e condições de encerramento.
- Terra em Erupção (*Erupting Earth*): cubo de terreno, dano, teste de Destreza e terreno difícil.
- Flechas Flamejantes (*Flame Arrows*): aljava, limite de 12 munições, dano extra e encerramento do efeito por munição após acerto ou erro.
- Faca de Gelo (*Ice Knife*): ataque à distância, dano perfurante e explosão de frio mesmo quando o ataque erra.
- Convocação Infernal (*Infernal Calling*): rubi material, invocação de diabo, iniciativa própria e tentativa de controle.
- Invulnerabilidade (*Invulnerability*): componente de adamantina consumido e imunidade a todo dano enquanto houver Concentração.
- Espinho Mental (*Mind Spike*): alcance correto de 18 m, dano psíquico e rastreamento do alvo.
- Dispersar (*Scatter*): até cinco alvos, resistência de Sabedoria e teleporte para espaços desocupados no chão ou em piso dentro de 36 m do conjurador.

Foram corrigidas as fontes de cinco registros para *Elemental Evil Player's Companion* (EEPC): Tremor Terrestre, Flagelo Elemental, Terra em Erupção, Flechas Flamejantes e Faca de Gelo. As cinco também aparecem em *Xanathar's Guide to Everything*.

A revisão mecânica também corrigiu condições importantes: Drenar Vitalidade termina se o conjurador usar sua ação para outra coisa; Flechas Flamejantes perde a magia em cada munição quando ela acerta ou erra; o componente de Invulnerabilidade é consumido; e Dispersar usa o conjurador como referência para a distância dos destinos.

A verificação estática confirma 94 registros no conjunto legado `supp-xge-`, 82 casos específicos no helper, sem duplicações e sem campos obrigatórios literais vazios ou marcadores TODO/TBD. Após este lote, restam **12 entradas** das 89 pendências reais. O build #294, após o PR #9, concluiu com sucesso; o lote 7 ainda depende de revisão de PR e compilação após integração.

Fontes consultadas:
- [Earth Tremor — D&D Beyond](https://www.dndbeyond.com/spells/2378-earth-tremor)
- [Elemental Bane — D&D Beyond](https://www.dndbeyond.com/spells/2379-elemental-bane)
- [Erupting Earth — D&D Beyond](https://www.dndbeyond.com/spells/2380-erupting-earth)
- [Flame Arrows — D&D Beyond](https://www.dndbeyond.com/spells/2381-flame-arrows)
- [Ice Knife — D&D Beyond](https://www.dndbeyond.com/spells/2384-ice-knife)
- [Mind Spike — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:mind-spike)
- [Enervation — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:enervation)
- [Scatter — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:scatter)
- [Invulnerability — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:invulnerability)


## 12. Revisão de regras contextuais e fechamento do subconjunto Xanathar — branch de trabalho

A branch `spell-contextual-rules-dec-2026`, baseada no lote 8, acrescenta uma revisão de consequências e limitações que não ficam claras em resumos curtos, além de completar os dois últimos registros XGE que ainda não tinham regras mecânicas individualizadas.

### Portão / Portal

Os quatro registros equivalentes (nomes localizados e aliases nas bibliotecas 5e/2014 e 5.5e/2024) agora esclarecem:

- A abertura tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem atravessa aparece no espaço desocupado mais próximo do outro lado.
- O portal pode ser orientado em qualquer direção e tem de 1,5 m a 6 m de diâmetro.
- Divindades e governantes planares podem impedir a abertura em sua presença ou domínio.
- Para trazer uma criatura, o conjurador precisa pronunciar seu nome exato; pseudônimo, título ou apelido não basta. Se ela estiver em outro plano, é trazida/transportada para o lado do conjurador.
- A criatura não fica sob controle do conjurador, não vira sua aliada automaticamente e não é obrigada a cooperar. Pode ir embora, atacar ou ajudar, conforme o Mestre decidir.

Também foi corrigida a lista de classes no registro legado de 2014: Bruxo foi removido, mantendo Clérigo, Feiticeiro e Mago.

### Esfera Vitriólica

O registro agora informa a esfera de 6 m de raio, o dano ácido inicial de 10d4 e o dano posterior de 5d4 no final do próximo turno da criatura que falhar no teste de Destreza. Em sucesso, a criatura sofre apenas metade do dano inicial e não recebe o dano posterior. A progressão em espaços superiores aumenta o dano inicial em 2d4 por nível acima do 4º.

### Muralha de Luz

O registro agora especifica dimensões e orientação da parede, bloqueio de linha de visão, passagem de criaturas e objetos, iluminação emitida, teste de Constituição e cegueira, dano por permanecer na área e o feixe disparado com uma ação. Cada disparo reduz o comprimento da parede em 3 m, mesmo que erre; quando o comprimento chega a zero, a magia termina. A progressão de níveis superiores foi ajustada para refletir o dano da magia, não apenas o feixe.

### Verificação estática desta branch

- 94 identificadores `supp-xge-` encontrados no catálogo.
- 94 casos correspondentes em `withVerifiedSupplementData()`.
- Todos os 94 casos atribuem uma regra própria ao campo `mechanics`.
- Nenhum identificador desse subconjunto ficou sem caso mecânico individualizado.

Esta verificação é estática e limitada ao subconjunto identificado por `supp-xge-`. Não comprova a cobertura integral dos demais suplementos, não substitui a revisão editorial de todas as fichas e não equivale a compilação ou teste no Android. A branch ainda aguarda validação CI.

Fontes de consulta para esta rodada:
- [D&D Beyond — Gate, regras de 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Gate, regras de 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Vitriolic Sphere](https://www.dndbeyond.com/spells/2404-vitriolic-sphere)
- [Xanathar's Guide to Everything — Wall of Light, referência da magia](https://dnd5e.wikidot.com/spell:wall-of-light)


## 13. Revisão adicional exclusiva de D&D 5.5e — regras de 2024

Esta rodada alterou somente registros da biblioteca 5.5e (identificadores `55-`). Nenhum registro da edição 5e/2014 foi modificado neste lote. A conferência comparou os resumos existentes com as descrições de magia do SRD 5.2.1 / Basic Rules 2024 do D&D Beyond.

### Registros corrigidos ou ampliados

- **Flecha Ácida (*Melf's Acid Arrow*):** remove o estômago de víbora dos componentes materiais, mantendo o pó de folha de ruibarbo. O resumo agora distingue acerto, dano posterior e erro, em que só ocorre metade do dano inicial.
- **Mensageiro Animal:** explicita a Besta Miúda visível, o teste de Carisma e a regra de que uma Besta com ND diferente de 0 é automaticamente bem-sucedida. O conjurador informa um local que já visitou, descreve o destinatário de modo geral e transmite até 25 palavras. Corrige a distância diária para cerca de 40 km a pé ou 80 km voando; a Besta só retorna ao ponto de conjuração quando não consegue chegar antes do fim da magia.
- **Queda Suave:** explicita o gatilho de reação quando você ou uma criatura visível a até 18 m cai e o limite de até cinco criaturas protegidas.
- **Convocar Familiar (*Find Familiar*):** corrige o componente para incenso aceso no valor de 10 PO ou mais, consumido. Completa tipos de criatura, formas possíveis, iniciativa própria, condição de aliado, proibição de ataques, conexão telepática, uso dos sentidos, entrega de magias de toque com Reação e regras de dispensar/reaparecer.
- **Forma Gasosa:** corrige o componente para gaze; substitui a descrição antiga de Resistência a dano não mágico por Resistência a dano Contundente, Perfurante e Cortante; registra Imunidade à condição Caído, Vantagem em testes de resistência (não testes de atributo), pairar, ocupar o espaço de outra criatura, interação com líquidos, limitações de fala/objetos/ataques/magias e encerramento ao chegar a 0 PV ou usar ação Mágica. Inclui a progressão que permite uma criatura adicional por nível do espaço acima do 3º.
- **Respingos Ácidos (*Acid Splash*):** substitui a seleção antiga de uma ou duas criaturas por uma esfera de 1,5 m de raio centrada em um ponto no alcance. Todas as criaturas na esfera fazem seu próprio teste de Destreza.
- **Círculo da Morte:** mantém o dano 2024 de 8d8 necrótico e progressão de +2d8 por espaço acima do 6º nos dois registros duplicados 5.5e; remove o valor legado de 8d6 que ainda aparecia em uma dessas entradas e explicita a resistência de Constituição.

### Resultado da varredura

A varredura estática anterior havia encontrado três entradas 5.5e sem conteúdo mecânico explícito no campo próprio: Respingos Ácidos e duas declarações redundantes de Círculo da Morte. As três receberam regras explícitas ou correção de regra nesta rodada. Outros registros desta rodada tinham campo mecânico preenchido, mas continham detalhes de 2014 incompletos ou incorretos para a edição 2024; esses também foram corrigidos.

A revisão foi limitada às fichas identificadas nesta rodada. Ela não comprova que todas as 566 magias únicas da 5.5e estejam editorialmente perfeitas, nem substitui a validação CI e testes na aplicação.

Fonte principal consultada:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1 e diferenças em relação ao SRD 5.1](https://www.dndbeyond.com/srd)

## 14. Revisão adicional exclusiva de D&D 5.5e — regras contextuais

Esta rodada alterou somente seis registros com IDs `55-`; não modificou fichas da edição 2014. Os resumos foram comparados com as descrições do SRD 5.2.1 / Basic Rules 2024.

- **Marca do Caçador (*Hunter's Mark*):** corrige o dano adicional para 1d6 de Força sempre que o conjurador acerta o alvo com uma jogada de ataque, sem restringir a ataques com arma. Mantém a Vantagem em Percepção e Sobrevivência para encontrá-lo e o redirecionamento da marca após o alvo cair a 0 PV.
- **Imagem Espelhada (*Mirror Image*):** substitui a regra vaga por três duplicatas e o procedimento de 1d6 por duplicata restante; resultado 3 ou maior desvia o acerto para uma cópia, que é destruída. Registra que as cópias ignoram outros danos e efeitos e que Cego, Percepção às Cegas e Visão Verdadeira anulam a proteção.
- **Esfera Flamejante (*Flaming Sphere*):** corrige o componente material para uma bola de cera e a área para 1,5 m de diâmetro, não raio. Inclui o teste ao terminar o turno próximo, colisão com espaço ocupado, interrupção do movimento, transposição de barreiras/vãos, ignição de objetos não vestidos ou carregados e iluminação emitida.
- **Raio Lunar (*Moonbeam*):** remove a Desvantagem indevida para metamorfos. Acrescenta o teste quando o cilindro aparece ou se move sobre uma criatura, o retorno de formas transformadas à forma verdadeira em falha, a restrição de transformação enquanto dentro da área e o limite de uma resistência por criatura por turno.
- **Padrão Hipnótico (*Hypnotic Pattern*):** corrige o material para uma pitada de confete e explicita que somente criaturas na área capazes de ver o padrão fazem o teste; em falha ficam Enfeitiçadas e Incapacitadas, com deslocamento 0.
- **Medo (*Fear*):** corrige o componente material para uma pena branca e explicita que a criatura usa Disparada e se afasta em cada turno, exceto quando não há para onde ir; a repetição do teste ocorre quando termina o turno sem linha de visão para o conjurador.

Esta rodada não altera o catálogo 2014 e não cria ainda a distribuição opcional da biblioteca. A implementação de download, armazenamento offline, atualização e remoção do pacote permanece uma tarefa arquitetural separada.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 15. Terceira rodada de revisão exclusiva da 5.5e

Esta rodada alterou oito registros com IDs `55-`, sempre com base nas regras de 2024 do SRD 5.2.1. Nenhum registro 2014 foi modificado.

- **Comando:** corrige a duração para Instantânea, inclui Bardo na lista de classes e detalha os cinco comandos e seus efeitos no próximo turno.
- **Santuário:** atualiza o gatilho para jogadas de ataque e magias que causam dano, preserva a exceção para efeitos de área, explicita que cada atacante só faz um teste por turno e mantém a condição de término quando o protegido faz uma jogada de ataque, conjura uma magia ou causa dano.
- **Passos Largos (*Longstrider*):** inclui Bardo na lista de classes e adiciona a progressão que permite atingir uma criatura adicional por nível do espaço acima do 1º.
- **Passos sem Pegadas (*Pass without Trace*):** corrige o componente material para cinzas de visco queimado e descreve a Emanação de 9 m; o benefício de +10 em Furtividade e a ausência de rastros só se aplicam enquanto as criaturas escolhidas estiverem na aura. Remove a imunidade ampla a rastreamento não mágico, que não consta no texto 2024.
- **Localizar Objeto:** inclui Paladino entre as classes; acrescenta a direção de movimento do objeto, as condições para localizar um objeto específico ou o mais próximo de um tipo e a regra de bloqueio por qualquer espessura de chumbo no caminho direto.
- **Muralha de Vento:** substitui a versão reduzida por suas regras 2024: parede em trajeto contínuo pelo solo, teste de Força e 4d8 de dano contundente quando surge, além das regras para gases, criaturas voadoras, objetos, materiais leves, projéteis comuns e criaturas em forma gasosa.
- **Caminhar Sobre as Águas:** remove o efeito legado que elevava automaticamente criaturas submersas. Explicita o movimento sobre superfícies líquidas, o dano de calor ao atravessar lava, a ação bônus para entrar no líquido ou retornar à superfície e a interação quando o alvo cai.
- **Vínculo Planar:** completa a exigência de permanecer no alcance durante toda a conjuração, a duração estendida de magias de invocação/criação, o comportamento de criaturas hostis, o retorno após cumprir ordens e as durações de espaços de 6º a 9º círculo.

A validação desta rodada é estática, por conferência dos oito registros e dos campos alterados. A compilação CI e os testes no aplicativo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 16. Quarta rodada de revisão exclusiva da 5.5e

Esta rodada revisou seis registros com IDs 55- em comparação com as descrições de 2024 do SRD 5.2.1. Nenhuma ficha 2014 foi alterada.

- **Escuridão:** inclui a opção de conjurar sobre um objeto que não esteja sendo vestido ou carregado, a Emanação de 4,5 m, o bloqueio ao cobrir o objeto com algo opaco e a interação com Luz Plena/Penumbra criadas por magias de 2º círculo ou inferior. Remove a regra herdada de espalhar-se ao redor de esquinas.
- **Visão no Escuro:** corrige o componente material para cenoura seca e o alcance para 45 m.
- **Luz do Dia:** acrescenta a opção de conjurar sobre objeto, a Emanação de 18 m e o bloqueio da luz ao cobrir o objeto com algo opaco; mantém a interação com Escuridão de 3º círculo ou inferior.
- **Sugestão:** acrescenta o limite de 25 palavras e explicita que o alvo precisa ouvir e compreender a sugestão, que deve parecer possível e não causar dano óbvio ao alvo ou a seus aliados.
- **Encontrar Montaria:** completa as regras de montaria controlada, iniciativa, desaparecimento, telepatia, Vínculo Vital, estatísticas do bloco, Pancada Sobrenatural e ações especiais conforme o tipo Celestial, Feérico ou Corruptor.
- **Muralha de Fogo:** acrescenta o teste inicial quando a muralha aparece, a opacidade, os gatilhos completos de dano e a progressão de +1d8 por espaço acima do 4º.

A validação foi estática, por conferência dos seis registros e de seus campos. Compilação CI e testes em dispositivo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 17. Quinta rodada de revisão exclusiva da 5.5e

Esta rodada revisou cinco registros com IDs 55- e corrigiu Santuário após conferência final direta do texto 2024. Nenhuma ficha 2014 foi alterada.

- **Contramágica:** completa o requisito de ver uma criatura a até 18 m conjurando magia com componente Verbal, Somático ou Material. Em falha no teste de Constituição, a magia se dissipa, a ação/ação bônus/Reação usada é desperdiçada, mas o espaço de magia não é gasto.
- **Convocar Familiar:** acrescenta a regra de familiar único. Conjurar novamente enquanto já possui um familiar faz com que ele assuma outra forma elegível, em vez de criar um segundo familiar.
- **Encontrar Montaria:** acrescenta telepatia de 1,6 km, Vínculo Vital, estatísticas, deslocamentos, ataque e traços/ações especiais do bloco Montaria Sobrenatural.
- **Animar Mortos:** detalha o comando mental como ação bônus, alcance de 18 m, comando simultâneo de múltiplos mortos-vivos, comportamento quando não recebem ordens, controle de 24 horas e manutenção do controle sobre até quatro criaturas.
- **Animar Objetos:** substitui a regra antiga de quantidade fixa por limite baseado no modificador de conjuração e no tamanho dos objetos; inclui requisitos de alvo, bloco de estatísticas, iniciativa, comando, comportamento sem ordem, reversão a objeto ao chegar a 0 PV e progressão do dano.
- **Santuário:** a conferência direta do SRD 5.2.1 confirmou que a magia termina se o protegido fizer uma jogada de ataque, conjurar uma magia ou causar dano. A ficha também passa a explicitar que cada criatura só faz o teste de resistência uma vez por turno. A exceção para efeitos de área permanece.

A validação estática conferiu os seis registros e confirmou que as alterações estão limitadas a IDs 55-. A compilação CI e os testes funcionais no aplicativo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 18. Sexta rodada de revisão exclusiva da 5.5e — conjurações

A revisão comparou cinco registros de conjuração com o SRD 5.2.1 e manteve todas as alterações em IDs `55-`.

- **Conjurar Animais:** as duas declarações duplicadas recebem as regras de 2024: a matilha espectral pode mover-se até 9 m quando o conjurador se move; dano cortante de 3d10 com teste de Destreza nos gatilhos de proximidade e limite de uma resistência por criatura por turno.
- **Conjurar Elemental:** as duas declarações duplicadas passam a usar o dano e a condição Contido no teste inicial, a repetição no início do turno da criatura e o dano adicional de 4d8 quando falha novamente. Um sucesso não causa dano nem aplica Contido. A progressão é +2d8 por nível de espaço acima do 5º.
- **Conjurar Elementais Menores:** corrige a progressão para +2d8 por nível de espaço acima do 4º.
- **Conjurar Celestial:** substitui a entrada resumida pela coluna de luz de 3 m de raio e 12 m de altura, com escolha entre cura de 4d12 + modificador ou dano radiante de 6d12, movimento da coluna e limite de uma aplicação por criatura por turno.
- **Conjurar Feérico:** adiciona a magia 2024 que ainda não estava cadastrada: espírito Médio do Feywild, ataque mágico corpo a corpo, 3d12 + modificador de conjuração de dano psíquico, condição Amedrontado e teleporte com ataque como ação bônus; progressão de +2d12 por espaço acima do 6º.

A conferência estática confirmou que as duas fichas duplicadas de Conjurar Animais e Conjurar Elemental foram atualizadas. Não foram alteradas fichas 2014. A compilação CI e o teste no Android continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Conjure Animals e Conjure Celestial](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Conjure Elemental, Conjure Fey e Conjure Minor Elementals](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 19. Sétima rodada de revisão exclusiva da 5.5e — controle e áreas persistentes

Esta rodada revisou seis registros com IDs `55-` em comparação com o SRD 5.2.1. Nenhuma ficha 2014 foi alterada.

- **Compulsão:** detalha o encanto inicial, a escolha de direção horizontal como ação bônus, o movimento pelo trajeto mais seguro e o novo teste de Sabedoria após o deslocamento.
- **Tentáculos Negros:** corrige o teste para Força, o dano de 3d6 contundente na falha e a condição Contido; detalha os gatilhos de entrada/início e término do turno, o limite de uma resistência por turno e a fuga com Força (Atletismo). As duas declarações duplicadas foram atualizadas.
- **Névoa Mortal:** completa a esfera de 6 m de raio, o teste de Constituição com metade do dano em sucesso, a regra de apenas uma resistência por criatura por turno, o deslocamento de 3 m para longe do conjurador no início dos turnos e a dispersão por vento forte; inclui +1d8 por espaço acima do 5º.
- **Dominar Monstro e Dominar Pessoa:** atualiza as duas declarações duplicadas de Dominar Monstro e a ficha de Dominar Pessoa com o comando para usar uma Reação, que também consome a Reação do conjurador. Dominar Monstro recebe ainda o aumento de duração para até 8 horas com espaço de 9º círculo.

A checagem estática conferiu as dez declarações envolvidas, incluindo os duplicados. A validação ainda não equivale à compilação do projeto ou a teste funcional no dispositivo.

Fontes consultadas:
- [D&D Beyond — Compulsion e Evard's Black Tentacles](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Cloudkill](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Dominate Monster e Dominate Person](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 20. Oitava rodada de revisão exclusiva da 5.5e — magias de alto círculo

Esta rodada revisou seis registros de D&D 5.5e e comparou os resumos com o SRD 5.2.1. Nenhuma ficha da edição 2014 foi modificada.

- **Globo de Invulnerabilidade:** especifica a Emanação imóvel de 3 m, que magias de 5º círculo ou inferior conjuradas de fora não afetam criaturas/objetos na área e que a região é excluída de áreas de efeito. Completa a progressão: cada nível do espaço acima do 6º bloqueia um círculo adicional.
- **Desintegrar:** atualiza as duas declarações duplicadas. Detalha o teste de Destreza, o dano 10d6 + 40, a desintegração do alvo e de itens não mágicos quando reduzido a 0 PV, a possibilidade de retorno apenas por Ressurreição Verdadeira ou Desejo, a destruição automática de objetos Grandes ou menores e a destruição de uma porção de 3 m cúbicos de objetos Enormes ou maiores.
- **Inverter a Gravidade:** atualiza as duas declarações duplicadas. Explica a queda para cima, o impacto em tetos/objetos ancorados, a suspensão no topo do cilindro e a queda de retorno ao fim da magia.
- **Jaula de Força:** detalha a diferença entre jaula e caixa sólida, dimensões, barras, criaturas parcialmente dentro, bloqueio de matéria/magias na caixa, teste de Carisma para teleporte/viagem planar, bloqueio do Plano Etéreo e imunidade a Dissipar Magia.
- **Tempestade de Fogo:** remove uma restrição antiga sobre estruturas que não consta na regra 2024. Mantém até dez cubos contíguos, teste de Destreza, dano de 7d10 e ignição de objetos inflamáveis que não estejam sendo vestidos ou carregados.
- **Terremoto:** atualiza as duas declarações duplicadas. Completa os testes recorrentes no momento da conjuração e ao fim dos turnos, as fissuras 1d6, a queda nelas, o dano periódico a estruturas, o colapso e o teste para escapar de escombros.

A conferência estática verificou os seis registros e as duplicatas de Desintegrar, Inverter a Gravidade e Terremoto. Não houve build CI nem teste dentro do Android nesta rodada.

Fontes consultadas:
- [D&D Beyond — Globe of Invulnerability e Disintegrate](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Reverse Gravity, Forcecage e Fire Storm](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Earthquake](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 21. Revisão de nomes em português e preenchimento de fichas incompletas

Esta rodada padroniza os nomes de magias do SRD 5.1/5.2.1 pela correspondência inglês–português do glossário de magias do Pocket DM. O próprio glossário identifica a tradução e a curadoria como trabalho do Pocket DM; ele usa os títulos ingleses do SRD 5.1/5.2 sob CC BY 4.0. Portanto, os termos em português foram adotados como referência editorial consistente, não apresentados como tradução oficial da Wizards of the Coast. A biblioteca mantém 2014 e 2024 em registros separados; a padronização não funde regras entre edições.

### Correções de nomenclatura

- Corrigidos nomes que usavam uma tradução literal ou um rótulo antigo, incluindo **Escudo**, **Toque Necrótico**, **Luzes Dançantes**, **Prestidigitação Arcana**, **Retirada Acelerada**, **Vitalidade Vazia**, **Aprimorar Atributo**, **Passos Largos**, **Passo Sem Rastro**, **Pele-Casca**, **Escudo Ardente**, **Paralisar Pessoa**, **Paralisar Monstro**, **Reflexos**, **Nevasca**, **Destruição Divina**, **Destruição Radiante**, **Destruição Cauterizante**, **Mau Olhado**, **Palavra de Regresso**, **Dança Irresistível**, **Cárcere de Energia**, **Muralha de Energia**, **Moléstia**, **Reencarnar**, **Invocar Animais**, **Invocar Elemental** e **Invocar Feérico**.
- Os 15 registros de D&D Beyond Drops receberam traduções editoriais em português. Como esses títulos não constam do glossário SRD consultado, as versões PT-BR foram criadas editorialmente e não são apresentadas como traduções oficiais; o nome original em inglês foi preservado em `englishName`, aparece como subtítulo e continua pesquisável.
- Os nomes em inglês dos registros padronizados também ficam guardados em `englishName`; a busca do aplicativo aceita português e inglês sem alterar o identificador persistente da magia.

### Fichas completadas

- Cinco magias da biblioteca 2014 que tinham nível, alcance, área, dano e/ou salvaguarda, mas não tinham regras contextualizadas no campo `mechanics`, receberam a descrição de gatilhos, alvos, consequências, objetos afetados e progressões: **Repreensão Diabólica**, **Círculo da Morte**, **Tempestade de Fogo**, **Nuvem Incendiária** e **Chuva de Meteoros**.
- Na 5.5e, **Porta Dimensional** passou a expor separadamente o dano de força por chegada em espaço ocupado; **Sonho** agora separa salvaguarda e dano psíquico; **Danação** expõe a opção de dano adicional; **Cárcere de Energia** informa a salvaguarda de Carisma para escapar por teleporte; e **Convocar Montaria** expõe o ataque e o dano da Montaria Sobrenatural em campos próprios.

### Verificação e fontes

- A biblioteca conserva os IDs e os registros duplicados para não alterar referências salvas; a normalização é aplicada antes da deduplicação de exibição.
- Glossário inglês–português do SRD: https://pocketdm.com.br/glossario/magias
- Regras 2014: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells
- Regras 2024: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions
- SRD e licença: https://www.dndbeyond.com/srd
- As traduções dos 15 D&D Beyond Drops são editoriais, não oficiais; o original permanece pesquisável.

### Ajustes nominais adicionais após conferência do glossário

A segunda varredura acrescentou mais 24 aliases canônicos, chegando a 160 registros com nome PT-BR e título original em inglês. Foram corrigidos, entre outros: **Esquentar Metal**, **Tempestade Glacial**, **Lendas e Histórias**, **Identificar**, **Turvar**, **Remeter**, **Terreno Alucinatório**, **Aprimorar Atributo**, **Vínculo Telepático**, **De Carne para Pedra**, **Encontrar Armadilhas**, **Nevasca**, **Despedaçar**, **Suplício**, **Moléstia** e **Dominar Fera**.

O verbete de **Sonho** também passou a explicar a espera até o alvo dormir, a condição do mensageiro em transe, a conversa e a lembrança do sonho, o encerramento voluntário e o limite de dez palavras da mensagem aterrorizante.
- A falha do build #299 apontou três chamadas a `s(...)` no lote inicial, apesar de o helper local naquele bloco se chamar `sp(...)`. As três chamadas foram ajustadas; a compilação CI após a revisão ainda precisa confirmar a correção.

## Décima rodada — correção de compilação e aliases 5.5e

A falha do workflow #301 foi rastreada até três registros da edição 2024: **Animar Objetos**, **Animar Mortos** e **Convocar Montaria**. Eles chamavam o helper local com os nomes de parâmetros `rules` e `up`, mas esse helper declara `mechanics` e `higher`. Os argumentos foram alinhados à assinatura Kotlin; não foi necessário alterar o workflow para contornar a compilação.

A ficha de **Animar Objetos** agora explicita, além de CA, PV e ataque já estruturados, as imunidades a dano de veneno e psíquico, as cinco imunidades a condições, Percepção às Cegas de 9 m, Percepção passiva 6, idiomas compreendidos e os seis valores de atributo do Constructo Animado. Esses detalhes foram conferidos com o SRD 5.2.1 de 2024.

Foram acrescentados 30 pares canônicos de nome inglês e nome PT-BR para registros 5.5e, preservando os IDs e habilitando a pesquisa pelos dois idiomas. Entre os títulos conferidos estão **Turvar** (Blur), **Identificar** (Identify), **Escudo Ardente** (Fire Shield), **Convocar Montaria** (Find Steed), **Animar Objetos** (Animate Objects) e **Animar Mortos** (Animate Dead). O total acumulado do mapa de nomes/aliases passou de 160 para **190**.

O glossário do Pocket DM é uma referência editorial em português para os títulos do SRD, não uma alegação de que todas as escolhas sejam traduções oficialmente licenciadas. As mecânicas dos três registros foram comparadas com as descrições oficiais em inglês do SRD 5.2.1: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions. A compilação Android da nova versão ainda precisa ser confirmada pelo workflow após a integração.


## Décima primeira rodada — Identificar (2024)

O registro **Identificar** da 5.5e foi cotejado com a descrição do SRD 5.2.1. O componente material foi corrigido para uma pérola que vale 100 PO ou mais; a pena de coruja pertence ao registro antigo e foi removida desta ficha 2024. A regra agora especifica que o objeto deve ser tocado durante toda a conjuração, revela propriedades, uso, necessidade de Sintonização, cargas, magias em andamento e o nome da magia que criou o item. Ao tocar uma criatura durante toda a conjuração, a magia revela quais magias a afetam.

Fonte mecânica oficial (SRD 5.2.1, inglês): https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions. A forma PT-BR **Identificar** segue o glossário SRD do Pocket DM: https://pocketdm.com.br/magias.


## 22. Décima segunda rodada — revisão de regras e campos estruturados 5.5e

Esta rodada corrige três fichas de D&D 5.5e após comparação com o SRD 5.2.1. Nenhum registro 2014 foi alterado.

- **Aprimorar Atributo (*Enhance Ability*):** remove Constituição da lista de atributos elegíveis e remove os 2d6 PV temporários, que não fazem parte da magia de 2024. A lista de classes passa a incluir Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro e Mago. A progressão agora permite atingir uma criatura adicional por nível do espaço acima do 2º, podendo escolher um atributo diferente para cada alvo.
- **Aumentar/Reduzir (*Enlarge/Reduce*):** corrige as classes para Bardo, Druida, Feiticeiro e Mago. A ficha esclarece que o objeto alvo não pode estar sendo vestido ou carregado, que itens carregados acompanham a mudança de tamanho, e que itens soltos, armas arremessadas e munições retornam ao tamanho normal nos gatilhos descritos. Aumentar e Reduzir mudam o alvo em uma categoria de tamanho; a magia afeta ataques com armas e Ataques Desarmados, com +1d4 ou -1d4 (mínimo 1). O dano agora também aparece no campo estruturado.
- **Banquete de Heróis (*Heroes' Feast*):** corrige a lista de classes para Bardo, Clérigo e Druida, o alcance para Pessoal e a área para um cubo desocupado de 3 m adjacente ao conjurador. Substitui os benefícios herdados de 2014 pelos efeitos 2024: Resistência a dano de veneno, Imunidade às condições Amedrontado e Envenenado, aumento de 2d10 no máximo de PV e recuperação dos mesmos PV. O campo estruturado de PV foi preenchido.
- Os três registros mantêm os identificadores internos; **Banquete de Heróis** e **Aumentar/Reduzir** passam a ter pares inglês/PT-BR pesquisáveis.

Fontes mecânicas oficiais (SRD 5.2.1): [Enhance Ability e Enlarge/Reduce](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Heroes' Feast](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). Referência editorial para os títulos em português: [Pocket DM](https://pocketdm.com.br/magias).

A conferência estática confirma que as fichas mantêm os IDs e se limitam à 5.5e. A compilação Android, assinatura e geração dos artefatos da v1.99 ainda dependem da integração e execução do workflow.


## 23. Revisão editorial e nomenclatura suplementar — 9 de dezembro de 2026

**Base de comparação:** branch `main`, EDM2.0 v1.99 / versionCode 100. O workflow #305 da base terminou com sucesso. As alterações desta rodada estão isoladas na branch `fix/spell-library-content-audit-2026-12-09` e ainda dependem de integração e novo build.

### Regras mecânicas acrescentadas

Foi criado `withCompletedSupplementMechanics()`, aplicado ao catálogo antes da deduplicação de exibição. A rotina acrescenta resumos mecânicos individualizados a 20 registros de *Arcana Unleashed*:

- Aura de Evasão (*Aura of Evasion*): emanação, Vantagem em salvaguardas de Destreza e efeitos em sucesso/falha.
- Detonar (*Detonate*): salvaguarda inicial, explosão secundária e consequência quando o alvo morre na primeira explosão.
- Distância Distorcida (*Distorted Distance*): esfera de 18 m, teste de Inteligência, terreno difícil e benefício alternativo para aliados.
- Percepção Fraturada (*Fractured Awareness*): dano psíquico, penalidade em testes de d20 e repetição da salvaguarda.
- Anel Relampejante (*Lightning Ring*): emanação de 3 m, gatilhos de dano e feixe de 18 m.
- Momento de Presciência (*Moment of Prescience*): gatilhos para transformar um acerto inimigo em 1 ou uma falha própria em 20.
- Lucubração de Mordenkainen (*Mordenkainen's Lucubration*): recuperação limitada de espaços de magia.
- Lanterna Espiritual (*Spirit Lantern*): coleta e consumo de fragmentos de alma para efeitos diferentes.
- Invocar Dinossauro (*Summon Dinosaur*): formas disponíveis e comando da criatura.
- Lamento da Banshee (*Wail of the Banshee*): limite de alvos, dano, surdez e efeito letal contra criaturas enfraquecidas.
- Ondas de Exaustão (*Waves of Exhaustion*): cone recorrente, limite de 4 níveis e remoção dos níveis concedidos quando a magia termina.
- Instilar Dúvida (*Inflict Doubt*): penalidade a testes de d20 sem dano.
- Sesta Mágica (*Catnap*), Drenar Vitalidade (*Enervation*), Dragão Ilusório (*Illusory Dragon*), Invulnerabilidade (*Invulnerability*), Inundação de Energia Negativa (*Negative Energy Flood*) e Murchar e Florescer (*Wither and Bloom*): regras detalhadas ou recuperação de informações mecânicas já publicadas para as mesmas magias em outras fontes.
- Palavra de Poder: Dor (*Power Word Pain*) e Fixar (*Transfix*): dano de força e condição Enfeitiçado com salvaguardas e gatilhos; efeitos de aproximação e dano psíquico.

A revisão usa como referência o material oficial de *Arcana Unleashed* e o artigo de D&D Beyond sobre magias de alto círculo. As sínteses em português são resumos próprios; não substituem a leitura do texto integral da fonte. Referências: [D&D Beyond — Arcana Unleashed](https://www.dndbeyond.com/sources/dnd/au) e [Master the Weave: 12 New High-Level Spells from Arcana Unleashed](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from).

### Normalização dos nomes

O mapa `canonicalPtBrSpellNames` passa a conter **291 pares de nome inglês e nome PT-BR**. Foram acrescentadas equivalências para os registros de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn*, além de correções de termos do SRD nas duas edições, preservando IDs e aliases pesquisáveis.

Entre os ajustes relevantes estão Celeridade (*Haste*), Contramagia (*Counterspell*), Convocar Relâmpagos (*Call Lightning*), Círculo de Teleporte (*Teleportation Circle*), Âncora Planar (*Planar Binding*), Portal (*Gate*), Transição Planar (*Plane Shift*), Forma Etérea (*Etherealness*), Rajada Prismática (*Prismatic Spray*), Inverter a Gravidade (*Reverse Gravity*), Bolha Ácida (*Acid Splash*), Leque Cromático (*Color Spray*), Chuva de Meteoros (*Meteor Swarm*), Névoa Mortal (*Cloudkill*), Malogro (*Blight*) e Muralha de Energia (*Wall of Force*).

A referência de nomenclatura é o glossário comunitário/editorial do Pocket DM; esses títulos em português não são apresentados como traduções oficiais licenciadas pela Wizards of the Coast. Os nomes originais continuam disponíveis para pesquisa. Referência: [Pocket DM — Glossário de Magias](https://pocketdm.com.br/magias).

### Limite de cobertura desta rodada

O catálogo contém 33 declarações de *Arcana Unleashed* e 19 de *Forgotten Realms: Heroes of Faerûn*. Esta rodada acrescenta 20 regras próprias em *Arcana Unleashed* e pares inglês/PT-BR para os dois conjuntos. Permanecem declarações suplementares sem regra própria individualizada, especialmente em *Forgotten Realms: Heroes of Faerûn*. Algumas podem herdar campos de outra declaração da mesma magia durante a deduplicação; isso não substitui a comparação individual com a fonte original.

Os 215 marcadores genéricos de classes e as 92 instruções genéricas de níveis superiores continuam cobertos pelos mapeamentos existentes. A cobertura integral dos suplementos e a remoção dos duplicados na fonte Kotlin continuam pendentes.

### Validação

- A alteração foi preparada em `fix/spell-library-content-audit-2026-12-09`, sem modificar a `main` nesta etapa.
- O workflow #305 da `main` anterior passou; ainda é necessário executar a CI desta atualização depois da integração.
- Ainda não há confirmação de teste funcional em dispositivo físico ou emulador.


### Ajustes de versões reimpressas em Arcana Unleashed

A revisão também substitui regras herdadas de edições anteriores quando o suplemento apresenta mudanças específicas para 2024:

- **Drenar Vitalidade (*Enervation*):** dano inicial de 6d8 necrótico; nas rodadas seguintes, o conjurador pode usar uma Ação Bônus para causar 2d8 automaticamente, sem nova salvaguarda. A cura do conjurador continua sendo metade do dano causado.
- **Inundação de Energia Negativa (*Negative Energy Flood*):** 3d10 + 25 de dano necrótico em falha na salvaguarda de Constituição, metade em sucesso; Mortos-vivos recebem 3d10 PV temporários. Um Humanoide morto pelo efeito se ergue como Zumbi por 24 horas.
- **Murchar e Florescer (*Wither and Bloom*):** dano atualizado para 3d6 necrótico e salvaguarda de Constituição; uma criatura na área pode gastar um Dado de Vida para recuperar PV.
- **Palavra de Poder: Dor (*Power Word Pain*):** o dano de força é aplicado mesmo a criaturas acima de 100 PV; a condição Enfeitiçado e as penalidades adicionais dependem do limite de PV.

Esses valores foram conferidos com referências de regras da edição 2024 para *Arcana Unleashed*. As páginas de referência de terceiros não substituem a fonte licenciada; os resumos permanecem sujeitos a revisão editorial direta contra o livro. Referências de apoio: [Enervation — D20Hero](https://d20hero.online/2024/spells/enervation/), [Wither and Bloom — D20Hero](https://d20hero.online/2024/spells/wither-and-bloom/), [Negative Energy Flood — D&D 2024](https://dnd2024.wikidot.com/spell:negative-energy-flood) e [Power Word Pain — D20Hero](https://d20hero.online/2024/spells/power-word-pain/).


## 24. Revisão individual de Tasha's Cauldron of Everything — 9 de dezembro de 2026

Esta rodada cobre as **21 entradas identificadas no catálogo com prefixo `supp-tce-`**. Cada uma recebeu uma regra mecânica individual no helper, sem alterar os registros da biblioteca 2014 nem dados personalizados.

### Magias cotejadas

- **Lâmina do Desastre** (*Blade of Disaster*): dois ataques mágicos por ativação, dano de força, crítico com 18–20, dano crítico adicional, reposicionamento e passagem por barreiras.
- **Lâmina Trovejante** (*Booming Blade*): ataque com arma, gatilho de movimento voluntário e progressão por nível de personagem.
- **Sonho do Véu Azul** (*Dream of the Blue Veil*): participantes voluntários, inconsciência, requisito do mundo de destino, transporte e interrupção por dano.
- **Lâmina de Chama Verde** (*Green-Flame Blade*): ataque principal, salto de fogo e progressão do dano nos dois alvos.
- **Fortaleza Intelectual** (*Intellect Fortress*): resistência psíquica, Vantagem nas três salvaguardas mentais e alvos adicionais por espaço.
- **Isca Relampejante** (*Lightning Lure*): salvaguarda de Força, puxão, distância necessária para causar dano e progressão do truque.
- **Farpas Mentais** (*Mind Sliver*): salvaguarda de Inteligência, dano psíquico, penalidade de 1d4 na próxima salvaguarda e progressão.
- **Sudário Espiritual** (*Spirit Shroud*): tipos de dano, distância, bloqueio de recuperação de PV, redução de deslocamento e escalonamento.
- **Invocar Aberração** (*Summon Aberration*): formas Observador, Slaad e Criatura Estelar; comando, iniciativa, desaparecimento e progressão do bloco.
- **Invocar Fera** (*Summon Beast*): ambientes Ar, Terra e Água; comando, iniciativa, desaparecimento e progressão do bloco.
- **Invocar Celestial** (*Summon Celestial*): formas Vingador e Defensor; comando, iniciativa e progressão do bloco.
- **Invocar Construto** (*Summon Construct*): materiais Argila, Metal e Pedra; aparência, comando, iniciativa e progressão do bloco.
- **Invocar Elemental** (*Summon Elemental*): opções Ar, Terra, Fogo e Água; comando, iniciativa e progressão do bloco. O mapa de classes também registra a opção exclusiva de Água para o Bruxo do Patrono Abissal.
- **Invocar Feérico** (*Summon Fey*): estados Furioso, Alegre e Travesso; comando, iniciativa e progressão do bloco.
- **Invocar Ínfero** (*Summon Fiend*): formas Demônio, Diabo e Iugolote; comando, iniciativa e progressão do bloco.
- **Invocar Criatura das Sombras** (*Summon Shadowspawn*): emoções Fúria, Desespero e Medo; comando, iniciativa e progressão do bloco.
- **Invocar Morto-Vivo** (*Summon Undead*): formas Fantasmagórica, Pútrida e Esquelética; comando, iniciativa e progressão do bloco.
- **Explosão de Espadas** (*Sword Burst*): emanação, salvaguarda de Destreza, dano de força e progressão do truque.
- **Mistura Cáustica de Tasha** (*Tasha's Caustic Brew*): linha, salvaguarda, ácido persistente, ação para remover e progressão por espaço.
- **Chicote Mental de Tasha** (*Tasha's Mind Whip*): salvaguarda de Inteligência, dano, bloqueio de Reação, escolha limitada de ações e alvos adicionais.
- **Disfarce Sobrenatural de Tasha** (*Tasha's Otherworldly Guise*): escolha planar, imunidades, voo, bônus de CA, ataques mágicos e substituição do atributo de ataque/dano.

### Metadados e nomes

As 21 entradas já possuíam equivalência inglês/PT-BR e mapeamento de classes no catálogo. Foram completados os detalhes de componentes materiais e seus valores mínimos quando a magia os exige. Também foi explicitada a exceção de Invocar Elemental para o Bruxo do Patrono Abissal, restrita à forma Água.

### Limites que permanecem

- Os nove feitiços de invocação usam blocos de estatísticas próprios. Esta rodada registra suas escolhas, funcionamento, comando e progressão, mas **não incorpora os nove blocos completos de estatísticas ao visualizador**. Isso permanece como trabalho separado.
- **Lâmina do Desastre** aparece também em *Forgotten Realms: Heroes of Faerûn* com uma versão mecânica de 2024. A rotina atual de deduplicação agrupa entradas pelo nome normalizado e combina o campo mais longo; portanto, a precedência visual entre a versão de Tasha e a reimpressão de 2024 precisa de uma decisão específica antes de considerar o caso resolvido no aplicativo.
- As regras foram comparadas com referências públicas de consulta e com a documentação oficial de D&D Beyond sobre as magias de invocação. As páginas individuais de consulta são transcrições secundárias; o texto integral licenciado do livro não ficou disponível nesta revisão. Os resumos são paráfrases originais e não uma certificação editorial literal do livro.

Referências de consulta: [D&D Beyond — Spell Spotlight: New Summoning Spells](https://www.dndbeyond.com/posts/924-spell-spotlight-new-summoning-spells-from-tashas); [Lâmina do Desastre](https://dnd5e.wikidot.com/spell:blade-of-disaster); [Lâmina Trovejante](https://dnd5e.wikidot.com/spell:booming-blade); [Sonho do Véu Azul](https://dnd5e.wikidot.com/spell:dream-of-the-blue-veil); [Lâmina de Chama Verde](https://dnd5e.wikidot.com/spell:green-flame-blade); [Fortaleza Intelectual](https://dnd5e.wikidot.com/spell:intellect-fortress); [Isca Relampejante](https://dnd5e.wikidot.com/spell:lightning-lure); [Farpas Mentais](https://dnd5e.wikidot.com/spell:mind-sliver); [Sudário Espiritual](https://dnd5e.wikidot.com/spell:spirit-shroud); páginas individuais de [invocação](https://dnd5e.wikidot.com/spells:optional); [Explosão de Espadas](https://dnd5e.wikidot.com/spell:sword-burst); [Mistura Cáustica de Tasha](https://dnd5e.wikidot.com/spell:tashas-caustic-brew); [Chicote Mental de Tasha](https://dnd5e.wikidot.com/spell:tashas-mind-whip); [Disfarce Sobrenatural de Tasha](https://dnd5e.wikidot.com/spell:tashas-otherworldly-guise).

### Validação desta rodada

- [x] 21 IDs TCE possuem regras individualizadas no helper.
- [x] 21 equivalências inglês/PT-BR e mapeamentos de classe conferidos no código.
- [x] Componentes materiais com preço ou objeto específico detalhados.
- [x] Assertions do workflow adicionadas para impedir remoção acidental dos 21 overrides e de metadados críticos.
- [ ] Executar CI Android depois que esta branch for integrada à sua branch-base.
- [ ] Resolver a precedência entre as duas versões de Lâmina do Desastre e integrar os nove blocos de estatísticas de invocação.


## 25. Revisão individual de Explorer's Guide to Wildemount — 9 de dezembro de 2026

Esta rodada cobre as **15 entradas EGW** existentes no catálogo. Todas receberam uma regra mecânica individual e foram conferidos os metadados de classe e os aliases de busca em português/inglês.

### Magias cotejadas

- **Estrela Negra** (*Dark Star*): esfera de até 12 m de raio, escuridão mágica, silêncio, terreno difícil, dano de força, desintegração e imunidades específicas.
- **Favor da Fortuna** (*Fortune's Favor*): alvo voluntário, escolha entre d20s, interação com Vantagem/Desvantagem, pérola consumida e alvos adicionais por espaço.
- **Dádiva da Alacridade** (*Gift of Alacrity*): toque, duração de 8 horas e +1d8 em iniciativa.
- **Fissura Gravitacional** (*Gravity Fissure*): linha de 30 m, faixa lateral de 3 m, salvaguardas separadas para criaturas dentro e fora da linha, dano e progressão.
- **Sumidouro Gravitacional** (*Gravity Sinkhole*): esfera de 6 m de raio, dano de força, atração ao centro e progressão.
- **Objeto Imóvel** (*Immovable Object*): limite de massa, senha, supressão temporária, teste de Força, capacidade de carga e três patamares de aprimoramento.
- **Ampliar Gravidade** (*Magnify Gravity*): esfera de 3 m, dano de força, redução de deslocamento, interação com objetos e progressão.
- **Onda Pulsante** (*Pulse Wave*): cone de 9 m, escolha entre puxar/empurrar, dano, objetos soltos e progressão de dano/distância.
- **Vazio Voraz** (*Ravenous Void*): esfera, área de terreno difícil, atração, salvaguarda de Força, dano e condição Contido sem salvaguarda, destruição de objetos e aniquilação.
- **Ruptura da Realidade** (*Reality Break*): salvaguarda inicial, bloqueio de Reações, repetição por turno e os quatro resultados da tabela d10.
- **Ferroada Debilitante** (*Sapping Sting*): salvaguarda de Constituição, dano necrótico, condição Caído e progressão do truque.
- **Desvio Temporal** (*Temporal Shunt*): gatilho de Reação, salvaguarda de Sabedoria, interrupção de ataque/conjuração e alvos adicionais.
- **Vínculo Essencial** (*Tether Essence*): duas salvaguardas, Desvantagem conforme a distância, cordão consumido e compartilhamento de dano/cura.
- **Devastação Temporal** (*Time Ravage*): ampulheta consumida, dano necrótico, envelhecimento, penalidades e reversão por restauração de 9º círculo.
- **Bolso Dimensional** (*Wristpocket*): ritual, objeto mantido na mão, limite de peso, ações para retirar/devolver e reaparecimento ao fim.

### Metadados e nomes

As 15 entradas já possuíam aliases PT-BR/inglês e mapeamentos de classe. Foram corrigidas as descrições de acesso aos feitiços de Dunamancia, incluindo a associação com Cronurgia ou Graviturgia conforme a magia. Os componentes materiais consumidos foram explicitados em Favor da Fortuna, Objeto Imóvel, Vínculo Essencial, Devastação Temporal e Estrela Negra.

### Limites que permanecem

As referências individuais consultadas são transcrições secundárias públicas. Elas permitem cotejar os campos e efeitos, mas não substituem uma revisão literal do livro licenciado. Os resumos foram redigidos de forma própria e permanecem sujeitos a cotejo editorial final com a publicação original.

Referências de consulta: [Estrela Negra](https://dnd5e.wikidot.com/spell:dark-star); [Favor da Fortuna](https://dnd5e.wikidot.com/spell:fortunes-favor); [Dádiva da Alacridade](https://dnd5e.wikidot.com/spell:gift-of-alacrity); [Fissura Gravitacional](https://dnd5e.wikidot.com/spell:gravity-fissure); [Sumidouro Gravitacional](https://dnd5e.wikidot.com/spell:gravity-sinkhole); [Objeto Imóvel](https://dnd5e.wikidot.com/spell:immovable-object); [Ampliar Gravidade](https://dnd5e.wikidot.com/spell:magnify-gravity); [Onda Pulsante](https://dnd5e.wikidot.com/spell:pulse-wave); [Vazio Voraz](https://dnd5e.wikidot.com/spell:ravenous-void); [Ruptura da Realidade](https://dnd5e.wikidot.com/spell:reality-break); [Ferroada Debilitante](https://dnd5e.wikidot.com/spell:sapping-sting); [Desvio Temporal](https://dnd5e.wikidot.com/spell:temporal-shunt); [Vínculo Essencial](https://dnd5e.wikidot.com/spell:tether-essence); [Devastação Temporal](https://dnd5e.wikidot.com/spell:time-ravage); [Bolso Dimensional](https://dnd5e.wikidot.com/spell:wristpocket).

### Validação desta rodada

- [x] 15 IDs EGW possuem regras individualizadas no helper.
- [x] 15 aliases PT-BR/inglês e mapeamentos de classe estão presentes.
- [x] Componentes consumidos, CDs, progressões e efeitos por turno foram conferidos e preenchidos.
- [x] Assertions do workflow adicionadas para proteger os 15 overrides e campos críticos.
- [ ] Executar CI Android após integração desta branch.


## 26. Revisão individual de Fizban's Treasury of Dragons — 9 de dezembro de 2026

Esta rodada cobre as **sete magias FTD** que aparecem na biblioteca e as confere com as descrições e a tabela de classes do capítulo Dragon Magic.

### Magias cotejadas

- **Passada de Ashardalon** (*Ashardalon's Stride*): aumento de deslocamento de 6 m, ausência de Ataques de Oportunidade, dano de fogo por aproximação e progressão simultânea de deslocamento/dano.
- **Transformação Dracônica** (*Draconic Transformation*): Visão às Cegas de 9 m, sopro em cone de 18 m, 6d8 de força com salvaguarda de Destreza e Voo de 18 m; componente material com valor mínimo de 500 PO.
- **Escudo de Platina de Fizban** (*Fizban's Platinum Shield*): Meia Cobertura, Resistência aos cinco tipos elementais indicados pela fonte, Evasão, luz fraca e reposicionamento do campo como Ação Bônus; escama revestida de platina de 500 PO.
- **Travessura de Nathair** (*Nathair's Mischief*): cubo de 6 m, movimento antes de cada rolagem e os quatro resultados do surto malicioso, com salvaguardas e condições separados.
- **Lança Psíquica de Raulothim** (*Raulothim's Psychic Lance*): alvo visível ou nomeado, alcance de 36 m, salvaguarda de Inteligência, 7d6 psíquico, Incapacitado e progressão de dano.
- **Gelo Restritivo de Rime** (*Rime's Binding Ice*): cone de 9 m, salvaguarda de Constituição, 3d8 frio, deslocamento 0 e ação para quebrar o gelo, com progressão.
- **Invocar Espírito Dracônico** (*Summon Draconic Spirit*): família dracônica, iniciativa compartilhada, comando, resistência compartilhada, progressão e bloco de estatísticas incorporado ao campo de regras.

### Resultado e metadados

As sete entradas já possuíam os nomes ingleses/originais e as classes atribuídas na tabela de FTD. A auditoria confirma a tabela: Artífice, Patrulheiro, Feiticeiro e Mago para Passada de Ashardalon; Druida, Feiticeiro e Mago para Transformação Dracônica e Invocar Espírito Dracônico; Feiticeiro e Mago para Escudo de Platina e Gelo Restritivo; Bardo, Feiticeiro e Mago para Travessura de Nathair; Bardo, Feiticeiro, Bruxo e Mago para Lança Psíquica.

### Limites que permanecem

As sete descrições e o bloco do Espírito Dracônico foram comparados com a cópia de referência disponível do capítulo Dragon Magic. A cópia consultada não substitui uma revisão editorial diretamente na edição licenciada. O texto no catálogo é uma síntese/paráfrase em português, não uma transcrição integral.

Referência de consulta: [Fizban's Treasury of Dragons — capítulo Dragon Magic, seção Spells](https://danvolodar.ru/files/Fizban%27s%20Treasury%20of%20Dragons_DnD%20Beyond%20rip.pdf#page=22).

### Validação desta rodada

- [x] 7 IDs FTD receberam regras individualizadas.
- [x] Confirmadas as sete listas de classes contra a tabela do suplemento.
- [x] Componentes materiais e valores mínimos identificados.
- [x] Progressões por nível de espaço incluídas.
- [x] Bloco de estatísticas do Espírito Dracônico incorporado à ficha.
- [x] Assertions de regressão adicionadas ao workflow Android.
- [ ] Executar CI Android após integração desta branch.


## 27. Revisão individual de Acquisitions Incorporated — 9 de dezembro de 2026

Esta rodada cobre as **sete magias AI** cadastradas na biblioteca, cotejadas com o capítulo Player Options do suplemento.

### Magias cotejadas

- **Distorcer Valor** (*Distort Value*): objeto de até 30 cm de lado, valor percebido dobrado ou reduzido à metade, teste de Investigação e progressão do tamanho.
- **Amigos Rápidos** (*Fast Friends*): alvo Humanoide, critérios de percepção/compreensão, salvaguarda de Sabedoria, ordens amigáveis, repetição da salvaguarda em tarefas prejudiciais ou contrárias aos desejos, morte certa e alvos adicionais por espaço superior.
- **Dom da Lábia** (*Gift of Gab*): Reação ao falar, raio de 1,5 m, apagamento das falas dos últimos 6 segundos e substituição pela frase do componente verbal; taxa de realeza de 2 PO.
- **Incitar Ganância** (*Incite Greed*): gema de no mínimo 50 PO, múltiplos alvos, aproximação segura, imobilidade a 1,5 m e repetição da salvaguarda.
- **Moeda Brilhante de Jim** (*Jim's Glowing Coin*): moeda arremessada, luz, raio de distração de 9 m, salvaguarda de Sabedoria e Desvantagem em Percepção/Iniciativa; taxa de realeza de 2 PO.
- **Míssil Mágico de Jim** (*Jim's Magic Missile*): três ataques mágicos à distância separados, 2d4 de força em acerto, crítico especial de 5d4, falha com resultado 1 que faz todos os dardos explodirem no conjurador, e dardos/taxa adicionais por espaço.
- **Discurso Motivacional** (*Motivational Speech*): até cinco ouvintes, 5 PV temporários, Vantagem em salvaguardas de Sabedoria, gatilho de Vantagem no próximo ataque após ser atingido e progressão dos PV temporários.

### Componentes de realeza

A auditoria também registrou a regra geral do suplemento para componentes de realeza: o conjurador precisa ter fundos suficientes consigo; a taxa é transferida magicamente ao destinatário indicado pelo criador da magia. Se não tiver dinheiro suficiente, a magia não pode ser conjurada e o espaço não é perdido. A tentativa opcional de Arcanismo CD 15 pode desviar o pagamento de uma criatura aleatória a até 3 m do conjurador. As taxas específicas de Dom da Lábia e Moeda Brilhante de Jim são 2 PO; Míssil Mágico de Jim cobra 1 PO por nível do espaço.

### Classes e limites

Os mapeamentos de classes já presentes foram conferidos com a lista tradicional do suplemento. O livro permite que o Mestre autorize outras classes por adequação temática; o catálogo mantém a distribuição tradicional, não a liberdade opcional.

Referência de consulta: [Acquisitions Incorporated — Chapter 3, New Spells e Royalty Component](https://evandedear.com/dnd/players/Expansion%205%20-%20Acquisitions%20Incorporated.pdf#page=76).

### Validação desta rodada

- [x] 7 IDs AI receberam regras individualizadas.
- [x] 7 mapeamentos de classe conferidos com a lista tradicional do suplemento.
- [x] Componentes e taxas de realeza detalhados.
- [x] Regras de ataque, dano, condições, gatilhos e progressão detalhadas.
- [x] Assertions do workflow adicionadas para proteger os sete overrides e componentes de realeza.
- [ ] Executar CI Android após integração desta branch.


## 28. Revisão individual de Strixhaven: A Curriculum of Chaos — 9 de dezembro de 2026

Esta rodada cobre as **cinco magias SCC** existentes no catálogo, comparadas com o capítulo Character Options, seção Spells.

### Magias cotejadas

- **Conhecimento Emprestado** (*Borrowed Knowledge*): livro de pelo menos 25 PO, escolha de perícia sem proficiência, proficiência temporária e encerramento antecipado ao conjurar novamente.
- **Passo Cinético** (*Kinetic Jaunt*): Ação Bônus, deslocamento adicional de 3 m, ausência de Ataques de Oportunidade, atravessar espaços ocupados e deslocamento forçado com 1d8 de força se terminar no espaço de outra criatura.
- **Farpas Prateadas** (*Silvery Barbs*): Reação quando uma criatura visível obtém sucesso, repetição do d20 usando o menor resultado, benefício de Vantagem para uma segunda criatura e limite de uma instância de benefício por criatura.
- **Distorção de Vórtice** (*Vortex Warp*): alvo visível, salvaguarda de Constituição que pode ser falhada voluntariamente, teleporte para espaço desocupado visível e destino que sustente o alvo; aumento do alcance por espaço superior.
- **Murchar e Florescer** (*Wither and Bloom*): esfera de 3 m de raio, dano necrótico, salvaguarda de Constituição, vegetação não mágica que murcha, gasto de Dados de Vida por uma criatura e progressão do dano/cura.

### Classes

Os mapeamentos de classes do catálogo foram confirmados na tabela de magias do suplemento: Conhecimento Emprestado (Bardo, Clérigo, Bruxo e Mago); Passo Cinético (Artífice, Bardo, Feiticeiro e Mago); Farpas Prateadas (Bardo, Feiticeiro e Mago); Distorção de Vórtice (Artífice, Feiticeiro e Mago); Murchar e Florescer (Druida, Feiticeiro e Mago).

Referência de consulta: [Strixhaven: A Curriculum of Chaos — Chapter 2, Spell Descriptions](https://anyflip.com/fbrvo/oqka/basic).

### Validação desta rodada

- [x] 5 IDs SCC receberam regras individualizadas.
- [x] Classes conferidas com a tabela oficial do suplemento.
- [x] Componentes, efeitos, salvaguardas, alvos, distâncias e progressões detalhados.
- [x] Assertions do workflow adicionadas para proteger os cinco overrides e restrições críticas.
- [ ] Executar CI Android após integração desta branch.


## 29. Revisão individual de The Book of Many Things — 9 de dezembro de 2026

Esta rodada cobre as **três magias BMT** existentes no catálogo, comparadas com as fichas de magia e o bloco de estatísticas do Espírito Ceifador disponível na referência de consulta.

### Magias cotejadas

- **Antagonizar** (*Antagonize*): salvaguarda de Sabedoria, 4d4 psíquico, ataque corpo a corpo forçado como Reação, condição alternativa de Desvantagem se o ataque não puder acontecer e progressão do dano.
- **Espírito da Morte** (*Spirit of Death*): carta dourada de avatar da morte no valor mínimo de 400 PO, invocação a até 18 m, comando/iniciativa e bloco de estatísticas completo do Espírito Ceifador, incluindo atributos, CA, PV, deslocamentos, imunidades, movimento incorpóreo, foice e habilidade de assombrar.
- **Leque de Cartas** (*Spray of Cards*): cone de 4,5 m, salvaguarda de Destreza, 2d10 de força, Cegueira em falha e progressão de dano.

### Classes

Os mapeamentos existentes foram confirmados com a lista do suplemento: Antagonizar e Leque de Cartas (Bardo, Feiticeiro, Bruxo e Mago); Espírito da Morte (Feiticeiro, Bruxo e Mago).

Referências de consulta: [The Book of Many Things — conteúdo oficial e estrutura](https://www.dndbeyond.com/sources/dnd/tbomt); [fichas e bloco de estatísticas em estrutura consultável](https://github.com/AuroraLegacy/elements/blob/master/supplements/the-book-of-many-things/spells.xml).

### Validação desta rodada

- [x] 3 IDs BMT receberam regras individualizadas.
- [x] Componentes, salvaguardas, efeitos, progressões e classes conferidos.
- [x] O bloco de estatísticas do Espírito Ceifador foi incorporado à regra da magia.
- [x] Assertions do workflow adicionadas para proteger as três fichas e o bloco.
- [ ] Executar CI Android após integração desta branch.


## 30. Revisão individual de dez magias de suplementos menores — 9 de dezembro de 2026

Esta rodada cobre dez registros que apareciam no catálogo sem regra individualizada, provenientes de seis publicações suplementares.

### Guildmasters' Guide to Ravnica
- **Codificar Pensamentos** (*Encode Thoughts*): cria fio de pensamento transportável; pode codificar pensamentos que o conjurador esteja lendo e permite receber imediatamente o conteúdo ao segurar o fio. A magia é concedida pelo antecedente Agente Dimir, não por uma lista de classe geral.

### Astral Adventurer's Guide
- **Bolha de Ar** (*Air Bubble*): bolha de ar fresco em uma cabeça de criatura voluntária; exceção para criaturas com múltiplas cabeças; dois globos adicionais por nível de espaço acima do 2º.
- **Criar Leme de Navegação** (*Create Spelljamming Helm*): transforma uma cadeira desocupada Grande ou menor em Leme de Spelljamming; haste de cristal de 5.000 PO consumida.

### Icewind Dale: Rime of the Frostmaiden
- **Criar Magen** (*Create Magen*): sequência de criação com mercúrio, boneca humana recheada e haste de cristal; escolha entre Demos, Galvan e Hypnos Magen; redução permanente do máximo de PV do conjurador igual ao ND da criatura, e obediência incondicional.
- **Dedos Gélidos** (*Frost Fingers*): cone de 4,5 m, 2d8 de frio, salvaguarda de Constituição, congelamento de líquidos não mágicos e progressão de dano.

### Lost Laboratory of Kwalish
- **Bando de Familiares** (*Flock of Familiars*): três familiares do mesmo tipo, redução de um familiar se já houver um, telepatia/compartilhamento de sentidos em 1,6 km, entrega de magias de Toque e progressão.
- **Mensageiro Veloz de Galder** (*Galder's Speedy Courier*): elemental do ar invulnerável, baú com interior de 0,9 m por lado, restrições sobre destinatário e abertura, devolução dos itens não retirados e transporte planar com espaço de 8º círculo.
- **Torre de Galder** (*Galder's Tower*): dois andares, dimensões, sete configurações de cômodo, regras para mobiliário, expulsão segura de ocupantes, manutenção diária, permanência após um ano e andares adicionais.

### Planescape: Adventures in the Multiverse
- **Selo de Portal** (*Gate Seal*): cubo de 9 m, chave de portal quebrada consumida, fechamento de portais e falha de efeitos usados para entrar ou sair da área; permanência a partir do 6º círculo.
- **Sentir Portais** (*Warp Sense*): detecção de portais ativos e inativos em 9 m, ação para estudar, teste CD 15 com atributo de conjuração, descoberta do plano e chave, bloqueio por barreiras específicas.

### Metadados e validação

Os dez registros já possuíam aliases e mapeamentos de classe. Codificar Pensamentos continua corretamente vinculado ao antecedente Agente Dimir. Os demais foram conferidos contra as respectivas listas de classes das fontes consultadas.

Referências de consulta: [Encode Thoughts](https://dnd5e.wikidot.com/spell:encode-thoughts); [Air Bubble](https://dnd5e.wikidot.com/spell:air-bubble); [Create Spelljamming Helm](https://dnd5e.wikidot.com/spell:create-spelljamming-helm); [Create Magen](https://dnd5e.wikidot.com/spell:create-magen); [Frost Fingers](https://dnd5e.wikidot.com/spell:frost-fingers); [Flock of Familiars](https://dnd5e.wikidot.com/spell:flock-of-familiars); [Galder's Speedy Courier](https://fumble.krystianpinczak.com/compendium/spells/galder-s-speedy-courier/); [Galder's Tower](https://mgroot.eu/spells?spell=Galder%27s+Tower); [Gate Seal](https://dnd5e.wikidot.com/spell:gate-seal); [Warp Sense](https://dnd5e.wikidot.com/spell:warp-sense).

### Limites desta rodada

- **Criar Magen** aponta para três blocos de estatísticas de criaturas publicados separadamente. A magia agora registra a criação e as consequências para o conjurador, mas os blocos Demos/Galvan/Hypnos não foram incorporados à ficha de magia.
- As referências de consulta públicas não substituem o texto licenciado das publicações. Os campos foram resumidos em português e permanecem sujeitos à conferência editorial final diretamente nos livros.

### Validação desta rodada

- [x] 10 IDs receberam regras individualizadas.
- [x] Classes e requisitos de antecedentes mantidos.
- [x] Componentes consumidos, destinos, áreas, barreiras e progressões conferidos.
- [x] Assertions de regressão adicionadas para os dez overrides e pontos críticos.
- [ ] Executar CI Android após integração desta branch.


## 31. Fechamento das magias restantes de Arcana Unleashed — 9 de dezembro de 2026

A auditoria inicial do suplemento já tinha incluído 20 regras próprias. Esta rodada acrescenta as **13 entradas faltantes**, encerrando as 33 magias presentes no catálogo para *Arcana Unleashed*.

### Magias revisadas nesta rodada

- **Familiar de Batalha** (*Battle Familiar*): material de diamante, escolha de tipo e forma, iniciativa própria, desaparecimento, limite de um familiar e regra específica para fortalecer um familiar existente; bloco de estatísticas completo, ações Rend/Espreitar e progressão.
- **Melodia Disruptiva** (*Disruptive Tune*): esfera de 6 m de raio, salvaguarda de Constituição, perda imediata de Concentração e Desvantagem posterior para mantê-la.
- **Campo de Duelo** (*Dueling Ground*): ritual, bandeira de seda de 100 PO, esfera de 4,5 m, participantes voluntários, encerramento por entrada de terceiros, estabilização/teleporte ao chegar a 0 PV e progressão de participantes.
- **Espelhos Fascinantes** (*Entrancing Mirrors*): até três alvos, salvaguarda de Inteligência, 7d6 psíquico, Atordoado, redução de deslocamento e repetição de salvaguarda.
- **Explosão Supurante** (*Festering Blast*): linha de 18 m por 3 m, 4d10 necrótico, condição Envenenado, 2d10 venenoso recorrente e salvaguardas repetidas; progressão do dano inicial.
- **Solo Sepulcral** (*Grave Ground*): até quatro quadrados contíguos de 3 m, terreno difícil para inimigos, salvaguarda de Força, 6d6 necrótico, penalidade de 1d6 nas rolagens de dano e limite de um teste por turno; progressão.
- **Visão do Passado** (*Hindsight*): ampulheta de 500 PO consumida, alcance de 150 m, últimos dez anos de acontecimentos e controle de velocidade/pausa/retrocesso das visões.
- **Corpo de Ferro** (*Iron Body*): criatura voluntária, pó de diamante de 250 PO consumido, resistências, imunidades e remoção imediata de determinadas condições.
- **Recompor o Destino** (*Reweave Fate*): Reação quando criatura visível falha em Teste de d20, repetição com Vantagem e 6d10 PV temporários se a nova rolagem obtiver sucesso.
- **Invocar Planta** (*Summon Plant*): formas Fungo, Árvore e Trepadeira, comando/iniciativa, progressão e bloco de estatísticas completo do Espírito Vegetal.
- **Passos Incertos** (*Uncertain Footing*): até três alvos, lente distorcida, salvaguarda de Inteligência, deslocamento reduzido à metade, bloqueio da ação Disparada e repetição da salvaguarda.
- **Visão das Eras Passageiras** (*Vision of Elapsing Eons*): 10d12 psíquico, Paralisado, salvaguardas repetidas, Exaustão por falha posterior e interrupção por aliado adjacente.
- **Zona de Amabilidade** (*Zone of Amicability*): emanação de 18 m e regra exata de tratar resultados 9 ou inferiores como 10 em testes de atributo para influenciar criaturas na área.

### Resultado consolidado

As 33 magias de *Arcana Unleashed* agora têm regra mecânica própria no helper. As 20 entradas da rodada anterior permanecem intactas; as 13 restantes estão protegidas por assertions específicas no workflow. Os mapeamentos de classes já presentes foram conferidos com a tabela consultada do suplemento.

Referências individuais: [Battle Familiar](https://dnd2024.wikidot.com/spell:battle-familiar); [Disruptive Tune](https://dnd2024.wikidot.com/spell:disruptive-tune); [Dueling Ground](https://dnd2024.wikidot.com/spell:dueling-ground); [Entrancing Mirrors](https://dnd2024.wikidot.com/spell:entrancing-mirrors); [Festering Blast](https://dnd2024.wikidot.com/spell:festering-blast); [Grave Ground](https://dnd2024.wikidot.com/spell:grave-ground); [Hindsight](https://dnd2024.wikidot.com/spell:hindsight); [Iron Body](https://dnd2024.wikidot.com/spell:iron-body); [Reweave Fate](https://dnd2024.wikidot.com/spell:reweave-fate); [Summon Plant](https://dnd2024.wikidot.com/spell:summon-plant); [Uncertain Footing](https://dnd2024.wikidot.com/spell:uncertain-footing); [Vision of Elapsing Eons](https://dnd2024.wikidot.com/spell:vision-of-elapsing-eons); [Zone of Amicability](https://dnd2024.wikidot.com/spell:zone-of-amicability). A página consolidada [Spells from Arcana Unleashed](https://dnd2024.wikidot.com/spell:au) foi usada para conferir a tabela de classes e os dados gerais.

### Validação desta rodada

- [x] 33/33 IDs de Arcana Unleashed possuem override mecânico individual.
- [x] Blocos completos do Familiar de Batalha e do Espírito Vegetal incorporados.
- [x] Componentes materiais, alvos, áreas, salvaguardas, danos, condições e progressões conferidos.
- [x] Assertions do workflow adicionadas para os 13 novos overrides e campos críticos.
- [ ] Executar CI Android após integração desta branch.


## 32. Revisão individual de Forgotten Realms: Heroes of Faerûn e Eberron: Forge of the Artificer — 9 de dezembro de 2026

Esta rodada cobre as **19 magias FRHOF** e a magia **Servo Homúnculo** de Eberron. Os 19 registros FRHOF foram conferidos com as listas e descrições da edição 2024; o registro Eberron recebeu a ficha completa da criatura invocada.

### Forgotten Realms: Heroes of Faerûn (19 magias)

- **Manto Lunar de Alustriel** (*Alustriel's Mooncloak*): alcance Pessoal e emanação de 6 m, componente de pedra da lua de 50 PO, Meia Cobertura e Resistências a frio/elétrico/radiante; opção de Reação para evitar Amedrontado/Agarrado/Contido ou ação de recuperação de 4d10 + modificador de conjuração, encerrando a magia.
- **Retaliação** (*Backlash*): Reação ao sofrer dano, reduz 4d6 + modificador de conjuração; pode forçar Constituição no agressor a até 18 m para 4d6 de força, metade em sucesso; ambas as parcelas escalam por espaço.
- **Lâmina do Desastre** (*Blade of Disaster*, versão FRHOF 2024): dois ataques mágicos por ativação, 10d6 de força cada, crítico com 18–20, fenda de 0,9 m, reposicionamento de até 18 m por Ação Bônus e passagem através de barreiras.
- **Escudo Cacofônico** (*Cacophonic Shield*): emanação de 3 m, escolha de criaturas imunes ao efeito, salvaguarda de Constituição, 3d6 trovejante, Surdez e salvaguarda limitada a uma vez por turno; Resistência a trovejante e Desvantagem em ataques à distância contra você.
- **Conjurar Construtos** (*Conjure Constructs*): espíritos construtos incorpóreos, engrenagem de latão, escolha entre dano de força com salvaguarda de Destreza ou PV temporários, movimento dos espíritos e progressão.
- **Armadura da Morte** (*Death Armor*): ônix de 50 PO consumida, Vantagem em Testes de Morte e 2d4 necrótico uma vez por turno contra atacante corpo a corpo.
- **Homúnculos Prestativos de Deryan** (*Deryan's Helpful Homunculi*): conjuração ou ritual, gemas em pó de 100 PO consumidas, Ferramentas de Artesão nas quais o conjurador é proficiente, espíritos incorpóreos/invulneráveis e redução à metade do tempo de fabricação.
- **Canto Fúnebre** (*Dirge*): emanação de 18 m, bloqueio de recuperação de PV, salvaguarda de Constituição, 3d10 necrótico, Caído e repetição uma vez por turno; Magia de Círculo com dois auxiliares, Exaustão adicional e regra de Descanso Longo.
- **Maré da Ruína** (*Doomtide*): esfera de névoa negra de 6 m, Escuridão Mágica, 5d6 psíquico, penalidade a salvaguardas, movimento da esfera e dispersão por vento forte; Magia de Círculo com cinco auxiliares, três pérolas negras consumidas, alcance de 1 milha e duração até ser dissipada.
- **Esferas Radiantes de Elminster** (*Elminster's Effulgent Spheres*): seis esferas, Reação para Resistência a um dos cinco tipos elementais e Ação Bônus para ataque mágico à distância de 3d6; termina sem esferas e escala quantidade.
- **Evasão de Elminster** (*Elminster's Elusion*): Ação Bônus, Vantagem em salvaguardas contra magias/efeitos mágicos e nenhum dano quando uma salvaguarda bem-sucedida normalmente reduziria dano à metade.
- **Estrela Sagrada de Mystra** (*Holy Star of Mystra*): mote luminoso, ataque mágico à distância como Ação Bônus, 4d10 + modificador de força/radiante, Cobertura de Três Quartos e Reação para refletir magia de 7º círculo ou inferior que tenha você como único alvo e não crie área de efeito.
- **Lança Prateada de Laeral** (*Laeral's Silver Lance*): broche de prata de 250 PO, linha de 36 m por 1,5 m, salvaguarda de Força, 3d10 de força e Caído em falha; progressão.
- **Sinostodweômero de Simbul** (*Simbul's Synostodweomer*): toque, duração de 1 hora e recuperação de PV por meio de Dados de Vida não gastos quando o alvo conjura magia usando espaço.
- **Infusão Elemental de Songal** (*Songal's Elemental Suffusion*): Resistência a um tipo elemental, emanação de 4,5 m, pulso de 2d6, Caído em falha, Voo de 9 m e Magia de Círculo com até nove aliados adicionais.
- **Clarão de Fogo Mágico** (*Spellfire Flare*): ataque mágico à distância que ignora Meia Cobertura e Cobertura de Três Quartos; 2d10 radiante e clarões adicionais por espaço.
- **Tempestade de Fogo Mágico** (*Spellfire Storm*): cilindro de 6 m de raio e altura, 4d10 radiante, salvaguarda de Constituição ao surgir/entrar/terminar turno e dissipação de magia conjurada dentro da área; versão de Círculo com safira-estrela azul de 25.000 PO consumida, alcance de 1 milha, sem Concentração e escala por quantidade de auxiliares.
- **Víbora de Syluné** (*Sylune's Viper*): presa de serpente, 15 PV temporários, Deslocamento de Escalada, ataque mágico de força e alvo Envenenado/Incapacitado; progressão de PV temporários e dano.
- **Afastamento** (*Wardaway*): salvaguarda de Constituição, 2d4 de força, redução de deslocamento e restrição de ação/Ação Bônus no turno seguinte; Construtos e Mortos-vivos passam automaticamente, dano escala por espaço. O nome original foi ajustado para **Wardaway**, grafia de uma palavra usada na lista do suplemento.

### Eberron: Forge of the Artificer

- **Servo Homúnculo** (*Homunculus Servant*): 1 hora ou Ritual, gema de 100 PO, substitui homúnculo criado pela mesma magia, iniciativa compartilhada e comando sem ação; foi incorporado o bloco de estatísticas completo com CA 13, PV 5 + 5 por nível do espaço, deslocamento/Voo, atributos, imunidades, Visão no Escuro, telepatia, Evasão, Vínculo Mágico, Golpe de Força e Canalizar Magia.

### Precedência entre versões

A ficha de **Lâmina do Desastre** tem duas versões com o mesmo nome: a versão antiga reimpressa em Tasha e a versão de 2024 em *Heroes of Faerûn*. A rotina de deduplicação agora dá precedência explícita ao registro FRHOF e conserva 10d6 de força/crítico com 18–20; os dados de mecânica da versão antiga não são combinados com a versão nova.

### Fontes e validação editorial

A referência principal foi o índice de magias de 2024 e as páginas individuais consultáveis: [Alustriel's Mooncloak](https://dnd2024.wikidot.com/spell:alustriel-s-mooncloak), [Backlash](https://dnd2024.wikidot.com/spell:backlash), [Blade of Disaster](https://dnd2024.wikidot.com/spell:blade-of-disaster), [Cacophonic Shield](https://dnd2024.wikidot.com/spell:cacophonic-shield), [Conjure Constructs](https://dnd2024.wikidot.com/spell:conjure-constructs), [Death Armor](https://dnd2024.wikidot.com/spell:death-armor), [Deryan's Helpful Homunculi](https://dnd2024.wikidot.com/spell:deryan-s-helpful-homunculi), [Dirge](https://dnd2024.wikidot.com/spell:dirge), [Doomtide](https://dnd2024.wikidot.com/spell:doomtide), [Elminster's Effulgent Spheres](https://dnd2024.wikidot.com/spell:elminster-s-effulgent-spheres), [Elminster's Elusion](https://dnd2024.wikidot.com/spell:elminster-s-elusion), [Holy Star of Mystra](https://dnd2024.wikidot.com/spell:holy-star-of-mystra), [Laeral's Silver Lance](https://dnd2024.wikidot.com/spell:laeral-s-silver-lance), [Simbul's Synostodweomer](https://dnd2024.wikidot.com/spell:simbul-s-synostodweomer), [Songal's Elemental Suffusion](https://dnd2024.wikidot.com/spell:songal-s-elemental-suffusion), [Spellfire Flare](https://dnd2024.wikidot.com/spell:spellfire-flare), [Spellfire Storm](https://dnd2024.wikidot.com/spell:spellfire-storm), [Sylune's Viper](https://dnd2024.wikidot.com/spell:sylune-s-viper), [Wardaway](https://dnd2024.wikidot.com/spell:wardaway), [Homunculus Servant](https://dnd2024.wikidot.com/spell:homunculus-servant). A lista geral consultada foi [All Spells 2024](https://dnd2024.wikidot.com/spell:all).

As páginas públicas são referências de consulta secundárias; os resumos no aplicativo foram redigidos em português e não reproduzem o texto integral licenciado dos livros.

### Validação desta rodada

- [x] 19/19 IDs FRHOF receberam regras mecânicas individualizadas.
- [x] O ID Eberron recebeu regra e bloco de estatísticas completos.
- [x] Conferidos nomes, classes, componentes, áreas, salvaguardas, ataques, danos, progressões e variantes de Magia de Círculo.
- [x] Precedência FRHOF 2024 de Lâmina do Desastre definida na deduplicação.
- [x] Assertions do workflow adicionadas para os 20 registros, detalhes de Circle Spell e precedência.
- [ ] Executar CI Android e validar o APK assinado após integração desta branch.


## 33. Fechamento do inventário de suplementos — 9 de dezembro de 2026

A varredura final do código identifica **230 registros suplementares** no catálogo atual, distribuídos assim:

| Fonte | Registros | Forma de cobertura |
|---|---:|---|
| Xanathar's Guide to Everything | 94 | 94 casos individualizados em `withVerifiedSupplementData()` |
| D&D Beyond Drops | 15 | fichas com mecânica própria diretamente no lote `ddbDrops2026SpellBatch()` |
| Tasha's Cauldron of Everything | 21 | 21 overrides individualizados |
| Explorer's Guide to Wildemount | 15 | 15 overrides individualizados |
| Fizban's Treasury of Dragons | 7 | 7 overrides individualizados |
| Acquisitions Incorporated | 7 | 7 overrides individualizados |
| Arcana Unleashed | 33 | 33 overrides individualizados |
| Forgotten Realms: Heroes of Faerûn | 19 | 19 overrides individualizados |
| Strixhaven: A Curriculum of Chaos | 5 | 5 overrides individualizados |
| The Book of Many Things | 3 | 3 overrides individualizados |
| Lost Laboratory of Kwalish | 3 | 3 overrides individualizados |
| Astral Adventurer's Guide | 2 | 2 overrides individualizados |
| Icewind Dale: Rime of the Frostmaiden | 2 | 2 overrides individualizados |
| Planescape: Adventures in the Multiverse | 2 | 2 overrides individualizados |
| Guildmasters' Guide to Ravnica | 1 | 1 override individualizado |
| Eberron: Forge of the Artificer | 1 | 1 override individualizado |
| **Total** | **230** | **Cobertura de todos os registros identificados** |

Os 121 overrides do helper cobrem os 14 grupos não listados em Xanathar/D&D Beyond Drops. As 94 magias de Xanathar têm seus próprios casos de dados verificados e as 15 D&D Beyond Drops têm campos de regra preenchidos diretamente nos registros do lote. O workflow agora protege individualmente os 94 casos XGE, os 15 IDs D&D Beyond Drops, os 33 IDs Arcana Unleashed e os demais grupos.

### Limites ainda abertos

- **Criar Magen** agora mostra, em seção própria na ficha da magia, os blocos completos de Demos Magen, Galvan Magen e Hypnos Magen. Não foi criada uma biblioteca de criaturas independente; o acesso é feito diretamente pela ficha da magia.
- Os resumos de regras foram cotejados com páginas de referência públicas e documentação do suplemento; isso não equivale a revisão literal de cada linha contra os livros licenciados.
- A branch precisa de compilação Android, verificação de assinatura e empacotamento antes de ser integrada à branch-base.


## 34. Blocos de estatísticas das nove invocações de Tasha — 9 de dezembro de 2026

Foi acrescentado um campo estruturado opcional `statBlock` a `LibrarySpell`, separado de `mechanics`. A tela expandida apresenta o conteúdo sob o título **Bloco de Estatísticas**, e a busca considera também esse campo. Dados personalizados antigos permanecem válidos porque o novo campo é anulável e possui valor padrão nulo.

### Entradas cobertas

- **Invocar Aberração — Espírito Aberrante:** Observador, Slaad e Criatura Estelar.
- **Invocar Fera — Espírito Bestial:** Ar, Terra e Água.
- **Invocar Celestial — Espírito Celestial:** Vingador e Defensor.
- **Invocar Construto — Espírito Construto:** Argila, Metal e Pedra.
- **Invocar Elemental — Espírito Elemental:** Ar, Terra, Fogo e Água.
- **Invocar Feérico — Espírito Feérico:** Furioso, Alegre e Travesso.
- **Invocar Ínfero — Espírito Ínfero:** Demônio, Diabo e Yugoloth.
- **Invocar Criatura das Sombras — Espírito das Sombras:** Fúria, Desespero e Medo.
- **Invocar Morto-Vivo — Espírito Morto-Vivo:** Fantasmagórico, Pútrido e Esquelético.

Cada bloco resume em português tamanho/tipo, CA, PV e seus incrementos por nível do espaço, deslocamento, atributos, resistências e imunidades, sentidos, idiomas, bônus de proficiência, traços e ações. Ataques e habilidades específicas de cada variante estão discriminados na própria ficha.

### Implementação e validação

- [x] Campo `statBlock` opcional no modelo.
- [x] Renderização dedicada na ficha da magia.
- [x] Pesquisa textual incluindo o bloco.
- [x] Nove overrides ligados aos respectivos IDs TCE.
- [x] Assertions para todos os IDs e títulos no workflow Android.
- [x] Workflow Android concluído com compilação, assinatura e artefatos (workflow 48366134373).
- [ ] Integração da PR #27 à branch-base.
- [ ] Conferência editorial final linha a linha com o exemplar licenciado.

Referências secundárias usadas para conferir valores e variantes: [Invocar Aberração](https://dnd5e.wikidot.com/spell:summon-aberration), [Invocar Fera](https://dnd5e.wikidot.com/spell:summon-beast), [Invocar Celestial](https://dnd5e.wikidot.com/spell:summon-celestial), [Invocar Construto](https://dnd5e.wikidot.com/spell:summon-construct), [Invocar Elemental](https://dnd5e.wikidot.com/spell:summon-elemental), [Invocar Feérico](https://dnd5e.wikidot.com/spell:summon-fey), [Invocar Ínfero](https://dnd5e.wikidot.com/spell:summon-fiend), [Invocar Criatura das Sombras](https://dnd5e.wikidot.com/spell:summon-shadowspawn) e [Invocar Morto-Vivo](https://dnd5e.wikidot.com/spell:summon-undead). Essas páginas são fontes públicas secundárias, não substituem o livro licenciado.


## 35. Blocos completos de Demos, Galvan e Hypnos Magen — 9 de dezembro de 2026

A ficha de **Criar Magen** recebeu três blocos independentes no campo `statBlock`, exibidos sob **Bloco de Estatísticas** quando o usuário expande a magia.

- **Demos Magen:** Construto Médio, CA 16, 51 PV, ND 2 (450 XP), espada grande e besta leve.
- **Galvan Magen:** Construto Médio, CA 14, 68 PV, ND 3 (700 XP), voo com pairar, imunidade a dano elétrico, Toque Eletrizante e Descarga Estática com recarga.
- **Hypnos Magen:** Construto Médio, CA 12, 34 PV, ND 1 (200 XP), telepatia de 9 m, Chicote Psíquico e Sugestão.

Os três blocos incluem atributos, deslocamento, imunidades, imunidades a condições, sentidos, idiomas, bônus de proficiência, Fim Ígneo, Resistência à Magia e Natureza Incomum, além das respectivas ações.

### Validação automatizada

O workflow agora verifica os títulos dos três blocos, seus Desafios e XP, a Descarga Estática do Galvan e o Chicote Psíquico do Hypnos. O novo campo reaproveita o componente de estatísticas que já renderiza as nove invocações de Tasha.

### Limite

A consulta das três fichas ocorre diretamente na magia **Criar Magen**; o projeto ainda não possui uma biblioteca geral de criaturas independente. As regras foram cotejadas com referências públicas secundárias; a revisão literal com o exemplar licenciado continua pendente.


Referências secundárias de conferência: [Demos Magen — Onyx](https://onyx5e.com/en/bestiary/demos-magen/), [Galvan Magen — Onyx](https://onyx5e.com/en/bestiary/galvan-magen/), [Hypnos Magen — Onyx](https://onyx5e.com/en/bestiary/hypnos-magen/). O índice oficial de monstros do D&D Beyond também lista as três criaturas como conteúdo de *Icewind Dale: Rime of the Frostmaiden*: [Demos Magen](https://www.dndbeyond.com/monsters?page=41), [Galvan Magen](https://www.dndbeyond.com/monsters?page=63) e [Hypnos Magen](https://www.dndbeyond.com/monsters?page=87). A conferência literal com o exemplar licenciado continua pendente.


## 36. Consolidação de cinco duplicatas na biblioteca 5.5e — 9 de dezembro de 2026

Uma comparação dos lotes tardios identificou cinco IDs 5.5e declarados duas vezes em funções de catálogo diferentes. As cópias parciais foram removidas, preservando os registros com dados mais completos:

- **Nuvem Incendiária (*Incendiary Cloud*):** mantida uma única declaração; corrigida para esfera de 6 m, 10d8 de dano de fogo, salvaguarda de Destreza, teste quando surge/entra/move-se para o espaço/termina o turno, limite de uma vez por turno, movimento de 3 m para longe do conjurador e dispersão por vento forte.
- **Nevasca (*Sleet Storm*):** preservada a ficha com cilindro de 6 m de raio e 12 m de altura, componente guarda-chuva em miniatura, área Pesadamente Obscurecida, terreno difícil, chamas expostas apagadas e salvaguarda de Destreza para evitar Caído e perda de Concentração.
- **Conjurar Elemental (*Conjure Elemental*):** mantida a entrada completa com dano inicial de 8d8, condição Contido, repetição da salvaguarda e 4d8 em falha subsequente, além da progressão de espaço.
- **Telecinese (*Telekinesis*):** mantida uma única ficha e ampliada a regra para criaturas e objetos Enormes ou menores, Ação Mágica recorrente, salvaguarda de Força, deslocamento de até 9 m, condição Contido, queda da criatura suspensa e controle preciso de objetos.
- **Muralha de Pedra (*Wall of Stone*):** preservada uma única ficha com dez painéis contíguos, espessuras alternativas, reação para escapar de cerco, necessidade de fusão/suporte em pedra, apoios para vãos maiores, CA 15, PV por espessura, imunidades e permanência após Concentração integral.

### Integridade e testes

- [x] Uma declaração de catálogo para cada um dos cinco IDs.
- [x] Nome canônico pesquisável em inglês e PT-BR para Nuvem Incendiária.
- [x] Assertions do workflow para a quantidade de declarações e detalhes críticos.
- [ ] Validar o novo commit por CI Android, assinatura e empacotamento.
- [ ] Prosseguir com os demais grupos duplicados; a limpeza completa ainda está pendente.

### Fontes oficiais de consulta

As regras foram comparadas com as descrições oficiais de 2024 no D&D Beyond Basic Rules: [Nuvem Incendiária](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), [Nevasca](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), [Telecinese](https://www.dndbeyond.com/spells/2619157-telekinesis), e [Muralha de Pedra](https://www.dndbeyond.com/spells/2619200-wall-of-stone). Conjurar Elemental também foi conferida na seção de descrições oficiais de magias 2024. O texto completo de livro licenciado e eventuais erratas ainda precisam de cotejo literal.


## 36. Preservação de magias personalizadas com nomes coincidentes — 9 de dezembro de 2026

A revisão encontrou um caso em que a deduplicação por nome podia agrupar uma magia personalizada com uma magia oficial de mesmo nome. Como a rotina escolhia uma única entrada por grupo, a personalizada podia deixar de aparecer na lista, apesar de continuar salva localmente. A seleção após salvar também podia expandir a ficha oficial em vez da ficha personalizada.

A correção separa a identidade de deduplicação por origem: entradas oficiais continuam deduplicadas entre si e entradas personalizadas continuam deduplicadas entre si, mas uma não elimina a outra. Após salvar, a interface localiza a entrada personalizada pelo nome normalizado e expande seu próprio ID.

O workflow Android recebeu assertions para a nova chave de deduplicação e para a seleção da entrada personalizada. A compilação e os testes funcionais ainda precisam ser confirmados pela nova execução da CI e por teste no aplicativo.


## 37. Segunda leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram comparadas as declarações redundantes de cinco magias 5.5e: **Desintegrar**, **Inverter a Gravidade**, **Dominar Monstro**, **Terremoto** e **Tentáculos Negros**. Os campos de regra, salvaguarda, área e progressão eram equivalentes entre as chamadas duplicadas. Foi mantida a declaração de catálogo mais antiga e removida a chamada posterior repetida.

A verificação automatizada agora exige uma única chamada `sp(...)` para cada ID e ausência de chamada `s(...)` secundária. Nenhum dado mecânico distinto foi removido neste lote. As outras duplicatas identificadas continuam em revisão, especialmente os grupos de 2014; esta rodada não declara a limpeza geral concluída.

### Integridade

- [x] Cinco IDs inspecionados individualmente.
- [x] Campos mecânicos duplicados comparados antes da remoção.
- [x] Uma declaração por ID preservada.
- [x] Assertions de contagem e ausência de segunda declaração adicionadas.
- [ ] CI Android, assinatura e empacotamento do commit atual concluídos.


## 38. Terceira leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram consolidados mais cinco IDs 5.5e que apareciam em dois lotes: **Banimento**, **Piscar**, **Clarividência**, **Comunhão** e **Conjurar Animais**. A declaração mais completa foi preservada em cada caso, removendo-se a segunda chamada redundante.

Na revisão dos campos não sobrepostos:
- **Banimento:** o resumo agora explicita o retorno da criatura nativa do plano de conjuração quando a magia termina, mantendo o banimento permanente quando aplicável a criatura extraplanar após Concentração integral.
- **Clarividência:** o registro preserva a escolha entre visão e audição, o sensor sem interação física e a possibilidade de percepção por criatura capaz de vê-lo ou detectá-lo.
- **Comunhão:** a resposta é limitada ao conhecimento da entidade contatada; conjurações repetidas antes de um Descanso Longo podem resultar em ausência de resposta.
- **Piscar** e **Conjurar Animais:** permaneceram as regras mais extensas, com retorno entre planos, gatilhos, movimentação da matilha, alcance e progressão.

O workflow exige uma única declaração `sp(...)` por ID e nenhuma chamada secundária `s(...)`, além de verificar os detalhes mesclados. Esta rodada não certifica o cotejo literal com os livros licenciados e não representa a conclusão da deduplicação geral.


## 39. Quarta leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram consolidados cinco pares adicionais de declarações repetidas:

- **Explosão Solar:** preservada a área de 18 m de raio e 12d6 radiante, mantendo a salvaguarda de Constituição que reduz o dano à metade e evita a cegueira em sucesso, a cegueira em falha e a dissipação de Escuridão mágica. O componente agora registra fogo e um pedaço de pedra solar.
- **Ressurreição Verdadeira:** a ficha mantém água benta e diamantes de 25.000 PO consumidos, retorno com todos os PV, neutralização de venenos/doenças/contágios mágicos, remoção de maldições, recriação do corpo, restauração de membros e retorno de uma criatura que era morta-viva à forma não-morta-viva.
- **Animar Objetos:** preservado o bloco detalhado de Objetos Animados, incluindo tamanho/quantidade, CA, PV, atributos, imunidades, sentidos, iniciativa, comandos, dano por tamanho e progressão.
- **Animar Mortos:** preservados os comandos detalhados, o limite de alcance, manutenção do controle por 24 horas e progressão de duas criaturas adicionais por nível de espaço acima do 3º.
- **Encontrar Montaria:** mantida a ficha detalhada da Montaria Sobrenatural, com CA, PV, atributos, telepatia, Vínculo Vital, ataque, traço especial das formas e a progressão que define CA/PV e concede voo com espaço de 4º círculo ou superior.

### Integridade e validação

- [x] Uma declaração de catálogo por ID para os cinco registros.
- [x] Campos únicos combinados nas fichas retidas.
- [x] Assertions automáticas para contagem, componentes, salvaguardas, blocos, progressão e características.
- [ ] Novo build Android com compilação, assinatura e empacotamento.
- [ ] Continuar a auditoria de duplicatas 2014.

Esta rodada é a quarta de consolidação da biblioteca 5.5e. A conclusão é limitada aos 20 pares identificados e tratados nesta série, não a toda e qualquer duplicação histórica do catálogo.


## 40. Primeira leva de deduplicação da biblioteca D&D 5e 2014 — 9 de dezembro de 2026

Foram consolidados cinco IDs 2014, preservando uma única declaração por magia:

- **Banimento:** retorno do alvo nativo do plano ao espaço original ou mais próximo livre; alvo de outro plano retorna ao plano natal e, se a magia acabar antes de um minuto, reaparece; concentração integral impede seu retorno. Incluída a progressão que afeta uma criatura adicional por nível do espaço acima do 4º.
- **Piscar:** retorno no início do turno e ao término da magia em espaço livre visível a até 3 m do local onde desapareceu; se não houver espaço, retorno ao espaço desocupado mais próximo, com desempate aleatório. Incluídos os limites sensoriais e de interação enquanto no Plano Etéreo e o encerramento como ação.
- **Clarividência:** alcance ajustado para uma milha (1,6 km); foco de pelo menos 100 PO com chifre cravejado para audição ou olho de vidro para visão; sensor em local familiar ou evidente, visão/audição selecionável e alternável como ação, possibilidade de ser visto por criaturas capazes de perceber o sensor.
- **Comunhão:** incenso e frasco de água benta ou profana; até três perguntas de sim/não antes do fim da magia; respostas corretas, resposta incerta quando a informação ultrapassa o conhecimento da entidade e chance cumulativa de 25% de ausência de resposta por conjuração adicional antes do próximo Descanso Longo.
- **Conjurar Animais:** escolhas de uma besta ND 2 ou menor, duas ND 1, quatro ND 1/2 ou oito ND 1/4; espíritos feéricos amistosos, iniciativa em grupo, comandos verbais, defesa sem comando, desaparecimento a 0 PV/fim da magia e progressão em espaços de 5º/7º/9º círculo.

### Integridade e validação

- [x] Uma declaração `sp(...)` por ID.
- [x] Nenhuma chamada secundária `s(...)` remanescente para os cinco IDs.
- [x] Assertions para detalhes de Comunhão, Clarividência e progressão de Conjurar Animais.
- [ ] Novo build Android, assinatura e empacotamento concluídos.
- [ ] Revisar os demais grupos duplicados 2014.

Fontes oficiais de referência: [Basic Rules 2014 — Banimento](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Piscar](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Clarividência](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Comunhão](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) e [Conjurar Animais](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Os detalhes foram cotejados nas descrições individuais dessas magias.


## 41. Segunda leva de deduplicação e correção da biblioteca 2014 — 9 de dezembro de 2026

Foram consolidadas cinco magias 2014, preservando uma declaração por ID e corrigindo pontos comparados com as descrições oficiais do SRD 5.1:

- **Desintegrar:** salvaguarda de Destreza; sucesso evita todo o dano. Em falha, 10d6 + 40 de força; se reduzir uma criatura a 0 PV, ela e seus pertences não mágicos viram pó, sendo restaurável apenas por Ressurreição Verdadeira ou Desejo. Objetos não mágicos Grandes ou menores e criações de força são destruídos automaticamente; objetos Enormes ou maiores perdem apenas 3 m cúbicos; itens mágicos são imunes. Mantida a progressão de +3d6 por nível do espaço acima do 6º.
- **Nuvem Incendiária:** salvaguarda de Destreza (não Constituição); 10d8 de fogo quando surge, quando uma criatura entra pela primeira vez no turno ou termina o turno na área; esfera de 6 m de raio, Pesadamente Obscurecida, espalha-se ao redor de esquinas, move-se 3 m para longe do conjurador no início de cada turno e é dispersa por vento moderado ou mais rápido.
- **Terremoto:** escola corrigida para Evocação; círculo de 30 m de raio; o solo vira Terreno Difícil, concentração no chão exige salvaguarda de Constituição, criaturas fazem salvaguarda de Destreza ao conjurar e no fim de cada turno para evitar Caído, abrem-se 1d6 fissuras, estruturas recebem 50 de dano contundente e podem desabar, com regra de dano e soterramento.
- **Compulsão:** criaturas incapazes de ser Enfeitiçadas têm sucesso automático; criaturas afetadas usam o máximo possível do deslocamento na direção horizontal escolhida como Ação Bônus; podem agir antes de se mover, repetir a salvaguarda depois do movimento, não são forçadas a entrar em perigo obviamente mortal e provocam Ataques de Oportunidade.
- **Conjurar Elemental:** componentes diferenciados para Ar, Terra, Fogo e Água; cubo de 3 m; elemental apropriado de ND 5 ou menor; iniciativa e turno próprios; amistoso e obediente a comandos verbais; sem comando, defende-se sem agir; se a Concentração quebrar, torna-se hostil, não pode ser dispensado e desaparece uma hora após a invocação. A progressão aumenta o ND máximo em 1 por nível do espaço acima do 5º.

### Integridade e validação

- [x] Um registro `sp(...)` por ID para os cinco IDs.
- [x] Nenhuma declaração secundária `s(...)` preservada.
- [x] Assertions para salvaguardas, componentes, regras, escola e progressão.
- [ ] Novo build Android, assinatura e empacotamento.
 
Fontes oficiais consultadas: [Desintegrar](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Nuvem Incendiária](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Terremoto](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Compulsão](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) e [Conjurar Elemental](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Os trechos relevantes estão nas descrições individuais da edição 2014.


## Estado corrente da branch de integração — 9 de dezembro de 2026

Esta seção registra a fotografia da branch validation/supplement-audit-current-2026-12-09, apresentada na PR #30 para main, e não altera os resultados históricos documentados nas seções anteriores.

- A varredura global da fonte atual encontrou 872 declarações Kotlin s(...)/sp(...) e 872 IDs únicos, sem IDs repetidos.
- Foram consolidadas as 12 declarações redundantes restantes da biblioteca 2014: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água.
- As correções mecânicas incluíram a duração sem Concentração de Globo de Invulnerabilidade, os testes contestados de Telecinese, os efeitos de cerco e sustentação de Muralha de Pedra, a salvaguarda e cegueira de Raio Solar, as áreas de Tempestade de Fogo, a progressão de Dominar Monstro e o limite de distância de Parar o Tempo.
- Animar Objetos agora apresenta estatísticas por tamanho e não recebe uma regra de aumento de alvos por nível de espaço, que não existe no texto de 2014. A ficha também registra o retorno à forma de objeto e a transferência do dano excedente.
- O workflow Android executa uma verificação global de IDs repetidos e assertions específicas para as 17 magias 2014 consolidadas ao longo das últimas rodadas.
- O status de catálogo não substitui compilação nem testes no dispositivo. A PR #30 está aberta e mergeável, mas o head final ainda depende de uma execução real da CI Android, da verificação de assinatura e do empacotamento dos artefatos.
- O cotejo editorial literal com exemplares licenciados e erratas, assim como o teste funcional no aplicativo, continua pendente.


## 42. Varredura global de IDs únicos — 9 de dezembro de 2026

A mesma rotina estática usada pelo workflow Android foi executada sobre a versão atual de `overlay/SpellLibrary.kt`. Resultado: **872 declarações de catálogo (`s(...)` e `sp(...)`) e 872 IDs únicos**, sem nenhum ID declarado mais de uma vez. A verificação cobre registros 2014, 2024 e suplementares.

As duplicatas locais tratadas foram: 20 pares 5.5e identificados nas rodadas 30–33 e 17 fichas 2014 específicas tratadas nas rodadas 34–36. Os dados mecânicos exclusivos de cada edição foram preservados; as entradas 2014 e 2024 não foram fundidas.

O workflow Android já contém a auditoria global para falhar se uma duplicata voltar a ser introduzida. O head atual da PR #30 ainda não possui uma execução de compilação Android, assinatura e empacotamento confirmada. A execução PR anterior reportada com falha utilizava um commit anterior à correção do parâmetro de progressão de Banimento; os eventos `push` subsequentes do branch de validação não criaram jobs. Não declarar a rodada validada por build até que uma execução de CI com job real conclua com sucesso.

Permanecem pendentes os testes funcionais em aplicativo/dispositivo e o cotejo literal com exemplares licenciados e erratas.


## 44. Estado de integração da PR #30 — 9 de dezembro de 2026

A PR #29 foi encerrada como supersedida. A PR #30 é a única proposta aberta para integrar o trabalho na `main`. A varredura global encontrou 872 declarações de catálogo e 872 IDs únicos. O workflow contém auditoria estática global para impedir o retorno de IDs repetidos.

A compilação Kotlin identificou anteriormente um argumento de progressão inválido na ficha Banimento 2014 (`up`); o código foi corrigido para `higher`, conforme a assinatura do helper `nextSpellBatch`. A execução de PR com falha usava o commit anterior à correção, e as execuções de push da branch de validação não criaram jobs. Consequentemente, o APK assinado e os artefatos do head final ainda não estão confirmados. A integração deve aguardar uma execução CI com job real e conclusão de sucesso.

Também permanecem pendentes teste funcional em dispositivo/emulador e cotejo editorial literal com exemplares licenciados e erratas.


## 28. Ajustes de metadados — Explorer's Guide to Wildemount (9 de dezembro de 2026)

A revisão da entrada **Estrela Negra (*Dark Star*)** confirmou que suas regras mecânicas já estavam completas no helper da branch de integração: esfera de até 12 m de raio, componente material consumido (fragmento de ônix e uma gota do sangue do conjurador), 8d10 de dano de força, salvaguarda de Constituição, escuridão mágica, terreno difícil, ausência de som, imunidade a dano trovejante dentro da esfera, surdez, impedimento de componentes verbais e desintegração ao reduzir a criatura a 0 PV. O ajuste desta rodada corrige o nome da subclasse para **Graviturgista** e liga “Dark Star” ao nome PT-BR para permitir pesquisa pelo título original.

Também foram adicionados aliases em inglês para as outras 14 magias do mesmo subconjunto: *Fortune's Favor*, *Gift of Alacrity*, *Gravity Fissure*, *Gravity Sinkhole*, *Immovable Object*, *Magnify Gravity*, *Pulse Wave*, *Ravenous Void*, *Reality Break*, *Sapping Sting*, *Temporal Shunt*, *Tether Essence*, *Time Ravage* e *Wristpocket*. O mapa canônico passa de 291 para **306 pares** inglês/PT-BR. Os nomes portugueses permanecem os títulos exibidos no catálogo; os nomes originais passam a ser pesquisáveis. Referências de conferência: a lista e a descrição de *Dark Star* em *Explorer's Guide to Wildemount*, p. 186–187, e a seção oficial de Dunamancia. A conferência literal final deve continuar respeitando o acesso ao livro licenciado.

O workflow passa a proteger o alias, a classe, a área, o dano e a regra de silêncio de Estrela Negra. O build Android desta rodada ainda depende da execução da CI após o commit.


## 29. Aliases originais das magias XGE — 9 de dezembro de 2026

Foram adicionados títulos em inglês pesquisáveis para as 94 magias XGE presentes no catálogo. Os rótulos em português existentes foram preservados. A fonte de conferência dos nomes é a lista de magias e o capítulo 3 de *Xanathar's Guide to Everything*, disponível no índice oficial de D&D Beyond. A implementação usa o campo `englishName`, que participa do filtro de pesquisa e é mostrado abaixo do título da magia. O workflow verifica a cobertura exata de 94 IDs XGE no mapa canônico.


## 30. Sopro de Dragão — lacuna final da lista XGE (9 de dezembro de 2026)

A comparação da lista XGE revelou 94 registros suplementares XGE, mas a lista do livro contém 95 magias. *Dragon's Breath* (Sopro de Dragão, p. 154) estava presente somente na biblioteca 2024 com ID `55-sopro`. Foi incluído o registro distinto de 2014 com ID `5e-sopro-de-dragao`, fonte XGE, ação para exalar, cone de 4,5 m, 3d6 de um dos cinco tipos de dano, salvaguarda de Destreza e +1d6 por nível do espaço acima do 2º. A ficha 2024 permanece separada e usa Ação Mágica para a exalação.


## 31. Aliases originais dos demais suplementos — 10 de dezembro de 2026

Foram incluídos os títulos ingleses pesquisáveis de 54 entradas de Tasha's Cauldron of Everything, Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica, Acquisitions Incorporated, Astral Adventurer's Guide, The Book of Many Things, Strixhaven: A Curriculum of Chaos, Icewind Dale: Rime of the Frostmaiden, Lost Laboratory of Kwalish, Planescape: Sigil and the Outlands e Eberron: Forge of the Artificer. Os títulos em português permanecem intactos. As listas de TCE, FTD, AI, AAG, SCC e LLK foram conferidas com índices públicos dos respectivos livros; BMT, IDRotF, GGR, Planescape e Eberron foram verificados contra listas e referências de seus suplementos. A cobertura será validada por assertion específica no workflow.


## 32. Cobertura integral de aliases e regras de progressão — 10 de dezembro de 2026

A auditoria comparou 230 IDs suplementares únicos com 230 pares de nomes PT-BR/inglês no mapa canônico, encontrando cobertura completa. Em seguida, comparou os 92 registros que trazem o placeholder de progressão em espaços superiores com as 92 entradas da tabela `verifiedSupplementUpcasting`; os conjuntos de IDs são idênticos. O CI passa a falhar para qualquer alias suplementar ausente ou regra de progressão genérica sem correspondência individual, assim como para uma regra órfã que não corresponda a um marcador.


## 33. Servo Homúnculo — bloco escalável da publicação de 2025 (10 de dezembro de 2026)

A entrada `supp-efa-homunculusservant` estava resumida e não apresentava o bloco de estatísticas próprio. Foi completada com a regra do componente consumido, substituição de homúnculo anterior, descrição de aparência, escalonamento por nível do espaço e bloco com CA 13, PV 5 + 5 por nível, deslocamentos, atributos, imunidades, sentidos, telepatia, Evasão, Vínculo Mágico, Golpe de Força e Canalizar Magia. A implementação refere-se à magia publicada em *Eberron: Forge of the Artificer* (2025), não à infusão homônima de *Eberron: Rising from the Last War* (2019).


## 34. Invocar Espírito Dracônico — bloco completo (10 de dezembro de 2026)

A entrada `supp-ftd-summondraconicspirit` recebeu o bloco de estatísticas do livro *Fizban's Treasury of Dragons*: CA 14 + nível da magia, PV 50 + 10 por espaço acima do 5º, deslocamentos, atributos, resistências distintas por família dracônica, imunidades, sentidos, idiomas, Resistências Compartilhadas, Multiataque, Rasgar e Arma de Sopro. A implementação usa as regras da versão publicada do livro e não a versão preliminar de Unearthed Arcana.


## 35. Escopo da validação dos blocos TCE — 10 de dezembro de 2026

A assertion dos nove blocos de invocação TCE foi ajustada para contar os campos de Desafio e Bônus de Proficiência exclusivamente dentro da função `withTashaSummonStatBlocks()`. Isso evita falso positivo causado por outras fichas de criatura, como o Espírito Dracônico, sem afrouxar a validação das nove invocações.

## 36. Auditoria integral dos construtores e correção de Borrifo Ácido — 9 de dezembro de 2026

A expressão de auditoria anterior verificava apenas chamadas `s(...)` e `sp(...)`. Ela não contava registros declarados por `spell(...)` nem por construtores diretos `LibrarySpell(...)`. A verificação foi ampliada para os quatro formatos. Na fonte atual foram identificadas **953 declarações estáticas e 953 IDs únicos**, sem IDs repetidos: 783 chamadas `s(...)`, 89 `sp(...)`, 67 `spell(...)` e 14 `LibrarySpell(...)`. O total anterior de 872 correspondia somente aos dois primeiros formatos e não deve ser tratado como inventário completo.

A revisão de completude confirmou que os **230 registros suplementares** possuem uma descrição mecânica detalhada, seja diretamente no cadastro, seja nos complementos aplicados pelo pipeline do catálogo. As 94 entradas XGE têm 94 complementos mecânicos individualizados e cobertura integral no mapa de classes.

Foi localizada uma lacuna real em **Borrifo Ácido (D&D 5e/2014)**: a ficha tratava incorretamente o efeito como uma pequena explosão em esfera. A regra original seleciona uma criatura ou duas criaturas visíveis a até 1,5 m uma da outra; cada alvo faz seu próprio teste de Destreza. A área foi substituída por uma descrição de alvos, a descrição foi corrigida e a regra foi detalhada. Dano e progressão de truque já estavam corretos. Fonte: [Basic Rules 2014 — Acid Splash](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

Também foi separado o atributo **Ritual** dos campos de Ataque e Efeitos. O modelo, a deduplicação, a ficha expandida, o cadastro de magias personalizadas e a busca foram ajustados para usar um booleano próprio. Magias cujo tempo já contém “ritual” são reconhecidas automaticamente; os suplementos com marcação ritual em campo legado recebem tratamento explícito. A CI agora protege o novo atributo e a pesquisa por campos mecânicos.

A validação Android do commit com a auditoria ampliada ainda precisa concluir. A alteração permanece na branch de trabalho; não houve integração à `main`.


## 36. Componentes materiais específicos das magias XGE — 10 de dezembro de 2026

Foram substituídos 31 valores genéricos de componentes por descrições específicas de materiais conforme as entradas de *Xanathar's Guide to Everything*. A tabela registra valores mínimos e consumo quando previsto na fonte, incluindo Cerimônia, Criar Homúnculo, Aurora, Bosque Druídico, Invulnerabilidade, Fortaleza Imponente, Sombra de Moil, Cárcere da Alma, Invocar Demônio Maior, Invocar Demônios Menores e outras. A CI compara o conjunto dos 31 IDs e rejeita valores ainda iguais a `V, S, M`.


## 37. Componentes de TCE, EGW e suplementos associados — 10 de dezembro de 2026

Foram acrescentados 30 componentes verificados além da tabela XGE: 12 entradas de *Tasha's Cauldron of Everything*, nove de *Explorer's Guide to Wildemount*, três de *Fizban's Treasury of Dragons*, e entradas de *Acquisitions Incorporated*, *Astral Adventurer's Guide*, *Strixhaven*, *Icewind Dale: Rime of the Frostmaiden* e Planescape. Os detalhes incluem materiais de preço mínimo e itens consumidos quando previsto na fonte. A CI compara o conjunto dos 61 IDs e proíbe que a tabela contenha apenas o marcador `V, S, M`.


## 38. Componentes materiais de BMT, Strixhaven e Lost Laboratory — 10 de dezembro de 2026

Foram adicionados cinco componentes verificados: os três de *The Book of Many Things*, o de *Wither and Bloom* em *Strixhaven: A Curriculum of Chaos* e o de *Galder's Tower* em *Lost Laboratory of Kwalish*. O teste de integridade da tabela de componentes foi atualizado para exigir 66 entradas distintas.

## 39. Harmonização das variantes 5.5e e aliases alternativos — 9 de dezembro de 2026
A revisão individual dos grupos com nomes repetidos encontrou registros antigos que seriam ocultados pela deduplicação por nome, mas ainda continham metadados divergentes. As correções preservam os IDs e mantêm as edições separadas.

- **Bolha Ácida (2024):** a área continua sendo uma esfera de 1,5 m de raio, mas a regra foi corrigida para atingir todas as criaturas dentro dela. Cada criatura realiza seu próprio teste de Destreza e sofre 1d6 de dano ácido em falha. A ficha anterior limitava indevidamente a escolha a uma ou duas criaturas, regra que pertence à versão 2014.
- **Borrifo Ácido (2014):** permanece com a regra própria da edição 2014: escolher uma criatura ou duas criaturas visíveis a até 1,5 m uma da outra; cada alvo realiza seu próprio teste de Destreza. Foi adicionado o alias original *Acid Splash* à ficha 2014, mantendo *Bolha Ácida* como o nome 2024.
- **Fogo das Fadas (2024):** a ficha alternativa agora registra Bardo e Druida, em vez de somente Druida.
- **Luz do Dia (2024):** a ficha alternativa agora registra as cinco classes da fonte: Clérigo, Druida, Paladino, Patrulheiro e Feiticeiro. A descrição também contempla a conjuração em um ponto no alcance ou em um objeto, com a regra da luz solar e da dissipação de Escuridão.

Foram acrescentados aliases em inglês e nomes PT-BR para 41 IDs alternativos, incluindo os registros de Detectar Magia, Boca Encantada, Relâmpago, Perdição, Visão no Escuro, Círculo da Morte, Dedo da Morte, Palavras de Poder, Parar o Tempo, Sinal de Esperança, Comunhão com a Natureza, Bordão Místico, Sexto Sentido e Borrifo Ácido. O mapa de aliases passa por uma assertion que exige os IDs alternativos e falha diante de chaves repetidas.

### Integridade atual do catálogo

- **953** declarações estáticas nos construtores `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`.
- **953** IDs únicos, sem declarações duplicadas.
- **230/230** registros suplementares com alias em inglês.
- **94/94** magias XGE com regra mecânica individualizada e mapeamento de classes.
- **66** componentes materiais suplementares especificados.
- **92** regras individualizadas de progressão em espaços superiores.
- Nenhum dos 953 registros apresenta lacuna nos campos obrigatórios de nome, escola, tempo de conjuração, alcance, componentes, duração, classes ou descrição.

Fontes de conferência: [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), especialmente *Acid Splash*, *Faerie Fire*, *Darkvision* e *Daylight*; [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), para *Acid Splash* 2014.

A execução Android **#520** concluiu com compilação, verificação da assinatura e empacotamento bem-sucedidos em um commit anterior à harmonização destas variantes e aliases. O head atual ainda precisa de uma execução CI completa; esta rodada não foi integrada à `main`.


## 39. Robustez da busca do mapa canônico — 10 de dezembro de 2026

O workflow foi corrigido para localizar `canonicalPtBrSpellNames` sem pressupor que a declaração seja escrita diretamente como `= mapOf(`. Isso evita falha falsa quando a declaração usa tipo genérico explícito, sem alterar o mapa de nomes ou a lógica de busca.


## 40. Cobertura da tabela de componentes suplementares — 10 de dezembro de 2026

A verificação automatizada foi corrigida para reconhecer todos os IDs de suplementos, não apenas XGE. Agora compara os 66 pares chave/valor e exige 66 IDs únicos, além de bloquear o marcador genérico de componentes. A mudança corrige a contagem do teste sem alterar os componentes cadastrados.


## 41. Componentes de Arcana Unleashed e Forgotten Realms: Heroes of Faerûn — 10 de dezembro de 2026

Foram adicionados componentes específicos para 14 magias de *Arcana Unleashed* e 10 de *Forgotten Realms: Heroes of Faerûn*. Materiais caros e consumidos estão descritos, incluindo os de Hindsight, Invulnerability, Iron Body, Death Armor, Deryan's Helpful Homunculi, Alustriel's Mooncloak e Elminster's Effulgent Spheres. Doomtide inclui, além de fuligem e enguia seca, a nota do requisito de três pérolas negras de Pandemônio consumidas para a modalidade de Magia de Círculo. O teste do workflow foi ampliado para 90 componentes únicos.


## 42. Componentes finais e exceções dedicadas — 10 de dezembro de 2026

A tabela de componentes específicos foi ampliada para 91 IDs únicos. A variante AU de *Wither and Bloom* recebeu uma entrada própria para a videira murcha torcida em laço, distinta da entrada de Strixhaven. O componente do Servo Homúnculo 2025 foi validado separadamente como gema ou cristal de pelo menos 100 PO, consumido. O workflow verifica tanto a contagem global quanto essas duas regras.

## 43. Preservação de reedições com mudanças mecânicas — Arcana Unleashed (10 de dezembro de 2026)

A comparação entre registros suplementares de mesmo nome revelou cinco pares em que Arcana Unleashed apresenta uma versão com mudança mecânica relevante. A deduplicação anterior agrupava pelo título normalizado e poderia esconder a versão revisada. Os 10 IDs dessas cinco duplas agora são preservados como variantes independentes e a origem aparece na ficha recolhida:

- **Sesta Mágica:** XGE e AU já permitem escolher uma criatura voluntária adicional por nível do espaço acima do 3º. As regras são equivalentes; as entradas foram consolidadas, a classe Artífice foi incluída no mapa XGE, a fonte combinada é preservada e ambas recebem o componente correto (uma pitada de areia).
- **Drenar Vitalidade:** XGE causa 4d8 em falha, depois 4d8 por Ação em turnos posteriores; AU causa 6d8 inicialmente e 2d8 em turnos posteriores como Ação Bônus, com a progressão da versão revisada.
- **Dragão Ilusório:** a versão AU causa 6d6 no sopro (a versão XGE causa 7d6) e faz inimigos que falham na salvaguarda de Sabedoria soltarem o que estiverem segurando. O sopro usa cone de 18 m e salvaguarda de Inteligência; criaturas que identificam a ilusão têm Vantagem para resistir ao medo e ao sopro.
- **Inundação de Energia Negativa:** XGE causa 5d12 e anima um zumbi que persegue a criatura visível mais próxima; AU causa 3d10 + 25 e um Humanoide morto por ela retorna como Zumbi que obedece a ordens verbais por 24 horas. A versão AU concede 3d10 PV temporários a Mortos-vivos.
- **Palavra de Poder: Dor:** XGE mantém a duração indicada como Instantânea e seus efeitos próprios; AU tem duração de 1 minuto, causa 6d8 de dano de força e aplica Enfeitiçado a alvos com até 100 PV.
- **Murchar e Florescer:** Strixhaven causa 2d6 de dano necrótico; AU causa 3d6 e esclarece que o modificador de conjuração é somado uma única vez à cura, mesmo quando a magia é aprimorada.

**Invulnerabilidade** também aparece em XGE e AU, mas a mecânica é inalterada; permanece como uma única ficha consolidada. **Lâmina do Desastre** foi reeditada em Forgotten Realms: Heroes of Faerûn com regras 2024; a biblioteca 5.5e mantém sua preferência explícita pela versão 2024, em vez de misturar os dados de Tasha.

A chave `spellDeduplicationKey` agora acrescenta o ID para as cinco duplas independentes. A ficha recolhida mostra o suplemento de origem para que versões homônimas sejam distinguíveis. Para registros equivalentes consolidados, a lista de fontes é combinada em vez de descartar uma das referências. O workflow protege os 10 IDs independentes, a consolidação de Sesta Mágica e as regras essenciais da versão AU de Dragão Ilusório.

### Integridade após a rodada

- **953** declarações estáticas e **953 IDs únicos**, sem duplicatas, abrangendo `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`.
- **496** aliases canônicos PT-BR/inglês, todos únicos.
- **230/230** magias suplementares com alias.
- **94/94** magias XGE com regra mecânica e mapeamento de classes individualizados.
- **93** componentes materiais suplementares específicos.
- **92** regras de progressão em espaços superiores.
- Nenhum campo obrigatório vazio nos 953 registros.

Referências de conferência para as mudanças de AU: [Enervation 2024](https://d20hero.online/2024/spells/enervation/), [Negative Energy Flood 2024](https://dnd2024.wikidot.com/spell%3Anegative-energy-flood), [Illusory Dragon AU](https://dnd.huijiwiki.com/wiki/%E6%B3%95%E6%9C%AF/Arcana_Unleashed/Illusory_Dragon), [Wither and Bloom AU](https://d20hero.online/2024/spells/wither-and-bloom/), [Catnap e progressão AU](https://hardcodex.com/artificer/?edition=2024&lang=en&spellbook=), [Power Word Pain AU](https://d20hero.online/2024/spells/power-word-pain/), e a análise de alterações nas reedições de AU em [Dungeon Mister](https://dungeonmister.com/guides/spells/spells-arcana-unleashed-dnd-2024/).

A auditoria estática e a preparação da assinatura do workflow Android mais recente já passaram; a execução ainda está na etapa de compilação do APK. Não declarar o head validado até as etapas de compilação, verificação da assinatura e empacotamento terminarem com sucesso. Nenhuma integração à `main` foi feita.


## Revisão individual — Devastação Temporal (10 de dezembro de 2026)

A conferência da regra de *Time Ravage* identificou que o texto mecânico mencionava apenas *Restauração Maior* de 9º círculo como forma de reverter o envelhecimento. A fonte também permite que *Desejo* encerre os efeitos e restaure a idade anterior do alvo. O campo mecânico foi completado e a CI recebeu uma assertion específica para impedir a omissão dessa opção. A alteração aguarda a execução do workflow no head atualizado.


## Correção individual — Comando (D&D 5e/2014) — 10 de dezembro de 2026

A comparação de **Comando** com as regras do SRD 5.1 encontrou omissões no resumo mecânico. A ficha agora registra que a magia não afeta mortos-vivos, criaturas que não entendem o idioma do conjurador ou alvos para os quais a ordem seja diretamente nociva; esclarece que a magia termina quando o alvo não consegue cumprir a ordem; detalha o comando Parar para criaturas voadoras; e especifica que alvos escolhidos com espaços superiores devem ficar a até 9 m uns dos outros. O exemplo antes chamado “Deitar” foi padronizado como **Prostrar-se** para corresponder ao efeito de deixar o alvo Caído.

A alteração está restrita ao ID `5e-comando`. O registro `55-comando` da edição 2024 foi preservado sem mudanças, pois a redação e os comandos dessa versão são diferentes. A lista de classes (Clérigo e Paladino) e os campos de nível, alcance, componentes e duração foram mantidos.

Fontes de conferência: [D&D Beyond — Basic Rules 2014, Command](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#Command); [Boteco do RPG — Comando, SRD 5.1](https://botecodorpg.com.br/sistemas/dnd-5e/magias/comando).

A validação de conteúdo foi feita por comparação textual com as fontes; a execução CI Android após este commit ainda precisa ser confirmada.


## Revisão editorial — Estrela Negra (10 de dezembro de 2026)

A ficha `supp-egw-darkstar` foi conferida com a descrição de *Dark Star* em *Explorer's Guide to Wildemount*. A regra de desintegração foi explicitada: quando o dano da magia reduz uma criatura a 0 PV, a criatura e tudo que estiver vestindo ou carregando são reduzidos a pó cinzento fino, com exceção dos itens mágicos. Permanecem registrados o raio máximo de 12 m, a escuridão mágica, o terreno difícil, o silêncio, a imunidade a dano trovejante para criaturas e objetos inteiramente dentro da esfera, a condição Surdo, a impossibilidade de conjurar magias com componente verbal e o dano de 8d10 de força com teste de Constituição para metade.

Fonte consultada: [Explorer's Guide to Wildemount — descrição de Dark Star](https://fliphtml5.com/DnD5E/Explorers-Guide-To-Wildemount/Explorers_Guide_To_Wildemount/187/).


## Revisão editorial — Círculo da Morte 2014/2024 (10 de dezembro de 2026)

As descrições das entradas de catálogo das duas edições foram alinhadas ao texto oficial: a esfera afeta **cada criatura na área**, sem restringir o efeito a criaturas vivas. A redação antiga foi removida das três declarações encontradas no catálogo. As regras mecânicas existentes foram preservadas: 2014 causa 8d6 de dano necrótico e aumenta em 2d6 por nível de espaço acima do 6º; 2024 causa 8d8 e aumenta em 2d8 por nível acima do 6º. Alcance, componentes, duração, teste de Constituição e dano pela metade em sucesso também foram mantidos.

Fontes: [D&D Beyond — Basic Rules 2014, Circle of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) · [D&D Beyond — Basic Rules 2024, Circle of Death](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão editorial — Criar Mortos-Vivos 2014 (10 de dezembro de 2026)

A ficha 2014 estava resumida demais e omitia partes essenciais da regra. Foram completados os componentes materiais (terra de sepultura, água salobra e uma ônix negra de 150 PO por cadáver), a restrição de conjuração noturna, os alvos (até três cadáveres de humanoides Médios ou Pequenos), a criação de Carniçais, o comando por ação bônus a até 36 m, a duração de controle de 24 horas e a renovação do controle sem animar novos cadáveres. A progressão foi explicitada para espaços de 7º, 8º e 9º círculos, preservando as opções de ghasts, wights e Múmias indicadas pela regra. A ficha 2024 não foi alterada nesta rodada.

Fonte: [D&D Beyond — Basic Rules 2014, Create Undead](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).


### Ajuste da validação CI — Criar Mortos-Vivos

A primeira execução após a revisão falhou na etapa de auditoria estática porque uma assertion procurava a expressão “Espaço de 9º círculo” como se fosse o início do campo, mas a progressão está corretamente armazenada em um único texto iniciado por “Espaço de 7º círculo”. A assertion foi ajustada para verificar o trecho interno do 9º círculo. Também foi refinada a tradução do segundo pote material para deixar explícito que ele é de argila, conforme a fonte.


## Revisão editorial — Catapulta (10 de dezembro de 2026)

A entrada `supp-xge-catapult` foi corrigida. A magia não é de *Xanathar's Guide to Everything*: sua fonte é *Elemental Evil Player's Companion*. O ID foi mantido para preservar referências internas existentes. Foram completados o peso do objeto (1–5 lb, aproximadamente 0,5–2,5 kg), a exigência de não estar vestido ou carregado, o trajeto em linha reta de até 90 ft (27 m), a interrupção ao atingir uma superfície sólida, o teste de Destreza e o dano de 3d8 contundente tanto ao objeto quanto ao que ele atingir. A progressão foi corrigida: cada espaço acima do 1º aumenta o peso máximo em 5 lb (aprox. 2,5 kg) e o dano em 1d8. Classes registradas: Feiticeiro, Mago e Artífice.

Fonte: [D&D Beyond — Catapult, Elemental Evil Player's Companion](https://www.dndbeyond.com/spells/2372-catapult).


A conversão das unidades imperiais foi refinada para maior precisão: 1–5 lb corresponde aproximadamente a 0,45–2,27 kg, e cada espaço superior acrescenta aproximadamente 2,27 kg ao peso máximo.


### Ajuste de integração — Catapulta

A regra de progressão de Catapulta foi ligada ao campo de níveis superiores reconhecido pelo helper de dados suplementares. O mapa de classes também foi corrigido para incluir Artífice, além de Feiticeiro e Mago. O override fornece a mecânica detalhada e a fonte correta; o ID histórico `supp-xge-catapult` permanece estável para não quebrar referências.


Ajuste de CI — Catapulta: as assertions foram alinhadas ao modelo de dados do catálogo, no qual o dano base fica no campo `damageOrHealing` e a progressão é fornecida pelo mapa `verifiedSupplementUpcasting`. Não houve mudança na regra; apenas na correspondência entre teste e campo armazenado.


A assertion preexistente da classe Artífice foi atualizada para aceitar Catapulta além de Sesta Mágica, refletindo a ampliação correta do mapa de classes. Nenhuma regra de magia foi alterada nesta correção de teste.


## Revisão estrutural — Sesta Mágica (10 de dezembro de 2026)

A progressão individualizada já existia no mapa verificado (`+1 criatura voluntária por espaço acima do 3º`), mas o registro não encaminhava o marcador ao campo `higherLevels`. O marcador foi ligado ao argumento correto; o helper continua fornecendo a descrição mecânica completa da magia e agora também preenche a progressão exibida na seção “Em níveis superiores”.

Fonte: *Xanathar's Guide to Everything*, Catnap.


Correção de compilação: os registros XGE usam a assinatura local `s(..., area, damage, save, rules, up)`, com cinco argumentos opcionais após a fonte. Catapulta e Sesta Mágica foram ajustadas a essa assinatura; a progressão fica no argumento `up`, e a mecânica detalhada de Catapulta continua sendo fornecida pelo override verificado.


Ajuste final do marcador de progressão: os registros usam o texto literal do marcador no argumento `up`, conforme o contrato do auditor estático. Como o texto é idêntico à constante de runtime, o helper continua substituindo-o pela regra verificada; isso preserva a assinatura de cinco argumentos opcionais e evita erro de compilação.


## Auditoria dedicada — D&D: World of Warcraft Gameplay Expansion (10 de dezembro de 2026)

A auditoria ficou restrita ao suplemento *D&D: World of Warcraft Gameplay Expansion*. A página de suporte oficial do D&D Beyond confirma que o livro contém **69 magias novas**. A lista pública de magias foi usada como índice de cobertura por círculo e título; os resumos mecânicos foram redigidos para o catálogo em português, sem copiar blocos de texto extensos.

- [x] Comparar a relação do suplemento com overlay/SpellLibrary.kt.
- [x] Adicionar as **69 magias** como registros próprios, com IDs supp-wow-*.
- [x] Restringir o lote à edição 5.5e; a edição 2014 não recebe essas entradas.
- [x] Preencher círculo, escola, tempo de conjuração, alcance, componentes, duração, classe, resumo e campos mecânicos relevantes.
- [x] Manter os títulos originais em inglês pesquisáveis pelo campo englishName.
- [x] Evitar colisões de nomes com magias já existentes.
- [x] Preservar **Metamorfose em Massa** de XGE separada da versão WoW, que tem outra área, critério de alvo e efeitos.
- [x] Conferir a estrutura: 69 IDs WoW distintos; arquivo com 1.022 declarações estáticas e 1.022 IDs únicos, sem repetição de ID.
- [ ] Confirmar a execução de CI no commit atualizado, incluindo compilação Android, assinatura e empacotamento.

**Distribuição conferida por círculo:** truques 2; 1º círculo 17; 2º círculo 11; 3º círculo 14; 4º círculo 10; 5º círculo 8; 6º círculo 3; 7º círculo 1; 8º círculo 1; 9º círculo 2. **Total: 69.**

**Nomes incluídos por círculo:**

- **Truques:** Pulso Arcano (*Arcane Pulse*), Ira (*Wrath*).
- **1º círculo:** Golpe Azul (*Azure Strike*), Correntes de Gelo (*Chains of Ice*), Consumir Alma (*Consume Soul*), Aperto da Morte (*Death Grip*), Poder do Ébano (*Ebon Might*), Abraço Entrópico (*Entropic Embrace*), Investida Vil (*Fel Rush*), Armadilha Congelante (*Freezing Trap*), Nova Gélida (*Frost Nova*), Investida Infernal (*Infernal Strike*), Chama Viva (*Living Flame*), Fogo Lunar (*Moonfire*), Golpe Rúnico (*Rune Strike*), Golpe do Flagelo (*Scourge Strike*), Palavra Sombria: Dor (*Shadow Word: Pain*), Arremesso de Glaive (*Throw Glaive*), Sangue Vampírico (*Vampiric Blood*).
- **2º círculo:** Consagração (*Consecration*), Maldição da Agonia (*Curse of Agony*), Morte e Decomposição (*Death and Decay*), Sopro Onírico (*Dream Breath*), Erupção Ígnea (*Eruption*), Raio Ocular (*Eye Beam*), Espreita Feral (*Feral Prowl*), Marca Flamejante (*Fiery Brand*), Foice Gélida (*Frostscythe*), Rugido de Ursoc (*Roar of Ursoc*), Sigilo de Chamas (*Sigil of Flame*).
- **3º círculo:** Escamas Abrasadoras (*Blistering Scales*), Espinhos Demoníacos (*Demon Spikes*), Flor Esmeralda (*Emerald Blossom*), Rajada Gélida (*Flurry*), Prece Guiada (*Guided Prayer*), Mão de Gul'dan (*Hand of Gul'dan*), Golpe Sifonante (*Leeching Strike*), Metamorfose Demoníaca (*Metamorphosis*), Oração da Recomposição (*Prayer of Mending*), Chuva de Fogo (*Rain of Fire*), Rebrota (*Regrowth*), Inverno Implacável (*Remorseless Winter*), Picada de Serpente (*Serpent Sting*), Ceifar Alma (*Soul Reap*).
- **4º círculo:** Sopro dos Éons (*Breath of Eons*), Nova do Caos (*Chaos Nova*), Estrela Colapsante (*Collapsing Star*), Escudo Divino (*Divine Shield*), Tempestade de Brasas (*Emberstorm*), Nova Sagrada (*Holy Nova*), Horror Psíquico (*Psychic Horror*), Chuva Estelar (*Starfall*), Dilatação Temporal (*Time Dilation*), Abalo (*Upheaval*).
- **5º círculo:** Tempestade Óssea (*Bonestorm*), Voo Onírico (*Dream Flight*), Armadilha Explosiva (*Explosive Trap*), Estimular (*Innervate*), Resgate (*Rescue*), Estrela Estilhaçante (*Shattering Star*), Sigilo das Correntes (*Sigil of Chains*), Erupção do Vazio (*Void Eruption*).
- **6º círculo:** Varredura Azul (*Azure Sweep*), Combustão (*Combustion*), Tranquilidade (*Tranquility*).
- **7º círculo:** Devastação (*Lay Waste*).
- **8º círculo:** Árvore da Vida (*Tree of Life*).
- **9º círculo:** Apoteose (*Apotheosis*), Metamorfose em Massa (WoW) (*Mass Polymorph*).

**Desambiguações de catálogo:** *Metamorphosis* foi localizada como **Metamorfose Demoníaca**, para não se confundir com a magia básica **Metamorfose**. *Flurry* foi localizada como **Rajada Gélida**, para não se confundir com **Rajada** de XGE. *Eruption* foi localizada como **Erupção Ígnea**. A ficha de *Mass Polymorph* do WoW foi nomeada **Metamorfose em Massa (WoW)**; a ficha XGE supp-xge-masspolymorph permanece intacta e separada.

**Limite da conferência:** a contagem oficial de 69 foi confirmada pelo D&D Beyond; a relação pública de títulos e metadados foi usada para a conferência de cobertura. A revisão literal de cada regra contra a cópia licenciada do livro continua sendo uma etapa editorial distinta e não é declarada concluída nesta auditoria.

Fontes de referência: [D&D Beyond — suporte oficial: 69 novas magias no livro](https://www.dndbeyond.com/forums/d-d-beyond-general/general-discussion/235481-d-d-world-of-warcraft-gameplay-expansion); [D&D Beyond — compêndio de World of Warcraft](https://www.dndbeyond.com/sources/dnd/wow); [índice público das magias por círculo](https://dnd2024.wikidot.com/spell:wow).


## Revisão editorial integral das regras — lote inicial (11 de dezembro de 2026)

**Escopo desta rodada:** conferência de registros da biblioteca 5.5e contra as descrições oficiais de *D&D 2024 Basic Rules*, limitada a Hex, Destruição Divina e à distinção com Favor Divino. Este lote registra somente os achados verificados; não representa a conclusão da revisão das 1.022 declarações do catálogo.

### Correções confirmadas

- **Danação (*Hex*, ID `55-hex`):** corrigida a escola de Necromancia para Encantamento; especificado o componente material (olho de newt petrificado); completada a progressão de duração que faltava para espaço de 2º círculo (4 horas). Permanecem 8 horas para espaços de 3º/4º e 24 horas para 5º ou superior.
- **Destruição Divina (*Divine Smite*, ID `55-golpe-divino`):** removida a sobrescrita incorreta que transformava esta magia em Favor Divino. O registro agora corresponde à magia de 1º círculo de Evocação: ação bônus imediatamente após acertar com arma corpo a corpo ou Golpe Desarmado, componente V, duração instantânea, +2d8 radiante (+1d8 contra corruptor ou morto-vivo) e +1d8 por nível do espaço acima do 1º.
- **Favor Divino (*Divine Favor*, ID `55-favor-divino`):** preservado como registro separado de Transmutação, com bônus de ação, duração de 1 minuto e +1d4 radiante nos acertos com armas. Isso impede a colisão entre duas magias distintas.

### Validação adicionada

- [x] Conferir escolas, gatilho, componentes, duração e dano contra o índice oficial 2024.
- [x] Criar assertions de CI para a escola de Hex, seu componente e todos os níveis da progressão.
- [x] Criar assertions de CI para gatilho, escola, duração e dano de Destruição Divina.
- [x] Proteger o registro independente de Favor Divino.
- [ ] Executar CI Android, compilação, assinatura e empacotamento no commit desta rodada.
- [ ] Prosseguir com o próximo lote de magias; as demais entradas 2014/2024 e suplementos ainda não foram revisadas integralmente.

**Fontes oficiais de consulta:** [D&D Beyond — Hex (2024)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#Hex); [D&D Beyond — Divine Favor e Divine Smite (2024)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DivineSmite).


### Correção adicional confirmada na mesma rodada — Sussurros Dissonantes (2024)

- **Sussurros Dissonantes (`55-sussurros`):** a salvaguarda agora explicita o efeito integral em falha: 3d6 de dano psíquico e uso imediato da Reação, se disponível, para mover-se o mais longe possível do conjurador pelo caminho mais seguro. Em sucesso, sofre apenas metade do dano.
- A CI agora protege expressamente a disponibilidade da Reação e a distância máxima do movimento.
- Fonte: [D&D Beyond — Basic Rules 2024, Dissonant Whispers](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DissonantWhispers).


### Correção adicional confirmada na mesma rodada — Orbe Cromático (2024)

- **Orbe Cromático (`55-orbe-cromatico`):** completada a regra de ricochete. Após saltar para um novo alvo, a esfera não pode saltar novamente com espaço de 1º círculo; a conjuração precisa usar espaço de 2º ou superior. Nesses casos, o limite de saltos é igual ao nível do espaço gasto. Cada salto exige novo ataque e nova rolagem de dano, e uma mesma criatura não pode ser atingida duas vezes pela conjuração.
- A progressão de dano (+1d8 por nível acima do 1º) foi preservada.
- A CI passou a verificar tanto a trava de 2º círculo quanto o limite de saltos por nível do espaço.
- Fonte: [D&D Beyond — Basic Rules 2024, Chromatic Orb](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#ChromaticOrb).


## Revisão editorial — 7º círculo, lote 2 (11 de dezembro de 2026)

**Escopo:** fichas D&D 2024 de 7º círculo que continham regras resumidas ou incompletas. A comparação foi feita com as descrições de magia das Basic Rules 2024 da D&D Beyond. Nenhuma ficha da edição 2014 foi alterada neste lote.

### Correções aplicadas

- **Espada Arcana (*Mordenkainen’s Sword*, `55-espada-arcana`):** corrigidos alcance para 27 m e duração com Concentração até 1 minuto; dano de 4d12 + modificador de conjuração; ataque inicial quando a espada surge e movimento de até 9 m com Ação Bônus nos turnos posteriores.
- **Bola de Fogo Retardada (`55-bola-fogo-retardada` e `55-bola-fogo-adiavel`):** explicitados o gatilho de toque, o teste de Destreza, a possibilidade de arremessar a conta, a explosão se ela entrar no espaço de uma criatura ou colidir com objeto sólido, o incêndio de objetos inflamáveis e a progressão por espaços acima do 7º.
- **Gaiola de Força (*Forcecage*, `55-gaiola-de-forca` e `55-jaula-forca`):** preservada Concentração por até 1 hora; completados tamanho e espaçamento das barras, expulsão de criaturas parcialmente contidas ou grandes demais, escape por teleporte/viagem planar com teste de Carisma, bloqueio do Plano Etéreo e impossibilidade de dissipar com Dissipar Magia.
- **Mansão Magnífica (*Mordenkainen’s Magnificent Mansion*, `55-mansao-magnifica`):** detalhados a porta e quem pode atravessá-la, dimensões máximas da planta, banquete, dissipação de objetos removidos, cem servos e expulsão de criaturas/objetos ao fim.
- **Projetar Imagem (`55-projetar-imagem`):** completados local previamente visto, controle por Ação Mágica, movimento de 18 m, imitação de gestos/fala, interação física e teste de Estudar/Investigação para reconhecer a ilusão.
- **Símbolo (`55-simbolo`):** detalhados a quebra do glifo se o objeto for deslocado, dificuldade de percepção, definição e filtragem de gatilhos, esfera iluminada por 10 minutos, frequência de exposição e os seis efeitos completos.
- **Simulacro (`55-simulacro`):** acrescentado o requisito de concluir a conjuração tocando a criatura e uma pilha de gelo/neve do mesmo tamanho; clarificados comportamento, reparo durante Descanso Longo e destruição ao conjurar novamente.

### Verificações adicionadas

- [x] Overrides limitados a IDs `55-`, sem alterar declarações 2014.
- [x] Assertions no workflow Android para os principais valores e gatilhos corrigidos.
- [ ] Confirmar execução completa da CI, compilação Android, assinatura e empacotamento no novo head.
- [ ] Testar as fichas expandidas no aplicativo em dispositivo ou emulador.

**Fontes oficiais de consulta:** [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DelayedBlastFireball), especialmente *Delayed Blast Fireball*, *Forcecage*, *Mordenkainen’s Magnificent Mansion*, *Mordenkainen’s Sword*, *Project Image*, *Simulacrum* e *Symbol*.


## Revisão editorial — 7º círculo, lote 3 (11 de dezembro de 2026)

- **Teleporte (2024):** completada a tabela de familiaridade e os quatro resultados: círculo permanente/objeto vinculado, destino muito familiar, visto casualmente, visto uma vez/por descrição e destino falso. Incluídos dano e repetição de contratempos, área similar e desvio de 2d12 milhas.
- A descrição foi mantida curta; somente a tabela e as consequências necessárias para resolver a magia foram acrescentadas.
- Adicionadas assertions de CI para os intervalos principais e efeitos do contratempo.

Referência de regras: [D&D 2024 Wiki — Teleport](https://dnd2024.wikidot.com/spell:teleport); conferência cruzada: [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão editorial — 7º círculo, lote 4 (suplementos XGE)

- **Coroa Estelar:** 7 orbes, ataque como Ação Bônus, 4d12 radiante, luz conforme os orbes restantes e +2 orbes por espaço acima do 7º.
- **Palavra de Poder: Dor:** limite de 100 PV, deslocamento máximo, Desvantagem e testes de Constituição para encerrar o efeito ou concluir conjuração.
- **Templo dos Deuses:** componente, tamanho, tipos repelidos, salvaguarda, penalidade interna, bloqueio de Adivinhação, cura adicional e propriedades do templo.
- **Redemoinho:** área, movimento, sucção de objetos, dano, contenção, elevação e escape.

As quatro fichas permanecem identificadas como magias de *Xanathar's Guide to Everything*; não foram convertidas em versões 2024 do Livro do Jogador.


## Revisão editorial — magias de 7º círculo, lote 5 (11 de dezembro de 2026)

**Escopo:** oito fichas D&D 2024 conferidas com as descrições oficiais das *Basic Rules 2024*. Os registros 2014 permanecem separados.

- **Ressurreição:** retorno com todos os PV; neutralização de venenos, fechamento de feridas e restauração de partes ausentes; penalidade inicial de −4 em testes de D20, reduzida após cada Descanso Longo; custo adicional para o conjurador quando a morte ocorreu há 365 dias ou mais.
- **Refugiar (*Sequester*):** condição Invisível, proteção contra Adivinhação/detecção/observação mágica, animação suspensa de criaturas, ausência de envelhecimento e necessidades vitais, condição de término em até 1,6 km e encerramento ao sofrer dano.
- **Eterealidade:** movimento e percepção na Fronteira Etérea, restrição de interação entre planos, retorno ao espaço correspondente, dano por deslocamento se o espaço estiver ocupado e encerramento imediato quando conjurada em plano incompatível.
- **Transição Planar:** grupo de até oito criaturas voluntárias de mãos dadas; destino planar descrito em termos gerais ou sequência conhecida de Círculo de Teletransporte; acomodação em espaços próximos se o círculo não comportar o grupo.
- **Rajada Prismática:** cone de 18 m, oito resultados possíveis por alvo, cinco raios de dano elemental, progressão de Contido para Petrificado no raio índigo, cegueira/teleporte no violeta e dois raios no resultado especial.
- **Dedo da Morte:** salvaguarda de Constituição, 7d8 + 30 necrótico e criação de Zumbi quando um Humanoide morre pela magia.
- **Tempestade de Fogo:** até dez cubos contíguos de 3 m, 7d10 de fogo, salvaguarda de Destreza e incêndio de objetos inflamáveis desprotegidos.
- **Inverter a Gravidade:** cilindro de 15 m de raio por 30 m de altura, salvaguarda de Destreza para agarrar apoio fixo, colisões no teto, suspensão no topo e queda ao término.

### Proteção automatizada
- [x] Assertions de CI para os oito overrides e seus principais valores, gatilhos, condições e áreas.
- [x] Overrides aplicados somente aos IDs da edição 2024.
- [ ] Executar CI Android completa no head atualizado; compilação, assinatura e empacotamento ainda não estão confirmados.
- [ ] Testar as fichas no aplicativo em dispositivo/emulador.

**Fontes oficiais:** [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), seções *Etherealness*, *Finger of Death*, *Fire Storm*, *Plane Shift*, *Prismatic Spray*, *Resurrection*, *Reverse Gravity* e *Sequester*.


## Revisão editorial — magias de 7º círculo, lote 6 (11 de dezembro de 2026)

**Escopo:** revisão da cobertura restante de D&D 2024/5.5e e inclusão de uma magia ausente do Livro do Jogador 2024.

- **Palavra de Poder: Fortalecer (*Power Word Fortify*):** adicionada à biblioteca 5.5e como magia de 7º círculo de Encantamento para Bardo e Clérigo; ação, alcance de 18 m, componente verbal, duração instantânea; distribui 120 PV temporários entre até seis criaturas visíveis. Fonte registrada separadamente como *Player's Handbook (2024)*, sem atribuí-la ao SRD.
- **Palavra Sagrada (*Divine Word*, ID `55-palavra-divina`):** corrigida a condição de aplicação da tabela, que só afeta alvos com 50 PV ou menos; mantido o banimento planar independente dos PV atuais para Celestiais, Elementais, Fadas e Corruptores que falhem no teste de Carisma.
- **Conjurar Celestial:** conferidos raio de 3 m, altura de 12 m, cura 4d12 + modificador, dano radiante 6d12, deslocamento do cilindro de 9 m e limite de uma aplicação por criatura por turno; registro já estava completo.
- **Regeneração:** conferidos 4d8 + 15 PV iniciais, 1 PV no início de cada turno durante 1 hora e regeneração de partes decepadas após 2 minutos; registro já estava completo.
- **Miragem Arcana:** conferidos área de até 1 milha quadrada, elementos sensoriais, alteração de terreno, estruturas, objetos removidos e interação de Visão da Verdade; registro já estava completo.

### Proteção automatizada
- [x] Adicionada a nova ficha com ID exclusivo e fonte PHB 2024.
- [x] Corrigida Palavra Sagrada sem alterar o registro 2014.
- [x] Adicionadas assertions para a ficha nova, os 120 PV temporários, o limite de seis alvos e o banimento planar.
- [x] Conferida a presença das magias de 7º círculo já registradas: Conjurar Celestial, Regeneração e Miragem Arcana.
- [ ] Confirmar CI Android completa, compilação, assinatura e empacotamento no head atualizado.
- [ ] Testar a busca e exibição da nova ficha no aplicativo.

**Fontes:** [D&D Beyond — atualizações do Livro do Jogador 2024](https://www.dndbeyond.com/posts/1810-updates-in-the-players-handbook-2024); [D&D Beyond — Basic Rules 2024, descrições de magias](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Player's Handbook 2024 — lista e descrição de Power Word Fortify](https://www.dndbeyond.com/sources/dnd/phb-2024).


## Revisão mecânica — magias de 8º círculo 2024, lote 1 (11 de dezembro de 2026)

**Escopo:** seis fichas da biblioteca 5.5e cotejadas com as descrições oficiais de D&D 2024. Nenhum registro 2014 foi alterado.

- **Formas Animais (Animal Shapes):** completadas a transformação por Ação Mágica em turnos posteriores, a preservação do tipo, PV, Dados de Vida, tendência, comunicação e atributos mentais, as limitações anatômicas, a proibição de conjurar magias, o equipamento fundido, os PV temporários da forma e as condições individuais de término.
- **Campo Antimagia (Antimagic Field):** detalhados os efeitos suprimidos, a impossibilidade de conjurar/usar Ação Mágica/criar efeitos, o bloqueio de áreas mágicas e de teletransporte/viagem planar, o fechamento temporário de portais, a exceção de Artefatos/divindades, o consumo da duração durante a supressão, a interação com Dissipar Magia e a não anulação entre campos.
- **Antipatia/Simpatia:** corrigido o alvo para criatura ou objeto Enorme ou menor; removida a opção de área cúbica; atualizado o componente para mistura de vinagre e mel; completados o alcance de ativação de 36 m, os deslocamentos por caminho seguro, a restrição de afastamento em Simpatia, a salvaguarda após dano e a repetição do teste quando o alvo se afasta.
- **Clone:** completados o toque na criatura ou amostra de carne, o recipiente selável de tamanho adequado, o consumo do diamante, a escolha da idade do clone, a permanência enquanto o recipiente estiver intacto, a transferência da alma e a condição inerte dos restos do corpo original.
- **Controlar o Clima (Control Weather):** removida a ideia de progressão por estágios; a ficha passa a seguir as três variáveis oficiais, o prazo de 1d4 × 10 minutos para cada mudança e o retorno gradual do clima ao fim. Mantida a exigência de estar ao ar livre.
- **Limpar a Mente (Mind Blank):** ampliada a proteção para incluir alinhamento, qualquer meio de obter informações, observação remota e controle mental, inclusive por magias como Desejo.

### Proteção automatizada
- [x] Assertions de CI para metadados, limites, componentes e efeitos críticos das seis fichas.
- [x] Alterações restritas a IDs 55-; versões 2014 preservadas.
- [ ] Executar CI Android completa no novo head, incluindo compilação, assinatura e empacotamento.
- [ ] Prosseguir a revisão mecânica individual das demais magias de 8º círculo.

**Fontes oficiais:** [D&D Beyond — Animal Shapes e Antimagic Field](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Antipathy/Sympathy](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Clone](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Control Weather](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Mind Blank](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


### Ajuste da CI do lote 1 — 8º círculo 2024

A execução #1153 parou na auditoria estática porque duas assertions de texto de Clone e Controlar o Clima não respeitavam a capitalização inicial das frases no catálogo. As regras mecânicas não foram alteradas nesta correção; somente as strings esperadas dos testes foram alinhadas ao conteúdo efetivo. A nova execução deve validar novamente todas as assertions antes de compilar o APK.


A execução #1154 ainda parou na auditoria estática, agora por uma terceira assertion que procurava a frase de Limpar a Mente com inicial minúscula. O catálogo contém o efeito completo; a verificação foi alinhada à capitalização efetiva do texto. Nenhuma regra foi modificada neste ajuste.


### Resultado da CI — lote 1 de 8º círculo 2024

- [x] Auditoria estática: sucesso.
- [x] Compilação do APK assinado: sucesso.
- [x] Verificação do APK e assinatura: sucesso.
- [x] Empacotamento e salvamento dos artefatos: sucesso.
- [x] Execução #1155, run `48807207345`, head `6c955f7`.
- [ ] Revisar mecanicamente as demais fichas do 8º círculo e executar teste funcional no aplicativo.


## Revisão mecânica — magias restantes de 8º círculo 2024, lote 2 (11 de dezembro de 2026)

**Escopo:** conferência das fichas restantes do PHB 2024 e inclusão de Telepatia, sem alterar registros 2014.

- **Suplício (Befuddlement):** os IDs 55-enfraquecer-intelecto e 55-embotamento foram normalizados para o mesmo nome e a mesma ficha mecânica; nenhum registro 2014 foi tocado. Dano, salvaguarda de Inteligência, bloqueio de magias/Ação Mágica, repetição a cada 30 dias e efeitos que encerram a condição foram explicitados.
- **Explosão Solar (Sunburst):** componente corrigido para um pedaço de pedra solar; área, 12d6 radiante, cegueira, salvaguarda repetida e dissipação de Escuridão mágica especificados.
- **Palavra de Poder: Atordoar:** unificados os dois IDs 2024; limite de 150 PV, deslocamento 0 acima do limite e teste de Constituição no fim de cada turno foram explicitados.
- **Labirinto:** teste de Inteligência (Investigação) CD 20 pela ação Estudar movido do campo de salvaguarda para as regras; sucesso encerra a magia.
- **Semiplano:** completada a regra de término: objetos permanecem, criaturas só são expelidas se escolherem, e as expelidas surgem Caídas nos espaços desocupados próximos da antiga porta.
- **Tsunami:** corrigidos alcance para 1,6 km, componentes para V,S e duração para 6 rodadas sem Concentração. Incluídos dano inicial e progressivo, movimento da parede, salvaguardas de Força, limite de dano por rodada, redução de altura e teste de Atletismo para nadar.
- **Telepatia (Telepathy):** adicionada ao catálogo 5.5e como magia de 8º círculo de Adivinhação de Mago, com alcance ilimitado, anéis de prata vinculados, duração de 24 horas e elo limitado ao mesmo plano.
- **Conferidas sem alteração mecânica:** Dominar Monstro, Terremoto, Loquacidade, Aura Sagrada e Nuvem Incendiária já continham os gatilhos, valores e efeitos essenciais de 2024.

### Proteção automatizada
- [x] Assertions para duplicatas normalizadas, componentes, dano, testes, término, progressões e presença de Telepatia.
- [x] Alterações restritas aos registros 2024 e à inclusão de Telepatia; registros 2014 preservados.
- [x] CI Android #1159 (run `48812042827`) concluída com sucesso no head de código `0cbc219`: auditoria estática, build do APK assinado, verificação de assinatura e empacotamento.
- [ ] Testar busca, exibição e comunicação de Telepatia no aplicativo.

**Fontes:** [D&D Beyond — descrições oficiais das magias de 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Roll20 — Telepathy, Player's Handbook (2024)](https://roll20.net/compendium/dnd5e/Spells%3ATelepathy?expansion=32231).


### CI — ajuste da assertion de Telepatia, lote 2

A execução #1157 interrompeu a auditoria estática em uma assertion que exigia inicial maiúscula, enquanto a frase estava no meio do parágrafo e começava com minúscula. O trecho da regra já estava presente no registro; somente o texto esperado da assertion foi alinhado à frase real. A CI precisa ser reexecutada no novo head.


### Precisão textual — Befuddlement

Na conferência final da descrição oficial, a salvaguarda foi ajustada para repetir ao final de **cada período de 30 dias**, e o componente passou a usar a tradução mais literal de *key ring*: uma argola de chaves sem chaves. A CI também verifica explicitamente a repetição periódica.


### Resultado da CI — lote 2 de 8º círculo 2024

- [x] Execução #1159, run `48812042827`, no commit de código `0cbc219b2843a2ca2ee20d293142a1aecb5a3cc9`.
- [x] Auditoria estática.
- [x] Preparação de assinatura e configuração do Gradle.
- [x] Build do APK assinado.
- [x] Verificação do APK e da assinatura.
- [x] Empacotamento e salvamento dos artefatos.
- [ ] Testes funcionais de busca e visualização no aplicativo.

**Execução:** https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48812042827

O commit posterior a essa execução será somente documental: as alterações de código do lote 2 foram exatamente as testadas no head acima.


## Revisão mecânica — suplementos 2024, magias de 8º círculo, lote 3 (11 de dezembro de 2026)

**Escopo:** magias novas/atualizadas de *Arcana Unleashed* (2026) e *Forgotten Realms: Heroes of Faerûn* (2025). As entradas de 2014 e os registros de World of Warcraft não foram convertidos para 2024.

- **Espelhos Fascinantes (Entrancing Mirrors):** completados os alvos (até três), componente de fragmento de espelho, 7d6 psíquico, salvaguarda de Inteligência, Atordoado e repetição da salvaguarda ao fim dos turnos.
- **Corpo de Ferro (Iron Body):** componente ajustado para pó de diamante de pelo menos 250 PO, consumido; adicionadas Resistências, Imunidades, bloqueio de aumento de Exaustão e encerramento imediato das condições já presentes.
- **Anel Relampejante (Lightning Ring):** corrigido alcance para Pessoal; especificado o componente de pelo e anel de vidro; separados os gatilhos e testes de Constituição da Emanação e Destreza da Linha; adicionados dano, Surdez e dimensões da Linha. Removida a restrição indevida a criaturas hostis.
- **Momento de Presciência (Moment of Prescience):** especificados os dois gatilhos de Reação e a alteração do resultado do d20 para 20 no teste falho ou 1 na jogada de ataque que acertou o conjurador.
- **Dragão Ilusório (Illusory Dragon):** conferida a ficha 2024 de *Arcana Unleashed*; mantidas separadas as regras 2014 de *Xanathar's Guide to Everything*.
- **Estrela Sagrada de Mystra (Holy Star of Mystra):** completados raio, ataque mágico recorrente, dano de força/radiante, Cobertura de Três Quartos e Reação para rebater magia de 7º círculo ou inferior que tenha apenas o conjurador como alvo.
- **Classificação de legado:** *Abi-Dalzim's Horrid Wilting*, *Maddening Darkness* e *Mighty Fortress* de XGE, e *Dark Star* e *Reality Break* de EGW permanecem como entradas de suplementos 2014. *Tree of Life* está marcado como World of Warcraft e não foi tratado como magia oficial de D&D 2024.

### Proteção automatizada e validação
- [x] Assertions para campos críticos dos cinco registros de *Arcana Unleashed*/*Heroes of Faerûn*; o Dragão Ilusório também é verificado.
- [x] Registros legados XGE/EGW e a entrada WoW permanecem fora deste lote.
- [ ] CI Android do lote 3.
- [ ] Testes funcionais de busca e exibição no aplicativo.

**Fontes de verificação:** [D&D Beyond — Arcana Unleashed: magias de alto círculo](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from); [Arcana Unleashed — lista e níveis de magia](https://dnd2024.wikidot.com/spell:au); [Entrancing Mirrors](https://dnd2024.wikidot.com/spell:entrancing-mirrors); [Iron Body](https://dnd2024.wikidot.com/spell:iron-body); [Lightning Ring](https://dnd2024.wikidot.com/spell:lightning-ring); [Moment of Prescience](https://d20hero.online/2024/spells/moment-of-prescience/); [Holy Star of Mystra](https://dnd2024.wikidot.com/spell:holy-star-of-mystra).


### Correção de metadado material — Espelhos Fascinantes

A conferência da ficha original confirmou que o componente material é um fragmento de espelho. O campo `components` foi preenchido explicitamente; antes disso, a regra estava descrita na mecânica mas não aparecia no campo próprio. A assertion da CI cobre o componente.



## Revisão mecânica — 8º círculo 2024, lote 4: rechecagem individual do PHB

**Escopo:** reabertura individual das 18 magias do *Player's Handbook* 2024, incluindo as fichas que os lotes anteriores haviam classificado como conferidas sem alteração. As entradas 2014 foram mantidas intactas.

### Resultado por ficha

| Magia | Resultado da rechecagem |
|---|---|
| Formas Animais | Regras de transformação, estatísticas preservadas, equipamento, PV temporários e término conferidos. |
| Campo Antimagia | **Corrigido:** acrescentada a supressão das propriedades mágicas de itens mágicos dentro da emanação e sobre qualquer coisa nela. |
| Antipatia/Simpatia | Alvo, tipo de criatura, raio de 36 m, salvaguarda, movimento obrigatório, repetição e imunidade temporária conferidos. |
| Suplício (Befuddlement) | Dois IDs 2024 continuam unificados; dano, impedimento de conjurar/usar Ação Mágica e repetição a cada 30 dias conferidos. |
| Clone | Amostra de carne, recipiente, maturação de 120 dias, transferência de alma e corpo original conferidos. |
| Controlar o Clima | **Corrigido:** incluídas as tabelas de estágios de precipitação, temperatura e vento, a mudança de apenas um estágio por vez e a opção de mudar a direção do vento. |
| Semiplano | Tamanho da sala, porta, destino de criaturas/objetos e conexões com semiplanos conferidos. |
| Dominar Monstro | Salvaguarda inicial, vantagem situacional, repetição após dano, elo telepático, comandos e reação conferidos. |
| Terremoto | Área, terreno difícil, fissuras, testes, dano estrutural e desabamento conferidos. |
| Loquacidade | Substituição do d20 por 15 em testes de Carisma e proteção contra detecção de mentiras conferidas. |
| Aura Sagrada | **Ajuste de estrutura:** salvaguarda de Constituição agora também consta no campo próprio, além da explicação mecânica. |
| Nuvem Incendiária | Dano, obscurecimento, movimento, vento e limite de uma salvaguarda por criatura por turno conferidos. |
| Labirinto | Ação Estudar, teste de Inteligência (Investigação) CD 20 e retorno ao espaço de origem conferidos. |
| Limpar a Mente | Imunidades e proteção contra leitura, detecção, observação remota e controle mental conferidas. |
| Palavra de Poder: Atordoar | Limite de 150 PV, efeito alternativo sobre deslocamento e repetição da salvaguarda conferidos. |
| Explosão Solar | Componente, raio, dano radiante, cegueira e interação com Escuridão mágica conferidos. |
| Telepatia | Criatura voluntária familiar, limite planar, mensagens sensoriais e reconhecimento do interlocutor conferidos. |
| Tsunami | Alcance, duração, parede de água, dano decrescente, deslocamento e testes de Força conferidos. |

### Resultado e proteção

- [x] Rechecadas individualmente as 18 magias do PHB 2024 de 8º círculo.
- [x] Rechecadas as seis entradas suplementares 2024 de 8º círculo já cadastradas: Espelhos Fascinantes, Corpo de Ferro, Anel Relampejante, Momento de Presciência, Dragão Ilusório e Estrela Sagrada de Mystra.
- [x] Preservadas as variantes 2014 de XGE/EGW; *Tree of Life* continua classificada como conteúdo de World of Warcraft, não como magia oficial de D&D.
- [x] Incluídas assertions de CI para as regras adicionais de Campo Antimagia e Controlar o Clima, o campo de salvaguarda de Aura Sagrada e verificações de regressão para Dominar Monstro, Terremoto, Loquacidade e Nuvem Incendiária.
- [ ] Confirmar a nova execução de CI Android.
- [ ] Testar busca, abertura e exibição das fichas no aplicativo.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024: descrições de magias](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). A conferência suplementar permanece documentada com as fontes de cada obra no lote 3 acima.

## Revisão mecânica — 9º círculo 2024, lote 1

**Escopo:** auditoria individual das dez magias de 9º círculo listadas para o PHB 2024. As variantes 2014 permanecem separadas; registros de suplementos também ficam fora deste lote PHB.

| Magia | Resultado |
|---|---|
| Aprisionamento | **Corrigido:** componente material (estatueta do alvo de 5.000 PO), classes Bruxo/Mago, imunidade de 24 horas após sucesso, proteções durante o aprisionamento, gatilho de encerramento e requisito de 9º círculo para Dissipar Magia. |
| Cura Completa em Massa | Reconfirmados 700 PV de cura distribuíveis, alvos visíveis no alcance e remoção de Cego, Surdo e Envenenado. |
| Palavra de Poder: Curar | Reconfirmados cura total, remoção de Enfeitiçado, Amedrontado, Paralisado, Envenenado e Atordoado, além da Reação para levantar-se quando Caído. |
| Palavra de Poder: Matar | Reconfirmados limite de 100 PV e 12d12 de dano psíquico acima dele. |
| Muralha Prismática | **Completado:** opacidade, CA, luz, cegueira por aproximação, proteção de criaturas designadas, término se surgir ocupando espaço de criatura, ordem e efeitos das sete camadas, condições de destruição e interação com Campo Antimagia/Dissipar Magia. |
| Alterar Forma | **Corrigido:** PV temporários são recebidos ao assumir cada forma, e a magia termina quando não restam PV temporários. |
| Tempestade da Vingança | Reconfirmados alcance de 1 milha, nuvem de raio 300 pés, salvaguarda inicial, sequência de efeitos por turno e obscurecimento/terreno difícil/vento nos turnos finais. |
| Polimorfia Total | **Completado:** limite de ND para criatura em criatura, PV temporários, restrições de anatomia/equipamento, limites de objeto em criatura (ND 9), controle após uma hora e criatura em objeto. |
| Encarnação Fantasmagórica (Weird) | Reconfirmados raio de 30 pés, dano inicial de 10d10, condição Amedrontado, metade em sucesso e dano/reteste no fim dos turnos. |
| Desejo | Reconfirmados os usos alternativos de 2024, incluindo cura de si mesmo e até 20 criaturas, resistência permanente, imunidade mágica por 8 horas, substituição de Talento, nova rolagem e estresse. |

### Resultado e proteção

- [x] Confirmada a presença das dez magias de 9º círculo do PHB 2024 no catálogo 5.5e.
- [x] Corrigidas as fichas de Aprisionamento, Muralha Prismática, Alterar Forma e Polimorfia Total.
- [x] Rechecadas as demais seis fichas sem alteração mecânica adicional.
- [x] Adicionadas assertions específicas de CI para componentes, classes, limites, salvaguardas, PV temporários e interações.
- [ ] Confirmar CI Android do novo head.
- [ ] Testar busca, abertura e exibição das dez fichas no aplicativo.

**Fonte primária:** [D&D Beyond — Basic Rules 2024: Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). A lista de magias revisadas/novas do PHB 2024 foi cruzada com [a atualização oficial do Player's Handbook 2024](https://www.dndbeyond.com/posts/1810-updates-in-the-players-handbook-2024).

## Revisão mecânica — 9º círculo 2024, lote 2: magias do PHB sem revisão editorial recente

**Escopo:** seis magias de 9º círculo do PHB 2024 que não estavam entre as dez entradas novas/revisadas destacadas no resumo oficial de mudanças.

| Magia | Resultado |
|---|---|
| Projeção Astral | **Corrigido:** duração até ser dissipada; componente consumido por alvo (jacinta 1.000+ PO e barra de prata 100+ PO); animação suspensa, cordão prateado, transição entre planos, término individual e encerramento por Ação Mágica. |
| Sexto Sentido (Foresight) | **Corrigido:** vantagem em todos os Testes de D20, desvantagem nos ataques contra o alvo e término antecipado se a magia for conjurada novamente; removida a regra antiga de não poder ser Surpreendido como efeito separado. |
| Portal (Gate) | Metadados e regras de 2024 rechecados: alcance, componente, duração, abertura, orientação, frente/verso, governantes planares e transporte da criatura nomeada estavam corretos. |
| Chuva de Meteoros | **Corrigido:** criatura em mais de uma esfera sofre o efeito apenas uma vez; objetos não mágicos desprotegidos também sofrem dano e pegam fogo se inflamáveis. |
| Parar o Tempo | **Corrigido:** encerramento também considera efeitos criados durante os turnos extras, objetos vestidos ou carregados por outras pessoas e distância superior a 1.000 pés. |
| Ressurreição Verdadeira | **Corrigido:** removida a água benta do componente; agora exige diamantes de 25.000+ PO consumidos. Completada a regra para criar novo corpo em espaço desocupado a até 10 pés, dizendo o nome da criatura. |

- [x] Rechecadas individualmente as seis fichas.
- [x] Corrigidas Projeção Astral, Sexto Sentido, Chuva de Meteoros, Parar o Tempo e Ressurreição Verdadeira.
- [x] Reconfirmado Portal sem ajuste mecânico.
- [x] Assertions específicas de CI adicionadas.
- [ ] Confirmar CI Android do novo head.
- [ ] Testar as fichas no aplicativo.

**Fonte primária:** [D&D Beyond — Basic Rules 2024: Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

 
## Auditoria mecânica comparativa — Forcecage e Delayed Blast Fireball (11 de dezembro de 2026)

### Forcecage — edição 2014

A ficha foi corrigida para duração de **1 hora sem Concentração** e componente de **pó de rubi no valor de 1.500 PO, não consumido**. O registro agora distingue a jaula (cubo de até 6 m de lado, barras de cerca de 1,3 cm com intervalos semelhantes) da caixa sólida (cubo de até 3 m). A ficha descreve o tratamento de criaturas totalmente ou parcialmente dentro da área, a impossibilidade de saída não mágica, o teste de Carisma ao tentar teletransporte/viagem interplanar, a extensão ao Plano Etéreo e a regra de que *Dissipar Magia* não encerra a prisão.

### Forcecage — edição 2024

A ficha permanece distinta: **Concentração até 1 hora** e pó de rubi de **1.500 PO ou mais, consumido**. O texto mecânico da jaula e da caixa foi completado sem importar a duração ou o custo de componente de 2014.

### Delayed Blast Fireball — edição 2014

A ficha agora descreve o raio amarelo e a conta que permanece durante a Concentração, o dano-base de 12d6 e o aumento de 1d6 ao final de cada turno enquanto não detona, a explosão em esfera de 6 m que se espalha ao redor de esquinas, a salvaguarda de Destreza, a interação de toque/arremesso e o impacto da conta contra criaturas ou objetos sólidos. Também registra o dano a objetos, a ignição de objetos inflamáveis não vestidos ou carregados e o aumento do dano-base por espaços acima do 7º.

### Delayed Blast Fireball — edição 2024

A ficha **Bola de Fogo Adiável** permanece independente da ficha 2014 e conserva a regra 2024 para a conta arremessada: a magia termina e explode quando a conta entra no espaço de uma criatura ou colide com um objeto sólido.

### Identidade e pesquisa

A deduplicação continua a agrupar nomes equivalentes dentro de cada edição, sem fundir as regras de 2014 e 2024. O campo de busca também consulta os aliases de identidade, permitindo encontrar a ficha por “Gaiola”, “Jaula”, “Cárcere”, “Retardada” ou “Adiável”, mesmo quando a tela exibe apenas o título canônico.

**Validação:** foram adicionadas assertions de CI para os overrides de cada edição, os componentes materiais distintos e a procura por nomes alternativos. O resultado de build/CI deste commit ainda será verificado separadamente.

Fontes: [D&D Beyond — Basic Rules 2014, Forcecage](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2014, Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Forcecage e Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão individual — Forcecage / Jaula de Força 5.5e (11 de dezembro de 2026)

A comparação com as Basic Rules 2024 encontrou dois registros em português para a mesma magia, **Gaiola de Força** e **Jaula de Força**. A primeira entrada estava resumida demais e omitia regras que alteram diretamente a resolução: criaturas parcialmente dentro ou grandes demais são empurradas para fora; a forma de jaula permite passagem de matéria e magias entre as barras, enquanto a caixa sólida bloqueia matéria e magias; a fuga por teletransporte ou viagem planar exige teste de Carisma; a prisão alcança o Plano Etéreo; e Dissipar Magia não a encerra. Esses detalhes foram completados na entrada Gaiola de Força. A entrada Jaula de Força teve a duração corrigida para **Concentração, até 1 hora**, conforme a fonte.

Os IDs foram preservados para não quebrar referências internas. A normalização de alias/deduplicação entre os dois títulos continua sendo tratada separadamente; não foram fundidas fichas nem alterados registros 2014.

Fonte: D&D Beyond Basic Rules 2024, “Forcecage”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

Validação de conteúdo registrada no commit `313a66a`; auditoria estática e build Android do head atualizado ainda pendentes.


## Revisão individual — Teleporte 2024 (11 de dezembro de 2026)

A ficha 5.5e já possuía os quatro grupos de resultado e as faixas numéricas da tabela de Teleport, mas suas definições de familiaridade estavam comprimidas em rótulos curtos. A revisão completou o significado de cada categoria para consulta durante o jogo:

- **Círculo permanente:** círculo cujo encadeamento de sigilos o conjurador conhece.
- **Objeto vinculado:** objeto retirado do destino desejado e mantido pelo conjurador nos últimos seis meses.
- **Muito familiar:** local visitado muitas vezes, estudado com cuidado ou visível no momento da conjuração.
- **Visto casualmente:** local visto mais de uma vez, mas sem familiaridade profunda.
- **Visto uma vez ou descrito:** local visto uma única vez (inclusive magicamente) ou conhecido pela descrição de outra pessoa, como em um mapa.
- **Destino falso:** lugar que não existe, como um esconderijo que só apareceu em uma ilusão.

Foram preservados os intervalos da tabela oficial: círculo permanente e objeto vinculado chegam ao alvo; muito familiar (01–05 contratempo, 06–13 área semelhante, 14–24 fora do alvo, 25–00 no alvo); visto casualmente (01–33, 34–43, 44–53, 54–00); visto uma vez ou descrito (01–43, 44–53, 54–73, 74–00); destino falso (01–50 contratempo, 51–00 área semelhante). O contratempo causa 3d10 de dano de força em cada criatura transportada ou no objeto-alvo e exige nova rolagem, podendo repetir. Área semelhante usa o local visual/tematicamente mais próximo; fora do alvo desloca o grupo/objeto 2d12 milhas em uma das oito direções; no alvo chega ao destino escolhido.

O ID `55-teletransporte` foi preservado, assim como a ficha 2014. O helper `withCompletedSupplementMechanics()` fornece o detalhamento à ficha exibida; a CI agora verifica expressamente as definições e consequências essenciais.

Fonte: D&D Beyond Basic Rules 2024, “Teleport”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

A alteração de conteúdo e as assertions foram gravadas no commit `22c4dc5`; a CI Android desse head ainda precisa terminar para validar compilação, assinatura e empacotamento.


## Revisão comparativa — Mirage Arcane 2014/2024 (11 de dezembro de 2026)

O cotejo das duas edições encontrou uma distinção mecânica que não estava clara na entrada 2014. **A versão 2014 exige que o formato geral do terreno permaneça o mesmo**; sua ilusão altera a aparência e os elementos sensoriais da área sem remover essa limitação. A ficha `5e-miragem-arcana` agora registra expressamente essa restrição.

A ficha `55-miragem-arcana` foi mantida separada e sem a restrição antiga. A redação oficial 2024 descreve os efeitos sensoriais, a mudança de terreno difícil, estruturas que podem ser alteradas ou acrescentadas, a remoção de partes ilusórias que saiam da área e a interação de criaturas com Visão Verdadeira, mas não conserva a cláusula de que a forma geral do terreno deve permanecer igual. Não se deve transportar essa regra de 2014 para 2024.

Nenhum ID foi alterado e nenhuma outra magia foi modificada nesta rodada. A CI agora procura explicitamente a limitação da ficha 2014 e a presença do override próprio da edição 2024.

Fontes: [D&D Beyond — Basic Rules 2014, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

A correção e as assertions foram gravadas na branch de auditoria; o resultado de compilação e assinatura do APK para o novo head continua pendente.


## Revisão individual — Teleport 2014 (11 de dezembro de 2026)

A ficha `5e-teletransporte` estava resumida e reutilizava um critério de tamanho de objeto que pertence à versão 2024. A revisão corrigiu o alvo 2014: pode-se transportar um único objeto visível que caiba inteiramente em um cubo de 10 pés (aproximadamente 3 m), desde que não esteja sendo segurado ou carregado por uma criatura não voluntária.

A tabela 2014 agora distingue **Círculo permanente**, **Objeto associado**, **Muito familiar**, **Visto casualmente**, **Visto uma vez**, **Descrição** e **Destino falso**, cada qual com seus intervalos próprios. Para **Fora do alvo**, a distância passou a ser 1d10 × 1d10 por cento da distância que seria percorrida, em direção aleatória determinada por 1d8 (norte, nordeste, leste, sudeste, sul, sudoeste, oeste ou noroeste). O **Contratempo** causa 3d10 de dano de força em cada criatura transportada ou no objeto-alvo e exige nova rolagem da tabela; ele pode ocorrer repetidamente.

A ficha `55-teletransporte` continua independente: mantém o limite de objeto Grande ou menor e o desvio de 2d12 milhas da versão 2024. Nenhum ID foi alterado. A CI agora protege a tabela e os resultados específicos de 2014.

Fonte: [D&D Beyond — Basic Rules 2014, Teleport](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

A alteração de conteúdo e as assertions foram gravadas na branch de auditoria; build e assinatura do APK do head atualizado ainda precisam ser confirmados.


## Revisão comparativa — Plane Shift 2014/2024 (11 de dezembro de 2026)

A conferência da ficha `5e-mudanca-plano` encontrou um resumo incompleto: ele mencionava somente o teste contra uma criatura involuntária e não descrevia a viagem voluntária, os requisitos para um destino por Círculo de Teletransporte nem o ponto de chegada quando o círculo é pequeno. Também havia um registro alternativo `5e-viagem-planar` com componente genérico e regra resumida.

O helper `withCompletedSupplementMechanics()` agora complementa ambos os IDs 2014 com os mesmos detalhes, preservando os identificadores existentes. Para a viagem voluntária, o conjurador e até oito criaturas voluntárias dão as mãos em círculo e atravessam para outro plano. O destino pode ser indicado em termos gerais; o Mestre determina o ponto em ou próximo ao local. Alternativamente, o conjurador pode usar um Círculo de Teletransporte em outro plano cuja sequência de sigilos conheça; se o círculo não acomodar todo o grupo, os integrantes aparecem nos espaços desocupados mais próximos.

A opção de banimento 2014 também foi completada: escolhe-se uma criatura involuntária ao alcance de toque, faz-se um ataque mágico corpo a corpo e, em caso de acerto, o alvo realiza uma salvaguarda de Carisma. Em falha, é transportado a um local aleatório no plano especificado e deve encontrar por conta própria um meio de voltar ao plano atual. O componente foi especificado como haste metálica bifurcada de pelo menos 250 PO, sintonizada a um plano específico.

A versão 2024 `55-mudanca-plano` foi preservada sem esse modo de banimento; as Basic Rules 2024 mantêm apenas o transporte voluntário. Assim, as diferenças entre edições não são misturadas. A CI agora verifica a presença do complemento 2014, o componente e as consequências do banimento.

Fontes: [D&D Beyond — Basic Rules 2014, Plane Shift](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Plane Shift](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

O código foi atualizado no commit `1d554ec` e as assertions de CI no commit `841904d`; os documentos desta auditoria foram atualizados em commits subsequentes. Build/assinatura do head mais novo ainda precisam de confirmação.


## Revisão mecânica em lote — Plane Shift e Prismatic Spray 2014/2024 (11 de dezembro de 2026)

### Plane Shift
Os IDs 2014 `5e-mudanca-plano` e `5e-viagem-planar` estavam resumidos de forma insuficiente. Ambos agora recebem, por meio de `withCompletedSupplementMechanics()`, a regra da viagem voluntária com o conjurador e até oito criaturas que dão as mãos em círculo; a escolha de destino em termos gerais com chegada em ou próximo do local; a alternativa de chegar a um Círculo de Teletransporte cuja sequência de sigilos seja conhecida; e a chegada nos espaços desocupados mais próximos quando o círculo não comporta todos. Também foi completado o modo de banimento 2014: ataque mágico corpo a corpo contra criatura involuntária ao alcance, salvaguarda de Carisma em caso de acerto e transporte para local aleatório do plano escolhido em falha. A haste bifurcada de metal de pelo menos 250 PO, sintonizada a um plano, foi especificada como componente.

A ficha 2024 `55-mudanca-plano` permanece voluntária e não recebeu o modo de banimento, ausente no texto 2024. Os IDs históricos continuam separados.

### Prismatic Spray
A ficha 2014 `5e-esguicho-prismatico` continha apenas um resumo genérico e não apresentava a tabela dos raios. O override agora detalha a rolagem de 1d8 separada para cada criatura, os cinco resultados de dano (vermelho/fogo, laranja/ácido, amarelo/elétrico, verde/veneno e azul/frio) de **10d6**, com metade em sucesso na salvaguarda de Destreza, e os efeitos de Índigo, Violeta e Especial. Índigo impõe Contida e permite testes de Constituição até três sucessos encerrarem ou três falhas causarem Petrificação; Violeta impõe Cega e pode banir o alvo para outro plano; Especial aplica dois raios, repetindo resultado 8. A ficha 2024 mantém **12d6** nos cinco resultados de dano, sem importar o valor antigo.

Foram acrescentadas assertions à CI para o override 2014, os 10d6 e os resultados Índigo, Violeta e Especial. A edição 2024 permaneceu intacta.

Fontes: [D&D Beyond — Basic Rules 2014, Plane Shift e Prismatic Spray](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Plane Shift e Prismatic Spray](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), especialmente a descrição de Prismatic Spray na seção P.

Código gravado no commit `2098d0b`; assertions CI no commit `f3c362f`. Build Android do head mais recente ainda não confirmado.


## Revisão individual — Fire Storm / Tempestade de Fogo 2014 e 2024 (11 de dezembro de 2026)

A revisão da ficha 2014 identificou um erro introduzido no complemento editorial: o campo `higherLevels` estava preenchido com **+1d10 de dano por nível de espaço acima do 7º**. Essa progressão não existe na descrição oficial de *Fire Storm*. O valor foi removido. A magia continua causando 7d10 de dano de fogo, com teste de Destreza para metade, usando até dez cubos contíguos de 3 m; objetos sofrem dano e objetos inflamáveis não vestidos ou carregados pegam fogo. A opção de deixar a vida vegetal ilesa permanece somente no resumo 2014, que a contém.

A ficha 2024 foi conferida separadamente: também causa 7d10 e não oferece progressão em espaços superiores; sua redação não inclui a opção de poupar vida vegetal. A entrada 2024 permanece um registro próprio, sem reutilizar o texto da versão 2014.

A CI passou a exigir o dano-base 7d10, a existência da entrada 2024 e a ausência de `higherLevels` no override 2014. Não foram alteradas outras fichas nem dados de classes nesta rodada.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado da alteração:** código no commit `cda9939`; proteção CI no commit `b6900bf`; registro desta auditoria gravado na branch de trabalho. Workflow Android ainda não confirmado para o head final.


## Correção de componente — Mordenkainen’s Sword 2014 (11 de dezembro de 2026)

A conferência da ficha `5e-espada-arcana` encontrou um componente material resumido em excesso. A versão 2014 especifica uma espada em miniatura de platina **com empunhadura e pomo de cobre e zinco**, no valor de 250 PO. O helper agora repõe essa descrição completa apenas na edição 2014. O componente simplificado próprio da ficha 2024 `55-espada-arcana` não foi alterado.

A CI recebeu uma assertion para evitar a perda desse detalhe. Fonte: [D&D Beyond — Basic Rules 2014, Mordenkainen’s Sword](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

Código gravado no commit `a590a5f`; assertion de CI no commit `c1e02a5`. O build Android do head atualizado continua pendente de execução confirmada.


## Revisão comparativa — Divine Word / Palavra Divina 2014 e 2024 (11 de dezembro de 2026)

A comparação das duas edições revelou erros na ficha `5e-palavra-divina`. A versão 2014 foi corrigida para os quatro efeitos cumulativos por faixa de pontos de vida: até 50 PV, Surda por 1 minuto; até 40 PV, Surda e Cega por 10 minutos; até 30 PV, Cega, Surda e Atordoada por 1 hora; até 20 PV, morte instantânea. O resumo anterior aplicava Amedrontado e Atordoado por apenas uma rodada, o que não corresponde ao texto de 2014.

Também foi corrigido o banimento extraplanar: qualquer Celestial, Elemental, Fada ou Corruptor que falhe na salvaguarda de Carisma é enviado ao plano de origem e não pode retornar ao plano atual durante 24 horas, independentemente dos PV atuais. A ficha anterior restringia esse efeito aos que tinham 20 PV ou menos.

A entrada `55-palavra-divina` permanece separada e não recebeu essas regras de 2014. A mecânica 2024 usa seus próprios intervalos e condições: até 20 PV, morte; 21–30 PV, Cego, Surdo e Atordoado por 1 hora; 31–40 PV, Cego e Surdo por 10 minutos; 41–50 PV, Surdo por 1 minuto; além do banimento extraplanar para criaturas aplicáveis que falhem.

Foram adicionadas verificações CI para os quatro limites 2014, o banimento independente dos PV e a remoção da condição Amedrontado incorreta. Nenhum ID foi alterado; a mudança ficou restrita à ficha 2014 e às assertions correspondentes.

Fonte oficial: D&D Beyond Basic Rules 2014, “Divine Word”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; comparação da versão 2024 com D&D Beyond Basic Rules 2024, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado da alteração:** regra no commit `403a825`; assertions CI no commit `d9d8d71`; relatório registrado na branch de auditoria. CI Android do head atualizado ainda pendente.


## Revisão de regra — Mordenkainen's Sword 2024 (11 de dezembro de 2026)

O complemento de `55-espada-arcana` havia alterado a duração para “1 minuto” e afirmava que a magia não exigia Concentração. A consulta da ficha individual da magia no D&D Beyond, vinculada ao *Player's Handbook* 2024, mostra **Concentração, até 1 minuto**. A duração e a regra mecânica da ficha foram corrigidas para refletir isso. Permanecem intactos o alcance de 27 m, a espada em miniatura de 250+ PO, o ataque mágico corpo a corpo de 4d12 + modificador de conjuração e o uso de Ação Bônus para mover a espada até 9 m e repetir o ataque.

A página agregada “Spell Descriptions” das Basic Rules 2024 apresenta a duração apenas como “1 Minute”, sem o marcador de Concentração; para esta distinção foi usada a ficha individual do D&D Beyond, que declara explicitamente “Concentration 1 Minute”. A classe continua Bardo e Mago. A alteração é exclusiva do registro 2024; a ficha 2014 preserva seu componente material específico e suas regras próprias.

A CI agora exige `Concentração, até 1 minuto` e bloqueia a antiga frase que dizia não exigir Concentração. Nenhum ID foi alterado.

Fonte: [D&D Beyond — Mordenkainen's Sword (Player's Handbook 2024)](https://www.dndbeyond.com/spells/2619118-mordenkainens-sword).

**Estado:** correção de código em `847a338`, assertion em `b2078fd`, documentação nesta branch; a conclusão da CI Android do head atualizado permanece pendente.


## Conferência de cobertura por classe — 7º círculo 2024 (11 de dezembro de 2026)

A lista de magias de 7º círculo das seis classes foi comparada com as entradas da biblioteca 5.5e. A checagem não encontrou ficha básica ausente nem classe faltando no conjunto auditado. Totais nas listas oficiais: **Bardo 12; Clérigo 8; Druida 6; Feiticeiro 8; Bruxo 4; Mago 13**. As listas se sobrepõem, portanto a soma representa atribuições de classe e não magias únicas.

Uma dúvida específica sobre **Símbolo** foi resolvida: o registro `55-simbolo` já declara Bardo, Clérigo, Druida e Mago. A classe Druida não estava faltando, e a ficha não precisou de alteração. **Palavra de Poder: Fortificar** também está presente como `55-palavra-de-poder-fortificar`, com classes Bardo e Clérigo, registrada separadamente a partir do *Player's Handbook* 2024. As entradas 2014 não foram alteradas durante esta comparação.

A CI agora protege a presença de Druida em Símbolo 2024 e a entrada de Palavra de Poder: Fortificar. Esta rodada é uma validação de cobertura por classe; não modifica as regras mecânicas das magias.

Fontes oficiais: [D&D Beyond Basic Rules 2024 — Character Classes](https://www.dndbeyond.com/sources/dnd/br-2024/character-classes), seções “Level 7 Bard/Cleric/Druid/Sorcerer/Warlock/Wizard Spells”; *Player's Handbook* 2024, p. 306, “Power Word Fortify”.

**Estado:** nenhuma alteração de dados de classe necessária. Assertions CI registradas no commit `e6a0609`; execução Android do head com a correção de Concentração da Espada de Mordenkainen e essas novas assertions ainda em andamento.


## Revisão individual — Finger of Death / Dedo da Morte 2014 (11 de dezembro de 2026)

A biblioteca contém duas declarações 2014 equivalentes, `5e-dedo-da-morte` e `5e-dedo-morte`, que são agrupadas na deduplicação por identidade da magia. A comparação com a ficha oficial encontrou diferença de completude: uma das declarações mencionava apenas que o Humanoide poderia se erguer posteriormente sob controle; a outra mencionava controle permanente, mas não explicitava o momento nem o comando verbal. Para impedir que a deduplicação escolha a descrição menos completa, foi criado um override comum às duas variantes.

A regra 2014 agora especifica que o Humanoide morto se ergue como Zumbi **no início do próximo turno** e que o Zumbi fica **permanentemente sob o comando do conjurador**, seguindo suas ordens verbais da melhor forma que puder. O dano permanece 7d8 + 30 necrótico, com salvaguarda de Constituição para metade. Nenhum texto da edição 2024 foi alterado; nela o efeito secundário é apresentado separadamente como obediência a ordens verbais, sem misturar a frase histórica da edição 2014.

A CI exige a presença do override que cobre os dois IDs e a redação do controle permanente/ordens verbais. IDs preservados.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Finger of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Finger of Death](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra corrigida no commit `4515185`; assertions no commit `a244fac`; validação Android do head atual pendente.


## Revisão comparativa — Regenerate / Regeneração 2014 e 2024 (11 de dezembro de 2026)

A comparação das fichas oficiais encontrou duas diferenças que o resumo 2014 havia perdido. O componente de *Regenerate* 2014 exige uma roda de orações **e água benta**; a ficha `5e-regeneracao` continha apenas a roda. O componente foi completado. Também faltava a regra especial de recolocação: além de regenerar partes amputadas após 2 minutos, se o conjurador tiver a parte decepada e a mantiver contra o coto, a magia une a parte ao corpo instantaneamente. Essa regra foi acrescentada ao campo mecânico 2014. O efeito contínuo foi esclarecido como 1 PV no início de cada turno durante 1 hora (10 PV por minuto).

A ficha 2024 `55-regeneracao` foi mantida independente: seu componente é somente uma roda de orações, e o texto 2024 diz que partes decepadas voltam a crescer após 2 minutos, sem repetir a regra 2014 de recolocação imediata com a parte disponível. O efeito de cura base (4d8 + 15) e a recuperação de 1 PV no início de cada turno por 1 hora são comuns às duas.

A CI agora exige a água benta e a regra de junção instantânea no registro 2014 e mantém o componente 2024 separado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Regenerate](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Regenerate](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `43bccff`; assertions CI no commit `79d438c`; esta entrada registra a distinção entre edições. CI Android do head atualizado pendente.


## Revisão comparativa — Magnificent Mansion / Mansão Magnífica 2014 e 2024 (11 de dezembro de 2026)

A revisão da ficha `5e-mansao-magnifica` encontrou um componente material incorreto e um resumo mecânico curto demais. O componente oficial 2014 não é um portal feito genericamente de marfim, prata e ouro por 15 PO: exige **um portal em miniatura esculpido em marfim, um pequeno pedaço de mármore polido e uma colher minúscula de prata, cada item valendo pelo menos 5 PO**. A ficha também foi ampliada para especificar o portal cintilante de 1,5 m × 3 m, acesso de criaturas designadas, abertura/fechamento sem ação a até 9 m, invisibilidade quando fechado, limite de 50 cubos de 3 m, banquete de nove pratos para até 100 pessoas, 100 criados quase transparentes, tarefas permitidas e proibição de atacar/danificar criaturas, restrição dos criados de não saírem da mansão e expulsão de criaturas e objetos ao fim da magia. A redação de expulsão de objetos segue a errata 2014 do PHB.

A ficha 2024 `55-mansao-magnifica` foi mantida sem alteração: seu material é uma porta em miniatura no valor mínimo de 15 PO, e a regra usa o texto atualizado da versão 2024. Não houve mistura de componentes nem fusão das fichas.

A CI recebeu assertions para proteger o componente e as regras dos criados da versão 2014 e para manter distinta a porta material da versão 2024.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Magnificent Mansion](https://www.dndbeyond.com/spells/2179-magnificent-mansion); [D&D Beyond — Basic Rules 2024, Mordenkainen's Magnificent Mansion](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [D&D Beyond — PHB 2014 Errata, Magnificent Mansion](https://www.dndbeyond.com/sources/dnd/sae/players-handbook-2014).

**Estado:** ficha 2014 corrigida no commit `9f444d3`; assertions CI no commit `80bda81`; build Android do head atualizado pendente.


## Revisão individual — Symbol / Símbolo 2014 e 2024 (11 de dezembro de 2026)

A revisão revelou que o resumo 2014 continha os oito efeitos, mas omitia regras que determinam como o glifo é encontrado e acionado. A ficha `5e-simbolo` agora explicita: o limite de 3 m de diâmetro; o rompimento e encerramento sem ativação se o objeto for movido mais de 3 m do local da conjuração; a detecção por Inteligência (Investigação) contra a CD de magia; exemplos de gatilhos para superfícies (tocar/pisar, remover cobertura, aproximar-se ou manipular o objeto) e objetos (abrir, aproximar-se, ver/ler); e a possibilidade de restringir o gatilho por circunstâncias, características físicas ou tipo de criatura, além de isentar criaturas que digam uma senha.

As oito opções da versão 2014 foram detalhadas com as salvaguardas e durações: Morte (10d10 necrótico); Discórdia (Constituição, 1 minuto); Medo (Sabedoria, 1 minuto e afastamento); Desespero (Carisma, 1 minuto); Loucura (Inteligência, 1 minuto); Dor (Constituição, 1 minuto); Sono (Sabedoria, 10 minutos); e Atordoamento (Sabedoria, 1 minuto). Ao ativar, o glifo preenche esfera de 18 m de raio com luz fraca por 10 minutos; a magia termina após esse período. A regra de alvo para a criatura presente na ativação, a que entra pela primeira vez no turno e a que termina o turno na esfera foi mantida, sem acrescentar a limitação por turno que a redação 2024 explicitou.

A ficha 2024 `55-simbolo` permanece separada: seu glifo é percebido por Sabedoria (Percepção), oferece somente Morte, Discórdia, Medo, Dor, Sono e Atordoamento, e usa os detalhes de gatilho e ativação da versão 2024. Desespero e Loucura continuam exclusivos da versão 2014; a mudança não os introduziu em 2024.

A CI protege o teste de Investigação, a quebra do glifo por deslocamento do objeto, as duas opções 2014 exclusivas e exemplos de gatilhos. Nenhum ID ou mapeamento de classe foi alterado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Symbol](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Symbol](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** mecânica 2014 corrigida no commit `c27b5cc`; assertions CI no commit `c8ce5bf`; CI Android do head atualizado pendente.


## Revisão individual — Project Image / Projetar Imagem 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-projetar-imagem` estava resumida demais e não separava corretamente as ações de controle e de alternância sensorial. O texto agora explicita que a imagem aparece em um local que o conjurador já tenha visto dentro de 500 milhas (aprox. 800 km), independentemente de obstáculos; pode ser movida até o dobro do deslocamento com uma ação, que também permite gesticular, falar e comportar-se; e imita perfeitamente os maneirismos do conjurador. A troca entre os sentidos da imagem e os próprios sentidos é feita com uma **Ação Bônus** no turno do conjurador. Enquanto usa os sentidos da cópia, o conjurador fica Cego e Surdo em relação ao próprio ambiente. A ficha também recebeu a regra de que interação física revela a ilusão e que uma criatura pode gastar sua ação para examiná-la, fazendo teste de Inteligência (Investigação) contra a CD de magia; em sucesso, percebe a ilusão, enxerga através dela e ouve os sons como ocos. A imagem é intangível e desaparece se sofrer qualquer dano, encerrando a magia.

A ficha 2024 `55-projetar-imagem` permaneceu separada: sua formulação usa Ação Mágica para controlar a cópia e a ação Estudar para examiná-la, conforme as regras de 2024. Não foram misturados os termos de ação das duas edições.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Project Image](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), texto da magia a partir da seção “Project Image”.

**Estado:** regra corrigida no commit `f0e30cd`; assertions CI no commit `8bc309c`; build Android deste head pendente.

## Conferência de cobertura por classe — 7º círculo 2014 (11 de dezembro de 2026)

As listas gerais do núcleo PHB 2014 foram cotejadas para as seis classes conjuradoras: **Bardo (9), Clérigo (8), Druida (5), Feiticeiro (8), Bruxo (4) e Mago (14)**. Essa contagem se refere às listas do núcleo, sem somar magias suplementares. Em separado, a errata da 5ª impressão de *Princes of the Apocalypse* acrescenta *Redemoinho* à lista de Feiticeiro, mantendo o registro XGE como Druida, Feiticeiro e Mago. Exemplos que poderiam provocar falsas correções foram verificados individualmente: *Etherealness* não está na lista de Druida; *Conjure Celestial* é exclusiva de Clérigo; *Symbol* não está na lista de Druida; *Reverse Gravity* está na lista de Druida, Feiticeiro e Mago; *Plane Shift* está em Clérigo, Druida, Feiticeiro, Bruxo e Mago; e *Finger of Death* está em Feiticeiro, Bruxo e Mago. Nenhuma atribuição do núcleo PHB precisou ser adicionada ou removida nesta comparação; as extensões de suplementos foram auditadas em suas seções próprias.

As listas têm sobreposição, então a soma das quantidades por classe não é a contagem de magias únicas. Esta é uma verificação de cobertura e classificação, não substitui o cotejo mecânico individual das fichas.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Spell Lists](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), listas de magias de 7º círculo nas seções das seis classes.


## Revisão comparativa — Etherealness / Eterealidade 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 estava incompleta: descrevia a entrada na Fronteira Etérea e a visão em tons de cinza, mas não registrava o encerramento voluntário com ação, a interação restrita a criaturas do Plano Etéreo, a impossibilidade de percepção/interação por criaturas de fora sem recurso especial, a passagem através de objetos e efeitos que não estejam no Etéreo, nem a regra completa de retorno. Foi criado um override comum às duas declarações legadas `5e-eterealidade` e `5e-forma-eterea`, preservando seus IDs e unificando a mecânica para que a deduplicação não selecione um resumo mais fraco.

A ficha agora declara que o conjurador pode encerrar a magia com uma ação; mover-se verticalmente custa o dobro do movimento; vê e ouve o plano de origem em tons de cinza até 18 m; só afeta e é afetado por criaturas que estejam no Plano Etéreo; criaturas de fora não o percebem nem interagem sem habilidade especial/magia; ignora objetos e efeitos que não estejam no Etéreo e atravessa os objetos do plano de origem. Quando a magia termina, retorna ao espaço correspondente; se estiver ocupado, é deslocado para o espaço desocupado mais próximo e sofre dano de força igual ao dobro da distância percorrida. Também foi mantida a regra de que não funciona se conjurada no Plano Etéreo ou em plano que não faça fronteira com ele.

A ficha 2024 `55-eterealidade` permanece independente. A redação 2024 não inclui o encerramento voluntário com ação; portanto, a alteração 2014 não foi aplicada a ela. A progressão de espaços superiores que permite até três criaturas voluntárias por nível acima do 7º já estava registrada nas duas edições e foi preservada.

A CI agora exige o override comum às duas variantes 2014, o encerramento voluntário, a regra de ignorar objetos/efeitos e o dano ao retornar em espaço ocupado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Etherealness](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Etherealness](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 no commit `52a975d`; assertions CI no commit `9b9078e`; build Android deste head pendente.

 
## Revisão mecânica — 7º círculo 2014, lote inicial (11 de dezembro de 2026)

- **Conjurar Celestial:** corrigido o tempo de conjuração para 1 minuto; incluída a progressão para Celestial de ND 5 ao usar espaço de 9º círculo; completados iniciativa, turnos próprios e comandos.
- **Bola de Fogo Retardada:** as duas declarações locais (`5e-bola-fogo-retardada` e `5e-bola-fogo-controlavel`) agora compartilham a regra de toque, teste de Destreza, arremesso, explosão ao atingir criatura/objeto e progressão de dano.

A auditoria das demais fichas 2014 continua separada das versões 2024.


## Conferência complementar — regras centrais de 7º círculo 2014

Conferidas as interações mais fáceis de truncar nas fichas de Eterealidade, Transição Planar, Rajada Prismática, Símbolo, Teletransporte, Isolamento, Simulacro e Palavra Divina. Não foi necessária alteração de regra nesse grupo; foram adicionadas assertions para preservar os efeitos e salvaguardas.


## Ajuste de listas de classe — suplementos XGE de 7º círculo

- **Coroa Estelar:** Feiticeiro, Bruxo e Mago.
- **Palavra de Poder: Dor:** Feiticeiro, Bruxo e Mago.
- **Templo dos Deuses:** Clérigo.
- **Redemoinho:** Druida e Mago.

Removidos os placeholders genéricos de classe das quatro fichas.


## Revisão mecânica — 7º círculo 2014, lote adicional (11 de dezembro de 2026)

- **Espada Arcana (*Mordenkainen's Sword*):** completado o ataque mágico corpo a corpo imediato quando a espada aparece; em cada turno, a Ação Bônus permite movê-la até 6 m e repetir o ataque. Dano de 3d10 de força.
- **Ressurreição (*Resurrection*):** corrigida a ficha para o texto 2014: retorno com todos os PV, cura de venenos e doenças normais, preservação de doenças mágicas e maldições, restauração de partes do corpo e penalidade inicial de –4 reduzida em 1 a cada Descanso Longo. Preservada também a provação adicional quando a criatura estava morta há um ano ou mais: até concluir um Descanso Longo, o conjurador não pode conjurar magias e tem Desvantagem em ataques, testes de habilidade e testes de resistência.
- **Cárcere de Energia (*Forcecage*):** conferida novamente; dimensões, empurrão de criaturas parcialmente contidas, teste de Carisma para teleporte/viagem planar, bloqueio do Plano Etéreo e imunidade a Dissipar Magia já estavam corretos.
- **Isolamento (*Sequester*):** conferido novamente; alvo voluntário, invisibilidade, proteção contra Adivinhação/vidência, animação suspensa sem envelhecimento, condição de término a até 1,6 km e encerramento por dano já estavam registrados.

Fontes: [D&D Beyond — Basic Rules 2014, Mordenkainen's Sword e Resurrection](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [SRD 5.1 — Forcecage e Sequester](https://media.dndbeyond.com/compendium-images/srd/5.1/SRD-OGL_V5.1.pdf).

Assertions específicas adicionadas ao workflow Android para o ataque inicial e recorrente da Espada Arcana, limites de Ressurreição e presença da provação adicional por tempo morto de um ano ou mais. A validação completa do novo head ainda está pendente.


## Revisão mecânica — 7º círculo 2014, continuação e suplementos XGE (11 de dezembro de 2026)

### Magias do núcleo 2014

- **Inverter a Gravidade (*Reverse Gravity*):** completado o texto mecânico: cilindro de 15 m de raio e 30 m de altura; objetos e criaturas não ancorados caem para cima; salvaguarda de Destreza permite agarrar objeto fixo; colisão com teto/obstáculo sólido; criaturas e objetos que chegam ao topo sem colisão ficam pairando; ao fim, caem para baixo.
- **Tempestade de Fogo (*Fire Storm*):** conferida; até dez cubos de 3 m conectados por faces, 7d10 de fogo, metade em sucesso, dano a objetos e ignição de objetos inflamáveis não vestidos/carregados; vida vegetal pode ser poupada.
- **Dedo da Morte (*Finger of Death*):** conferido; 7d8 + 30 necrótico, salvaguarda de Constituição para metade e Humanoide morto pela magia se ergue no início do próximo turno como Zumbi permanentemente sob comando verbal.
- **Regeneração (*Regenerate*):** conferida; 4d8 + 15 PV iniciais, 1 PV no início de cada turno durante 1 hora, partes decepadas restauradas após 2 minutos e recolocação instantânea se a parte for mantida junto ao coto.
- **Miragem Arcana (*Mirage Arcane*):** conferida; terreno de até 1 milha quadrada por 10 dias, forma geral do terreno preservada, estruturas podem ser alteradas/acrescentadas, criaturas não são disfarçadas ou criadas, elementos sensoriais podem alterar a mobilidade, peças ilusórias removidas desaparecem e Visão da Verdade revela o terreno real sem eliminar os demais elementos táteis da ilusão.

### Suplementos — Xanathar's Guide to Everything

- **Coroa Estelar (*Crown of Stars*):** sete orbes, ataque mágico à distância como Ação Bônus a até 36 m, 4d12 radiante, orbe gasto mesmo em erro, efeitos de iluminação conforme a quantidade restante e +2 orbes por nível do espaço acima do 7º.
- **Palavra de Poder: Dor (*Power Word Pain*):** só afeta alvo com até 100 PV e não afeta criatura imune a Enfeitiçado; deslocamento máximo de 3 m, Desvantagem em ataques/testes/salvaguardas exceto Constituição, teste de Constituição para conseguir conjurar e repetição no fim de cada turno.
- **Templo dos Deuses (*Temple of the Gods*):** templo em cubo desocupado de até 36 m por lado, duração de 24 horas, porta controlada pelas criaturas designadas, tipos de criatura repelidos por salvaguarda de Carisma, penalidade de 1d4 para ataques/testes/salvaguardas de criaturas afetadas no interior, proteção contra Adivinhação, bônus de cura por modificador de Sabedoria, bloqueio físico/etéreo, imunidade a Dissipar Magia e Campo Antimagia e destruição por Desintegrar.
- **Redemoinho (*Whirlwind*):** cilindro de 3 m de raio e 9 m de altura, movimento de até 9 m com ação, sucção de objetos Médios ou menores soltos, teste recorrente de Destreza por turno para dano 10d6 contundente, salvaguarda de Força para evitar Contido, elevação de 1,5 m por turno e teste de Força ou Destreza para escapar e ser arremessado a 3d6 × 3 m.

A única alteração de regra nesta rodada foi o override explícito de Inverter a Gravidade; as demais fichas já continham os efeitos cotejados e foram preservadas. O workflow Android agora protege os pontos críticos deste lote com assertions de regressão.

Fontes centrais: [D&D Beyond — Basic Rules 2014, Finger of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Fire Storm](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Reverse Gravity e Resurrection](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Regenerate](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Suplemento: Xanathar's Guide to Everything, cap. 3, pp. 166–171; índices e textos auxiliares de consulta: [Crown of Stars](https://dnd5e.wikidot.com/spell:crown-of-stars), [Power Word Pain](https://dnd5e.wikidot.com/spell:power-word-pain), [Temple of the Gods](https://dnd-portal.com/spells/temple-of-the-gods/) e [Whirlwind](https://www.dndbeyond.com/spells/2409-whirlwind).

**Estado:** override e assertions registrados; CI Android completa do novo head pendente. A auditoria total de 7º círculo 2014 permanece aberta até cobrir também os registros 2014 de outros suplementos que constam no catálogo.


## Revisão mecânica — 7º círculo 2014, suplementos TCE / EGW / FTD (11 de dezembro de 2026)

Foram revisadas as três magias suplementares restantes identificadas nesta rodada como conteúdo de regras 2014:

- **Sonho do Véu Azul (*Dream of the Blue Veil*, Tasha's Cauldron of Everything):** classes corrigidas para Bardo, Feiticeiro, Bruxo e Mago. Mantidos tempo de conjuração de 10 minutos, alcance de 6 m, duração de 6 horas, até oito criaturas voluntárias, componente de item mágico originário do mundo de destino ou criatura voluntária nascida nele, transporte físico e mental ao completar a duração, destino seguro a até 1,6 km da origem do item/nascimento e encerramento individual por dano (ou geral se o conjurador sofrer dano).
- **Vínculo Essencial (*Tether Essence*, Explorer's Guide to Wildemount):** acesso corrigido para Mago das tradições Cronurgia ou Graviturgia, sem atribuir a magia à lista geral de todas as classes. Confirmados alcance de 18 m, concentração até 1 hora, cordão de platina de 250 PO consumido, salvaguardas de Constituição com Desvantagem quando as criaturas estão a até 9 m, possibilidade de falha voluntária, efeito nulo se qualquer teste tiver sucesso, compartilhamento idêntico de dano e cura e encerramento para ambas se uma chegar a 0 PV ou a magia terminar para uma.
- **Transformação Dracônica (*Draconic Transformation*, Fizban's Treasury of Dragons):** classes corrigidas para Druida, Feiticeiro e Mago. Confirmados conjuração com Ação Bônus, Concentração até 1 minuto, estatueta de dragão de 500 PO, Visão às Cegas de 9 m, Voo de 18 m e sopro em cone de 18 m que causa 6d8 de força (metade com sucesso em Destreza), disponível na conjuração e como Ação Bônus nos turnos posteriores.

As três fichas já continham a maior parte das regras específicas; as alterações desta rodada corrigem sobretudo o acesso por classe e a apresentação do escopo de cada lista. Foram adicionadas assertions automatizadas para classes, alvos, condições de salvaguarda, encerramento e habilidades de Transformação Dracônica.

Referências: [D&D Beyond — Dream of the Blue Veil](https://www.dndbeyond.com/posts/916-spell-spotlight-dream-of-the-blue-veil); [D&D Beyond — Spell Spotlight: Dunamancy / Tether Essence](https://www.dndbeyond.com/posts/757-spell-spotlight-dunamancy); [D&D Beyond — Druid spells / Draconic Transformation](https://www.dndbeyond.com/spells/class/3-druid); [D&D Beyond — Sorcerer spells / Draconic Transformation](https://www.dndbeyond.com/spells/class/6-sorcerer); [D&D Beyond — suporte de Explorer's Guide to Wildemount e lista de magias das subclasses de Mago](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/59558-support-thread-explorers-guide-to-wildemount).

**Estado:** correções e assertions registradas; CI Android do head mais recente pendente. A auditoria total continua aberta até revisar os demais registros de círculo 7 e confirmar sua edição/fonte, sem incluir como 2014 conteúdo 2024/5.5e.


## Revisão mecânica — Criar Magen e reconciliação de suplementos 2014 (11 de dezembro de 2026)

- **Criar Magen (*Create Magen*, Icewind Dale: Rime of the Frostmaiden):** confirmado como magia de 7º círculo de Transmutação, conjuração de 1 hora, alcance Toque e lista de Mago. Componentes conferidos: frasco de mercúrio de 500 PO e boneco humano em tamanho real, ambos consumidos; haste de cristal intrincada de pelo menos 1.500 PO, não consumida. A ficha registra os três resultados possíveis (Demos, Galvan e Hypnos Magen), o comando irrestrito e a redução do máximo de PV do conjurador em valor igual ao ND do Magen, mínimo 1 PV, revertida apenas por Desejo.
- Os três blocos de estatísticas exibidos dentro da ficha foram comparados individualmente: **Demos Magen** (CA 16, 51 PV, ND 2, espada grande/besta leve); **Galvan Magen** (CA 14, 68 PV, ND 3, voo, imunidade a elétrico/veneno e Descarga Estática); **Hypnos Magen** (CA 12, 34 PV, ND 1, telepatia de 9 m, Chicote Psíquico e Sugestão CD 12). Os dados principais, características e ações já estavam corretos; nenhuma alteração do bloco foi necessária.
- O workflow foi ampliado com assertions para classe, componente, escolha de Magen, custo permanente de PV e campos/ações dos três blocos.

### Inventário da edição 2014 — 7º círculo

A reconciliação atual do catálogo identifica **28 magias distintas** no escopo 2014:
- 20 magias do núcleo PHB 2014 (25 IDs locais, incluindo cinco pares de IDs/aliases para variantes com o mesmo nome inglês).
- 4 magias de *Xanathar's Guide to Everything*.
- 1 de *Tasha's Cauldron of Everything* (Sonho do Véu Azul).
- 1 de *Explorer's Guide to Wildemount* (Vínculo Essencial).
- 1 de *Fizban's Treasury of Dragons* (Transformação Dracônica).
- 1 de *Icewind Dale: Rime of the Frostmaiden* (Criar Magen).

Registros novos de fontes 2025/2026 não foram contados como 2014: *Forgotten Realms: Heroes of Faerûn* e *Arcana Unleashed* aparecem identificados no catálogo como conteúdo 5.5e; *Void Star* (D&D Beyond Drops, junho de 2026) fica separado para reconciliação de edição/fonte própria. Não foram fundidos registros com regras de outra edição.

**Estado:** os 28 registros 2014 identificados foram individualmente cotejados e suas pendências/correções desta rodada estão documentadas. A auditoria do 7º círculo continua aberta para uma verificação final de cobertura, deduplicação, metadados e CI do último head; não declarar concluída enquanto essa reconciliação final não passar.


## Errata de classe — Redemoinho e conferência de Palavra de Poder: Dor (11 de dezembro de 2026)

- **Redemoinho (*Whirlwind*, XGE):** classe corrigida de Druida/Mago para **Druida, Feiticeiro e Mago**. A errata oficial da 5ª impressão de *Princes of the Apocalypse*, apêndice B, acrescenta explicitamente Redemoinho como magia de 7º círculo à lista de Feiticeiro. A regra mecânica do feitiço permanece inalterada.
- **Palavra de Poder: Dor (*Power Word Pain*, XGE):** confirmadas as listas gerais de Feiticeiro, Bruxo e Mago. A menção em listas de opções de subclasse/acesso especial não deve ser confundida com inclusão na lista geral de magias de Clérigo; não foi adicionada a classe Clérigo ao registro principal.
- Assertions CI adicionadas/ajustadas para exigir as três classes corretas de Redemoinho, conforme a errata, e conservar a separação da lista geral de Palavra de Poder: Dor.

Fonte oficial: [D&D Beyond — Princes of the Apocalypse, Sage Advice & Errata, Appendix B: Sorcerer Spells](https://www.dndbeyond.com/sources/dnd/sae/princes-of-the-apocalypse). Referência de classe para Palavra de Poder: Dor: [índice de magia XGE](https://dnd5e.wikidot.com/spell:power-word-pain) e [página do spell em Fandom, com Learned By](https://dnd-5e.fandom.com/wiki/Power_Word_Pain).

**Estado:** correção de classe registrada; CI Android no novo head pendente.


## Proteção de cobertura do inventário 2014 — 7º círculo

O workflow Android agora exige os **33 IDs locais/aliases** que representam as **28 magias distintas** auditadas: 25 IDs do núcleo PHB (incluindo aliases/variantes de nome) e oito registros suplementares (XGE, TCE, EGW, FTD e IDRotF). Cada ID precisa ter exatamente uma declaração de catálogo e nível 7. A checagem foi executada contra o conteúdo atual e encontrou os 33 IDs, sem ausências ou círculos incorretos.

A execução #1137 concluiu com sucesso, incluindo build Android, assinatura do APK, verificação da assinatura e pacote-fonte. A nova asserção de cobertura está na execução #1142; o head mais recente de documentação e tarefas está sendo revalidado na execução #1144. A auditoria continua aberta até a CI do head atual concluir.


## Detalhe de duração — Palavra de Poder: Dor 2014

*Power Word Pain* mantém **duração Instantânea**, conforme Xanathar's Guide to Everything, mesmo que o efeito de dor permaneça até o alvo obter sucesso numa salvaguarda de Constituição ao fim de um turno. A duração não deve ser alterada para “1 minuto”; o término por salvaguarda está descrito no efeito, não no campo de duração. A ficha já mantinha o campo correto; o workflow agora exige a duração Instantânea e reprova uma sobrescrita de duração no override mecânico.

Fonte de conferência: [texto de Power Word Pain, Xanathar's Guide to Everything](https://dnd5e.wikidot.com/spell:power-word-pain) e [reprodução da página 163](https://dnd-spells.com/spell/power-word-pain).


## Reconciliação final do inventário — 7º círculo 2014 (11 de dezembro de 2026)

A varredura do catálogo Kotlin foi repetida incluindo as duas formas de declaração usadas pelo projeto (`s(...)` e `sp(...)`), além dos overrides compartilhados. O inventário 2014 fecha em **28 magias distintas**:

**PHB 2014 — 20 magias**
- Espada Arcana; Conjurar Celestial; Bola de Fogo Retardada; Palavra Divina; Forma Etérea; Dedo da Morte; Tempestade de Fogo; Jaula de Força/Cárcere de Energia; Mansão Magnífica; Miragem Arcana.
- Transição Planar; Rajada Prismática; Regeneração; Projetar Imagem; Ressurreição; Isolamento; Simulacro; Símbolo; Teletransporte; Inverter a Gravidade.

**Suplementos 2014 — 8 magias**
- *Xanathar's Guide to Everything*: Coroa Estelar, Palavra de Poder: Dor, Templo dos Deuses e Redemoinho.
- *Tasha's Cauldron of Everything*: Sonho do Véu Azul.
- *Explorer's Guide to Wildemount*: Vínculo Essencial.
- *Fizban's Treasury of Dragons*: Transformação Dracônica.
- *Icewind Dale: Rime of the Frostmaiden*: Criar Magen.

As versões 5.5e/2024 e os registros identificados como conteúdo 2025/2026 foram excluídos desta contagem. As variantes locais e aliases permanecem preservados, sem fundir regras de edições diferentes.

**Cobertura automatizada:** os 33 IDs locais/aliases esperados foram verificados no catálogo, cada um com uma declaração e nível 7. A CI Android **#1150** (run `48799723975`), no commit `f87216eb5760a68cfc221d84e69dfacc640ed99a`, concluiu com sucesso: auditoria estática, build do APK assinado, verificação da assinatura, empacotamento e salvamento do APK e do projeto-fonte.

**Estado:** não foi encontrado registro 2014 adicional de 7º círculo fora do inventário acima nesta varredura. As 28 magias identificadas têm revisão mecânica individual registrada. A etapa continua aberta até a integração da branch/PR e a validação do estado integrado. Não houve teste de instalação em dispositivo físico.


## Conferência de versão publicada — Transformação Dracônica (FTD, 11 de dezembro de 2026)

A ficha já estava mecanicamente correta; a revisão não alterou seus valores. A comparação com a versão publicada em *Fizban's Treasury of Dragons* (p. 19) confirmou: conjuração com **1 ação bônus**, Concentração até 1 minuto, alcance Pessoal, estatueta de dragão de 500 PO, Visão às Cegas de 9 m, sopro em cone de 18 m com 6d8 de dano de força e deslocamento de voo de 18 m. A versão preliminar de Unearthed Arcana não deve ser usada no lugar do texto publicado.

Foram acrescentadas assertions no workflow para conferir o tempo de conjuração e os valores de classe, cone, dano, visão e voo dentro do override específico de FTD, evitando que uma ocorrência de texto em outra magia satisfaça o teste. Referências: *Fizban's Treasury of Dragons*, p. 19; [índice de magias do D&D Beyond](https://www.dndbeyond.com/spells).


## Revisão individual — Simulacrum / Simulacro 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-simulacro` descrevia a cópia com metade dos PV, sem equipamento, amigável e sob comando do conjurador, mas omitia explicitamente uma diferença importante de estatísticas: a duplicata é uma criatura do tipo **Constructo**. O override agora esclarece que ela é parcialmente real, formada de gelo ou neve, pode agir e ser afetada como criatura normal e usa todas as estatísticas do original, exceto tipo Constructo, metade do máximo de PV e ausência de equipamento. Também deixa explícito que ela atua no turno do conjurador em combate e obedece às ordens faladas. Permanecem as regras de que não aprende nem se torna mais poderosa, não aumenta de nível ou outras capacidades e não recupera espaços de magia gastos; pode ser reparada em laboratório alquímico por 100 PO de ervas e minerais raros por PV; derrete ao atingir 0 PV; e duplicatas anteriores são destruídas quando a magia é conjurada novamente.

A ficha 2024 `55-simulacro` permanece separada e mantém suas condições próprias: a criatura deve permanecer a até 3 m do conjurador durante a conjuração, a pilha de gelo/neve deve ter o mesmo tamanho e a recuperação de PV ocorre durante Descanso Longo, com proximidade ao conjurador. Nenhuma regra de 2024 foi aplicada à ficha 2014.

A CI exige o override 2014, o tipo Constructo e as exceções de estatísticas/turno de combate.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Simulacrum](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Simulacrum](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `07ea0d8`; assertions CI no commit `47405da`; build Android deste head pendente.


## Revisão individual — Conjure Celestial / Conjurar Celestial 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-conjurar-celestial` já continha o limite de ND 4, mas omitia as regras de turno e comando da criatura. O override agora explicita que o Celestial desaparece ao chegar a 0 PV ou quando a magia termina; é Amigável ao conjurador e seus companheiros; rola iniciativa e possui turnos próprios; obedece comandos verbais sem consumir ação do conjurador, desde que não contrariem seu alinhamento; e, sem comandos, defende-se de criaturas hostis, mas não realiza outras ações. As estatísticas são fornecidas pelo Mestre. Com um espaço de 9º círculo, o limite aumenta para ND 5 ou inferior.

A entrada 2024 permanece separada, com o bloco de estatísticas e gatilhos próprios da versão atual. Não foram transferidos o limite de ND nem os comandos da regra 2014 para a versão 2024.

A CI agora exige o override 2014, o limite de alinhamento para comandos e o aumento para ND 5 com espaço de 9º círculo.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Conjure Celestial](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), seção da magia de 7º círculo; [D&D Beyond — Basic Rules 2024, Conjure Celestial](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `fb39bc0`; assertions CI no commit `4dd1d4c`; build Android deste head pendente.


## Revisão individual — Mirage Arcane / Miragem Arcana 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 já registrava que o formato geral do terreno é preservado, que estruturas podem ser alteradas ou acrescentadas, que criaturas não são criadas/disfarçadas/ocultadas e que a ilusão tátil pode modificar Terreno Difícil. A revisão acrescentou dois esclarecimentos da regra oficial: qualquer parte do terreno ilusório removida da área da magia desaparece imediatamente; e, embora uma criatura com Visão da Verdade perceba o terreno verdadeiro, os demais elementos sensoriais da ilusão permanecem e ainda podem ser tocados e sofrer interação física.

A entrada `5e-miragem-arcana` recebeu override próprio. A ficha `55-miragem-arcana` de 2024 permanece independente, sem importar automaticamente a redação histórica nem alterar a área ou seus metadados.

A CI passou a exigir o override 2014, o desaparecimento imediato de partes removidas e a permanência da interação física com os elementos ilusórios restantes.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** código 2014 no commit `3aaf8e0`; assertions CI no commit `881fa3e`; CI Android deste head pendente.


## Revisão individual — Resurrection / Ressurreição 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 continha a cura de doenças normais e a neutralização de venenos, mas não registrava a ressalva da fonte: a magia **não remove doenças mágicas, maldições ou efeitos semelhantes**. Se esses efeitos não forem removidos antes da conjuração, continuam afetando a criatura quando ela retorna à vida. Foi adicionado um override ao ID `5e-ressurreicao` para explicitar essa consequência, preservando o requisito de alma livre e disposta, retorno com PV completos, restauração de feridas e partes do corpo, penalidade –4 em ataques/salvaguardas/testes com redução de 1 por Descanso Longo e desgaste do conjurador quando o alvo está morto há um ano ou mais.

A entrada `55-ressurreicao` de 2024 permanece separada e não recebeu a condição 2014 de alma livre e disposta. Nenhum ID ou classe foi alterado.

A CI agora exige que o override de 2014 permaneça e que a persistência de doenças mágicas/maldições seja explicitada.

Fonte oficial: [Wizards of the Coast — Player's Basic Rules 2014, Resurrection, p. 100](https://media.wizards.com/2014/downloads/dnd/PlayerDnDBasicRules_v0.2.pdf); [D&D Beyond — Basic Rules 2024, Resurrection](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** override 2014 no commit `3abca7c`; assertion CI no commit `66b61b1`; execução Android do head atualizado pendente.


## Correção de conversão — dano de retorno de Etherealness 2014 (11 de dezembro de 2026)

Uma revisão da unidade de medida identificou um erro no override recém-criado para `5e-eterealidade` e `5e-forma-eterea`. A regra oficial não causa dano igual a duas vezes o número de metros deslocados; ela causa dano de força igual ao dobro do número de **pés** deslocados. A redação foi corrigida para preservar a unidade original e informar a equivalência aproximada: **6,56 pontos de dano por metro**. Exemplo: deslocamento de 10 pés causa 20 pontos de dano de força, e não 6 pontos por 3 metros.

A regra de deslocamento para o espaço desocupado mais próximo, o retorno ao plano de origem e os demais detalhes 2014 permanecem iguais. A versão 2024 continua independente.

A assertion CI foi alterada para exigir a referência aos pés e a equivalência métrica correta, impedindo a regressão para o cálculo de duas vezes os metros.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Etherealness](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); a mesma redação consta no SRD 5.1.

**Estado:** correção no commit `3e72bff`; assertion CI no commit `35980f8`; novo build Android pendente.


## Revisão comparativa — Teleport / Teleporte 2024 (11 de dezembro de 2026)

A ficha `55-teletransporte` já possuía um override mecânico completo: tabela de familiaridade (círculo permanente, objeto vinculado, muito familiar, visto casualmente, visto uma vez/descrição e destino falso), intervalos de 1d100, contratempo com 3d10 de dano de força e repetição da rolagem, área semelhante, fora do alvo a 2d12 milhas com direção por d8 e chegada no alvo. Esses detalhes foram conferidos com as Basic Rules 2024 e não foram duplicados.

A revisão encontrou uma imprecisão de tradução na restrição do objeto-alvo. O texto dizia que ele não poderia estar “vestido ou carregado” por criatura não voluntária. A regra oficial diz que o objeto não pode estar **segurado ou carregado** por criatura não voluntária. A expressão foi corrigida no override 2024, mantendo o limite de objeto Grande ou menor e sem alterar o alcance ou as classes. A entrada 2014 não foi modificada.

A CI passou a exigir a formulação correta e falhar se a frase antiga reaparecer.

Fonte: [D&D Beyond — Basic Rules 2024, Teleport](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** texto corrigido no commit `cc6c59c`; assertion CI no commit `0b8c6f3`; build do head atualizado pendente.


## Inventário atualizado do 7º círculo 5.5e — 11 de dezembro de 2026

A lista atual da biblioteca possui **37 magias distintas** de 7º círculo 5.5e. A contagem anterior de 35 correspondia a 38 declarações estáticas `55-`/`supp-` menos três pares duplicados por aliases. Depois foram considerados também `supp-wow-laywaste` (Devastação, do crossover *D&D: World of Warcraft Gameplay Expansion*, não padrão de D&D) e `55-palavra-de-poder-fortificar` (entrada dinâmica do *Player's Handbook* 2024), acrescentando duas magias. A segunda declaração de `55-inverter-gravidade` é consolidada com o mesmo ID/identidade e não é contada novamente.

Os aliases que reduzem três declarações estáticas são: Bola de Fogo Adiável/Retardada; Dedo da Morte; Gaiola/Jaula de Força. As edições 2014 não estão incluídas na contagem 5.5e.

### Conferência de fichas suplementares já completas

A reabertura da função `withCompletedSupplementMechanics` confirmou que Sonho do Véu Azul (TCE), Vínculo Essencial (EGW), Transformação Dracônica (FTD) e Criar Magen (IDRotF) já possuem overrides mecânicos individualizados, componentes específicos e, no caso de Criar Magen, os três blocos de estatísticas. Não foram adicionados overrides redundantes nem alterados esses registros nesta rodada. As fichas de Coroa Estelar, Palavra de Poder: Dor (XGE), Templo dos Deuses e Redemoinho também já possuem overrides completos.


## Auditoria individual — 9º círculo D&D 5e 2014 e suplementos (11 de dezembro de 2026)

### PHB 2014 — 15 magias distintas

A revisão preserva os quinze registros do *Player's Handbook* (2014) e mantém o alias `5e-enxame-meteoros` consolidado com `5e-chuva-meteoros`, sem criar uma segunda magia.

- **Projeção Astral:** componentes por criatura, corpos em animação suspensa, cordão prateado, retorno ao corpo, interrupção e efeitos separados entre forma astral e corpo.
- **Sexto Sentido:** alvo voluntário, Vantagem em ataques/testes/salvaguardas, não pode ser Surpreendido, ataques contra o alvo com Desvantagem e encerramento ao recastar.
- **Portal:** orientação de frente/verso, destino planar, restrição por autoridade planar e chamada de criatura pelo nome, sem aceitar título, descrição ou apelido.
- **Aprisionamento:** lista de classes Bruxo/Mago; componente especial de 500 PO por Dado de Vida; teste de Sabedoria, imunidade após sucesso contra o mesmo conjurador, cinco modalidades, condição de libertação razoável e provável, baseada em ações ou qualidades observáveis e limite de Dissipar Magia no 9º círculo.
- **Cura Completa em Massa:** escola corrigida para Evocação; até 700 PV, cura doenças e remove Cego/Surdo, sem efeito em Mortos-vivos e Constructos.
- **Chuva de Meteoros:** quatro esferas de 12 m, dano separado de fogo e contundente e regra de não acumular dano em sobreposição.
- **Palavra de Poder: Matar:** morte instantânea no limite de 100 PV; acima disso, nenhum efeito.
- **Muralha Prismática:** sete camadas, salvaguardas e danos de cada cor, requisitos de destruição em ordem, iluminação, cegueira de aproximação, interação com Campo Antimagia e Dissipar Magia.
- **Alterar Forma:** diadema de jade colocado na cabeça antes da conjuração; forma de exemplar comum com ND máximo igual ao nível, restrição de tipo, substituição de estatísticas, proficiências, PV da forma e equipamento.
- **Tempestade da Vingança:** sequência por rodada, área da nuvem, chuva ácida, seis raios, granizo, frio, obscurecimento e efeitos do vento.
- **Parar o Tempo:** turnos consecutivos e condições exatas de término, incluindo o limite de 305 m.
- **Polimorfia Verdadeira:** opções criatura/criatura, objeto/criatura e criatura/objeto, salvaguarda, limites de ND/tamanho, PV, equipamento e permanência após Concentração integral.
- **Ressurreição Verdadeira:** água benta e diamantes consumidos, limite de 200 anos, alma livre/disposta, cura de doenças/venenos/maldições e criação de novo corpo.
- **Encarnação Fantasmagórica:** teste de Sabedoria inicial, condição Amedrontado e repetição no **fim** de cada turno; os 4d10 psíquicos ocorrem apenas quando o teste repetido falha.
- **Desejo:** origem 2014 explicitada, sem importar as opções adicionais próprias da ficha 2024.

### Suplementos 2014 — cotejo por livro

| Livro | Magia | Conferência individual |
|---|---|---|
| *Xanathar's Guide to Everything* (2017), p. 160 | Invulnerabilidade | Mago; adamantina de 500 PO consumida; Imunidade a todo dano; Concentração até 10 minutos. |
| *Xanathar's Guide to Everything* (2017), p. 160 | Metamorfose em Massa | Até dez alvos, CD de Sabedoria, restrição de metamorfos, Besta escolhida, limite de ND/nível, PV preservados, PV temporários exclusivos e equipamento fundido. |
| *Xanathar's Guide to Everything* (2017), p. 163 | Grito Psíquico | Até dez alvos, imunidade de Inteligência 2 ou inferior, 14d6 psíquico, Atordoado, salvaguarda repetida e explosão da cabeça se o dano matar um alvo que a possua. |
| *Tasha's Cauldron of Everything* (2020), p. 106 | Lâmina do Desastre | Fenda planar, dois ataques por ativação, crítico 18–20, 4d12/12d12 força, movimento de 9 m como Ação Bônus e passagem inofensiva por barreiras. |
| *Explorer's Guide to Wildemount* (2020), p. 189 | Vazio Voraz | Esfera de 6 m, terreno difícil até 30 m, atração de objetos/criaturas, 5d10 força, Contido, pairar e aniquilação a 0 PV. |
| *Explorer's Guide to Wildemount* (2020), p. 189–190 | Devastação Temporal | Ampulheta de 5.000 PO consumida, salvaguarda de Constituição, 10d12 necrótico e envelhecimento até 30 dias de vida restante, com as condições de encerramento específicas. |

### Separação do catálogo

A deduplicação agora usa três escopos: `5e-` para a edição 2014, `55-` para a edição 2024 e o texto da origem para cada registro `supp-`. Aliases dentro da mesma edição continuam podendo ser consolidados; uma magia homônima de outro livro ou outra edição deixa de ser eliminada como duplicata. Os pares de variantes explicitamente independentes continuam protegidos pelo conjunto `independentSpellVariantIds`.

**Estado desta rodada:** regras incorporadas à branch de trabalho; CI Android ainda pendente. O restante do inventário suplementar e das variantes históricas continua aberto.

Fontes de cotejo: [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); *Xanathar's Guide to Everything*, pp. 160 e 163; *Tasha's Cauldron of Everything*, p. 106; *Explorer's Guide to Wildemount*, pp. 189–190.


## Suplementos 5.5e de 9º círculo — revisão individual e separação por livro

As fichas abaixo são de suplementos 5.5e lançados depois do PHB 2024; não são variantes 2014. Mantêm IDs e origens próprias, inclusive quando repetem uma magia de um livro anterior.

### *Arcana Unleashed* (2026) — cinco entradas

| Magia | Regras cotejadas |
|---|---|
| **Detonar** | Feiticeiro/Bruxo/Mago; semente explosiva dentro do alvo; 10d10 fogo com teste de Constituição; emanação de 18 m depois, com teste de Destreza e Desvantagem se o alvo cair a 0 PV pela primeira parte; dano aos objetos não mágicos e ignição dos inflamáveis. |
| **Visão do Passado** | Mago; conjuração de 10 minutos; ampulheta de 500 PO consumida; Concentração até 1 hora; visões dos últimos dez anos a aproximadamente um dia por segundo, com controle de velocidade, pausa, retrocesso e avanço. |
| **Invulnerabilidade** | Mago; fragmento de adamantina de 500 PO consumido; Concentração até 10 minutos; Imunidade a todo dano. Mantida como registro independente da edição de *Xanathar's Guide to Everything* (2017). |
| **Visão das Eras Passageiras** | Bardo/Feiticeiro/Bruxo/Mago; teste de Inteligência; 10d12 psíquico e Paralisado em falha; testes repetidos no fim de cada turno, Exaustão em falha e libertação por aliado adjacente usando ação. |
| **Lamento da Banshee** | Feiticeiro/Bruxo/Mago; até dez alvos audíveis; morte automática com 50 PV ou menos; acima desse limite, 12d10 psíquico e Surdo por 1 hora em falha de Constituição; metade do dano sem Surdez em sucesso. |

### *Forgotten Realms: Heroes of Faerûn* (2025) — uma entrada

**Lâmina do Desastre:** registro separado da ficha TCE 2020. A versão FRHOF usa 10d6 de dano de força por acerto, dois ataques mágicos corpo a corpo por ativação, crítico com 18–20 e deslocamento da fenda de até 18 m como Ação Bônus nos turnos seguintes. A ficha TCE permanece com sua própria origem e expressão de dano (4d12 por acerto).

### Controle de edição e origem

*Arcana Unleashed* é catalogado como 5.5e; *Forgotten Realms: Heroes of Faerûn* também pertence à linha de suplementos 2024/5.5e. Nenhuma dessas seis entradas é contabilizada no inventário de 2014. A deduplicação por origem impede que *Invulnerabilidade* AU seja absorvida por XGE e que *Lâmina do Desastre* FRHOF seja absorvida por TCE.

Fontes de cotejo: [D&D Beyond — Arcana Unleashed](https://www.dndbeyond.com/sources/dnd/au); [D&D Beyond — artigo com os feitiços de alto círculo de Arcana Unleashed](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from); [D&D Beyond — Forgotten Realms: Heroes of Faerûn](https://www.dndbeyond.com/sources/dnd/frhof).


## Suplementos 5.5e — 7º e 8º círculos, cotejo individual por origem (11 de dezembro de 2026)

### *Arcana Unleashed* (2026), 7º círculo

| Magia | Conferência individual |
|---|---|
| **Aura de Evasão** | Emanação de 9 m, Vantagem em salvaguardas de Destreza, dano reduzido em sucesso/fracasso em efeitos que permitem metade, Incapacitado não recebe benefícios. |
| **Percepção Fraturada** | Uma criatura, salvaguarda de Inteligência, 12d10 psíquico, Desvantagem em testes de D20, Concentração, repetição no fim de cada turno com Desvantagem. |
| **Palavra de Poder: Dor** | 6d8 de força; alvos com até 100 PV ficam Enfeitiçados, deslocamento máximo 3 m, Desvantagem em testes de D20 (exceto Constituição), risco de desperdiçar magia/ação sem gastar espaço e salvaguardas repetidas. Registro AU separado da versão XGE. |
| **Recompor o Destino** | Reação quando criatura visível falha em teste de D20; rolagem repetida com Vantagem, obrigatória; sucesso concede 6d10 PV temporários. |
| **Fixar** | Salvaguarda de Carisma; Enfeitiçado e Incapacitado; deslocamento forçado em sua direção sem evitar Ataques de Oportunidade; 4d8 psíquico ao terminar adjacente; teste repetido antes de entrar em terreno perigoso e escolha de novo alvo com ação Mágica. |

### *Arcana Unleashed* (2026), 8º círculo

| Magia | Conferência individual |
|---|---|
| **Espelhos Fascinantes** | Até três alvos, Inteligência, 7d6 psíquico, Atordoado e deslocamento reduzido à metade em falha; metade do dano em sucesso; teste repetido no fim do turno. |
| **Dragão Ilusório** | Dragão tangível Enorme, imune a dano/condições, salvaguardas automáticas e ataques erram; Medo e largar itens; sopro de 18 m, 6d6 em tipo escolhido, salvaguarda de Inteligência; ação Estudar para discernir. Mantido em registro independente do Dragão Ilusório XGE 2014, cujo sopro usa 7d6. |
| **Corpo de Ferro** | Alvo voluntário, pó de diamante de 250 PO consumido, Concentração até 1 hora; Exaustão não aumenta, Resistência a concussão/perfurante/cortante/fogo e Imunidade a veneno/Petrificado/Envenenado/Paralisado. |
| **Anel Relampejante** | Ação Bônus, Emanação de 3 m, gatilhos ao entrar/ser atravessada/terminar turno; 3d6 elétrico + 3d6 trovejante, Surdo, salvaguarda de Constituição; ação Mágica emite Linha de 18 m por 1,5 m com 6d6 elétrico e salvaguarda de Destreza. |
| **Momento de Presciência** | Reação quando falha em teste de D20 ou é atingido por ataque; troca o resultado do dado para 20 ou o ataque para 1, aplicando modificadores separadamente. |

### *Forgotten Realms: Heroes of Faerûn* (2025)

- **Sinostodweômero de Simbul (7º):** toque, 1 hora; cada magia conjurada pelo alvo usando espaço permite gastar Dados de Vida até o círculo do espaço e recuperar o total rolado + modificador de conjuração do conjurador desta magia.
- **Estrela Sagrada de Mystra (8º):** mote luminoso, ataque mágico à distância de 4d10 + modificador, dano de força/radiante; Cobertura de Três Quartos; pode refletir magia de 7º círculo ou inferior que tenha apenas você como alvo e não crie área, usando sua reação.

### *D&D Beyond Drops* (junho de 2026)

- **Estrela do Vazio (7º):** ataque mágico à distância, 6d12 necrótico em acerto; hit ou miss, 3d12 necrótico ao fim do próximo turno do alvo e cura ao conjurador pelo dano retardado; ambos aumentam 1d12 por círculo acima do 7º.

### Separação e cobertura pendente

Os treze registros são mantidos por origem: AU 2026, FRHOF 2025 e D&D Beyond Drops junho de 2026. Eles não entram na contagem 2014. A lista antiga de XGE/TCE/EGW e as versões 2014 de magias de mesmo nome continuam intactas. Restam cotejos de outros suplementos e variantes, e a CI do head ampliado ainda precisa validar extração, build, assinatura e empacotamento.

Fontes de cotejo: D&D Beyond, *Arcana Unleashed* e artigo oficial de magias de alto círculo; *Forgotten Realms: Heroes of Faerûn*; *D&D Beyond Drops* de junho de 2026. Para os blocos de regras individuais, consultar as páginas de referência listadas no diff e as transcrições resumidas das mecânicas.


## Reimpressão separada — *Elemental Evil Player's Companion* e *Xanathar's Guide to Everything*

**Definhamento Horrendo de Abi-Dalzim** aparece em *Elemental Evil Player's Companion* (EEPC, 2015) e foi reimpresso em *Xanathar's Guide to Everything* (XGE, 2017). A biblioteca agora mantém duas fichas independentes: `supp-eepc-abidalzimshorridwilting` e `supp-xge-abidalzimshorridwilting`. Ambas preservam o texto mecânico (cubo de 9 m, salvaguarda de Constituição, 12d8 necrótico, imunidade de Constructos/Mortos-vivos e Desvantagem para plantas/elementais da água), mas exibem o livro correto. A chave de deduplicação usa a origem, portanto não funde as reimpressões.

### XGE — magias de 8º círculo cotejadas

- **Definhamento Horrendo de Abi-Dalzim:** 1 ação, 45 m, V/S/M (pedaço de esponja), cubo de 9 m; Con, 12d8 necrótico, metade em sucesso. Construtos e mortos-vivos não são afetados; plantas e elementais da água rolam com Desvantagem; plantas não mágicas comuns definham e morrem.
- **Dragão Ilusório:** Mago; 1 ação, 36 m, S, Concentração até 1 minuto. Dragão sombrio Enorme, medo em salvaguarda de Sabedoria, movimento de 18 m como Ação Bônus, sopro em cone de 18 m (7d6 do tipo escolhido, salvaguarda de Inteligência), resistência completa à interação física, investigação para discernir a ilusão.
- **Escuridão Enlouquecedora:** Bruxo/Mago; 1 ação, 45 m, V/M (gota de piche misturada com gota de mercúrio), Concentração até 10 minutos; esfera de escuridão de 18 m de raio que contorna esquinas, não atravessada por Visão no Escuro nem iluminada por luz não mágica ou magias até 8º; criaturas que começam o turno na área fazem teste de Sabedoria, 8d8 psíquico ou metade.
- **Fortaleza Imponente:** Mago; 1 minuto, 1,6 km; V/S/M (diamante de 500 PO consumido), duração instantânea com estrutura de 7 dias; fortaleza de pedra em área quadrada de 36,6 m, quatro torres, muralhas, até quatro portas, torre de menagem de três andares, servos invisíveis, mobiliário/alimentos que viram pó ao sair; CA 15 e 30 PV por 2,5 cm para seções de pedra; permanência após conjurar no mesmo local semanalmente por um ano.

Fontes consultadas: *Xanathar's Guide to Everything*, pp. 157 e 160–162; *Elemental Evil Player's Companion*, p. 15; D&D Beyond, fichas legadas de Abi-Dalzim, Dragão Ilusório e Escuridão Enlouquecedora.


## D&D Beyond Drops — 14 fichas com revisão individual por publicação (2026)

A varredura do catálogo encontrou 14 magias de Drops sem override individual. Todas receberam ficha própria em `withReviewed2025And2026SupplementMechanics`, mantendo a data da publicação e o conteúdo disponível em cada fonte.

| Publicação | Magias cotejadas |
|---|---|
| Maio de 2026 | Buzzing Bee, Insidious Rhythm, Leomund's Lamentable Belaborment e Sticks to Snakes |
| Junho de 2026 | Searing Orb e Tortoise Shell |
| Setembro de 2026 | Feign Interest, Quick Clothier, Conjure Tools e Pinky Swear |
| Dezembro de 2026 | Bolster from Death, Chilling Fog e Conjure Vermin |
| Maio + errata de agosto de 2026 | Astral Flood |

### Pontos específicos registrados

- **Buzzing Bee:** abelha espectral a até 0,9 m do alvo; Desvantagem em Percepção, Furtividade e salvaguardas de Constituição para manter Concentração; impede benefício da condição Invisível.
- **Insidious Rhythm:** salvaguarda de Sabedoria, Desvantagem em testes de Inteligência e salvaguardas de Constituição para manter Concentração, com repetição ao final de cada turno e alvo adicional por espaço acima do 1º.
- **Leomund's Lamentable Belaborment:** esfera de 3 m de raio; salvaguarda de Inteligência; Enfeitiçado, deslocamento 0, Cego/Surdo em relação a outras criaturas e discussão compulsiva; criaturas sem idioma compartilhado ou Inteligência abaixo de 3 passam automaticamente.
- **Sticks to Snakes:** até quatro objetos, salvaguarda opcional de Carisma para quem segura o objeto, cobras aliadas, comando por Ação Bônus e retorno ao objeto quando chegam a 0 PV.
- **Searing Orb:** ataque mágico à distância, 3d4 radiante em acerto, explosão mesmo em erro e teste de Constituição para Cego; dano aumenta 1d4 por espaço acima do 2º.
- **Tortoise Shell:** +3 CA enquanto o alvo permanece no lugar; após mover-se por deslocamento, ação, Ação Bônus ou Reação, bônus cai para +1 até o início do próximo turno. Ficha ajustada à errata de agosto.
- **Astral Flood:** cone de 9 m, escolha entre frio e radiante, 4d10 (e +1d10 por espaço); efeito secundário só em falha na salvaguarda de Destreza. O efeito Cego não ganha restrição extra de distância. Bruxo permanece na lista de classes após errata.
- **Bolster from Death:** cadáver recente (até 1 minuto), 15 PV temporários, +4,5 m deslocamento, Vantagem em salvaguardas de Força/Destreza/Constituição e +2d6 necrótico uma vez por rodada; a magia termina quando perde os PV temporários.
- **Chilling Fog:** Emanação de 6 m que acompanha o conjurador; criaturas escolhidas enxergam normalmente, demais veem a área como fortemente obscurecida; todas recebem Resistência a fogo; +3 m por espaço acima do 3º.
- **Conjure Vermin:** enxame Grande, Meia Cobertura a até 1,5 m, movimento até 4,5 m, salvaguarda de Destreza, 3d10 perfurante e Envenenado em falha, uma vez por turno por criatura; +1d10 por espaço acima do 4º.
- **Feign Interest, Quick Clothier, Conjure Tools e Pinky Swear:** limites de uso, duração, itens afetados e gatilhos foram transcritos individualmente, sem herdar texto de outra magia de nome semelhante.

### Pendência de origem EEPC/XGE

Além da correção de Abi-Dalzim, a auditoria identificou 32 casos em que fichas com ID `supp-xge-` ainda recebem a origem EEPC na função de enriquecimento. Eles não serão corrigidos em lote por suposição: cada reimpressão precisa ser cotejada com os dois livros, e só então receber IDs separados quando os registros realmente existirem em ambas as fontes.

Fontes de cotejo: páginas oficiais D&D Beyond Drops publicadas em maio, junho, setembro e dezembro de 2026; atualização oficial de agosto de 2026 para Astral Flood e Tortoise Shell.


### Errata e componentes materiais conferidos

- **Searing Orb:** material correto é limalhas metálicas e uma pitada de fósforo, não enxofre.
- **Bolster from Death:** componente material de duas peças de prata, consumidas.
- **Conjure Vermin:** gatilho de salvaguarda é quando uma criatura que você vê entra no espaço do enxame ou começa seu turno a até 1,5 m; cada criatura só é afetada uma vez por turno.


## Separação estrutural das 43 reimpressões EEPC/XGE

*Elemental Evil Player's Companion* publicou 43 magias elementais que foram posteriormente reimpressas em *Xanathar's Guide to Everything*. A biblioteca agora gera uma ficha por publicação para cada magia: `supp-eepc-<slug>` e `supp-xge-<slug>`. Os IDs XGE permanecem associados a *Xanathar's Guide to Everything (XGE)*; os registros paralelos usam *Elemental Evil Player's Companion (EEPC)*. Abi-Dalzim mantém a declaração EEPC explícita já existente, em vez de criar uma terceira ficha.

**Limite importante:** a geração dos pares resolve a separação bibliográfica e impede que uma origem sobrescreva a outra; ela não declara que os textos das duas publicações são mecanicamente idênticos. A comparação individual dos 43 pares, incluindo diferenças de errata, componentes, classe e texto de regra, continua aberta e deve ocorrer por lotes.

Fontes: [Elemental Evil Player's Companion — capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf#page=12); [D&D Beyond — Xanathar's Guide to Everything, capítulo 3: Spells](https://www.dndbeyond.com/sources/dnd/xgte); [referência cruzada das 43 magias EEPC reimpressas em XGE](https://rpg.stackexchange.com/questions/137791/which-spells-are-hidden-in-adventures-and-other-sources/137794).


## Cotejo individual EEPC/XGE — lote 1 (5 de 43)

**Escopo:** cinco primeiras entradas alfabéticas do conjunto de reimpressões. A comparação distingue a primeira impressão EEPC (2015), a versão publicada em XGE (2017) e a atualização/errata posterior do EEPC (novembro de 2017). Não se fundem IDs nem livros.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-abidalzimshorridwilting` | `supp-xge-abidalzimshorridwilting` | **Diferença confirmada entre a primeira impressão EEPC e XGE:** 10d8 necrótico no PDF EEPC de 2015; 12d8 na versão XGE. O EEPC foi posteriormente atualizado para incorporar as revisões publicadas em XGE; a ficha EEPC da biblioteca deve representar a versão corrigida do próprio EEPC, mantendo a diferença histórica documentada. |
| `supp-eepc-absorbelements` | `supp-xge-absorbelements` | **Sem diferença mecânica identificada no cotejo textual disponível:** reação ao receber dano ácido, frio, fogo, elétrico ou trovejante; Resistência até o início do próximo turno; primeiro acerto corpo a corpo no turno seguinte causa 1d6 adicional; +1d6 por círculo acima do 1º. |
| `supp-eepc-aganazzarsscorcher` | `supp-xge-aganazzarsscorcher` | **Sem diferença mecânica identificada:** linha de 9 m × 1,5 m, teste de Destreza, 3d8 fogo e +1d8 por círculo acima do 2º. Componente material: escama de dragão vermelho. |
| `supp-eepc-beastbond` | `supp-xge-beastbond` | **Sem diferença mecânica identificada:** vínculo com besta amigável ou enfeitiçada; falha se Inteligência 4 ou superior; vínculo ativo com linha de visão; comunicação telepática simples e Vantagem da besta contra criaturas a até 1,5 m do conjurador que ele possa ver. |
| `supp-eepc-bonesoftheearth` | `supp-xge-bonesoftheearth` | **Sem diferença mecânica identificada:** até seis pilares, 1,5 m de diâmetro e até 9 m de altura; CA 5 e 30 PV; escombros em raio de 3 m; teste de Destreza para ser erguido; 6d6 contundente e Contido se o pilar for bloqueado; escape por teste de Força ou Destreza; +2 pilares por círculo acima do 6º. |

### Correções de registro e cautelas deste lote

- Os dez registros correspondentes (cinco IDs EEPC e cinco IDs XGE) permanecem separados por livro; nenhum ID foi renomeado ou eliminado.
- A diferença de Abi-Dalzim não deve ser apagada: a ficha EEPC atualizada e a primeira impressão de 2015 são estados editoriais distintos. A ficha do catálogo EEPC deve refletir a atualização oficial de 2017, enquanto o histórico registra o valor original de 10d8.
- Para os outros quatro pares, “sem diferença mecânica identificada” não significa identidade tipográfica absoluta. A comparação de listas de classe, grafia, pontuação e erratas permanece vinculada à revisão de cada par.
- A evidência consultada confirma que XGE refinou magias originalmente publicadas no EEPC e que o EEPC recebeu atualização para refletir essas mudanças. A cópia de 2015 não deve ser tratada como a versão corrigida de 2017.

**Progresso do cotejo individual:** 5/43 pares examinados neste lote; 38 pares restantes. Este lote não conclui a auditoria geral dos suplementos.

Fontes do lote: [EEPC, primeira impressão, capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf#page=15); [EEPC, PDF oficial hospedado pela Wizards](https://media.wizards.com/2016/downloads/DND/EE-Players-Companion.pdf); [XGE, texto das magias reimpressas](https://dungeon.pisaucer.com/books/expansion/Xanathars%20Guide%20To%20Everything.pdf#page=151); [referência à atualização de novembro de 2017 do EEPC](https://www.dndbeyond.com/forums/dungeons-dragons-discussion/d-d-organized-play/20201-interaction-between-elemental-evil-spells).


## Cotejo individual EEPC/XGE — lote 2 (10 de 43)

**Escopo:** os cinco pares seguintes em ordem alfabética. Foram comparadas a primeira impressão de *Elemental Evil Player's Companion* (EEPC, março de 2015), a versão de *Xanathar's Guide to Everything* (XGE, 2017) e a cópia de EEPC identificada como atualizada em novembro de 2017. A cópia atualizada consultada é um espelho de terceiros; por isso, os resultados que dependem dela ficam identificados como cotejo dessa edição atualizada, não como consulta direta ao arquivo original da Wizards.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-catapult` | `supp-xge-catapult` | **Diferença de primeira impressão corrigida na atualização do EEPC:** o EEPC de 2015 traz alcance de 150 pés; XGE e o EEPC atualizado em novembro de 2017 trazem 60 pés. A trajetória máxima continua em 90 pés, o objeto pesa de 1 a 5 libras e o impacto causa 3d8 contundente ao objeto e ao que ele atinge. O registro ativo permanece com alcance de 18 m, correspondente a 60 pés; o aumento de peso e dano por círculo superior é preservado. |
| `supp-eepc-createbonfire` | `supp-xge-createbonfire` | **Diferença de primeira impressão corrigida na atualização do EEPC:** o texto de 2015 não inclui a regra de que a fogueira incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados. XGE inclui essa regra e o EEPC atualizado em novembro de 2017 também a apresenta. A ficha ativa mantém a ignição de objetos inflamáveis, além dos testes de Destreza e da progressão do dano nos níveis de personagem 5, 11 e 17. |
| `supp-eepc-controlflames` | `supp-xge-controlflames` | **Sem diferença mecânica identificada:** chama não mágica que caiba em cubo de 5 pés; opções de ampliar, apagar, alterar a área de luz ou a cor, e criar formas animadas; alterações de luz e formas duram 1 hora; até três efeitos não instantâneos podem permanecer ativos. A redação do limite de três efeitos foi normalizada no texto atualizado, sem alteração de regra. |
| `supp-eepc-controlwinds` | `supp-xge-controlwinds` | **Diferença de redação mecânica na primeira impressão, corrigida no EEPC atualizado:** em Rajadas, o EEPC de 2015 aplica Desvantagem a ataques à distância que atravessem o vento ou sejam feitos contra alvos dentro do cubo. XGE usa a formulação “entrem no cubo, saiam dele ou passem através dele”; o EEPC atualizado em novembro de 2017 adota essa mesma formulação. A regra de Corrente Descendente permanece separada: ataques que atravessem o cubo ou sejam feitos contra alvos dentro dele têm Desvantagem, e criaturas voadoras podem cair após falha na salvaguarda de Força. Corrente Ascendente reduz pela metade o dano de quedas no cubo e aumenta saltos verticais em 10 pés. |
| `supp-eepc-dustdevil` | `supp-xge-dustdevil` | **Diferença terminológica corrigida na atualização do EEPC:** a primeira impressão EEPC usa “small gravel”; XGE e o EEPC atualizado usam “light gravel”. Não muda dano, empurrão, movimento do redemoinho nem área da nuvem. O texto português ativo foi ajustado para “cascalho leve”, sem alterar a mecânica. |

### Correções e estado dos registros

- Os cinco pares mantêm dez IDs independentes. A rotina de separação preserva `supp-eepc-*` como EEPC e `supp-xge-*` como XGE; nenhum registro foi fundido ou removido.
- A ficha ativa de Catapulta já usa alcance de 18 m (60 pés), refletindo XGE/EEPC atualizado, não o valor de 150 pés da primeira impressão de 2015.
- Criar Fogueira já inclui a ignição de objetos inflamáveis na versão ativa.
- Controlar Ventos teve a descrição de Rajadas e Corrente Descendente separada com a redação correta de cada efeito.
- Demônio da Poeira foi ajustado para “cascalho leve”, conforme XGE e EEPC atualizado.
- As classes e os componentes não apresentaram divergências adicionais que justificassem alterar os registros neste lote. As listas de classe foram cotejadas com as listas do EEPC e mantidas separadas da nota de disponibilidade posterior de Artífice.

**Progresso do cotejo individual:** 10/43 pares examinados; 33 pares restantes. A auditoria geral dos suplementos continua aberta.

Fontes do lote: [EEPC, primeira impressão de 2015, capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf); [EEPC, exemplar identificado como atualizado em novembro de 2017 (espelho)](https://anyflip.com/oqhx/sjea/basic); [XGE, capítulo de magias, páginas do texto consultado](https://anyflip.com/khwsh/xvok/basic/151-195); [Catapult — D&D Beyond](https://www.dndbeyond.com/spells/2372-catapult); [Create Bonfire — D&D Beyond](https://www.dndbeyond.com/spells/2373-create-bonfire); [Control Flames — D&D Beyond](https://www.dndbeyond.com/spells/2374-control-flames); [Control Winds — D&D Beyond](https://www.dndbeyond.com/spells/2375-control-winds); [Dust Devil — D&D Beyond](https://www.dndbeyond.com/spells/2376-dust-devil).


## Cotejo individual EEPC/XGE — lote 3 (15 de 43)

**Escopo:** os cinco pares seguintes em ordem alfabética. Foram cotejados o EEPC de primeira impressão (2015), o texto de XGE (2017) e a errata oficial de *Princes of the Apocalypse* v1.5 (2017), que corrige o texto das magias do apêndice de EEPC e identifica quais ajustes entraram em impressão posterior ou ficaram marcados para impressão futura.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-earthbind` | `supp-xge-earthbind` | **Correção de errata incorporada em XGE:** a primeira impressão EEPC termina com “desce a 60 pés por rodada”; a errata oficial altera para “desce com segurança a 60 pés por rodada” (marcada para impressão futura). XGE usa “safely descends”. Sem outra diferença mecânica identificada. |
| `supp-eepc-earthtremor` | `supp-xge-earthtremor` | **Correção de errata incorporada em XGE:** EEPC de primeira impressão usa alcance “Pessoal (raio de 10 pés)” e não informa tempo para limpar o terreno. A errata altera o alcance para 10 pés e acrescenta que cada trecho de 5 pés de diâmetro exige pelo menos 1 minuto para ser limpo (impressão futura). XGE apresenta alcance de 10 pés e a mesma regra de limpeza. A ficha também foi corrigida: o teste bem-sucedido não causa dano; os 1d6 e a condição Caído ocorrem apenas em falha. |
| `supp-eepc-elementalbane` | `supp-xge-elementalbane` | **Sem diferença mecânica identificada:** escolha de ácido, frio, fogo, elétrico ou trovejante; salvaguarda de Constituição; +2d6 do tipo escolhido na primeira vez em cada turno que o alvo recebe esse dano; o alvo perde a Resistência correspondente. Em espaços de 5º círculo ou superior, cada nível acima do 4º permite escolher mais um alvo, mantendo-os a até 30 pés uns dos outros. |
| `supp-eepc-eruptingearth` | `supp-xge-eruptingearth` | **Erro de escalonamento corrigido por errata:** a primeira impressão EEPC diz, incorretamente, que espaços de 3º círculo ou superior aumentam o dano por nível acima do 2º. A errata oficial muda 3º para 4º e 2º para 3º (correção indicada para a 5ª impressão). XGE traz a forma corrigida: o dano aumenta com espaços de 4º círculo ou superior, em +1d12 por nível acima do 3º. O registro ativo já usa a progressão corrigida. |
| `supp-eepc-flamearrows` | `supp-xge-flamearrows` | **Sem diferença mecânica identificada:** até 12 flechas ou virotes de uma aljava recebem o efeito; cada munição causa +1d6 de fogo quando acerta e perde a magia ao acertar ou errar; a magia termina quando 12 munições são retiradas ou a duração acaba. Concentração até 1 hora. A partir de espaços de 4º círculo, afeta mais duas munições por nível acima do 3º. |

### Correções e estado dos registros

- Os dez registros continuam separados em cinco IDs EEPC e cinco IDs XGE. Nenhuma publicação foi fundida ou removida.
- Earthbind e Earth Tremor foram cotejadas com a errata oficial do suplemento de origem; XGE já apresenta as redações corrigidas.
- Earth Tremor tinha um erro na ficha: o campo de dano indicava metade do dano em sucesso, mas a magia só causa 1d6 e deixa Caído em falha. O campo e a descrição foram corrigidos. A regra de terreno difícil e o tempo de limpeza permanecem individualizados.
- Erupting Earth já utiliza no registro ativo a progressão corrigida de 4º círculo em diante; a redação incorreta da primeira impressão ficou preservada no histórico desta auditoria.
- Elemental Bane e Flame Arrows não apresentaram diferenças adicionais de regra, componente, duração ou progressão entre os textos cotejados.
- As listas de classe correspondentes foram verificadas separadamente; não foi identificada divergência de classes nestes cinco pares.

**Progresso do cotejo individual:** 15/43 pares examinados; 28 pares restantes. A auditoria dos suplementos continua aberta.

Fontes do lote: [EEPC, PDF oficial da primeira impressão de 2015](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf); [Princes of the Apocalypse Errata v1.5 (2017), apêndice B](https://media.wizards.com/2016/downloads/DND/PotA-Errata.pdf); [Earthbind — D&D Beyond](https://www.dndbeyond.com/spells/2377-earthbind); [Earth Tremor — D&D Beyond](https://www.dndbeyond.com/spells/2378-earth-tremor); [Elemental Bane — D&D Beyond](https://www.dndbeyond.com/spells/2379-elemental-bane); [Erupting Earth — D&D Beyond](https://www.dndbeyond.com/spells/2380-erupting-earth); [Flame Arrows — D&D Beyond](https://www.dndbeyond.com/spells/2381-flame-arrows); [Xanathar's Guide to Everything — Sage Advice & Errata](https://www.dndbeyond.com/sources/dnd/sae/xanathars-guide-to-everything).


## Cotejo individual EEPC/XGE — lote 4 (20 de 43)

**Escopo:** cinco pares consecutivos, cotejados entre o texto do *Elemental Evil Player's Companion* (EEPC, impressão de 2015) e a versão publicada em *Xanathar's Guide to Everything* (XGE, 2017). Os registros permanecem separados por ID e fonte; a comparação não presume que uma reimpressão seja idêntica à versão original.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-frostbite` | `supp-xge-frostbite` | **Sem diferença mecânica identificada:** teste de Constituição; 1d6 de frio e Desvantagem no próximo ataque com arma do alvo antes do fim do próximo turno em falha; progressão para 2d6, 3d6 e 4d6 nos níveis de personagem 5, 11 e 17. |
| `supp-eepc-gust` | `supp-xge-gust` | **Sem diferença mecânica identificada:** escolha entre empurrar uma criatura Média ou menor até 1,5 m após falha em teste de Força; mover um objeto não segurado nem carregado de até 2,3 kg por até 3 m sem força para causar dano; ou criar um efeito sensorial inofensivo com o ar. |
| `supp-eepc-iceknife` | `supp-xge-iceknife` | **Redação ajustada, valores mecânicos preservados:** ataque mágico à distância, 1d10 perfurante no acerto e explosão que causa 2d6 de frio com teste de Destreza, metade em sucesso; +1d6 de frio por nível do espaço acima do 1º. EEPC descreve a área como criaturas a até 1,5 m do ponto da explosão; XGE usa “o alvo e cada criatura a até 1,5 m dele”. A redação da área e do componente material foi mantida por publicação: EEPC usa “gota de água ou pedaço de gelo” e localiza o raio no ponto da explosão; XGE acrescenta “um” antes de “pedaço de gelo” e usa “o alvo” na redação da área. |
| `supp-eepc-immolation` | `supp-xge-immolation` | **Diferença mecânica confirmada:** EEPC usa 7d6 de dano inicial e 3d6 no fim dos turnos em que o alvo falhar; XGE eleva esses valores para 8d6 e 4d6. Também muda a formulação do gatilho de transformação em cinzas: EEPC diz que o dano reduzir o alvo a 0 PV; XGE diz que o dano matar o alvo. As duas fichas mantêm o teste de Destreza inicial, a metade do dano em sucesso, a repetição do teste ao fim dos turnos enquanto queima e a concentração de até 1 minuto. |
| `supp-eepc-investitureofflame` | `supp-xge-investitureofflame` | **Sem diferença mecânica identificada:** imunidade a fogo, Resistência a frio, 1d10 de fogo para criatura que entre a até 1,5 m pela primeira vez no turno ou termine o turno ali; ação para criar linha de fogo de 4,5 m por 1,5 m, com 4d8 de fogo e teste de Destreza para metade. Concentração até 10 minutos. |

### Classes e integridade das fichas

- **Mordida Gélida:** Druida, Feiticeiro, Bruxo e Mago.
- **Rajada:** Druida, Feiticeiro e Mago.
- **Faca de Gelo:** Druida, Feiticeiro e Mago.
- **Imolação:** Feiticeiro e Mago.
- **Investidura das Chamas:** Druida, Feiticeiro, Bruxo e Mago.

As listas de classes do catálogo foram conferidas com as listas de magias de EEPC e com os registros atuais do XGE. Não foram acrescentadas classes de suplementos posteriores às listas originais destas publicações.

### Correções aplicadas

- Os cinco registros `supp-xge-` agora identificam XGE como fonte, e as cópias `supp-eepc-` identificam EEPC.
- Imolação recebeu regras específicas por publicação: 7d6/3d6 em EEPC e 8d6/4d6 em XGE. O gatilho de cinzas também foi diferenciado conforme cada texto.
- Faca de Gelo preserva a redação da área da explosão em cada edição: o ponto da explosão em EEPC e o alvo na formulação XGE.
- Os outros três pares mantêm mecânica equivalente, mas seguem com IDs e fontes independentes.
- A lista de 43 reimpressões permanece aberta; este lote conclui somente os pares 16 a 20.

**Progresso do cotejo individual:** 20/43 pares examinados; 23 pares restantes. A auditoria dos suplementos continua aberta.

Fontes do lote: [EEPC — PDF oficial de 2015](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf); [lista de reimpressões EEPC/XGE e observação de limitação de fonte única no D&D Beyond](https://www.dndbeyond.com/forums/d-d-beyond-general/bugs-support/20755-spells-from-eepg-reprinted-in-xgte-have-wrong-page); [comparação das alterações de XGE, incluindo Imolação e Faca de Gelo](https://www.dndbeyond.com/forums/d-d-beyond-general/general-discussion/9090-ee-spells-that-are-updated-in-xanathars); [Mordida Gélida — D&D Beyond](https://www.dndbeyond.com/spells/2382-frostbite); [Rajada — D&D Beyond](https://www.dndbeyond.com/spells/2383-gust); [Faca de Gelo — D&D Beyond](https://www.dndbeyond.com/spells/2384-ice-knife); [Imolação — D&D Beyond](https://www.dndbeyond.com/spells/2385-immolation); [Investidura das Chamas — D&D Beyond](https://www.dndbeyond.com/spells/2386-investiture-of-flame).

## Auditoria mecânica — variantes 2014 de 8º círculo e suplementos (11 de dezembro de 2026)
Este lote é exclusivamente D&D 5e 2014. Não altera nem reclassifica as revisões PHB 2024 integradas pela PR #34.

### Variantes do PHB 2014 rechecadas e corrigidas

- **Antipatia/Simpatia (5e-antipatia-simpatia):** completados os limites do alvo (criatura/objeto Enorme ou menor ou cubo de até 200 pés), a seleção de tipo de criatura inteligente, os gatilhos a 60 pés/linha de visão, os movimentos compulsórios distintos, os testes para encerrar, a repetição a cada 24 horas e a imunidade de 1 minuto após sucesso.
- **Clone (5e-clone):** completado o componente de carne do alvo (1 polegada cúbica, aproximadamente 16,4 cm³), além do diamante e recipiente vedável. Esclarecidos o amadurecimento após 120 dias, a opção de clone mais jovem, a exigência de recipiente intacto, a transferência de alma livre e disposta e a impossibilidade de reviver os restos do corpo original depois da transferência.
- **Controlar o Clima (5e-controlar-clima):** corrigido o componente material para incluir incenso em combustão e fragmentos de terra e madeira misturados em água. Completados raio de 5 milhas, exigência de estar ao ar livre e manter caminho desimpedido até o céu, mudança de um estágio por vez, direção do vento e as tabelas de precipitação, temperatura e vento.

Fonte de regras das três variantes: [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

### Suplementos 2014 de 8º círculo rechecados individualmente

| Magia | Fonte mantida no catálogo | Pontos rechecados |
|---|---|---|
| Definhamento Horrendo de Abi-Dalzim | Elemental Evil Player's Companion (EEPC) | Fonte bibliográfica corrigida no resultado final, componente de esponja, cubo de 30 pés, 12d8 necrótico, salvaguarda de Constituição e exceções para construtos, mortos-vivos, plantas e elementais da água. |
| Dragão Ilusório | Xanathar's Guide to Everything (XGE) | Mago; componente S; dragão Enorme, medo inicial, movimento por Ação Bônus, sopro em cone de 60 pés e regras para identificar a ilusão. |
| Escuridão Enlouquecedora | Xanathar's Guide to Everything (XGE) | Bruxo e Mago; componente material detalhado (gota de piche misturada a gota de mercúrio), esfera de 60 pés de raio, escuridão que não pode ser iluminada por magias até 8º círculo e 8d8 psíquico com teste de Sabedoria a cada início de turno na área. |
| Fortaleza Imponente | Xanathar's Guide to Everything (XGE) | Mago; diamante de 500 PO consumido, alcance de 1 milha, fortaleza de 120 pés de lado, servos invisíveis, banquete e duração de sete dias com regra de permanência anual. |
| Estrela Negra | Explorer's Guide to Wildemount (EGW) | Mago (Graviturgista; outras classes com aprovação do Mestre); ônix e sangue consumidos, esfera gravitacional, escuridão, silêncio, terreno difícil, 8d10 de força e desintegração ao reduzir a 0 PV. |
| Ruptura da Realidade | Explorer's Guide to Wildemount (EGW) | Mago (Cronurgista; outras classes com aprovação do Mestre); prisma de cristal, salvaguarda de Sabedoria, tabela d10 dos quatro efeitos, salvaguardas adicionais e duração por Concentração. |

O identificador legado de Definhamento Horrendo permanece com o prefixo histórico supp-xge por compatibilidade, mas a propriedade source da ficha final é Elemental Evil Player's Companion (EEPC), não XGE. A página de D&D Beyond confirma a fonte EEPC, página 150: [Abi-Dalzim's Horrid Wilting](https://www.dndbeyond.com/spells/2367-abi-dalzims-horrid-wilting).

### CI e limite do lote

Foram adicionadas verificações estáticas para os três registros 2014 revisados, o componente material de Escuridão Enlouquecedora, os seis IDs suplementares, a correção de fonte EEPC e as listas de acesso Dunamancy. O build Android e a execução completa do workflow precisam ser confirmados no head da PR.

Este lote não declara concluída a auditoria de todas as variantes 2014 de 8º círculo nem de todos os suplementos. A próxima etapa continua por lotes e por fonte, mantendo as versões 2014 e 2024 isoladas.


## Integração candidata v2.00 — 11 de dezembro de 2026

Os lotes de 8º círculo 2014 e 9º círculo 2014/suplementos foram reconciliados com a base atual, mantendo as distinções de edição e publicação. As 43 entradas EEPC e as 43 reimpressões XGE permanecem como registros bibliográficos independentes; o cotejo de suas regras, componentes, classes e erratas continua explicitamente pendente. A versão candidata Android é v2.00 / versionCode 101; aguardar CI completa antes de declarar release validada.


## Auditoria mecânica — lote alfabético 3 (12 de dezembro de 2026)

**Escopo:** cinco nomes em ordem alfabética após o lote 2. As fichas 2014 e 2024 foram tratadas como registros independentes; as reimpressões EEPC/XGE também permanecem separadas.

| Magia | Revisão registrada |
|---|---|
| Fundir-se à Pedra (Meld into Stone) | Adicionadas fichas separadas 2014 e 2024. A de 2014 mantém 6d6/50 de dano contundente na expulsão; a de 2024 usa 6d6/50 de dano de força. Ambas mantêm a regra de ficar Caído ao ser expelido, com movimento e percepção próprios de cada redação. |
| Flecha Ácida de Melf (Melf's Acid Arrow) | Adicionada a ficha 2014 ausente; corrigida a ficha 2024. Em ambas: ataque mágico à distância, 4d4 no acerto, 2d4 no final do próximo turno e metade do dano inicial em erro; ambos os danos aumentam em 1d4 por nível acima do 2º. Componentes de 2014 (ruibarbo + estômago de víbora) e 2024 (ruibarbo) preservados. |
| Meteoros Minúsculos de Melf | Regras de seis meteoros, ação bônus para gastar um ou dois, alcance 36 m, 2d6 de fogo e salvaguarda de Destreza por explosão, raio de 1,5 m e dois meteoros adicionais por nível acima do 3º. Os IDs EEPC e XGE permanecem independentes. |
| Consertar/Reparar (Mending) | Ambos repararam uma quebra/rasgo até 30 cm sem deixar vestígios. 2014 mantém reparo físico de item mágico ou Constructo, sem restaurar magia; 2024 mantém apenas o reparo físico de item mágico, sem restaurar magia. |
| Mensagem (Message) | Corrigidos classes e componentes: 2014 V/S/M e cobre; 2024 S/M e cobre. 2014 bloqueia com silêncio mágico, 30 cm pedra, 2,5 cm metal comum, chumbo fino ou 90 cm madeira e explicitamente contorna esquinas/aberturas. 2024 bloqueia com silêncio mágico, 30 cm de pedra, metal ou madeira, ou chumbo fino. |

### Fontes consultadas

- [D&D Beyond — Basic Rules 2014, Meld into Stone, Mending e Message](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Basic Rules 2024, Meld into Stone, Melf's Acid Arrow, Mending e Message](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Acid Arrow (legacy 2014)](https://www.dndbeyond.com/spells/1988-acid-arrow)
- [D&D Beyond — Melf's Minute Meteors](https://www.dndbeyond.com/spells/2393-melfs-minute-meteors)
- [Elemental Evil Player's Companion — PDF](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf)

Este lote não declara concluída a auditoria integral da biblioteca. A revisão de outras magias, variantes e suplementos continua pendente; compilação CI, assinatura e empacotamento devem ser confirmados no novo head.


# Auditoria mecânica — lote alfabético 4 (12 de dezembro de 2026)

**Escopo:** cinco magias em sequência após o lote 3, com as fichas 2014, 2024 e suplementares mantidas separadas.

| Magia | Revisão registrada |
|---|---|
| Chuva de Meteoros (*Meteor Swarm*) | Rechecadas as fichas 2014 e 2024: quatro pontos, esferas de 12 m, 20d6 de fogo + 20d6 contundente, salvaguarda de Destreza, limite de uma aplicação por criatura e dano/ignição de objetos. Preservada a regra de espalhar ao redor de esquinas apenas na redação 2014; 2024 mantém o texto próprio para objetos não mágicos. |
| Mente em Branco (*Mind Blank*) | Identificada ausência nas duas edições e adicionadas fichas independentes 2014 e 2024. 2014 mantém imunidade a magias de Adivinhação; 2024 especifica proteção contra detecção de tendência, emoções e localização, observação remota e controle mental. |
| Espinho Mental (*Mind Spike*) | Separadas as duas regras: XGE 2014 permanece como magia de 2º círculo, com Concentração e dano 3d8; a versão 2024 é truque de Evocação, sem Concentração, com alcance de 36 m e o mesmo dano inicial. |
| Farpas Mentais (*Mind Sliver*) | Revisada a versão TCE 2014 e adicionada a reimpressão PHB 2024 como registro próprio. Preservados teste de Inteligência, 1d6 psíquico, penalidade de 1d4 no próximo teste de resistência e progressão por nível do personagem. |
| Ilusão Menor (*Minor Illusion*) | Corrigidos componentes materiais, classes e regras de som/imagem. 2014 preserva a ação para dispensar; 2024 usa a ação Estudar e torna a imagem tênue para quem reconhece a ilusão. |

### Fontes consultadas
- [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Mind Blank 2014](https://www.dndbeyond.com/spells/2190-mind-blank)
- [D&D Beyond — Mind Spike 2024](https://www.dndbeyond.com/spells/2619038-mind-spike)
- *Tasha's Cauldron of Everything*, p. 108 — Mind Sliver.
- *Player's Handbook* (2024), p. 298 — Mind Sliver.

A revisão é editorial e mecânica; não declara teste físico em dispositivo. A CI Android da v2.09 ainda precisa confirmar auditoria estática, compilação, assinatura e empacotamento.

## Auditoria mecânica — lote alfabético 5 (12 de dezembro de 2026)

**Escopo:** cinco magias consecutivas após *Minor Illusion*, com registros 2014 e 2024 revisados separadamente. Nenhuma ficha foi fundida entre edições.

| Magia | Revisão registrada |
|---|---|
| Despistar (*Mislead*) | 2014: preservada a troca de sentidos por Ação Bônus e a cegueira/surdez em relação ao ambiente próprio; Invisibilidade termina ao atacar ou conjurar. 2024: a Invisibilidade também termina ao causar dano; a duplicata é intangível e invulnerável e é movida por Ação Mágica. |
| Modificar Memória (*Modify Memory*) | Completados vantagem quando o alvo está em combate com o conjurador, condições Enfeitiçado/Incapacitado, encerramento por dano ou outra magia, necessidade de falar e ser compreendido, momento em que a lembrança se fixa, possibilidade de restauração e progressão por espaços superiores. As janelas de 2014 e 2024 permanecem distintas: 1 ano versus 365 dias no espaço de 8º círculo. |
| Cão Fiel de Mordenkainen (*Mordenkainen's Faithful Hound*) | 2014: corrigidos apito/osso/fio, dispensa por ação, limite de 100 pés, visão de invisíveis/Plano Etéreo, ignorar ilusões e ataque contra criatura hostil com bônus de ataque e 4d8 perfurante. 2024: mantidos 300 pés de separação, Visão Verdadeira, salvaguarda de Destreza, 4d8 de força e movimento por Ação Mágica. |
| Mansão Magnífica de Mordenkainen (*Mordenkainen's Magnificent Mansion*) | Rechecados entrada, dimensões, planta de 50 cubos, banquete, 100 servos, restrições de atuação/saída, dissipação de objetos removidos e expulsão ao término. 2024 mantém cubos contíguos e porta em miniatura de 15 PO ou mais. |
| Mover Terra (*Move Earth*) | Corrigidos componentes distintos: lâmina de ferro e mistura de solos em 2014; pequena pá em miniatura em 2024. Completados limite de 40 pés por lado, alterações de até metade da maior dimensão, conclusão em 10 minutos, escolha de nova área a cada 10 minutos, restrições sobre pedra/estruturas e transporte da vegetação com o solo. |

### Proteção automatizada e validação

- [x] Criado override individual para os dez registros 2014/2024.
- [x] Preservadas diferenças mecânicas entre edições e fontes.
- [x] Adicionadas assertions de CI para IDs, gatilhos de Invisibilidade, controle de memória, modos de ataque do cão, planta da mansão e ciclo de Mover Terra.
- [x] Corrigida a divergência dos nomes de artefatos: a execução anterior #1315 validou o código 2.09, mas publicou artefatos identificados como v2.08; a candidata atual passa a publicar v2.10.
- [ ] Executar CI Android completa da branch, incluindo auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Faithful Hound 2014](https://www.dndbeyond.com/spells/2092-faithful-hound); [Magnificent Mansion 2014](https://www.dndbeyond.com/spells/2179-magnificent-mansion); [Move Earth 2014](https://www.dndbeyond.com/spells/2198-move-earth); [Faithful Hound 2024](https://www.dndbeyond.com/spells/2619110-mordenkainens-faithful-hound); [Magnificent Mansion 2024](https://www.dndbeyond.com/spells/2619112-mordenkainens-magnificent-mansion); [Move Earth 2024](https://www.dndbeyond.com/spells/2619120-move-earth).

**Estado:** alterações de código e assertions registradas na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI ainda pendente. Esta rodada não declara a biblioteca completa.

## Auditoria mecânica — lote alfabético 6 (12 de dezembro de 2026)

**Escopo:** cinco magias após *Mover Terra*, com as fichas 2014 e 2024 tratadas separadamente.

| Magia | Revisão registrada |
|---|---|
| Indetectável (*Nondetection*) | Corrigidos os alvos válidos e o limite de tamanho: criatura voluntária, lugar ou objeto de até 10 pés em qualquer dimensão. Componentes consumidos mantidos distintos: 25 PO em 2014 e 25+ PO em 2024. |
| Aura Mágica de Nystul (*Nystul's Magic Aura*) | Completados Aura Falsa e Máscara. 2014 também mascara tendência; 2024 limita Máscara ao tipo de criatura e exige criatura voluntária, além de excluir objetos vestidos ou carregados. Mantida a permanência após conjuração diária por 30 dias. |
| Esfera Congelante de Otiluke (*Otiluke's Freezing Sphere*) | Corrigido o efeito sobre água, a condição Contido para criaturas nadando na superfície congelada, o globo retido/arremessado e a progressão de dano. Removida a regra incorreta que congelava criaturas reduzidas a 0 PV. |
| Esfera Resiliente de Otiluke (*Otiluke's Resilient Sphere*) | Completadas barreira, proteção contra dano, imunidade da esfera, movimento por criatura interna ou externa e destruição por Desintegrar. 2014 permanece Evocação/Mago/Concentração; 2024 é Abjuração/Clérigo, Paladino e Mago, com duração de 1 minuto sem Concentração. |
| Dança Irresistível de Otto (*Otto's Irresistible Dance*) | 2014: sem teste inicial, imunidade para criaturas imunes a Enfeitiçado e teste de Sabedoria usando ação para encerrar. 2024: teste inicial, sucesso causa dança breve, falha aplica Enfeitiçado; ação para repetir o teste em turnos posteriores e duração sem Concentração. |

### Proteção automatizada e validação

- [x] Criados overrides individuais para os dez registros 2014/2024.
- [x] Preservadas diferenças mecânicas entre edições.
- [x] Adicionadas assertions de CI para alvos de Nondetection, efeitos de Nystul, globo de Freezing Sphere, duração/classes de Resilient Sphere e testes de Otto.
- [x] Atualizada a versão candidata para EDM2.0 v2.11 / versionCode 112.
- [ ] Executar CI Android completa da branch, incluindo auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Nondetection 2014](https://www.dndbeyond.com/spells/2199-nondetection); [Nondetection 2024](https://www.dndbeyond.com/spells/2619122-nondetection); [Nystul's Magic Aura 2024](https://www.dndbeyond.com/spells/2619124-nystuls-magic-aura); [Otiluke's Freezing Sphere 2024](https://www.dndbeyond.com/spells/2619126-otilukes-freezing-sphere); [Otiluke's Resilient Sphere 2014](https://www.dndbeyond.com/spells/2230-resilient-sphere); [Otiluke's Resilient Sphere 2024](https://www.dndbeyond.com/spells/2619128-otilukes-resilient-sphere); [Otto's Irresistible Dance 2014](https://www.dndbeyond.com/spells/2160-ottos-irresistible-dance); [Otto's Irresistible Dance 2024](https://www.dndbeyond.com/spells/2619130-ottos-irresistible-dance).

**Estado:** alterações preparadas na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI ainda pendente. Esta rodada não declara a biblioteca completa.

## Auditoria mecânica — lotes alfabéticos 7, 8 e 9 (12 de dezembro de 2026)

**Escopo:** quinze magias, com as edições 2014 e 2024 revisadas como registros independentes. O lote mantém *Planar Ally* nas duas edições após acrescentar a ficha 2024 ausente.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 7 | Criar Passagem (*Passwall*) | Em ambas: superfície de madeira, gesso ou pedra, dimensões de 5 × 8 × 20 pés, estrutura sem instabilidade e ejeção segura ao fim. |
| 7 | Passo Sem Rastro (*Pass without Trace*) | 2014: bônus +10, sem rastros e impossibilidade de rastreamento não mágico. 2024: bônus +10 dentro de Emanação de 30 pés e sem rastros. Componentes separados. |
| 7 | Força Fantasmagórica (*Phantasmal Force*) | Criada ficha 2014 ausente. 2014 mantém Concentração, dano 1d6 e Investigação com ação; 2024 dura 1 minuto sem Concentração, dano 2d8 e ação Estudar. |
| 7 | Assassino Fantasmagórico (*Phantasmal Killer*) | 2014: primeiro teste aplica Amedrontado sem dano; falhas no teste repetido causam 4d10 no início do turno. 2024: primeiro teste já causa 4d10 e Desvantagem; testes seguintes ocorrem no final do turno. |
| 7 | Montaria Fantasmagórica (*Phantom Steed*) | Completados aparência, sela/freio/rédeas, desaparecimento do equipamento a mais de 10 pés, bloco de Cavalo de Montaria, velocidade de viagem, término antecipado por dano e 1 minuto para desmontar. |
| 8 | Aliado Planar (*Planar Ally*) | Mantida a versão 2014 e adicionada a 2024 ausente. Registrados entidade conhecida, escolha do servo, ausência de compulsão, necessidade de comunicação e negociação de pagamento (100 PO/minuto, 1.000 PO/hora, 10.000 PO/dia). |
| 8 | Vínculo Planar (*Planar Binding*) | Completados alvo, teste de Carisma ao fim da conjuração de 1 hora, obediência, possibilidade de distorção por criatura hostil, extensão da magia de invocação e retorno após o serviço. Classes, componente e progressão por edição foram separados. |
| 8 | Transição Planar (*Plane Shift*) | 2014 preserva a opção de ataque mágico corpo a corpo contra criatura involuntária e salvaguarda de Carisma para evitar o banimento; 2024 transporta apenas grupo voluntário. |
| 8 | Crescimento de Plantas (*Plant Growth*) | Completadas as modalidades de crescimento excessivo e enriquecimento agrícola, proporção de movimento de 4:1, áreas excluíveis em 2024 e duração do benefício agrícola. |
| 8 | Rajada de Veneno (*Poison Spray*) | 2014: Conjuração, 10 pés, salvaguarda de Constituição. 2024: Necromancia, 30 pés, ataque mágico à distância; removida a salvaguarda e a restrição incorreta sobre respiração. |
| 9 | Metamorfose (*Polymorph*) | 2014: imunidade de Metamorfos e alvo com 0 PV, estatísticas/PV da Besta e transferência do dano excedente. 2024: mantém tipo, tendência, personalidade, PV e Dados de Vida; recebe PV temporários. |
| 9 | Palavra de Poder: Atordoar (*Power Word Stun*) | Separadas as versões: ambas usam limiar de 150 PV e salvaguardas repetidas; 2024 também reduz a 0 o deslocamento de alvo acima do limiar até o próximo turno. |
| 9 | Palavra de Poder: Matar (*Power Word Kill*) | 2014: acima de 100 PV não produz efeito. 2024: acima de 100 PV causa 12d12 de dano psíquico. |
| 9 | Palavra de Poder: Curar (*Power Word Heal*) | Adicionada ficha 2014 ausente e corrigidas as diferenças: 2014 é Evocação, Toque e V/S; 2024 é Encantamento, 60 pés e V. Ambas restauram todos os PV e removem condições especificadas. |
| 9 | Prece de Cura (*Prayer of Healing*) | 2014: até seis criaturas, 2d8 + atributo de conjuração. 2024: até cinco criaturas, cura com atributo, benefício de Descanso Curto e limite de uma aplicação por Descanso Longo por alvo. |

### Proteção automatizada e validação

- [x] Três helpers independentes para os lotes 7, 8 e 9.
- [x] Trinta fichas/combinações de edição revisadas, incluindo registros já existentes, uma ficha 2024 de Aliado Planar e duas fichas 2014 ausentes.
- [x] Assertions de CI para os IDs, testes, efeitos e distinções de regras.
- [x] Atualizada a candidata para EDM2.0 v2.12 / versionCode 113.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes em dispositivo/emulador.

**Fontes principais:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Planar Binding 2014](https://www.dndbeyond.com/spells/2205-planar-binding); [Planar Ally 2024](https://www.dndbeyond.com/spells/2618861-planar-ally); [Planar Binding 2024](https://www.dndbeyond.com/spells/2618864-planar-binding).

**Estado:** código e assertions registrados na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.12 pendente. A auditoria integral da biblioteca, suplementos e reimpressões continua aberta.

## Auditoria mecânica — lotes alfabéticos 10, 11 e 12 (12 de dezembro de 2026)

**Escopo:** quinze magias, com cada versão 2014 e 2024 revisada como registro independente.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 10 | Muralha Prismática (*Prismatic Wall*) | Corrigidas as camadas, salvaguardas, luz e condições de destruição. A progressão de dano permanece distinta: 10d6 por camada colorida em 2014 e 12d6 em 2024. |
| 10 | Ilusão Programada (*Programmed Illusion*) | Completados gatilho visual/audível a até 30 pés da área, limite de 30 pés cúbicos, apresentação de até 5 minutos, intervalo de 10 minutos e reativação. Componentes separados por edição. |
| 10 | Projetar Imagem (*Project Image*) | 2014 mantém Ação Bônus para alternar sentidos, cegueira/surdez quanto ao ambiente próprio e movimento de até o dobro do deslocamento. 2024 move a imagem até 60 pés com Ação Mágica e usa a estatueta de 5+ PO. |
| 10 | Proteção contra Energia (*Protection from Energy*) | Confirmados toque, Concentração, duração de 1 hora, lista de cinco tipos de dano e lista de classes por edição. |
| 10 | Proteção contra o Bem e o Mal (*Protection from Evil and Good*) | Confirmados tipos protegidos, Desvantagem nos ataques, proteção contra Enfeitiçado/Amedrontado/Possessão e Vantagem em novos testes. Classes distintas: Clérigo, Paladino, Bruxo e Mago (2014); acrescenta Druida em 2024. Componentes consumidos distintos: água benta ou prata e ferro (2014); frasco de água benta de 25+ PO (2024). |
| 11 | Proteção contra Veneno (*Protection from Poison*) | 2014 neutraliza um veneno, escolhendo um conhecido ou aleatório caso existam vários. 2024 encerra a condição Envenenado. Ambas preservam Vantagem contra envenenamento e Resistência a dano de veneno. |
| 11 | Purificar Alimentos e Bebidas (*Purify Food and Drink*) | 2014 remove veneno e doença; 2024 remove veneno e deterioração. Mantida esfera de 5 pés e conjuração como ritual nas versões respectivas. |
| 11 | Regeneração (*Regenerate*) | 2014: cura inicial, 1 PV por turno e crescimento em 2 minutos; se a parte decepada for mantida junto ao coto, pode ser reanexada instantaneamente. 2024 mantém a regeneração após 2 minutos sem regra de reanexação. |
| 11 | Remover Maldição (*Remove Curse*) | Completadas as regras para todas as maldições sobre criatura/objeto e a exceção de item mágico: a maldição do item permanece, mas a Sintonia é rompida. |
| 11 | Revivificar (*Revivify*) | 2014: criatura morta no último minuto retorna com 1 PV; morte por velhice e partes ausentes não são revertidas. Não há requisito de alma livre/disposta no texto da magia. 2024 mantém 1 PV, exclui morte por velhice e não restaura partes ausentes. |
| 12 | Reviver os Mortos (*Raise Dead*) | 2014 mantém alma livre/disposta, cura de doenças não mágicas, venenos e penalidade de –4 em ataques/testes; doenças mágicas e maldições persistem. 2024 usa o texto de 1 PV, neutralização de veneno, fechamento de feridas e penalidade em Testes de D20. |
| 12 | Vínculo Telepático de Rary (*Rary's Telepathic Bond*) | 2014: Ritual e criaturas com Inteligência 2 ou menos não são afetadas. 2024: não afeta criaturas incapazes de comunicar-se em qualquer idioma; lista de classes atualizada. |
| 12 | Reencarnação (*Reincarnate*) | 2014: corpo adulto, alma livre/disposta e tabela de raça com d100. 2024: aceita Humanoide morto ou parte do corpo, usa tabela de espécie d10 e preserva capacidades, substituindo traços da espécie. |
| 12 | Ressurreição (*Resurrection*) | 2014: cura venenos/doenças não mágicas, preserva doenças mágicas/maldições e impõe –4 em ataques/testes. 2024: retorna com todos os PV, fecha feridas e restaura partes ausentes, com penalidade em Testes de D20 e provação ao conjurador após 365 dias. |
| 12 | Ressurreição Verdadeira (*True Resurrection*) | 2014: alma livre/disposta e componente de água benta com diamantes. 2024: diamantes consumidos e cura de contágios mágicos, preservando criação de corpo e restauração de órgãos/membros. |

### Proteção automatizada e validação

- [x] Três helpers individuais adicionados para os lotes 10, 11 e 12.
- [x] Trinta registros 2014/2024 revisados; diferenças principais cobertas por assertions de CI.
- [x] Versão candidata atualizada para EDM2.0 v2.13 / versionCode 114.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Prismatic Wall 2024](https://www.dndbeyond.com/spells/2618898-prismatic-wall); [Rary's Telepathic Bond 2024](https://www.dndbeyond.com/spells/2618925-rarys-telepathic-bond); [True Resurrection 2014](https://www.dndbeyond.com/spells/2285-true-resurrection); [True Resurrection 2024](https://www.dndbeyond.com/spells/2619199-true-resurrection).

**Estado:** alterações e assertions na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.13 pendente. Auditoria integral e suplementos/reimpressões continuam abertos.

## Auditoria mecânica — lotes alfabéticos 13, 14 e 15 (12 de dezembro de 2026)

**Escopo:** quinze magias, com as versões 2014 e 2024 tratadas como registros independentes sempre que presentes no catálogo.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 13 | Santuário (*Sanctuary*) | Separados os gatilhos de encerramento e o procedimento de resistência do atacante; efeitos de área não são bloqueados. |
| 13 | Silêncio (*Silence*) | Confirmados raio de 6 m, bloqueio de som, imunidade a dano trovejante, condição Surdo e impedimento de componentes Verbais. |
| 13 | Sugestão (*Suggestion*) | Corrigidos componentes materiais e completados limite de palavras, atividade razoável, imunidade a Enfeitiçado, condições de término e interrupção por dano. |
| 13 | Sono (*Sleep*) | 2014 mantém reserva de 5d8 e prioridade por PV atuais; 2024 usa dois testes de Sabedoria, Incapacitado e depois Inconsciente, com Concentração. |
| 13 | Simulacro (*Simulacrum*) | Diferenciados componentes, restrições de progressão, descanso, recuperação de PV e destruição de cópias anteriores. |
| 14 | Semiplano (*Demiplane*) | Completados porta, sala extradimensional, acesso, desaparecimento da porta e permanência de criaturas/objetos no semiplano. |
| 14 | Símbolo (*Symbol*) | Detalhados suporte, limite de movimento do objeto, detecção, gatilhos, esfera após ativação e oito opções de efeito. |
| 14 | Sinal de Esperança (*Beacon of Hope*) | Confirmados alvos, Vantagem em testes de Sabedoria e contra a morte e cura máxima. |
| 14 | Sugestão em Massa (*Mass Suggestion*) | Confirmados até doze alvos, limite de 25 palavras, teste de Sabedoria, interrupção e progressão de duração sem Concentração. |
| 14 | Sentido da Besta (*Beast Sense*) | Explicitada a percepção pelos sentidos da Besta e a perda dos próprios sentidos enquanto a conexão é usada. |
| 15 | Servo Invisível (*Unseen Servant*) | Completados atributos básicos, limite de carga, incapacidade de atacar, tarefas simples e limite de distância. |
| 15 | Salto (*Jump*) | Separadas a triplicação da distância de salto em 2014 e a opção de salto de 9 m gastando 3 m de deslocamento em 2024. |
| 15 | Sexto Sentido (*Foresight*) | Confirmadas imunidade à Surpresa, Vantagem em ataques/testes e Desvantagem nos ataques contra o alvo; sem Concentração. |
| 15 | Santuário Particular de Mordenkainen (*Mordenkainen's Private Sanctum*) | Completadas as opções contra som, visão, Adivinhação, teletransporte e viagem planar, além da permanência após conjuração diária por 365 dias. |
| 15 | Vidência (*Scrying*) | Detalhados teste de Sabedoria, modificadores por conhecimento/conexão, sensor invisível, observação e imunidade de 24 horas após sucesso. |

### Proteção automatizada e validação

- [x] Três helpers independentes para os lotes 13, 14 e 15.
- [x] Assertions de CI para os 30 IDs/variantes e principais regras mecânicas.
- [x] Candidata preparada: EDM2.0 v2.14 / versionCode 115.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [SRD 5.1](https://media.dndbeyond.com/compendium-images/srd/5.1/SRD-OGL_V5.1.pdf); [SRD 5.2.1](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf).

**Estado:** código, documentação e assertions preparados na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.14 pendente. A auditoria integral da biblioteca, suplementos e reimpressões continua aberta.## 1. Contagem atual do catálogo estático

A verificação automatizada do workflow Android executa uma contagem de todos os construtores estáticos LibrarySpell, spell, sp, s e p no código-fonte.

| Prefixo do ID | Declarações |
|---|---:|
| 5e- | 361 |
| 55- | 375 |
| supp- | 300 |
| **Total** | **1.036** |

A auditoria encontrou **1.036 declarações e 1.036 IDs únicos**. Não há ID de magia declarado mais de uma vez no head atual. Magias personalizadas persistidas em armazenamento local não fazem parte desta contagem estática.

## 2. Duplicatas no código-fonte

**Estado atual: nenhuma duplicata de ID encontrada.**

A auditoria estática do workflow #1487 terminou sem IDs repetidos. A deduplicação em tempo de execução continua sendo mantida como proteção para entradas personalizadas/importadas, mas não há declarações redundantes no catálogo estático a remover nesta rodada.

Manter D&D 5e 2014 e D&D 5.5e 2024 independentes. Não tratar nomes semelhantes como duplicatas quando a edição, publicação ou regra for diferente.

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

O helper `withVerifiedSupplementData()` substitui as 215 frases de classe por mapeamentos específicos: 94 registros com o prefixo interno `supp-xge-` usam listas por classe; os outros 121 IDs recebem mapeamentos específicos de suplemento. O prefixo é um identificador legado do catálogo, não uma prova isolada do livro de origem. As sete rodadas preparadas até aqui corrigem a atribuição de fonte de 39 entradas para *Elemental Evil Player's Companion* (EEPC), incluindo magias reimpressas em *Xanathar's Guide to Everything*.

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

- PRs #3 a #9 integrados à branch `main`.
- Workflows **#289 a #294**: **sucesso**, com APK assinado, validação de assinatura e projeto-fonte empacotado.
- Compilação Kotlin e construção do APK assinado: sucesso.
- Verificação do APK e da assinatura: sucesso.
- Empacotamento e salvamento do APK e do projeto-fonte: sucesso.
- Não foi executado teste em dispositivo físico.

## 8. Próximas ações

1. Continuar a revisão individual das magias que ainda não têm regras mecânicas detalhadas; na `main`, após o lote 6, restam 22 das 89 pendências originais. O lote 7 em branch separada reduz o saldo projetado para 12.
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

Os campos detalhados agora registram, quando aplicável, áreas, dados de dano, testes, condições, deslocamentos, limites de criaturas, opções de efeito e formas de encerrar ou escapar. Na auditoria corrigida, o catálogo tinha 89 registros realmente sem mecânicas detalhadas (92 campos brutos vazios, dos quais três já eram cobertos por regras específicas no helper). Após o lote 1, restaram **72 entradas**. A revisão editorial completa continua pendente.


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

Após o lote 2, a varredura encontra **61 entradas restantes** das 89 pendências reais. Absorver Elementos fazia parte das pendências e recebeu regras individualizadas neste lote. A auditoria anterior havia subestimado o total inicial por não separar corretamente o campo `mechanics` do campo `higherLevels` em registros posicionais.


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

A auditoria estática confirma 94 registros no conjunto com identificador legado `supp-xge-`, 41 casos de regras individuais no helper e **52 entradas restantes** das 89 pendências originais. Não há casos duplicados entre as regras adicionadas e não foram encontrados campos obrigatórios literais vazios.

Fontes de referência consultadas:
- [Maximilian's Earthen Grasp — D&D Beyond](https://www.dndbeyond.com/spells/2392-maximilians-earthen-grasp)
- [Xanathar's Guide to Everything — D&D Beyond, artigo sobre magias](https://www.dndbeyond.com/posts/107-new-spells-appearing-in-d-ds-xanathars-guide-to-everything)
- [D&D Beyond — índice de magias com Toll the Dead e Word of Radiance](https://www.dndbeyond.com/spells?page=49)
- [D&D Beyond — artigo sobre alterações e incorporação de magias](https://www.dndbeyond.com/posts/1762-4-key-changes-to-spells-in-the-2024-players)

A mudança foi integrada à branch `main` pelo PR #6 (`e816b4c8883819bf82be009387ed7f4a493cc846`). O workflow #291 concluiu com sucesso, incluindo construção e assinatura do APK. Não há teste em dispositivo físico registrado.


## 12. Revisão editorial de magias — lote 4 (integrado)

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

A validação estática confirma 94 registros no grupo com identificador legado `supp-xge-`, 51 casos individuais de regras no helper, nenhum caso duplicado e nenhum campo obrigatório literal vazio. Após o lote 4, restavam **42 entradas** das 89 pendências iniciais. O PR #7 foi integrado e o workflow #292 concluiu com sucesso.


## 13. Revisão editorial de magias — lote 5 (integrado)

O quinto lote, preparado na branch `spell-mechanics-batch-05`, acrescenta regras mecânicas detalhadas a dez registros que estavam sem conteúdo no campo `mechanics` e amplia um registro que já continha apenas a observação de conjuração ritual:

- Dragão Ilusório (*Illusory Dragon*): medo, movimento do dragão, sopro, resistências da ilusão e formas de identificá-la.
- Metamorfose em Massa (*Mass Polymorph*): seleção de alvos, teste de resistência, limites de forma, PV temporários e condições de retorno.
- Meteoros Minúsculos de Melf (*Melf's Minute Meteors*): seis meteoros, lançamento em ação bônus e explosões individuais.
- Selvageria Primitiva (*Primal Savagery*): ataque mágico corpo a corpo e escalonamento do truque.
- Cárcere da Alma (*Soul Cage*): captura reativa e seis usos possíveis da alma.
- Escrita Celeste (*Skywrite*): descrição ampliada, ritual, duração, dispersão pelo vento e fonte EEPC/XGE.
- Transformação de Tenser (*Tenser's Transformation*): PV temporários, ataques, proficiências, restrição de magia e consequência ao terminar.
- Transmutar Rocha (*Transmute Rock*): transformação de pedra/lama, condições, dano e fuga.
- Muralha de Areia (*Wall of Sand*): dimensões, obscurecimento e custo de movimento.
- Muralha de Água (*Wall of Water*): dimensões, terreno difícil, interação com ataques à distância, fogo e frio.
- Ira da Natureza (*Wrath of Nature*): terreno, ataques de árvores, contenção por rochas e arremesso de pedra.

O lote corrige também a atribuição de fonte de cinco registros para *Elemental Evil Player's Companion* (EEPC), incluindo *Melf's Minute Meteors*, *Transmute Rock*, *Wall of Sand*, *Wall of Water* e *Skywrite* (reimpresso em XGE).

### Contagem corrigida do subconjunto acompanhado

A recontagem da biblioteca-base confirmou 94 magias com o prefixo interno legado `supp-xge-`. Destas, 92 tinham o campo `mechanics` bruto vazio; três já recebiam regras específicas por meio do helper anterior à auditoria, portanto o saldo inicial real era **89 pendências**, não 63. Os lotes preencheram 57 desses campos originalmente vazios (17 + 11 + 9 + 10 + 10), além de expandir duas fichas que já tinham uma nota parcial (`Ceremony` e `Skywrite`). O saldo após o lote 5 é **32 registros sem regras mecânicas individualizadas**.

A verificação estática do lote 5 confirmou 62 casos específicos no helper, sem duplicações e sem campos obrigatórios literais vazios. O PR #8 foi integrado à `main` e o workflow #293 concluiu com sucesso a compilação, assinatura e empacotamento do APK e do projeto-fonte. Não há teste em dispositivo físico registrado.


## 14. Revisão editorial de magias — lote 6 (em validação)

A sexta rodada, preparada na branch `spell-mechanics-batch-06`, acrescenta regras mecânicas detalhadas a dez magias que ainda estavam sem conteúdo no campo `mechanics`:

- Chama Escaldante de Aganazzar (*Aganazzar's Scorcher*): linha de fogo, teste de Destreza e dano.
- Ossos da Terra (*Bones of the Earth*): criação de pilares, interação com criaturas, resistência dos pilares, escombros e aprisionamento sob obstáculos.
- Catapulta (*Catapult*): objeto lançado, trajetória, teste de Destreza e dano ao objeto e ao impacto.
- Sesta Mágica (*Catnap*): criaturas voluntárias, inconsciência, interrupção do efeito e benefício de Descanso Curto.
- Causar Medo (*Cause Fear*): imunidades, teste de Sabedoria, condição Amedrontado e repetição do teste.
- Raio do Caos (*Chaos Bolt*): ataque mágico, tabela de tipos de dano e ricochete entre alvos.
- Enfeitiçar Monstro (*Charm Monster*): teste de Sabedoria, condição Enfeitiçado, duração e encerramento por dano.
- Coroa Estelar (*Crown of Stars*): sete orbes, ataques como ação bônus, dano radiante e emissão de luz.
- Dança Macabra (*Danse Macabre*): animação de cadáveres, bônus de ataque/dano e comando mental.
- Demônio da Poeira (*Dust Devil*): redemoinho, dano e empurrão, movimento como ação bônus e nuvem de detritos.

A fonte de Chama Escaldante de Aganazzar, Ossos da Terra e Demônio da Poeira foi corrigida para *Elemental Evil Player's Companion* (EEPC).

A verificação estática confirma 94 registros no conjunto legado `supp-xge-`, 72 casos específicos no helper, nenhum caso duplicado e nenhum campo obrigatório literal vazio. Após o lote 6, restavam **22 entradas** das 89 pendências reais. O PR #9 foi integrado e o workflow #294 concluiu com sucesso.

Fontes consultadas:
- [Aganazzar's Scorcher — D&D Beyond](https://www.dndbeyond.com/spells/2369-aganazzars-scorcher)
- [Bones of the Earth — D&D Beyond](https://www.dndbeyond.com/spells/2371-bones-of-the-earth)
- [Catapult — D&D Beyond](https://www.dndbeyond.com/spells/2372-catapult)
- [Dust Devil — D&D Beyond](https://www.dndbeyond.com/spells/2376-dust-devil)
- [Catnap — referência de regras](https://dnd5e.wikidot.com/spell:catnap)
- [Cause Fear — referência de regras](https://dnd5e.wikidot.com/spell:cause-fear)
- [Danse Macabre — referência de regras](https://dnd-5e.fandom.com/wiki/Danse_Macabre)
- [Crown of Stars — referência de regras](https://dnd-5e.wikidot.com/spell:crown-of-stars)


## 15. Revisão editorial de magias — lote 7 (em validação)

A sétima rodada, preparada na branch `spell-mechanics-batch-07`, acrescenta regras mecânicas individualizadas a dez magias:

- Tremor Terrestre (*Earth Tremor*): área, teste de Destreza, dano, queda e terreno difícil.
- Flagelo Elemental (*Elemental Bane*): tipo de dano escolhido, dano adicional por turno e perda de Resistência.
- Drenar Vitalidade (*Enervation*): dano inicial, drenagem sustentada, recuperação de PV e condições de encerramento.
- Terra em Erupção (*Erupting Earth*): cubo de terreno, dano, teste de Destreza e terreno difícil.
- Flechas Flamejantes (*Flame Arrows*): aljava, limite de 12 munições, dano extra e encerramento do efeito por munição após acerto ou erro.
- Faca de Gelo (*Ice Knife*): ataque à distância, dano perfurante e explosão de frio mesmo quando o ataque erra.
- Convocação Infernal (*Infernal Calling*): rubi material, invocação de diabo, iniciativa própria e tentativa de controle.
- Invulnerabilidade (*Invulnerability*): componente de adamantina consumido e imunidade a todo dano enquanto houver Concentração.
- Espinho Mental (*Mind Spike*): alcance correto de 18 m, dano psíquico e rastreamento do alvo.
- Dispersar (*Scatter*): até cinco alvos, resistência de Sabedoria e teleporte para espaços desocupados no chão ou em piso dentro de 36 m do conjurador.

Foram corrigidas as fontes de cinco registros para *Elemental Evil Player's Companion* (EEPC): Tremor Terrestre, Flagelo Elemental, Terra em Erupção, Flechas Flamejantes e Faca de Gelo. As cinco também aparecem em *Xanathar's Guide to Everything*.

A revisão mecânica também corrigiu condições importantes: Drenar Vitalidade termina se o conjurador usar sua ação para outra coisa; Flechas Flamejantes perde a magia em cada munição quando ela acerta ou erra; o componente de Invulnerabilidade é consumido; e Dispersar usa o conjurador como referência para a distância dos destinos.

A verificação estática confirma 94 registros no conjunto legado `supp-xge-`, 82 casos específicos no helper, sem duplicações e sem campos obrigatórios literais vazios ou marcadores TODO/TBD. Após este lote, restam **12 entradas** das 89 pendências reais. O build #294, após o PR #9, concluiu com sucesso; o lote 7 ainda depende de revisão de PR e compilação após integração.

Fontes consultadas:
- [Earth Tremor — D&D Beyond](https://www.dndbeyond.com/spells/2378-earth-tremor)
- [Elemental Bane — D&D Beyond](https://www.dndbeyond.com/spells/2379-elemental-bane)
- [Erupting Earth — D&D Beyond](https://www.dndbeyond.com/spells/2380-erupting-earth)
- [Flame Arrows — D&D Beyond](https://www.dndbeyond.com/spells/2381-flame-arrows)
- [Ice Knife — D&D Beyond](https://www.dndbeyond.com/spells/2384-ice-knife)
- [Mind Spike — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:mind-spike)
- [Enervation — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:enervation)
- [Scatter — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:scatter)
- [Invulnerability — Xanathar's Guide to Everything, referência 2014](https://www.dnd5e.wikidot.com/spell:invulnerability)


## 12. Revisão de regras contextuais e fechamento do subconjunto Xanathar — branch de trabalho

A branch `spell-contextual-rules-dec-2026`, baseada no lote 8, acrescenta uma revisão de consequências e limitações que não ficam claras em resumos curtos, além de completar os dois últimos registros XGE que ainda não tinham regras mecânicas individualizadas.

### Portão / Portal

Os quatro registros equivalentes (nomes localizados e aliases nas bibliotecas 5e/2014 e 5.5e/2024) agora esclarecem:

- A abertura tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem atravessa aparece no espaço desocupado mais próximo do outro lado.
- O portal pode ser orientado em qualquer direção e tem de 1,5 m a 6 m de diâmetro.
- Divindades e governantes planares podem impedir a abertura em sua presença ou domínio.
- Para trazer uma criatura, o conjurador precisa pronunciar seu nome exato; pseudônimo, título ou apelido não basta. Se ela estiver em outro plano, é trazida/transportada para o lado do conjurador.
- A criatura não fica sob controle do conjurador, não vira sua aliada automaticamente e não é obrigada a cooperar. Pode ir embora, atacar ou ajudar, conforme o Mestre decidir.

Também foi corrigida a lista de classes no registro legado de 2014: Bruxo foi removido, mantendo Clérigo, Feiticeiro e Mago.

### Esfera Vitriólica

O registro agora informa a esfera de 6 m de raio, o dano ácido inicial de 10d4 e o dano posterior de 5d4 no final do próximo turno da criatura que falhar no teste de Destreza. Em sucesso, a criatura sofre apenas metade do dano inicial e não recebe o dano posterior. A progressão em espaços superiores aumenta o dano inicial em 2d4 por nível acima do 4º.

### Muralha de Luz

O registro agora especifica dimensões e orientação da parede, bloqueio de linha de visão, passagem de criaturas e objetos, iluminação emitida, teste de Constituição e cegueira, dano por permanecer na área e o feixe disparado com uma ação. Cada disparo reduz o comprimento da parede em 3 m, mesmo que erre; quando o comprimento chega a zero, a magia termina. A progressão de níveis superiores foi ajustada para refletir o dano da magia, não apenas o feixe.

### Verificação estática desta branch

- 94 identificadores `supp-xge-` encontrados no catálogo.
- 94 casos correspondentes em `withVerifiedSupplementData()`.
- Todos os 94 casos atribuem uma regra própria ao campo `mechanics`.
- Nenhum identificador desse subconjunto ficou sem caso mecânico individualizado.

Esta verificação é estática e limitada ao subconjunto identificado por `supp-xge-`. Não comprova a cobertura integral dos demais suplementos, não substitui a revisão editorial de todas as fichas e não equivale a compilação ou teste no Android. A branch ainda aguarda validação CI.

Fontes de consulta para esta rodada:
- [D&D Beyond — Gate, regras de 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Gate, regras de 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Vitriolic Sphere](https://www.dndbeyond.com/spells/2404-vitriolic-sphere)
- [Xanathar's Guide to Everything — Wall of Light, referência da magia](https://dnd5e.wikidot.com/spell:wall-of-light)


## 13. Revisão adicional exclusiva de D&D 5.5e — regras de 2024

Esta rodada alterou somente registros da biblioteca 5.5e (identificadores `55-`). Nenhum registro da edição 5e/2014 foi modificado neste lote. A conferência comparou os resumos existentes com as descrições de magia do SRD 5.2.1 / Basic Rules 2024 do D&D Beyond.

### Registros corrigidos ou ampliados

- **Flecha Ácida (*Melf's Acid Arrow*):** remove o estômago de víbora dos componentes materiais, mantendo o pó de folha de ruibarbo. O resumo agora distingue acerto, dano posterior e erro, em que só ocorre metade do dano inicial.
- **Mensageiro Animal:** explicita a Besta Miúda visível, o teste de Carisma e a regra de que uma Besta com ND diferente de 0 é automaticamente bem-sucedida. O conjurador informa um local que já visitou, descreve o destinatário de modo geral e transmite até 25 palavras. Corrige a distância diária para cerca de 40 km a pé ou 80 km voando; a Besta só retorna ao ponto de conjuração quando não consegue chegar antes do fim da magia.
- **Queda Suave:** explicita o gatilho de reação quando você ou uma criatura visível a até 18 m cai e o limite de até cinco criaturas protegidas.
- **Convocar Familiar (*Find Familiar*):** corrige o componente para incenso aceso no valor de 10 PO ou mais, consumido. Completa tipos de criatura, formas possíveis, iniciativa própria, condição de aliado, proibição de ataques, conexão telepática, uso dos sentidos, entrega de magias de toque com Reação e regras de dispensar/reaparecer.
- **Forma Gasosa:** corrige o componente para gaze; substitui a descrição antiga de Resistência a dano não mágico por Resistência a dano Contundente, Perfurante e Cortante; registra Imunidade à condição Caído, Vantagem em testes de resistência (não testes de atributo), pairar, ocupar o espaço de outra criatura, interação com líquidos, limitações de fala/objetos/ataques/magias e encerramento ao chegar a 0 PV ou usar ação Mágica. Inclui a progressão que permite uma criatura adicional por nível do espaço acima do 3º.
- **Respingos Ácidos (*Acid Splash*):** substitui a seleção antiga de uma ou duas criaturas por uma esfera de 1,5 m de raio centrada em um ponto no alcance. Todas as criaturas na esfera fazem seu próprio teste de Destreza.
- **Círculo da Morte:** mantém o dano 2024 de 8d8 necrótico e progressão de +2d8 por espaço acima do 6º nos dois registros duplicados 5.5e; remove o valor legado de 8d6 que ainda aparecia em uma dessas entradas e explicita a resistência de Constituição.

### Resultado da varredura

A varredura estática anterior havia encontrado três entradas 5.5e sem conteúdo mecânico explícito no campo próprio: Respingos Ácidos e duas declarações redundantes de Círculo da Morte. As três receberam regras explícitas ou correção de regra nesta rodada. Outros registros desta rodada tinham campo mecânico preenchido, mas continham detalhes de 2014 incompletos ou incorretos para a edição 2024; esses também foram corrigidos.

A revisão foi limitada às fichas identificadas nesta rodada. Ela não comprova que todas as 566 magias únicas da 5.5e estejam editorialmente perfeitas, nem substitui a validação CI e testes na aplicação.

Fonte principal consultada:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1 e diferenças em relação ao SRD 5.1](https://www.dndbeyond.com/srd)

## 14. Revisão adicional exclusiva de D&D 5.5e — regras contextuais

Esta rodada alterou somente seis registros com IDs `55-`; não modificou fichas da edição 2014. Os resumos foram comparados com as descrições do SRD 5.2.1 / Basic Rules 2024.

- **Marca do Caçador (*Hunter's Mark*):** corrige o dano adicional para 1d6 de Força sempre que o conjurador acerta o alvo com uma jogada de ataque, sem restringir a ataques com arma. Mantém a Vantagem em Percepção e Sobrevivência para encontrá-lo e o redirecionamento da marca após o alvo cair a 0 PV.
- **Imagem Espelhada (*Mirror Image*):** substitui a regra vaga por três duplicatas e o procedimento de 1d6 por duplicata restante; resultado 3 ou maior desvia o acerto para uma cópia, que é destruída. Registra que as cópias ignoram outros danos e efeitos e que Cego, Percepção às Cegas e Visão Verdadeira anulam a proteção.
- **Esfera Flamejante (*Flaming Sphere*):** corrige o componente material para uma bola de cera e a área para 1,5 m de diâmetro, não raio. Inclui o teste ao terminar o turno próximo, colisão com espaço ocupado, interrupção do movimento, transposição de barreiras/vãos, ignição de objetos não vestidos ou carregados e iluminação emitida.
- **Raio Lunar (*Moonbeam*):** remove a Desvantagem indevida para metamorfos. Acrescenta o teste quando o cilindro aparece ou se move sobre uma criatura, o retorno de formas transformadas à forma verdadeira em falha, a restrição de transformação enquanto dentro da área e o limite de uma resistência por criatura por turno.
- **Padrão Hipnótico (*Hypnotic Pattern*):** corrige o material para uma pitada de confete e explicita que somente criaturas na área capazes de ver o padrão fazem o teste; em falha ficam Enfeitiçadas e Incapacitadas, com deslocamento 0.
- **Medo (*Fear*):** corrige o componente material para uma pena branca e explicita que a criatura usa Disparada e se afasta em cada turno, exceto quando não há para onde ir; a repetição do teste ocorre quando termina o turno sem linha de visão para o conjurador.

Esta rodada não altera o catálogo 2014 e não cria ainda a distribuição opcional da biblioteca. A implementação de download, armazenamento offline, atualização e remoção do pacote permanece uma tarefa arquitetural separada.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 15. Terceira rodada de revisão exclusiva da 5.5e

Esta rodada alterou oito registros com IDs `55-`, sempre com base nas regras de 2024 do SRD 5.2.1. Nenhum registro 2014 foi modificado.

- **Comando:** corrige a duração para Instantânea, inclui Bardo na lista de classes e detalha os cinco comandos e seus efeitos no próximo turno.
- **Santuário:** atualiza o gatilho para jogadas de ataque e magias que causam dano, preserva a exceção para efeitos de área, explicita que cada atacante só faz um teste por turno e mantém a condição de término quando o protegido faz uma jogada de ataque, conjura uma magia ou causa dano.
- **Passos Largos (*Longstrider*):** inclui Bardo na lista de classes e adiciona a progressão que permite atingir uma criatura adicional por nível do espaço acima do 1º.
- **Passos sem Pegadas (*Pass without Trace*):** corrige o componente material para cinzas de visco queimado e descreve a Emanação de 9 m; o benefício de +10 em Furtividade e a ausência de rastros só se aplicam enquanto as criaturas escolhidas estiverem na aura. Remove a imunidade ampla a rastreamento não mágico, que não consta no texto 2024.
- **Localizar Objeto:** inclui Paladino entre as classes; acrescenta a direção de movimento do objeto, as condições para localizar um objeto específico ou o mais próximo de um tipo e a regra de bloqueio por qualquer espessura de chumbo no caminho direto.
- **Muralha de Vento:** substitui a versão reduzida por suas regras 2024: parede em trajeto contínuo pelo solo, teste de Força e 4d8 de dano contundente quando surge, além das regras para gases, criaturas voadoras, objetos, materiais leves, projéteis comuns e criaturas em forma gasosa.
- **Caminhar Sobre as Águas:** remove o efeito legado que elevava automaticamente criaturas submersas. Explicita o movimento sobre superfícies líquidas, o dano de calor ao atravessar lava, a ação bônus para entrar no líquido ou retornar à superfície e a interação quando o alvo cai.
- **Vínculo Planar:** completa a exigência de permanecer no alcance durante toda a conjuração, a duração estendida de magias de invocação/criação, o comportamento de criaturas hostis, o retorno após cumprir ordens e as durações de espaços de 6º a 9º círculo.

A validação desta rodada é estática, por conferência dos oito registros e dos campos alterados. A compilação CI e os testes no aplicativo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 16. Quarta rodada de revisão exclusiva da 5.5e

Esta rodada revisou seis registros com IDs 55- em comparação com as descrições de 2024 do SRD 5.2.1. Nenhuma ficha 2014 foi alterada.

- **Escuridão:** inclui a opção de conjurar sobre um objeto que não esteja sendo vestido ou carregado, a Emanação de 4,5 m, o bloqueio ao cobrir o objeto com algo opaco e a interação com Luz Plena/Penumbra criadas por magias de 2º círculo ou inferior. Remove a regra herdada de espalhar-se ao redor de esquinas.
- **Visão no Escuro:** corrige o componente material para cenoura seca e o alcance para 45 m.
- **Luz do Dia:** acrescenta a opção de conjurar sobre objeto, a Emanação de 18 m e o bloqueio da luz ao cobrir o objeto com algo opaco; mantém a interação com Escuridão de 3º círculo ou inferior.
- **Sugestão:** acrescenta o limite de 25 palavras e explicita que o alvo precisa ouvir e compreender a sugestão, que deve parecer possível e não causar dano óbvio ao alvo ou a seus aliados.
- **Encontrar Montaria:** completa as regras de montaria controlada, iniciativa, desaparecimento, telepatia, Vínculo Vital, estatísticas do bloco, Pancada Sobrenatural e ações especiais conforme o tipo Celestial, Feérico ou Corruptor.
- **Muralha de Fogo:** acrescenta o teste inicial quando a muralha aparece, a opacidade, os gatilhos completos de dano e a progressão de +1d8 por espaço acima do 4º.

A validação foi estática, por conferência dos seis registros e de seus campos. Compilação CI e testes em dispositivo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 17. Quinta rodada de revisão exclusiva da 5.5e

Esta rodada revisou cinco registros com IDs 55- e corrigiu Santuário após conferência final direta do texto 2024. Nenhuma ficha 2014 foi alterada.

- **Contramágica:** completa o requisito de ver uma criatura a até 18 m conjurando magia com componente Verbal, Somático ou Material. Em falha no teste de Constituição, a magia se dissipa, a ação/ação bônus/Reação usada é desperdiçada, mas o espaço de magia não é gasto.
- **Convocar Familiar:** acrescenta a regra de familiar único. Conjurar novamente enquanto já possui um familiar faz com que ele assuma outra forma elegível, em vez de criar um segundo familiar.
- **Encontrar Montaria:** acrescenta telepatia de 1,6 km, Vínculo Vital, estatísticas, deslocamentos, ataque e traços/ações especiais do bloco Montaria Sobrenatural.
- **Animar Mortos:** detalha o comando mental como ação bônus, alcance de 18 m, comando simultâneo de múltiplos mortos-vivos, comportamento quando não recebem ordens, controle de 24 horas e manutenção do controle sobre até quatro criaturas.
- **Animar Objetos:** substitui a regra antiga de quantidade fixa por limite baseado no modificador de conjuração e no tamanho dos objetos; inclui requisitos de alvo, bloco de estatísticas, iniciativa, comando, comportamento sem ordem, reversão a objeto ao chegar a 0 PV e progressão do dano.
- **Santuário:** a conferência direta do SRD 5.2.1 confirmou que a magia termina se o protegido fizer uma jogada de ataque, conjurar uma magia ou causar dano. A ficha também passa a explicitar que cada criatura só faz o teste de resistência uma vez por turno. A exceção para efeitos de área permanece.

A validação estática conferiu os seis registros e confirmou que as alterações estão limitadas a IDs 55-. A compilação CI e os testes funcionais no aplicativo continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Basic Rules 2024, Spell Descriptions (SRD 5.2.1)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — SRD v5.2.1](https://www.dndbeyond.com/srd)


## 18. Sexta rodada de revisão exclusiva da 5.5e — conjurações

A revisão comparou cinco registros de conjuração com o SRD 5.2.1 e manteve todas as alterações em IDs `55-`.

- **Conjurar Animais:** as duas declarações duplicadas recebem as regras de 2024: a matilha espectral pode mover-se até 9 m quando o conjurador se move; dano cortante de 3d10 com teste de Destreza nos gatilhos de proximidade e limite de uma resistência por criatura por turno.
- **Conjurar Elemental:** as duas declarações duplicadas passam a usar o dano e a condição Contido no teste inicial, a repetição no início do turno da criatura e o dano adicional de 4d8 quando falha novamente. Um sucesso não causa dano nem aplica Contido. A progressão é +2d8 por nível de espaço acima do 5º.
- **Conjurar Elementais Menores:** corrige a progressão para +2d8 por nível de espaço acima do 4º.
- **Conjurar Celestial:** substitui a entrada resumida pela coluna de luz de 3 m de raio e 12 m de altura, com escolha entre cura de 4d12 + modificador ou dano radiante de 6d12, movimento da coluna e limite de uma aplicação por criatura por turno.
- **Conjurar Feérico:** adiciona a magia 2024 que ainda não estava cadastrada: espírito Médio do Feywild, ataque mágico corpo a corpo, 3d12 + modificador de conjuração de dano psíquico, condição Amedrontado e teleporte com ataque como ação bônus; progressão de +2d12 por espaço acima do 6º.

A conferência estática confirmou que as duas fichas duplicadas de Conjurar Animais e Conjurar Elemental foram atualizadas. Não foram alteradas fichas 2014. A compilação CI e o teste no Android continuam pendentes.

Fontes consultadas:
- [D&D Beyond — Conjure Animals e Conjure Celestial](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Conjure Elemental, Conjure Fey e Conjure Minor Elementals](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 19. Sétima rodada de revisão exclusiva da 5.5e — controle e áreas persistentes

Esta rodada revisou seis registros com IDs `55-` em comparação com o SRD 5.2.1. Nenhuma ficha 2014 foi alterada.

- **Compulsão:** detalha o encanto inicial, a escolha de direção horizontal como ação bônus, o movimento pelo trajeto mais seguro e o novo teste de Sabedoria após o deslocamento.
- **Tentáculos Negros:** corrige o teste para Força, o dano de 3d6 contundente na falha e a condição Contido; detalha os gatilhos de entrada/início e término do turno, o limite de uma resistência por turno e a fuga com Força (Atletismo). As duas declarações duplicadas foram atualizadas.
- **Névoa Mortal:** completa a esfera de 6 m de raio, o teste de Constituição com metade do dano em sucesso, a regra de apenas uma resistência por criatura por turno, o deslocamento de 3 m para longe do conjurador no início dos turnos e a dispersão por vento forte; inclui +1d8 por espaço acima do 5º.
- **Dominar Monstro e Dominar Pessoa:** atualiza as duas declarações duplicadas de Dominar Monstro e a ficha de Dominar Pessoa com o comando para usar uma Reação, que também consome a Reação do conjurador. Dominar Monstro recebe ainda o aumento de duração para até 8 horas com espaço de 9º círculo.

A checagem estática conferiu as dez declarações envolvidas, incluindo os duplicados. A validação ainda não equivale à compilação do projeto ou a teste funcional no dispositivo.

Fontes consultadas:
- [D&D Beyond — Compulsion e Evard's Black Tentacles](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Cloudkill](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Dominate Monster e Dominate Person](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 20. Oitava rodada de revisão exclusiva da 5.5e — magias de alto círculo

Esta rodada revisou seis registros de D&D 5.5e e comparou os resumos com o SRD 5.2.1. Nenhuma ficha da edição 2014 foi modificada.

- **Globo de Invulnerabilidade:** especifica a Emanação imóvel de 3 m, que magias de 5º círculo ou inferior conjuradas de fora não afetam criaturas/objetos na área e que a região é excluída de áreas de efeito. Completa a progressão: cada nível do espaço acima do 6º bloqueia um círculo adicional.
- **Desintegrar:** atualiza as duas declarações duplicadas. Detalha o teste de Destreza, o dano 10d6 + 40, a desintegração do alvo e de itens não mágicos quando reduzido a 0 PV, a possibilidade de retorno apenas por Ressurreição Verdadeira ou Desejo, a destruição automática de objetos Grandes ou menores e a destruição de uma porção de 3 m cúbicos de objetos Enormes ou maiores.
- **Inverter a Gravidade:** atualiza as duas declarações duplicadas. Explica a queda para cima, o impacto em tetos/objetos ancorados, a suspensão no topo do cilindro e a queda de retorno ao fim da magia.
- **Jaula de Força:** detalha a diferença entre jaula e caixa sólida, dimensões, barras, criaturas parcialmente dentro, bloqueio de matéria/magias na caixa, teste de Carisma para teleporte/viagem planar, bloqueio do Plano Etéreo e imunidade a Dissipar Magia.
- **Tempestade de Fogo:** remove uma restrição antiga sobre estruturas que não consta na regra 2024. Mantém até dez cubos contíguos, teste de Destreza, dano de 7d10 e ignição de objetos inflamáveis que não estejam sendo vestidos ou carregados.
- **Terremoto:** atualiza as duas declarações duplicadas. Completa os testes recorrentes no momento da conjuração e ao fim dos turnos, as fissuras 1d6, a queda nelas, o dano periódico a estruturas, o colapso e o teste para escapar de escombros.

A conferência estática verificou os seis registros e as duplicatas de Desintegrar, Inverter a Gravidade e Terremoto. Não houve build CI nem teste dentro do Android nesta rodada.

Fontes consultadas:
- [D&D Beyond — Globe of Invulnerability e Disintegrate](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Reverse Gravity, Forcecage e Fire Storm](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Earthquake](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)



## 21. Revisão de nomes em português e preenchimento de fichas incompletas

Esta rodada padroniza os nomes de magias do SRD 5.1/5.2.1 pela correspondência inglês–português do glossário de magias do Pocket DM. O próprio glossário identifica a tradução e a curadoria como trabalho do Pocket DM; ele usa os títulos ingleses do SRD 5.1/5.2 sob CC BY 4.0. Portanto, os termos em português foram adotados como referência editorial consistente, não apresentados como tradução oficial da Wizards of the Coast. A biblioteca mantém 2014 e 2024 em registros separados; a padronização não funde regras entre edições.

### Correções de nomenclatura

- Corrigidos nomes que usavam uma tradução literal ou um rótulo antigo, incluindo **Escudo**, **Toque Necrótico**, **Luzes Dançantes**, **Prestidigitação Arcana**, **Retirada Acelerada**, **Vitalidade Vazia**, **Aprimorar Atributo**, **Passos Largos**, **Passo Sem Rastro**, **Pele-Casca**, **Escudo Ardente**, **Paralisar Pessoa**, **Paralisar Monstro**, **Reflexos**, **Nevasca**, **Destruição Divina**, **Destruição Radiante**, **Destruição Cauterizante**, **Mau Olhado**, **Palavra de Regresso**, **Dança Irresistível**, **Cárcere de Energia**, **Muralha de Energia**, **Moléstia**, **Reencarnar**, **Invocar Animais**, **Invocar Elemental** e **Invocar Feérico**.
- Os 15 registros de D&D Beyond Drops receberam traduções editoriais em português. Como esses títulos não constam do glossário SRD consultado, as versões PT-BR foram criadas editorialmente e não são apresentadas como traduções oficiais; o nome original em inglês foi preservado em `englishName`, aparece como subtítulo e continua pesquisável.
- Os nomes em inglês dos registros padronizados também ficam guardados em `englishName`; a busca do aplicativo aceita português e inglês sem alterar o identificador persistente da magia.

### Fichas completadas

- Cinco magias da biblioteca 2014 que tinham nível, alcance, área, dano e/ou salvaguarda, mas não tinham regras contextualizadas no campo `mechanics`, receberam a descrição de gatilhos, alvos, consequências, objetos afetados e progressões: **Repreensão Diabólica**, **Círculo da Morte**, **Tempestade de Fogo**, **Nuvem Incendiária** e **Chuva de Meteoros**.
- Na 5.5e, **Porta Dimensional** passou a expor separadamente o dano de força por chegada em espaço ocupado; **Sonho** agora separa salvaguarda e dano psíquico; **Danação** expõe a opção de dano adicional; **Cárcere de Energia** informa a salvaguarda de Carisma para escapar por teleporte; e **Convocar Montaria** expõe o ataque e o dano da Montaria Sobrenatural em campos próprios.

### Verificação e fontes

- A biblioteca conserva os IDs e os registros duplicados para não alterar referências salvas; a normalização é aplicada antes da deduplicação de exibição.
- Glossário inglês–português do SRD: https://pocketdm.com.br/glossario/magias
- Regras 2014: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells
- Regras 2024: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions
- SRD e licença: https://www.dndbeyond.com/srd
- As traduções dos 15 D&D Beyond Drops são editoriais, não oficiais; o original permanece pesquisável.

### Ajustes nominais adicionais após conferência do glossário

A segunda varredura acrescentou mais 24 aliases canônicos, chegando a 160 registros com nome PT-BR e título original em inglês. Foram corrigidos, entre outros: **Esquentar Metal**, **Tempestade Glacial**, **Lendas e Histórias**, **Identificar**, **Turvar**, **Remeter**, **Terreno Alucinatório**, **Aprimorar Atributo**, **Vínculo Telepático**, **De Carne para Pedra**, **Encontrar Armadilhas**, **Nevasca**, **Despedaçar**, **Suplício**, **Moléstia** e **Dominar Fera**.

O verbete de **Sonho** também passou a explicar a espera até o alvo dormir, a condição do mensageiro em transe, a conversa e a lembrança do sonho, o encerramento voluntário e o limite de dez palavras da mensagem aterrorizante.
- A falha do build #299 apontou três chamadas a `s(...)` no lote inicial, apesar de o helper local naquele bloco se chamar `sp(...)`. As três chamadas foram ajustadas; a compilação CI após a revisão ainda precisa confirmar a correção.

## Décima rodada — correção de compilação e aliases 5.5e

A falha do workflow #301 foi rastreada até três registros da edição 2024: **Animar Objetos**, **Animar Mortos** e **Convocar Montaria**. Eles chamavam o helper local com os nomes de parâmetros `rules` e `up`, mas esse helper declara `mechanics` e `higher`. Os argumentos foram alinhados à assinatura Kotlin; não foi necessário alterar o workflow para contornar a compilação.

A ficha de **Animar Objetos** agora explicita, além de CA, PV e ataque já estruturados, as imunidades a dano de veneno e psíquico, as cinco imunidades a condições, Percepção às Cegas de 9 m, Percepção passiva 6, idiomas compreendidos e os seis valores de atributo do Constructo Animado. Esses detalhes foram conferidos com o SRD 5.2.1 de 2024.

Foram acrescentados 30 pares canônicos de nome inglês e nome PT-BR para registros 5.5e, preservando os IDs e habilitando a pesquisa pelos dois idiomas. Entre os títulos conferidos estão **Turvar** (Blur), **Identificar** (Identify), **Escudo Ardente** (Fire Shield), **Convocar Montaria** (Find Steed), **Animar Objetos** (Animate Objects) e **Animar Mortos** (Animate Dead). O total acumulado do mapa de nomes/aliases passou de 160 para **190**.

O glossário do Pocket DM é uma referência editorial em português para os títulos do SRD, não uma alegação de que todas as escolhas sejam traduções oficialmente licenciadas. As mecânicas dos três registros foram comparadas com as descrições oficiais em inglês do SRD 5.2.1: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions. A compilação Android da nova versão ainda precisa ser confirmada pelo workflow após a integração.


## Décima primeira rodada — Identificar (2024)

O registro **Identificar** da 5.5e foi cotejado com a descrição do SRD 5.2.1. O componente material foi corrigido para uma pérola que vale 100 PO ou mais; a pena de coruja pertence ao registro antigo e foi removida desta ficha 2024. A regra agora especifica que o objeto deve ser tocado durante toda a conjuração, revela propriedades, uso, necessidade de Sintonização, cargas, magias em andamento e o nome da magia que criou o item. Ao tocar uma criatura durante toda a conjuração, a magia revela quais magias a afetam.

Fonte mecânica oficial (SRD 5.2.1, inglês): https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions. A forma PT-BR **Identificar** segue o glossário SRD do Pocket DM: https://pocketdm.com.br/magias.


## 22. Décima segunda rodada — revisão de regras e campos estruturados 5.5e

Esta rodada corrige três fichas de D&D 5.5e após comparação com o SRD 5.2.1. Nenhum registro 2014 foi alterado.

- **Aprimorar Atributo (*Enhance Ability*):** remove Constituição da lista de atributos elegíveis e remove os 2d6 PV temporários, que não fazem parte da magia de 2024. A lista de classes passa a incluir Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro e Mago. A progressão agora permite atingir uma criatura adicional por nível do espaço acima do 2º, podendo escolher um atributo diferente para cada alvo.
- **Aumentar/Reduzir (*Enlarge/Reduce*):** corrige as classes para Bardo, Druida, Feiticeiro e Mago. A ficha esclarece que o objeto alvo não pode estar sendo vestido ou carregado, que itens carregados acompanham a mudança de tamanho, e que itens soltos, armas arremessadas e munições retornam ao tamanho normal nos gatilhos descritos. Aumentar e Reduzir mudam o alvo em uma categoria de tamanho; a magia afeta ataques com armas e Ataques Desarmados, com +1d4 ou -1d4 (mínimo 1). O dano agora também aparece no campo estruturado.
- **Banquete de Heróis (*Heroes' Feast*):** corrige a lista de classes para Bardo, Clérigo e Druida, o alcance para Pessoal e a área para um cubo desocupado de 3 m adjacente ao conjurador. Substitui os benefícios herdados de 2014 pelos efeitos 2024: Resistência a dano de veneno, Imunidade às condições Amedrontado e Envenenado, aumento de 2d10 no máximo de PV e recuperação dos mesmos PV. O campo estruturado de PV foi preenchido.
- Os três registros mantêm os identificadores internos; **Banquete de Heróis** e **Aumentar/Reduzir** passam a ter pares inglês/PT-BR pesquisáveis.

Fontes mecânicas oficiais (SRD 5.2.1): [Enhance Ability e Enlarge/Reduce](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Heroes' Feast](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). Referência editorial para os títulos em português: [Pocket DM](https://pocketdm.com.br/magias).

A conferência estática confirma que as fichas mantêm os IDs e se limitam à 5.5e. A compilação Android, assinatura e geração dos artefatos da v1.99 ainda dependem da integração e execução do workflow.


## 23. Revisão editorial e nomenclatura suplementar — 9 de dezembro de 2026

**Base de comparação:** branch `main`, EDM2.0 v1.99 / versionCode 100. O workflow #305 da base terminou com sucesso. As alterações desta rodada estão isoladas na branch `fix/spell-library-content-audit-2026-12-09` e ainda dependem de integração e novo build.

### Regras mecânicas acrescentadas

Foi criado `withCompletedSupplementMechanics()`, aplicado ao catálogo antes da deduplicação de exibição. A rotina acrescenta resumos mecânicos individualizados a 20 registros de *Arcana Unleashed*:

- Aura de Evasão (*Aura of Evasion*): emanação, Vantagem em salvaguardas de Destreza e efeitos em sucesso/falha.
- Detonar (*Detonate*): salvaguarda inicial, explosão secundária e consequência quando o alvo morre na primeira explosão.
- Distância Distorcida (*Distorted Distance*): esfera de 18 m, teste de Inteligência, terreno difícil e benefício alternativo para aliados.
- Percepção Fraturada (*Fractured Awareness*): dano psíquico, penalidade em testes de d20 e repetição da salvaguarda.
- Anel Relampejante (*Lightning Ring*): emanação de 3 m, gatilhos de dano e feixe de 18 m.
- Momento de Presciência (*Moment of Prescience*): gatilhos para transformar um acerto inimigo em 1 ou uma falha própria em 20.
- Lucubração de Mordenkainen (*Mordenkainen's Lucubration*): recuperação limitada de espaços de magia.
- Lanterna Espiritual (*Spirit Lantern*): coleta e consumo de fragmentos de alma para efeitos diferentes.
- Invocar Dinossauro (*Summon Dinosaur*): formas disponíveis e comando da criatura.
- Lamento da Banshee (*Wail of the Banshee*): limite de alvos, dano, surdez e efeito letal contra criaturas enfraquecidas.
- Ondas de Exaustão (*Waves of Exhaustion*): cone recorrente, limite de 4 níveis e remoção dos níveis concedidos quando a magia termina.
- Instilar Dúvida (*Inflict Doubt*): penalidade a testes de d20 sem dano.
- Sesta Mágica (*Catnap*), Drenar Vitalidade (*Enervation*), Dragão Ilusório (*Illusory Dragon*), Invulnerabilidade (*Invulnerability*), Inundação de Energia Negativa (*Negative Energy Flood*) e Murchar e Florescer (*Wither and Bloom*): regras detalhadas ou recuperação de informações mecânicas já publicadas para as mesmas magias em outras fontes.
- Palavra de Poder: Dor (*Power Word Pain*) e Fixar (*Transfix*): dano de força e condição Enfeitiçado com salvaguardas e gatilhos; efeitos de aproximação e dano psíquico.

A revisão usa como referência o material oficial de *Arcana Unleashed* e o artigo de D&D Beyond sobre magias de alto círculo. As sínteses em português são resumos próprios; não substituem a leitura do texto integral da fonte. Referências: [D&D Beyond — Arcana Unleashed](https://www.dndbeyond.com/sources/dnd/au) e [Master the Weave: 12 New High-Level Spells from Arcana Unleashed](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from).

### Normalização dos nomes

O mapa `canonicalPtBrSpellNames` passa a conter **291 pares de nome inglês e nome PT-BR**. Foram acrescentadas equivalências para os registros de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn*, além de correções de termos do SRD nas duas edições, preservando IDs e aliases pesquisáveis.

Entre os ajustes relevantes estão Celeridade (*Haste*), Contramagia (*Counterspell*), Convocar Relâmpagos (*Call Lightning*), Círculo de Teleporte (*Teleportation Circle*), Âncora Planar (*Planar Binding*), Portal (*Gate*), Transição Planar (*Plane Shift*), Forma Etérea (*Etherealness*), Rajada Prismática (*Prismatic Spray*), Inverter a Gravidade (*Reverse Gravity*), Bolha Ácida (*Acid Splash*), Leque Cromático (*Color Spray*), Chuva de Meteoros (*Meteor Swarm*), Névoa Mortal (*Cloudkill*), Malogro (*Blight*) e Muralha de Energia (*Wall of Force*).

A referência de nomenclatura é o glossário comunitário/editorial do Pocket DM; esses títulos em português não são apresentados como traduções oficiais licenciadas pela Wizards of the Coast. Os nomes originais continuam disponíveis para pesquisa. Referência: [Pocket DM — Glossário de Magias](https://pocketdm.com.br/magias).

### Limite de cobertura desta rodada

O catálogo contém 33 declarações de *Arcana Unleashed* e 19 de *Forgotten Realms: Heroes of Faerûn*. Esta rodada acrescenta 20 regras próprias em *Arcana Unleashed* e pares inglês/PT-BR para os dois conjuntos. Permanecem declarações suplementares sem regra própria individualizada, especialmente em *Forgotten Realms: Heroes of Faerûn*. Algumas podem herdar campos de outra declaração da mesma magia durante a deduplicação; isso não substitui a comparação individual com a fonte original.

Os 215 marcadores genéricos de classes e as 92 instruções genéricas de níveis superiores continuam cobertos pelos mapeamentos existentes. A cobertura integral dos suplementos e a remoção dos duplicados na fonte Kotlin continuam pendentes.

### Validação

- A alteração foi preparada em `fix/spell-library-content-audit-2026-12-09`, sem modificar a `main` nesta etapa.
- O workflow #305 da `main` anterior passou; ainda é necessário executar a CI desta atualização depois da integração.
- Ainda não há confirmação de teste funcional em dispositivo físico ou emulador.


### Ajustes de versões reimpressas em Arcana Unleashed

A revisão também substitui regras herdadas de edições anteriores quando o suplemento apresenta mudanças específicas para 2024:

- **Drenar Vitalidade (*Enervation*):** dano inicial de 6d8 necrótico; nas rodadas seguintes, o conjurador pode usar uma Ação Bônus para causar 2d8 automaticamente, sem nova salvaguarda. A cura do conjurador continua sendo metade do dano causado.
- **Inundação de Energia Negativa (*Negative Energy Flood*):** 3d10 + 25 de dano necrótico em falha na salvaguarda de Constituição, metade em sucesso; Mortos-vivos recebem 3d10 PV temporários. Um Humanoide morto pelo efeito se ergue como Zumbi por 24 horas.
- **Murchar e Florescer (*Wither and Bloom*):** dano atualizado para 3d6 necrótico e salvaguarda de Constituição; uma criatura na área pode gastar um Dado de Vida para recuperar PV.
- **Palavra de Poder: Dor (*Power Word Pain*):** o dano de força é aplicado mesmo a criaturas acima de 100 PV; a condição Enfeitiçado e as penalidades adicionais dependem do limite de PV.

Esses valores foram conferidos com referências de regras da edição 2024 para *Arcana Unleashed*. As páginas de referência de terceiros não substituem a fonte licenciada; os resumos permanecem sujeitos a revisão editorial direta contra o livro. Referências de apoio: [Enervation — D20Hero](https://d20hero.online/2024/spells/enervation/), [Wither and Bloom — D20Hero](https://d20hero.online/2024/spells/wither-and-bloom/), [Negative Energy Flood — D&D 2024](https://dnd2024.wikidot.com/spell:negative-energy-flood) e [Power Word Pain — D20Hero](https://d20hero.online/2024/spells/power-word-pain/).


## 24. Revisão individual de Tasha's Cauldron of Everything — 9 de dezembro de 2026

Esta rodada cobre as **21 entradas identificadas no catálogo com prefixo `supp-tce-`**. Cada uma recebeu uma regra mecânica individual no helper, sem alterar os registros da biblioteca 2014 nem dados personalizados.

### Magias cotejadas

- **Lâmina do Desastre** (*Blade of Disaster*): dois ataques mágicos por ativação, dano de força, crítico com 18–20, dano crítico adicional, reposicionamento e passagem por barreiras.
- **Lâmina Trovejante** (*Booming Blade*): ataque com arma, gatilho de movimento voluntário e progressão por nível de personagem.
- **Sonho do Véu Azul** (*Dream of the Blue Veil*): participantes voluntários, inconsciência, requisito do mundo de destino, transporte e interrupção por dano.
- **Lâmina de Chama Verde** (*Green-Flame Blade*): ataque principal, salto de fogo e progressão do dano nos dois alvos.
- **Fortaleza Intelectual** (*Intellect Fortress*): resistência psíquica, Vantagem nas três salvaguardas mentais e alvos adicionais por espaço.
- **Isca Relampejante** (*Lightning Lure*): salvaguarda de Força, puxão, distância necessária para causar dano e progressão do truque.
- **Farpas Mentais** (*Mind Sliver*): salvaguarda de Inteligência, dano psíquico, penalidade de 1d4 na próxima salvaguarda e progressão.
- **Sudário Espiritual** (*Spirit Shroud*): tipos de dano, distância, bloqueio de recuperação de PV, redução de deslocamento e escalonamento.
- **Invocar Aberração** (*Summon Aberration*): formas Observador, Slaad e Criatura Estelar; comando, iniciativa, desaparecimento e progressão do bloco.
- **Invocar Fera** (*Summon Beast*): ambientes Ar, Terra e Água; comando, iniciativa, desaparecimento e progressão do bloco.
- **Invocar Celestial** (*Summon Celestial*): formas Vingador e Defensor; comando, iniciativa e progressão do bloco.
- **Invocar Construto** (*Summon Construct*): materiais Argila, Metal e Pedra; aparência, comando, iniciativa e progressão do bloco.
- **Invocar Elemental** (*Summon Elemental*): opções Ar, Terra, Fogo e Água; comando, iniciativa e progressão do bloco. O mapa de classes também registra a opção exclusiva de Água para o Bruxo do Patrono Abissal.
- **Invocar Feérico** (*Summon Fey*): estados Furioso, Alegre e Travesso; comando, iniciativa e progressão do bloco.
- **Invocar Ínfero** (*Summon Fiend*): formas Demônio, Diabo e Iugolote; comando, iniciativa e progressão do bloco.
- **Invocar Criatura das Sombras** (*Summon Shadowspawn*): emoções Fúria, Desespero e Medo; comando, iniciativa e progressão do bloco.
- **Invocar Morto-Vivo** (*Summon Undead*): formas Fantasmagórica, Pútrida e Esquelética; comando, iniciativa e progressão do bloco.
- **Explosão de Espadas** (*Sword Burst*): emanação, salvaguarda de Destreza, dano de força e progressão do truque.
- **Mistura Cáustica de Tasha** (*Tasha's Caustic Brew*): linha, salvaguarda, ácido persistente, ação para remover e progressão por espaço.
- **Chicote Mental de Tasha** (*Tasha's Mind Whip*): salvaguarda de Inteligência, dano, bloqueio de Reação, escolha limitada de ações e alvos adicionais.
- **Disfarce Sobrenatural de Tasha** (*Tasha's Otherworldly Guise*): escolha planar, imunidades, voo, bônus de CA, ataques mágicos e substituição do atributo de ataque/dano.

### Metadados e nomes

As 21 entradas já possuíam equivalência inglês/PT-BR e mapeamento de classes no catálogo. Foram completados os detalhes de componentes materiais e seus valores mínimos quando a magia os exige. Também foi explicitada a exceção de Invocar Elemental para o Bruxo do Patrono Abissal, restrita à forma Água.

### Limites que permanecem

- Os nove feitiços de invocação usam blocos de estatísticas próprios. Esta rodada registra suas escolhas, funcionamento, comando e progressão, mas **não incorpora os nove blocos completos de estatísticas ao visualizador**. Isso permanece como trabalho separado.
- **Lâmina do Desastre** aparece também em *Forgotten Realms: Heroes of Faerûn* com uma versão mecânica de 2024. A rotina atual de deduplicação agrupa entradas pelo nome normalizado e combina o campo mais longo; portanto, a precedência visual entre a versão de Tasha e a reimpressão de 2024 precisa de uma decisão específica antes de considerar o caso resolvido no aplicativo.
- As regras foram comparadas com referências públicas de consulta e com a documentação oficial de D&D Beyond sobre as magias de invocação. As páginas individuais de consulta são transcrições secundárias; o texto integral licenciado do livro não ficou disponível nesta revisão. Os resumos são paráfrases originais e não uma certificação editorial literal do livro.

Referências de consulta: [D&D Beyond — Spell Spotlight: New Summoning Spells](https://www.dndbeyond.com/posts/924-spell-spotlight-new-summoning-spells-from-tashas); [Lâmina do Desastre](https://dnd5e.wikidot.com/spell:blade-of-disaster); [Lâmina Trovejante](https://dnd5e.wikidot.com/spell:booming-blade); [Sonho do Véu Azul](https://dnd5e.wikidot.com/spell:dream-of-the-blue-veil); [Lâmina de Chama Verde](https://dnd5e.wikidot.com/spell:green-flame-blade); [Fortaleza Intelectual](https://dnd5e.wikidot.com/spell:intellect-fortress); [Isca Relampejante](https://dnd5e.wikidot.com/spell:lightning-lure); [Farpas Mentais](https://dnd5e.wikidot.com/spell:mind-sliver); [Sudário Espiritual](https://dnd5e.wikidot.com/spell:spirit-shroud); páginas individuais de [invocação](https://dnd5e.wikidot.com/spells:optional); [Explosão de Espadas](https://dnd5e.wikidot.com/spell:sword-burst); [Mistura Cáustica de Tasha](https://dnd5e.wikidot.com/spell:tashas-caustic-brew); [Chicote Mental de Tasha](https://dnd5e.wikidot.com/spell:tashas-mind-whip); [Disfarce Sobrenatural de Tasha](https://dnd5e.wikidot.com/spell:tashas-otherworldly-guise).

### Validação desta rodada

- [x] 21 IDs TCE possuem regras individualizadas no helper.
- [x] 21 equivalências inglês/PT-BR e mapeamentos de classe conferidos no código.
- [x] Componentes materiais com preço ou objeto específico detalhados.
- [x] Assertions do workflow adicionadas para impedir remoção acidental dos 21 overrides e de metadados críticos.
- [ ] Executar CI Android depois que esta branch for integrada à sua branch-base.
- [ ] Resolver a precedência entre as duas versões de Lâmina do Desastre e integrar os nove blocos de estatísticas de invocação.


## 25. Revisão individual de Explorer's Guide to Wildemount — 9 de dezembro de 2026

Esta rodada cobre as **15 entradas EGW** existentes no catálogo. Todas receberam uma regra mecânica individual e foram conferidos os metadados de classe e os aliases de busca em português/inglês.

### Magias cotejadas

- **Estrela Negra** (*Dark Star*): esfera de até 12 m de raio, escuridão mágica, silêncio, terreno difícil, dano de força, desintegração e imunidades específicas.
- **Favor da Fortuna** (*Fortune's Favor*): alvo voluntário, escolha entre d20s, interação com Vantagem/Desvantagem, pérola consumida e alvos adicionais por espaço.
- **Dádiva da Alacridade** (*Gift of Alacrity*): toque, duração de 8 horas e +1d8 em iniciativa.
- **Fissura Gravitacional** (*Gravity Fissure*): linha de 30 m, faixa lateral de 3 m, salvaguardas separadas para criaturas dentro e fora da linha, dano e progressão.
- **Sumidouro Gravitacional** (*Gravity Sinkhole*): esfera de 6 m de raio, dano de força, atração ao centro e progressão.
- **Objeto Imóvel** (*Immovable Object*): limite de massa, senha, supressão temporária, teste de Força, capacidade de carga e três patamares de aprimoramento.
- **Ampliar Gravidade** (*Magnify Gravity*): esfera de 3 m, dano de força, redução de deslocamento, interação com objetos e progressão.
- **Onda Pulsante** (*Pulse Wave*): cone de 9 m, escolha entre puxar/empurrar, dano, objetos soltos e progressão de dano/distância.
- **Vazio Voraz** (*Ravenous Void*): esfera, área de terreno difícil, atração, salvaguarda de Força, dano e condição Contido sem salvaguarda, destruição de objetos e aniquilação.
- **Ruptura da Realidade** (*Reality Break*): salvaguarda inicial, bloqueio de Reações, repetição por turno e os quatro resultados da tabela d10.
- **Ferroada Debilitante** (*Sapping Sting*): salvaguarda de Constituição, dano necrótico, condição Caído e progressão do truque.
- **Desvio Temporal** (*Temporal Shunt*): gatilho de Reação, salvaguarda de Sabedoria, interrupção de ataque/conjuração e alvos adicionais.
- **Vínculo Essencial** (*Tether Essence*): duas salvaguardas, Desvantagem conforme a distância, cordão consumido e compartilhamento de dano/cura.
- **Devastação Temporal** (*Time Ravage*): ampulheta consumida, dano necrótico, envelhecimento, penalidades e reversão por restauração de 9º círculo.
- **Bolso Dimensional** (*Wristpocket*): ritual, objeto mantido na mão, limite de peso, ações para retirar/devolver e reaparecimento ao fim.

### Metadados e nomes

As 15 entradas já possuíam aliases PT-BR/inglês e mapeamentos de classe. Foram corrigidas as descrições de acesso aos feitiços de Dunamancia, incluindo a associação com Cronurgia ou Graviturgia conforme a magia. Os componentes materiais consumidos foram explicitados em Favor da Fortuna, Objeto Imóvel, Vínculo Essencial, Devastação Temporal e Estrela Negra.

### Limites que permanecem

As referências individuais consultadas são transcrições secundárias públicas. Elas permitem cotejar os campos e efeitos, mas não substituem uma revisão literal do livro licenciado. Os resumos foram redigidos de forma própria e permanecem sujeitos a cotejo editorial final com a publicação original.

Referências de consulta: [Estrela Negra](https://dnd5e.wikidot.com/spell:dark-star); [Favor da Fortuna](https://dnd5e.wikidot.com/spell:fortunes-favor); [Dádiva da Alacridade](https://dnd5e.wikidot.com/spell:gift-of-alacrity); [Fissura Gravitacional](https://dnd5e.wikidot.com/spell:gravity-fissure); [Sumidouro Gravitacional](https://dnd5e.wikidot.com/spell:gravity-sinkhole); [Objeto Imóvel](https://dnd5e.wikidot.com/spell:immovable-object); [Ampliar Gravidade](https://dnd5e.wikidot.com/spell:magnify-gravity); [Onda Pulsante](https://dnd5e.wikidot.com/spell:pulse-wave); [Vazio Voraz](https://dnd5e.wikidot.com/spell:ravenous-void); [Ruptura da Realidade](https://dnd5e.wikidot.com/spell:reality-break); [Ferroada Debilitante](https://dnd5e.wikidot.com/spell:sapping-sting); [Desvio Temporal](https://dnd5e.wikidot.com/spell:temporal-shunt); [Vínculo Essencial](https://dnd5e.wikidot.com/spell:tether-essence); [Devastação Temporal](https://dnd5e.wikidot.com/spell:time-ravage); [Bolso Dimensional](https://dnd5e.wikidot.com/spell:wristpocket).

### Validação desta rodada

- [x] 15 IDs EGW possuem regras individualizadas no helper.
- [x] 15 aliases PT-BR/inglês e mapeamentos de classe estão presentes.
- [x] Componentes consumidos, CDs, progressões e efeitos por turno foram conferidos e preenchidos.
- [x] Assertions do workflow adicionadas para proteger os 15 overrides e campos críticos.
- [ ] Executar CI Android após integração desta branch.


## 26. Revisão individual de Fizban's Treasury of Dragons — 9 de dezembro de 2026

Esta rodada cobre as **sete magias FTD** que aparecem na biblioteca e as confere com as descrições e a tabela de classes do capítulo Dragon Magic.

### Magias cotejadas

- **Passada de Ashardalon** (*Ashardalon's Stride*): aumento de deslocamento de 6 m, ausência de Ataques de Oportunidade, dano de fogo por aproximação e progressão simultânea de deslocamento/dano.
- **Transformação Dracônica** (*Draconic Transformation*): Visão às Cegas de 9 m, sopro em cone de 18 m, 6d8 de força com salvaguarda de Destreza e Voo de 18 m; componente material com valor mínimo de 500 PO.
- **Escudo de Platina de Fizban** (*Fizban's Platinum Shield*): Meia Cobertura, Resistência aos cinco tipos elementais indicados pela fonte, Evasão, luz fraca e reposicionamento do campo como Ação Bônus; escama revestida de platina de 500 PO.
- **Travessura de Nathair** (*Nathair's Mischief*): cubo de 6 m, movimento antes de cada rolagem e os quatro resultados do surto malicioso, com salvaguardas e condições separados.
- **Lança Psíquica de Raulothim** (*Raulothim's Psychic Lance*): alvo visível ou nomeado, alcance de 36 m, salvaguarda de Inteligência, 7d6 psíquico, Incapacitado e progressão de dano.
- **Gelo Restritivo de Rime** (*Rime's Binding Ice*): cone de 9 m, salvaguarda de Constituição, 3d8 frio, deslocamento 0 e ação para quebrar o gelo, com progressão.
- **Invocar Espírito Dracônico** (*Summon Draconic Spirit*): família dracônica, iniciativa compartilhada, comando, resistência compartilhada, progressão e bloco de estatísticas incorporado ao campo de regras.

### Resultado e metadados

As sete entradas já possuíam os nomes ingleses/originais e as classes atribuídas na tabela de FTD. A auditoria confirma a tabela: Artífice, Patrulheiro, Feiticeiro e Mago para Passada de Ashardalon; Druida, Feiticeiro e Mago para Transformação Dracônica e Invocar Espírito Dracônico; Feiticeiro e Mago para Escudo de Platina e Gelo Restritivo; Bardo, Feiticeiro e Mago para Travessura de Nathair; Bardo, Feiticeiro, Bruxo e Mago para Lança Psíquica.

### Limites que permanecem

As sete descrições e o bloco do Espírito Dracônico foram comparados com a cópia de referência disponível do capítulo Dragon Magic. A cópia consultada não substitui uma revisão editorial diretamente na edição licenciada. O texto no catálogo é uma síntese/paráfrase em português, não uma transcrição integral.

Referência de consulta: [Fizban's Treasury of Dragons — capítulo Dragon Magic, seção Spells](https://danvolodar.ru/files/Fizban%27s%20Treasury%20of%20Dragons_DnD%20Beyond%20rip.pdf#page=22).

### Validação desta rodada

- [x] 7 IDs FTD receberam regras individualizadas.
- [x] Confirmadas as sete listas de classes contra a tabela do suplemento.
- [x] Componentes materiais e valores mínimos identificados.
- [x] Progressões por nível de espaço incluídas.
- [x] Bloco de estatísticas do Espírito Dracônico incorporado à ficha.
- [x] Assertions de regressão adicionadas ao workflow Android.
- [ ] Executar CI Android após integração desta branch.


## 27. Revisão individual de Acquisitions Incorporated — 9 de dezembro de 2026

Esta rodada cobre as **sete magias AI** cadastradas na biblioteca, cotejadas com o capítulo Player Options do suplemento.

### Magias cotejadas

- **Distorcer Valor** (*Distort Value*): objeto de até 30 cm de lado, valor percebido dobrado ou reduzido à metade, teste de Investigação e progressão do tamanho.
- **Amigos Rápidos** (*Fast Friends*): alvo Humanoide, critérios de percepção/compreensão, salvaguarda de Sabedoria, ordens amigáveis, repetição da salvaguarda em tarefas prejudiciais ou contrárias aos desejos, morte certa e alvos adicionais por espaço superior.
- **Dom da Lábia** (*Gift of Gab*): Reação ao falar, raio de 1,5 m, apagamento das falas dos últimos 6 segundos e substituição pela frase do componente verbal; taxa de realeza de 2 PO.
- **Incitar Ganância** (*Incite Greed*): gema de no mínimo 50 PO, múltiplos alvos, aproximação segura, imobilidade a 1,5 m e repetição da salvaguarda.
- **Moeda Brilhante de Jim** (*Jim's Glowing Coin*): moeda arremessada, luz, raio de distração de 9 m, salvaguarda de Sabedoria e Desvantagem em Percepção/Iniciativa; taxa de realeza de 2 PO.
- **Míssil Mágico de Jim** (*Jim's Magic Missile*): três ataques mágicos à distância separados, 2d4 de força em acerto, crítico especial de 5d4, falha com resultado 1 que faz todos os dardos explodirem no conjurador, e dardos/taxa adicionais por espaço.
- **Discurso Motivacional** (*Motivational Speech*): até cinco ouvintes, 5 PV temporários, Vantagem em salvaguardas de Sabedoria, gatilho de Vantagem no próximo ataque após ser atingido e progressão dos PV temporários.

### Componentes de realeza

A auditoria também registrou a regra geral do suplemento para componentes de realeza: o conjurador precisa ter fundos suficientes consigo; a taxa é transferida magicamente ao destinatário indicado pelo criador da magia. Se não tiver dinheiro suficiente, a magia não pode ser conjurada e o espaço não é perdido. A tentativa opcional de Arcanismo CD 15 pode desviar o pagamento de uma criatura aleatória a até 3 m do conjurador. As taxas específicas de Dom da Lábia e Moeda Brilhante de Jim são 2 PO; Míssil Mágico de Jim cobra 1 PO por nível do espaço.

### Classes e limites

Os mapeamentos de classes já presentes foram conferidos com a lista tradicional do suplemento. O livro permite que o Mestre autorize outras classes por adequação temática; o catálogo mantém a distribuição tradicional, não a liberdade opcional.

Referência de consulta: [Acquisitions Incorporated — Chapter 3, New Spells e Royalty Component](https://evandedear.com/dnd/players/Expansion%205%20-%20Acquisitions%20Incorporated.pdf#page=76).

### Validação desta rodada

- [x] 7 IDs AI receberam regras individualizadas.
- [x] 7 mapeamentos de classe conferidos com a lista tradicional do suplemento.
- [x] Componentes e taxas de realeza detalhados.
- [x] Regras de ataque, dano, condições, gatilhos e progressão detalhadas.
- [x] Assertions do workflow adicionadas para proteger os sete overrides e componentes de realeza.
- [ ] Executar CI Android após integração desta branch.


## 28. Revisão individual de Strixhaven: A Curriculum of Chaos — 9 de dezembro de 2026

Esta rodada cobre as **cinco magias SCC** existentes no catálogo, comparadas com o capítulo Character Options, seção Spells.

### Magias cotejadas

- **Conhecimento Emprestado** (*Borrowed Knowledge*): livro de pelo menos 25 PO, escolha de perícia sem proficiência, proficiência temporária e encerramento antecipado ao conjurar novamente.
- **Passo Cinético** (*Kinetic Jaunt*): Ação Bônus, deslocamento adicional de 3 m, ausência de Ataques de Oportunidade, atravessar espaços ocupados e deslocamento forçado com 1d8 de força se terminar no espaço de outra criatura.
- **Farpas Prateadas** (*Silvery Barbs*): Reação quando uma criatura visível obtém sucesso, repetição do d20 usando o menor resultado, benefício de Vantagem para uma segunda criatura e limite de uma instância de benefício por criatura.
- **Distorção de Vórtice** (*Vortex Warp*): alvo visível, salvaguarda de Constituição que pode ser falhada voluntariamente, teleporte para espaço desocupado visível e destino que sustente o alvo; aumento do alcance por espaço superior.
- **Murchar e Florescer** (*Wither and Bloom*): esfera de 3 m de raio, dano necrótico, salvaguarda de Constituição, vegetação não mágica que murcha, gasto de Dados de Vida por uma criatura e progressão do dano/cura.

### Classes

Os mapeamentos de classes do catálogo foram confirmados na tabela de magias do suplemento: Conhecimento Emprestado (Bardo, Clérigo, Bruxo e Mago); Passo Cinético (Artífice, Bardo, Feiticeiro e Mago); Farpas Prateadas (Bardo, Feiticeiro e Mago); Distorção de Vórtice (Artífice, Feiticeiro e Mago); Murchar e Florescer (Druida, Feiticeiro e Mago).

Referência de consulta: [Strixhaven: A Curriculum of Chaos — Chapter 2, Spell Descriptions](https://anyflip.com/fbrvo/oqka/basic).

### Validação desta rodada

- [x] 5 IDs SCC receberam regras individualizadas.
- [x] Classes conferidas com a tabela oficial do suplemento.
- [x] Componentes, efeitos, salvaguardas, alvos, distâncias e progressões detalhados.
- [x] Assertions do workflow adicionadas para proteger os cinco overrides e restrições críticas.
- [ ] Executar CI Android após integração desta branch.


## 29. Revisão individual de The Book of Many Things — 9 de dezembro de 2026

Esta rodada cobre as **três magias BMT** existentes no catálogo, comparadas com as fichas de magia e o bloco de estatísticas do Espírito Ceifador disponível na referência de consulta.

### Magias cotejadas

- **Antagonizar** (*Antagonize*): salvaguarda de Sabedoria, 4d4 psíquico, ataque corpo a corpo forçado como Reação, condição alternativa de Desvantagem se o ataque não puder acontecer e progressão do dano.
- **Espírito da Morte** (*Spirit of Death*): carta dourada de avatar da morte no valor mínimo de 400 PO, invocação a até 18 m, comando/iniciativa e bloco de estatísticas completo do Espírito Ceifador, incluindo atributos, CA, PV, deslocamentos, imunidades, movimento incorpóreo, foice e habilidade de assombrar.
- **Leque de Cartas** (*Spray of Cards*): cone de 4,5 m, salvaguarda de Destreza, 2d10 de força, Cegueira em falha e progressão de dano.

### Classes

Os mapeamentos existentes foram confirmados com a lista do suplemento: Antagonizar e Leque de Cartas (Bardo, Feiticeiro, Bruxo e Mago); Espírito da Morte (Feiticeiro, Bruxo e Mago).

Referências de consulta: [The Book of Many Things — conteúdo oficial e estrutura](https://www.dndbeyond.com/sources/dnd/tbomt); [fichas e bloco de estatísticas em estrutura consultável](https://github.com/AuroraLegacy/elements/blob/master/supplements/the-book-of-many-things/spells.xml).

### Validação desta rodada

- [x] 3 IDs BMT receberam regras individualizadas.
- [x] Componentes, salvaguardas, efeitos, progressões e classes conferidos.
- [x] O bloco de estatísticas do Espírito Ceifador foi incorporado à regra da magia.
- [x] Assertions do workflow adicionadas para proteger as três fichas e o bloco.
- [ ] Executar CI Android após integração desta branch.


## 30. Revisão individual de dez magias de suplementos menores — 9 de dezembro de 2026

Esta rodada cobre dez registros que apareciam no catálogo sem regra individualizada, provenientes de seis publicações suplementares.

### Guildmasters' Guide to Ravnica
- **Codificar Pensamentos** (*Encode Thoughts*): cria fio de pensamento transportável; pode codificar pensamentos que o conjurador esteja lendo e permite receber imediatamente o conteúdo ao segurar o fio. A magia é concedida pelo antecedente Agente Dimir, não por uma lista de classe geral.

### Astral Adventurer's Guide
- **Bolha de Ar** (*Air Bubble*): bolha de ar fresco em uma cabeça de criatura voluntária; exceção para criaturas com múltiplas cabeças; dois globos adicionais por nível de espaço acima do 2º.
- **Criar Leme de Navegação** (*Create Spelljamming Helm*): transforma uma cadeira desocupada Grande ou menor em Leme de Spelljamming; haste de cristal de 5.000 PO consumida.

### Icewind Dale: Rime of the Frostmaiden
- **Criar Magen** (*Create Magen*): sequência de criação com mercúrio, boneca humana recheada e haste de cristal; escolha entre Demos, Galvan e Hypnos Magen; redução permanente do máximo de PV do conjurador igual ao ND da criatura, e obediência incondicional.
- **Dedos Gélidos** (*Frost Fingers*): cone de 4,5 m, 2d8 de frio, salvaguarda de Constituição, congelamento de líquidos não mágicos e progressão de dano.

### Lost Laboratory of Kwalish
- **Bando de Familiares** (*Flock of Familiars*): três familiares do mesmo tipo, redução de um familiar se já houver um, telepatia/compartilhamento de sentidos em 1,6 km, entrega de magias de Toque e progressão.
- **Mensageiro Veloz de Galder** (*Galder's Speedy Courier*): elemental do ar invulnerável, baú com interior de 0,9 m por lado, restrições sobre destinatário e abertura, devolução dos itens não retirados e transporte planar com espaço de 8º círculo.
- **Torre de Galder** (*Galder's Tower*): dois andares, dimensões, sete configurações de cômodo, regras para mobiliário, expulsão segura de ocupantes, manutenção diária, permanência após um ano e andares adicionais.

### Planescape: Adventures in the Multiverse
- **Selo de Portal** (*Gate Seal*): cubo de 9 m, chave de portal quebrada consumida, fechamento de portais e falha de efeitos usados para entrar ou sair da área; permanência a partir do 6º círculo.
- **Sentir Portais** (*Warp Sense*): detecção de portais ativos e inativos em 9 m, ação para estudar, teste CD 15 com atributo de conjuração, descoberta do plano e chave, bloqueio por barreiras específicas.

### Metadados e validação

Os dez registros já possuíam aliases e mapeamentos de classe. Codificar Pensamentos continua corretamente vinculado ao antecedente Agente Dimir. Os demais foram conferidos contra as respectivas listas de classes das fontes consultadas.

Referências de consulta: [Encode Thoughts](https://dnd5e.wikidot.com/spell:encode-thoughts); [Air Bubble](https://dnd5e.wikidot.com/spell:air-bubble); [Create Spelljamming Helm](https://dnd5e.wikidot.com/spell:create-spelljamming-helm); [Create Magen](https://dnd5e.wikidot.com/spell:create-magen); [Frost Fingers](https://dnd5e.wikidot.com/spell:frost-fingers); [Flock of Familiars](https://dnd5e.wikidot.com/spell:flock-of-familiars); [Galder's Speedy Courier](https://fumble.krystianpinczak.com/compendium/spells/galder-s-speedy-courier/); [Galder's Tower](https://mgroot.eu/spells?spell=Galder%27s+Tower); [Gate Seal](https://dnd5e.wikidot.com/spell:gate-seal); [Warp Sense](https://dnd5e.wikidot.com/spell:warp-sense).

### Limites desta rodada

- **Criar Magen** aponta para três blocos de estatísticas de criaturas publicados separadamente. A magia agora registra a criação e as consequências para o conjurador, mas os blocos Demos/Galvan/Hypnos não foram incorporados à ficha de magia.
- As referências de consulta públicas não substituem o texto licenciado das publicações. Os campos foram resumidos em português e permanecem sujeitos à conferência editorial final diretamente nos livros.

### Validação desta rodada

- [x] 10 IDs receberam regras individualizadas.
- [x] Classes e requisitos de antecedentes mantidos.
- [x] Componentes consumidos, destinos, áreas, barreiras e progressões conferidos.
- [x] Assertions de regressão adicionadas para os dez overrides e pontos críticos.
- [ ] Executar CI Android após integração desta branch.


## 31. Fechamento das magias restantes de Arcana Unleashed — 9 de dezembro de 2026

A auditoria inicial do suplemento já tinha incluído 20 regras próprias. Esta rodada acrescenta as **13 entradas faltantes**, encerrando as 33 magias presentes no catálogo para *Arcana Unleashed*.

### Magias revisadas nesta rodada

- **Familiar de Batalha** (*Battle Familiar*): material de diamante, escolha de tipo e forma, iniciativa própria, desaparecimento, limite de um familiar e regra específica para fortalecer um familiar existente; bloco de estatísticas completo, ações Rend/Espreitar e progressão.
- **Melodia Disruptiva** (*Disruptive Tune*): esfera de 6 m de raio, salvaguarda de Constituição, perda imediata de Concentração e Desvantagem posterior para mantê-la.
- **Campo de Duelo** (*Dueling Ground*): ritual, bandeira de seda de 100 PO, esfera de 4,5 m, participantes voluntários, encerramento por entrada de terceiros, estabilização/teleporte ao chegar a 0 PV e progressão de participantes.
- **Espelhos Fascinantes** (*Entrancing Mirrors*): até três alvos, salvaguarda de Inteligência, 7d6 psíquico, Atordoado, redução de deslocamento e repetição de salvaguarda.
- **Explosão Supurante** (*Festering Blast*): linha de 18 m por 3 m, 4d10 necrótico, condição Envenenado, 2d10 venenoso recorrente e salvaguardas repetidas; progressão do dano inicial.
- **Solo Sepulcral** (*Grave Ground*): até quatro quadrados contíguos de 3 m, terreno difícil para inimigos, salvaguarda de Força, 6d6 necrótico, penalidade de 1d6 nas rolagens de dano e limite de um teste por turno; progressão.
- **Visão do Passado** (*Hindsight*): ampulheta de 500 PO consumida, alcance de 150 m, últimos dez anos de acontecimentos e controle de velocidade/pausa/retrocesso das visões.
- **Corpo de Ferro** (*Iron Body*): criatura voluntária, pó de diamante de 250 PO consumido, resistências, imunidades e remoção imediata de determinadas condições.
- **Recompor o Destino** (*Reweave Fate*): Reação quando criatura visível falha em Teste de d20, repetição com Vantagem e 6d10 PV temporários se a nova rolagem obtiver sucesso.
- **Invocar Planta** (*Summon Plant*): formas Fungo, Árvore e Trepadeira, comando/iniciativa, progressão e bloco de estatísticas completo do Espírito Vegetal.
- **Passos Incertos** (*Uncertain Footing*): até três alvos, lente distorcida, salvaguarda de Inteligência, deslocamento reduzido à metade, bloqueio da ação Disparada e repetição da salvaguarda.
- **Visão das Eras Passageiras** (*Vision of Elapsing Eons*): 10d12 psíquico, Paralisado, salvaguardas repetidas, Exaustão por falha posterior e interrupção por aliado adjacente.
- **Zona de Amabilidade** (*Zone of Amicability*): emanação de 18 m e regra exata de tratar resultados 9 ou inferiores como 10 em testes de atributo para influenciar criaturas na área.

### Resultado consolidado

As 33 magias de *Arcana Unleashed* agora têm regra mecânica própria no helper. As 20 entradas da rodada anterior permanecem intactas; as 13 restantes estão protegidas por assertions específicas no workflow. Os mapeamentos de classes já presentes foram conferidos com a tabela consultada do suplemento.

Referências individuais: [Battle Familiar](https://dnd2024.wikidot.com/spell:battle-familiar); [Disruptive Tune](https://dnd2024.wikidot.com/spell:disruptive-tune); [Dueling Ground](https://dnd2024.wikidot.com/spell:dueling-ground); [Entrancing Mirrors](https://dnd2024.wikidot.com/spell:entrancing-mirrors); [Festering Blast](https://dnd2024.wikidot.com/spell:festering-blast); [Grave Ground](https://dnd2024.wikidot.com/spell:grave-ground); [Hindsight](https://dnd2024.wikidot.com/spell:hindsight); [Iron Body](https://dnd2024.wikidot.com/spell:iron-body); [Reweave Fate](https://dnd2024.wikidot.com/spell:reweave-fate); [Summon Plant](https://dnd2024.wikidot.com/spell:summon-plant); [Uncertain Footing](https://dnd2024.wikidot.com/spell:uncertain-footing); [Vision of Elapsing Eons](https://dnd2024.wikidot.com/spell:vision-of-elapsing-eons); [Zone of Amicability](https://dnd2024.wikidot.com/spell:zone-of-amicability). A página consolidada [Spells from Arcana Unleashed](https://dnd2024.wikidot.com/spell:au) foi usada para conferir a tabela de classes e os dados gerais.

### Validação desta rodada

- [x] 33/33 IDs de Arcana Unleashed possuem override mecânico individual.
- [x] Blocos completos do Familiar de Batalha e do Espírito Vegetal incorporados.
- [x] Componentes materiais, alvos, áreas, salvaguardas, danos, condições e progressões conferidos.
- [x] Assertions do workflow adicionadas para os 13 novos overrides e campos críticos.
- [ ] Executar CI Android após integração desta branch.


## 32. Revisão individual de Forgotten Realms: Heroes of Faerûn e Eberron: Forge of the Artificer — 9 de dezembro de 2026

Esta rodada cobre as **19 magias FRHOF** e a magia **Servo Homúnculo** de Eberron. Os 19 registros FRHOF foram conferidos com as listas e descrições da edição 2024; o registro Eberron recebeu a ficha completa da criatura invocada.

### Forgotten Realms: Heroes of Faerûn (19 magias)

- **Manto Lunar de Alustriel** (*Alustriel's Mooncloak*): alcance Pessoal e emanação de 6 m, componente de pedra da lua de 50 PO, Meia Cobertura e Resistências a frio/elétrico/radiante; opção de Reação para evitar Amedrontado/Agarrado/Contido ou ação de recuperação de 4d10 + modificador de conjuração, encerrando a magia.
- **Retaliação** (*Backlash*): Reação ao sofrer dano, reduz 4d6 + modificador de conjuração; pode forçar Constituição no agressor a até 18 m para 4d6 de força, metade em sucesso; ambas as parcelas escalam por espaço.
- **Lâmina do Desastre** (*Blade of Disaster*, versão FRHOF 2024): dois ataques mágicos por ativação, 10d6 de força cada, crítico com 18–20, fenda de 0,9 m, reposicionamento de até 18 m por Ação Bônus e passagem através de barreiras.
- **Escudo Cacofônico** (*Cacophonic Shield*): emanação de 3 m, escolha de criaturas imunes ao efeito, salvaguarda de Constituição, 3d6 trovejante, Surdez e salvaguarda limitada a uma vez por turno; Resistência a trovejante e Desvantagem em ataques à distância contra você.
- **Conjurar Construtos** (*Conjure Constructs*): espíritos construtos incorpóreos, engrenagem de latão, escolha entre dano de força com salvaguarda de Destreza ou PV temporários, movimento dos espíritos e progressão.
- **Armadura da Morte** (*Death Armor*): ônix de 50 PO consumida, Vantagem em Testes de Morte e 2d4 necrótico uma vez por turno contra atacante corpo a corpo.
- **Homúnculos Prestativos de Deryan** (*Deryan's Helpful Homunculi*): conjuração ou ritual, gemas em pó de 100 PO consumidas, Ferramentas de Artesão nas quais o conjurador é proficiente, espíritos incorpóreos/invulneráveis e redução à metade do tempo de fabricação.
- **Canto Fúnebre** (*Dirge*): emanação de 18 m, bloqueio de recuperação de PV, salvaguarda de Constituição, 3d10 necrótico, Caído e repetição uma vez por turno; Magia de Círculo com dois auxiliares, Exaustão adicional e regra de Descanso Longo.
- **Maré da Ruína** (*Doomtide*): esfera de névoa negra de 6 m, Escuridão Mágica, 5d6 psíquico, penalidade a salvaguardas, movimento da esfera e dispersão por vento forte; Magia de Círculo com cinco auxiliares, três pérolas negras consumidas, alcance de 1 milha e duração até ser dissipada.
- **Esferas Radiantes de Elminster** (*Elminster's Effulgent Spheres*): seis esferas, Reação para Resistência a um dos cinco tipos elementais e Ação Bônus para ataque mágico à distância de 3d6; termina sem esferas e escala quantidade.
- **Evasão de Elminster** (*Elminster's Elusion*): Ação Bônus, Vantagem em salvaguardas contra magias/efeitos mágicos e nenhum dano quando uma salvaguarda bem-sucedida normalmente reduziria dano à metade.
- **Estrela Sagrada de Mystra** (*Holy Star of Mystra*): mote luminoso, ataque mágico à distância como Ação Bônus, 4d10 + modificador de força/radiante, Cobertura de Três Quartos e Reação para refletir magia de 7º círculo ou inferior que tenha você como único alvo e não crie área de efeito.
- **Lança Prateada de Laeral** (*Laeral's Silver Lance*): broche de prata de 250 PO, linha de 36 m por 1,5 m, salvaguarda de Força, 3d10 de força e Caído em falha; progressão.
- **Sinostodweômero de Simbul** (*Simbul's Synostodweomer*): toque, duração de 1 hora e recuperação de PV por meio de Dados de Vida não gastos quando o alvo conjura magia usando espaço.
- **Infusão Elemental de Songal** (*Songal's Elemental Suffusion*): Resistência a um tipo elemental, emanação de 4,5 m, pulso de 2d6, Caído em falha, Voo de 9 m e Magia de Círculo com até nove aliados adicionais.
- **Clarão de Fogo Mágico** (*Spellfire Flare*): ataque mágico à distância que ignora Meia Cobertura e Cobertura de Três Quartos; 2d10 radiante e clarões adicionais por espaço.
- **Tempestade de Fogo Mágico** (*Spellfire Storm*): cilindro de 6 m de raio e altura, 4d10 radiante, salvaguarda de Constituição ao surgir/entrar/terminar turno e dissipação de magia conjurada dentro da área; versão de Círculo com safira-estrela azul de 25.000 PO consumida, alcance de 1 milha, sem Concentração e escala por quantidade de auxiliares.
- **Víbora de Syluné** (*Sylune's Viper*): presa de serpente, 15 PV temporários, Deslocamento de Escalada, ataque mágico de força e alvo Envenenado/Incapacitado; progressão de PV temporários e dano.
- **Afastamento** (*Wardaway*): salvaguarda de Constituição, 2d4 de força, redução de deslocamento e restrição de ação/Ação Bônus no turno seguinte; Construtos e Mortos-vivos passam automaticamente, dano escala por espaço. O nome original foi ajustado para **Wardaway**, grafia de uma palavra usada na lista do suplemento.

### Eberron: Forge of the Artificer

- **Servo Homúnculo** (*Homunculus Servant*): 1 hora ou Ritual, gema de 100 PO, substitui homúnculo criado pela mesma magia, iniciativa compartilhada e comando sem ação; foi incorporado o bloco de estatísticas completo com CA 13, PV 5 + 5 por nível do espaço, deslocamento/Voo, atributos, imunidades, Visão no Escuro, telepatia, Evasão, Vínculo Mágico, Golpe de Força e Canalizar Magia.

### Precedência entre versões

A ficha de **Lâmina do Desastre** tem duas versões com o mesmo nome: a versão antiga reimpressa em Tasha e a versão de 2024 em *Heroes of Faerûn*. A rotina de deduplicação agora dá precedência explícita ao registro FRHOF e conserva 10d6 de força/crítico com 18–20; os dados de mecânica da versão antiga não são combinados com a versão nova.

### Fontes e validação editorial

A referência principal foi o índice de magias de 2024 e as páginas individuais consultáveis: [Alustriel's Mooncloak](https://dnd2024.wikidot.com/spell:alustriel-s-mooncloak), [Backlash](https://dnd2024.wikidot.com/spell:backlash), [Blade of Disaster](https://dnd2024.wikidot.com/spell:blade-of-disaster), [Cacophonic Shield](https://dnd2024.wikidot.com/spell:cacophonic-shield), [Conjure Constructs](https://dnd2024.wikidot.com/spell:conjure-constructs), [Death Armor](https://dnd2024.wikidot.com/spell:death-armor), [Deryan's Helpful Homunculi](https://dnd2024.wikidot.com/spell:deryan-s-helpful-homunculi), [Dirge](https://dnd2024.wikidot.com/spell:dirge), [Doomtide](https://dnd2024.wikidot.com/spell:doomtide), [Elminster's Effulgent Spheres](https://dnd2024.wikidot.com/spell:elminster-s-effulgent-spheres), [Elminster's Elusion](https://dnd2024.wikidot.com/spell:elminster-s-elusion), [Holy Star of Mystra](https://dnd2024.wikidot.com/spell:holy-star-of-mystra), [Laeral's Silver Lance](https://dnd2024.wikidot.com/spell:laeral-s-silver-lance), [Simbul's Synostodweomer](https://dnd2024.wikidot.com/spell:simbul-s-synostodweomer), [Songal's Elemental Suffusion](https://dnd2024.wikidot.com/spell:songal-s-elemental-suffusion), [Spellfire Flare](https://dnd2024.wikidot.com/spell:spellfire-flare), [Spellfire Storm](https://dnd2024.wikidot.com/spell:spellfire-storm), [Sylune's Viper](https://dnd2024.wikidot.com/spell:sylune-s-viper), [Wardaway](https://dnd2024.wikidot.com/spell:wardaway), [Homunculus Servant](https://dnd2024.wikidot.com/spell:homunculus-servant). A lista geral consultada foi [All Spells 2024](https://dnd2024.wikidot.com/spell:all).

As páginas públicas são referências de consulta secundárias; os resumos no aplicativo foram redigidos em português e não reproduzem o texto integral licenciado dos livros.

### Validação desta rodada

- [x] 19/19 IDs FRHOF receberam regras mecânicas individualizadas.
- [x] O ID Eberron recebeu regra e bloco de estatísticas completos.
- [x] Conferidos nomes, classes, componentes, áreas, salvaguardas, ataques, danos, progressões e variantes de Magia de Círculo.
- [x] Precedência FRHOF 2024 de Lâmina do Desastre definida na deduplicação.
- [x] Assertions do workflow adicionadas para os 20 registros, detalhes de Circle Spell e precedência.
- [ ] Executar CI Android e validar o APK assinado após integração desta branch.


## 33. Fechamento do inventário de suplementos — 9 de dezembro de 2026

A varredura final do código identifica **230 registros suplementares** no catálogo atual, distribuídos assim:

| Fonte | Registros | Forma de cobertura |
|---|---:|---|
| Xanathar's Guide to Everything | 94 | 94 casos individualizados em `withVerifiedSupplementData()` |
| D&D Beyond Drops | 15 | fichas com mecânica própria diretamente no lote `ddbDrops2026SpellBatch()` |
| Tasha's Cauldron of Everything | 21 | 21 overrides individualizados |
| Explorer's Guide to Wildemount | 15 | 15 overrides individualizados |
| Fizban's Treasury of Dragons | 7 | 7 overrides individualizados |
| Acquisitions Incorporated | 7 | 7 overrides individualizados |
| Arcana Unleashed | 33 | 33 overrides individualizados |
| Forgotten Realms: Heroes of Faerûn | 19 | 19 overrides individualizados |
| Strixhaven: A Curriculum of Chaos | 5 | 5 overrides individualizados |
| The Book of Many Things | 3 | 3 overrides individualizados |
| Lost Laboratory of Kwalish | 3 | 3 overrides individualizados |
| Astral Adventurer's Guide | 2 | 2 overrides individualizados |
| Icewind Dale: Rime of the Frostmaiden | 2 | 2 overrides individualizados |
| Planescape: Adventures in the Multiverse | 2 | 2 overrides individualizados |
| Guildmasters' Guide to Ravnica | 1 | 1 override individualizado |
| Eberron: Forge of the Artificer | 1 | 1 override individualizado |
| **Total** | **230** | **Cobertura de todos os registros identificados** |

Os 121 overrides do helper cobrem os 14 grupos não listados em Xanathar/D&D Beyond Drops. As 94 magias de Xanathar têm seus próprios casos de dados verificados e as 15 D&D Beyond Drops têm campos de regra preenchidos diretamente nos registros do lote. O workflow agora protege individualmente os 94 casos XGE, os 15 IDs D&D Beyond Drops, os 33 IDs Arcana Unleashed e os demais grupos.

### Limites ainda abertos

- **Criar Magen** agora mostra, em seção própria na ficha da magia, os blocos completos de Demos Magen, Galvan Magen e Hypnos Magen. Não foi criada uma biblioteca de criaturas independente; o acesso é feito diretamente pela ficha da magia.
- Os resumos de regras foram cotejados com páginas de referência públicas e documentação do suplemento; isso não equivale a revisão literal de cada linha contra os livros licenciados.
- A branch precisa de compilação Android, verificação de assinatura e empacotamento antes de ser integrada à branch-base.


## 34. Blocos de estatísticas das nove invocações de Tasha — 9 de dezembro de 2026

Foi acrescentado um campo estruturado opcional `statBlock` a `LibrarySpell`, separado de `mechanics`. A tela expandida apresenta o conteúdo sob o título **Bloco de Estatísticas**, e a busca considera também esse campo. Dados personalizados antigos permanecem válidos porque o novo campo é anulável e possui valor padrão nulo.

### Entradas cobertas

- **Invocar Aberração — Espírito Aberrante:** Observador, Slaad e Criatura Estelar.
- **Invocar Fera — Espírito Bestial:** Ar, Terra e Água.
- **Invocar Celestial — Espírito Celestial:** Vingador e Defensor.
- **Invocar Construto — Espírito Construto:** Argila, Metal e Pedra.
- **Invocar Elemental — Espírito Elemental:** Ar, Terra, Fogo e Água.
- **Invocar Feérico — Espírito Feérico:** Furioso, Alegre e Travesso.
- **Invocar Ínfero — Espírito Ínfero:** Demônio, Diabo e Yugoloth.
- **Invocar Criatura das Sombras — Espírito das Sombras:** Fúria, Desespero e Medo.
- **Invocar Morto-Vivo — Espírito Morto-Vivo:** Fantasmagórico, Pútrido e Esquelético.

Cada bloco resume em português tamanho/tipo, CA, PV e seus incrementos por nível do espaço, deslocamento, atributos, resistências e imunidades, sentidos, idiomas, bônus de proficiência, traços e ações. Ataques e habilidades específicas de cada variante estão discriminados na própria ficha.

### Implementação e validação

- [x] Campo `statBlock` opcional no modelo.
- [x] Renderização dedicada na ficha da magia.
- [x] Pesquisa textual incluindo o bloco.
- [x] Nove overrides ligados aos respectivos IDs TCE.
- [x] Assertions para todos os IDs e títulos no workflow Android.
- [x] Workflow Android concluído com compilação, assinatura e artefatos (workflow 48366134373).
- [ ] Integração da PR #27 à branch-base.
- [ ] Conferência editorial final linha a linha com o exemplar licenciado.

Referências secundárias usadas para conferir valores e variantes: [Invocar Aberração](https://dnd5e.wikidot.com/spell:summon-aberration), [Invocar Fera](https://dnd5e.wikidot.com/spell:summon-beast), [Invocar Celestial](https://dnd5e.wikidot.com/spell:summon-celestial), [Invocar Construto](https://dnd5e.wikidot.com/spell:summon-construct), [Invocar Elemental](https://dnd5e.wikidot.com/spell:summon-elemental), [Invocar Feérico](https://dnd5e.wikidot.com/spell:summon-fey), [Invocar Ínfero](https://dnd5e.wikidot.com/spell:summon-fiend), [Invocar Criatura das Sombras](https://dnd5e.wikidot.com/spell:summon-shadowspawn) e [Invocar Morto-Vivo](https://dnd5e.wikidot.com/spell:summon-undead). Essas páginas são fontes públicas secundárias, não substituem o livro licenciado.


## 35. Blocos completos de Demos, Galvan e Hypnos Magen — 9 de dezembro de 2026

A ficha de **Criar Magen** recebeu três blocos independentes no campo `statBlock`, exibidos sob **Bloco de Estatísticas** quando o usuário expande a magia.

- **Demos Magen:** Construto Médio, CA 16, 51 PV, ND 2 (450 XP), espada grande e besta leve.
- **Galvan Magen:** Construto Médio, CA 14, 68 PV, ND 3 (700 XP), voo com pairar, imunidade a dano elétrico, Toque Eletrizante e Descarga Estática com recarga.
- **Hypnos Magen:** Construto Médio, CA 12, 34 PV, ND 1 (200 XP), telepatia de 9 m, Chicote Psíquico e Sugestão.

Os três blocos incluem atributos, deslocamento, imunidades, imunidades a condições, sentidos, idiomas, bônus de proficiência, Fim Ígneo, Resistência à Magia e Natureza Incomum, além das respectivas ações.

### Validação automatizada

O workflow agora verifica os títulos dos três blocos, seus Desafios e XP, a Descarga Estática do Galvan e o Chicote Psíquico do Hypnos. O novo campo reaproveita o componente de estatísticas que já renderiza as nove invocações de Tasha.

### Limite

A consulta das três fichas ocorre diretamente na magia **Criar Magen**; o projeto ainda não possui uma biblioteca geral de criaturas independente. As regras foram cotejadas com referências públicas secundárias; a revisão literal com o exemplar licenciado continua pendente.


Referências secundárias de conferência: [Demos Magen — Onyx](https://onyx5e.com/en/bestiary/demos-magen/), [Galvan Magen — Onyx](https://onyx5e.com/en/bestiary/galvan-magen/), [Hypnos Magen — Onyx](https://onyx5e.com/en/bestiary/hypnos-magen/). O índice oficial de monstros do D&D Beyond também lista as três criaturas como conteúdo de *Icewind Dale: Rime of the Frostmaiden*: [Demos Magen](https://www.dndbeyond.com/monsters?page=41), [Galvan Magen](https://www.dndbeyond.com/monsters?page=63) e [Hypnos Magen](https://www.dndbeyond.com/monsters?page=87). A conferência literal com o exemplar licenciado continua pendente.


## 36. Consolidação de cinco duplicatas na biblioteca 5.5e — 9 de dezembro de 2026

Uma comparação dos lotes tardios identificou cinco IDs 5.5e declarados duas vezes em funções de catálogo diferentes. As cópias parciais foram removidas, preservando os registros com dados mais completos:

- **Nuvem Incendiária (*Incendiary Cloud*):** mantida uma única declaração; corrigida para esfera de 6 m, 10d8 de dano de fogo, salvaguarda de Destreza, teste quando surge/entra/move-se para o espaço/termina o turno, limite de uma vez por turno, movimento de 3 m para longe do conjurador e dispersão por vento forte.
- **Nevasca (*Sleet Storm*):** preservada a ficha com cilindro de 6 m de raio e 12 m de altura, componente guarda-chuva em miniatura, área Pesadamente Obscurecida, terreno difícil, chamas expostas apagadas e salvaguarda de Destreza para evitar Caído e perda de Concentração.
- **Conjurar Elemental (*Conjure Elemental*):** mantida a entrada completa com dano inicial de 8d8, condição Contido, repetição da salvaguarda e 4d8 em falha subsequente, além da progressão de espaço.
- **Telecinese (*Telekinesis*):** mantida uma única ficha e ampliada a regra para criaturas e objetos Enormes ou menores, Ação Mágica recorrente, salvaguarda de Força, deslocamento de até 9 m, condição Contido, queda da criatura suspensa e controle preciso de objetos.
- **Muralha de Pedra (*Wall of Stone*):** preservada uma única ficha com dez painéis contíguos, espessuras alternativas, reação para escapar de cerco, necessidade de fusão/suporte em pedra, apoios para vãos maiores, CA 15, PV por espessura, imunidades e permanência após Concentração integral.

### Integridade e testes

- [x] Uma declaração de catálogo para cada um dos cinco IDs.
- [x] Nome canônico pesquisável em inglês e PT-BR para Nuvem Incendiária.
- [x] Assertions do workflow para a quantidade de declarações e detalhes críticos.
- [ ] Validar o novo commit por CI Android, assinatura e empacotamento.
- [ ] Prosseguir com os demais grupos duplicados; a limpeza completa ainda está pendente.

### Fontes oficiais de consulta

As regras foram comparadas com as descrições oficiais de 2024 no D&D Beyond Basic Rules: [Nuvem Incendiária](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), [Nevasca](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), [Telecinese](https://www.dndbeyond.com/spells/2619157-telekinesis), e [Muralha de Pedra](https://www.dndbeyond.com/spells/2619200-wall-of-stone). Conjurar Elemental também foi conferida na seção de descrições oficiais de magias 2024. O texto completo de livro licenciado e eventuais erratas ainda precisam de cotejo literal.


## 36. Preservação de magias personalizadas com nomes coincidentes — 9 de dezembro de 2026

A revisão encontrou um caso em que a deduplicação por nome podia agrupar uma magia personalizada com uma magia oficial de mesmo nome. Como a rotina escolhia uma única entrada por grupo, a personalizada podia deixar de aparecer na lista, apesar de continuar salva localmente. A seleção após salvar também podia expandir a ficha oficial em vez da ficha personalizada.

A correção separa a identidade de deduplicação por origem: entradas oficiais continuam deduplicadas entre si e entradas personalizadas continuam deduplicadas entre si, mas uma não elimina a outra. Após salvar, a interface localiza a entrada personalizada pelo nome normalizado e expande seu próprio ID.

O workflow Android recebeu assertions para a nova chave de deduplicação e para a seleção da entrada personalizada. A compilação e os testes funcionais ainda precisam ser confirmados pela nova execução da CI e por teste no aplicativo.


## 37. Segunda leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram comparadas as declarações redundantes de cinco magias 5.5e: **Desintegrar**, **Inverter a Gravidade**, **Dominar Monstro**, **Terremoto** e **Tentáculos Negros**. Os campos de regra, salvaguarda, área e progressão eram equivalentes entre as chamadas duplicadas. Foi mantida a declaração de catálogo mais antiga e removida a chamada posterior repetida.

A verificação automatizada agora exige uma única chamada `sp(...)` para cada ID e ausência de chamada `s(...)` secundária. Nenhum dado mecânico distinto foi removido neste lote. As outras duplicatas identificadas continuam em revisão, especialmente os grupos de 2014; esta rodada não declara a limpeza geral concluída.

### Integridade

- [x] Cinco IDs inspecionados individualmente.
- [x] Campos mecânicos duplicados comparados antes da remoção.
- [x] Uma declaração por ID preservada.
- [x] Assertions de contagem e ausência de segunda declaração adicionadas.
- [ ] CI Android, assinatura e empacotamento do commit atual concluídos.


## 38. Terceira leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram consolidados mais cinco IDs 5.5e que apareciam em dois lotes: **Banimento**, **Piscar**, **Clarividência**, **Comunhão** e **Conjurar Animais**. A declaração mais completa foi preservada em cada caso, removendo-se a segunda chamada redundante.

Na revisão dos campos não sobrepostos:
- **Banimento:** o resumo agora explicita o retorno da criatura nativa do plano de conjuração quando a magia termina, mantendo o banimento permanente quando aplicável a criatura extraplanar após Concentração integral.
- **Clarividência:** o registro preserva a escolha entre visão e audição, o sensor sem interação física e a possibilidade de percepção por criatura capaz de vê-lo ou detectá-lo.
- **Comunhão:** a resposta é limitada ao conhecimento da entidade contatada; conjurações repetidas antes de um Descanso Longo podem resultar em ausência de resposta.
- **Piscar** e **Conjurar Animais:** permaneceram as regras mais extensas, com retorno entre planos, gatilhos, movimentação da matilha, alcance e progressão.

O workflow exige uma única declaração `sp(...)` por ID e nenhuma chamada secundária `s(...)`, além de verificar os detalhes mesclados. Esta rodada não certifica o cotejo literal com os livros licenciados e não representa a conclusão da deduplicação geral.


## 39. Quarta leva de deduplicação da biblioteca 5.5e — 9 de dezembro de 2026

Foram consolidados cinco pares adicionais de declarações repetidas:

- **Explosão Solar:** preservada a área de 18 m de raio e 12d6 radiante, mantendo a salvaguarda de Constituição que reduz o dano à metade e evita a cegueira em sucesso, a cegueira em falha e a dissipação de Escuridão mágica. O componente agora registra fogo e um pedaço de pedra solar.
- **Ressurreição Verdadeira:** a ficha mantém água benta e diamantes de 25.000 PO consumidos, retorno com todos os PV, neutralização de venenos/doenças/contágios mágicos, remoção de maldições, recriação do corpo, restauração de membros e retorno de uma criatura que era morta-viva à forma não-morta-viva.
- **Animar Objetos:** preservado o bloco detalhado de Objetos Animados, incluindo tamanho/quantidade, CA, PV, atributos, imunidades, sentidos, iniciativa, comandos, dano por tamanho e progressão.
- **Animar Mortos:** preservados os comandos detalhados, o limite de alcance, manutenção do controle por 24 horas e progressão de duas criaturas adicionais por nível de espaço acima do 3º.
- **Encontrar Montaria:** mantida a ficha detalhada da Montaria Sobrenatural, com CA, PV, atributos, telepatia, Vínculo Vital, ataque, traço especial das formas e a progressão que define CA/PV e concede voo com espaço de 4º círculo ou superior.

### Integridade e validação

- [x] Uma declaração de catálogo por ID para os cinco registros.
- [x] Campos únicos combinados nas fichas retidas.
- [x] Assertions automáticas para contagem, componentes, salvaguardas, blocos, progressão e características.
- [ ] Novo build Android com compilação, assinatura e empacotamento.
- [ ] Continuar a auditoria de duplicatas 2014.

Esta rodada é a quarta de consolidação da biblioteca 5.5e. A conclusão é limitada aos 20 pares identificados e tratados nesta série, não a toda e qualquer duplicação histórica do catálogo.


## 40. Primeira leva de deduplicação da biblioteca D&D 5e 2014 — 9 de dezembro de 2026

Foram consolidados cinco IDs 2014, preservando uma única declaração por magia:

- **Banimento:** retorno do alvo nativo do plano ao espaço original ou mais próximo livre; alvo de outro plano retorna ao plano natal e, se a magia acabar antes de um minuto, reaparece; concentração integral impede seu retorno. Incluída a progressão que afeta uma criatura adicional por nível do espaço acima do 4º.
- **Piscar:** retorno no início do turno e ao término da magia em espaço livre visível a até 3 m do local onde desapareceu; se não houver espaço, retorno ao espaço desocupado mais próximo, com desempate aleatório. Incluídos os limites sensoriais e de interação enquanto no Plano Etéreo e o encerramento como ação.
- **Clarividência:** alcance ajustado para uma milha (1,6 km); foco de pelo menos 100 PO com chifre cravejado para audição ou olho de vidro para visão; sensor em local familiar ou evidente, visão/audição selecionável e alternável como ação, possibilidade de ser visto por criaturas capazes de perceber o sensor.
- **Comunhão:** incenso e frasco de água benta ou profana; até três perguntas de sim/não antes do fim da magia; respostas corretas, resposta incerta quando a informação ultrapassa o conhecimento da entidade e chance cumulativa de 25% de ausência de resposta por conjuração adicional antes do próximo Descanso Longo.
- **Conjurar Animais:** escolhas de uma besta ND 2 ou menor, duas ND 1, quatro ND 1/2 ou oito ND 1/4; espíritos feéricos amistosos, iniciativa em grupo, comandos verbais, defesa sem comando, desaparecimento a 0 PV/fim da magia e progressão em espaços de 5º/7º/9º círculo.

### Integridade e validação

- [x] Uma declaração `sp(...)` por ID.
- [x] Nenhuma chamada secundária `s(...)` remanescente para os cinco IDs.
- [x] Assertions para detalhes de Comunhão, Clarividência e progressão de Conjurar Animais.
- [ ] Novo build Android, assinatura e empacotamento concluídos.
- [ ] Revisar os demais grupos duplicados 2014.

Fontes oficiais de referência: [Basic Rules 2014 — Banimento](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Piscar](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Clarividência](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Comunhão](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) e [Conjurar Animais](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Os detalhes foram cotejados nas descrições individuais dessas magias.


## 41. Segunda leva de deduplicação e correção da biblioteca 2014 — 9 de dezembro de 2026

Foram consolidadas cinco magias 2014, preservando uma declaração por ID e corrigindo pontos comparados com as descrições oficiais do SRD 5.1:

- **Desintegrar:** salvaguarda de Destreza; sucesso evita todo o dano. Em falha, 10d6 + 40 de força; se reduzir uma criatura a 0 PV, ela e seus pertences não mágicos viram pó, sendo restaurável apenas por Ressurreição Verdadeira ou Desejo. Objetos não mágicos Grandes ou menores e criações de força são destruídos automaticamente; objetos Enormes ou maiores perdem apenas 3 m cúbicos; itens mágicos são imunes. Mantida a progressão de +3d6 por nível do espaço acima do 6º.
- **Nuvem Incendiária:** salvaguarda de Destreza (não Constituição); 10d8 de fogo quando surge, quando uma criatura entra pela primeira vez no turno ou termina o turno na área; esfera de 6 m de raio, Pesadamente Obscurecida, espalha-se ao redor de esquinas, move-se 3 m para longe do conjurador no início de cada turno e é dispersa por vento moderado ou mais rápido.
- **Terremoto:** escola corrigida para Evocação; círculo de 30 m de raio; o solo vira Terreno Difícil, concentração no chão exige salvaguarda de Constituição, criaturas fazem salvaguarda de Destreza ao conjurar e no fim de cada turno para evitar Caído, abrem-se 1d6 fissuras, estruturas recebem 50 de dano contundente e podem desabar, com regra de dano e soterramento.
- **Compulsão:** criaturas incapazes de ser Enfeitiçadas têm sucesso automático; criaturas afetadas usam o máximo possível do deslocamento na direção horizontal escolhida como Ação Bônus; podem agir antes de se mover, repetir a salvaguarda depois do movimento, não são forçadas a entrar em perigo obviamente mortal e provocam Ataques de Oportunidade.
- **Conjurar Elemental:** componentes diferenciados para Ar, Terra, Fogo e Água; cubo de 3 m; elemental apropriado de ND 5 ou menor; iniciativa e turno próprios; amistoso e obediente a comandos verbais; sem comando, defende-se sem agir; se a Concentração quebrar, torna-se hostil, não pode ser dispensado e desaparece uma hora após a invocação. A progressão aumenta o ND máximo em 1 por nível do espaço acima do 5º.

### Integridade e validação

- [x] Um registro `sp(...)` por ID para os cinco IDs.
- [x] Nenhuma declaração secundária `s(...)` preservada.
- [x] Assertions para salvaguardas, componentes, regras, escola e progressão.
- [ ] Novo build Android, assinatura e empacotamento.
 
Fontes oficiais consultadas: [Desintegrar](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Nuvem Incendiária](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Terremoto](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), [Compulsão](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) e [Conjurar Elemental](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Os trechos relevantes estão nas descrições individuais da edição 2014.


## Estado corrente da branch de integração — 9 de dezembro de 2026

Esta seção registra a fotografia da branch validation/supplement-audit-current-2026-12-09, apresentada na PR #30 para main, e não altera os resultados históricos documentados nas seções anteriores.

- A varredura global da fonte atual encontrou 872 declarações Kotlin s(...)/sp(...) e 872 IDs únicos, sem IDs repetidos.
- Foram consolidadas as 12 declarações redundantes restantes da biblioteca 2014: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água.
- As correções mecânicas incluíram a duração sem Concentração de Globo de Invulnerabilidade, os testes contestados de Telecinese, os efeitos de cerco e sustentação de Muralha de Pedra, a salvaguarda e cegueira de Raio Solar, as áreas de Tempestade de Fogo, a progressão de Dominar Monstro e o limite de distância de Parar o Tempo.
- Animar Objetos agora apresenta estatísticas por tamanho e não recebe uma regra de aumento de alvos por nível de espaço, que não existe no texto de 2014. A ficha também registra o retorno à forma de objeto e a transferência do dano excedente.
- O workflow Android executa uma verificação global de IDs repetidos e assertions específicas para as 17 magias 2014 consolidadas ao longo das últimas rodadas.
- O status de catálogo não substitui compilação nem testes no dispositivo. A PR #30 está aberta e mergeável, mas o head final ainda depende de uma execução real da CI Android, da verificação de assinatura e do empacotamento dos artefatos.
- O cotejo editorial literal com exemplares licenciados e erratas, assim como o teste funcional no aplicativo, continua pendente.


## 42. Varredura global de IDs únicos — 9 de dezembro de 2026

A mesma rotina estática usada pelo workflow Android foi executada sobre a versão atual de `overlay/SpellLibrary.kt`. Resultado: **872 declarações de catálogo (`s(...)` e `sp(...)`) e 872 IDs únicos**, sem nenhum ID declarado mais de uma vez. A verificação cobre registros 2014, 2024 e suplementares.

As duplicatas locais tratadas foram: 20 pares 5.5e identificados nas rodadas 30–33 e 17 fichas 2014 específicas tratadas nas rodadas 34–36. Os dados mecânicos exclusivos de cada edição foram preservados; as entradas 2014 e 2024 não foram fundidas.

O workflow Android já contém a auditoria global para falhar se uma duplicata voltar a ser introduzida. O head atual da PR #30 ainda não possui uma execução de compilação Android, assinatura e empacotamento confirmada. A execução PR anterior reportada com falha utilizava um commit anterior à correção do parâmetro de progressão de Banimento; os eventos `push` subsequentes do branch de validação não criaram jobs. Não declarar a rodada validada por build até que uma execução de CI com job real conclua com sucesso.

Permanecem pendentes os testes funcionais em aplicativo/dispositivo e o cotejo literal com exemplares licenciados e erratas.


## 44. Estado de integração da PR #30 — 9 de dezembro de 2026

A PR #29 foi encerrada como supersedida. A PR #30 é a única proposta aberta para integrar o trabalho na `main`. A varredura global encontrou 872 declarações de catálogo e 872 IDs únicos. O workflow contém auditoria estática global para impedir o retorno de IDs repetidos.

A compilação Kotlin identificou anteriormente um argumento de progressão inválido na ficha Banimento 2014 (`up`); o código foi corrigido para `higher`, conforme a assinatura do helper `nextSpellBatch`. A execução de PR com falha usava o commit anterior à correção, e as execuções de push da branch de validação não criaram jobs. Consequentemente, o APK assinado e os artefatos do head final ainda não estão confirmados. A integração deve aguardar uma execução CI com job real e conclusão de sucesso.

Também permanecem pendentes teste funcional em dispositivo/emulador e cotejo editorial literal com exemplares licenciados e erratas.


## 28. Ajustes de metadados — Explorer's Guide to Wildemount (9 de dezembro de 2026)

A revisão da entrada **Estrela Negra (*Dark Star*)** confirmou que suas regras mecânicas já estavam completas no helper da branch de integração: esfera de até 12 m de raio, componente material consumido (fragmento de ônix e uma gota do sangue do conjurador), 8d10 de dano de força, salvaguarda de Constituição, escuridão mágica, terreno difícil, ausência de som, imunidade a dano trovejante dentro da esfera, surdez, impedimento de componentes verbais e desintegração ao reduzir a criatura a 0 PV. O ajuste desta rodada corrige o nome da subclasse para **Graviturgista** e liga “Dark Star” ao nome PT-BR para permitir pesquisa pelo título original.

Também foram adicionados aliases em inglês para as outras 14 magias do mesmo subconjunto: *Fortune's Favor*, *Gift of Alacrity*, *Gravity Fissure*, *Gravity Sinkhole*, *Immovable Object*, *Magnify Gravity*, *Pulse Wave*, *Ravenous Void*, *Reality Break*, *Sapping Sting*, *Temporal Shunt*, *Tether Essence*, *Time Ravage* e *Wristpocket*. O mapa canônico passa de 291 para **306 pares** inglês/PT-BR. Os nomes portugueses permanecem os títulos exibidos no catálogo; os nomes originais passam a ser pesquisáveis. Referências de conferência: a lista e a descrição de *Dark Star* em *Explorer's Guide to Wildemount*, p. 186–187, e a seção oficial de Dunamancia. A conferência literal final deve continuar respeitando o acesso ao livro licenciado.

O workflow passa a proteger o alias, a classe, a área, o dano e a regra de silêncio de Estrela Negra. O build Android desta rodada ainda depende da execução da CI após o commit.


## 29. Aliases originais das magias XGE — 9 de dezembro de 2026

Foram adicionados títulos em inglês pesquisáveis para as 94 magias XGE presentes no catálogo. Os rótulos em português existentes foram preservados. A fonte de conferência dos nomes é a lista de magias e o capítulo 3 de *Xanathar's Guide to Everything*, disponível no índice oficial de D&D Beyond. A implementação usa o campo `englishName`, que participa do filtro de pesquisa e é mostrado abaixo do título da magia. O workflow verifica a cobertura exata de 94 IDs XGE no mapa canônico.


## 30. Sopro de Dragão — lacuna final da lista XGE (9 de dezembro de 2026)

A comparação da lista XGE revelou 94 registros suplementares XGE, mas a lista do livro contém 95 magias. *Dragon's Breath* (Sopro de Dragão, p. 154) estava presente somente na biblioteca 2024 com ID `55-sopro`. Foi incluído o registro distinto de 2014 com ID `5e-sopro-de-dragao`, fonte XGE, ação para exalar, cone de 4,5 m, 3d6 de um dos cinco tipos de dano, salvaguarda de Destreza e +1d6 por nível do espaço acima do 2º. A ficha 2024 permanece separada e usa Ação Mágica para a exalação.


## 31. Aliases originais dos demais suplementos — 10 de dezembro de 2026

Foram incluídos os títulos ingleses pesquisáveis de 54 entradas de Tasha's Cauldron of Everything, Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica, Acquisitions Incorporated, Astral Adventurer's Guide, The Book of Many Things, Strixhaven: A Curriculum of Chaos, Icewind Dale: Rime of the Frostmaiden, Lost Laboratory of Kwalish, Planescape: Sigil and the Outlands e Eberron: Forge of the Artificer. Os títulos em português permanecem intactos. As listas de TCE, FTD, AI, AAG, SCC e LLK foram conferidas com índices públicos dos respectivos livros; BMT, IDRotF, GGR, Planescape e Eberron foram verificados contra listas e referências de seus suplementos. A cobertura será validada por assertion específica no workflow.


## 32. Cobertura integral de aliases e regras de progressão — 10 de dezembro de 2026

A auditoria comparou 230 IDs suplementares únicos com 230 pares de nomes PT-BR/inglês no mapa canônico, encontrando cobertura completa. Em seguida, comparou os 92 registros que trazem o placeholder de progressão em espaços superiores com as 92 entradas da tabela `verifiedSupplementUpcasting`; os conjuntos de IDs são idênticos. O CI passa a falhar para qualquer alias suplementar ausente ou regra de progressão genérica sem correspondência individual, assim como para uma regra órfã que não corresponda a um marcador.


## 33. Servo Homúnculo — bloco escalável da publicação de 2025 (10 de dezembro de 2026)

A entrada `supp-efa-homunculusservant` estava resumida e não apresentava o bloco de estatísticas próprio. Foi completada com a regra do componente consumido, substituição de homúnculo anterior, descrição de aparência, escalonamento por nível do espaço e bloco com CA 13, PV 5 + 5 por nível, deslocamentos, atributos, imunidades, sentidos, telepatia, Evasão, Vínculo Mágico, Golpe de Força e Canalizar Magia. A implementação refere-se à magia publicada em *Eberron: Forge of the Artificer* (2025), não à infusão homônima de *Eberron: Rising from the Last War* (2019).


## 34. Invocar Espírito Dracônico — bloco completo (10 de dezembro de 2026)

A entrada `supp-ftd-summondraconicspirit` recebeu o bloco de estatísticas do livro *Fizban's Treasury of Dragons*: CA 14 + nível da magia, PV 50 + 10 por espaço acima do 5º, deslocamentos, atributos, resistências distintas por família dracônica, imunidades, sentidos, idiomas, Resistências Compartilhadas, Multiataque, Rasgar e Arma de Sopro. A implementação usa as regras da versão publicada do livro e não a versão preliminar de Unearthed Arcana.


## 35. Escopo da validação dos blocos TCE — 10 de dezembro de 2026

A assertion dos nove blocos de invocação TCE foi ajustada para contar os campos de Desafio e Bônus de Proficiência exclusivamente dentro da função `withTashaSummonStatBlocks()`. Isso evita falso positivo causado por outras fichas de criatura, como o Espírito Dracônico, sem afrouxar a validação das nove invocações.

## 36. Auditoria integral dos construtores e correção de Borrifo Ácido — 9 de dezembro de 2026

A expressão de auditoria anterior verificava apenas chamadas `s(...)` e `sp(...)`. Ela não contava registros declarados por `spell(...)` nem por construtores diretos `LibrarySpell(...)`. A verificação foi ampliada para os quatro formatos. Na fonte atual foram identificadas **953 declarações estáticas e 953 IDs únicos**, sem IDs repetidos: 783 chamadas `s(...)`, 89 `sp(...)`, 67 `spell(...)` e 14 `LibrarySpell(...)`. O total anterior de 872 correspondia somente aos dois primeiros formatos e não deve ser tratado como inventário completo.

A revisão de completude confirmou que os **230 registros suplementares** possuem uma descrição mecânica detalhada, seja diretamente no cadastro, seja nos complementos aplicados pelo pipeline do catálogo. As 94 entradas XGE têm 94 complementos mecânicos individualizados e cobertura integral no mapa de classes.

Foi localizada uma lacuna real em **Borrifo Ácido (D&D 5e/2014)**: a ficha tratava incorretamente o efeito como uma pequena explosão em esfera. A regra original seleciona uma criatura ou duas criaturas visíveis a até 1,5 m uma da outra; cada alvo faz seu próprio teste de Destreza. A área foi substituída por uma descrição de alvos, a descrição foi corrigida e a regra foi detalhada. Dano e progressão de truque já estavam corretos. Fonte: [Basic Rules 2014 — Acid Splash](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

Também foi separado o atributo **Ritual** dos campos de Ataque e Efeitos. O modelo, a deduplicação, a ficha expandida, o cadastro de magias personalizadas e a busca foram ajustados para usar um booleano próprio. Magias cujo tempo já contém “ritual” são reconhecidas automaticamente; os suplementos com marcação ritual em campo legado recebem tratamento explícito. A CI agora protege o novo atributo e a pesquisa por campos mecânicos.

A validação Android do commit com a auditoria ampliada ainda precisa concluir. A alteração permanece na branch de trabalho; não houve integração à `main`.


## 36. Componentes materiais específicos das magias XGE — 10 de dezembro de 2026

Foram substituídos 31 valores genéricos de componentes por descrições específicas de materiais conforme as entradas de *Xanathar's Guide to Everything*. A tabela registra valores mínimos e consumo quando previsto na fonte, incluindo Cerimônia, Criar Homúnculo, Aurora, Bosque Druídico, Invulnerabilidade, Fortaleza Imponente, Sombra de Moil, Cárcere da Alma, Invocar Demônio Maior, Invocar Demônios Menores e outras. A CI compara o conjunto dos 31 IDs e rejeita valores ainda iguais a `V, S, M`.


## 37. Componentes de TCE, EGW e suplementos associados — 10 de dezembro de 2026

Foram acrescentados 30 componentes verificados além da tabela XGE: 12 entradas de *Tasha's Cauldron of Everything*, nove de *Explorer's Guide to Wildemount*, três de *Fizban's Treasury of Dragons*, e entradas de *Acquisitions Incorporated*, *Astral Adventurer's Guide*, *Strixhaven*, *Icewind Dale: Rime of the Frostmaiden* e Planescape. Os detalhes incluem materiais de preço mínimo e itens consumidos quando previsto na fonte. A CI compara o conjunto dos 61 IDs e proíbe que a tabela contenha apenas o marcador `V, S, M`.


## 38. Componentes materiais de BMT, Strixhaven e Lost Laboratory — 10 de dezembro de 2026

Foram adicionados cinco componentes verificados: os três de *The Book of Many Things*, o de *Wither and Bloom* em *Strixhaven: A Curriculum of Chaos* e o de *Galder's Tower* em *Lost Laboratory of Kwalish*. O teste de integridade da tabela de componentes foi atualizado para exigir 66 entradas distintas.

## 39. Harmonização das variantes 5.5e e aliases alternativos — 9 de dezembro de 2026
A revisão individual dos grupos com nomes repetidos encontrou registros antigos que seriam ocultados pela deduplicação por nome, mas ainda continham metadados divergentes. As correções preservam os IDs e mantêm as edições separadas.

- **Bolha Ácida (2024):** a área continua sendo uma esfera de 1,5 m de raio, mas a regra foi corrigida para atingir todas as criaturas dentro dela. Cada criatura realiza seu próprio teste de Destreza e sofre 1d6 de dano ácido em falha. A ficha anterior limitava indevidamente a escolha a uma ou duas criaturas, regra que pertence à versão 2014.
- **Borrifo Ácido (2014):** permanece com a regra própria da edição 2014: escolher uma criatura ou duas criaturas visíveis a até 1,5 m uma da outra; cada alvo realiza seu próprio teste de Destreza. Foi adicionado o alias original *Acid Splash* à ficha 2014, mantendo *Bolha Ácida* como o nome 2024.
- **Fogo das Fadas (2024):** a ficha alternativa agora registra Bardo e Druida, em vez de somente Druida.
- **Luz do Dia (2024):** a ficha alternativa agora registra as cinco classes da fonte: Clérigo, Druida, Paladino, Patrulheiro e Feiticeiro. A descrição também contempla a conjuração em um ponto no alcance ou em um objeto, com a regra da luz solar e da dissipação de Escuridão.

Foram acrescentados aliases em inglês e nomes PT-BR para 41 IDs alternativos, incluindo os registros de Detectar Magia, Boca Encantada, Relâmpago, Perdição, Visão no Escuro, Círculo da Morte, Dedo da Morte, Palavras de Poder, Parar o Tempo, Sinal de Esperança, Comunhão com a Natureza, Bordão Místico, Sexto Sentido e Borrifo Ácido. O mapa de aliases passa por uma assertion que exige os IDs alternativos e falha diante de chaves repetidas.

### Integridade atual do catálogo

- **953** declarações estáticas nos construtores `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`.
- **953** IDs únicos, sem declarações duplicadas.
- **230/230** registros suplementares com alias em inglês.
- **94/94** magias XGE com regra mecânica individualizada e mapeamento de classes.
- **66** componentes materiais suplementares especificados.
- **92** regras individualizadas de progressão em espaços superiores.
- Nenhum dos 953 registros apresenta lacuna nos campos obrigatórios de nome, escola, tempo de conjuração, alcance, componentes, duração, classes ou descrição.

Fontes de conferência: [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), especialmente *Acid Splash*, *Faerie Fire*, *Darkvision* e *Daylight*; [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), para *Acid Splash* 2014.

A execução Android **#520** concluiu com compilação, verificação da assinatura e empacotamento bem-sucedidos em um commit anterior à harmonização destas variantes e aliases. O head atual ainda precisa de uma execução CI completa; esta rodada não foi integrada à `main`.


## 39. Robustez da busca do mapa canônico — 10 de dezembro de 2026

O workflow foi corrigido para localizar `canonicalPtBrSpellNames` sem pressupor que a declaração seja escrita diretamente como `= mapOf(`. Isso evita falha falsa quando a declaração usa tipo genérico explícito, sem alterar o mapa de nomes ou a lógica de busca.


## 40. Cobertura da tabela de componentes suplementares — 10 de dezembro de 2026

A verificação automatizada foi corrigida para reconhecer todos os IDs de suplementos, não apenas XGE. Agora compara os 66 pares chave/valor e exige 66 IDs únicos, além de bloquear o marcador genérico de componentes. A mudança corrige a contagem do teste sem alterar os componentes cadastrados.


## 41. Componentes de Arcana Unleashed e Forgotten Realms: Heroes of Faerûn — 10 de dezembro de 2026

Foram adicionados componentes específicos para 14 magias de *Arcana Unleashed* e 10 de *Forgotten Realms: Heroes of Faerûn*. Materiais caros e consumidos estão descritos, incluindo os de Hindsight, Invulnerability, Iron Body, Death Armor, Deryan's Helpful Homunculi, Alustriel's Mooncloak e Elminster's Effulgent Spheres. Doomtide inclui, além de fuligem e enguia seca, a nota do requisito de três pérolas negras de Pandemônio consumidas para a modalidade de Magia de Círculo. O teste do workflow foi ampliado para 90 componentes únicos.


## 42. Componentes finais e exceções dedicadas — 10 de dezembro de 2026

A tabela de componentes específicos foi ampliada para 91 IDs únicos. A variante AU de *Wither and Bloom* recebeu uma entrada própria para a videira murcha torcida em laço, distinta da entrada de Strixhaven. O componente do Servo Homúnculo 2025 foi validado separadamente como gema ou cristal de pelo menos 100 PO, consumido. O workflow verifica tanto a contagem global quanto essas duas regras.

## 43. Preservação de reedições com mudanças mecânicas — Arcana Unleashed (10 de dezembro de 2026)

A comparação entre registros suplementares de mesmo nome revelou cinco pares em que Arcana Unleashed apresenta uma versão com mudança mecânica relevante. A deduplicação anterior agrupava pelo título normalizado e poderia esconder a versão revisada. Os 10 IDs dessas cinco duplas agora são preservados como variantes independentes e a origem aparece na ficha recolhida:

- **Sesta Mágica:** XGE e AU já permitem escolher uma criatura voluntária adicional por nível do espaço acima do 3º. As regras são equivalentes; as entradas foram consolidadas, a classe Artífice foi incluída no mapa XGE, a fonte combinada é preservada e ambas recebem o componente correto (uma pitada de areia).
- **Drenar Vitalidade:** XGE causa 4d8 em falha, depois 4d8 por Ação em turnos posteriores; AU causa 6d8 inicialmente e 2d8 em turnos posteriores como Ação Bônus, com a progressão da versão revisada.
- **Dragão Ilusório:** a versão AU causa 6d6 no sopro (a versão XGE causa 7d6) e faz inimigos que falham na salvaguarda de Sabedoria soltarem o que estiverem segurando. O sopro usa cone de 18 m e salvaguarda de Inteligência; criaturas que identificam a ilusão têm Vantagem para resistir ao medo e ao sopro.
- **Inundação de Energia Negativa:** XGE causa 5d12 e anima um zumbi que persegue a criatura visível mais próxima; AU causa 3d10 + 25 e um Humanoide morto por ela retorna como Zumbi que obedece a ordens verbais por 24 horas. A versão AU concede 3d10 PV temporários a Mortos-vivos.
- **Palavra de Poder: Dor:** XGE mantém a duração indicada como Instantânea e seus efeitos próprios; AU tem duração de 1 minuto, causa 6d8 de dano de força e aplica Enfeitiçado a alvos com até 100 PV.
- **Murchar e Florescer:** Strixhaven causa 2d6 de dano necrótico; AU causa 3d6 e esclarece que o modificador de conjuração é somado uma única vez à cura, mesmo quando a magia é aprimorada.

**Invulnerabilidade** também aparece em XGE e AU, mas a mecânica é inalterada; permanece como uma única ficha consolidada. **Lâmina do Desastre** foi reeditada em Forgotten Realms: Heroes of Faerûn com regras 2024; a biblioteca 5.5e mantém sua preferência explícita pela versão 2024, em vez de misturar os dados de Tasha.

A chave `spellDeduplicationKey` agora acrescenta o ID para as cinco duplas independentes. A ficha recolhida mostra o suplemento de origem para que versões homônimas sejam distinguíveis. Para registros equivalentes consolidados, a lista de fontes é combinada em vez de descartar uma das referências. O workflow protege os 10 IDs independentes, a consolidação de Sesta Mágica e as regras essenciais da versão AU de Dragão Ilusório.

### Integridade após a rodada

- **953** declarações estáticas e **953 IDs únicos**, sem duplicatas, abrangendo `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`.
- **496** aliases canônicos PT-BR/inglês, todos únicos.
- **230/230** magias suplementares com alias.
- **94/94** magias XGE com regra mecânica e mapeamento de classes individualizados.
- **93** componentes materiais suplementares específicos.
- **92** regras de progressão em espaços superiores.
- Nenhum campo obrigatório vazio nos 953 registros.

Referências de conferência para as mudanças de AU: [Enervation 2024](https://d20hero.online/2024/spells/enervation/), [Negative Energy Flood 2024](https://dnd2024.wikidot.com/spell%3Anegative-energy-flood), [Illusory Dragon AU](https://dnd.huijiwiki.com/wiki/%E6%B3%95%E6%9C%AF/Arcana_Unleashed/Illusory_Dragon), [Wither and Bloom AU](https://d20hero.online/2024/spells/wither-and-bloom/), [Catnap e progressão AU](https://hardcodex.com/artificer/?edition=2024&lang=en&spellbook=), [Power Word Pain AU](https://d20hero.online/2024/spells/power-word-pain/), e a análise de alterações nas reedições de AU em [Dungeon Mister](https://dungeonmister.com/guides/spells/spells-arcana-unleashed-dnd-2024/).

A auditoria estática e a preparação da assinatura do workflow Android mais recente já passaram; a execução ainda está na etapa de compilação do APK. Não declarar o head validado até as etapas de compilação, verificação da assinatura e empacotamento terminarem com sucesso. Nenhuma integração à `main` foi feita.


## Revisão individual — Devastação Temporal (10 de dezembro de 2026)

A conferência da regra de *Time Ravage* identificou que o texto mecânico mencionava apenas *Restauração Maior* de 9º círculo como forma de reverter o envelhecimento. A fonte também permite que *Desejo* encerre os efeitos e restaure a idade anterior do alvo. O campo mecânico foi completado e a CI recebeu uma assertion específica para impedir a omissão dessa opção. A alteração aguarda a execução do workflow no head atualizado.


## Correção individual — Comando (D&D 5e/2014) — 10 de dezembro de 2026

A comparação de **Comando** com as regras do SRD 5.1 encontrou omissões no resumo mecânico. A ficha agora registra que a magia não afeta mortos-vivos, criaturas que não entendem o idioma do conjurador ou alvos para os quais a ordem seja diretamente nociva; esclarece que a magia termina quando o alvo não consegue cumprir a ordem; detalha o comando Parar para criaturas voadoras; e especifica que alvos escolhidos com espaços superiores devem ficar a até 9 m uns dos outros. O exemplo antes chamado “Deitar” foi padronizado como **Prostrar-se** para corresponder ao efeito de deixar o alvo Caído.

A alteração está restrita ao ID `5e-comando`. O registro `55-comando` da edição 2024 foi preservado sem mudanças, pois a redação e os comandos dessa versão são diferentes. A lista de classes (Clérigo e Paladino) e os campos de nível, alcance, componentes e duração foram mantidos.

Fontes de conferência: [D&D Beyond — Basic Rules 2014, Command](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#Command); [Boteco do RPG — Comando, SRD 5.1](https://botecodorpg.com.br/sistemas/dnd-5e/magias/comando).

A validação de conteúdo foi feita por comparação textual com as fontes; a execução CI Android após este commit ainda precisa ser confirmada.


## Revisão editorial — Estrela Negra (10 de dezembro de 2026)

A ficha `supp-egw-darkstar` foi conferida com a descrição de *Dark Star* em *Explorer's Guide to Wildemount*. A regra de desintegração foi explicitada: quando o dano da magia reduz uma criatura a 0 PV, a criatura e tudo que estiver vestindo ou carregando são reduzidos a pó cinzento fino, com exceção dos itens mágicos. Permanecem registrados o raio máximo de 12 m, a escuridão mágica, o terreno difícil, o silêncio, a imunidade a dano trovejante para criaturas e objetos inteiramente dentro da esfera, a condição Surdo, a impossibilidade de conjurar magias com componente verbal e o dano de 8d10 de força com teste de Constituição para metade.

Fonte consultada: [Explorer's Guide to Wildemount — descrição de Dark Star](https://fliphtml5.com/DnD5E/Explorers-Guide-To-Wildemount/Explorers_Guide_To_Wildemount/187/).


## Revisão editorial — Círculo da Morte 2014/2024 (10 de dezembro de 2026)

As descrições das entradas de catálogo das duas edições foram alinhadas ao texto oficial: a esfera afeta **cada criatura na área**, sem restringir o efeito a criaturas vivas. A redação antiga foi removida das três declarações encontradas no catálogo. As regras mecânicas existentes foram preservadas: 2014 causa 8d6 de dano necrótico e aumenta em 2d6 por nível de espaço acima do 6º; 2024 causa 8d8 e aumenta em 2d8 por nível acima do 6º. Alcance, componentes, duração, teste de Constituição e dano pela metade em sucesso também foram mantidos.

Fontes: [D&D Beyond — Basic Rules 2014, Circle of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells) · [D&D Beyond — Basic Rules 2024, Circle of Death](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão editorial — Criar Mortos-Vivos 2014 (10 de dezembro de 2026)

A ficha 2014 estava resumida demais e omitia partes essenciais da regra. Foram completados os componentes materiais (terra de sepultura, água salobra e uma ônix negra de 150 PO por cadáver), a restrição de conjuração noturna, os alvos (até três cadáveres de humanoides Médios ou Pequenos), a criação de Carniçais, o comando por ação bônus a até 36 m, a duração de controle de 24 horas e a renovação do controle sem animar novos cadáveres. A progressão foi explicitada para espaços de 7º, 8º e 9º círculos, preservando as opções de ghasts, wights e Múmias indicadas pela regra. A ficha 2024 não foi alterada nesta rodada.

Fonte: [D&D Beyond — Basic Rules 2014, Create Undead](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).


### Ajuste da validação CI — Criar Mortos-Vivos

A primeira execução após a revisão falhou na etapa de auditoria estática porque uma assertion procurava a expressão “Espaço de 9º círculo” como se fosse o início do campo, mas a progressão está corretamente armazenada em um único texto iniciado por “Espaço de 7º círculo”. A assertion foi ajustada para verificar o trecho interno do 9º círculo. Também foi refinada a tradução do segundo pote material para deixar explícito que ele é de argila, conforme a fonte.


## Revisão editorial — Catapulta (10 de dezembro de 2026)

A entrada `supp-xge-catapult` foi corrigida. A magia não é de *Xanathar's Guide to Everything*: sua fonte é *Elemental Evil Player's Companion*. O ID foi mantido para preservar referências internas existentes. Foram completados o peso do objeto (1–5 lb, aproximadamente 0,5–2,5 kg), a exigência de não estar vestido ou carregado, o trajeto em linha reta de até 90 ft (27 m), a interrupção ao atingir uma superfície sólida, o teste de Destreza e o dano de 3d8 contundente tanto ao objeto quanto ao que ele atingir. A progressão foi corrigida: cada espaço acima do 1º aumenta o peso máximo em 5 lb (aprox. 2,5 kg) e o dano em 1d8. Classes registradas: Feiticeiro, Mago e Artífice.

Fonte: [D&D Beyond — Catapult, Elemental Evil Player's Companion](https://www.dndbeyond.com/spells/2372-catapult).


A conversão das unidades imperiais foi refinada para maior precisão: 1–5 lb corresponde aproximadamente a 0,45–2,27 kg, e cada espaço superior acrescenta aproximadamente 2,27 kg ao peso máximo.


### Ajuste de integração — Catapulta

A regra de progressão de Catapulta foi ligada ao campo de níveis superiores reconhecido pelo helper de dados suplementares. O mapa de classes também foi corrigido para incluir Artífice, além de Feiticeiro e Mago. O override fornece a mecânica detalhada e a fonte correta; o ID histórico `supp-xge-catapult` permanece estável para não quebrar referências.


Ajuste de CI — Catapulta: as assertions foram alinhadas ao modelo de dados do catálogo, no qual o dano base fica no campo `damageOrHealing` e a progressão é fornecida pelo mapa `verifiedSupplementUpcasting`. Não houve mudança na regra; apenas na correspondência entre teste e campo armazenado.


A assertion preexistente da classe Artífice foi atualizada para aceitar Catapulta além de Sesta Mágica, refletindo a ampliação correta do mapa de classes. Nenhuma regra de magia foi alterada nesta correção de teste.


## Revisão estrutural — Sesta Mágica (10 de dezembro de 2026)

A progressão individualizada já existia no mapa verificado (`+1 criatura voluntária por espaço acima do 3º`), mas o registro não encaminhava o marcador ao campo `higherLevels`. O marcador foi ligado ao argumento correto; o helper continua fornecendo a descrição mecânica completa da magia e agora também preenche a progressão exibida na seção “Em níveis superiores”.

Fonte: *Xanathar's Guide to Everything*, Catnap.


Correção de compilação: os registros XGE usam a assinatura local `s(..., area, damage, save, rules, up)`, com cinco argumentos opcionais após a fonte. Catapulta e Sesta Mágica foram ajustadas a essa assinatura; a progressão fica no argumento `up`, e a mecânica detalhada de Catapulta continua sendo fornecida pelo override verificado.


Ajuste final do marcador de progressão: os registros usam o texto literal do marcador no argumento `up`, conforme o contrato do auditor estático. Como o texto é idêntico à constante de runtime, o helper continua substituindo-o pela regra verificada; isso preserva a assinatura de cinco argumentos opcionais e evita erro de compilação.


## Auditoria dedicada — D&D: World of Warcraft Gameplay Expansion (10 de dezembro de 2026)

A auditoria ficou restrita ao suplemento *D&D: World of Warcraft Gameplay Expansion*. A página de suporte oficial do D&D Beyond confirma que o livro contém **69 magias novas**. A lista pública de magias foi usada como índice de cobertura por círculo e título; os resumos mecânicos foram redigidos para o catálogo em português, sem copiar blocos de texto extensos.

- [x] Comparar a relação do suplemento com overlay/SpellLibrary.kt.
- [x] Adicionar as **69 magias** como registros próprios, com IDs supp-wow-*.
- [x] Restringir o lote à edição 5.5e; a edição 2014 não recebe essas entradas.
- [x] Preencher círculo, escola, tempo de conjuração, alcance, componentes, duração, classe, resumo e campos mecânicos relevantes.
- [x] Manter os títulos originais em inglês pesquisáveis pelo campo englishName.
- [x] Evitar colisões de nomes com magias já existentes.
- [x] Preservar **Metamorfose em Massa** de XGE separada da versão WoW, que tem outra área, critério de alvo e efeitos.
- [x] Conferir a estrutura: 69 IDs WoW distintos; arquivo com 1.022 declarações estáticas e 1.022 IDs únicos, sem repetição de ID.
- [ ] Confirmar a execução de CI no commit atualizado, incluindo compilação Android, assinatura e empacotamento.

**Distribuição conferida por círculo:** truques 2; 1º círculo 17; 2º círculo 11; 3º círculo 14; 4º círculo 10; 5º círculo 8; 6º círculo 3; 7º círculo 1; 8º círculo 1; 9º círculo 2. **Total: 69.**

**Nomes incluídos por círculo:**

- **Truques:** Pulso Arcano (*Arcane Pulse*), Ira (*Wrath*).
- **1º círculo:** Golpe Azul (*Azure Strike*), Correntes de Gelo (*Chains of Ice*), Consumir Alma (*Consume Soul*), Aperto da Morte (*Death Grip*), Poder do Ébano (*Ebon Might*), Abraço Entrópico (*Entropic Embrace*), Investida Vil (*Fel Rush*), Armadilha Congelante (*Freezing Trap*), Nova Gélida (*Frost Nova*), Investida Infernal (*Infernal Strike*), Chama Viva (*Living Flame*), Fogo Lunar (*Moonfire*), Golpe Rúnico (*Rune Strike*), Golpe do Flagelo (*Scourge Strike*), Palavra Sombria: Dor (*Shadow Word: Pain*), Arremesso de Glaive (*Throw Glaive*), Sangue Vampírico (*Vampiric Blood*).
- **2º círculo:** Consagração (*Consecration*), Maldição da Agonia (*Curse of Agony*), Morte e Decomposição (*Death and Decay*), Sopro Onírico (*Dream Breath*), Erupção Ígnea (*Eruption*), Raio Ocular (*Eye Beam*), Espreita Feral (*Feral Prowl*), Marca Flamejante (*Fiery Brand*), Foice Gélida (*Frostscythe*), Rugido de Ursoc (*Roar of Ursoc*), Sigilo de Chamas (*Sigil of Flame*).
- **3º círculo:** Escamas Abrasadoras (*Blistering Scales*), Espinhos Demoníacos (*Demon Spikes*), Flor Esmeralda (*Emerald Blossom*), Rajada Gélida (*Flurry*), Prece Guiada (*Guided Prayer*), Mão de Gul'dan (*Hand of Gul'dan*), Golpe Sifonante (*Leeching Strike*), Metamorfose Demoníaca (*Metamorphosis*), Oração da Recomposição (*Prayer of Mending*), Chuva de Fogo (*Rain of Fire*), Rebrota (*Regrowth*), Inverno Implacável (*Remorseless Winter*), Picada de Serpente (*Serpent Sting*), Ceifar Alma (*Soul Reap*).
- **4º círculo:** Sopro dos Éons (*Breath of Eons*), Nova do Caos (*Chaos Nova*), Estrela Colapsante (*Collapsing Star*), Escudo Divino (*Divine Shield*), Tempestade de Brasas (*Emberstorm*), Nova Sagrada (*Holy Nova*), Horror Psíquico (*Psychic Horror*), Chuva Estelar (*Starfall*), Dilatação Temporal (*Time Dilation*), Abalo (*Upheaval*).
- **5º círculo:** Tempestade Óssea (*Bonestorm*), Voo Onírico (*Dream Flight*), Armadilha Explosiva (*Explosive Trap*), Estimular (*Innervate*), Resgate (*Rescue*), Estrela Estilhaçante (*Shattering Star*), Sigilo das Correntes (*Sigil of Chains*), Erupção do Vazio (*Void Eruption*).
- **6º círculo:** Varredura Azul (*Azure Sweep*), Combustão (*Combustion*), Tranquilidade (*Tranquility*).
- **7º círculo:** Devastação (*Lay Waste*).
- **8º círculo:** Árvore da Vida (*Tree of Life*).
- **9º círculo:** Apoteose (*Apotheosis*), Metamorfose em Massa (WoW) (*Mass Polymorph*).

**Desambiguações de catálogo:** *Metamorphosis* foi localizada como **Metamorfose Demoníaca**, para não se confundir com a magia básica **Metamorfose**. *Flurry* foi localizada como **Rajada Gélida**, para não se confundir com **Rajada** de XGE. *Eruption* foi localizada como **Erupção Ígnea**. A ficha de *Mass Polymorph* do WoW foi nomeada **Metamorfose em Massa (WoW)**; a ficha XGE supp-xge-masspolymorph permanece intacta e separada.

**Limite da conferência:** a contagem oficial de 69 foi confirmada pelo D&D Beyond; a relação pública de títulos e metadados foi usada para a conferência de cobertura. A revisão literal de cada regra contra a cópia licenciada do livro continua sendo uma etapa editorial distinta e não é declarada concluída nesta auditoria.

Fontes de referência: [D&D Beyond — suporte oficial: 69 novas magias no livro](https://www.dndbeyond.com/forums/d-d-beyond-general/general-discussion/235481-d-d-world-of-warcraft-gameplay-expansion); [D&D Beyond — compêndio de World of Warcraft](https://www.dndbeyond.com/sources/dnd/wow); [índice público das magias por círculo](https://dnd2024.wikidot.com/spell:wow).


## Revisão editorial integral das regras — lote inicial (11 de dezembro de 2026)

**Escopo desta rodada:** conferência de registros da biblioteca 5.5e contra as descrições oficiais de *D&D 2024 Basic Rules*, limitada a Hex, Destruição Divina e à distinção com Favor Divino. Este lote registra somente os achados verificados; não representa a conclusão da revisão das 1.022 declarações do catálogo.

### Correções confirmadas

- **Danação (*Hex*, ID `55-hex`):** corrigida a escola de Necromancia para Encantamento; especificado o componente material (olho de newt petrificado); completada a progressão de duração que faltava para espaço de 2º círculo (4 horas). Permanecem 8 horas para espaços de 3º/4º e 24 horas para 5º ou superior.
- **Destruição Divina (*Divine Smite*, ID `55-golpe-divino`):** removida a sobrescrita incorreta que transformava esta magia em Favor Divino. O registro agora corresponde à magia de 1º círculo de Evocação: ação bônus imediatamente após acertar com arma corpo a corpo ou Golpe Desarmado, componente V, duração instantânea, +2d8 radiante (+1d8 contra corruptor ou morto-vivo) e +1d8 por nível do espaço acima do 1º.
- **Favor Divino (*Divine Favor*, ID `55-favor-divino`):** preservado como registro separado de Transmutação, com bônus de ação, duração de 1 minuto e +1d4 radiante nos acertos com armas. Isso impede a colisão entre duas magias distintas.

### Validação adicionada

- [x] Conferir escolas, gatilho, componentes, duração e dano contra o índice oficial 2024.
- [x] Criar assertions de CI para a escola de Hex, seu componente e todos os níveis da progressão.
- [x] Criar assertions de CI para gatilho, escola, duração e dano de Destruição Divina.
- [x] Proteger o registro independente de Favor Divino.
- [ ] Executar CI Android, compilação, assinatura e empacotamento no commit desta rodada.
- [ ] Prosseguir com o próximo lote de magias; as demais entradas 2014/2024 e suplementos ainda não foram revisadas integralmente.

**Fontes oficiais de consulta:** [D&D Beyond — Hex (2024)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#Hex); [D&D Beyond — Divine Favor e Divine Smite (2024)](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DivineSmite).


### Correção adicional confirmada na mesma rodada — Sussurros Dissonantes (2024)

- **Sussurros Dissonantes (`55-sussurros`):** a salvaguarda agora explicita o efeito integral em falha: 3d6 de dano psíquico e uso imediato da Reação, se disponível, para mover-se o mais longe possível do conjurador pelo caminho mais seguro. Em sucesso, sofre apenas metade do dano.
- A CI agora protege expressamente a disponibilidade da Reação e a distância máxima do movimento.
- Fonte: [D&D Beyond — Basic Rules 2024, Dissonant Whispers](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DissonantWhispers).


### Correção adicional confirmada na mesma rodada — Orbe Cromático (2024)

- **Orbe Cromático (`55-orbe-cromatico`):** completada a regra de ricochete. Após saltar para um novo alvo, a esfera não pode saltar novamente com espaço de 1º círculo; a conjuração precisa usar espaço de 2º ou superior. Nesses casos, o limite de saltos é igual ao nível do espaço gasto. Cada salto exige novo ataque e nova rolagem de dano, e uma mesma criatura não pode ser atingida duas vezes pela conjuração.
- A progressão de dano (+1d8 por nível acima do 1º) foi preservada.
- A CI passou a verificar tanto a trava de 2º círculo quanto o limite de saltos por nível do espaço.
- Fonte: [D&D Beyond — Basic Rules 2024, Chromatic Orb](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#ChromaticOrb).


## Revisão editorial — 7º círculo, lote 2 (11 de dezembro de 2026)

**Escopo:** fichas D&D 2024 de 7º círculo que continham regras resumidas ou incompletas. A comparação foi feita com as descrições de magia das Basic Rules 2024 da D&D Beyond. Nenhuma ficha da edição 2014 foi alterada neste lote.

### Correções aplicadas

- **Espada Arcana (*Mordenkainen’s Sword*, `55-espada-arcana`):** corrigidos alcance para 27 m e duração com Concentração até 1 minuto; dano de 4d12 + modificador de conjuração; ataque inicial quando a espada surge e movimento de até 9 m com Ação Bônus nos turnos posteriores.
- **Bola de Fogo Retardada (`55-bola-fogo-retardada` e `55-bola-fogo-adiavel`):** explicitados o gatilho de toque, o teste de Destreza, a possibilidade de arremessar a conta, a explosão se ela entrar no espaço de uma criatura ou colidir com objeto sólido, o incêndio de objetos inflamáveis e a progressão por espaços acima do 7º.
- **Gaiola de Força (*Forcecage*, `55-gaiola-de-forca` e `55-jaula-forca`):** preservada Concentração por até 1 hora; completados tamanho e espaçamento das barras, expulsão de criaturas parcialmente contidas ou grandes demais, escape por teleporte/viagem planar com teste de Carisma, bloqueio do Plano Etéreo e impossibilidade de dissipar com Dissipar Magia.
- **Mansão Magnífica (*Mordenkainen’s Magnificent Mansion*, `55-mansao-magnifica`):** detalhados a porta e quem pode atravessá-la, dimensões máximas da planta, banquete, dissipação de objetos removidos, cem servos e expulsão de criaturas/objetos ao fim.
- **Projetar Imagem (`55-projetar-imagem`):** completados local previamente visto, controle por Ação Mágica, movimento de 18 m, imitação de gestos/fala, interação física e teste de Estudar/Investigação para reconhecer a ilusão.
- **Símbolo (`55-simbolo`):** detalhados a quebra do glifo se o objeto for deslocado, dificuldade de percepção, definição e filtragem de gatilhos, esfera iluminada por 10 minutos, frequência de exposição e os seis efeitos completos.
- **Simulacro (`55-simulacro`):** acrescentado o requisito de concluir a conjuração tocando a criatura e uma pilha de gelo/neve do mesmo tamanho; clarificados comportamento, reparo durante Descanso Longo e destruição ao conjurar novamente.

### Verificações adicionadas

- [x] Overrides limitados a IDs `55-`, sem alterar declarações 2014.
- [x] Assertions no workflow Android para os principais valores e gatilhos corrigidos.
- [ ] Confirmar execução completa da CI, compilação Android, assinatura e empacotamento no novo head.
- [ ] Testar as fichas expandidas no aplicativo em dispositivo ou emulador.

**Fontes oficiais de consulta:** [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DelayedBlastFireball), especialmente *Delayed Blast Fireball*, *Forcecage*, *Mordenkainen’s Magnificent Mansion*, *Mordenkainen’s Sword*, *Project Image*, *Simulacrum* e *Symbol*.


## Revisão editorial — 7º círculo, lote 3 (11 de dezembro de 2026)

- **Teleporte (2024):** completada a tabela de familiaridade e os quatro resultados: círculo permanente/objeto vinculado, destino muito familiar, visto casualmente, visto uma vez/por descrição e destino falso. Incluídos dano e repetição de contratempos, área similar e desvio de 2d12 milhas.
- A descrição foi mantida curta; somente a tabela e as consequências necessárias para resolver a magia foram acrescentadas.
- Adicionadas assertions de CI para os intervalos principais e efeitos do contratempo.

Referência de regras: [D&D 2024 Wiki — Teleport](https://dnd2024.wikidot.com/spell:teleport); conferência cruzada: [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão editorial — 7º círculo, lote 4 (suplementos XGE)

- **Coroa Estelar:** 7 orbes, ataque como Ação Bônus, 4d12 radiante, luz conforme os orbes restantes e +2 orbes por espaço acima do 7º.
- **Palavra de Poder: Dor:** limite de 100 PV, deslocamento máximo, Desvantagem e testes de Constituição para encerrar o efeito ou concluir conjuração.
- **Templo dos Deuses:** componente, tamanho, tipos repelidos, salvaguarda, penalidade interna, bloqueio de Adivinhação, cura adicional e propriedades do templo.
- **Redemoinho:** área, movimento, sucção de objetos, dano, contenção, elevação e escape.

As quatro fichas permanecem identificadas como magias de *Xanathar's Guide to Everything*; não foram convertidas em versões 2024 do Livro do Jogador.


## Revisão editorial — magias de 7º círculo, lote 5 (11 de dezembro de 2026)

**Escopo:** oito fichas D&D 2024 conferidas com as descrições oficiais das *Basic Rules 2024*. Os registros 2014 permanecem separados.

- **Ressurreição:** retorno com todos os PV; neutralização de venenos, fechamento de feridas e restauração de partes ausentes; penalidade inicial de −4 em testes de D20, reduzida após cada Descanso Longo; custo adicional para o conjurador quando a morte ocorreu há 365 dias ou mais.
- **Refugiar (*Sequester*):** condição Invisível, proteção contra Adivinhação/detecção/observação mágica, animação suspensa de criaturas, ausência de envelhecimento e necessidades vitais, condição de término em até 1,6 km e encerramento ao sofrer dano.
- **Eterealidade:** movimento e percepção na Fronteira Etérea, restrição de interação entre planos, retorno ao espaço correspondente, dano por deslocamento se o espaço estiver ocupado e encerramento imediato quando conjurada em plano incompatível.
- **Transição Planar:** grupo de até oito criaturas voluntárias de mãos dadas; destino planar descrito em termos gerais ou sequência conhecida de Círculo de Teletransporte; acomodação em espaços próximos se o círculo não comportar o grupo.
- **Rajada Prismática:** cone de 18 m, oito resultados possíveis por alvo, cinco raios de dano elemental, progressão de Contido para Petrificado no raio índigo, cegueira/teleporte no violeta e dois raios no resultado especial.
- **Dedo da Morte:** salvaguarda de Constituição, 7d8 + 30 necrótico e criação de Zumbi quando um Humanoide morre pela magia.
- **Tempestade de Fogo:** até dez cubos contíguos de 3 m, 7d10 de fogo, salvaguarda de Destreza e incêndio de objetos inflamáveis desprotegidos.
- **Inverter a Gravidade:** cilindro de 15 m de raio por 30 m de altura, salvaguarda de Destreza para agarrar apoio fixo, colisões no teto, suspensão no topo e queda ao término.

### Proteção automatizada
- [x] Assertions de CI para os oito overrides e seus principais valores, gatilhos, condições e áreas.
- [x] Overrides aplicados somente aos IDs da edição 2024.
- [ ] Executar CI Android completa no head atualizado; compilação, assinatura e empacotamento ainda não estão confirmados.
- [ ] Testar as fichas no aplicativo em dispositivo/emulador.

**Fontes oficiais:** [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), seções *Etherealness*, *Finger of Death*, *Fire Storm*, *Plane Shift*, *Prismatic Spray*, *Resurrection*, *Reverse Gravity* e *Sequester*.


## Revisão editorial — magias de 7º círculo, lote 6 (11 de dezembro de 2026)

**Escopo:** revisão da cobertura restante de D&D 2024/5.5e e inclusão de uma magia ausente do Livro do Jogador 2024.

- **Palavra de Poder: Fortalecer (*Power Word Fortify*):** adicionada à biblioteca 5.5e como magia de 7º círculo de Encantamento para Bardo e Clérigo; ação, alcance de 18 m, componente verbal, duração instantânea; distribui 120 PV temporários entre até seis criaturas visíveis. Fonte registrada separadamente como *Player's Handbook (2024)*, sem atribuí-la ao SRD.
- **Palavra Sagrada (*Divine Word*, ID `55-palavra-divina`):** corrigida a condição de aplicação da tabela, que só afeta alvos com 50 PV ou menos; mantido o banimento planar independente dos PV atuais para Celestiais, Elementais, Fadas e Corruptores que falhem no teste de Carisma.
- **Conjurar Celestial:** conferidos raio de 3 m, altura de 12 m, cura 4d12 + modificador, dano radiante 6d12, deslocamento do cilindro de 9 m e limite de uma aplicação por criatura por turno; registro já estava completo.
- **Regeneração:** conferidos 4d8 + 15 PV iniciais, 1 PV no início de cada turno durante 1 hora e regeneração de partes decepadas após 2 minutos; registro já estava completo.
- **Miragem Arcana:** conferidos área de até 1 milha quadrada, elementos sensoriais, alteração de terreno, estruturas, objetos removidos e interação de Visão da Verdade; registro já estava completo.

### Proteção automatizada
- [x] Adicionada a nova ficha com ID exclusivo e fonte PHB 2024.
- [x] Corrigida Palavra Sagrada sem alterar o registro 2014.
- [x] Adicionadas assertions para a ficha nova, os 120 PV temporários, o limite de seis alvos e o banimento planar.
- [x] Conferida a presença das magias de 7º círculo já registradas: Conjurar Celestial, Regeneração e Miragem Arcana.
- [ ] Confirmar CI Android completa, compilação, assinatura e empacotamento no head atualizado.
- [ ] Testar a busca e exibição da nova ficha no aplicativo.

**Fontes:** [D&D Beyond — atualizações do Livro do Jogador 2024](https://www.dndbeyond.com/posts/1810-updates-in-the-players-handbook-2024); [D&D Beyond — Basic Rules 2024, descrições de magias](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Player's Handbook 2024 — lista e descrição de Power Word Fortify](https://www.dndbeyond.com/sources/dnd/phb-2024).


## Revisão mecânica — magias de 8º círculo 2024, lote 1 (11 de dezembro de 2026)

**Escopo:** seis fichas da biblioteca 5.5e cotejadas com as descrições oficiais de D&D 2024. Nenhum registro 2014 foi alterado.

- **Formas Animais (Animal Shapes):** completadas a transformação por Ação Mágica em turnos posteriores, a preservação do tipo, PV, Dados de Vida, tendência, comunicação e atributos mentais, as limitações anatômicas, a proibição de conjurar magias, o equipamento fundido, os PV temporários da forma e as condições individuais de término.
- **Campo Antimagia (Antimagic Field):** detalhados os efeitos suprimidos, a impossibilidade de conjurar/usar Ação Mágica/criar efeitos, o bloqueio de áreas mágicas e de teletransporte/viagem planar, o fechamento temporário de portais, a exceção de Artefatos/divindades, o consumo da duração durante a supressão, a interação com Dissipar Magia e a não anulação entre campos.
- **Antipatia/Simpatia:** corrigido o alvo para criatura ou objeto Enorme ou menor; removida a opção de área cúbica; atualizado o componente para mistura de vinagre e mel; completados o alcance de ativação de 36 m, os deslocamentos por caminho seguro, a restrição de afastamento em Simpatia, a salvaguarda após dano e a repetição do teste quando o alvo se afasta.
- **Clone:** completados o toque na criatura ou amostra de carne, o recipiente selável de tamanho adequado, o consumo do diamante, a escolha da idade do clone, a permanência enquanto o recipiente estiver intacto, a transferência da alma e a condição inerte dos restos do corpo original.
- **Controlar o Clima (Control Weather):** removida a ideia de progressão por estágios; a ficha passa a seguir as três variáveis oficiais, o prazo de 1d4 × 10 minutos para cada mudança e o retorno gradual do clima ao fim. Mantida a exigência de estar ao ar livre.
- **Limpar a Mente (Mind Blank):** ampliada a proteção para incluir alinhamento, qualquer meio de obter informações, observação remota e controle mental, inclusive por magias como Desejo.

### Proteção automatizada
- [x] Assertions de CI para metadados, limites, componentes e efeitos críticos das seis fichas.
- [x] Alterações restritas a IDs 55-; versões 2014 preservadas.
- [ ] Executar CI Android completa no novo head, incluindo compilação, assinatura e empacotamento.
- [ ] Prosseguir a revisão mecânica individual das demais magias de 8º círculo.

**Fontes oficiais:** [D&D Beyond — Animal Shapes e Antimagic Field](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Antipathy/Sympathy](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Clone](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Control Weather](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Mind Blank](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


### Ajuste da CI do lote 1 — 8º círculo 2024

A execução #1153 parou na auditoria estática porque duas assertions de texto de Clone e Controlar o Clima não respeitavam a capitalização inicial das frases no catálogo. As regras mecânicas não foram alteradas nesta correção; somente as strings esperadas dos testes foram alinhadas ao conteúdo efetivo. A nova execução deve validar novamente todas as assertions antes de compilar o APK.


A execução #1154 ainda parou na auditoria estática, agora por uma terceira assertion que procurava a frase de Limpar a Mente com inicial minúscula. O catálogo contém o efeito completo; a verificação foi alinhada à capitalização efetiva do texto. Nenhuma regra foi modificada neste ajuste.


### Resultado da CI — lote 1 de 8º círculo 2024

- [x] Auditoria estática: sucesso.
- [x] Compilação do APK assinado: sucesso.
- [x] Verificação do APK e assinatura: sucesso.
- [x] Empacotamento e salvamento dos artefatos: sucesso.
- [x] Execução #1155, run `48807207345`, head `6c955f7`.
- [ ] Revisar mecanicamente as demais fichas do 8º círculo e executar teste funcional no aplicativo.


## Revisão mecânica — magias restantes de 8º círculo 2024, lote 2 (11 de dezembro de 2026)

**Escopo:** conferência das fichas restantes do PHB 2024 e inclusão de Telepatia, sem alterar registros 2014.

- **Suplício (Befuddlement):** os IDs 55-enfraquecer-intelecto e 55-embotamento foram normalizados para o mesmo nome e a mesma ficha mecânica; nenhum registro 2014 foi tocado. Dano, salvaguarda de Inteligência, bloqueio de magias/Ação Mágica, repetição a cada 30 dias e efeitos que encerram a condição foram explicitados.
- **Explosão Solar (Sunburst):** componente corrigido para um pedaço de pedra solar; área, 12d6 radiante, cegueira, salvaguarda repetida e dissipação de Escuridão mágica especificados.
- **Palavra de Poder: Atordoar:** unificados os dois IDs 2024; limite de 150 PV, deslocamento 0 acima do limite e teste de Constituição no fim de cada turno foram explicitados.
- **Labirinto:** teste de Inteligência (Investigação) CD 20 pela ação Estudar movido do campo de salvaguarda para as regras; sucesso encerra a magia.
- **Semiplano:** completada a regra de término: objetos permanecem, criaturas só são expelidas se escolherem, e as expelidas surgem Caídas nos espaços desocupados próximos da antiga porta.
- **Tsunami:** corrigidos alcance para 1,6 km, componentes para V,S e duração para 6 rodadas sem Concentração. Incluídos dano inicial e progressivo, movimento da parede, salvaguardas de Força, limite de dano por rodada, redução de altura e teste de Atletismo para nadar.
- **Telepatia (Telepathy):** adicionada ao catálogo 5.5e como magia de 8º círculo de Adivinhação de Mago, com alcance ilimitado, anéis de prata vinculados, duração de 24 horas e elo limitado ao mesmo plano.
- **Conferidas sem alteração mecânica:** Dominar Monstro, Terremoto, Loquacidade, Aura Sagrada e Nuvem Incendiária já continham os gatilhos, valores e efeitos essenciais de 2024.

### Proteção automatizada
- [x] Assertions para duplicatas normalizadas, componentes, dano, testes, término, progressões e presença de Telepatia.
- [x] Alterações restritas aos registros 2024 e à inclusão de Telepatia; registros 2014 preservados.
- [x] CI Android #1159 (run `48812042827`) concluída com sucesso no head de código `0cbc219`: auditoria estática, build do APK assinado, verificação de assinatura e empacotamento.
- [ ] Testar busca, exibição e comunicação de Telepatia no aplicativo.

**Fontes:** [D&D Beyond — descrições oficiais das magias de 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Roll20 — Telepathy, Player's Handbook (2024)](https://roll20.net/compendium/dnd5e/Spells%3ATelepathy?expansion=32231).


### CI — ajuste da assertion de Telepatia, lote 2

A execução #1157 interrompeu a auditoria estática em uma assertion que exigia inicial maiúscula, enquanto a frase estava no meio do parágrafo e começava com minúscula. O trecho da regra já estava presente no registro; somente o texto esperado da assertion foi alinhado à frase real. A CI precisa ser reexecutada no novo head.


### Precisão textual — Befuddlement

Na conferência final da descrição oficial, a salvaguarda foi ajustada para repetir ao final de **cada período de 30 dias**, e o componente passou a usar a tradução mais literal de *key ring*: uma argola de chaves sem chaves. A CI também verifica explicitamente a repetição periódica.


### Resultado da CI — lote 2 de 8º círculo 2024

- [x] Execução #1159, run `48812042827`, no commit de código `0cbc219b2843a2ca2ee20d293142a1aecb5a3cc9`.
- [x] Auditoria estática.
- [x] Preparação de assinatura e configuração do Gradle.
- [x] Build do APK assinado.
- [x] Verificação do APK e da assinatura.
- [x] Empacotamento e salvamento dos artefatos.
- [ ] Testes funcionais de busca e visualização no aplicativo.

**Execução:** https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48812042827

O commit posterior a essa execução será somente documental: as alterações de código do lote 2 foram exatamente as testadas no head acima.


## Revisão mecânica — suplementos 2024, magias de 8º círculo, lote 3 (11 de dezembro de 2026)

**Escopo:** magias novas/atualizadas de *Arcana Unleashed* (2026) e *Forgotten Realms: Heroes of Faerûn* (2025). As entradas de 2014 e os registros de World of Warcraft não foram convertidos para 2024.

- **Espelhos Fascinantes (Entrancing Mirrors):** completados os alvos (até três), componente de fragmento de espelho, 7d6 psíquico, salvaguarda de Inteligência, Atordoado e repetição da salvaguarda ao fim dos turnos.
- **Corpo de Ferro (Iron Body):** componente ajustado para pó de diamante de pelo menos 250 PO, consumido; adicionadas Resistências, Imunidades, bloqueio de aumento de Exaustão e encerramento imediato das condições já presentes.
- **Anel Relampejante (Lightning Ring):** corrigido alcance para Pessoal; especificado o componente de pelo e anel de vidro; separados os gatilhos e testes de Constituição da Emanação e Destreza da Linha; adicionados dano, Surdez e dimensões da Linha. Removida a restrição indevida a criaturas hostis.
- **Momento de Presciência (Moment of Prescience):** especificados os dois gatilhos de Reação e a alteração do resultado do d20 para 20 no teste falho ou 1 na jogada de ataque que acertou o conjurador.
- **Dragão Ilusório (Illusory Dragon):** conferida a ficha 2024 de *Arcana Unleashed*; mantidas separadas as regras 2014 de *Xanathar's Guide to Everything*.
- **Estrela Sagrada de Mystra (Holy Star of Mystra):** completados raio, ataque mágico recorrente, dano de força/radiante, Cobertura de Três Quartos e Reação para rebater magia de 7º círculo ou inferior que tenha apenas o conjurador como alvo.
- **Classificação de legado:** *Abi-Dalzim's Horrid Wilting*, *Maddening Darkness* e *Mighty Fortress* de XGE, e *Dark Star* e *Reality Break* de EGW permanecem como entradas de suplementos 2014. *Tree of Life* está marcado como World of Warcraft e não foi tratado como magia oficial de D&D 2024.

### Proteção automatizada e validação
- [x] Assertions para campos críticos dos cinco registros de *Arcana Unleashed*/*Heroes of Faerûn*; o Dragão Ilusório também é verificado.
- [x] Registros legados XGE/EGW e a entrada WoW permanecem fora deste lote.
- [ ] CI Android do lote 3.
- [ ] Testes funcionais de busca e exibição no aplicativo.

**Fontes de verificação:** [D&D Beyond — Arcana Unleashed: magias de alto círculo](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from); [Arcana Unleashed — lista e níveis de magia](https://dnd2024.wikidot.com/spell:au); [Entrancing Mirrors](https://dnd2024.wikidot.com/spell:entrancing-mirrors); [Iron Body](https://dnd2024.wikidot.com/spell:iron-body); [Lightning Ring](https://dnd2024.wikidot.com/spell:lightning-ring); [Moment of Prescience](https://d20hero.online/2024/spells/moment-of-prescience/); [Holy Star of Mystra](https://dnd2024.wikidot.com/spell:holy-star-of-mystra).


### Correção de metadado material — Espelhos Fascinantes

A conferência da ficha original confirmou que o componente material é um fragmento de espelho. O campo `components` foi preenchido explicitamente; antes disso, a regra estava descrita na mecânica mas não aparecia no campo próprio. A assertion da CI cobre o componente.



## Revisão mecânica — 8º círculo 2024, lote 4: rechecagem individual do PHB

**Escopo:** reabertura individual das 18 magias do *Player's Handbook* 2024, incluindo as fichas que os lotes anteriores haviam classificado como conferidas sem alteração. As entradas 2014 foram mantidas intactas.

### Resultado por ficha

| Magia | Resultado da rechecagem |
|---|---|
| Formas Animais | Regras de transformação, estatísticas preservadas, equipamento, PV temporários e término conferidos. |
| Campo Antimagia | **Corrigido:** acrescentada a supressão das propriedades mágicas de itens mágicos dentro da emanação e sobre qualquer coisa nela. |
| Antipatia/Simpatia | Alvo, tipo de criatura, raio de 36 m, salvaguarda, movimento obrigatório, repetição e imunidade temporária conferidos. |
| Suplício (Befuddlement) | Dois IDs 2024 continuam unificados; dano, impedimento de conjurar/usar Ação Mágica e repetição a cada 30 dias conferidos. |
| Clone | Amostra de carne, recipiente, maturação de 120 dias, transferência de alma e corpo original conferidos. |
| Controlar o Clima | **Corrigido:** incluídas as tabelas de estágios de precipitação, temperatura e vento, a mudança de apenas um estágio por vez e a opção de mudar a direção do vento. |
| Semiplano | Tamanho da sala, porta, destino de criaturas/objetos e conexões com semiplanos conferidos. |
| Dominar Monstro | Salvaguarda inicial, vantagem situacional, repetição após dano, elo telepático, comandos e reação conferidos. |
| Terremoto | Área, terreno difícil, fissuras, testes, dano estrutural e desabamento conferidos. |
| Loquacidade | Substituição do d20 por 15 em testes de Carisma e proteção contra detecção de mentiras conferidas. |
| Aura Sagrada | **Ajuste de estrutura:** salvaguarda de Constituição agora também consta no campo próprio, além da explicação mecânica. |
| Nuvem Incendiária | Dano, obscurecimento, movimento, vento e limite de uma salvaguarda por criatura por turno conferidos. |
| Labirinto | Ação Estudar, teste de Inteligência (Investigação) CD 20 e retorno ao espaço de origem conferidos. |
| Limpar a Mente | Imunidades e proteção contra leitura, detecção, observação remota e controle mental conferidas. |
| Palavra de Poder: Atordoar | Limite de 150 PV, efeito alternativo sobre deslocamento e repetição da salvaguarda conferidos. |
| Explosão Solar | Componente, raio, dano radiante, cegueira e interação com Escuridão mágica conferidos. |
| Telepatia | Criatura voluntária familiar, limite planar, mensagens sensoriais e reconhecimento do interlocutor conferidos. |
| Tsunami | Alcance, duração, parede de água, dano decrescente, deslocamento e testes de Força conferidos. |

### Resultado e proteção

- [x] Rechecadas individualmente as 18 magias do PHB 2024 de 8º círculo.
- [x] Rechecadas as seis entradas suplementares 2024 de 8º círculo já cadastradas: Espelhos Fascinantes, Corpo de Ferro, Anel Relampejante, Momento de Presciência, Dragão Ilusório e Estrela Sagrada de Mystra.
- [x] Preservadas as variantes 2014 de XGE/EGW; *Tree of Life* continua classificada como conteúdo de World of Warcraft, não como magia oficial de D&D.
- [x] Incluídas assertions de CI para as regras adicionais de Campo Antimagia e Controlar o Clima, o campo de salvaguarda de Aura Sagrada e verificações de regressão para Dominar Monstro, Terremoto, Loquacidade e Nuvem Incendiária.
- [ ] Confirmar a nova execução de CI Android.
- [ ] Testar busca, abertura e exibição das fichas no aplicativo.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024: descrições de magias](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). A conferência suplementar permanece documentada com as fontes de cada obra no lote 3 acima.

## Revisão mecânica — 9º círculo 2024, lote 1

**Escopo:** auditoria individual das dez magias de 9º círculo listadas para o PHB 2024. As variantes 2014 permanecem separadas; registros de suplementos também ficam fora deste lote PHB.

| Magia | Resultado |
|---|---|
| Aprisionamento | **Corrigido:** componente material (estatueta do alvo de 5.000 PO), classes Bruxo/Mago, imunidade de 24 horas após sucesso, proteções durante o aprisionamento, gatilho de encerramento e requisito de 9º círculo para Dissipar Magia. |
| Cura Completa em Massa | Reconfirmados 700 PV de cura distribuíveis, alvos visíveis no alcance e remoção de Cego, Surdo e Envenenado. |
| Palavra de Poder: Curar | Reconfirmados cura total, remoção de Enfeitiçado, Amedrontado, Paralisado, Envenenado e Atordoado, além da Reação para levantar-se quando Caído. |
| Palavra de Poder: Matar | Reconfirmados limite de 100 PV e 12d12 de dano psíquico acima dele. |
| Muralha Prismática | **Completado:** opacidade, CA, luz, cegueira por aproximação, proteção de criaturas designadas, término se surgir ocupando espaço de criatura, ordem e efeitos das sete camadas, condições de destruição e interação com Campo Antimagia/Dissipar Magia. |
| Alterar Forma | **Corrigido:** PV temporários são recebidos ao assumir cada forma, e a magia termina quando não restam PV temporários. |
| Tempestade da Vingança | Reconfirmados alcance de 1 milha, nuvem de raio 300 pés, salvaguarda inicial, sequência de efeitos por turno e obscurecimento/terreno difícil/vento nos turnos finais. |
| Polimorfia Total | **Completado:** limite de ND para criatura em criatura, PV temporários, restrições de anatomia/equipamento, limites de objeto em criatura (ND 9), controle após uma hora e criatura em objeto. |
| Encarnação Fantasmagórica (Weird) | Reconfirmados raio de 30 pés, dano inicial de 10d10, condição Amedrontado, metade em sucesso e dano/reteste no fim dos turnos. |
| Desejo | Reconfirmados os usos alternativos de 2024, incluindo cura de si mesmo e até 20 criaturas, resistência permanente, imunidade mágica por 8 horas, substituição de Talento, nova rolagem e estresse. |

### Resultado e proteção

- [x] Confirmada a presença das dez magias de 9º círculo do PHB 2024 no catálogo 5.5e.
- [x] Corrigidas as fichas de Aprisionamento, Muralha Prismática, Alterar Forma e Polimorfia Total.
- [x] Rechecadas as demais seis fichas sem alteração mecânica adicional.
- [x] Adicionadas assertions específicas de CI para componentes, classes, limites, salvaguardas, PV temporários e interações.
- [ ] Confirmar CI Android do novo head.
- [ ] Testar busca, abertura e exibição das dez fichas no aplicativo.

**Fonte primária:** [D&D Beyond — Basic Rules 2024: Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions). A lista de magias revisadas/novas do PHB 2024 foi cruzada com [a atualização oficial do Player's Handbook 2024](https://www.dndbeyond.com/posts/1810-updates-in-the-players-handbook-2024).

## Revisão mecânica — 9º círculo 2024, lote 2: magias do PHB sem revisão editorial recente

**Escopo:** seis magias de 9º círculo do PHB 2024 que não estavam entre as dez entradas novas/revisadas destacadas no resumo oficial de mudanças.

| Magia | Resultado |
|---|---|
| Projeção Astral | **Corrigido:** duração até ser dissipada; componente consumido por alvo (jacinta 1.000+ PO e barra de prata 100+ PO); animação suspensa, cordão prateado, transição entre planos, término individual e encerramento por Ação Mágica. |
| Sexto Sentido (Foresight) | **Corrigido:** vantagem em todos os Testes de D20, desvantagem nos ataques contra o alvo e término antecipado se a magia for conjurada novamente; removida a regra antiga de não poder ser Surpreendido como efeito separado. |
| Portal (Gate) | Metadados e regras de 2024 rechecados: alcance, componente, duração, abertura, orientação, frente/verso, governantes planares e transporte da criatura nomeada estavam corretos. |
| Chuva de Meteoros | **Corrigido:** criatura em mais de uma esfera sofre o efeito apenas uma vez; objetos não mágicos desprotegidos também sofrem dano e pegam fogo se inflamáveis. |
| Parar o Tempo | **Corrigido:** encerramento também considera efeitos criados durante os turnos extras, objetos vestidos ou carregados por outras pessoas e distância superior a 1.000 pés. |
| Ressurreição Verdadeira | **Corrigido:** removida a água benta do componente; agora exige diamantes de 25.000+ PO consumidos. Completada a regra para criar novo corpo em espaço desocupado a até 10 pés, dizendo o nome da criatura. |

- [x] Rechecadas individualmente as seis fichas.
- [x] Corrigidas Projeção Astral, Sexto Sentido, Chuva de Meteoros, Parar o Tempo e Ressurreição Verdadeira.
- [x] Reconfirmado Portal sem ajuste mecânico.
- [x] Assertions específicas de CI adicionadas.
- [ ] Confirmar CI Android do novo head.
- [ ] Testar as fichas no aplicativo.

**Fonte primária:** [D&D Beyond — Basic Rules 2024: Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

 
## Auditoria mecânica comparativa — Forcecage e Delayed Blast Fireball (11 de dezembro de 2026)

### Forcecage — edição 2014

A ficha foi corrigida para duração de **1 hora sem Concentração** e componente de **pó de rubi no valor de 1.500 PO, não consumido**. O registro agora distingue a jaula (cubo de até 6 m de lado, barras de cerca de 1,3 cm com intervalos semelhantes) da caixa sólida (cubo de até 3 m). A ficha descreve o tratamento de criaturas totalmente ou parcialmente dentro da área, a impossibilidade de saída não mágica, o teste de Carisma ao tentar teletransporte/viagem interplanar, a extensão ao Plano Etéreo e a regra de que *Dissipar Magia* não encerra a prisão.

### Forcecage — edição 2024

A ficha permanece distinta: **Concentração até 1 hora** e pó de rubi de **1.500 PO ou mais, consumido**. O texto mecânico da jaula e da caixa foi completado sem importar a duração ou o custo de componente de 2014.

### Delayed Blast Fireball — edição 2014

A ficha agora descreve o raio amarelo e a conta que permanece durante a Concentração, o dano-base de 12d6 e o aumento de 1d6 ao final de cada turno enquanto não detona, a explosão em esfera de 6 m que se espalha ao redor de esquinas, a salvaguarda de Destreza, a interação de toque/arremesso e o impacto da conta contra criaturas ou objetos sólidos. Também registra o dano a objetos, a ignição de objetos inflamáveis não vestidos ou carregados e o aumento do dano-base por espaços acima do 7º.

### Delayed Blast Fireball — edição 2024

A ficha **Bola de Fogo Adiável** permanece independente da ficha 2014 e conserva a regra 2024 para a conta arremessada: a magia termina e explode quando a conta entra no espaço de uma criatura ou colide com um objeto sólido.

### Identidade e pesquisa

A deduplicação continua a agrupar nomes equivalentes dentro de cada edição, sem fundir as regras de 2014 e 2024. O campo de busca também consulta os aliases de identidade, permitindo encontrar a ficha por “Gaiola”, “Jaula”, “Cárcere”, “Retardada” ou “Adiável”, mesmo quando a tela exibe apenas o título canônico.

**Validação:** foram adicionadas assertions de CI para os overrides de cada edição, os componentes materiais distintos e a procura por nomes alternativos. O resultado de build/CI deste commit ainda será verificado separadamente.

Fontes: [D&D Beyond — Basic Rules 2014, Forcecage](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2014, Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Forcecage e Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão individual — Forcecage / Jaula de Força 5.5e (11 de dezembro de 2026)

A comparação com as Basic Rules 2024 encontrou dois registros em português para a mesma magia, **Gaiola de Força** e **Jaula de Força**. A primeira entrada estava resumida demais e omitia regras que alteram diretamente a resolução: criaturas parcialmente dentro ou grandes demais são empurradas para fora; a forma de jaula permite passagem de matéria e magias entre as barras, enquanto a caixa sólida bloqueia matéria e magias; a fuga por teletransporte ou viagem planar exige teste de Carisma; a prisão alcança o Plano Etéreo; e Dissipar Magia não a encerra. Esses detalhes foram completados na entrada Gaiola de Força. A entrada Jaula de Força teve a duração corrigida para **Concentração, até 1 hora**, conforme a fonte.

Os IDs foram preservados para não quebrar referências internas. A normalização de alias/deduplicação entre os dois títulos continua sendo tratada separadamente; não foram fundidas fichas nem alterados registros 2014.

Fonte: D&D Beyond Basic Rules 2024, “Forcecage”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

Validação de conteúdo registrada no commit `313a66a`; auditoria estática e build Android do head atualizado ainda pendentes.


## Revisão individual — Teleporte 2024 (11 de dezembro de 2026)

A ficha 5.5e já possuía os quatro grupos de resultado e as faixas numéricas da tabela de Teleport, mas suas definições de familiaridade estavam comprimidas em rótulos curtos. A revisão completou o significado de cada categoria para consulta durante o jogo:

- **Círculo permanente:** círculo cujo encadeamento de sigilos o conjurador conhece.
- **Objeto vinculado:** objeto retirado do destino desejado e mantido pelo conjurador nos últimos seis meses.
- **Muito familiar:** local visitado muitas vezes, estudado com cuidado ou visível no momento da conjuração.
- **Visto casualmente:** local visto mais de uma vez, mas sem familiaridade profunda.
- **Visto uma vez ou descrito:** local visto uma única vez (inclusive magicamente) ou conhecido pela descrição de outra pessoa, como em um mapa.
- **Destino falso:** lugar que não existe, como um esconderijo que só apareceu em uma ilusão.

Foram preservados os intervalos da tabela oficial: círculo permanente e objeto vinculado chegam ao alvo; muito familiar (01–05 contratempo, 06–13 área semelhante, 14–24 fora do alvo, 25–00 no alvo); visto casualmente (01–33, 34–43, 44–53, 54–00); visto uma vez ou descrito (01–43, 44–53, 54–73, 74–00); destino falso (01–50 contratempo, 51–00 área semelhante). O contratempo causa 3d10 de dano de força em cada criatura transportada ou no objeto-alvo e exige nova rolagem, podendo repetir. Área semelhante usa o local visual/tematicamente mais próximo; fora do alvo desloca o grupo/objeto 2d12 milhas em uma das oito direções; no alvo chega ao destino escolhido.

O ID `55-teletransporte` foi preservado, assim como a ficha 2014. O helper `withCompletedSupplementMechanics()` fornece o detalhamento à ficha exibida; a CI agora verifica expressamente as definições e consequências essenciais.

Fonte: D&D Beyond Basic Rules 2024, “Teleport”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

A alteração de conteúdo e as assertions foram gravadas no commit `22c4dc5`; a CI Android desse head ainda precisa terminar para validar compilação, assinatura e empacotamento.


## Revisão comparativa — Mirage Arcane 2014/2024 (11 de dezembro de 2026)

O cotejo das duas edições encontrou uma distinção mecânica que não estava clara na entrada 2014. **A versão 2014 exige que o formato geral do terreno permaneça o mesmo**; sua ilusão altera a aparência e os elementos sensoriais da área sem remover essa limitação. A ficha `5e-miragem-arcana` agora registra expressamente essa restrição.

A ficha `55-miragem-arcana` foi mantida separada e sem a restrição antiga. A redação oficial 2024 descreve os efeitos sensoriais, a mudança de terreno difícil, estruturas que podem ser alteradas ou acrescentadas, a remoção de partes ilusórias que saiam da área e a interação de criaturas com Visão Verdadeira, mas não conserva a cláusula de que a forma geral do terreno deve permanecer igual. Não se deve transportar essa regra de 2014 para 2024.

Nenhum ID foi alterado e nenhuma outra magia foi modificada nesta rodada. A CI agora procura explicitamente a limitação da ficha 2014 e a presença do override próprio da edição 2024.

Fontes: [D&D Beyond — Basic Rules 2014, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

A correção e as assertions foram gravadas na branch de auditoria; o resultado de compilação e assinatura do APK para o novo head continua pendente.


## Revisão individual — Teleport 2014 (11 de dezembro de 2026)

A ficha `5e-teletransporte` estava resumida e reutilizava um critério de tamanho de objeto que pertence à versão 2024. A revisão corrigiu o alvo 2014: pode-se transportar um único objeto visível que caiba inteiramente em um cubo de 10 pés (aproximadamente 3 m), desde que não esteja sendo segurado ou carregado por uma criatura não voluntária.

A tabela 2014 agora distingue **Círculo permanente**, **Objeto associado**, **Muito familiar**, **Visto casualmente**, **Visto uma vez**, **Descrição** e **Destino falso**, cada qual com seus intervalos próprios. Para **Fora do alvo**, a distância passou a ser 1d10 × 1d10 por cento da distância que seria percorrida, em direção aleatória determinada por 1d8 (norte, nordeste, leste, sudeste, sul, sudoeste, oeste ou noroeste). O **Contratempo** causa 3d10 de dano de força em cada criatura transportada ou no objeto-alvo e exige nova rolagem da tabela; ele pode ocorrer repetidamente.

A ficha `55-teletransporte` continua independente: mantém o limite de objeto Grande ou menor e o desvio de 2d12 milhas da versão 2024. Nenhum ID foi alterado. A CI agora protege a tabela e os resultados específicos de 2014.

Fonte: [D&D Beyond — Basic Rules 2014, Teleport](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

A alteração de conteúdo e as assertions foram gravadas na branch de auditoria; build e assinatura do APK do head atualizado ainda precisam ser confirmados.


## Revisão comparativa — Plane Shift 2014/2024 (11 de dezembro de 2026)

A conferência da ficha `5e-mudanca-plano` encontrou um resumo incompleto: ele mencionava somente o teste contra uma criatura involuntária e não descrevia a viagem voluntária, os requisitos para um destino por Círculo de Teletransporte nem o ponto de chegada quando o círculo é pequeno. Também havia um registro alternativo `5e-viagem-planar` com componente genérico e regra resumida.

O helper `withCompletedSupplementMechanics()` agora complementa ambos os IDs 2014 com os mesmos detalhes, preservando os identificadores existentes. Para a viagem voluntária, o conjurador e até oito criaturas voluntárias dão as mãos em círculo e atravessam para outro plano. O destino pode ser indicado em termos gerais; o Mestre determina o ponto em ou próximo ao local. Alternativamente, o conjurador pode usar um Círculo de Teletransporte em outro plano cuja sequência de sigilos conheça; se o círculo não acomodar todo o grupo, os integrantes aparecem nos espaços desocupados mais próximos.

A opção de banimento 2014 também foi completada: escolhe-se uma criatura involuntária ao alcance de toque, faz-se um ataque mágico corpo a corpo e, em caso de acerto, o alvo realiza uma salvaguarda de Carisma. Em falha, é transportado a um local aleatório no plano especificado e deve encontrar por conta própria um meio de voltar ao plano atual. O componente foi especificado como haste metálica bifurcada de pelo menos 250 PO, sintonizada a um plano específico.

A versão 2024 `55-mudanca-plano` foi preservada sem esse modo de banimento; as Basic Rules 2024 mantêm apenas o transporte voluntário. Assim, as diferenças entre edições não são misturadas. A CI agora verifica a presença do complemento 2014, o componente e as consequências do banimento.

Fontes: [D&D Beyond — Basic Rules 2014, Plane Shift](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Plane Shift](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

O código foi atualizado no commit `1d554ec` e as assertions de CI no commit `841904d`; os documentos desta auditoria foram atualizados em commits subsequentes. Build/assinatura do head mais novo ainda precisam de confirmação.


## Revisão mecânica em lote — Plane Shift e Prismatic Spray 2014/2024 (11 de dezembro de 2026)

### Plane Shift
Os IDs 2014 `5e-mudanca-plano` e `5e-viagem-planar` estavam resumidos de forma insuficiente. Ambos agora recebem, por meio de `withCompletedSupplementMechanics()`, a regra da viagem voluntária com o conjurador e até oito criaturas que dão as mãos em círculo; a escolha de destino em termos gerais com chegada em ou próximo do local; a alternativa de chegar a um Círculo de Teletransporte cuja sequência de sigilos seja conhecida; e a chegada nos espaços desocupados mais próximos quando o círculo não comporta todos. Também foi completado o modo de banimento 2014: ataque mágico corpo a corpo contra criatura involuntária ao alcance, salvaguarda de Carisma em caso de acerto e transporte para local aleatório do plano escolhido em falha. A haste bifurcada de metal de pelo menos 250 PO, sintonizada a um plano, foi especificada como componente.

A ficha 2024 `55-mudanca-plano` permanece voluntária e não recebeu o modo de banimento, ausente no texto 2024. Os IDs históricos continuam separados.

### Prismatic Spray
A ficha 2014 `5e-esguicho-prismatico` continha apenas um resumo genérico e não apresentava a tabela dos raios. O override agora detalha a rolagem de 1d8 separada para cada criatura, os cinco resultados de dano (vermelho/fogo, laranja/ácido, amarelo/elétrico, verde/veneno e azul/frio) de **10d6**, com metade em sucesso na salvaguarda de Destreza, e os efeitos de Índigo, Violeta e Especial. Índigo impõe Contida e permite testes de Constituição até três sucessos encerrarem ou três falhas causarem Petrificação; Violeta impõe Cega e pode banir o alvo para outro plano; Especial aplica dois raios, repetindo resultado 8. A ficha 2024 mantém **12d6** nos cinco resultados de dano, sem importar o valor antigo.

Foram acrescentadas assertions à CI para o override 2014, os 10d6 e os resultados Índigo, Violeta e Especial. A edição 2024 permaneceu intacta.

Fontes: [D&D Beyond — Basic Rules 2014, Plane Shift e Prismatic Spray](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Plane Shift e Prismatic Spray](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions), especialmente a descrição de Prismatic Spray na seção P.

Código gravado no commit `2098d0b`; assertions CI no commit `f3c362f`. Build Android do head mais recente ainda não confirmado.


## Revisão individual — Fire Storm / Tempestade de Fogo 2014 e 2024 (11 de dezembro de 2026)

A revisão da ficha 2014 identificou um erro introduzido no complemento editorial: o campo `higherLevels` estava preenchido com **+1d10 de dano por nível de espaço acima do 7º**. Essa progressão não existe na descrição oficial de *Fire Storm*. O valor foi removido. A magia continua causando 7d10 de dano de fogo, com teste de Destreza para metade, usando até dez cubos contíguos de 3 m; objetos sofrem dano e objetos inflamáveis não vestidos ou carregados pegam fogo. A opção de deixar a vida vegetal ilesa permanece somente no resumo 2014, que a contém.

A ficha 2024 foi conferida separadamente: também causa 7d10 e não oferece progressão em espaços superiores; sua redação não inclui a opção de poupar vida vegetal. A entrada 2024 permanece um registro próprio, sem reutilizar o texto da versão 2014.

A CI passou a exigir o dano-base 7d10, a existência da entrada 2024 e a ausência de `higherLevels` no override 2014. Não foram alteradas outras fichas nem dados de classes nesta rodada.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado da alteração:** código no commit `cda9939`; proteção CI no commit `b6900bf`; registro desta auditoria gravado na branch de trabalho. Workflow Android ainda não confirmado para o head final.


## Correção de componente — Mordenkainen’s Sword 2014 (11 de dezembro de 2026)

A conferência da ficha `5e-espada-arcana` encontrou um componente material resumido em excesso. A versão 2014 especifica uma espada em miniatura de platina **com empunhadura e pomo de cobre e zinco**, no valor de 250 PO. O helper agora repõe essa descrição completa apenas na edição 2014. O componente simplificado próprio da ficha 2024 `55-espada-arcana` não foi alterado.

A CI recebeu uma assertion para evitar a perda desse detalhe. Fonte: [D&D Beyond — Basic Rules 2014, Mordenkainen’s Sword](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

Código gravado no commit `a590a5f`; assertion de CI no commit `c1e02a5`. O build Android do head atualizado continua pendente de execução confirmada.


## Revisão comparativa — Divine Word / Palavra Divina 2014 e 2024 (11 de dezembro de 2026)

A comparação das duas edições revelou erros na ficha `5e-palavra-divina`. A versão 2014 foi corrigida para os quatro efeitos cumulativos por faixa de pontos de vida: até 50 PV, Surda por 1 minuto; até 40 PV, Surda e Cega por 10 minutos; até 30 PV, Cega, Surda e Atordoada por 1 hora; até 20 PV, morte instantânea. O resumo anterior aplicava Amedrontado e Atordoado por apenas uma rodada, o que não corresponde ao texto de 2014.

Também foi corrigido o banimento extraplanar: qualquer Celestial, Elemental, Fada ou Corruptor que falhe na salvaguarda de Carisma é enviado ao plano de origem e não pode retornar ao plano atual durante 24 horas, independentemente dos PV atuais. A ficha anterior restringia esse efeito aos que tinham 20 PV ou menos.

A entrada `55-palavra-divina` permanece separada e não recebeu essas regras de 2014. A mecânica 2024 usa seus próprios intervalos e condições: até 20 PV, morte; 21–30 PV, Cego, Surdo e Atordoado por 1 hora; 31–40 PV, Cego e Surdo por 10 minutos; 41–50 PV, Surdo por 1 minuto; além do banimento extraplanar para criaturas aplicáveis que falhem.

Foram adicionadas verificações CI para os quatro limites 2014, o banimento independente dos PV e a remoção da condição Amedrontado incorreta. Nenhum ID foi alterado; a mudança ficou restrita à ficha 2014 e às assertions correspondentes.

Fonte oficial: D&D Beyond Basic Rules 2014, “Divine Word”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; comparação da versão 2024 com D&D Beyond Basic Rules 2024, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado da alteração:** regra no commit `403a825`; assertions CI no commit `d9d8d71`; relatório registrado na branch de auditoria. CI Android do head atualizado ainda pendente.


## Revisão de regra — Mordenkainen's Sword 2024 (11 de dezembro de 2026)

O complemento de `55-espada-arcana` havia alterado a duração para “1 minuto” e afirmava que a magia não exigia Concentração. A consulta da ficha individual da magia no D&D Beyond, vinculada ao *Player's Handbook* 2024, mostra **Concentração, até 1 minuto**. A duração e a regra mecânica da ficha foram corrigidas para refletir isso. Permanecem intactos o alcance de 27 m, a espada em miniatura de 250+ PO, o ataque mágico corpo a corpo de 4d12 + modificador de conjuração e o uso de Ação Bônus para mover a espada até 9 m e repetir o ataque.

A página agregada “Spell Descriptions” das Basic Rules 2024 apresenta a duração apenas como “1 Minute”, sem o marcador de Concentração; para esta distinção foi usada a ficha individual do D&D Beyond, que declara explicitamente “Concentration 1 Minute”. A classe continua Bardo e Mago. A alteração é exclusiva do registro 2024; a ficha 2014 preserva seu componente material específico e suas regras próprias.

A CI agora exige `Concentração, até 1 minuto` e bloqueia a antiga frase que dizia não exigir Concentração. Nenhum ID foi alterado.

Fonte: [D&D Beyond — Mordenkainen's Sword (Player's Handbook 2024)](https://www.dndbeyond.com/spells/2619118-mordenkainens-sword).

**Estado:** correção de código em `847a338`, assertion em `b2078fd`, documentação nesta branch; a conclusão da CI Android do head atualizado permanece pendente.


## Conferência de cobertura por classe — 7º círculo 2024 (11 de dezembro de 2026)

A lista de magias de 7º círculo das seis classes foi comparada com as entradas da biblioteca 5.5e. A checagem não encontrou ficha básica ausente nem classe faltando no conjunto auditado. Totais nas listas oficiais: **Bardo 12; Clérigo 8; Druida 6; Feiticeiro 8; Bruxo 4; Mago 13**. As listas se sobrepõem, portanto a soma representa atribuições de classe e não magias únicas.

Uma dúvida específica sobre **Símbolo** foi resolvida: o registro `55-simbolo` já declara Bardo, Clérigo, Druida e Mago. A classe Druida não estava faltando, e a ficha não precisou de alteração. **Palavra de Poder: Fortificar** também está presente como `55-palavra-de-poder-fortificar`, com classes Bardo e Clérigo, registrada separadamente a partir do *Player's Handbook* 2024. As entradas 2014 não foram alteradas durante esta comparação.

A CI agora protege a presença de Druida em Símbolo 2024 e a entrada de Palavra de Poder: Fortificar. Esta rodada é uma validação de cobertura por classe; não modifica as regras mecânicas das magias.

Fontes oficiais: [D&D Beyond Basic Rules 2024 — Character Classes](https://www.dndbeyond.com/sources/dnd/br-2024/character-classes), seções “Level 7 Bard/Cleric/Druid/Sorcerer/Warlock/Wizard Spells”; *Player's Handbook* 2024, p. 306, “Power Word Fortify”.

**Estado:** nenhuma alteração de dados de classe necessária. Assertions CI registradas no commit `e6a0609`; execução Android do head com a correção de Concentração da Espada de Mordenkainen e essas novas assertions ainda em andamento.


## Revisão individual — Finger of Death / Dedo da Morte 2014 (11 de dezembro de 2026)

A biblioteca contém duas declarações 2014 equivalentes, `5e-dedo-da-morte` e `5e-dedo-morte`, que são agrupadas na deduplicação por identidade da magia. A comparação com a ficha oficial encontrou diferença de completude: uma das declarações mencionava apenas que o Humanoide poderia se erguer posteriormente sob controle; a outra mencionava controle permanente, mas não explicitava o momento nem o comando verbal. Para impedir que a deduplicação escolha a descrição menos completa, foi criado um override comum às duas variantes.

A regra 2014 agora especifica que o Humanoide morto se ergue como Zumbi **no início do próximo turno** e que o Zumbi fica **permanentemente sob o comando do conjurador**, seguindo suas ordens verbais da melhor forma que puder. O dano permanece 7d8 + 30 necrótico, com salvaguarda de Constituição para metade. Nenhum texto da edição 2024 foi alterado; nela o efeito secundário é apresentado separadamente como obediência a ordens verbais, sem misturar a frase histórica da edição 2014.

A CI exige a presença do override que cobre os dois IDs e a redação do controle permanente/ordens verbais. IDs preservados.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Finger of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Finger of Death](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra corrigida no commit `4515185`; assertions no commit `a244fac`; validação Android do head atual pendente.


## Revisão comparativa — Regenerate / Regeneração 2014 e 2024 (11 de dezembro de 2026)

A comparação das fichas oficiais encontrou duas diferenças que o resumo 2014 havia perdido. O componente de *Regenerate* 2014 exige uma roda de orações **e água benta**; a ficha `5e-regeneracao` continha apenas a roda. O componente foi completado. Também faltava a regra especial de recolocação: além de regenerar partes amputadas após 2 minutos, se o conjurador tiver a parte decepada e a mantiver contra o coto, a magia une a parte ao corpo instantaneamente. Essa regra foi acrescentada ao campo mecânico 2014. O efeito contínuo foi esclarecido como 1 PV no início de cada turno durante 1 hora (10 PV por minuto).

A ficha 2024 `55-regeneracao` foi mantida independente: seu componente é somente uma roda de orações, e o texto 2024 diz que partes decepadas voltam a crescer após 2 minutos, sem repetir a regra 2014 de recolocação imediata com a parte disponível. O efeito de cura base (4d8 + 15) e a recuperação de 1 PV no início de cada turno por 1 hora são comuns às duas.

A CI agora exige a água benta e a regra de junção instantânea no registro 2014 e mantém o componente 2024 separado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Regenerate](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Regenerate](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `43bccff`; assertions CI no commit `79d438c`; esta entrada registra a distinção entre edições. CI Android do head atualizado pendente.


## Revisão comparativa — Magnificent Mansion / Mansão Magnífica 2014 e 2024 (11 de dezembro de 2026)

A revisão da ficha `5e-mansao-magnifica` encontrou um componente material incorreto e um resumo mecânico curto demais. O componente oficial 2014 não é um portal feito genericamente de marfim, prata e ouro por 15 PO: exige **um portal em miniatura esculpido em marfim, um pequeno pedaço de mármore polido e uma colher minúscula de prata, cada item valendo pelo menos 5 PO**. A ficha também foi ampliada para especificar o portal cintilante de 1,5 m × 3 m, acesso de criaturas designadas, abertura/fechamento sem ação a até 9 m, invisibilidade quando fechado, limite de 50 cubos de 3 m, banquete de nove pratos para até 100 pessoas, 100 criados quase transparentes, tarefas permitidas e proibição de atacar/danificar criaturas, restrição dos criados de não saírem da mansão e expulsão de criaturas e objetos ao fim da magia. A redação de expulsão de objetos segue a errata 2014 do PHB.

A ficha 2024 `55-mansao-magnifica` foi mantida sem alteração: seu material é uma porta em miniatura no valor mínimo de 15 PO, e a regra usa o texto atualizado da versão 2024. Não houve mistura de componentes nem fusão das fichas.

A CI recebeu assertions para proteger o componente e as regras dos criados da versão 2014 e para manter distinta a porta material da versão 2024.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Magnificent Mansion](https://www.dndbeyond.com/spells/2179-magnificent-mansion); [D&D Beyond — Basic Rules 2024, Mordenkainen's Magnificent Mansion](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [D&D Beyond — PHB 2014 Errata, Magnificent Mansion](https://www.dndbeyond.com/sources/dnd/sae/players-handbook-2014).

**Estado:** ficha 2014 corrigida no commit `9f444d3`; assertions CI no commit `80bda81`; build Android do head atualizado pendente.


## Revisão individual — Symbol / Símbolo 2014 e 2024 (11 de dezembro de 2026)

A revisão revelou que o resumo 2014 continha os oito efeitos, mas omitia regras que determinam como o glifo é encontrado e acionado. A ficha `5e-simbolo` agora explicita: o limite de 3 m de diâmetro; o rompimento e encerramento sem ativação se o objeto for movido mais de 3 m do local da conjuração; a detecção por Inteligência (Investigação) contra a CD de magia; exemplos de gatilhos para superfícies (tocar/pisar, remover cobertura, aproximar-se ou manipular o objeto) e objetos (abrir, aproximar-se, ver/ler); e a possibilidade de restringir o gatilho por circunstâncias, características físicas ou tipo de criatura, além de isentar criaturas que digam uma senha.

As oito opções da versão 2014 foram detalhadas com as salvaguardas e durações: Morte (10d10 necrótico); Discórdia (Constituição, 1 minuto); Medo (Sabedoria, 1 minuto e afastamento); Desespero (Carisma, 1 minuto); Loucura (Inteligência, 1 minuto); Dor (Constituição, 1 minuto); Sono (Sabedoria, 10 minutos); e Atordoamento (Sabedoria, 1 minuto). Ao ativar, o glifo preenche esfera de 18 m de raio com luz fraca por 10 minutos; a magia termina após esse período. A regra de alvo para a criatura presente na ativação, a que entra pela primeira vez no turno e a que termina o turno na esfera foi mantida, sem acrescentar a limitação por turno que a redação 2024 explicitou.

A ficha 2024 `55-simbolo` permanece separada: seu glifo é percebido por Sabedoria (Percepção), oferece somente Morte, Discórdia, Medo, Dor, Sono e Atordoamento, e usa os detalhes de gatilho e ativação da versão 2024. Desespero e Loucura continuam exclusivos da versão 2014; a mudança não os introduziu em 2024.

A CI protege o teste de Investigação, a quebra do glifo por deslocamento do objeto, as duas opções 2014 exclusivas e exemplos de gatilhos. Nenhum ID ou mapeamento de classe foi alterado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Symbol](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Symbol](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** mecânica 2014 corrigida no commit `c27b5cc`; assertions CI no commit `c8ce5bf`; CI Android do head atualizado pendente.


## Revisão individual — Project Image / Projetar Imagem 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-projetar-imagem` estava resumida demais e não separava corretamente as ações de controle e de alternância sensorial. O texto agora explicita que a imagem aparece em um local que o conjurador já tenha visto dentro de 500 milhas (aprox. 800 km), independentemente de obstáculos; pode ser movida até o dobro do deslocamento com uma ação, que também permite gesticular, falar e comportar-se; e imita perfeitamente os maneirismos do conjurador. A troca entre os sentidos da imagem e os próprios sentidos é feita com uma **Ação Bônus** no turno do conjurador. Enquanto usa os sentidos da cópia, o conjurador fica Cego e Surdo em relação ao próprio ambiente. A ficha também recebeu a regra de que interação física revela a ilusão e que uma criatura pode gastar sua ação para examiná-la, fazendo teste de Inteligência (Investigação) contra a CD de magia; em sucesso, percebe a ilusão, enxerga através dela e ouve os sons como ocos. A imagem é intangível e desaparece se sofrer qualquer dano, encerrando a magia.

A ficha 2024 `55-projetar-imagem` permaneceu separada: sua formulação usa Ação Mágica para controlar a cópia e a ação Estudar para examiná-la, conforme as regras de 2024. Não foram misturados os termos de ação das duas edições.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Project Image](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), texto da magia a partir da seção “Project Image”.

**Estado:** regra corrigida no commit `f0e30cd`; assertions CI no commit `8bc309c`; build Android deste head pendente.

## Conferência de cobertura por classe — 7º círculo 2014 (11 de dezembro de 2026)

As listas gerais do núcleo PHB 2014 foram cotejadas para as seis classes conjuradoras: **Bardo (9), Clérigo (8), Druida (5), Feiticeiro (8), Bruxo (4) e Mago (14)**. Essa contagem se refere às listas do núcleo, sem somar magias suplementares. Em separado, a errata da 5ª impressão de *Princes of the Apocalypse* acrescenta *Redemoinho* à lista de Feiticeiro, mantendo o registro XGE como Druida, Feiticeiro e Mago. Exemplos que poderiam provocar falsas correções foram verificados individualmente: *Etherealness* não está na lista de Druida; *Conjure Celestial* é exclusiva de Clérigo; *Symbol* não está na lista de Druida; *Reverse Gravity* está na lista de Druida, Feiticeiro e Mago; *Plane Shift* está em Clérigo, Druida, Feiticeiro, Bruxo e Mago; e *Finger of Death* está em Feiticeiro, Bruxo e Mago. Nenhuma atribuição do núcleo PHB precisou ser adicionada ou removida nesta comparação; as extensões de suplementos foram auditadas em suas seções próprias.

As listas têm sobreposição, então a soma das quantidades por classe não é a contagem de magias únicas. Esta é uma verificação de cobertura e classificação, não substitui o cotejo mecânico individual das fichas.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Spell Lists](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), listas de magias de 7º círculo nas seções das seis classes.


## Revisão comparativa — Etherealness / Eterealidade 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 estava incompleta: descrevia a entrada na Fronteira Etérea e a visão em tons de cinza, mas não registrava o encerramento voluntário com ação, a interação restrita a criaturas do Plano Etéreo, a impossibilidade de percepção/interação por criaturas de fora sem recurso especial, a passagem através de objetos e efeitos que não estejam no Etéreo, nem a regra completa de retorno. Foi criado um override comum às duas declarações legadas `5e-eterealidade` e `5e-forma-eterea`, preservando seus IDs e unificando a mecânica para que a deduplicação não selecione um resumo mais fraco.

A ficha agora declara que o conjurador pode encerrar a magia com uma ação; mover-se verticalmente custa o dobro do movimento; vê e ouve o plano de origem em tons de cinza até 18 m; só afeta e é afetado por criaturas que estejam no Plano Etéreo; criaturas de fora não o percebem nem interagem sem habilidade especial/magia; ignora objetos e efeitos que não estejam no Etéreo e atravessa os objetos do plano de origem. Quando a magia termina, retorna ao espaço correspondente; se estiver ocupado, é deslocado para o espaço desocupado mais próximo e sofre dano de força igual ao dobro da distância percorrida. Também foi mantida a regra de que não funciona se conjurada no Plano Etéreo ou em plano que não faça fronteira com ele.

A ficha 2024 `55-eterealidade` permanece independente. A redação 2024 não inclui o encerramento voluntário com ação; portanto, a alteração 2014 não foi aplicada a ela. A progressão de espaços superiores que permite até três criaturas voluntárias por nível acima do 7º já estava registrada nas duas edições e foi preservada.

A CI agora exige o override comum às duas variantes 2014, o encerramento voluntário, a regra de ignorar objetos/efeitos e o dano ao retornar em espaço ocupado.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Etherealness](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Etherealness](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 no commit `52a975d`; assertions CI no commit `9b9078e`; build Android deste head pendente.

 
## Revisão mecânica — 7º círculo 2014, lote inicial (11 de dezembro de 2026)

- **Conjurar Celestial:** corrigido o tempo de conjuração para 1 minuto; incluída a progressão para Celestial de ND 5 ao usar espaço de 9º círculo; completados iniciativa, turnos próprios e comandos.
- **Bola de Fogo Retardada:** as duas declarações locais (`5e-bola-fogo-retardada` e `5e-bola-fogo-controlavel`) agora compartilham a regra de toque, teste de Destreza, arremesso, explosão ao atingir criatura/objeto e progressão de dano.

A auditoria das demais fichas 2014 continua separada das versões 2024.


## Conferência complementar — regras centrais de 7º círculo 2014

Conferidas as interações mais fáceis de truncar nas fichas de Eterealidade, Transição Planar, Rajada Prismática, Símbolo, Teletransporte, Isolamento, Simulacro e Palavra Divina. Não foi necessária alteração de regra nesse grupo; foram adicionadas assertions para preservar os efeitos e salvaguardas.


## Ajuste de listas de classe — suplementos XGE de 7º círculo

- **Coroa Estelar:** Feiticeiro, Bruxo e Mago.
- **Palavra de Poder: Dor:** Feiticeiro, Bruxo e Mago.
- **Templo dos Deuses:** Clérigo.
- **Redemoinho:** Druida e Mago.

Removidos os placeholders genéricos de classe das quatro fichas.


## Revisão mecânica — 7º círculo 2014, lote adicional (11 de dezembro de 2026)

- **Espada Arcana (*Mordenkainen's Sword*):** completado o ataque mágico corpo a corpo imediato quando a espada aparece; em cada turno, a Ação Bônus permite movê-la até 6 m e repetir o ataque. Dano de 3d10 de força.
- **Ressurreição (*Resurrection*):** corrigida a ficha para o texto 2014: retorno com todos os PV, cura de venenos e doenças normais, preservação de doenças mágicas e maldições, restauração de partes do corpo e penalidade inicial de –4 reduzida em 1 a cada Descanso Longo. Preservada também a provação adicional quando a criatura estava morta há um ano ou mais: até concluir um Descanso Longo, o conjurador não pode conjurar magias e tem Desvantagem em ataques, testes de habilidade e testes de resistência.
- **Cárcere de Energia (*Forcecage*):** conferida novamente; dimensões, empurrão de criaturas parcialmente contidas, teste de Carisma para teleporte/viagem planar, bloqueio do Plano Etéreo e imunidade a Dissipar Magia já estavam corretos.
- **Isolamento (*Sequester*):** conferido novamente; alvo voluntário, invisibilidade, proteção contra Adivinhação/vidência, animação suspensa sem envelhecimento, condição de término a até 1,6 km e encerramento por dano já estavam registrados.

Fontes: [D&D Beyond — Basic Rules 2014, Mordenkainen's Sword e Resurrection](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [SRD 5.1 — Forcecage e Sequester](https://media.dndbeyond.com/compendium-images/srd/5.1/SRD-OGL_V5.1.pdf).

Assertions específicas adicionadas ao workflow Android para o ataque inicial e recorrente da Espada Arcana, limites de Ressurreição e presença da provação adicional por tempo morto de um ano ou mais. A validação completa do novo head ainda está pendente.


## Revisão mecânica — 7º círculo 2014, continuação e suplementos XGE (11 de dezembro de 2026)

### Magias do núcleo 2014

- **Inverter a Gravidade (*Reverse Gravity*):** completado o texto mecânico: cilindro de 15 m de raio e 30 m de altura; objetos e criaturas não ancorados caem para cima; salvaguarda de Destreza permite agarrar objeto fixo; colisão com teto/obstáculo sólido; criaturas e objetos que chegam ao topo sem colisão ficam pairando; ao fim, caem para baixo.
- **Tempestade de Fogo (*Fire Storm*):** conferida; até dez cubos de 3 m conectados por faces, 7d10 de fogo, metade em sucesso, dano a objetos e ignição de objetos inflamáveis não vestidos/carregados; vida vegetal pode ser poupada.
- **Dedo da Morte (*Finger of Death*):** conferido; 7d8 + 30 necrótico, salvaguarda de Constituição para metade e Humanoide morto pela magia se ergue no início do próximo turno como Zumbi permanentemente sob comando verbal.
- **Regeneração (*Regenerate*):** conferida; 4d8 + 15 PV iniciais, 1 PV no início de cada turno durante 1 hora, partes decepadas restauradas após 2 minutos e recolocação instantânea se a parte for mantida junto ao coto.
- **Miragem Arcana (*Mirage Arcane*):** conferida; terreno de até 1 milha quadrada por 10 dias, forma geral do terreno preservada, estruturas podem ser alteradas/acrescentadas, criaturas não são disfarçadas ou criadas, elementos sensoriais podem alterar a mobilidade, peças ilusórias removidas desaparecem e Visão da Verdade revela o terreno real sem eliminar os demais elementos táteis da ilusão.

### Suplementos — Xanathar's Guide to Everything

- **Coroa Estelar (*Crown of Stars*):** sete orbes, ataque mágico à distância como Ação Bônus a até 36 m, 4d12 radiante, orbe gasto mesmo em erro, efeitos de iluminação conforme a quantidade restante e +2 orbes por nível do espaço acima do 7º.
- **Palavra de Poder: Dor (*Power Word Pain*):** só afeta alvo com até 100 PV e não afeta criatura imune a Enfeitiçado; deslocamento máximo de 3 m, Desvantagem em ataques/testes/salvaguardas exceto Constituição, teste de Constituição para conseguir conjurar e repetição no fim de cada turno.
- **Templo dos Deuses (*Temple of the Gods*):** templo em cubo desocupado de até 36 m por lado, duração de 24 horas, porta controlada pelas criaturas designadas, tipos de criatura repelidos por salvaguarda de Carisma, penalidade de 1d4 para ataques/testes/salvaguardas de criaturas afetadas no interior, proteção contra Adivinhação, bônus de cura por modificador de Sabedoria, bloqueio físico/etéreo, imunidade a Dissipar Magia e Campo Antimagia e destruição por Desintegrar.
- **Redemoinho (*Whirlwind*):** cilindro de 3 m de raio e 9 m de altura, movimento de até 9 m com ação, sucção de objetos Médios ou menores soltos, teste recorrente de Destreza por turno para dano 10d6 contundente, salvaguarda de Força para evitar Contido, elevação de 1,5 m por turno e teste de Força ou Destreza para escapar e ser arremessado a 3d6 × 3 m.

A única alteração de regra nesta rodada foi o override explícito de Inverter a Gravidade; as demais fichas já continham os efeitos cotejados e foram preservadas. O workflow Android agora protege os pontos críticos deste lote com assertions de regressão.

Fontes centrais: [D&D Beyond — Basic Rules 2014, Finger of Death](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Fire Storm](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Reverse Gravity e Resurrection](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [Regenerate](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells). Suplemento: Xanathar's Guide to Everything, cap. 3, pp. 166–171; índices e textos auxiliares de consulta: [Crown of Stars](https://dnd5e.wikidot.com/spell:crown-of-stars), [Power Word Pain](https://dnd5e.wikidot.com/spell:power-word-pain), [Temple of the Gods](https://dnd-portal.com/spells/temple-of-the-gods/) e [Whirlwind](https://www.dndbeyond.com/spells/2409-whirlwind).

**Estado:** override e assertions registrados; CI Android completa do novo head pendente. A auditoria total de 7º círculo 2014 permanece aberta até cobrir também os registros 2014 de outros suplementos que constam no catálogo.


## Revisão mecânica — 7º círculo 2014, suplementos TCE / EGW / FTD (11 de dezembro de 2026)

Foram revisadas as três magias suplementares restantes identificadas nesta rodada como conteúdo de regras 2014:

- **Sonho do Véu Azul (*Dream of the Blue Veil*, Tasha's Cauldron of Everything):** classes corrigidas para Bardo, Feiticeiro, Bruxo e Mago. Mantidos tempo de conjuração de 10 minutos, alcance de 6 m, duração de 6 horas, até oito criaturas voluntárias, componente de item mágico originário do mundo de destino ou criatura voluntária nascida nele, transporte físico e mental ao completar a duração, destino seguro a até 1,6 km da origem do item/nascimento e encerramento individual por dano (ou geral se o conjurador sofrer dano).
- **Vínculo Essencial (*Tether Essence*, Explorer's Guide to Wildemount):** acesso corrigido para Mago das tradições Cronurgia ou Graviturgia, sem atribuir a magia à lista geral de todas as classes. Confirmados alcance de 18 m, concentração até 1 hora, cordão de platina de 250 PO consumido, salvaguardas de Constituição com Desvantagem quando as criaturas estão a até 9 m, possibilidade de falha voluntária, efeito nulo se qualquer teste tiver sucesso, compartilhamento idêntico de dano e cura e encerramento para ambas se uma chegar a 0 PV ou a magia terminar para uma.
- **Transformação Dracônica (*Draconic Transformation*, Fizban's Treasury of Dragons):** classes corrigidas para Druida, Feiticeiro e Mago. Confirmados conjuração com Ação Bônus, Concentração até 1 minuto, estatueta de dragão de 500 PO, Visão às Cegas de 9 m, Voo de 18 m e sopro em cone de 18 m que causa 6d8 de força (metade com sucesso em Destreza), disponível na conjuração e como Ação Bônus nos turnos posteriores.

As três fichas já continham a maior parte das regras específicas; as alterações desta rodada corrigem sobretudo o acesso por classe e a apresentação do escopo de cada lista. Foram adicionadas assertions automatizadas para classes, alvos, condições de salvaguarda, encerramento e habilidades de Transformação Dracônica.

Referências: [D&D Beyond — Dream of the Blue Veil](https://www.dndbeyond.com/posts/916-spell-spotlight-dream-of-the-blue-veil); [D&D Beyond — Spell Spotlight: Dunamancy / Tether Essence](https://www.dndbeyond.com/posts/757-spell-spotlight-dunamancy); [D&D Beyond — Druid spells / Draconic Transformation](https://www.dndbeyond.com/spells/class/3-druid); [D&D Beyond — Sorcerer spells / Draconic Transformation](https://www.dndbeyond.com/spells/class/6-sorcerer); [D&D Beyond — suporte de Explorer's Guide to Wildemount e lista de magias das subclasses de Mago](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/59558-support-thread-explorers-guide-to-wildemount).

**Estado:** correções e assertions registradas; CI Android do head mais recente pendente. A auditoria total continua aberta até revisar os demais registros de círculo 7 e confirmar sua edição/fonte, sem incluir como 2014 conteúdo 2024/5.5e.


## Revisão mecânica — Criar Magen e reconciliação de suplementos 2014 (11 de dezembro de 2026)

- **Criar Magen (*Create Magen*, Icewind Dale: Rime of the Frostmaiden):** confirmado como magia de 7º círculo de Transmutação, conjuração de 1 hora, alcance Toque e lista de Mago. Componentes conferidos: frasco de mercúrio de 500 PO e boneco humano em tamanho real, ambos consumidos; haste de cristal intrincada de pelo menos 1.500 PO, não consumida. A ficha registra os três resultados possíveis (Demos, Galvan e Hypnos Magen), o comando irrestrito e a redução do máximo de PV do conjurador em valor igual ao ND do Magen, mínimo 1 PV, revertida apenas por Desejo.
- Os três blocos de estatísticas exibidos dentro da ficha foram comparados individualmente: **Demos Magen** (CA 16, 51 PV, ND 2, espada grande/besta leve); **Galvan Magen** (CA 14, 68 PV, ND 3, voo, imunidade a elétrico/veneno e Descarga Estática); **Hypnos Magen** (CA 12, 34 PV, ND 1, telepatia de 9 m, Chicote Psíquico e Sugestão CD 12). Os dados principais, características e ações já estavam corretos; nenhuma alteração do bloco foi necessária.
- O workflow foi ampliado com assertions para classe, componente, escolha de Magen, custo permanente de PV e campos/ações dos três blocos.

### Inventário da edição 2014 — 7º círculo

A reconciliação atual do catálogo identifica **28 magias distintas** no escopo 2014:
- 20 magias do núcleo PHB 2014 (25 IDs locais, incluindo cinco pares de IDs/aliases para variantes com o mesmo nome inglês).
- 4 magias de *Xanathar's Guide to Everything*.
- 1 de *Tasha's Cauldron of Everything* (Sonho do Véu Azul).
- 1 de *Explorer's Guide to Wildemount* (Vínculo Essencial).
- 1 de *Fizban's Treasury of Dragons* (Transformação Dracônica).
- 1 de *Icewind Dale: Rime of the Frostmaiden* (Criar Magen).

Registros novos de fontes 2025/2026 não foram contados como 2014: *Forgotten Realms: Heroes of Faerûn* e *Arcana Unleashed* aparecem identificados no catálogo como conteúdo 5.5e; *Void Star* (D&D Beyond Drops, junho de 2026) fica separado para reconciliação de edição/fonte própria. Não foram fundidos registros com regras de outra edição.

**Estado:** os 28 registros 2014 identificados foram individualmente cotejados e suas pendências/correções desta rodada estão documentadas. A auditoria do 7º círculo continua aberta para uma verificação final de cobertura, deduplicação, metadados e CI do último head; não declarar concluída enquanto essa reconciliação final não passar.


## Errata de classe — Redemoinho e conferência de Palavra de Poder: Dor (11 de dezembro de 2026)

- **Redemoinho (*Whirlwind*, XGE):** classe corrigida de Druida/Mago para **Druida, Feiticeiro e Mago**. A errata oficial da 5ª impressão de *Princes of the Apocalypse*, apêndice B, acrescenta explicitamente Redemoinho como magia de 7º círculo à lista de Feiticeiro. A regra mecânica do feitiço permanece inalterada.
- **Palavra de Poder: Dor (*Power Word Pain*, XGE):** confirmadas as listas gerais de Feiticeiro, Bruxo e Mago. A menção em listas de opções de subclasse/acesso especial não deve ser confundida com inclusão na lista geral de magias de Clérigo; não foi adicionada a classe Clérigo ao registro principal.
- Assertions CI adicionadas/ajustadas para exigir as três classes corretas de Redemoinho, conforme a errata, e conservar a separação da lista geral de Palavra de Poder: Dor.

Fonte oficial: [D&D Beyond — Princes of the Apocalypse, Sage Advice & Errata, Appendix B: Sorcerer Spells](https://www.dndbeyond.com/sources/dnd/sae/princes-of-the-apocalypse). Referência de classe para Palavra de Poder: Dor: [índice de magia XGE](https://dnd5e.wikidot.com/spell:power-word-pain) e [página do spell em Fandom, com Learned By](https://dnd-5e.fandom.com/wiki/Power_Word_Pain).

**Estado:** correção de classe registrada; CI Android no novo head pendente.


## Proteção de cobertura do inventário 2014 — 7º círculo

O workflow Android agora exige os **33 IDs locais/aliases** que representam as **28 magias distintas** auditadas: 25 IDs do núcleo PHB (incluindo aliases/variantes de nome) e oito registros suplementares (XGE, TCE, EGW, FTD e IDRotF). Cada ID precisa ter exatamente uma declaração de catálogo e nível 7. A checagem foi executada contra o conteúdo atual e encontrou os 33 IDs, sem ausências ou círculos incorretos.

A execução #1137 concluiu com sucesso, incluindo build Android, assinatura do APK, verificação da assinatura e pacote-fonte. A nova asserção de cobertura está na execução #1142; o head mais recente de documentação e tarefas está sendo revalidado na execução #1144. A auditoria continua aberta até a CI do head atual concluir.


## Detalhe de duração — Palavra de Poder: Dor 2014

*Power Word Pain* mantém **duração Instantânea**, conforme Xanathar's Guide to Everything, mesmo que o efeito de dor permaneça até o alvo obter sucesso numa salvaguarda de Constituição ao fim de um turno. A duração não deve ser alterada para “1 minuto”; o término por salvaguarda está descrito no efeito, não no campo de duração. A ficha já mantinha o campo correto; o workflow agora exige a duração Instantânea e reprova uma sobrescrita de duração no override mecânico.

Fonte de conferência: [texto de Power Word Pain, Xanathar's Guide to Everything](https://dnd5e.wikidot.com/spell:power-word-pain) e [reprodução da página 163](https://dnd-spells.com/spell/power-word-pain).


## Reconciliação final do inventário — 7º círculo 2014 (11 de dezembro de 2026)

A varredura do catálogo Kotlin foi repetida incluindo as duas formas de declaração usadas pelo projeto (`s(...)` e `sp(...)`), além dos overrides compartilhados. O inventário 2014 fecha em **28 magias distintas**:

**PHB 2014 — 20 magias**
- Espada Arcana; Conjurar Celestial; Bola de Fogo Retardada; Palavra Divina; Forma Etérea; Dedo da Morte; Tempestade de Fogo; Jaula de Força/Cárcere de Energia; Mansão Magnífica; Miragem Arcana.
- Transição Planar; Rajada Prismática; Regeneração; Projetar Imagem; Ressurreição; Isolamento; Simulacro; Símbolo; Teletransporte; Inverter a Gravidade.

**Suplementos 2014 — 8 magias**
- *Xanathar's Guide to Everything*: Coroa Estelar, Palavra de Poder: Dor, Templo dos Deuses e Redemoinho.
- *Tasha's Cauldron of Everything*: Sonho do Véu Azul.
- *Explorer's Guide to Wildemount*: Vínculo Essencial.
- *Fizban's Treasury of Dragons*: Transformação Dracônica.
- *Icewind Dale: Rime of the Frostmaiden*: Criar Magen.

As versões 5.5e/2024 e os registros identificados como conteúdo 2025/2026 foram excluídos desta contagem. As variantes locais e aliases permanecem preservados, sem fundir regras de edições diferentes.

**Cobertura automatizada:** os 33 IDs locais/aliases esperados foram verificados no catálogo, cada um com uma declaração e nível 7. A CI Android **#1150** (run `48799723975`), no commit `f87216eb5760a68cfc221d84e69dfacc640ed99a`, concluiu com sucesso: auditoria estática, build do APK assinado, verificação da assinatura, empacotamento e salvamento do APK e do projeto-fonte.

**Estado:** não foi encontrado registro 2014 adicional de 7º círculo fora do inventário acima nesta varredura. As 28 magias identificadas têm revisão mecânica individual registrada. A etapa continua aberta até a integração da branch/PR e a validação do estado integrado. Não houve teste de instalação em dispositivo físico.


## Conferência de versão publicada — Transformação Dracônica (FTD, 11 de dezembro de 2026)

A ficha já estava mecanicamente correta; a revisão não alterou seus valores. A comparação com a versão publicada em *Fizban's Treasury of Dragons* (p. 19) confirmou: conjuração com **1 ação bônus**, Concentração até 1 minuto, alcance Pessoal, estatueta de dragão de 500 PO, Visão às Cegas de 9 m, sopro em cone de 18 m com 6d8 de dano de força e deslocamento de voo de 18 m. A versão preliminar de Unearthed Arcana não deve ser usada no lugar do texto publicado.

Foram acrescentadas assertions no workflow para conferir o tempo de conjuração e os valores de classe, cone, dano, visão e voo dentro do override específico de FTD, evitando que uma ocorrência de texto em outra magia satisfaça o teste. Referências: *Fizban's Treasury of Dragons*, p. 19; [índice de magias do D&D Beyond](https://www.dndbeyond.com/spells).


## Revisão individual — Simulacrum / Simulacro 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-simulacro` descrevia a cópia com metade dos PV, sem equipamento, amigável e sob comando do conjurador, mas omitia explicitamente uma diferença importante de estatísticas: a duplicata é uma criatura do tipo **Constructo**. O override agora esclarece que ela é parcialmente real, formada de gelo ou neve, pode agir e ser afetada como criatura normal e usa todas as estatísticas do original, exceto tipo Constructo, metade do máximo de PV e ausência de equipamento. Também deixa explícito que ela atua no turno do conjurador em combate e obedece às ordens faladas. Permanecem as regras de que não aprende nem se torna mais poderosa, não aumenta de nível ou outras capacidades e não recupera espaços de magia gastos; pode ser reparada em laboratório alquímico por 100 PO de ervas e minerais raros por PV; derrete ao atingir 0 PV; e duplicatas anteriores são destruídas quando a magia é conjurada novamente.

A ficha 2024 `55-simulacro` permanece separada e mantém suas condições próprias: a criatura deve permanecer a até 3 m do conjurador durante a conjuração, a pilha de gelo/neve deve ter o mesmo tamanho e a recuperação de PV ocorre durante Descanso Longo, com proximidade ao conjurador. Nenhuma regra de 2024 foi aplicada à ficha 2014.

A CI exige o override 2014, o tipo Constructo e as exceções de estatísticas/turno de combate.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Simulacrum](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Simulacrum](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `07ea0d8`; assertions CI no commit `47405da`; build Android deste head pendente.


## Revisão individual — Conjure Celestial / Conjurar Celestial 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 `5e-conjurar-celestial` já continha o limite de ND 4, mas omitia as regras de turno e comando da criatura. O override agora explicita que o Celestial desaparece ao chegar a 0 PV ou quando a magia termina; é Amigável ao conjurador e seus companheiros; rola iniciativa e possui turnos próprios; obedece comandos verbais sem consumir ação do conjurador, desde que não contrariem seu alinhamento; e, sem comandos, defende-se de criaturas hostis, mas não realiza outras ações. As estatísticas são fornecidas pelo Mestre. Com um espaço de 9º círculo, o limite aumenta para ND 5 ou inferior.

A entrada 2024 permanece separada, com o bloco de estatísticas e gatilhos próprios da versão atual. Não foram transferidos o limite de ND nem os comandos da regra 2014 para a versão 2024.

A CI agora exige o override 2014, o limite de alinhamento para comandos e o aumento para ND 5 com espaço de 9º círculo.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Conjure Celestial](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells), seção da magia de 7º círculo; [D&D Beyond — Basic Rules 2024, Conjure Celestial](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** regra 2014 corrigida no commit `fb39bc0`; assertions CI no commit `4dd1d4c`; build Android deste head pendente.


## Revisão individual — Mirage Arcane / Miragem Arcana 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 já registrava que o formato geral do terreno é preservado, que estruturas podem ser alteradas ou acrescentadas, que criaturas não são criadas/disfarçadas/ocultadas e que a ilusão tátil pode modificar Terreno Difícil. A revisão acrescentou dois esclarecimentos da regra oficial: qualquer parte do terreno ilusório removida da área da magia desaparece imediatamente; e, embora uma criatura com Visão da Verdade perceba o terreno verdadeiro, os demais elementos sensoriais da ilusão permanecem e ainda podem ser tocados e sofrer interação física.

A entrada `5e-miragem-arcana` recebeu override próprio. A ficha `55-miragem-arcana` de 2024 permanece independente, sem importar automaticamente a redação histórica nem alterar a área ou seus metadados.

A CI passou a exigir o override 2014, o desaparecimento imediato de partes removidas e a permanência da interação física com os elementos ilusórios restantes.

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Mirage Arcane](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** código 2014 no commit `3aaf8e0`; assertions CI no commit `881fa3e`; CI Android deste head pendente.


## Revisão individual — Resurrection / Ressurreição 2014 e 2024 (11 de dezembro de 2026)

A ficha 2014 continha a cura de doenças normais e a neutralização de venenos, mas não registrava a ressalva da fonte: a magia **não remove doenças mágicas, maldições ou efeitos semelhantes**. Se esses efeitos não forem removidos antes da conjuração, continuam afetando a criatura quando ela retorna à vida. Foi adicionado um override ao ID `5e-ressurreicao` para explicitar essa consequência, preservando o requisito de alma livre e disposta, retorno com PV completos, restauração de feridas e partes do corpo, penalidade –4 em ataques/salvaguardas/testes com redução de 1 por Descanso Longo e desgaste do conjurador quando o alvo está morto há um ano ou mais.

A entrada `55-ressurreicao` de 2024 permanece separada e não recebeu a condição 2014 de alma livre e disposta. Nenhum ID ou classe foi alterado.

A CI agora exige que o override de 2014 permaneça e que a persistência de doenças mágicas/maldições seja explicitada.

Fonte oficial: [Wizards of the Coast — Player's Basic Rules 2014, Resurrection, p. 100](https://media.wizards.com/2014/downloads/dnd/PlayerDnDBasicRules_v0.2.pdf); [D&D Beyond — Basic Rules 2024, Resurrection](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** override 2014 no commit `3abca7c`; assertion CI no commit `66b61b1`; execução Android do head atualizado pendente.


## Correção de conversão — dano de retorno de Etherealness 2014 (11 de dezembro de 2026)

Uma revisão da unidade de medida identificou um erro no override recém-criado para `5e-eterealidade` e `5e-forma-eterea`. A regra oficial não causa dano igual a duas vezes o número de metros deslocados; ela causa dano de força igual ao dobro do número de **pés** deslocados. A redação foi corrigida para preservar a unidade original e informar a equivalência aproximada: **6,56 pontos de dano por metro**. Exemplo: deslocamento de 10 pés causa 20 pontos de dano de força, e não 6 pontos por 3 metros.

A regra de deslocamento para o espaço desocupado mais próximo, o retorno ao plano de origem e os demais detalhes 2014 permanecem iguais. A versão 2024 continua independente.

A assertion CI foi alterada para exigir a referência aos pés e a equivalência métrica correta, impedindo a regressão para o cálculo de duas vezes os metros.

Fonte oficial: [D&D Beyond — Basic Rules 2014, Etherealness](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); a mesma redação consta no SRD 5.1.

**Estado:** correção no commit `3e72bff`; assertion CI no commit `35980f8`; novo build Android pendente.


## Revisão comparativa — Teleport / Teleporte 2024 (11 de dezembro de 2026)

A ficha `55-teletransporte` já possuía um override mecânico completo: tabela de familiaridade (círculo permanente, objeto vinculado, muito familiar, visto casualmente, visto uma vez/descrição e destino falso), intervalos de 1d100, contratempo com 3d10 de dano de força e repetição da rolagem, área semelhante, fora do alvo a 2d12 milhas com direção por d8 e chegada no alvo. Esses detalhes foram conferidos com as Basic Rules 2024 e não foram duplicados.

A revisão encontrou uma imprecisão de tradução na restrição do objeto-alvo. O texto dizia que ele não poderia estar “vestido ou carregado” por criatura não voluntária. A regra oficial diz que o objeto não pode estar **segurado ou carregado** por criatura não voluntária. A expressão foi corrigida no override 2024, mantendo o limite de objeto Grande ou menor e sem alterar o alcance ou as classes. A entrada 2014 não foi modificada.

A CI passou a exigir a formulação correta e falhar se a frase antiga reaparecer.

Fonte: [D&D Beyond — Basic Rules 2024, Teleport](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

**Estado:** texto corrigido no commit `cc6c59c`; assertion CI no commit `0b8c6f3`; build do head atualizado pendente.


## Inventário atualizado do 7º círculo 5.5e — 11 de dezembro de 2026

A lista atual da biblioteca possui **37 magias distintas** de 7º círculo 5.5e. A contagem anterior de 35 correspondia a 38 declarações estáticas `55-`/`supp-` menos três pares duplicados por aliases. Depois foram considerados também `supp-wow-laywaste` (Devastação, do crossover *D&D: World of Warcraft Gameplay Expansion*, não padrão de D&D) e `55-palavra-de-poder-fortificar` (entrada dinâmica do *Player's Handbook* 2024), acrescentando duas magias. A segunda declaração de `55-inverter-gravidade` é consolidada com o mesmo ID/identidade e não é contada novamente.

Os aliases que reduzem três declarações estáticas são: Bola de Fogo Adiável/Retardada; Dedo da Morte; Gaiola/Jaula de Força. As edições 2014 não estão incluídas na contagem 5.5e.

### Conferência de fichas suplementares já completas

A reabertura da função `withCompletedSupplementMechanics` confirmou que Sonho do Véu Azul (TCE), Vínculo Essencial (EGW), Transformação Dracônica (FTD) e Criar Magen (IDRotF) já possuem overrides mecânicos individualizados, componentes específicos e, no caso de Criar Magen, os três blocos de estatísticas. Não foram adicionados overrides redundantes nem alterados esses registros nesta rodada. As fichas de Coroa Estelar, Palavra de Poder: Dor (XGE), Templo dos Deuses e Redemoinho também já possuem overrides completos.


## Auditoria individual — 9º círculo D&D 5e 2014 e suplementos (11 de dezembro de 2026)

### PHB 2014 — 15 magias distintas

A revisão preserva os quinze registros do *Player's Handbook* (2014) e mantém o alias `5e-enxame-meteoros` consolidado com `5e-chuva-meteoros`, sem criar uma segunda magia.

- **Projeção Astral:** componentes por criatura, corpos em animação suspensa, cordão prateado, retorno ao corpo, interrupção e efeitos separados entre forma astral e corpo.
- **Sexto Sentido:** alvo voluntário, Vantagem em ataques/testes/salvaguardas, não pode ser Surpreendido, ataques contra o alvo com Desvantagem e encerramento ao recastar.
- **Portal:** orientação de frente/verso, destino planar, restrição por autoridade planar e chamada de criatura pelo nome, sem aceitar título, descrição ou apelido.
- **Aprisionamento:** lista de classes Bruxo/Mago; componente especial de 500 PO por Dado de Vida; teste de Sabedoria, imunidade após sucesso contra o mesmo conjurador, cinco modalidades, condição de libertação razoável e provável, baseada em ações ou qualidades observáveis e limite de Dissipar Magia no 9º círculo.
- **Cura Completa em Massa:** escola corrigida para Evocação; até 700 PV, cura doenças e remove Cego/Surdo, sem efeito em Mortos-vivos e Constructos.
- **Chuva de Meteoros:** quatro esferas de 12 m, dano separado de fogo e contundente e regra de não acumular dano em sobreposição.
- **Palavra de Poder: Matar:** morte instantânea no limite de 100 PV; acima disso, nenhum efeito.
- **Muralha Prismática:** sete camadas, salvaguardas e danos de cada cor, requisitos de destruição em ordem, iluminação, cegueira de aproximação, interação com Campo Antimagia e Dissipar Magia.
- **Alterar Forma:** diadema de jade colocado na cabeça antes da conjuração; forma de exemplar comum com ND máximo igual ao nível, restrição de tipo, substituição de estatísticas, proficiências, PV da forma e equipamento.
- **Tempestade da Vingança:** sequência por rodada, área da nuvem, chuva ácida, seis raios, granizo, frio, obscurecimento e efeitos do vento.
- **Parar o Tempo:** turnos consecutivos e condições exatas de término, incluindo o limite de 305 m.
- **Polimorfia Verdadeira:** opções criatura/criatura, objeto/criatura e criatura/objeto, salvaguarda, limites de ND/tamanho, PV, equipamento e permanência após Concentração integral.
- **Ressurreição Verdadeira:** água benta e diamantes consumidos, limite de 200 anos, alma livre/disposta, cura de doenças/venenos/maldições e criação de novo corpo.
- **Encarnação Fantasmagórica:** teste de Sabedoria inicial, condição Amedrontado e repetição no **fim** de cada turno; os 4d10 psíquicos ocorrem apenas quando o teste repetido falha.
- **Desejo:** origem 2014 explicitada, sem importar as opções adicionais próprias da ficha 2024.

### Suplementos 2014 — cotejo por livro

| Livro | Magia | Conferência individual |
|---|---|---|
| *Xanathar's Guide to Everything* (2017), p. 160 | Invulnerabilidade | Mago; adamantina de 500 PO consumida; Imunidade a todo dano; Concentração até 10 minutos. |
| *Xanathar's Guide to Everything* (2017), p. 160 | Metamorfose em Massa | Até dez alvos, CD de Sabedoria, restrição de metamorfos, Besta escolhida, limite de ND/nível, PV preservados, PV temporários exclusivos e equipamento fundido. |
| *Xanathar's Guide to Everything* (2017), p. 163 | Grito Psíquico | Até dez alvos, imunidade de Inteligência 2 ou inferior, 14d6 psíquico, Atordoado, salvaguarda repetida e explosão da cabeça se o dano matar um alvo que a possua. |
| *Tasha's Cauldron of Everything* (2020), p. 106 | Lâmina do Desastre | Fenda planar, dois ataques por ativação, crítico 18–20, 4d12/12d12 força, movimento de 9 m como Ação Bônus e passagem inofensiva por barreiras. |
| *Explorer's Guide to Wildemount* (2020), p. 189 | Vazio Voraz | Esfera de 6 m, terreno difícil até 30 m, atração de objetos/criaturas, 5d10 força, Contido, pairar e aniquilação a 0 PV. |
| *Explorer's Guide to Wildemount* (2020), p. 189–190 | Devastação Temporal | Ampulheta de 5.000 PO consumida, salvaguarda de Constituição, 10d12 necrótico e envelhecimento até 30 dias de vida restante, com as condições de encerramento específicas. |

### Separação do catálogo

A deduplicação agora usa três escopos: `5e-` para a edição 2014, `55-` para a edição 2024 e o texto da origem para cada registro `supp-`. Aliases dentro da mesma edição continuam podendo ser consolidados; uma magia homônima de outro livro ou outra edição deixa de ser eliminada como duplicata. Os pares de variantes explicitamente independentes continuam protegidos pelo conjunto `independentSpellVariantIds`.

**Estado desta rodada:** regras incorporadas à branch de trabalho; CI Android ainda pendente. O restante do inventário suplementar e das variantes históricas continua aberto.

Fontes de cotejo: [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); *Xanathar's Guide to Everything*, pp. 160 e 163; *Tasha's Cauldron of Everything*, p. 106; *Explorer's Guide to Wildemount*, pp. 189–190.


## Suplementos 5.5e de 9º círculo — revisão individual e separação por livro

As fichas abaixo são de suplementos 5.5e lançados depois do PHB 2024; não são variantes 2014. Mantêm IDs e origens próprias, inclusive quando repetem uma magia de um livro anterior.

### *Arcana Unleashed* (2026) — cinco entradas

| Magia | Regras cotejadas |
|---|---|
| **Detonar** | Feiticeiro/Bruxo/Mago; semente explosiva dentro do alvo; 10d10 fogo com teste de Constituição; emanação de 18 m depois, com teste de Destreza e Desvantagem se o alvo cair a 0 PV pela primeira parte; dano aos objetos não mágicos e ignição dos inflamáveis. |
| **Visão do Passado** | Mago; conjuração de 10 minutos; ampulheta de 500 PO consumida; Concentração até 1 hora; visões dos últimos dez anos a aproximadamente um dia por segundo, com controle de velocidade, pausa, retrocesso e avanço. |
| **Invulnerabilidade** | Mago; fragmento de adamantina de 500 PO consumido; Concentração até 10 minutos; Imunidade a todo dano. Mantida como registro independente da edição de *Xanathar's Guide to Everything* (2017). |
| **Visão das Eras Passageiras** | Bardo/Feiticeiro/Bruxo/Mago; teste de Inteligência; 10d12 psíquico e Paralisado em falha; testes repetidos no fim de cada turno, Exaustão em falha e libertação por aliado adjacente usando ação. |
| **Lamento da Banshee** | Feiticeiro/Bruxo/Mago; até dez alvos audíveis; morte automática com 50 PV ou menos; acima desse limite, 12d10 psíquico e Surdo por 1 hora em falha de Constituição; metade do dano sem Surdez em sucesso. |

### *Forgotten Realms: Heroes of Faerûn* (2025) — uma entrada

**Lâmina do Desastre:** registro separado da ficha TCE 2020. A versão FRHOF usa 10d6 de dano de força por acerto, dois ataques mágicos corpo a corpo por ativação, crítico com 18–20 e deslocamento da fenda de até 18 m como Ação Bônus nos turnos seguintes. A ficha TCE permanece com sua própria origem e expressão de dano (4d12 por acerto).

### Controle de edição e origem

*Arcana Unleashed* é catalogado como 5.5e; *Forgotten Realms: Heroes of Faerûn* também pertence à linha de suplementos 2024/5.5e. Nenhuma dessas seis entradas é contabilizada no inventário de 2014. A deduplicação por origem impede que *Invulnerabilidade* AU seja absorvida por XGE e que *Lâmina do Desastre* FRHOF seja absorvida por TCE.

Fontes de cotejo: [D&D Beyond — Arcana Unleashed](https://www.dndbeyond.com/sources/dnd/au); [D&D Beyond — artigo com os feitiços de alto círculo de Arcana Unleashed](https://www.dndbeyond.com/posts/2217-master-the-weave-12-new-high-level-spells-from); [D&D Beyond — Forgotten Realms: Heroes of Faerûn](https://www.dndbeyond.com/sources/dnd/frhof).


## Suplementos 5.5e — 7º e 8º círculos, cotejo individual por origem (11 de dezembro de 2026)

### *Arcana Unleashed* (2026), 7º círculo

| Magia | Conferência individual |
|---|---|
| **Aura de Evasão** | Emanação de 9 m, Vantagem em salvaguardas de Destreza, dano reduzido em sucesso/fracasso em efeitos que permitem metade, Incapacitado não recebe benefícios. |
| **Percepção Fraturada** | Uma criatura, salvaguarda de Inteligência, 12d10 psíquico, Desvantagem em testes de D20, Concentração, repetição no fim de cada turno com Desvantagem. |
| **Palavra de Poder: Dor** | 6d8 de força; alvos com até 100 PV ficam Enfeitiçados, deslocamento máximo 3 m, Desvantagem em testes de D20 (exceto Constituição), risco de desperdiçar magia/ação sem gastar espaço e salvaguardas repetidas. Registro AU separado da versão XGE. |
| **Recompor o Destino** | Reação quando criatura visível falha em teste de D20; rolagem repetida com Vantagem, obrigatória; sucesso concede 6d10 PV temporários. |
| **Fixar** | Salvaguarda de Carisma; Enfeitiçado e Incapacitado; deslocamento forçado em sua direção sem evitar Ataques de Oportunidade; 4d8 psíquico ao terminar adjacente; teste repetido antes de entrar em terreno perigoso e escolha de novo alvo com ação Mágica. |

### *Arcana Unleashed* (2026), 8º círculo

| Magia | Conferência individual |
|---|---|
| **Espelhos Fascinantes** | Até três alvos, Inteligência, 7d6 psíquico, Atordoado e deslocamento reduzido à metade em falha; metade do dano em sucesso; teste repetido no fim do turno. |
| **Dragão Ilusório** | Dragão tangível Enorme, imune a dano/condições, salvaguardas automáticas e ataques erram; Medo e largar itens; sopro de 18 m, 6d6 em tipo escolhido, salvaguarda de Inteligência; ação Estudar para discernir. Mantido em registro independente do Dragão Ilusório XGE 2014, cujo sopro usa 7d6. |
| **Corpo de Ferro** | Alvo voluntário, pó de diamante de 250 PO consumido, Concentração até 1 hora; Exaustão não aumenta, Resistência a concussão/perfurante/cortante/fogo e Imunidade a veneno/Petrificado/Envenenado/Paralisado. |
| **Anel Relampejante** | Ação Bônus, Emanação de 3 m, gatilhos ao entrar/ser atravessada/terminar turno; 3d6 elétrico + 3d6 trovejante, Surdo, salvaguarda de Constituição; ação Mágica emite Linha de 18 m por 1,5 m com 6d6 elétrico e salvaguarda de Destreza. |
| **Momento de Presciência** | Reação quando falha em teste de D20 ou é atingido por ataque; troca o resultado do dado para 20 ou o ataque para 1, aplicando modificadores separadamente. |

### *Forgotten Realms: Heroes of Faerûn* (2025)

- **Sinostodweômero de Simbul (7º):** toque, 1 hora; cada magia conjurada pelo alvo usando espaço permite gastar Dados de Vida até o círculo do espaço e recuperar o total rolado + modificador de conjuração do conjurador desta magia.
- **Estrela Sagrada de Mystra (8º):** mote luminoso, ataque mágico à distância de 4d10 + modificador, dano de força/radiante; Cobertura de Três Quartos; pode refletir magia de 7º círculo ou inferior que tenha apenas você como alvo e não crie área, usando sua reação.

### *D&D Beyond Drops* (junho de 2026)

- **Estrela do Vazio (7º):** ataque mágico à distância, 6d12 necrótico em acerto; hit ou miss, 3d12 necrótico ao fim do próximo turno do alvo e cura ao conjurador pelo dano retardado; ambos aumentam 1d12 por círculo acima do 7º.

### Separação e cobertura pendente

Os treze registros são mantidos por origem: AU 2026, FRHOF 2025 e D&D Beyond Drops junho de 2026. Eles não entram na contagem 2014. A lista antiga de XGE/TCE/EGW e as versões 2014 de magias de mesmo nome continuam intactas. Restam cotejos de outros suplementos e variantes, e a CI do head ampliado ainda precisa validar extração, build, assinatura e empacotamento.

Fontes de cotejo: D&D Beyond, *Arcana Unleashed* e artigo oficial de magias de alto círculo; *Forgotten Realms: Heroes of Faerûn*; *D&D Beyond Drops* de junho de 2026. Para os blocos de regras individuais, consultar as páginas de referência listadas no diff e as transcrições resumidas das mecânicas.


## Reimpressão separada — *Elemental Evil Player's Companion* e *Xanathar's Guide to Everything*

**Definhamento Horrendo de Abi-Dalzim** aparece em *Elemental Evil Player's Companion* (EEPC, 2015) e foi reimpresso em *Xanathar's Guide to Everything* (XGE, 2017). A biblioteca agora mantém duas fichas independentes: `supp-eepc-abidalzimshorridwilting` e `supp-xge-abidalzimshorridwilting`. Ambas preservam o texto mecânico (cubo de 9 m, salvaguarda de Constituição, 12d8 necrótico, imunidade de Constructos/Mortos-vivos e Desvantagem para plantas/elementais da água), mas exibem o livro correto. A chave de deduplicação usa a origem, portanto não funde as reimpressões.

### XGE — magias de 8º círculo cotejadas

- **Definhamento Horrendo de Abi-Dalzim:** 1 ação, 45 m, V/S/M (pedaço de esponja), cubo de 9 m; Con, 12d8 necrótico, metade em sucesso. Construtos e mortos-vivos não são afetados; plantas e elementais da água rolam com Desvantagem; plantas não mágicas comuns definham e morrem.
- **Dragão Ilusório:** Mago; 1 ação, 36 m, S, Concentração até 1 minuto. Dragão sombrio Enorme, medo em salvaguarda de Sabedoria, movimento de 18 m como Ação Bônus, sopro em cone de 18 m (7d6 do tipo escolhido, salvaguarda de Inteligência), resistência completa à interação física, investigação para discernir a ilusão.
- **Escuridão Enlouquecedora:** Bruxo/Mago; 1 ação, 45 m, V/M (gota de piche misturada com gota de mercúrio), Concentração até 10 minutos; esfera de escuridão de 18 m de raio que contorna esquinas, não atravessada por Visão no Escuro nem iluminada por luz não mágica ou magias até 8º; criaturas que começam o turno na área fazem teste de Sabedoria, 8d8 psíquico ou metade.
- **Fortaleza Imponente:** Mago; 1 minuto, 1,6 km; V/S/M (diamante de 500 PO consumido), duração instantânea com estrutura de 7 dias; fortaleza de pedra em área quadrada de 36,6 m, quatro torres, muralhas, até quatro portas, torre de menagem de três andares, servos invisíveis, mobiliário/alimentos que viram pó ao sair; CA 15 e 30 PV por 2,5 cm para seções de pedra; permanência após conjurar no mesmo local semanalmente por um ano.

Fontes consultadas: *Xanathar's Guide to Everything*, pp. 157 e 160–162; *Elemental Evil Player's Companion*, p. 15; D&D Beyond, fichas legadas de Abi-Dalzim, Dragão Ilusório e Escuridão Enlouquecedora.


## D&D Beyond Drops — 14 fichas com revisão individual por publicação (2026)

A varredura do catálogo encontrou 14 magias de Drops sem override individual. Todas receberam ficha própria em `withReviewed2025And2026SupplementMechanics`, mantendo a data da publicação e o conteúdo disponível em cada fonte.

| Publicação | Magias cotejadas |
|---|---|
| Maio de 2026 | Buzzing Bee, Insidious Rhythm, Leomund's Lamentable Belaborment e Sticks to Snakes |
| Junho de 2026 | Searing Orb e Tortoise Shell |
| Setembro de 2026 | Feign Interest, Quick Clothier, Conjure Tools e Pinky Swear |
| Dezembro de 2026 | Bolster from Death, Chilling Fog e Conjure Vermin |
| Maio + errata de agosto de 2026 | Astral Flood |

### Pontos específicos registrados

- **Buzzing Bee:** abelha espectral a até 0,9 m do alvo; Desvantagem em Percepção, Furtividade e salvaguardas de Constituição para manter Concentração; impede benefício da condição Invisível.
- **Insidious Rhythm:** salvaguarda de Sabedoria, Desvantagem em testes de Inteligência e salvaguardas de Constituição para manter Concentração, com repetição ao final de cada turno e alvo adicional por espaço acima do 1º.
- **Leomund's Lamentable Belaborment:** esfera de 3 m de raio; salvaguarda de Inteligência; Enfeitiçado, deslocamento 0, Cego/Surdo em relação a outras criaturas e discussão compulsiva; criaturas sem idioma compartilhado ou Inteligência abaixo de 3 passam automaticamente.
- **Sticks to Snakes:** até quatro objetos, salvaguarda opcional de Carisma para quem segura o objeto, cobras aliadas, comando por Ação Bônus e retorno ao objeto quando chegam a 0 PV.
- **Searing Orb:** ataque mágico à distância, 3d4 radiante em acerto, explosão mesmo em erro e teste de Constituição para Cego; dano aumenta 1d4 por espaço acima do 2º.
- **Tortoise Shell:** +3 CA enquanto o alvo permanece no lugar; após mover-se por deslocamento, ação, Ação Bônus ou Reação, bônus cai para +1 até o início do próximo turno. Ficha ajustada à errata de agosto.
- **Astral Flood:** cone de 9 m, escolha entre frio e radiante, 4d10 (e +1d10 por espaço); efeito secundário só em falha na salvaguarda de Destreza. O efeito Cego não ganha restrição extra de distância. Bruxo permanece na lista de classes após errata.
- **Bolster from Death:** cadáver recente (até 1 minuto), 15 PV temporários, +4,5 m deslocamento, Vantagem em salvaguardas de Força/Destreza/Constituição e +2d6 necrótico uma vez por rodada; a magia termina quando perde os PV temporários.
- **Chilling Fog:** Emanação de 6 m que acompanha o conjurador; criaturas escolhidas enxergam normalmente, demais veem a área como fortemente obscurecida; todas recebem Resistência a fogo; +3 m por espaço acima do 3º.
- **Conjure Vermin:** enxame Grande, Meia Cobertura a até 1,5 m, movimento até 4,5 m, salvaguarda de Destreza, 3d10 perfurante e Envenenado em falha, uma vez por turno por criatura; +1d10 por espaço acima do 4º.
- **Feign Interest, Quick Clothier, Conjure Tools e Pinky Swear:** limites de uso, duração, itens afetados e gatilhos foram transcritos individualmente, sem herdar texto de outra magia de nome semelhante.

### Pendência de origem EEPC/XGE

Além da correção de Abi-Dalzim, a auditoria identificou 32 casos em que fichas com ID `supp-xge-` ainda recebem a origem EEPC na função de enriquecimento. Eles não serão corrigidos em lote por suposição: cada reimpressão precisa ser cotejada com os dois livros, e só então receber IDs separados quando os registros realmente existirem em ambas as fontes.

Fontes de cotejo: páginas oficiais D&D Beyond Drops publicadas em maio, junho, setembro e dezembro de 2026; atualização oficial de agosto de 2026 para Astral Flood e Tortoise Shell.


### Errata e componentes materiais conferidos

- **Searing Orb:** material correto é limalhas metálicas e uma pitada de fósforo, não enxofre.
- **Bolster from Death:** componente material de duas peças de prata, consumidas.
- **Conjure Vermin:** gatilho de salvaguarda é quando uma criatura que você vê entra no espaço do enxame ou começa seu turno a até 1,5 m; cada criatura só é afetada uma vez por turno.


## Separação estrutural das 43 reimpressões EEPC/XGE

*Elemental Evil Player's Companion* publicou 43 magias elementais que foram posteriormente reimpressas em *Xanathar's Guide to Everything*. A biblioteca agora gera uma ficha por publicação para cada magia: `supp-eepc-<slug>` e `supp-xge-<slug>`. Os IDs XGE permanecem associados a *Xanathar's Guide to Everything (XGE)*; os registros paralelos usam *Elemental Evil Player's Companion (EEPC)*. Abi-Dalzim mantém a declaração EEPC explícita já existente, em vez de criar uma terceira ficha.

**Limite importante:** a geração dos pares resolve a separação bibliográfica e impede que uma origem sobrescreva a outra; ela não declara que os textos das duas publicações são mecanicamente idênticos. A comparação individual dos 43 pares, incluindo diferenças de errata, componentes, classe e texto de regra, continua aberta e deve ocorrer por lotes.

Fontes: [Elemental Evil Player's Companion — capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf#page=12); [D&D Beyond — Xanathar's Guide to Everything, capítulo 3: Spells](https://www.dndbeyond.com/sources/dnd/xgte); [referência cruzada das 43 magias EEPC reimpressas em XGE](https://rpg.stackexchange.com/questions/137791/which-spells-are-hidden-in-adventures-and-other-sources/137794).


## Cotejo individual EEPC/XGE — lote 1 (5 de 43)

**Escopo:** cinco primeiras entradas alfabéticas do conjunto de reimpressões. A comparação distingue a primeira impressão EEPC (2015), a versão publicada em XGE (2017) e a atualização/errata posterior do EEPC (novembro de 2017). Não se fundem IDs nem livros.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-abidalzimshorridwilting` | `supp-xge-abidalzimshorridwilting` | **Diferença confirmada entre a primeira impressão EEPC e XGE:** 10d8 necrótico no PDF EEPC de 2015; 12d8 na versão XGE. O EEPC foi posteriormente atualizado para incorporar as revisões publicadas em XGE; a ficha EEPC da biblioteca deve representar a versão corrigida do próprio EEPC, mantendo a diferença histórica documentada. |
| `supp-eepc-absorbelements` | `supp-xge-absorbelements` | **Sem diferença mecânica identificada no cotejo textual disponível:** reação ao receber dano ácido, frio, fogo, elétrico ou trovejante; Resistência até o início do próximo turno; primeiro acerto corpo a corpo no turno seguinte causa 1d6 adicional; +1d6 por círculo acima do 1º. |
| `supp-eepc-aganazzarsscorcher` | `supp-xge-aganazzarsscorcher` | **Sem diferença mecânica identificada:** linha de 9 m × 1,5 m, teste de Destreza, 3d8 fogo e +1d8 por círculo acima do 2º. Componente material: escama de dragão vermelho. |
| `supp-eepc-beastbond` | `supp-xge-beastbond` | **Sem diferença mecânica identificada:** vínculo com besta amigável ou enfeitiçada; falha se Inteligência 4 ou superior; vínculo ativo com linha de visão; comunicação telepática simples e Vantagem da besta contra criaturas a até 1,5 m do conjurador que ele possa ver. |
| `supp-eepc-bonesoftheearth` | `supp-xge-bonesoftheearth` | **Sem diferença mecânica identificada:** até seis pilares, 1,5 m de diâmetro e até 9 m de altura; CA 5 e 30 PV; escombros em raio de 3 m; teste de Destreza para ser erguido; 6d6 contundente e Contido se o pilar for bloqueado; escape por teste de Força ou Destreza; +2 pilares por círculo acima do 6º. |

### Correções de registro e cautelas deste lote

- Os dez registros correspondentes (cinco IDs EEPC e cinco IDs XGE) permanecem separados por livro; nenhum ID foi renomeado ou eliminado.
- A diferença de Abi-Dalzim não deve ser apagada: a ficha EEPC atualizada e a primeira impressão de 2015 são estados editoriais distintos. A ficha do catálogo EEPC deve refletir a atualização oficial de 2017, enquanto o histórico registra o valor original de 10d8.
- Para os outros quatro pares, “sem diferença mecânica identificada” não significa identidade tipográfica absoluta. A comparação de listas de classe, grafia, pontuação e erratas permanece vinculada à revisão de cada par.
- A evidência consultada confirma que XGE refinou magias originalmente publicadas no EEPC e que o EEPC recebeu atualização para refletir essas mudanças. A cópia de 2015 não deve ser tratada como a versão corrigida de 2017.

**Progresso do cotejo individual:** 5/43 pares examinados neste lote; 38 pares restantes. Este lote não conclui a auditoria geral dos suplementos.

Fontes do lote: [EEPC, primeira impressão, capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf#page=15); [EEPC, PDF oficial hospedado pela Wizards](https://media.wizards.com/2016/downloads/DND/EE-Players-Companion.pdf); [XGE, texto das magias reimpressas](https://dungeon.pisaucer.com/books/expansion/Xanathars%20Guide%20To%20Everything.pdf#page=151); [referência à atualização de novembro de 2017 do EEPC](https://www.dndbeyond.com/forums/dungeons-dragons-discussion/d-d-organized-play/20201-interaction-between-elemental-evil-spells).


## Cotejo individual EEPC/XGE — lote 2 (10 de 43)

**Escopo:** os cinco pares seguintes em ordem alfabética. Foram comparadas a primeira impressão de *Elemental Evil Player's Companion* (EEPC, março de 2015), a versão de *Xanathar's Guide to Everything* (XGE, 2017) e a cópia de EEPC identificada como atualizada em novembro de 2017. A cópia atualizada consultada é um espelho de terceiros; por isso, os resultados que dependem dela ficam identificados como cotejo dessa edição atualizada, não como consulta direta ao arquivo original da Wizards.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-catapult` | `supp-xge-catapult` | **Diferença de primeira impressão corrigida na atualização do EEPC:** o EEPC de 2015 traz alcance de 150 pés; XGE e o EEPC atualizado em novembro de 2017 trazem 60 pés. A trajetória máxima continua em 90 pés, o objeto pesa de 1 a 5 libras e o impacto causa 3d8 contundente ao objeto e ao que ele atinge. O registro ativo permanece com alcance de 18 m, correspondente a 60 pés; o aumento de peso e dano por círculo superior é preservado. |
| `supp-eepc-createbonfire` | `supp-xge-createbonfire` | **Diferença de primeira impressão corrigida na atualização do EEPC:** o texto de 2015 não inclui a regra de que a fogueira incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados. XGE inclui essa regra e o EEPC atualizado em novembro de 2017 também a apresenta. A ficha ativa mantém a ignição de objetos inflamáveis, além dos testes de Destreza e da progressão do dano nos níveis de personagem 5, 11 e 17. |
| `supp-eepc-controlflames` | `supp-xge-controlflames` | **Sem diferença mecânica identificada:** chama não mágica que caiba em cubo de 5 pés; opções de ampliar, apagar, alterar a área de luz ou a cor, e criar formas animadas; alterações de luz e formas duram 1 hora; até três efeitos não instantâneos podem permanecer ativos. A redação do limite de três efeitos foi normalizada no texto atualizado, sem alteração de regra. |
| `supp-eepc-controlwinds` | `supp-xge-controlwinds` | **Diferença de redação mecânica na primeira impressão, corrigida no EEPC atualizado:** em Rajadas, o EEPC de 2015 aplica Desvantagem a ataques à distância que atravessem o vento ou sejam feitos contra alvos dentro do cubo. XGE usa a formulação “entrem no cubo, saiam dele ou passem através dele”; o EEPC atualizado em novembro de 2017 adota essa mesma formulação. A regra de Corrente Descendente permanece separada: ataques que atravessem o cubo ou sejam feitos contra alvos dentro dele têm Desvantagem, e criaturas voadoras podem cair após falha na salvaguarda de Força. Corrente Ascendente reduz pela metade o dano de quedas no cubo e aumenta saltos verticais em 10 pés. |
| `supp-eepc-dustdevil` | `supp-xge-dustdevil` | **Diferença terminológica corrigida na atualização do EEPC:** a primeira impressão EEPC usa “small gravel”; XGE e o EEPC atualizado usam “light gravel”. Não muda dano, empurrão, movimento do redemoinho nem área da nuvem. O texto português ativo foi ajustado para “cascalho leve”, sem alterar a mecânica. |

### Correções e estado dos registros

- Os cinco pares mantêm dez IDs independentes. A rotina de separação preserva `supp-eepc-*` como EEPC e `supp-xge-*` como XGE; nenhum registro foi fundido ou removido.
- A ficha ativa de Catapulta já usa alcance de 18 m (60 pés), refletindo XGE/EEPC atualizado, não o valor de 150 pés da primeira impressão de 2015.
- Criar Fogueira já inclui a ignição de objetos inflamáveis na versão ativa.
- Controlar Ventos teve a descrição de Rajadas e Corrente Descendente separada com a redação correta de cada efeito.
- Demônio da Poeira foi ajustado para “cascalho leve”, conforme XGE e EEPC atualizado.
- As classes e os componentes não apresentaram divergências adicionais que justificassem alterar os registros neste lote. As listas de classe foram cotejadas com as listas do EEPC e mantidas separadas da nota de disponibilidade posterior de Artífice.

**Progresso do cotejo individual:** 10/43 pares examinados; 33 pares restantes. A auditoria geral dos suplementos continua aberta.

Fontes do lote: [EEPC, primeira impressão de 2015, capítulo de magias](https://orc-news.ru/PDF/Elemental_Evil_Players_Companion.pdf); [EEPC, exemplar identificado como atualizado em novembro de 2017 (espelho)](https://anyflip.com/oqhx/sjea/basic); [XGE, capítulo de magias, páginas do texto consultado](https://anyflip.com/khwsh/xvok/basic/151-195); [Catapult — D&D Beyond](https://www.dndbeyond.com/spells/2372-catapult); [Create Bonfire — D&D Beyond](https://www.dndbeyond.com/spells/2373-create-bonfire); [Control Flames — D&D Beyond](https://www.dndbeyond.com/spells/2374-control-flames); [Control Winds — D&D Beyond](https://www.dndbeyond.com/spells/2375-control-winds); [Dust Devil — D&D Beyond](https://www.dndbeyond.com/spells/2376-dust-devil).


## Cotejo individual EEPC/XGE — lote 3 (15 de 43)

**Escopo:** os cinco pares seguintes em ordem alfabética. Foram cotejados o EEPC de primeira impressão (2015), o texto de XGE (2017) e a errata oficial de *Princes of the Apocalypse* v1.5 (2017), que corrige o texto das magias do apêndice de EEPC e identifica quais ajustes entraram em impressão posterior ou ficaram marcados para impressão futura.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-earthbind` | `supp-xge-earthbind` | **Correção de errata incorporada em XGE:** a primeira impressão EEPC termina com “desce a 60 pés por rodada”; a errata oficial altera para “desce com segurança a 60 pés por rodada” (marcada para impressão futura). XGE usa “safely descends”. Sem outra diferença mecânica identificada. |
| `supp-eepc-earthtremor` | `supp-xge-earthtremor` | **Correção de errata incorporada em XGE:** EEPC de primeira impressão usa alcance “Pessoal (raio de 10 pés)” e não informa tempo para limpar o terreno. A errata altera o alcance para 10 pés e acrescenta que cada trecho de 5 pés de diâmetro exige pelo menos 1 minuto para ser limpo (impressão futura). XGE apresenta alcance de 10 pés e a mesma regra de limpeza. A ficha também foi corrigida: o teste bem-sucedido não causa dano; os 1d6 e a condição Caído ocorrem apenas em falha. |
| `supp-eepc-elementalbane` | `supp-xge-elementalbane` | **Sem diferença mecânica identificada:** escolha de ácido, frio, fogo, elétrico ou trovejante; salvaguarda de Constituição; +2d6 do tipo escolhido na primeira vez em cada turno que o alvo recebe esse dano; o alvo perde a Resistência correspondente. Em espaços de 5º círculo ou superior, cada nível acima do 4º permite escolher mais um alvo, mantendo-os a até 30 pés uns dos outros. |
| `supp-eepc-eruptingearth` | `supp-xge-eruptingearth` | **Erro de escalonamento corrigido por errata:** a primeira impressão EEPC diz, incorretamente, que espaços de 3º círculo ou superior aumentam o dano por nível acima do 2º. A errata oficial muda 3º para 4º e 2º para 3º (correção indicada para a 5ª impressão). XGE traz a forma corrigida: o dano aumenta com espaços de 4º círculo ou superior, em +1d12 por nível acima do 3º. O registro ativo já usa a progressão corrigida. |
| `supp-eepc-flamearrows` | `supp-xge-flamearrows` | **Sem diferença mecânica identificada:** até 12 flechas ou virotes de uma aljava recebem o efeito; cada munição causa +1d6 de fogo quando acerta e perde a magia ao acertar ou errar; a magia termina quando 12 munições são retiradas ou a duração acaba. Concentração até 1 hora. A partir de espaços de 4º círculo, afeta mais duas munições por nível acima do 3º. |

### Correções e estado dos registros

- Os dez registros continuam separados em cinco IDs EEPC e cinco IDs XGE. Nenhuma publicação foi fundida ou removida.
- Earthbind e Earth Tremor foram cotejadas com a errata oficial do suplemento de origem; XGE já apresenta as redações corrigidas.
- Earth Tremor tinha um erro na ficha: o campo de dano indicava metade do dano em sucesso, mas a magia só causa 1d6 e deixa Caído em falha. O campo e a descrição foram corrigidos. A regra de terreno difícil e o tempo de limpeza permanecem individualizados.
- Erupting Earth já utiliza no registro ativo a progressão corrigida de 4º círculo em diante; a redação incorreta da primeira impressão ficou preservada no histórico desta auditoria.
- Elemental Bane e Flame Arrows não apresentaram diferenças adicionais de regra, componente, duração ou progressão entre os textos cotejados.
- As listas de classe correspondentes foram verificadas separadamente; não foi identificada divergência de classes nestes cinco pares.

**Progresso do cotejo individual:** 15/43 pares examinados; 28 pares restantes. A auditoria dos suplementos continua aberta.

Fontes do lote: [EEPC, PDF oficial da primeira impressão de 2015](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf); [Princes of the Apocalypse Errata v1.5 (2017), apêndice B](https://media.wizards.com/2016/downloads/DND/PotA-Errata.pdf); [Earthbind — D&D Beyond](https://www.dndbeyond.com/spells/2377-earthbind); [Earth Tremor — D&D Beyond](https://www.dndbeyond.com/spells/2378-earth-tremor); [Elemental Bane — D&D Beyond](https://www.dndbeyond.com/spells/2379-elemental-bane); [Erupting Earth — D&D Beyond](https://www.dndbeyond.com/spells/2380-erupting-earth); [Flame Arrows — D&D Beyond](https://www.dndbeyond.com/spells/2381-flame-arrows); [Xanathar's Guide to Everything — Sage Advice & Errata](https://www.dndbeyond.com/sources/dnd/sae/xanathars-guide-to-everything).


## Cotejo individual EEPC/XGE — lote 4 (20 de 43)

**Escopo:** cinco pares consecutivos, cotejados entre o texto do *Elemental Evil Player's Companion* (EEPC, impressão de 2015) e a versão publicada em *Xanathar's Guide to Everything* (XGE, 2017). Os registros permanecem separados por ID e fonte; a comparação não presume que uma reimpressão seja idêntica à versão original.

| ID EEPC | ID XGE | Resultado do cotejo |
|---|---|---|
| `supp-eepc-frostbite` | `supp-xge-frostbite` | **Sem diferença mecânica identificada:** teste de Constituição; 1d6 de frio e Desvantagem no próximo ataque com arma do alvo antes do fim do próximo turno em falha; progressão para 2d6, 3d6 e 4d6 nos níveis de personagem 5, 11 e 17. |
| `supp-eepc-gust` | `supp-xge-gust` | **Sem diferença mecânica identificada:** escolha entre empurrar uma criatura Média ou menor até 1,5 m após falha em teste de Força; mover um objeto não segurado nem carregado de até 2,3 kg por até 3 m sem força para causar dano; ou criar um efeito sensorial inofensivo com o ar. |
| `supp-eepc-iceknife` | `supp-xge-iceknife` | **Redação ajustada, valores mecânicos preservados:** ataque mágico à distância, 1d10 perfurante no acerto e explosão que causa 2d6 de frio com teste de Destreza, metade em sucesso; +1d6 de frio por nível do espaço acima do 1º. EEPC descreve a área como criaturas a até 1,5 m do ponto da explosão; XGE usa “o alvo e cada criatura a até 1,5 m dele”. A redação da área e do componente material foi mantida por publicação: EEPC usa “gota de água ou pedaço de gelo” e localiza o raio no ponto da explosão; XGE acrescenta “um” antes de “pedaço de gelo” e usa “o alvo” na redação da área. |
| `supp-eepc-immolation` | `supp-xge-immolation` | **Diferença mecânica confirmada:** EEPC usa 7d6 de dano inicial e 3d6 no fim dos turnos em que o alvo falhar; XGE eleva esses valores para 8d6 e 4d6. Também muda a formulação do gatilho de transformação em cinzas: EEPC diz que o dano reduzir o alvo a 0 PV; XGE diz que o dano matar o alvo. As duas fichas mantêm o teste de Destreza inicial, a metade do dano em sucesso, a repetição do teste ao fim dos turnos enquanto queima e a concentração de até 1 minuto. |
| `supp-eepc-investitureofflame` | `supp-xge-investitureofflame` | **Sem diferença mecânica identificada:** imunidade a fogo, Resistência a frio, 1d10 de fogo para criatura que entre a até 1,5 m pela primeira vez no turno ou termine o turno ali; ação para criar linha de fogo de 4,5 m por 1,5 m, com 4d8 de fogo e teste de Destreza para metade. Concentração até 10 minutos. |

### Classes e integridade das fichas

- **Mordida Gélida:** Druida, Feiticeiro, Bruxo e Mago.
- **Rajada:** Druida, Feiticeiro e Mago.
- **Faca de Gelo:** Druida, Feiticeiro e Mago.
- **Imolação:** Feiticeiro e Mago.
- **Investidura das Chamas:** Druida, Feiticeiro, Bruxo e Mago.

As listas de classes do catálogo foram conferidas com as listas de magias de EEPC e com os registros atuais do XGE. Não foram acrescentadas classes de suplementos posteriores às listas originais destas publicações.

### Correções aplicadas

- Os cinco registros `supp-xge-` agora identificam XGE como fonte, e as cópias `supp-eepc-` identificam EEPC.
- Imolação recebeu regras específicas por publicação: 7d6/3d6 em EEPC e 8d6/4d6 em XGE. O gatilho de cinzas também foi diferenciado conforme cada texto.
- Faca de Gelo preserva a redação da área da explosão em cada edição: o ponto da explosão em EEPC e o alvo na formulação XGE.
- Os outros três pares mantêm mecânica equivalente, mas seguem com IDs e fontes independentes.
- A lista de 43 reimpressões permanece aberta; este lote conclui somente os pares 16 a 20.

**Progresso do cotejo individual:** 20/43 pares examinados; 23 pares restantes. A auditoria dos suplementos continua aberta.

Fontes do lote: [EEPC — PDF oficial de 2015](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf); [lista de reimpressões EEPC/XGE e observação de limitação de fonte única no D&D Beyond](https://www.dndbeyond.com/forums/d-d-beyond-general/bugs-support/20755-spells-from-eepg-reprinted-in-xgte-have-wrong-page); [comparação das alterações de XGE, incluindo Imolação e Faca de Gelo](https://www.dndbeyond.com/forums/d-d-beyond-general/general-discussion/9090-ee-spells-that-are-updated-in-xanathars); [Mordida Gélida — D&D Beyond](https://www.dndbeyond.com/spells/2382-frostbite); [Rajada — D&D Beyond](https://www.dndbeyond.com/spells/2383-gust); [Faca de Gelo — D&D Beyond](https://www.dndbeyond.com/spells/2384-ice-knife); [Imolação — D&D Beyond](https://www.dndbeyond.com/spells/2385-immolation); [Investidura das Chamas — D&D Beyond](https://www.dndbeyond.com/spells/2386-investiture-of-flame).

## Auditoria mecânica — variantes 2014 de 8º círculo e suplementos (11 de dezembro de 2026)
Este lote é exclusivamente D&D 5e 2014. Não altera nem reclassifica as revisões PHB 2024 integradas pela PR #34.

### Variantes do PHB 2014 rechecadas e corrigidas

- **Antipatia/Simpatia (5e-antipatia-simpatia):** completados os limites do alvo (criatura/objeto Enorme ou menor ou cubo de até 200 pés), a seleção de tipo de criatura inteligente, os gatilhos a 60 pés/linha de visão, os movimentos compulsórios distintos, os testes para encerrar, a repetição a cada 24 horas e a imunidade de 1 minuto após sucesso.
- **Clone (5e-clone):** completado o componente de carne do alvo (1 polegada cúbica, aproximadamente 16,4 cm³), além do diamante e recipiente vedável. Esclarecidos o amadurecimento após 120 dias, a opção de clone mais jovem, a exigência de recipiente intacto, a transferência de alma livre e disposta e a impossibilidade de reviver os restos do corpo original depois da transferência.
- **Controlar o Clima (5e-controlar-clima):** corrigido o componente material para incluir incenso em combustão e fragmentos de terra e madeira misturados em água. Completados raio de 5 milhas, exigência de estar ao ar livre e manter caminho desimpedido até o céu, mudança de um estágio por vez, direção do vento e as tabelas de precipitação, temperatura e vento.

Fonte de regras das três variantes: [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells).

### Suplementos 2014 de 8º círculo rechecados individualmente

| Magia | Fonte mantida no catálogo | Pontos rechecados |
|---|---|---|
| Definhamento Horrendo de Abi-Dalzim | Elemental Evil Player's Companion (EEPC) | Fonte bibliográfica corrigida no resultado final, componente de esponja, cubo de 30 pés, 12d8 necrótico, salvaguarda de Constituição e exceções para construtos, mortos-vivos, plantas e elementais da água. |
| Dragão Ilusório | Xanathar's Guide to Everything (XGE) | Mago; componente S; dragão Enorme, medo inicial, movimento por Ação Bônus, sopro em cone de 60 pés e regras para identificar a ilusão. |
| Escuridão Enlouquecedora | Xanathar's Guide to Everything (XGE) | Bruxo e Mago; componente material detalhado (gota de piche misturada a gota de mercúrio), esfera de 60 pés de raio, escuridão que não pode ser iluminada por magias até 8º círculo e 8d8 psíquico com teste de Sabedoria a cada início de turno na área. |
| Fortaleza Imponente | Xanathar's Guide to Everything (XGE) | Mago; diamante de 500 PO consumido, alcance de 1 milha, fortaleza de 120 pés de lado, servos invisíveis, banquete e duração de sete dias com regra de permanência anual. |
| Estrela Negra | Explorer's Guide to Wildemount (EGW) | Mago (Graviturgista; outras classes com aprovação do Mestre); ônix e sangue consumidos, esfera gravitacional, escuridão, silêncio, terreno difícil, 8d10 de força e desintegração ao reduzir a 0 PV. |
| Ruptura da Realidade | Explorer's Guide to Wildemount (EGW) | Mago (Cronurgista; outras classes com aprovação do Mestre); prisma de cristal, salvaguarda de Sabedoria, tabela d10 dos quatro efeitos, salvaguardas adicionais e duração por Concentração. |

O identificador legado de Definhamento Horrendo permanece com o prefixo histórico supp-xge por compatibilidade, mas a propriedade source da ficha final é Elemental Evil Player's Companion (EEPC), não XGE. A página de D&D Beyond confirma a fonte EEPC, página 150: [Abi-Dalzim's Horrid Wilting](https://www.dndbeyond.com/spells/2367-abi-dalzims-horrid-wilting).

### CI e limite do lote

Foram adicionadas verificações estáticas para os três registros 2014 revisados, o componente material de Escuridão Enlouquecedora, os seis IDs suplementares, a correção de fonte EEPC e as listas de acesso Dunamancy. O build Android e a execução completa do workflow precisam ser confirmados no head da PR.

Este lote não declara concluída a auditoria de todas as variantes 2014 de 8º círculo nem de todos os suplementos. A próxima etapa continua por lotes e por fonte, mantendo as versões 2014 e 2024 isoladas.


## Integração candidata v2.00 — 11 de dezembro de 2026

Os lotes de 8º círculo 2014 e 9º círculo 2014/suplementos foram reconciliados com a base atual, mantendo as distinções de edição e publicação. As 43 entradas EEPC e as 43 reimpressões XGE permanecem como registros bibliográficos independentes; o cotejo de suas regras, componentes, classes e erratas continua explicitamente pendente. A versão candidata Android é v2.00 / versionCode 101; aguardar CI completa antes de declarar release validada.


## Auditoria mecânica — lote alfabético 3 (12 de dezembro de 2026)

**Escopo:** cinco nomes em ordem alfabética após o lote 2. As fichas 2014 e 2024 foram tratadas como registros independentes; as reimpressões EEPC/XGE também permanecem separadas.

| Magia | Revisão registrada |
|---|---|
| Fundir-se à Pedra (Meld into Stone) | Adicionadas fichas separadas 2014 e 2024. A de 2014 mantém 6d6/50 de dano contundente na expulsão; a de 2024 usa 6d6/50 de dano de força. Ambas mantêm a regra de ficar Caído ao ser expelido, com movimento e percepção próprios de cada redação. |
| Flecha Ácida de Melf (Melf's Acid Arrow) | Adicionada a ficha 2014 ausente; corrigida a ficha 2024. Em ambas: ataque mágico à distância, 4d4 no acerto, 2d4 no final do próximo turno e metade do dano inicial em erro; ambos os danos aumentam em 1d4 por nível acima do 2º. Componentes de 2014 (ruibarbo + estômago de víbora) e 2024 (ruibarbo) preservados. |
| Meteoros Minúsculos de Melf | Regras de seis meteoros, ação bônus para gastar um ou dois, alcance 36 m, 2d6 de fogo e salvaguarda de Destreza por explosão, raio de 1,5 m e dois meteoros adicionais por nível acima do 3º. Os IDs EEPC e XGE permanecem independentes. |
| Consertar/Reparar (Mending) | Ambos repararam uma quebra/rasgo até 30 cm sem deixar vestígios. 2014 mantém reparo físico de item mágico ou Constructo, sem restaurar magia; 2024 mantém apenas o reparo físico de item mágico, sem restaurar magia. |
| Mensagem (Message) | Corrigidos classes e componentes: 2014 V/S/M e cobre; 2024 S/M e cobre. 2014 bloqueia com silêncio mágico, 30 cm pedra, 2,5 cm metal comum, chumbo fino ou 90 cm madeira e explicitamente contorna esquinas/aberturas. 2024 bloqueia com silêncio mágico, 30 cm de pedra, metal ou madeira, ou chumbo fino. |

### Fontes consultadas

- [D&D Beyond — Basic Rules 2014, Meld into Stone, Mending e Message](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Basic Rules 2024, Meld into Stone, Melf's Acid Arrow, Mending e Message](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Acid Arrow (legacy 2014)](https://www.dndbeyond.com/spells/1988-acid-arrow)
- [D&D Beyond — Melf's Minute Meteors](https://www.dndbeyond.com/spells/2393-melfs-minute-meteors)
- [Elemental Evil Player's Companion — PDF](https://media.wizards.com/2015/downloads/dnd/EE_PlayersCompanion.pdf)

Este lote não declara concluída a auditoria integral da biblioteca. A revisão de outras magias, variantes e suplementos continua pendente; compilação CI, assinatura e empacotamento devem ser confirmados no novo head.


# Auditoria mecânica — lote alfabético 4 (12 de dezembro de 2026)

**Escopo:** cinco magias em sequência após o lote 3, com as fichas 2014, 2024 e suplementares mantidas separadas.

| Magia | Revisão registrada |
|---|---|
| Chuva de Meteoros (*Meteor Swarm*) | Rechecadas as fichas 2014 e 2024: quatro pontos, esferas de 12 m, 20d6 de fogo + 20d6 contundente, salvaguarda de Destreza, limite de uma aplicação por criatura e dano/ignição de objetos. Preservada a regra de espalhar ao redor de esquinas apenas na redação 2014; 2024 mantém o texto próprio para objetos não mágicos. |
| Mente em Branco (*Mind Blank*) | Identificada ausência nas duas edições e adicionadas fichas independentes 2014 e 2024. 2014 mantém imunidade a magias de Adivinhação; 2024 especifica proteção contra detecção de tendência, emoções e localização, observação remota e controle mental. |
| Espinho Mental (*Mind Spike*) | Separadas as duas regras: XGE 2014 permanece como magia de 2º círculo, com Concentração e dano 3d8; a versão 2024 é truque de Evocação, sem Concentração, com alcance de 36 m e o mesmo dano inicial. |
| Farpas Mentais (*Mind Sliver*) | Revisada a versão TCE 2014 e adicionada a reimpressão PHB 2024 como registro próprio. Preservados teste de Inteligência, 1d6 psíquico, penalidade de 1d4 no próximo teste de resistência e progressão por nível do personagem. |
| Ilusão Menor (*Minor Illusion*) | Corrigidos componentes materiais, classes e regras de som/imagem. 2014 preserva a ação para dispensar; 2024 usa a ação Estudar e torna a imagem tênue para quem reconhece a ilusão. |

### Fontes consultadas
- [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells)
- [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions)
- [D&D Beyond — Mind Blank 2014](https://www.dndbeyond.com/spells/2190-mind-blank)
- [D&D Beyond — Mind Spike 2024](https://www.dndbeyond.com/spells/2619038-mind-spike)
- *Tasha's Cauldron of Everything*, p. 108 — Mind Sliver.
- *Player's Handbook* (2024), p. 298 — Mind Sliver.

A revisão é editorial e mecânica; não declara teste físico em dispositivo. A CI Android da v2.09 ainda precisa confirmar auditoria estática, compilação, assinatura e empacotamento.

## Auditoria mecânica — lote alfabético 5 (12 de dezembro de 2026)

**Escopo:** cinco magias consecutivas após *Minor Illusion*, com registros 2014 e 2024 revisados separadamente. Nenhuma ficha foi fundida entre edições.

| Magia | Revisão registrada |
|---|---|
| Despistar (*Mislead*) | 2014: preservada a troca de sentidos por Ação Bônus e a cegueira/surdez em relação ao ambiente próprio; Invisibilidade termina ao atacar ou conjurar. 2024: a Invisibilidade também termina ao causar dano; a duplicata é intangível e invulnerável e é movida por Ação Mágica. |
| Modificar Memória (*Modify Memory*) | Completados vantagem quando o alvo está em combate com o conjurador, condições Enfeitiçado/Incapacitado, encerramento por dano ou outra magia, necessidade de falar e ser compreendido, momento em que a lembrança se fixa, possibilidade de restauração e progressão por espaços superiores. As janelas de 2014 e 2024 permanecem distintas: 1 ano versus 365 dias no espaço de 8º círculo. |
| Cão Fiel de Mordenkainen (*Mordenkainen's Faithful Hound*) | 2014: corrigidos apito/osso/fio, dispensa por ação, limite de 100 pés, visão de invisíveis/Plano Etéreo, ignorar ilusões e ataque contra criatura hostil com bônus de ataque e 4d8 perfurante. 2024: mantidos 300 pés de separação, Visão Verdadeira, salvaguarda de Destreza, 4d8 de força e movimento por Ação Mágica. |
| Mansão Magnífica de Mordenkainen (*Mordenkainen's Magnificent Mansion*) | Rechecados entrada, dimensões, planta de 50 cubos, banquete, 100 servos, restrições de atuação/saída, dissipação de objetos removidos e expulsão ao término. 2024 mantém cubos contíguos e porta em miniatura de 15 PO ou mais. |
| Mover Terra (*Move Earth*) | Corrigidos componentes distintos: lâmina de ferro e mistura de solos em 2014; pequena pá em miniatura em 2024. Completados limite de 40 pés por lado, alterações de até metade da maior dimensão, conclusão em 10 minutos, escolha de nova área a cada 10 minutos, restrições sobre pedra/estruturas e transporte da vegetação com o solo. |

### Proteção automatizada e validação

- [x] Criado override individual para os dez registros 2014/2024.
- [x] Preservadas diferenças mecânicas entre edições e fontes.
- [x] Adicionadas assertions de CI para IDs, gatilhos de Invisibilidade, controle de memória, modos de ataque do cão, planta da mansão e ciclo de Mover Terra.
- [x] Corrigida a divergência dos nomes de artefatos: a execução anterior #1315 validou o código 2.09, mas publicou artefatos identificados como v2.08; a candidata atual passa a publicar v2.10.
- [ ] Executar CI Android completa da branch, incluindo auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Faithful Hound 2014](https://www.dndbeyond.com/spells/2092-faithful-hound); [Magnificent Mansion 2014](https://www.dndbeyond.com/spells/2179-magnificent-mansion); [Move Earth 2014](https://www.dndbeyond.com/spells/2198-move-earth); [Faithful Hound 2024](https://www.dndbeyond.com/spells/2619110-mordenkainens-faithful-hound); [Magnificent Mansion 2024](https://www.dndbeyond.com/spells/2619112-mordenkainens-magnificent-mansion); [Move Earth 2024](https://www.dndbeyond.com/spells/2619120-move-earth).

**Estado:** alterações de código e assertions registradas na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI ainda pendente. Esta rodada não declara a biblioteca completa.

## Auditoria mecânica — lote alfabético 6 (12 de dezembro de 2026)

**Escopo:** cinco magias após *Mover Terra*, com as fichas 2014 e 2024 tratadas separadamente.

| Magia | Revisão registrada |
|---|---|
| Indetectável (*Nondetection*) | Corrigidos os alvos válidos e o limite de tamanho: criatura voluntária, lugar ou objeto de até 10 pés em qualquer dimensão. Componentes consumidos mantidos distintos: 25 PO em 2014 e 25+ PO em 2024. |
| Aura Mágica de Nystul (*Nystul's Magic Aura*) | Completados Aura Falsa e Máscara. 2014 também mascara tendência; 2024 limita Máscara ao tipo de criatura e exige criatura voluntária, além de excluir objetos vestidos ou carregados. Mantida a permanência após conjuração diária por 30 dias. |
| Esfera Congelante de Otiluke (*Otiluke's Freezing Sphere*) | Corrigido o efeito sobre água, a condição Contido para criaturas nadando na superfície congelada, o globo retido/arremessado e a progressão de dano. Removida a regra incorreta que congelava criaturas reduzidas a 0 PV. |
| Esfera Resiliente de Otiluke (*Otiluke's Resilient Sphere*) | Completadas barreira, proteção contra dano, imunidade da esfera, movimento por criatura interna ou externa e destruição por Desintegrar. 2014 permanece Evocação/Mago/Concentração; 2024 é Abjuração/Clérigo, Paladino e Mago, com duração de 1 minuto sem Concentração. |
| Dança Irresistível de Otto (*Otto's Irresistible Dance*) | 2014: sem teste inicial, imunidade para criaturas imunes a Enfeitiçado e teste de Sabedoria usando ação para encerrar. 2024: teste inicial, sucesso causa dança breve, falha aplica Enfeitiçado; ação para repetir o teste em turnos posteriores e duração sem Concentração. |

### Proteção automatizada e validação

- [x] Criados overrides individuais para os dez registros 2014/2024.
- [x] Preservadas diferenças mecânicas entre edições.
- [x] Adicionadas assertions de CI para alvos de Nondetection, efeitos de Nystul, globo de Freezing Sphere, duração/classes de Resilient Sphere e testes de Otto.
- [x] Atualizada a versão candidata para EDM2.0 v2.11 / versionCode 112.
- [ ] Executar CI Android completa da branch, incluindo auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014, Spells](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Nondetection 2014](https://www.dndbeyond.com/spells/2199-nondetection); [Nondetection 2024](https://www.dndbeyond.com/spells/2619122-nondetection); [Nystul's Magic Aura 2024](https://www.dndbeyond.com/spells/2619124-nystuls-magic-aura); [Otiluke's Freezing Sphere 2024](https://www.dndbeyond.com/spells/2619126-otilukes-freezing-sphere); [Otiluke's Resilient Sphere 2014](https://www.dndbeyond.com/spells/2230-resilient-sphere); [Otiluke's Resilient Sphere 2024](https://www.dndbeyond.com/spells/2619128-otilukes-resilient-sphere); [Otto's Irresistible Dance 2014](https://www.dndbeyond.com/spells/2160-ottos-irresistible-dance); [Otto's Irresistible Dance 2024](https://www.dndbeyond.com/spells/2619130-ottos-irresistible-dance).

**Estado:** alterações preparadas na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI ainda pendente. Esta rodada não declara a biblioteca completa.

## Auditoria mecânica — lotes alfabéticos 7, 8 e 9 (12 de dezembro de 2026)

**Escopo:** quinze magias, com as edições 2014 e 2024 revisadas como registros independentes. O lote mantém *Planar Ally* nas duas edições após acrescentar a ficha 2024 ausente.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 7 | Criar Passagem (*Passwall*) | Em ambas: superfície de madeira, gesso ou pedra, dimensões de 5 × 8 × 20 pés, estrutura sem instabilidade e ejeção segura ao fim. |
| 7 | Passo Sem Rastro (*Pass without Trace*) | 2014: bônus +10, sem rastros e impossibilidade de rastreamento não mágico. 2024: bônus +10 dentro de Emanação de 30 pés e sem rastros. Componentes separados. |
| 7 | Força Fantasmagórica (*Phantasmal Force*) | Criada ficha 2014 ausente. 2014 mantém Concentração, dano 1d6 e Investigação com ação; 2024 dura 1 minuto sem Concentração, dano 2d8 e ação Estudar. |
| 7 | Assassino Fantasmagórico (*Phantasmal Killer*) | 2014: primeiro teste aplica Amedrontado sem dano; falhas no teste repetido causam 4d10 no início do turno. 2024: primeiro teste já causa 4d10 e Desvantagem; testes seguintes ocorrem no final do turno. |
| 7 | Montaria Fantasmagórica (*Phantom Steed*) | Completados aparência, sela/freio/rédeas, desaparecimento do equipamento a mais de 10 pés, bloco de Cavalo de Montaria, velocidade de viagem, término antecipado por dano e 1 minuto para desmontar. |
| 8 | Aliado Planar (*Planar Ally*) | Mantida a versão 2014 e adicionada a 2024 ausente. Registrados entidade conhecida, escolha do servo, ausência de compulsão, necessidade de comunicação e negociação de pagamento (100 PO/minuto, 1.000 PO/hora, 10.000 PO/dia). |
| 8 | Vínculo Planar (*Planar Binding*) | Completados alvo, teste de Carisma ao fim da conjuração de 1 hora, obediência, possibilidade de distorção por criatura hostil, extensão da magia de invocação e retorno após o serviço. Classes, componente e progressão por edição foram separados. |
| 8 | Transição Planar (*Plane Shift*) | 2014 preserva a opção de ataque mágico corpo a corpo contra criatura involuntária e salvaguarda de Carisma para evitar o banimento; 2024 transporta apenas grupo voluntário. |
| 8 | Crescimento de Plantas (*Plant Growth*) | Completadas as modalidades de crescimento excessivo e enriquecimento agrícola, proporção de movimento de 4:1, áreas excluíveis em 2024 e duração do benefício agrícola. |
| 8 | Rajada de Veneno (*Poison Spray*) | 2014: Conjuração, 10 pés, salvaguarda de Constituição. 2024: Necromancia, 30 pés, ataque mágico à distância; removida a salvaguarda e a restrição incorreta sobre respiração. |
| 9 | Metamorfose (*Polymorph*) | 2014: imunidade de Metamorfos e alvo com 0 PV, estatísticas/PV da Besta e transferência do dano excedente. 2024: mantém tipo, tendência, personalidade, PV e Dados de Vida; recebe PV temporários. |
| 9 | Palavra de Poder: Atordoar (*Power Word Stun*) | Separadas as versões: ambas usam limiar de 150 PV e salvaguardas repetidas; 2024 também reduz a 0 o deslocamento de alvo acima do limiar até o próximo turno. |
| 9 | Palavra de Poder: Matar (*Power Word Kill*) | 2014: acima de 100 PV não produz efeito. 2024: acima de 100 PV causa 12d12 de dano psíquico. |
| 9 | Palavra de Poder: Curar (*Power Word Heal*) | Adicionada ficha 2014 ausente e corrigidas as diferenças: 2014 é Evocação, Toque e V/S; 2024 é Encantamento, 60 pés e V. Ambas restauram todos os PV e removem condições especificadas. |
| 9 | Prece de Cura (*Prayer of Healing*) | 2014: até seis criaturas, 2d8 + atributo de conjuração. 2024: até cinco criaturas, cura com atributo, benefício de Descanso Curto e limite de uma aplicação por Descanso Longo por alvo. |

### Proteção automatizada e validação

- [x] Três helpers independentes para os lotes 7, 8 e 9.
- [x] Trinta fichas/combinações de edição revisadas, incluindo registros já existentes, uma ficha 2024 de Aliado Planar e duas fichas 2014 ausentes.
- [x] Assertions de CI para os IDs, testes, efeitos e distinções de regras.
- [x] Atualizada a candidata para EDM2.0 v2.12 / versionCode 113.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes em dispositivo/emulador.

**Fontes principais:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Planar Binding 2014](https://www.dndbeyond.com/spells/2205-planar-binding); [Planar Ally 2024](https://www.dndbeyond.com/spells/2618861-planar-ally); [Planar Binding 2024](https://www.dndbeyond.com/spells/2618864-planar-binding).

**Estado:** código e assertions registrados na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.12 pendente. A auditoria integral da biblioteca, suplementos e reimpressões continua aberta.

## Auditoria mecânica — lotes alfabéticos 10, 11 e 12 (12 de dezembro de 2026)

**Escopo:** quinze magias, com cada versão 2014 e 2024 revisada como registro independente.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 10 | Muralha Prismática (*Prismatic Wall*) | Corrigidas as camadas, salvaguardas, luz e condições de destruição. A progressão de dano permanece distinta: 10d6 por camada colorida em 2014 e 12d6 em 2024. |
| 10 | Ilusão Programada (*Programmed Illusion*) | Completados gatilho visual/audível a até 30 pés da área, limite de 30 pés cúbicos, apresentação de até 5 minutos, intervalo de 10 minutos e reativação. Componentes separados por edição. |
| 10 | Projetar Imagem (*Project Image*) | 2014 mantém Ação Bônus para alternar sentidos, cegueira/surdez quanto ao ambiente próprio e movimento de até o dobro do deslocamento. 2024 move a imagem até 60 pés com Ação Mágica e usa a estatueta de 5+ PO. |
| 10 | Proteção contra Energia (*Protection from Energy*) | Confirmados toque, Concentração, duração de 1 hora, lista de cinco tipos de dano e lista de classes por edição. |
| 10 | Proteção contra o Bem e o Mal (*Protection from Evil and Good*) | Confirmados tipos protegidos, Desvantagem nos ataques, proteção contra Enfeitiçado/Amedrontado/Possessão e Vantagem em novos testes. Classes distintas: Clérigo, Paladino, Bruxo e Mago (2014); acrescenta Druida em 2024. Componentes consumidos distintos: água benta ou prata e ferro (2014); frasco de água benta de 25+ PO (2024). |
| 11 | Proteção contra Veneno (*Protection from Poison*) | 2014 neutraliza um veneno, escolhendo um conhecido ou aleatório caso existam vários. 2024 encerra a condição Envenenado. Ambas preservam Vantagem contra envenenamento e Resistência a dano de veneno. |
| 11 | Purificar Alimentos e Bebidas (*Purify Food and Drink*) | 2014 remove veneno e doença; 2024 remove veneno e deterioração. Mantida esfera de 5 pés e conjuração como ritual nas versões respectivas. |
| 11 | Regeneração (*Regenerate*) | 2014: cura inicial, 1 PV por turno e crescimento em 2 minutos; se a parte decepada for mantida junto ao coto, pode ser reanexada instantaneamente. 2024 mantém a regeneração após 2 minutos sem regra de reanexação. |
| 11 | Remover Maldição (*Remove Curse*) | Completadas as regras para todas as maldições sobre criatura/objeto e a exceção de item mágico: a maldição do item permanece, mas a Sintonia é rompida. |
| 11 | Revivificar (*Revivify*) | 2014: criatura morta no último minuto retorna com 1 PV; morte por velhice e partes ausentes não são revertidas. Não há requisito de alma livre/disposta no texto da magia. 2024 mantém 1 PV, exclui morte por velhice e não restaura partes ausentes. |
| 12 | Reviver os Mortos (*Raise Dead*) | 2014 mantém alma livre/disposta, cura de doenças não mágicas, venenos e penalidade de –4 em ataques/testes; doenças mágicas e maldições persistem. 2024 usa o texto de 1 PV, neutralização de veneno, fechamento de feridas e penalidade em Testes de D20. |
| 12 | Vínculo Telepático de Rary (*Rary's Telepathic Bond*) | 2014: Ritual e criaturas com Inteligência 2 ou menos não são afetadas. 2024: não afeta criaturas incapazes de comunicar-se em qualquer idioma; lista de classes atualizada. |
| 12 | Reencarnação (*Reincarnate*) | 2014: corpo adulto, alma livre/disposta e tabela de raça com d100. 2024: aceita Humanoide morto ou parte do corpo, usa tabela de espécie d10 e preserva capacidades, substituindo traços da espécie. |
| 12 | Ressurreição (*Resurrection*) | 2014: cura venenos/doenças não mágicas, preserva doenças mágicas/maldições e impõe –4 em ataques/testes. 2024: retorna com todos os PV, fecha feridas e restaura partes ausentes, com penalidade em Testes de D20 e provação ao conjurador após 365 dias. |
| 12 | Ressurreição Verdadeira (*True Resurrection*) | 2014: alma livre/disposta e componente de água benta com diamantes. 2024: diamantes consumidos e cura de contágios mágicos, preservando criação de corpo e restauração de órgãos/membros. |

### Proteção automatizada e validação

- [x] Três helpers individuais adicionados para os lotes 10, 11 e 12.
- [x] Trinta registros 2014/2024 revisados; diferenças principais cobertas por assertions de CI.
- [x] Versão candidata atualizada para EDM2.0 v2.13 / versionCode 114.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [Prismatic Wall 2024](https://www.dndbeyond.com/spells/2618898-prismatic-wall); [Rary's Telepathic Bond 2024](https://www.dndbeyond.com/spells/2618925-rarys-telepathic-bond); [True Resurrection 2014](https://www.dndbeyond.com/spells/2285-true-resurrection); [True Resurrection 2024](https://www.dndbeyond.com/spells/2619199-true-resurrection).

**Estado:** alterações e assertions na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.13 pendente. Auditoria integral e suplementos/reimpressões continuam abertos.

## Auditoria mecânica — lotes alfabéticos 13, 14 e 15 (12 de dezembro de 2026)

**Escopo:** quinze magias, com as versões 2014 e 2024 tratadas como registros independentes sempre que presentes no catálogo.

| Lote | Magia | Revisão registrada |
|---|---|---|
| 13 | Santuário (*Sanctuary*) | Separados os gatilhos de encerramento e o procedimento de resistência do atacante; efeitos de área não são bloqueados. |
| 13 | Silêncio (*Silence*) | Confirmados raio de 6 m, bloqueio de som, imunidade a dano trovejante, condição Surdo e impedimento de componentes Verbais. |
| 13 | Sugestão (*Suggestion*) | Corrigidos componentes materiais e completados limite de palavras, atividade razoável, imunidade a Enfeitiçado, condições de término e interrupção por dano. |
| 13 | Sono (*Sleep*) | 2014 mantém reserva de 5d8 e prioridade por PV atuais; 2024 usa dois testes de Sabedoria, Incapacitado e depois Inconsciente, com Concentração. |
| 13 | Simulacro (*Simulacrum*) | Diferenciados componentes, restrições de progressão, descanso, recuperação de PV e destruição de cópias anteriores. |
| 14 | Semiplano (*Demiplane*) | Completados porta, sala extradimensional, acesso, desaparecimento da porta e permanência de criaturas/objetos no semiplano. |
| 14 | Símbolo (*Symbol*) | Detalhados suporte, limite de movimento do objeto, detecção, gatilhos, esfera após ativação e oito opções de efeito. |
| 14 | Sinal de Esperança (*Beacon of Hope*) | Confirmados alvos, Vantagem em testes de Sabedoria e contra a morte e cura máxima. |
| 14 | Sugestão em Massa (*Mass Suggestion*) | Confirmados até doze alvos, limite de 25 palavras, teste de Sabedoria, interrupção e progressão de duração sem Concentração. |
| 14 | Sentido da Besta (*Beast Sense*) | Explicitada a percepção pelos sentidos da Besta e a perda dos próprios sentidos enquanto a conexão é usada. |
| 15 | Servo Invisível (*Unseen Servant*) | Completados atributos básicos, limite de carga, incapacidade de atacar, tarefas simples e limite de distância. |
| 15 | Salto (*Jump*) | Separadas a triplicação da distância de salto em 2014 e a opção de salto de 9 m gastando 3 m de deslocamento em 2024. |
| 15 | Sexto Sentido (*Foresight*) | Confirmadas imunidade à Surpresa, Vantagem em ataques/testes e Desvantagem nos ataques contra o alvo; sem Concentração. |
| 15 | Santuário Particular de Mordenkainen (*Mordenkainen's Private Sanctum*) | Completadas as opções contra som, visão, Adivinhação, teletransporte e viagem planar, além da permanência após conjuração diária por 365 dias. |
| 15 | Vidência (*Scrying*) | Detalhados teste de Sabedoria, modificadores por conhecimento/conexão, sensor invisível, observação e imunidade de 24 horas após sucesso. |

### Proteção automatizada e validação

- [x] Três helpers independentes para os lotes 13, 14 e 15.
- [x] Assertions de CI para os 30 IDs/variantes e principais regras mecânicas.
- [x] Candidata preparada: EDM2.0 v2.14 / versionCode 115.
- [ ] Executar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e fichas em dispositivo/emulador.

**Fontes:** [D&D Beyond — Basic Rules 2014](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions); [SRD 5.1](https://media.dndbeyond.com/compendium-images/srd/5.1/SRD-OGL_V5.1.pdf); [SRD 5.2.1](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf).

**Estado:** código, documentação e assertions preparados na branch `audit/alphabetical-spell-batch-05-2026-12-12`; CI da v2.14 pendente. A auditoria integral da biblioteca, suplementos e reimpressões continua aberta.
