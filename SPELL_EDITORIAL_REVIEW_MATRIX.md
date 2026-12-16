# Matriz de revisão editorial de magias

**Atualizada:** 16 de dezembro de 2026.  
**Versão principal:** EDM2.0 v2.39 / versionCode 142.  
**Trabalho editorial:** EDM2.0 v2.40, branch `audit/editorial-audit-v240`.  
**Fonte canônica do catálogo:** `overlay/SpellLibrary.kt`.

## Linha de base do catálogo

Leitura direta do arquivo canônico na `main` da v2.39:

| Grupo | Prefixo | Declarações | IDs únicos |
|---|---|---:|---:|
| D&D 5e (2014) | `5e-` | 362 | 362 |
| D&D 5.5e (2024) | `55-` | 375 | 375 |
| Suplementos | `supp-` | 300 | 300 |
| **Total** |  | **1.037** | **1.037** |

A contagem confirma unicidade dos IDs no arquivo atual; não comprova cobertura integral dos livros nem fidelidade editorial das descrições. Totais históricos de 1.230 registros não devem ser usados como contagem corrente sem extração reproduzível do head atual. A comparação com as branches `feat/audit-export-catalogs-v231` e `recovery/v2.30-stable-base` encontrou o mesmo conjunto de 1.037 IDs; a diferença para 1.230 é documental/contábil e não indica, por si só, perda de fichas.

## Critérios por ficha

- **Identidade:** nome PT-BR, nome original, ID estável, edição e fonte bibliográfica.
- **Classificação:** círculo, escola e listas de classe, antecedente ou restrições especiais.
- **Conjuração:** tempo, alcance, componentes, custos e consumo de materiais.
- **Efeito:** alvo, área, jogada de ataque, teste de resistência, dano/cura, condições, movimento, duração e concentração.
- **Progressão:** escalonamento de truques por nível de personagem e efeitos em espaços superiores.
- **Exceções:** imunidades, limites de criaturas/objetos, repetição de gatilhos, escolhas e encerramento do efeito.
- **Fidelidade editorial:** nenhuma cláusula mecânica, errata ou diferença entre publicações pode ser omitida ou inventada.

## Status

- **Não iniciada:** nenhuma comparação editorial da ficha foi feita.
- **Em revisão:** fonte identificada; comparação ficha a ficha em andamento.
- **Ajuste necessário:** divergência confirmada e ainda não corrigida.
- **Revisada:** todos os campos aplicáveis comparados e aprovados contra a fonte identificada.
- **Bloqueada:** fonte primária/licenciada indisponível ou evidência insuficiente.

Aprovação estrutural, conferência de título/círculo em índice público e comparação com transcrição secundária são evidências úteis, mas não equivalem automaticamente à revisão integral.

## Estado por edição e grupo de fonte

### D&D 5.5e (2024)

| Grupo de fonte | Estado | Evidência existente | Próximo trabalho |
|---|---|---|---|
| SRD 5.2.1 (2024) | Em revisão | Sussurros Dissonantes recebeu complementação mecânica e teste de regressão; lotes pontuais de círculos altos e outras fichas estão registrados em `SPELL_AUDIT.md`. | Conciliar a lista de IDs revisados e cotejar todas as fichas restantes com o SRD oficial. |
| Player’s Handbook (2024) | Revisão parcial | Existem lotes documentados para 7º, 8º e 9º círculos e comparações pontuais. | Inventariar o PHB inteiro e marcar cada ficha por ID, sem inferir cobertura global a partir dos lotes de círculos altos. |
| Suplementos 2024 e reimpressões | Revisão parcial | Lotes de Tasha, Wildemount, Fizban, Arcana Unleashed, Forgotten Realms: Heroes of Faerûn e outras fontes aparecem no relatório. | Conciliar por livro, errata e ID; identificar fichas cuja comparação foi apenas secundária ou parcial. |

### D&D 5e (2014)

| Grupo de fonte | Estado | Evidência existente | Próximo trabalho |
|---|---|---|---|
| SRD 5.1 (2014) | Revisão parcial | Há correções e verificações pontuais no histórico, mas a matriz não possui uma lista completa de fichas aprovadas. | Inventariar cada ID do SRD e realizar cotejo integral por ficha. |
| Player’s Handbook (2014) | Revisão parcial | Existem lotes documentados de 7º, 8º e 9º círculos, além de fichas corrigidas e listas de classe. | Consolidar os lotes por ID e revisar todos os círculos restantes. |
| Suplementos 2014 e reimpressões | Revisão parcial | Auditorias de Tasha, Xanathar, EEPC e outros livros foram iniciadas; o cotejo EEPC/XGE registra 43/43 pares examinados. | Confirmar cada publicação, errata, componente e lista de classe; manter separadas as variantes. |

### Conteúdo parceiro não pertencente às regras centrais de D&D

| Grupo | Estado | Tratamento |
|---|---|---|
| D&D: World of Warcraft Gameplay Expansion | Trilha separada; revisão mecânica integral pendente | Manter 69 IDs reconciliados por título/círculo, mas não tratar metadados nem transcrições secundárias como validação integral do livro. |
| Outros conteúdos parceiros | Revisão parcial | Identificar explicitamente a publicação e o grau de evidência; não misturar regras de parceiros com fontes oficiais de D&D. |

## Rodada já registrada — Sussurros Dissonantes (2024)

| Edição | Fonte | Ficha | Evidência / estado |
|---|---|---|---|
| 5.5e (2024) | SRD 5.2.1 | `55-sussurros` — Sussurros Dissonantes (*Dissonant Whispers*) | **Revisada.** Campos aplicáveis conferidos com D&D Beyond Basic Rules 2024 e SRD 5.2.1 oficial; regra de Reação protegida por assertion de CI. |

A documentação anterior indica alvo visível, teste de Sabedoria, dano psíquico, movimento pela Reação disponível, resultado em sucesso e progressão por espaço. A 2.39 passou pela CI, mas aprovação da build não substitui a conferência editorial da ficha.


## Ficha revisada — SRD 5.2.1 (2024): Sussurros Dissonantes

**ID:** `55-sussurros` · **Estado:** Revisada.

Conferência campo a campo da entrada canônica contra as descrições oficiais do D&D Beyond Basic Rules 2024 e do PDF do SRD 5.2.1:

- Identidade: Dissonant Whispers; nível 1; Encantamento; Bardo.
- Conjuração: 1 ação; alcance 18 m (60 pés); componente V; duração instantânea.
- Efeito: uma criatura que o conjurador possa ver faz salvaguarda de Sabedoria; em falha sofre 3d6 psíquico e usa a Reação, se disponível, para se afastar pelo caminho mais seguro; em sucesso sofre metade do dano e não se move.
- Progressão: +1d6 por nível do espaço acima do 1º.
- A entrada contém o requisito de visão do alvo e não inclui concentração, área ou ataque, em conformidade com a fonte.

**Proteção de regressão:** `.github/workflows/android.yml` inclui assertion que exige o trecho da movimentação pela Reação disponível. A aprovação de CI da versão principal não substitui esta conferência editorial, mas a assertion protege a regra contra remoção acidental.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024, Dissonant Whispers](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#DissonantWhispers); [SRD 5.2.1 oficial, página 124](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=124).

## Reimpressões EEPC/XGE

O relatório `SPELL_AUDIT.md` registra o cotejo individual de 43 pares EEPC/XGE (43/43), com 86 registros separados. Diferenças corrigidas por errata e divergências nas listas de classe, incluindo Onda de Maré e Redemoinho, foram preservadas.

Este resultado cobre somente esses 43 pares. Não significa que toda a coleção de Xanathar, EEPC ou os demais suplementos esteja integralmente revisada.

## Registro obrigatório de divergências

Cada achado deve conter: ID, edição, livro, referência/página ou URL oficial, campo afetado, valor atual, valor confirmado, errata aplicada, correção proposta, teste de regressão e status. Quando a fonte não estiver disponível, registrar **Bloqueada** e não completar a regra por inferência.

## Próxima rodada — EDM2.0 v2.40

1. Reconciliar esta matriz com todos os lotes existentes em `SPELL_AUDIT.md`, separando revisão integral, correção pontual, metadados públicos e evidência secundária.
2. Fechar o SRD 5.2.1 (2024), ficha por ficha.
3. Revisar o SRD 5.1 (2014), ficha por ficha.
4. Completar a revisão dos PHBs 2024 e 2014, cada um em sua própria lista.
5. Conferir suplementos já presentes no catálogo por livro, sem acrescentar novos títulos nesta atualização.
6. Acrescentar assertions de CI para cada correção e para a resolução de classes/progressão.

**Regra de aceite:** nenhum grupo de fonte será marcado como revisado enquanto houver IDs sem status individual ou divergências sem resolução. A v2.40 não declara cobertura total antes de existir evidência por ficha.
