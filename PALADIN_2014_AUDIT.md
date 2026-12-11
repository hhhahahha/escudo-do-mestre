# Auditoria da lista de magias do Paladino — D&D 5e (2014)

**Data:** 11 de dezembro de 2026  
**Branch:** `fix/paladin-phb-2014-spells-2026-12-10`  
**Arquivo de dados:** `overlay/SpellLibrary.kt`  
**Estado:** alterações aplicadas na branch; validação Android via CI pendente.

## Escopo

A lista abaixo reúne as magias de Paladino da edição 2014 e as adições opcionais consideradas pelo catálogo: *Xanathar's Guide to Everything* e *Tasha's Cauldron of Everything*. Ela mantém as regras de 2014 separadas das entradas da edição 2024.

| Círculo | Quantidade |
|---|---:|
| 1º | 16 |
| 2º | 8 |
| 3º | 11 |
| 4º | 7 |
| 5º | 8 |
| **Total** | **50** |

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

### 2º círculo — 8

1. Auxílio (*Aid*)
2. Marca da Punição (*Branding Smite*)
3. Encontrar Montaria (*Find Steed*)
4. Restauração Menor (*Lesser Restoration*)
5. Localizar Objeto (*Locate Object*)
6. Arma Mágica (*Magic Weapon*)
7. Proteção contra Veneno (*Protection from Poison*)
8. Zona da Verdade (*Zone of Truth*)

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

## Alterações aplicadas

- Adicionadas 16 magias ausentes ao catálogo 2014.
- Corrigidas as classes de **Localizar Objeto**, **Proteção contra Veneno** e **Detectar Veneno e Doença** para incluir Paladino.
- Criado o lote `paladin2014SpellBatch`, carregado somente quando a edição selecionada é `5e`.
- Acrescentadas verificações no workflow para os 16 IDs novos e para as três atribuições de classe.
- Nenhuma entrada `55-` foi alterada por este lote.

## Validação ainda necessária

- [ ] Executar o workflow Android na pull request.
- [ ] Confirmar compilação Kotlin, assinatura e empacotamento do APK.
- [ ] Testar a busca por nome em português e inglês e o filtro de classe no aplicativo.
- [ ] Verificar manualmente a lista no dispositivo ou emulador.


## Referências e limites do escopo

- [D&D Beyond — Basic Rules 2014, listas de magias e descrições](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells): referência primária para a lista básica/SRD 2014.
- [Paladin Spell List — D&D 5e Wikidot](https://dnd5e.wikidot.com/spells:paladin): índice secundário usado para conferir a lista expandida de suplementos e seus círculos; não é fonte oficial da Wizards.
- [Optional Spells — D&D 5e Wikidot](https://dnd5e.wikidot.com/spells:optional): índice secundário das expansões de lista introduzidas pelas opções de classe de *Tasha's Cauldron of Everything*.

A contagem de 50 é a cobertura expandida adotada nesta auditoria e não deve ser descrita como “50 magias do Player's Handbook”. A lista básica 2014 do SRD é menor. Conteúdo de Unearthed Arcana, magias de juramento que não façam parte da lista geral e magias personalizadas ficam fora desta contagem.
