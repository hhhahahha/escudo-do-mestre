# Auditoria da biblioteca de magias

**Data:** 8 de dezembro de 2026  
**Código auditado:** `overlay/SpellLibrary.kt`  
**Versão-base do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Branch da atualização de dados:** `audit/spell-data-completion-dec-2026`

## 1. Contagem após as alterações da branch

| Edição | Declarações no código | Únicas após deduplicação |
|---|---:|---:|
| D&D 5e (2014) | 535 | **485** |
| D&D 5.5e (2024) | 614 | **566** |
| Total por edição | 1.149 | **1.051** |

A contagem total mantém as versões de 2014 e 2024 separadas. As 15 magias de D&D Beyond Drops foram adicionadas somente à 5.5e. Magias personalizadas salvas localmente não fazem parte desses números.

## 2. Duplicatas ainda presentes no código-fonte

A deduplicação de execução impede que as cópias apareçam repetidas na interface, mas as declarações redundantes ainda não foram apagadas do Kotlin.

- D&D 5e: 50 grupos de duplicatas e 50 declarações excedentes.
- D&D 5.5e: 47 grupos de duplicatas e 48 declarações excedentes.

Os grupos incluem nomes alternativos, traduções e grafias diferentes, como *Portão/Portal*, *Eterealidade/Forma Etérea*, *Nuvem Mortífera/Névoa Mortal*, *Bola de Fogo Retardada/Bola de Fogo Adiável* e *Visão no Escuro/Visão Noturna*.

A limpeza continua pendente. Não se deve fundir versões 2014 e 2024 quando as regras forem diferentes, nem remover cópias antes de preservar a descrição e os campos mecânicos mais completos.

## 3. D&D Beyond Drops incorporadas à 5.5e

As 15 magias abaixo foram adicionadas em `ddbDrops2026SpellBatch("5.5e")`. Cada entrada contém seus dados básicos de cadastro e os campos mecânicos aplicáveis.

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

Fontes de anúncio oficiais:
- [D&D Beyond Drops: anúncio e primeiros conteúdos](https://www.dndbeyond.com/posts/2156-introducing-d-d-beyond-drops-a-growing-content)
- [Drop de junho de 2026](https://www.dndbeyond.com/posts/2188-d-d-beyonds-june-drop-new-monsters-spells-magic)
- [Drop de setembro de 2026](https://www.dndbeyond.com/posts/2242-d-d-beyonds-september-drop-magic-expanded-and)
- [Drop de dezembro de 2026](https://www.dndbeyond.com/posts/2288-d-d-beyonds-december-drop-treasures-of-baldurs)
- [Lista de magias de D&D Beyond Drops](https://dnd2024.wikidot.com/spell:drops)

## 4. Campos de classe e níveis superiores

A varredura inicial encontrou:

- **215 entradas** com o texto provisório “Conforme a lista de classes da fonte oficial”.
- **92 entradas** com a instrução genérica “O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte”.

A branch adiciona `withVerifiedSupplementData()` para substituir os 215 marcadores de classe por mapeamentos específicos: 94 registros de Xanathar's Guide to Everything usam listas por classe; os outros 121 IDs recebem mapeamentos explícitos por suplemento. Esses mapeamentos precisam continuar vinculados ao identificador da magia, e não a comparações aproximadas do nome.

As 92 instruções genéricas de níveis superiores também recebem regras individualizadas no mapa `verifiedSupplementUpcasting`. As progressões cobrem aumentos de dano, alvos adicionais, alcance, capacidade de invocações e outros efeitos definidos pelas magias. Quando uma magia não tem progressão, o campo permanece ausente em vez de exibir uma instrução vazia.

Esta correção remove os marcadores genéricos do resultado exibido, mas não substitui uma revisão editorial de cada parágrafo e de cada mapeamento de classe contra o livro original.

## 5. Magias destacadas nas capturas e correções relacionadas

- **Vazio Voraz** corresponde a *Ravenous Void*, de *Explorer's Guide to Wildemount*. Não é *Void Star*, que é uma magia diferente de D&D Beyond Drops.
- **Transferência de Vida** corresponde a *Life Transference*, de *Xanathar's Guide to Everything*: o conjurador sofre 4d8 de dano necrótico não redutível e o alvo recupera o dobro do dano sofrido. O dano ao conjurador aumenta em 1d8 por espaço acima do 3º.
- **Torre de Galder** corresponde a *Galder's Tower*, de *Lost Laboratory of Kwalish*. O resumo foi ampliado com estrutura, espaços, encerramento e condição de permanência.
- *Galder's Speedy Courier* recebeu informações sobre o componente material consumido e as condições de entrega.
- Foram adicionadas correções de errata de *Xanathar's Guide to Everything* para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.

## 6. Outras fontes oficiais e limite da cobertura

O código contém magias de:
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
- *Arcana Unleashed* (2026)
- *Forgotten Realms: Heroes of Faerûn* (2025)
- *Eberron: Forge of the Artificer* (2025)

A presença de registros por fonte não prova que a cobertura do livro esteja completa nem que todos os resumos estejam editorialmente perfeitos.

A expansão crossover *D&D: World of Warcraft Gameplay Expansion* anuncia 60+ magias. Essa lista precisa ser obtida e comparada separadamente antes de adicionar conteúdo ao catálogo, para evitar duplicatas e preservar a identidade do material crossover.

## 7. Próximas ações

1. Remover as declarações redundantes na fonte Kotlin: 50 excedentes na 5e e 48 na 5.5e, preservando dados mais completos e diferenças de edição.
2. Revisar individualmente classes e regras resumidas dos suplementos contra as fontes originais, inclusive os 15 Drops adicionados.
3. Auditar separadamente as magias de *D&D: World of Warcraft*.
4. Testar aliases, acentos, nomes localizados e diferenças 2014/2024.
5. Compilar, testar a interface e conferir APK/ZIP em dispositivo ou emulador.

## 8. Limites

A contagem 485/566 descreve o catálogo estático após a deduplicação atual. Não prova que todos os suplementos oficiais tenham sido cobertos. Os textos em português são resumos mecânicos próprios, não transcrições integrais dos livros. A atualização desta branch ainda precisa passar pela compilação CI e revisão editorial antes de ser tratada como release pronta.


## Correção individual — Devastação Temporal (10 de dezembro de 2026)

A revisão da regra de *Time Ravage* identificou que o resumo mecânico mencionava apenas *Restauração Maior* de 9º círculo como forma de reverter o envelhecimento. A regra da fonte também permite que *Desejo* encerre os efeitos e restaure a idade anterior do alvo. O campo mecânico foi corrigido e uma assertion específica foi adicionada ao workflow para impedir que essa condição seja omitida novamente. A validação automatizada desta alteração ainda precisa ser executada.
