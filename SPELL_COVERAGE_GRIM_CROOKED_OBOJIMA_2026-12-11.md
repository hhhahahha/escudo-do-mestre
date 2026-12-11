# Auditoria nominal — Grim Hollow, The Crooked Moon e Obojima
Data: 11 de dezembro de 2026

Branch auditada: validation/supplement-audit-current-2026-12-09
Arquivo confrontado: overlay/SpellLibrary.kt

## Resultado executivo

| Fonte | Quantidade anunciada | Títulos identificados no índice consultado | Correspondências confirmadas no catálogo | Ausências prováveis |
|---|---:|---:|---:|---:|
| Grim Hollow: Player's Guide | 102 | 91 magias + 10 Shadowsteel Curses = 101 | 0 | 101 identificadas; 1 título anunciado ainda não localizado |
| The Crooked Moon Part One | 40 | 40 | 0 | 40 |
| Obojima: Tales from the Tall Grass | 50 | 50 | 0 | 50 |

**191 títulos de magias foram localizados e comparados: 91 magias comuns e 10 Shadowsteel Curses de Grim Hollow, mais 40 de The Crooked Moon e 50 de Obojima.** O D&D Beyond classifica Shadowsteel Curses como um novo tipo de magia e as identifica com a tag Curse; portanto, elas pertencem à biblioteca de magias, com essa categoria preservada. Há três colisões de nome/trecho que não devem ser confundidas com cobertura: Tremor (o catálogo tem Earth Tremor, de outra fonte), Summon Plant (o catálogo contém uma variante de Arcana Unleashed) e Gift (aparece apenas em Gift of Alacrity/Gift of Gab). Essas colisões exigem comparação mecânica e de fonte antes de qualquer deduplicação.

Grim Hollow apresenta divergência documental: a página oficial de suporte e a página de produto do D&D Beyond anunciam 102 magias, mas o índice de capítulo acessível apresenta 91 entradas de magia e 10 Shadowsteel Curses. O 102º título não foi identificado na lista acessível; permanece pendente de conferência com o compêndio completo da publicação. A auditoria não inventa nem presume qual seria esse título.

## Critério de comparação

- Pesquisa de nomes originais em inglês, sem distinção de maiúsculas/minúsculas e ignorando acentos/pontuação.
- Conferência adicional de IDs e aliases existentes no arquivo do catálogo.
- Uma correspondência por nome não prova que a magia seja a mesma regra. Quando uma palavra aparece apenas dentro de outro título, ou a magia pertence a outra fonte, ela não é contada como coberta.
- O resultado desta etapa é de **cobertura de títulos**, não de revisão mecânica, componentes, classes, progressão, tradução ou implementação.

## 1. Grim Hollow: Player's Guide

A página oficial do D&D Beyond anuncia 102 novas magias e informa que as Sangromancy spells e Shadowsteel curses recebem tags próprias. A lista de capítulo acessível enumera as seguintes 91 magias comuns:

### Magias comuns — 91 títulos

**Truques (6):** Calling Card; Frightful Start; Holy Word; Hunter Sense; Illusory Instrument; Preserve.

**1º círculo (18):** Arcane Aegis; Assisted Aim; Binding Pledge; Bloodbane Rune; Blood Rush; Boil Blood; Consumption; Creeping Touch; Crimson Lash; Ghost Light; Intaglio; Neutralize Aura; Shroud Blood; Somnolence; Thorn Armor; Tremor; Vampiric Claws; Vibrating Humors.

**2º círculo (15):** Bloat; Bloodletter; Blood Wisp; Dazing Blast; Enspelled Armament; Fiend Flesh; Life Tether; Overgrow; Sanguine Shield; Seal Spellcasting; Sense Lifeblood; Summon Plant; Theft of Vitae; Wilting Smite; Wrack.

**3º círculo (14):** Blood Bond; Call the Rabid Beast; Conjure Plants; Elemental Exhalation; Emmeline's Essence Infusion; Extract Iron; Flash Fever; Maelfa's Quickened Class; Mirror Spell; Reanimate; Sanguine Poppet; Serpent Tongue; Suffocate; Summon Sea Spirit.

**4º círculo (8):** Circle of Scarlet; Consume Mind; Dark Sacrament; Primordial Power; Ride the Lightning; Shared Judgement; Supernal Smite; Viscous Sheath.

**5º círculo (8):** Greater Animate Dead; Incite Riot; Investiture of Venom; Little Death; Magic Mirror; Mortality; Spirit Swarm; Splattering Smite.

**6º círculo (7):** Blood Tide; Chains of Beleth; Crown of Radiance; Earth Worm; Heartseeker; Melting Curse; Weave Numen.

**7º círculo (5):** Arboreal Curse; Burst Forth; Fleshcrawl; Power Word Maim; Sanguine Fusillade.

**8º círculo (6):** Creeping Death; Flense; Lifesink; Red Rain; Undead Enthrallment; Wall of Gloom.

**9º círculo (4):** Perfection; Phoenix Flames; Steal Immortality; Wipe Face.

### Shadowsteel Curses — 10 títulos

Curse of Conceited Obsession; Curse of Crushing Sensation; Curse of Damned Aging; Curse of Fastidious Pride; Curse of Foul Blight; Curse of Ill-Fated Fortune; Curse of Insatiable Greed; Curse of Lost Sentiment; Curse of Ravenous Hunger; Curse of Uncontrollable Wrath.

### Resultado no catálogo

- 0 registros confirmados com fonte Grim Hollow.
- 101 títulos do índice acessível não foram encontrados como registros desta fonte.
- Tremor não foi considerado correspondência: o catálogo contém Earth Tremor, uma magia diferente.
- Summon Plant existe sob o ID da versão Arcana Unleashed. A origem e as regras são diferentes; não assumir que cobre a versão Grim Hollow.
- 1 título adicional anunciado pelo D&D Beyond ainda precisa ser localizado no índice completo ou confirmado como divergência de contagem.

Fontes:
- D&D Beyond — suporte oficial, anúncio de 102 magias e tags de Sangromancy/Shadowsteel Curse: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/228644-grim-hollow-players-guide-issues-and-support
- D&D Beyond Marketplace — página oficial do Grim Hollow Player's Guide: https://marketplace.dndbeyond.com/category/DBCMZU4R2
- D&D Beyond — índice oficial do capítulo 7 (lista Spell List, Spells e Shadowsteel Curses): https://www.dndbeyond.com/sources/dnd/ghpg
- Cópia acessível do capítulo 7 usada apenas para extrair títulos e conferir a discrepância da contagem: https://www.scribd.com/document/1039917141/Chapter-7-Spells-Curses-Grim-Hollow-Player-s-Guide-Dungeons-Dragons-Sources-D-D-Beyond

## 2. The Crooked Moon Part One: Player Options & Campaign Setting

O suporte oficial do D&D Beyond confirma 40 magias novas. A lista nominal extraída do índice do capítulo totaliza 40 títulos:

Ancestral Communion; Blood Bolt; Blood Sacrifice; Buried Alive; Call of the Wild; Captivate Undead; Chain of Conviction; Chorus of the Lost; Consuming Pyre; Creeping Rot; Crimson Harvest; Crooked Ward; Culling Sickle; Cursed Cacophony; Devil's Due; Dissolution; Eye Burn; Field of Reaping; Ghastly Charge; Harvest Moonglow; Harrowing Ballad; Hungering Blade; Intrusive Despair; Isolation; Lucky Charm; Martyr; Mirrored Agony; Mist of Mourning; Murder of Crows; Mysterious Presence; Puppet Master; Sacrificial Siphon; Sanguine Secrets; Sanctum of the Flock; Sanctum of the Shepherd; Scarlet Dawn; Shadow Drain; Summer Winds; Unraveling Whisper; Veil of the Reaper.

### Resultado no catálogo

- 0 de 40 títulos encontrados como registros de The Crooked Moon.
- 40 títulos permanecem como ausências prováveis.
- O editor disponibiliza versões 2014 e 2024 do livro. A próxima fase deve comparar as duas versões pelo texto mecânico; não duplicar automaticamente 40 magias se uma versão apenas atualizar redação/metadados, mas também não fundir versões que tenham alterações reais.

Fontes:
- D&D Beyond — suporte oficial, confirmação de 40 magias: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/225155-the-crooked-moon-part-one-player-options-campaign
- Avantris Entertainment — página do produto que também confirma 40 magias: https://avantris.com/collections/the-crooked-moon
- Índice acessível do livro, usado para transcrever os títulos: https://www.scribd.com/document/874349112/The-Crooked-Moon-Player-PDF-2024-v1-1
- Índice do livro em formato flipbook: https://anyflip.com/xlrsn/rkya/basic/51-83

## 3. Obojima: Tales from the Tall Grass

O D&D Beyond confirma 50 magias novas. A lista nominal do livro consultada para comparação contém 50 títulos únicos:

Jolt; Resilient Friendship; Retrieve; Root Grab; Task; Armament; Bubble Lift; Duplicate; Forest Guard; Gift; Pacify Person; Sand Structure; Sprout Foliage; Summon Vehicle; Water Bullet; Whelm Weapon; At Your Side; Beast Transmutation; Control Animal; Counterspy; Ember Belly; Monkey's Grasp; Mushroom Ballista; Obscure Object; Pillar of Force; Rageful Nimbus; Spell Signature; Swallow Magic; Shared Vision; Switched Form; Transparency; Wind Sprint; Butterfly Storm; Conjure Ocean; Dara Blocks; Light Snare; Plummet; Pogmo's Pot; Vegetable Blade; Pacify Monster; Storm Stallion; Create Spirit Train Stop; Festival King; Mass Levitate; Origami Bird Swarm; Submerge; Summon Jack-o'-Lantern; Tamh Gon's Fiery Festival Feast; Crustacean Form; Divine Arrow.

### Resultado no catálogo

- 0 registros confirmados como pertencentes à fonte Obojima.
- 50 títulos permanecem como ausências prováveis.
- Gift aparece somente como parte de títulos de outras fontes (Gift of Alacrity e Gift of Gab); não é uma correspondência válida para a magia isolada Gift de Obojima.
- O livro original foi lançado para regras 2014 e o D&D Beyond informa compatibilidade com os livros básicos 2024. A inclusão deve preservar a fonte original e verificar se há alterações específicas na versão adaptada.

Fontes:
- D&D Beyond — suporte oficial, confirmação de 50 magias: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/217697-obojima-tales-from-the-tall-grass-issues-and
- D&D Beyond — página oficial do livro: https://www.dndbeyond.com/sources/dnd/ottg
- D&D Beyond — artigo com exemplos de magias e confirmação do total de 50: https://www.dndbeyond.com/posts/1938-from-the-island-character-options-from-obojima
- Página oficial da editora confirmando 50 novas magias: https://obojima.com/collections/obojima-tales-from-the-tall-grass
- Índice público de magias da edição 2024 usado para transcrever os títulos e verificar o conjunto: https://anyflip.com/dexhd/qfnf/basic/101-150

## 4. Totais deste lote

- Magias comuns de Grim Hollow identificadas: 91.
- Shadowsteel Curses identificadas separadamente: 10.
- The Crooked Moon identificadas: 40.
- Obojima identificadas: 50.
- Total de títulos de magias nominalmente comparados: 191.
- Shadowsteel Curses: 10, classificadas como magias com tag Curse pelo D&D Beyond.
- Correspondências confirmadas no catálogo para essas fontes: 0.
- Ausências prováveis entre os títulos de magias identificados: 191.
- Discrepância de fonte pendente: Grim Hollow anuncia 102 magias, mas o índice acessível apresenta 91 magias comuns + 10 Shadowsteel Curses = 101; falta identificar um título.

Os totais não equivalem a 191 entradas novas definitivas. Reimpressões, variantes de edição e colisões de nome devem ser resolvidas na conferência mecânica.

## 5. Próxima etapa

1. Reconciliar o 102º título de Grim Hollow usando a lista integral da publicação.
2. Obter/verificar os dados de origem e a versão de cada livro.
3. Inserir as magias ausentes em lotes por fonte, com IDs próprios, nomes PT-BR, nomes originais, classe, círculo, escola, tempo, alcance, componentes, duração, descrição, regras, dano/salvaguarda/ataque e progressão quando aplicáveis.
4. Manter 2014 e 2024 separados quando suas regras diferirem.
5. Adicionar testes de CI para cobertura e unicidade dos novos IDs.

**Nenhum registro de magia foi modificado nesta auditoria.** Este arquivo documenta as lacunas nominais; as inclusões mecânicas devem acontecer em commits separados e ser validadas pela CI.


## 6. Bloqueio para a importação mecânica — 11 de dezembro de 2026

A lista de títulos não fornece conteúdo suficiente para cadastrar fichas completas. Não foram encontrados arquivos desses capítulos anexados ao Projeto/Library; as páginas públicas oficiais consultadas confirmam a existência dos capítulos e/ou a contagem de magias, mas não expõem publicamente o texto integral das fichas. Cópias de terceiros não serão usadas como substituto de uma fonte licenciada.

**Nenhuma magia desses três livros foi adicionada ao código nesta rodada.** Para concluir a importação com precisão, é necessário disponibilizar os capítulos de magias em PDF/exportação ou imagens legíveis das páginas do material adquirido pelo usuário.

Campos a conferir em cada entrada: círculo, escola, tempo de conjuração, alcance, componentes (incluindo preço/consumo), duração/concentração, classes, área, dano/cura, salvaguarda/ataque, efeitos, condições, exceções e progressão em espaços superiores.

Regra de classificação:
- Grim Hollow: incluir as 10 Shadowsteel Curses na biblioteca de magias, preservando a tag/categoria Curse. O D&D Beyond as classifica como um novo tipo de magia. Identificar o título que falta na contagem anunciada antes de fechar a cobertura.
- The Crooked Moon: registrar a edição efetivamente fornecida; não presumir que versões 2014 e 2024 sejam mecanicamente idênticas.
- Obojima: usar a fonte *Tales from the Tall Grass*; não misturar com *Tales from Yatamon*, publicação distinta.

A importação deve ocorrer em commits por fonte, com IDs estáveis e assertions de cobertura/duplicidade no workflow.

## 7. Pesquisa complementar em fontes oficiais — 11 de dezembro de 2026

Esta seção complementa a auditoria nominal. Ela separa o que foi confirmado em páginas oficiais do que continua sendo apenas uma lista de títulos ou uma informação mecânica ainda não acessível publicamente.

### Grim Hollow: Player's Guide

- O índice oficial de magias do D&D Beyond, filtrado pela fonte 207, distribui o resultado por seis páginas e atualmente expõe **101 registros** associados ao livro. As linhas públicas mostram círculo, nome, escola, componentes, tempo, duração, alcance/área e, quando aplicável, salvaguarda, ataque ou tipo de efeito. A listagem inclui as dez Shadowsteel Curses como magias.
- A página oficial de suporte do D&D Beyond continua anunciando **102 magias novas** e afirma que as Shadowsteel Curses são um novo tipo de magia/tag `Curse`; a documentação de suporte também menciona a tag `Sangromancy` para magias de sangromancia.
- Portanto, a divergência não foi resolvida: o catálogo público de magias mostra 101 registros, enquanto o suporte anuncia 102. O 102º registro não deve ser inventado nem presumido.
- As páginas individuais dos registros redirecionam para o Marketplace por restrição etária/acesso ao conteúdo. O índice público não mostra classes nem o texto mecânico completo. Os metadados visíveis são úteis para preparar a importação, mas não bastam para completar as fichas da biblioteca.

Fontes oficiais:
- Índice de magias filtrado por Grim Hollow: https://www.dndbeyond.com/spells?filter-partnered-content=t&filter-source=207
- Suporte oficial, total anunciado e classificação das Shadowsteel Curses: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/228644-grim-hollow-players-guide-issues-and-support
- Página oficial do livro: https://marketplace.dndbeyond.com/category/DBCMZU4R2

### The Crooked Moon Part One

- A página oficial de fontes do D&D Beyond confirma o capítulo 7, com Spell Lists e Spell Descriptions.
- O suporte oficial confirma **40 magias novas**.
- Correção mecânica importante: `Cursed Cacophony` tem alcance **Special**. O suporte explica que o campo não é suportado pelo D&D Beyond e aparece como `Unlimited` na ficha da plataforma. A biblioteca deve registrar `Special`, não copiar a limitação de exibição do D&D Beyond.
- O catálogo público da fonte direciona as seções de magias ao Marketplace, sem expor os textos completos nesta sessão. A editora disponibiliza o material com opções de regras 2014 e 2024; as versões devem ser comparadas e só separadas quando houver diferença mecânica real.

Fontes oficiais:
- Conteúdo oficial do livro: https://www.dndbeyond.com/sources/dnd/tcmp1
- Suporte oficial, 40 magias e exceção de `Cursed Cacophony`: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/225155-the-crooked-moon-part-one-player-options-campaign
- Editora/produto: https://avantris.com/collections/the-crooked-moon

### Obojima: Tales from the Tall Grass

- O índice oficial do D&D Beyond confirma a seção de magias, as listas separadas por oito classes (Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo e Mago) e a seção Spell Descriptions.
- D&D Beyond e a editora confirmam **50 magias novas**. A página oficial da editora também oferece o baralho oficial de 50 magias.
- O artigo oficial do D&D Beyond fornece exemplos resumidos de seis magias: `Bubble Lift`, `Create Spirit Train Stop`, `Jolt`, `Rageful Nimbus`, `Sprout Foliage` e `Summon Jack-o'-Lantern`. Esses exemplos confirmam conceitos gerais, mas não contêm todos os campos mecânicos necessários para importar fichas completas.
- Não misturar com *Obojima: Tales from Yatamon*, lançamento distinto.

Fontes oficiais:
- Conteúdo oficial do livro: https://www.dndbeyond.com/sources/dnd/ottg
- Página oficial do produto e total de 50 magias: https://marketplace.dndbeyond.com/rulebooks/DBRVOJLXV
- Artigo oficial com seis exemplos de magias: https://www.dndbeyond.com/posts/1938-from-the-island-character-options-from-obojima
- Loja oficial da editora: https://obojima.com/collections/obojima-tales-from-the-tall-grass

### Decisão de implementação

A pesquisa oficial melhorou a confirmação de contagem e de alguns metadados, mas ainda não expõe classes e regras completas suficientes para cadastrar com qualidade as 191 fichas. **A `SpellLibrary.kt` permanece sem novos registros destas três fontes nesta rodada.** Não preencher campos mecânicos com valores inferidos, não usar `Unlimited` em lugar de `Special` para `Cursed Cacophony`, não criar o 102º título de Grim Hollow por suposição e não tratar os seis exemplos promocionais de Obojima como fichas completas.

A próxima execução técnica deve importar apenas registros para os quais os campos estruturais e as regras necessárias estejam realmente verificáveis; os demais permanecem como pendências de fonte, sem placeholders.


## Errata de implementação — 11 de dezembro de 2026

Uma reinspeção direta do conteúdo integral de `overlay/SpellLibrary.kt` nesta branch corrigiu uma afirmação incorreta do relatório narrativo de pesquisa: **não foram encontrados placeholders, stubs ou registros de Grim Hollow, The Crooked Moon ou Obojima no código**. A comparação exata dos 191 títulos com as strings do catálogo não encontrou fichas dessas fontes. As quatro coincidências lexicais não são correspondências válidas: `Tremor` ocorre dentro de `Earth Tremor` (Xanathar), `Summon Plant` é o registro de **Arcana Unleashed**, `Gift` aparece apenas dentro de `Gift of Alacrity`/`Gift of Gab`, e `Duplicate` aparece no nome do helper de deduplicação do Kotlin, não como magia. Nenhuma dessas entradas deve ser apagada.

Consequência: **nenhuma magia foi apagada**, porque não havia registros dessas três fontes a remover. Também não foram criados novos registros. As fichas continuam pendentes de acesso às descrições mecânicas completas. As contagens nominais deste documento representam títulos identificados em índices, não fichas importadas. Não converter títulos, metadados parciais ou aliases provisórios em registros jogáveis.
