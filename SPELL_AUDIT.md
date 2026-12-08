# Auditoria da biblioteca de magias

**Data:** 8 de dezembro de 2026  
**Código auditado:** `overlay/SpellLibrary.kt`  
**Versão do aplicativo:** EDM2.0 v1.96 / versionCode 97  
**Integração:** PR #3, commit `bc1ac2b1b6018427b7404677f451d8b7df0a7e46`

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

O helper `withVerifiedSupplementData()` substitui as 215 frases de classe por mapeamentos específicos: 94 registros com o prefixo interno `supp-xge-` usam listas por classe; os outros 121 IDs recebem mapeamentos específicos de suplemento. O prefixo é um identificador legado do catálogo, não uma prova isolada do livro de origem. A primeira revisão de fonte confirmou que 17 entradas desse grupo pertencem a *Elemental Evil Player's Companion* (EEPC), e o campo de fonte dessas entradas foi corrigido.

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
- Workflow **Build EDM2.0 APK #284**: **sucesso**.
- Compilação Kotlin e construção do APK assinado: sucesso.
- Verificação do APK e da assinatura: sucesso.
- Empacotamento e salvamento do APK e do projeto-fonte: sucesso.
- Não foi executado teste em dispositivo físico.

## 8. Próximas ações

1. Revisar individualmente classes, descrições e regras resumidas de cada magia contra as respectivas fontes.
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
