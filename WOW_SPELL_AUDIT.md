# Auditoria dedicada — D&D: World of Warcraft Gameplay Expansion

**Data:** 10 de dezembro de 2026  
**Branch de trabalho:** `validation/wow-audit-reconciliation-2026-12-10`  
**Branch-base:** `validation/supplement-audit-current-2026-12-09`  
**Arquivo de catálogo:** `overlay/SpellLibrary.kt`  
**Escopo desta rodada:** conciliação de cobertura por título, IDs e círculos; correção da classificação das duas magias de linhagem; criação de teste de regressão.  
**Importante:** esta rodada **não declara concluída** a revisão mecânica de todas as 69 fichas.

## Resultado executivo

A contagem de 69 está agora reconciliada sem linhas fictícias:

- A equipe de suporte do D&D Beyond declara que o livro contém **69 magias novas**.
- O levantamento independente Dungeon Mister lista **67 magias das listas de classe** e discrimina a quantidade por círculo.
- O catálogo público do D&D Beyond também lista **Arcane Pulse** e **Entropic Embrace**. A discussão específica sobre as novas magias identifica ambas na seção de magias das linhagens élficas.
- A branch de integração contém exatamente **69 chamadas de registro `supp-wow-*` com 69 IDs distintos**: as 67 magias do levantamento de listas de classe mais as duas magias de linhagem.

A diferença entre 67 e 69, portanto, não é preenchida por nomes inventados: são duas categorias de disponibilidade distintas. A soma por círculo no catálogo fica: 2 truques, 17 magias de 1º círculo, 11 de 2º, 14 de 3º, 10 de 4º, 8 de 5º, 3 de 6º, 1 de 7º, 1 de 8º e 2 de 9º, totalizando 69.

## Evidências e grau de confiança

| Questão | Evidência | Conclusão |
|---|---|---|
| Quantas magias o livro contém? | Publicação de suporte do D&D Beyond: 69 novas magias. | Confirmação oficial do total. |
| Por que um guia independente conta 67? | Dungeon Mister detalha 67 magias distribuídas nas listas de classe e apresenta a distribuição por círculo. | É uma lista de magias de classe, não a cobertura integral das magias de linhagem. |
| Quais duas completam o total? | O catálogo de magias do D&D Beyond exibe Arcane Pulse (truque) e Entropic Embrace (1º círculo); a discussão de D&D Beyond trata ambas como magias da seção Elf Spells. | Arcane Pulse e Entropic Embrace são as duas entradas de linhagem identificadas nesta reconciliação. |
| O que é a versão WoW de Mass Polymorph? | A análise independente identifica Mass Polymorph como a única magia que retorna de uma edição anterior, com alterações em relação à versão de Xanathar. | Manter um registro WoW separado do registro XGE é correto. |

**Limite das fontes:** o texto integral licenciado do livro não está disponível nas fontes públicas consultadas. Os índices e a análise externa permitem conferir presença, título e círculo; não substituem a comparação integral de alcance, componentes, duração, concentração, alvos, testes, ataques, efeitos, exceções e progressão.

## Matriz de cobertura — 69 registros

A coluna de classificação distingue as magias das listas de classe das duas magias de linhagem. “Título/nível reconciliado” não significa que a regra mecânica daquela ficha já foi validada contra o texto integral do livro.

| Nº | ID interno | Círculo | Nome original | Nome PT-BR atual | Grupo | Status desta rodada |
|---:|---|---:|---|---|---|---|
| 1 | `supp-wow-arcanepulse` | Truque círculo | Arcane Pulse | Pulso Arcano | Linhagem | Título/nível reconciliado; mecânica pendente |
| 2 | `supp-wow-wrath` | Truque círculo | Wrath | Ira | Classe | Título/nível reconciliado; mecânica pendente |
| 3 | `supp-wow-azurestrike` | 1º círculo | Azure Strike | Golpe Azul | Classe | Título/nível reconciliado; mecânica pendente |
| 4 | `supp-wow-chainsofice` | 1º círculo | Chains of Ice | Correntes de Gelo | Classe | Título/nível reconciliado; mecânica pendente |
| 5 | `supp-wow-consumesoul` | 1º círculo | Consume Soul | Consumir Alma | Classe | Título/nível reconciliado; mecânica pendente |
| 6 | `supp-wow-deathgrip` | 1º círculo | Death Grip | Aperto da Morte | Classe | Título/nível reconciliado; mecânica pendente |
| 7 | `supp-wow-ebonmight` | 1º círculo | Ebon Might | Poder do Ébano | Classe | Título/nível reconciliado; mecânica pendente |
| 8 | `supp-wow-entropicembrace` | 1º círculo | Entropic Embrace | Abraço Entrópico | Linhagem | Título/nível reconciliado; mecânica pendente |
| 9 | `supp-wow-felrush` | 1º círculo | Fel Rush | Investida Vil | Classe | Título/nível reconciliado; mecânica pendente |
| 10 | `supp-wow-freezingtrap` | 1º círculo | Freezing Trap | Armadilha Congelante | Classe | Título/nível reconciliado; mecânica pendente |
| 11 | `supp-wow-frostnova` | 1º círculo | Frost Nova | Nova Gélida | Classe | Comparação mecânica secundária concluída; texto licenciado pendente |
| 12 | `supp-wow-infernalstrike` | 1º círculo | Infernal Strike | Investida Infernal | Classe | Título/nível reconciliado; mecânica pendente |
| 13 | `supp-wow-livingflame` | 1º círculo | Living Flame | Chama Viva | Classe | Título/nível reconciliado; mecânica pendente |
| 14 | `supp-wow-moonfire` | 1º círculo | Moonfire | Fogo Lunar | Classe | Título/nível reconciliado; mecânica pendente |
| 15 | `supp-wow-runestrike` | 1º círculo | Rune Strike | Golpe Rúnico | Classe | Título/nível reconciliado; mecânica pendente |
| 16 | `supp-wow-scourgestrike` | 1º círculo | Scourge Strike | Golpe do Flagelo | Classe | Comparação mecânica secundária concluída; texto licenciado pendente |
| 17 | `supp-wow-shadowwordpain` | 1º círculo | Shadow Word: Pain | Palavra Sombria: Dor | Classe | Título/nível reconciliado; mecânica pendente |
| 18 | `supp-wow-throwglaive` | 1º círculo | Throw Glaive | Arremesso de Glaive | Classe | Título/nível reconciliado; mecânica pendente |
| 19 | `supp-wow-vampiricblood` | 1º círculo | Vampiric Blood | Sangue Vampírico | Classe | Título/nível reconciliado; mecânica pendente |
| 20 | `supp-wow-consecration` | 2º círculo | Consecration | Consagração | Classe | Título/nível reconciliado; mecânica pendente |
| 21 | `supp-wow-curseofagony` | 2º círculo | Curse of Agony | Maldição da Agonia | Classe | Título/nível reconciliado; mecânica pendente |
| 22 | `supp-wow-deathanddecay` | 2º círculo | Death and Decay | Morte e Decomposição | Classe | Título/nível reconciliado; mecânica pendente |
| 23 | `supp-wow-dreambreath` | 2º círculo | Dream Breath | Sopro Onírico | Classe | Título/nível reconciliado; mecânica pendente |
| 24 | `supp-wow-eruption` | 2º círculo | Eruption | Erupção Ígnea | Classe | Título/nível reconciliado; mecânica pendente |
| 25 | `supp-wow-eyebeam` | 2º círculo | Eye Beam | Raio Ocular | Classe | Título/nível reconciliado; mecânica pendente |
| 26 | `supp-wow-feralprowl` | 2º círculo | Feral Prowl | Espreita Feral | Classe | Título/nível reconciliado; mecânica pendente |
| 27 | `supp-wow-fierybrand` | 2º círculo | Fiery Brand | Marca Flamejante | Classe | Título/nível reconciliado; mecânica pendente |
| 28 | `supp-wow-frostscythe` | 2º círculo | Frostscythe | Foice Gélida | Classe | Título/nível reconciliado; mecânica pendente |
| 29 | `supp-wow-roarofursoc` | 2º círculo | Roar of Ursoc | Rugido de Ursoc | Classe | Título/nível reconciliado; mecânica pendente |
| 30 | `supp-wow-sigilofflame` | 2º círculo | Sigil of Flame | Sigilo de Chamas | Classe | Título/nível reconciliado; mecânica pendente |
| 31 | `supp-wow-blisteringscales` | 3º círculo | Blistering Scales | Escamas Abrasadoras | Classe | Título/nível reconciliado; mecânica pendente |
| 32 | `supp-wow-demonspikes` | 3º círculo | Demon Spikes | Espinhos Demoníacos | Classe | Título/nível reconciliado; mecânica pendente |
| 33 | `supp-wow-emeraldblossom` | 3º círculo | Emerald Blossom | Flor Esmeralda | Classe | Título/nível reconciliado; mecânica pendente |
| 34 | `supp-wow-flurry` | 3º círculo | Flurry | Rajada Gélida | Classe | Título/nível reconciliado; mecânica pendente |
| 35 | `supp-wow-guidedprayer` | 3º círculo | Guided Prayer | Prece Guiada | Classe | Título/nível reconciliado; mecânica pendente |
| 36 | `supp-wow-handofguldan` | 3º círculo | Hand of Gul'dan | Mão de Gul'dan | Classe | Título/nível reconciliado; mecânica pendente |
| 37 | `supp-wow-leechingstrike` | 3º círculo | Leeching Strike | Golpe Sifonante | Classe | Título/nível reconciliado; mecânica pendente |
| 38 | `supp-wow-metamorphosis` | 3º círculo | Metamorphosis | Metamorfose Demoníaca | Classe | Título/nível reconciliado; mecânica pendente |
| 39 | `supp-wow-prayerofmending` | 3º círculo | Prayer of Mending | Oração da Recomposição | Classe | Título/nível reconciliado; mecânica pendente |
| 40 | `supp-wow-rainoffire` | 3º círculo | Rain of Fire | Chuva de Fogo | Classe | Título/nível reconciliado; mecânica pendente |
| 41 | `supp-wow-regrowth` | 3º círculo | Regrowth | Rebrota | Classe | Título/nível reconciliado; mecânica pendente |
| 42 | `supp-wow-remorselesswinter` | 3º círculo | Remorseless Winter | Inverno Implacável | Classe | Título/nível reconciliado; mecânica pendente |
| 43 | `supp-wow-serpentsting` | 3º círculo | Serpent Sting | Picada de Serpente | Classe | Título/nível reconciliado; mecânica pendente |
| 44 | `supp-wow-soulreap` | 3º círculo | Soul Reap | Ceifar Alma | Classe | Título/nível reconciliado; mecânica pendente |
| 45 | `supp-wow-breathofeons` | 4º círculo | Breath of Eons | Sopro dos Éons | Classe | Título/nível reconciliado; mecânica pendente |
| 46 | `supp-wow-chaosnova` | 4º círculo | Chaos Nova | Nova do Caos | Classe | Título/nível reconciliado; mecânica pendente |
| 47 | `supp-wow-collapsingstar` | 4º círculo | Collapsing Star | Estrela Colapsante | Classe | Título/nível reconciliado; mecânica pendente |
| 48 | `supp-wow-divineshield` | 4º círculo | Divine Shield | Escudo Divino | Classe | Título/nível reconciliado; mecânica pendente |
| 49 | `supp-wow-emberstorm` | 4º círculo | Emberstorm | Tempestade de Brasas | Classe | Título/nível reconciliado; mecânica pendente |
| 50 | `supp-wow-holynova` | 4º círculo | Holy Nova | Nova Sagrada | Classe | Título/nível reconciliado; mecânica pendente |
| 51 | `supp-wow-psychichorror` | 4º círculo | Psychic Horror | Horror Psíquico | Classe | Título/nível reconciliado; mecânica pendente |
| 52 | `supp-wow-starfall` | 4º círculo | Starfall | Chuva Estelar | Classe | Título/nível reconciliado; mecânica pendente |
| 53 | `supp-wow-timedilation` | 4º círculo | Time Dilation | Dilatação Temporal | Classe | Título/nível reconciliado; mecânica pendente |
| 54 | `supp-wow-upheaval` | 4º círculo | Upheaval | Abalo | Classe | Título/nível reconciliado; mecânica pendente |
| 55 | `supp-wow-bonestorm` | 5º círculo | Bonestorm | Tempestade Óssea | Classe | Título/nível reconciliado; mecânica pendente |
| 56 | `supp-wow-dreamflight` | 5º círculo | Dream Flight | Voo Onírico | Classe | Título/nível reconciliado; mecânica pendente |
| 57 | `supp-wow-explosivetrap` | 5º círculo | Explosive Trap | Armadilha Explosiva | Classe | Título/nível reconciliado; mecânica pendente |
| 58 | `supp-wow-innervate` | 5º círculo | Innervate | Estimular | Classe | Título/nível reconciliado; mecânica pendente |
| 59 | `supp-wow-rescue` | 5º círculo | Rescue | Resgate | Classe | Título/nível reconciliado; mecânica pendente |
| 60 | `supp-wow-shatteringstar` | 5º círculo | Shattering Star | Estrela Estilhaçante | Classe | Título/nível reconciliado; mecânica pendente |
| 61 | `supp-wow-sigilofchains` | 5º círculo | Sigil of Chains | Sigilo das Correntes | Classe | Título/nível reconciliado; mecânica pendente |
| 62 | `supp-wow-voideruption` | 5º círculo | Void Eruption | Erupção do Vazio | Classe | Título/nível reconciliado; mecânica pendente |
| 63 | `supp-wow-azuresweep` | 6º círculo | Azure Sweep | Varredura Azul | Classe | Título/nível reconciliado; mecânica pendente |
| 64 | `supp-wow-combustion` | 6º círculo | Combustion | Combustão | Classe | Título/nível reconciliado; mecânica pendente |
| 65 | `supp-wow-tranquility` | 6º círculo | Tranquility | Tranquilidade | Classe | Título/nível reconciliado; mecânica pendente |
| 66 | `supp-wow-laywaste` | 7º círculo | Lay Waste | Devastação | Classe | Título/nível reconciliado; mecânica pendente |
| 67 | `supp-wow-treeoflife` | 8º círculo | Tree of Life | Árvore da Vida | Classe | Título/nível reconciliado; mecânica pendente |
| 68 | `supp-wow-apotheosis` | 9º círculo | Apotheosis | Apoteose | Classe | Título/nível reconciliado; mecânica pendente |
| 69 | `supp-wow-masspolymorph` | 9º círculo | Mass Polymorph | Metamorfose em Massa (WoW) | Classe (variante de XGE) | Título/nível reconciliado; mecânica pendente |

## Correção aplicada nesta rodada

As duas magias de linhagem estavam representadas no campo `classes` como se a linhagem fosse uma classe:

- `Arcane Pulse`: de `Filho da Noite, Mago` para `Mago (linhagem Filho da Noite)`.
- `Entropic Embrace`: de `Elfo do Vazio, Bruxo` para `Bruxo (linhagem Elfo do Vazio)`.

A alteração mantém o filtro textual pesquisável, mas não mistura espécie/linhagem com classe. A lista de classes e a restrição racial/linhagem ficam expressas de forma legível no cartão.

Também permanece a desambiguação de `Mass Polymorph`: o registro WoW usa `supp-wow-masspolymorph` e o título `Metamorfose em Massa (WoW)`; o registro de Xanathar continua separado.

## Próxima fase: auditoria mecânica individual

Para cada uma das 69 magias, a próxima revisão deverá confrontar o registro do aplicativo com a fonte licenciada ou com os dados públicos oficiais disponíveis, registrando separadamente:

1. nível, escola, classe e restrições de classe/linhagem;
2. tempo, alcance, componentes e custos/consumo de materiais;
3. duração, concentração e condições de encerramento;
4. alvos, área, testes de resistência, ataques e tipos/quantidades de dano ou cura;
5. efeitos completos, condições, imunidades, limites, exceções e ações exigidas;
6. progressão por espaço de nível superior;
7. nome PT-BR, homônimos, aliases e identidade em relação a registros de outras fontes.

Cada campo receberá um status próprio: **confirmado**, **corrigir**, **incompleto** ou **fonte insuficiente**. Não remover nem fundir variantes só por terem nomes parecidos.

## Testes de regressão adicionados

O workflow Android passa a verificar:

- exatamente 69 registros `supp-wow-*` e 69 IDs distintos;
- distribuição por círculo `2/17/11/14/10/8/3/1/1/2`;
- 69 aliases PT-BR/original no mapa canônico;
- presença e classificação das duas magias de linhagem;
- coexistência dos IDs WoW e XGE para Mass Polymorph.

Essas verificações protegem a cobertura do catálogo, mas não substituem testes de regra por regra.

## Fontes

- [D&D Beyond — tópico oficial de suporte do livro; seção SPELLS declara 69 novas magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/245900-d-d-world-of-warcraft-issues-support-thread)
- [D&D Beyond — catálogo público de magias; Arcane Pulse aparece como truque](https://www.dndbeyond.com/spells?filter-class=0&filter-level=0&filter-search=)
- [D&D Beyond — catálogo público de magias; Entropic Embrace aparece como magia de 1º círculo](https://www.dndbeyond.com/spells?sort=casting-time)
- [D&D Beyond — discussão sobre as magias Elf Spells e as linhagens Nightborne/Void Elf](https://www.dndbeyond.com/forums/dungeons-dragons-discussion/rules-game-mechanics/246337-spell-lists-for-the-new-wow-spells)
- [Dungeon Mister — lista e análise das 67 magias das listas de classe, com distribuição por círculo](https://dungeonmister.com/guides/spells/spells-from-dnd-world-of-warcraft/)

**Status final desta rodada:** cobertura por título reconciliada em 69 entradas; duas classificações de linhagem corrigidas; teste automático adicionado; revisão mecânica completa das 69 magias permanece pendente.

## Amostra de revisão mecânica — Void Eruption

**Resultado: campos do Void Bolt conferidos; sem correção necessária nesta entrada.**

O tópico oficial de suporte do D&D Beyond orienta cadastrar o ataque adicional **Void Bolt** como ataque mágico à distância, com alcance de **60 pés (18 m)**, **2d6** dados de dano, tipo **necrótico** e atributo de conjuração. A ficha atual já registra ataque mágico à distância a 18 m e dano de **2d6 + modificador de habilidade de conjuração**. Portanto, a suspeita inicial de que o modificador deveria ser removido estava incorreta; o valor atual deve ser preservado.

**Fonte primária:** [D&D Beyond — tópico oficial de suporte, seção SPELLS / Void Eruption](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/245900-d-d-world-of-warcraft-issues-support-thread).

**Escopo confirmado por essa fonte:** alcance, tipo de ataque, dados de dano, tipo de dano e uso do atributo de conjuração do Void Bolt. Os demais campos da magia continuam sujeitos à conferência individual; esta amostra não valida automaticamente a ficha inteira.

## Fase 2 — conferência mecânica por amostragem e ajustes no catálogo

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `a51d9c5cee7ff6238b9fdd032b427ff00a04a4de`  
**Escopo:** comparação de metadados públicos do D&D Beyond com o catálogo e conferência textual independente de um segundo grupo de magias.

### Metadados comparados com o catálogo público oficial do D&D Beyond

Foram confrontados os campos que o índice público expõe — círculo, escola, componentes, tempo de conjuração, duração, alcance/área, tipo de ataque ou teste e categoria de dano/efeito — para estas 18 magias:

- Consume Soul
- Death Grip
- Ebon Might
- Entropic Embrace
- Frost Nova
- Frostscythe
- Infernal Strike
- Living Flame
- Moonfire
- Shadow Word: Pain
- Serpent Sting
- Soul Reap
- Void Eruption
- Chains of Ice
- Divine Shield
- Bonestorm
- Consecration
- Apotheosis

**Resultado:** os metadados públicos consultados são compatíveis com os campos correspondentes no catálogo atual. Isso não valida por si só a descrição integral, as exceções, os gatilhos ou a progressão de cada magia.

**Caso Consume Soul:** a página pública atual do D&D Beyond ainda classifica o dano como Force. O tópico oficial registra que a dúvida sobre esse tipo de dano recebeu uma marca de “Fixed”, mas não explica publicamente qual alteração foi feita. Como o índice atual ainda mostra Force e o catálogo também usa Force, o tipo de dano foi mantido; não foi convertido para necrótico apenas por causa do nome ou da escola da magia.

### Sete ajustes aplicados em SpellLibrary.kt

A comparação com as descrições completas disponíveis em uma referência independente apontou diferenças de escopo e gatilho. Os seguintes ajustes foram aplicados:

| Magia | Ajuste |
|---|---|
| Metamorphosis | A opção Devorador agora permite tratar qualquer resultado 1 ou 2 em um dado de dano como 3 quando o dano vier de magia, arma ou característica que cause dano de força. Removida a regra incorreta que limitava a escolha a um ou dois dados. |
| Living Flame | A escolha entre cura e dano agora é descrita separadamente para cada alvo, em vez de impor uma única modalidade para todos. |
| Death and Decay | O dano necrótico extra agora exige que o conjurador cause dano ao alvo amaldiçoado com uma jogada de ataque; não é aplicado simplesmente por qualquer acerto. |
| Serpent Sting | Os 4d6 iniciais agora são descritos como dano de veneno adicional do ataque que acionou a magia. |
| Ebon Might | A seleção não fica mais restrita a “aliados”; o texto agora permite escolher quaisquer criaturas na emanação. |
| Moonfire | O campo de alvo agora registra que a criatura precisa ser visível para o conjurador. |
| Fel Rush | O texto separa criaturas de objetos não vestidos/carregados e limita o dano a uma vez por turno. |

### Proveniência e limite desta correção

O índice e o tópico de suporte do D&D Beyond são fontes oficiais para os metadados públicos e para as orientações de implementação citadas. Para os detalhes completos usados nos sete ajustes acima, foi consultada também a referência independente Mace Compendium. Ela é uma fonte secundária, não uma publicação oficial da Wizards of the Coast.

Por isso, os sete ajustes estão registrados como **correções de melhor evidência disponíveis**, mas a confirmação final contra o texto licenciado do livro ainda fica pendente. Não foi declarado que essas sete magias, nem as 69 como um todo, estão integralmente validadas.

### Divergência ainda pendente

**Eye Beam — progressão em espaços superiores:** a referência independente consultada indica aumento de 1d6 por nível de espaço acima do 1º, embora a magia seja de 2º círculo. O catálogo usa aumento acima do 2º. O índice oficial público confirma que a magia é de 2º círculo, mas não expõe a regra de progressão. Mantive o valor atual até que o texto licenciado resolva essa divergência; não corrigi por suposição.

### Fontes desta fase

**Oficiais — D&D Beyond**
- [Tópico oficial de suporte de D&D: World of Warcraft — total de 69 magias, observação de Void Eruption e discussão de Consume Soul](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/245900-d-d-world-of-warcraft-issues-support-thread)
- [Índice público de magias — Necromancia](https://www.dndbeyond.com/spells/school/necromancy)
- [Índice público de magias — Evocação](https://www.dndbeyond.com/spells/school/evocation)
- [Índice público de magias — Transmutação](https://www.dndbeyond.com/spells/school/transmutation)
- [Índice público de magias — ordenado por tempo de conjuração](https://www.dndbeyond.com/spells?sort=casting-time)
- [Índice público de magias — página 22](https://www.dndbeyond.com/spells?page=22)
- [Índice público de magias — página 13](https://www.dndbeyond.com/spells?filter-class=0&filter-search=&page=13)

**Secundárias — conferência textual, não tratadas como autoridade oficial**
- [Metamorphosis](https://www.mace-compendium.com/spells/metamorphosis/)
- [Living Flame](https://www.mace-compendium.com/spells/living-flame/)
- [Death and Decay](https://www.mace-compendium.com/spells/death-and-decay/)
- [Serpent Sting](https://www.mace-compendium.com/spells/serpent-sting/)
- [Ebon Might](https://www.mace-compendium.com/spells/ebon-might/)
- [Moonfire](https://mace-compendium.com/spells/moonfire/)
- [Fel Rush](https://www.mace-compendium.com/spells/fel-rush/)
- [Eye Beam](https://www.mace-compendium.com/spells/eye-beam/)

**Status desta fase:** 18 fichas tiveram metadados públicos comparados; sete ajustes mecânicos/redacionais foram gravados no catálogo; uma divergência de progressão permanece explicitamente pendente; revisão integral das 69 magias ainda não concluída.

## Fase 3 — revisão de área, seleção de alvos e efeitos persistentes

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `8f6640b345d32c550d0d63a95bc13e309d135ed0`

Mais quatro fichas foram ajustadas após comparação da transcrição secundária integral com os campos do catálogo:

| Magia | Problema identificado | Alteração |
|---|---|---|
| Death and Decay | Faltava indicar que a esfera se origina em um ponto no solo visível dentro do alcance. | Campo de área e descrição agora registram ponto de origem, raio de 6 m e alcance de 18 m. |
| Consecration | O texto limitava o dano a criaturas hostis e disparava no início dos turnos do conjurador. | Agora aplica 1d8 radiante a criaturas escolhidas que comecem seus próprios turnos na emanação. |
| Bonestorm | O texto restringia o teste de resistência às criaturas hostis. | Agora todas as criaturas na emanação fazem o teste, conforme a descrição consultada. |
| Divine Shield | Faltava a regra sobre reduções de deslocamento já existentes. | Agora a ficha diz que as reduções atuais ficam suspensas durante a duração, além de impedir novas reduções. |

**Limite de confiança:** esses quatro detalhes vêm da transcrição independente Mace Compendium, não do texto licenciado do livro. A correção alinha o catálogo à referência pública mais detalhada disponível, mas permanece sujeita à confirmação final pela fonte licenciada.

**Fontes secundárias consultadas nesta fase:**
- [Death and Decay — D&D Compendium](https://www.mace-compendium.com/spells/death-and-decay/)
- [Consecration — D&D Compendium](https://www.mace-compendium.com/spells/consecration/)
- [Bonestorm — D&D Compendium](https://www.mace-compendium.com/spells/bonestorm/)
- [Divine Shield — D&D Compendium](https://mace-compendium.com/spells/divine-shield/)

**Status acumulado:** 18 magias com metadados públicos oficiais comparados; 11 ajustes de texto mecânico aplicados nas fichas; uma divergência de progressão de Eye Beam permanece aberta; a auditoria integral das 69 magias ainda não está concluída.

## Fase 4 — gatilhos de armadilha, dano em sucesso e áreas de efeito

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `e9e290898d8232ca998201a03a0104111334a9b0`

Mais cinco magias receberam ajustes depois de comparar os textos completos disponíveis:

| Magia | Problema | Alteração |
|---|---|---|
| Arcane Pulse | A redução de deslocamento não indicava o limite mínimo. | Acrescentado que o deslocamento não pode ser reduzido abaixo de 0 m. |
| Fel Rush | A ficha só descrevia o dano em falha no teste de Destreza. | Incluído dano pela metade em sucesso, preservando o limite de uma aplicação por criatura/objeto por turno. |
| Freezing Trap | Não explicitava que a magia termina quando a armadilha dispara, enquanto a condição Impedido pode durar até 1 minuto. | O gatilho agora encerra a magia; a criatura ativadora faz o teste e, em falha, fica Impedida por 1 minuto, encerrando a condição se sofrer dano. |
| Eruption | A ficha não especificava que a esfera é centrada em um ponto escolhido dentro do alcance. | Área e descrição passaram a registrar o ponto de origem dentro do alcance. |
| Sigil of Chains | A ficha usava o turno da criatura como fim dos efeitos e não dizia que o puxão ocorre em linha reta. | Os dois efeitos agora duram até o fim do próximo turno do conjurador; o puxão é em linha reta e a origem do sigilo é especificada. |

**Fontes secundárias consultadas:**
- [Arcane Pulse](https://www.mace-compendium.com/spells/arcane-pulse/)
- [Fel Rush](https://www.mace-compendium.com/spells/fel-rush/)
- [Freezing Trap](https://www.mace-compendium.com/spells/freezing-trap/)
- [Eruption](https://www.mace-compendium.com/spells/eruption/)
- [Sigil of Chains](https://www.mace-compendium.com/spells/sigil-of-chains/)

Os textos acima são transcrições independentes do material WoW; não substituem o texto licenciado. Os campos de nível, escola, componentes, tempo, duração e alcance também foram conferidos com o catálogo público do D&D Beyond quando disponíveis.

**Status acumulado até esta fase:** 18 magias comparadas com metadados públicos oficiais; 16 fichas receberam ao menos uma alteração mecânica/redacional em quatro lotes; a progressão de Eye Beam continua sem decisão porque a transcrição secundária diverge do nível-base da magia; a revisão completa das 69 magias permanece pendente.

## Fase 5 — dano em área recorrente e cura em cadeia

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `09743773e85da785cc7084f468eecac04ec17e7a`

A comparação de três magias de 3º círculo revelou omissões que alteravam a resolução dos efeitos:

| Magia | Ajuste |
|---|---|
| Hand of Gul'dan | A ficha agora informa metade do dano em sucesso tanto na explosão inicial quanto nos testes recorrentes, registra o ponto escolhido dentro do alcance e descreve os espíritos demoníacos que permanecem na área. |
| Prayer of Mending | A cadeia de cura agora explica que cada aliado protegido só é curado quando sofre dano, que a proteção então salta para outro aliado escolhido e que o limite é de cinco curas no total. |
| Rain of Fire | A ficha agora aplica metade do dano em sucessos nos testes iniciais e posteriores, registra os gatilhos de entrada/fim de turno/deslocamento da área e mantém o limite de um teste por criatura por turno. |

**Fontes secundárias para comparação textual:**
- [Hand of Gul'dan](https://mace-compendium.com/spells/hand-of-guldan/)
- [Prayer of Mending](https://www.mace-compendium.com/spells/prayer-of-mending/)
- [Rain of Fire](https://www.mace-compendium.com/spells/rain-of-fire/)

As regras completas dessas fontes são transcrições independentes. Permanecem sujeitas à conferência final com o texto licenciado do livro.

**Status acumulado:** 18 magias tiveram metadados públicos oficiais comparados; 19 magias receberam pelo menos um ajuste de texto mecânico/redacional nos lotes documentados; Eye Beam continua com uma divergência de progressão não resolvida; a auditoria integral das 69 magias permanece pendente.

## Fase 6 — revisão das áreas e seleção de alvos do 4º círculo

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `9ba55b0eacedd291890fb7e53e2adfd4d6b81867`

A comparação das transcrições completas com o catálogo identificou cinco ajustes:

| Magia | Problema | Alteração |
|---|---|---|
| Collapsing Star | O texto não deixava claro que somente criaturas escolhidas pelo conjurador fazem o teste de Constituição. | A seleção do alvo foi corrigida e a origem da esfera agora exige um ponto visível dentro do alcance. |
| Emberstorm | A ficha omitia que a esfera é centrada em um ponto escolhido dentro do alcance. | Campo de área e descrição agora especificam o ponto de origem escolhido. |
| Holy Nova | O catálogo limitava o dano a criaturas hostis e tratava a cura como uma segunda escolha. | Agora criaturas escolhidas fazem o teste e sofrem dano radiante; todas as outras criaturas na emanação recuperam 3d6 PV. |
| Starfall | A origem da coluna não estava descrita no campo de área. | Área e descrição agora deixam claro que o cilindro fica dentro do alcance, sem acrescentar exigência de visibilidade que a fonte não apresenta. |
| Upheaval | O campo de área omitia que o cilindro se origina em um ponto no solo que o conjurador possa ver. | Campo e descrição agora registram o ponto no solo visível dentro do alcance; em sucesso, a criatura sofre apenas metade do dano. |

**Fontes secundárias consultadas:**
- [Collapsing Star](https://www.mace-compendium.com/spells/collapsing-star/)
- [Emberstorm](https://www.mace-compendium.com/spells/emberstorm/)
- [Holy Nova](https://www.mace-compendium.com/spells/holy-nova/)
- [Starfall](https://www.mace-compendium.com/spells/starfall/)
- [Upheaval](https://www.mace-compendium.com/spells/upheaval/)

As referências acima são transcrições independentes do livro, não fontes oficiais da Wizards. Os metadados básicos foram cruzados com o índice público do D&D Beyond quando disponível. A conferência definitiva ainda depende do texto licenciado.

**Status acumulado:** 18 magias tiveram metadados públicos oficiais comparados; 24 magias receberam ao menos um ajuste de texto mecânico/redacional nos lotes documentados; a divergência de progressão de Eye Beam continua aberta; a auditoria integral das 69 magias ainda não foi concluída.

## Fase 7 — conferência de magias do 5º círculo

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `00bed2b976d38d74240d8d5ccd8851e06de2dd54`

Foram comparadas as descrições disponíveis para as oito magias WoW de 5º círculo:

- Bonestorm
- Dream Flight
- Explosive Trap
- Innervate
- Rescue
- Shattering Star
- Sigil of Chains
- Void Eruption

### Correções aplicadas nesta fase

| Magia | Diferença | Alteração |
|---|---|---|
| Explosive Trap | A categoria de tamanho para o empurrão estava como Grande ou menor. | Corrigida para Enorme ou menor, conforme a transcrição consultada. |
| Void Eruption | A ficha não informava onde a esfera de 6 m de raio é centrada. | Campo de área e descrição agora especificam um ponto escolhido pelo conjurador dentro do alcance. |

### Conferência das demais fichas deste círculo

Dream Flight, Innervate, Rescue, Shattering Star e Sigil of Chains foram comparadas com as descrições independentes consultadas. Não foi aplicada alteração mecânica nessa rodada porque os campos examinados estavam compatíveis com essas transcrições.

**Fontes secundárias consultadas:**
- [Dream Flight](https://www.mace-compendium.com/spells/dream-flight/)
- [Explosive Trap](https://www.mace-compendium.com/spells/explosive-trap/)
- [Innervate](https://www.mace-compendium.com/spells/innervate/)
- [Rescue](https://www.mace-compendium.com/spells/rescue/)
- [Shattering Star](https://www.mace-compendium.com/spells/shattering-star/)
- [Sigil of Chains](https://www.mace-compendium.com/spells/sigil-of-chains/)
- [Void Eruption](https://www.mace-compendium.com/spells/void-eruption/)

Essas páginas são transcrições independentes, não o texto oficial licenciado do livro. A concordância registrada é limitada aos campos efetivamente comparados.

**Status acumulado:** 18 magias tiveram metadados públicos oficiais comparados; 26 fichas receberam pelo menos um ajuste mecânico/redacional nas fases documentadas; as 69 entradas já estão catalogadas, mas a auditoria mecânica integral ainda não terminou. A divergência de progressão de Eye Beam permanece pendente.

## Fase 8 — conferência do 6º círculo

**Data:** 10 de dezembro de 2026  
**Escopo:** Azure Sweep, Combustion e Tranquility.

As três fichas foram comparadas com as descrições independentes consultadas. Os pontos de regra examinados foram:

- **Azure Sweep:** emanação de 9 m, escolha das criaturas que fazem o teste de Constituição, 7d8 de dano de força, redução de deslocamento de 6 m em falha durante a duração de 1 minuto e metade do dano em sucesso.
- **Combustion:** duração de 1 minuto, imunidade a fogo, Vantagem em ataques mágicos, luz emitida e dano de 3d8 no fim de cada turno contra criaturas escolhidas na emanação de 1,5 m.
- **Tranquility:** Concentração por até 1 minuto, Resistência a dano contundente/perfurante/cortante para criaturas escolhidas e cura de 2d8 + modificador como ação bônus para cada aliado na emanação.

**Resultado:** não foi necessária alteração mecânica neste círculo nesta rodada.

**Fontes secundárias consultadas:**
- [Azure Sweep](https://www.mace-compendium.com/spells/azure-sweep/)
- [Combustion](https://www.mace-compendium.com/spells/combustion/)
- [Tranquility](https://www.mace-compendium.com/spells/tranquility/)

## Fase 9 — conferência dos 7º, 8º e 9º círculos

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `11860641338ddf7fe0c08e7b86a9b8cb91264004`

Quatro magias foram confrontadas com as transcrições independentes:

| Magia | Resultado |
|---|---|
| Lay Waste | Ajustado para explicitar que a linha de 36 m se origina em você e segue na direção escolhida. Os dados de dano, teste de Destreza, dano pela metade em sucesso e teleporte ao final foram mantidos. |
| Tree of Life | Forma Grande, deslocamento de 3 m que não pode ser reduzido, PV temporários, bônus de CA, imunidades a condições e aprimoramentos das magias conferidos; sem alteração. |
| Apotheosis | Voo, resistências e aprimoramento de magias de cura/dano radiante por espaço dois níveis acima conferidos; sem alteração. |
| Mass Polymorph (WoW) | Emanação, teste de Sabedoria, restrições por tipo de criatura, transformação em Besta ND 0, manutenção de PV/Dados de Vida, PV temporários, limitações anatômicas e equipamento fundido conferidos; sem alteração. |

**Fontes secundárias consultadas:**
- [Lay Waste](https://www.mace-compendium.com/spells/lay-waste/)
- [Tree of Life](https://www.mace-compendium.com/spells/tree-of-life/)
- [Apotheosis](https://www.mace-compendium.com/spells/apotheosis/)
- [Mass Polymorph](https://www.mace-compendium.com/spells/mass-polymorph/)

## Balanço acumulado das fases 1–9

- **69 de 69 registros:** inventário por título, ID e círculo reconciliado anteriormente.
- **18 magias:** metadados básicos comparados com o catálogo público do D&D Beyond.
- **27 fichas distintas:** receberam ao menos um ajuste mecânico ou de redação nas fases documentadas.
- **Eye Beam:** divergência de progressão em espaços superiores ainda aberta; a fonte secundária diz que o dano aumenta acima do 1º círculo, embora a magia seja de 2º. A ficha não foi alterada por suposição.
- **Texto licenciado:** ainda não foi confrontado diretamente. As transcrições do Mace Compendium são fontes secundárias e não encerram a validação oficial.

**Status:** os 69 registros estão presentes e a revisão avançou por todos os círculos; a auditoria mecânica integral e a confirmação final contra o livro licenciado continuam pendentes.

## Fase 10 — conferência de magias de 1º e 2º círculos

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `4046762afd62a64d45716c8ab7ca961857d5750b`

Sete magias foram confrontadas com as transcrições independentes: Wrath, Azure Strike, Chains of Ice, Rune Strike, Throw Glaive, Vampiric Blood e Sigil of Flame.

### Correção aplicada

| Magia | Diferença | Alteração |
|---|---|---|
| Chains of Ice | A ficha não dizia que a criatura precisa estar visível ao conjurador. | Campo de alvo e descrição agora registram que o alvo deve ser uma criatura que o conjurador possa ver dentro do alcance. |

### Campos conferidos sem alteração

- **Wrath:** ataque mágico à distância, dano elétrico e progressão do truque nos níveis 5, 11 e 17.
- **Azure Strike:** até dois alvos a até 9 m um do outro, ataques separados, dano de força, redução de deslocamento e progressão por espaço superior.
- **Rune Strike:** reação de ação bônus imediatamente após acerto corpo a corpo, dano necrótico adicional e dado extra contra Celestiais.
- **Throw Glaive:** criação da glaive, ataque mágico à distância, ricochete para alvos diferentes, limite de ricochetes por espaço usado e progressão do dano de fogo.
- **Vampiric Blood:** aumento de 10 PV máximos, cura adicional quando recuperar PV, Concentração e progressão por espaço superior.
- **Sigil of Flame:** alvo visível, dano inicial com teste de Constituição, emanação de calor até o fim do próximo turno, dano posterior no início do turno do alvo e progressão dos dois danos.

**Fontes secundárias consultadas:**
- [Wrath](https://www.mace-compendium.com/spells/wrath/)
- [Azure Strike](https://www.mace-compendium.com/spells/azure-strike/)
- [Chains of Ice](https://www.mace-compendium.com/spells/chains-of-ice/)
- [Rune Strike](https://www.mace-compendium.com/spells/rune-strike/)
- [Throw Glaive](https://www.mace-compendium.com/spells/throw-glaive/)
- [Vampiric Blood](https://www.mace-compendium.com/spells/vampiric-blood/)
- [Sigil of Flame](https://www.mace-compendium.com/spells/sigil-of-flame/)

**Balanço acumulado:** 69 registros catalogados; 18 magias com metadados básicos comparados ao índice público oficial do D&D Beyond; 28 fichas distintas ajustadas nas fases documentadas. As 69 descrições ainda não foram validadas integralmente contra o texto licenciado. A divergência de progressão de Eye Beam continua aberta.

## Fase 11 — mobilidade, forma selvagem e marca

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `c01cab9adff685da99491ca2efea3fe517b80562`

Foram confrontadas quatro magias de mobilidade/controle com as transcrições independentes do Mace Compendium:

| Magia | Resultado |
|---|---|
| Feral Prowl | Forma Selvagem sem consumir uso, Invisibilidade e encerramento ao atacar, causar dano, conjurar magia ou retornar à forma natural: campos compatíveis. Sem alteração. |
| Roar of Ursoc | Forma Selvagem sem consumir uso e Desvantagem nos ataques contra alvos que não sejam o conjurador para criaturas que iniciem o turno a até 1,5 m: compatível. Sem alteração. |
| Fiery Brand | Teste de Sabedoria, 3d10 de fogo, maldição, Resistência do conjurador ao dano causado pelo alvo e repetição do teste ao fim dos turnos: compatível. Sem alteração. |
| Death Grip | Teste de Força, alvo visível e puxão até espaço desocupado a até 1,5 m: foi explicitado no texto PT-BR que o deslocamento ocorre em linha reta em direção ao conjurador. |

**Fontes secundárias consultadas:**
- [Feral Prowl](https://www.mace-compendium.com/spells/feral-prowl/)
- [Roar of Ursoc](https://www.mace-compendium.com/spells/roar-of-ursoc/)
- [Fiery Brand](https://www.mace-compendium.com/spells/fiery-brand/)
- [Death Grip](https://www.mace-compendium.com/spells/death-grip/)

As páginas são transcrições independentes, não o texto licenciado oficial. Não alterei alcance, alvo ou teste quando os campos já estavam corretos.

**Balanço acumulado atualizado:** 69 registros catalogados; 18 magias com metadados básicos comparados ao índice público oficial do D&D Beyond; 29 fichas distintas receberam pelo menos um ajuste mecânico/redacional nas fases documentadas; progressão de Eye Beam continua pendente de fonte licenciada. A auditoria integral das 69 magias continua em andamento.

## Fase 12 — conferência final das fichas restantes do 3º círculo

**Data:** 10 de dezembro de 2026  
**Commit do catálogo:** `42d3a6d131735c0925316899e77899f6bdfcae86`

Foram confrontadas sete fichas restantes do 3º círculo com as transcrições independentes consultadas:

| Magia | Resultado |
|---|---|
| Blistering Scales | Cinco escamas, +1 na CA, dano de 1d8 de fogo quando o alvo é atingido por ataque corpo a corpo e encerramento quando as escamas acabam: compatível. |
| Demon Spikes | +2 na CA e 10 de dano perfurante ao atacante corpo a corpo a até 1,5 m: compatível. |
| Flurry | Três projéteis, ataque mágico separado para cada um, 3d6 frio por acerto, condição Impedido em acerto crítico e um projétil adicional por espaço acima do 3º: compatível. |
| Guided Prayer | Reação quando fica Sangrando ou recebe dano enquanto já está Sangrando; cura 8d4 + modificador e Vantagem no próximo ataque: compatível. |
| Leeching Strike | Ação bônus depois de acertar ataque corpo a corpo ou desarmado; 3d8 necrótico adicional e cura de 3d4, com progressão correta: compatível. |
| Regrowth | O catálogo não informava que o alvo precisava estar visível. Campo de alvo e descrição agora especificam uma criatura que você possa ver dentro do alcance. |
| Remorseless Winter | A ficha atingia todas as criaturas na emanação. Agora apenas criaturas escolhidas pelo conjurador fazem o teste de Constituição e recebem o efeito de redução de deslocamento. |

**Fontes secundárias consultadas:**
- [Blistering Scales](https://www.mace-compendium.com/spells/blistering-scales/)
- [Demon Spikes](https://www.mace-compendium.com/spells/demon-spikes/)
- [Flurry](https://www.mace-compendium.com/spells/flurry/)
- [Guided Prayer](https://www.mace-compendium.com/spells/guided-prayer/)
- [Leeching Strike](https://www.mace-compendium.com/spells/leeching-strike/)
- [Regrowth](https://www.mace-compendium.com/spells/regrowth/)
- [Remorseless Winter](https://www.mace-compendium.com/spells/remorseless-winter/)

As sete fichas foram comparadas em nível, escola, classe, tempo, alcance, componentes, duração, gatilhos, alvos, dano/cura, testes e progressão disponível na transcrição. As referências continuam sendo independentes e não substituem o texto licenciado.

**Balanço acumulado:** 69 registros catalogados; 18 magias com metadados básicos comparados ao índice público oficial do D&D Beyond; 31 fichas distintas receberam pelo menos um ajuste mecânico/redacional nas fases documentadas. A divergência de progressão de Eye Beam continua sem solução por ausência de uma fonte primária licenciada acessível; a auditoria integral e a validação oficial das 69 magias ainda não estão concluídas.
 

## Fase 13 — conferência adicional de duas magias de 1º círculo

**Data:** 14 de dezembro de 2026  
**Escopo:** Nova Gélida (Frost Nova) e Golpe do Flagelo (Scourge Strike).

Duas fichas de 1º círculo foram comparadas com as descrições independentes do Mace Compendium e com os metadados identificados no inventário D&D Beyond. Os campos examinados foram círculo, escola, classe, tempo, alcance, componentes, duração, alvo/área, salvaguarda, dano, condição e progressão.

| Magia | Resultado da comparação |
|---|---|
| **Frost Nova / Nova Gélida** | A transcrição descreve uma emanação de 4,5 m centrada no conjurador, criaturas escolhidas, salvaguarda de Constituição, 2d6 de frio, condição Impedido até o fim do próximo turno em falha e metade do dano em sucesso. A progressão aumenta 1d6 por nível de espaço acima do 1º. O registro do catálogo contém esses mesmos campos; nenhuma alteração foi necessária. |
| **Scourge Strike / Golpe do Flagelo** | A transcrição descreve ação bônus imediatamente após acertar com arma corpo a corpo ou ataque desarmado, 2d6 necrótico adicional, salvaguarda de Constituição contra Envenenado por até 1 minuto, repetição do teste ao fim de cada turno e encerramento em sucesso. A progressão aumenta 1d6 por espaço acima do 1º. O registro do catálogo coincide; nenhuma alteração foi necessária. |

**Fontes secundárias consultadas:**
- [Frost Nova — D&D Compendium](https://www.mace-compendium.com/spells/frost-nova/)
- [Scourge Strike — D&D Compendium](https://www.mace-compendium.com/spells/scourge-strike/)

As páginas consultadas são transcrições independentes, não o texto licenciado de *D&D: World of Warcraft Gameplay Expansion*. A comparação não encerra a validação oficial dessas fichas nem da biblioteca como um todo. Os dois registros deixam de ser apenas títulos/níveis reconciliados e passam a ter comparação mecânica secundária documentada; não houve mudança no catálogo porque as fichas já coincidiam.

**Balanço:** 69 IDs permanecem catalogados; 18 magias tiveram metadados básicos comparados com índices públicos oficiais; 31 fichas distintas já tinham recebido ajustes nas fases anteriores; mais duas fichas de 1º círculo foram conferidas sem alteração nesta fase. A revisão integral das 69 magias e a confirmação com o texto licenciado continuam pendentes. A divergência de progressão de Eye Beam permanece aberta.
