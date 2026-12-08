# Auditoria da biblioteca de magias

**Data:** 8 de dezembro de 2026  
**Código auditado:** `overlay/SpellLibrary.kt`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Objetivo:** contar magias por edição, identificar fontes oficiais ausentes e detectar nomes alternativos/duplicatas.

## 1. Contagem atual

A contagem abaixo considera as entradas estáticas da biblioteca após aplicar a normalização de nomes, os aliases e a função `deduplicateSpellEntries()` já existente no aplicativo.

| Edição | Declarações no código | Exibidas após deduplicação |
|---|---:|---:|
| D&D 5e (2014) | 535 | **485** |
| D&D 5.5e (2024) | 599 | **551** |
| Total por edição | 1.134 | **1.036** |

O total combinado conta uma magia compartilhada nas duas edições duas vezes, pois suas versões e regras são mantidas separadas. As quantidades não incluem magias personalizadas salvas localmente pelos usuários.

## 2. Duplicatas encontradas

A deduplicação atual já evita que as cópias apareçam repetidas na tela, mas muitas declarações redundantes ainda permanecem no arquivo-fonte.

- D&D 5e: 50 grupos de duplicatas; 50 declarações excedentes são ocultadas pela deduplicação.
- D&D 5.5e: 47 grupos de duplicatas; 48 declarações excedentes são ocultadas pela deduplicação.

Os grupos incluem repetições literais, aliases em português e diferenças de tradução, como *Portão/Portal*, *Eterealidade/Forma Etérea*, *Nuvem Mortífera/Névoa Mortal*, *Bola de Fogo Retardada/Bola de Fogo Adiável*, *Visão no Escuro/Visão Noturna* e outras.

**Importante:** a limpeza definitiva deve preservar a versão correta de cada edição e os campos mecânicos mais completos. Não basta apagar a entrada com o nome menos comum. Em particular, versões 2014 e 2024 com regras diferentes não podem ser fundidas entre si.

## 3. Conteúdo oficial de D&D Beyond Drops incorporado

A comparação por nome e identificador não encontrou nenhuma destas 15 magias em `SpellLibrary.kt`. São conteúdo oficial de D&D Beyond Drops, destinado ao conjunto de regras 2024/5.5e.

### Lançamento de maio de 2026 — 5 magias adaptadas de edições anteriores
- Astral Flood
- Buzzing Bee
- Insidious Rhythm
- Leomund's Lamentable Belaborment
- Sticks to Snakes

### Drop de junho de 2026 — 3 magias novas
- Searing Orb
- Tortoise Shell
- Void Star

### Drop de setembro de 2026 — 4 magias novas
- Conjure Tools
- Feign Interest
- Pinky Swear
- Quick Clothier

### Drop de dezembro de 2026 — 3 magias novas
- Bolster from Death
- Chilling Fog
- Conjure Vermin

**As 15 magias de DDB Drops foram incorporadas ao código** em `ddbDrops2026SpellBatch("5.5e")`. Cada uma recebeu nível, escola, tempo, alcance, componentes, duração, classes, resumo em português e os campos mecânicos aplicáveis. A versão de 5e 2014 não recebe essas entradas. A contagem do catálogo 5.5e passa de 551 para 566 após deduplicação.

Fontes:
- [Lançamento oficial de D&D Beyond Drops (maio de 2026)](https://www.dndbeyond.com/posts/2156-introducing-d-d-beyond-drops-a-growing-content)
- [Drop de junho de 2026](https://www.dndbeyond.com/posts/2188-d-d-beyonds-june-drop-new-monsters-spells-magic)
- [Drop de setembro de 2026](https://www.dndbeyond.com/posts/2242-d-d-beyonds-september-drop-magic-expanded-and)
- [Drop de dezembro de 2026](https://www.dndbeyond.com/posts/2288-d-d-beyonds-december-drop-treasures-of-baldurs)
- [Lista de magias de D&D Beyond Drops, organizada por edição](https://dnd2024.wikidot.com/spell:drops)

## 4. Suplementos oficiais recentes já representados no código

A auditoria confirmou entradas de:
- *Xanathar's Guide to Everything*
- *Tasha's Cauldron of Everything*
- *Explorer's Guide to Wildemount*
- *Fizban's Treasury of Dragons*
- *Guildmasters' Guide to Ravnica*
- *Acquisitions Incorporated*
- *Astral Adventurer's Guide*
- *The Book of Many Things*
- *Strixhaven: A Curriculum of Chaos*
- *Icewind Dale: Rime of the Frostmaiden*
- *Lost Laboratory of Kwalish*
- *Planescape: Sigil and the Outlands*
- *Arcana Unleashed* (33 entradas/revisões)
- *Forgotten Realms: Heroes of Faerûn* (19 entradas)
- *Eberron: Forge of the Artificer* (1 magia: *Homunculus Servant*)

A presença de entradas por fonte foi conferida no código; isso não significa que cada descrição ou lista de classes já tenha passado por revisão mecânica completa.

## 5. Expansão crossover que exige auditoria separada

*D&D: World of Warcraft Gameplay Expansion* foi anunciada oficialmente com **60+ magias novas** e lançamento amplo em novembro de 2026. A biblioteca atual não tem um catálogo próprio dessa expansão.

Por ser conteúdo crossover com uma lista extensa e identidade própria, esse pacote deve ser comparado em uma etapa separada. O número de magias que realmente acrescentará ao catálogo principal ainda não foi fechado: é necessário obter a lista completa e comparar nomes, aliases e regras para não somar magias já existentes nem misturar conteúdo de Azeroth ao catálogo-base por engano.

Fonte oficial: [D&D: World of Warcraft — visão geral da expansão](https://www.dndbeyond.com/posts/2205-everything-you-need-to-know-about-d-d-world-of).

## 6. Próximas ações

1. Incorporar as 15 magias de D&D Beyond Drops ao catálogo 5.5e, com traduções portuguesas, fonte, nível, escola, classes e campos mecânicos.
2. Revisar os 50 grupos de duplicatas 5e e os 47 grupos 5.5e, removendo as declarações redundantes da fonte sem perder dados.
3. Auditar separadamente as 60+ magias de *D&D: World of Warcraft*, registrar as que forem realmente novas e manter a origem crossover identificada.
4. Testar a deduplicação com acentos, nomes em inglês/português, aliases e diferenças entre as regras de 2014 e 2024.
5. Compilar e testar as duas bibliotecas no aplicativo.

## 7. Limites da contagem

Os números 485 e 551 descrevem o catálogo estático identificado no código e o comportamento do deduplicador atual. Não representam uma prova matemática de que cada livro oficial já foi completamente coberto, nem incluem conteúdos personalizados do usuário. A cobertura dos suplementos só deve ser declarada completa depois que cada fonte for comparada com uma lista de magias verificável.
