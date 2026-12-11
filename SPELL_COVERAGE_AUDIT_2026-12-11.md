# Auditoria de cobertura de magias — 11 de dezembro de 2026

**Repositório:** `hhhahahha/escudo-do-mestre`  
**Branch auditada:** `validation/supplement-audit-current-2026-12-09`  
**Head consultado:** `c13a9fcf81981d70181195ee2080aca4dd324164`  
**Arquivo do catálogo:** `overlay/SpellLibrary.kt`

## 1. Objetivo e limites

Esta é uma auditoria de **cobertura por fonte**. Ela procura livros e pacotes de conteúdo com magias anunciadas pelo próprio D&D Beyond e verifica se a fonte ou títulos representativos aparecem no catálogo atual.

A auditoria não altera fichas nem adiciona magias. Uma ausência de fonte é tratada como lacuna provável e exige conferência dos títulos individuais antes da inclusão. Reimpressões e versões 2014/2024 devem continuar separadas quando houver mudança de regra.

O escopo inclui conteúdo oficial e conteúdo de parceiros disponível no ecossistema D&D Beyond. Isso é coerente com a presença de suplementos parceiros já incorporados ao projeto, como *D&D: World of Warcraft Gameplay Expansion*. Se a biblioteca final tiver de incluir apenas livros publicados pela Wizards of the Coast, os parceiros deverão ser identificados como um pacote opcional separado.

## 2. Resultado principal

O quadro de tarefas da branch registra **1.022 declarações de magia com IDs únicos**. A auditoria do catálogo encontrou fontes parceiras importantes que não aparecem em `overlay/SpellLibrary.kt`, seja pelo nome da fonte, seja por títulos representativos pesquisados.

As contagens abaixo vêm de páginas de produto ou tópicos de suporte do próprio D&D Beyond. Elas indicam o volume anunciado por fonte, **não** a quantidade de magias únicas que necessariamente precisará ser criada: há possíveis reimpressões, variantes e sobreposições entre livros.

| Fonte ausente do catálogo atual | Magias anunciadas | Situação |
|---|---:|---|
| *Grim Hollow: Player's Guide* | 102 | Lacuna provável; fonte e título não localizados no catálogo |
| *The Crooked Moon Part One* | 40 | Lacuna provável; fonte e título não localizados |
| *Obojima: Tales from the Tall Grass* | 50 | Lacuna provável; publicação original para regras 2014 |
| *Heliana's Guide to Monster Hunting: Part 1* | 30 | Lacuna provável |
| *Heliana's Guide to Monster Hunting: Part 2* | mais de 55 | Lacuna provável |
| *Northlands Worldbook* | 78 | Lacuna provável |
| *Valda's Spire of Secrets: Player Pack* | 15 | Lacuna provável |
| *Valda's Spire of Secrets Player Pack 2* | 21 | Lacuna provável |
| *Monsters of Drakkenheim* | 16 | Lacuna provável; algumas magias são originárias de *Sebastian Crowe's Guide to Drakkenheim* |
| *Steinhardt's Guide to the Eldritch Hunt Player Pack* | 16 | Lacuna provável |
| *The Magus Class* | 33 | Lacuna provável |
| *The Warlord Class: KibblesTasty* | 2 | Lacuna provável |
| *Exploring Eberron* | 4 | Lacuna provável |

**Subtotal mínimo por fonte: 463 entradas anunciadas.** Esse total usa 56 como piso conservador para “mais de 55” de Heliana Parte 2. Não é um total de IDs únicos: precisa ser deduplicado por título, fonte e edição. O catálogo pode conter alguma magia comum a esses livros sob outra fonte, o que só será resolvido pela comparação nominal.

Referências oficiais do D&D Beyond:

- [Grim Hollow — 102 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/228644-grim-hollow-players-guide-issues-and-support)
- [The Crooked Moon — 40 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/225155-the-crooked-moon-part-one-player-options-campaign)
- [Obojima: Tales from the Tall Grass — 50 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/217697-obojima-tales-from-the-tall-grass-issues-and)
- [Heliana Parte 1 — 30 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/216899-helianas-guide-to-monster-hunting-part-1-issues)
- [Heliana Parte 2 — mais de 55 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/237626-helianas-guide-to-monster-hunting-part-2-issues)
- [Northlands Worldbook — 78 magias](https://marketplace.dndbeyond.com/settings/DB86Q6I93)
- [Valda's Player Pack — 15 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/218520-valdas-spire-of-secrets-player-pack-issues-and)
- [Valda's Player Pack 2 — 21 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/242068-valdas-spire-of-secrets-player-pack-2-issues)
- [Monsters of Drakkenheim — 16 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/223788-monsters-of-drakkenheim-issues-and-support-thread)
- [Steinhardt — 16 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/241554-steinhardts-guide-to-the-eldritch-hunt-player-pack)
- [The Magus Class — 33 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/244760-the-magus-class-issues-and-support-thread)
- [Warlord — 2 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/246819-the-warlord-class-kibblestasty-issues-and-support)
- [Exploring Eberron — 4 magias](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/235551-exploring-eberron-2024-issues-and-support-thread)

## 3. Outras fontes que precisam de inventário nominal

### Obojima: Tales from Yatamon

O livro 5.5e possui uma seção própria de magias no capítulo de opções de personagem. O tópico oficial de suporte confirma que essa publicação traz uma coleção de magias, mas não publica o número total. O tópico também esclarece que a publicação Yatamon **não inclui** o conteúdo 5.5e de *Tales from the Tall Grass*. Portanto, são duas fontes separadas e não se deve tratar a segunda como automaticamente convertida para 2024.

- [Sumário oficial de Obojima: Tales from Yatamon](https://www.dndbeyond.com/sources/dnd/otfy)
- [Suporte oficial de Obojima: Tales from Yatamon](https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/245723-obojima-tales-from-yatamon-issues-support)

**Ação necessária:** abrir a seção de magias, levantar todos os títulos, contar e comparar com o catálogo. Não atribuir uma contagem até essa extração.

### Frontiers of Eberron: Quickstone

O sumário oficial apresenta sete registros na seção “New and Revised Spells”:

- Absorb Elements
- Earthbind
- Earth Tremor
- Gray Gaze
- Magecraft
- Mold Earth
- Orien Step

Cinco desses nomes são reimpressões ou revisões de magias que já podem existir em outras fontes/edições. Gray Gaze e Orien Step são candidatos claros a registros novos; Magecraft também exige conferência como entrada própria de *Exploring Eberron*. A decisão final deve ser feita por comparação mecânica, não apenas por nome.

- [Sumário oficial de Quickstone](https://www.dndbeyond.com/sources/dnd/foeq)

## 4. Fontes já cobertas ou cuja contagem foi reconciliada

- *D&D: World of Warcraft Gameplay Expansion*: o quadro atual registra 69 magias adicionadas como IDs próprios `supp-wow-*`. A auditoria específica do projeto já foi registrada.
- *Arcana Unleashed*: o D&D Beyond anuncia 33 magias novas e revisadas. O catálogo possui 33 IDs `supp-au-*`; a contagem está alinhada e não deve ser tratada como 34.
- Os suplementos já auditados no projeto, como Tasha, Wildemount, Fizban, Acquisitions Incorporated, Strixhaven, The Book of Many Things, Arcana Unleashed, Forgotten Realms: Heroes of Faerûn e Eberron: Forge of the Artificer, permanecem no inventário existente. A presença dessas fontes não substitui a verificação individual das listas e das variantes.

## 5. Lista de acompanhamento futuro

*Herbarium* aparece no calendário oficial do D&D Beyond para **15 de dezembro de 2026** e anuncia novas magias de inspiração ocultista. Em 11 de dezembro, ainda é um lançamento futuro, portanto não entra como falta atual. Deve ser auditado após a publicação.

- [Calendário oficial de conteúdo parceiro do 4º trimestre de 2026](https://www.dndbeyond.com/posts/2235-q4-2026-partnered-content-release-schedule)

## 6. Pontos de controle encontrados no próprio repositório

1. O arquivo `TASKS.md` da branch registra 1.022 IDs únicos, enquanto a descrição atual da PR #30 e partes de `PROJECT_STATUS.md` ainda citam 953. A documentação está defasada e precisa ser sincronizada.
2. O total de 1.022 não prova cobertura integral. Há fontes inteiras com dezenas de magias anunciadas que não estão identificadas no arquivo de catálogo.
3. O sumário de Quickstone e o de Yatamon precisam de extração nominal, não apenas contagem.
4. Não se deve fundir automaticamente registros entre 2014 e 2024 ou variantes de fontes diferentes.
5. Esta etapa é uma auditoria de cobertura de fontes. A revisão mecânica, os componentes, as classes, a progressão e os testes funcionais pertencem às etapas seguintes.

## 7. Próxima ordem recomendada

1. Extrair listas completas de títulos das fontes da tabela, começando por fontes com inventário oficial facilmente verificável.
2. Comparar cada título com os nomes em inglês, nomes PT-BR, aliases e IDs atuais.
3. Marcar cada caso como: já existe e está correto; existe como reimpressão/variante; falta cadastrar; fonte não confirmada.
4. Só então criar os IDs que realmente faltam, preservando diferenças 2014/2024.
5. Atualizar os totais e a documentação da PR após a conferência.

**Conclusão:** a etapa 1 encontrou lacunas suficientes para impedir que a biblioteca seja declarada completa. O próximo trabalho é montar a matriz título por título para as fontes acima; não adicionar centenas de entradas às cegas.
