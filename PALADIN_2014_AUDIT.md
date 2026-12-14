# Auditoria da lista de magias do Paladino — D&D 5e (2014)

**Data:** 11 de dezembro de 2026  
**Branch de reconciliação:** `audit/library-followups-2026-12-14`  
**Arquivo de dados:** `overlay/SpellLibrary.kt`  
**Estado:** reconciliado sobre a `main`; Auxílio (Aid) 2014 foi adicionado nesta candidata v2.28. CI completa e teste funcional ainda pendentes.

## Escopo

A lista reúne as magias da lista geral de Paladino da edição 2014, mais as opções oficiais de expansão de lista consideradas pelo catálogo: *Xanathar's Guide to Everything* e as opções de classe de *Tasha's Cauldron of Everything*. As magias de juramento (Oath Spells), conteúdo de *Unearthed Arcana* e entradas da edição 2024 ficam fora desta contagem.

A lista é separada em três camadas:
- Lista geral do *Player's Handbook* 2014: 45 magias.
- Expansões de *Xanathar's Guide to Everything*: 3 magias (Cerimônia, Encontrar Montaria Superior e Arma Sagrada).
- Opções adicionais de classe de *Tasha's Cauldron of Everything*: 5 magias (Repouso Tranquilo, Prece de Cura, Vínculo Protetor, Sudário Espiritual e Invocar Celestial).

| Círculo | Quantidade |
|---|---:|
| 1º | 16 |
| 2º | 11 |
| 3º | 11 |
| 4º | 7 |
| 5º | 8 |
| **Total** | **53** |

## Lista conferida

### 1º círculo — 16

1. Bênção (*Bless*)
2. Cerimônia (*Ceremony*) — Xanathar
3. Comando (*Command*)
4. Duelo Compelido (*Compelled Duel*)
5. Curar Ferimentos (*Cure Wounds*)
6. Detectar o Bem e o Mal (*Detect Evil and Good*)
7. Detectar Magia (*Detect Magic*)
8. Detectar Veneno e Doença (*Detect Poison and Disease*)
9. Favor Divino (*Divine Favor*)
10. Heroísmo (*Heroism*)
11. Proteção contra o Bem e o Mal (*Protection from Evil and Good*)
12. Purificar Alimentos e Bebidas (*Purify Food and Drink*)
13. Destruição Cauterizante (*Searing Smite*)
14. Escudo da Fé (*Shield of Faith*)
15. Destruição Trovejante (*Thunderous Smite*)
16. Destruição Irada (*Wrathful Smite*)

### 2º círculo — 11

1. Auxílio (*Aid*)
2. Marca da Punição (*Branding Smite*)
3. Encontrar Montaria (*Find Steed*)
4. Repouso Tranquilo (*Gentle Repose*) — Tasha, opção adicional de classe
5. Restauração Menor (*Lesser Restoration*)
6. Localizar Objeto (*Locate Object*)
7. Arma Mágica (*Magic Weapon*)
8. Prece de Cura (*Prayer of Healing*) — Tasha, opção adicional de classe
9. Proteção contra Veneno (*Protection from Poison*)
10. Vínculo de Proteção (*Warding Bond*) — Tasha, opção adicional de classe
11. Zona da Verdade (*Zone of Truth*)

### 3º círculo — 11

1. Aura de Vitalidade (*Aura of Vitality*)
2. Destruição Cegante (*Blinding Smite*)
3. Criar Comida e Água (*Create Food and Water*)
4. Manto do Cruzado (*Crusader's Mantle*)
5. Luz do Dia (*Daylight*)
6. Dissipar Magia (*Dispel Magic*)
7. Arma Elemental (*Elemental Weapon*)
8. Círculo Mágico (*Magic Circle*)
9. Remover Maldição (*Remove Curse*)
10. Revivificar (*Revivify*)
11. Sudário Espiritual (*Spirit Shroud*) — Tasha

### 4º círculo — 7

1. Aura de Vida (*Aura of Life*)
2. Aura de Pureza (*Aura of Purity*)
3. Banimento (*Banishment*)
4. Proteção contra a Morte (*Death Ward*)
5. Encontrar Montaria Superior (*Find Greater Steed*) — Xanathar
6. Localizar Criatura (*Locate Creature*)
7. Destruição Atordoante (*Staggering Smite*)

### 5º círculo — 8

1. Destruição Banidora (*Banishing Smite*)
2. Círculo de Poder (*Circle of Power*)
3. Onda Destrutiva (*Destructive Wave*)
4. Dissipar o Bem e o Mal (*Dispel Evil and Good*)
5. Missão (*Geas*)
6. Arma Sagrada (*Holy Weapon*) — Xanathar
7. Erguer os Mortos (*Raise Dead*)
8. Invocar Celestial (*Summon Celestial*) — Tasha

## Segunda auditoria cruzada — conclusão (11 de dezembro de 2026)

A comparação independente da lista por círculo com a lista geral de Paladino 2014, a expansão de *Xanathar's Guide to Everything* e o recurso opcional **Additional Paladin Spells** de *Tasha's Cauldron of Everything* confirma **53 magias únicas** no escopo definido. Não foi encontrada magia ausente, inclusão indevida ou duplicação na relação documentada.

A composição por origem e círculo fecha sem lacunas:

| Origem | 1º | 2º | 3º | 4º | 5º | Total |
|---|---:|---:|---:|---:|---:|---:|
| *Player's Handbook* (2014) | 15 | 8 | 10 | 6 | 6 | **45** |
| *Xanathar's Guide to Everything* | 1 | 0 | 0 | 1 | 1 | **3** |
| *Tasha's Cauldron of Everything* | 0 | 3 | 1 | 0 | 1 | **5** |
| **Total** | **16** | **11** | **11** | **7** | **8** | **53** |

### Dois nomes que não podem ser confundidos

- **Vínculo de Proteção (*Warding Bond*) está correto.** Ele não faz parte da lista básica de classe do PHB, mas Tasha o adiciona expressamente à lista do Paladino pelo recurso opcional *Additional Paladin Spells*, junto de Repouso Tranquilo e Prece de Cura. O trecho é reproduzido na página de suporte do D&D Beyond: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/87774-tashas-cauldron-of-everything-issues-and-support?page=55.
- **Zona da Verdade (*Zone of Truth*) é a magia de 2º círculo do Paladino.** **Santuário (*Sanctuary*) é outra magia**, de 1º círculo, e não deve ser confundida nem receber a atribuição de Paladino nesta lista. O registro atual mantém Zona da Verdade com Paladino e Santuário separado, apenas como Clérigo.
- A fonte de lista cruzada identifica as 45 entradas do PHB, as três de Xanathar e suas fontes; ver https://www.dnd-spells.com/spells/class/paladin/. A lista de Paladino do compêndio comunitário também distingue as opções de Tasha e marca a entrada *Find Vehicle* como UA, que permanece excluída: https://dnd5e.wikidot.com/spells:paladin.

**Resultado:** 53/53 presentes; 0 faltantes; 0 inclusões indevidas no escopo; 0 duplicações na relação. *Oath Spells*, *Unearthed Arcana*, conteúdo caseiro e magias de 2024 continuam fora da contagem.

## Comparação com a página de referência enviada

A página mostrada na conversa apresenta **47 entradas** (17 de 1º círculo, 8 de 2º, 10 de 3º, 6 de 4º e 6 de 5º). Ela contém Cerimônia, mas não apresenta as outras duas adições de *Xanathar* nem as cinco opções adicionais de *Tasha*.

As **sete magias de suplemento ausentes nessa página** são:

| Círculo | Magia | Fonte |
|---|---|---|
| 2º | Repouso Tranquilo (*Gentle Repose*) | Tasha |
| 2º | Prece de Cura (*Prayer of Healing*) | Tasha |
| 2º | Vínculo Protetor (*Warding Bond*) | Tasha |
| 3º | Sudário Espiritual (*Spirit Shroud*) | Tasha |
| 4º | Encontrar Montaria Superior (*Find Greater Steed*) | Xanathar |
| 5º | Arma Sagrada (*Holy Weapon*) | Xanathar |
| 5º | Invocar Celestial (*Summon Celestial*) | Tasha |

Cerimônia (*Ceremony*), de Xanathar, já aparece na página. A diferença líquida entre as 47 entradas visíveis e as 53 da lista expandida também considera a entrada “Trovoada” que a página apresenta: no catálogo, **Onda Trovejante (*Thunderwave*) não pertence à lista geral de Paladino 2014** e continua atribuída a Bardo, Druida, Feiticeiro e Mago. Ela não deve ser confundida com **Destruição Trovejante (*Thunderous Smite*)**, que é uma magia de Paladino.

As sete magias listadas acima já estão incluídas na branch desta atualização, com seus níveis e fontes, e foram verificadas nas atribuições de classe. Com isso, a lista expandida fica em **53 magias únicas**.

## Correções aplicadas nesta revisão

- O lote `paladin2014SpellBatch` já preservava as entradas complementares e as separações por edição. Nesta reconciliação foi adicionada a única ficha 2014 que ainda faltava no head atual: **Auxílio (Aid)**.
- Corrigidas as classes de **Localizar Objeto**, **Proteção contra Veneno** e **Detectar Veneno e Doença** para incluir Paladino.
- Encontradas e corrigidas mais três magias da opção adicional de classe de Tasha: **Repouso Tranquilo**, **Prece de Cura** e **Vínculo de Proteção**.
- Confirmada a atribuição de classe de **Sudário Espiritual** e **Invocar Celestial** pela tabela de suplementos de Tasha.
- Confirmada a atribuição de classe das três magias de Paladino de Xanathar.
- Reforçadas as verificações do workflow para os 53 IDs da lista e para as atribuições de classe que exigem correção explícita.
- Nenhuma entrada `55-` foi alterada por esta revisão.
- A ficha 2014 de **Auxílio** usa o ID canônico `5e-auxilio`, com alias pesquisável `Aid`; não foi criada uma segunda ficha `5e-` para Luz do Dia ou para as destruições já representadas por IDs canônicos. A classe Paladino de Luz do Dia permanece coberta pelo mapeamento de classes existente.

## Validação desta reconciliação v2.28

- [x] Adicionar Aid 2014 com efeito de PV atuais/máximos, 3 alvos, duração de 8 horas e progressão de espaços.
- [x] Incluir Paladino e Clérigo na lista da versão 2014.
- [x] Adicionar o título original inglês como alias da ficha 2014.
- [ ] Executar o workflow Android na pull request.
- [ ] Confirmar compilação Kotlin, assinatura e empacotamento do APK.
- [ ] Testar a busca por nome em português e inglês e o filtro de classe no aplicativo.
- [ ] Verificar manualmente a lista no dispositivo ou emulador.

## Referências e limites do escopo

- [D&D Beyond — Basic Rules 2014, listas de magias e descrições](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells): Aid aparece na lista de Paladino de 2º círculo e Daylight na de 3º.
- [D&D Beyond — Aid (2014)](https://www.dndbeyond.com/spells/1990-aid): 2º círculo, Abjuração, uma ação, 30 pés, V/S/M (pequena tira de tecido branco), duração de 8 horas; até três alvos recebem +5 nos PV atuais e máximos, com +5 por nível do espaço acima do 2º.
- *Player's Handbook* (2014): lista geral de classe de Paladino.
- *Xanathar's Guide to Everything*: Cerimônia, Encontrar Montaria Superior e Arma Sagrada.
- *Tasha's Cauldron of Everything*, recurso opcional “Additional Paladin Spells”: Repouso Tranquilo, Prece de Cura, Vínculo de Proteção, Sudário Espiritual e Invocar Celestial. A página de suporte do D&D Beyond reproduz a lista e distingue essas opções de magias de juramento: https://www.dndbeyond.com/forums/d-d-beyond-general/release-issues-support/87774-tashas-cauldron-of-everything-issues-and-support?page=55.

A contagem de 53 representa a lista geral de Paladino de 2014 somada às expansões oficiais XGtE e TCE adotadas neste catálogo. Não representa 53 magias exclusivas do *Player's Handbook*. Magias de juramento, conteúdo de *Unearthed Arcana*, regras caseiras e fontes não contempladas no escopo ficam fora da contagem.
