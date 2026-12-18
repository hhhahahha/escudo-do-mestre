# Matriz de revisão editorial de magias

**Atualizada:** 18 de dezembro de 2026.  
**Versão principal:** EDM2.0 v2.39 / versionCode 142.  
**Trabalho editorial:** EDM2.0 v2.40, branch `audit/editorial-audit-v240`.  
**Fonte canônica do catálogo:** `overlay/SpellLibrary.kt`.

## Linha de base do catálogo

Leitura direta do arquivo canônico na `main` da v2.39:

| Grupo | Prefixo | Declarações | IDs únicos |
|---|---|---:|---:|
| D&D 5e (2014) | `5e-` | 369 | 368 |
| D&D 5.5e (2024) | `55-` | 385 | 384 |
| Suplementos | `supp-` | 300 | 300 |
| **Total** |  | **1.054** | **1.052** |

A contagem não comprova cobertura integral dos livros nem fidelidade editorial das descrições. Duas IDs têm duas declarações estáticas: `5e-flecha-acida` (Player’s Handbook 2014/SRD 5.1) e `55-inverter-gravidade` (dois lotes SRD 5.2.1); o carregador as consolida por identidade e elas serão revistas nas fases correspondentes. A comparação com `feat/audit-export-catalogs-v231` e `recovery/v2.30-stable-base` encontrou o mesmo conjunto de 1.052 IDs únicos. O total histórico de 1.230 é uma divergência documental/contábil, não evidência de perda.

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

## Fontes compartilhadas entre SRD 5.2.1 e Player’s Handbook (2024)

A conferência do índice oficial de magias do SRD e das descrições nas páginas pertinentes confirmou que estes registros devem permanecer disponíveis quando qualquer uma das duas bibliotecas for ativada:

| ID | Magia | Estado editorial da fonte |
|---|---|---|
| `55-chuva-meteoros` / `55-chuva-de-meteoros` | Chuva de Meteoros (*Meteor Swarm*) | **Atribuição corrigida.** SRD 5.2.1 e reimpressão no Player’s Handbook 2024; a auditoria mecânica completa desta ficha permanece pendente. |
| `55-ilusao-menor` | Ilusão Menor (*Minor Illusion*) | **Atribuição corrigida.** SRD 5.2.1 e reimpressão no Player’s Handbook 2024; a auditoria mecânica completa permanece pendente. |
| `55-mente-em-branco` | Mente em Branco (*Mind Blank*) | **Atribuição corrigida.** SRD 5.2.1 e reimpressão no Player’s Handbook 2024; a auditoria mecânica completa permanece pendente. |

A fonte de cada ficha agora inclui ambas as publicações, para que os controles individuais de biblioteca não ocultem uma magia que também pertence ao SRD. Farpas Mentais (*Mind Sliver*), Telepatia (*Telepathy*), Palavra de Poder: Fortificar (*Power Word Fortify*) e Tempestade Radiante de Jallarzi (*Jallarzi’s Storm of Radiance*) não foram identificadas no texto de magias do SRD 5.2.1 consultado e continuam atribuídas ao Player’s Handbook 2024. Não confundir a entrada de regra geral “Telepatia” do glossário com a magia Telepathy.

## Estado por edição e grupo de fonte

### D&D 5.5e (2024)

| Grupo de fonte | Estado | Evidência existente | Próximo trabalho |
|---|---|---|---|
| SRD 5.2.1 (2024) | Em revisão | Cento e quarenta e três fichas estão revisadas individualmente por ID. O inventário de 339 entradas em `SRD_5_2_1_INVENTORY.md` mostra 193 títulos com ID candidato localizado (50 ainda sem cotejo editorial) e 146 sem ID local ligado; assim, 196 fichas continuam pendentes de revisão integral. As fichas recentes incluem Semiplano, Disfarçar-se, Desintegrar, Dissipar o Bem e o Mal, Dissipar Magia, Divinação, Favor Divino, Destruição Divina, Palavra Sagrada, Dominar Besta, Dominar Monstro, Sonho, Druidismo, Terremoto, Rajada Mística, Elementalismo, Aprimorar Atributo, Aumentar/Reduzir, Golpe Constritor, Emaranhar, Cativar, Eterealidade, Retirada Acelerada, Olhar Voraz e Fabricar, além dos lotes anteriores documentados nesta matriz. | Continuar a revisão ficha a ficha do SRD 5.2.1, começando pelas próximas entradas ainda pendentes, sem inferir conclusão a partir de lotes parciais. |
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
| 5.5e (2024) | SRD 5.2.1 | `55-fundir-pedra` — Fundir-se à Pedra (*Meld into Stone*) | **Revisada.** Conjuração, alcance, componentes, duração, classes, custos de movimento, dano de força, expulsão e condição Caído conferidos contra a fonte oficial. |
| 5.5e (2024) | SRD 5.2.1 | `55-mensagem` — Mensagem (*Message*) | **Revisada.** Ação, alcance, componente S/M, duração, listas de classe, comunicação e bloqueios de barreira conferidos contra a fonte oficial. |
| 5.5e (2024) | SRD 5.2.1 | `55-consertar` — Reparar (*Mending*) | **Revisada.** Tempo, alcance, componentes, duração, listas de classe, limite do reparo e tratamento de itens mágicos conferidos contra a fonte oficial. |
| 5.5e (2024) | SRD 5.2.1 | `55-espinho-mental` — Espinho Mental (*Mind Spike*) | **Revisada.** Corrigida divergência grave: nível 0/Evocação e componentes/alcance incorretos foram substituídos por nível 2/Adivinhação, S, 36 m e Concentração até 1 hora; rastreamento e progressão cotejados. |
| 5.5e (2024) | SRD 5.2.1 | `55-enfeiticar-monstro` — Enfeitiçar Monstro (*Charm Monster*) | **Revisada.** Corrigido alcance de 27 m para 9 m e completado o encerramento do encanto quando o conjurador ou aliados causam dano ao alvo. Classes, salvaguarda, amizade e progressão conferidas. |
| 5.5e (2024) | SRD 5.2.1 | `55-acalmar-emocoes` — Acalmar Emoções (*Calm Emotions*) | **Revisada e corrigida.** Restaurada a restrição a Humanoides, a esfera centrada em ponto escolhido, a escolha individual entre os dois efeitos e o retorno da atitude ao normal; teste de regressão adicionado. |
| 5.5e (2024) | SRD 5.2.1 | `55-relampago-encadeado` — Relâmpago em Cadeia (*Chain Lightning*) | **Revisada e corrigida.** Explicitados o alvo inicial visível, os alvos adicionais a partir dele, o alcance relativo de 9 m, a possibilidade de atingir objetos e a regra de apenas um raio por alvo. |
| 5.5e (2024) | SRD 5.2.1 | `55-clarividencia` — Clarividência (*Clairvoyance*) | **Revisada e corrigida.** Corrigido o alcance de 1,5 km para 1,6 km e completados os locais válidos do sensor, o foco material específico, a alternância entre visão/audição por ação bônus e sua aparência para visão especial. |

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

## Rodada inicial — quatro fichas verificadas no SRD 5.2.1 (2024)

### Fundir-se à Pedra — `55-fundir-pedra`

**Estado:** Revisada. Identidade, nível 3, Transmutação, classes Clérigo/Druida/Patrulheiro, ação ou ritual, Toque, V/S, 8 horas, entrada e saída com 1,5 m de deslocamento, dano de 6d6 ou 50 de força e expulsão no espaço livre mais próximo com Caído foram conferidos. A regra de deslocamento em 1,5 m corresponde aos 5 pés da fonte.

Fonte primária: [D&D Beyond — Basic Rules 2024, Meld into Stone](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#MeldIntoStone); [SRD 5.2.1 oficial, página 148](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=148).

### Mensagem — `55-mensagem`

**Estado:** Revisada. Truque de Transmutação, Bardo/Druida/Feiticeiro/Mago, ação, 36 m (120 pés), componente S/M (fio de cobre), duração de 1 rodada e regras de comunicação/barreiras conferidos. A sobrescrita corrigiu os dados-base antigos: remove V, inclui Druida e mantém apenas os bloqueios de barreira da regra 2024.

Fonte primária: [D&D Beyond — Basic Rules 2024, Message](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#Message); [SRD 5.2.1 oficial, página 148](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=148).

### Reparar — `55-consertar`

**Estado:** Revisada. Truque de Transmutação, Bardo/Clérigo/Druida/Feiticeiro/Mago, 1 minuto, Toque, V/S/M (duas pedras magnéticas), duração instantânea, reparo de uma ruptura ou rasgo até 30 cm e reparo físico de item mágico sem restaurar sua magia foram conferidos. A regra 2024 não concede a exceção de reparar Constructos que aparecia em descrições 2014 antigas.

Fonte primária: [D&D Beyond — Basic Rules 2024, Mending](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#Mending); [SRD 5.2.1 oficial, página 148](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=148).

### Proteção de regressão

O teste `tools/tests/test_v240_spell_editorial_review.py` protege as regras revistas de Sussurros Dissonantes, Fundir-se à Pedra, Mensagem e Reparar. O teste é descoberto pelo workflow existente de `unittest discover` em `tools/tests`; não altera o APK nem a lógica do aplicativo.

## Correções confirmadas — rodada adicional SRD 5.2.1 (2024)

### Espinho Mental — `55-espinho-mental` (*Mind Spike*)

**Estado:** Revisada e corrigida. A ficha anterior continha uma sobrescrita editorial gravemente incorreta que convertia a magia em truque de Evocação. A fonte oficial confirma 2º círculo, Adivinhação, Feiticeiro/Bruxo/Mago, 1 ação, 36 m (120 pés), S, Concentração até 1 hora, salvaguarda de Sabedoria, 3d8 psíquico (metade em sucesso), rastreamento do alvo após falha enquanto ambos estão no mesmo plano, impedimento de esconder-se/invisibilidade contra o conjurador e +1d8 por espaço acima do 2º.

**Correção aplicada:** removida a sobrescrita que declarava 0º círculo/Evocação e duração incorreta; base corrigida para 2º círculo/Adivinhação, alcance 36 m, componente S, concentração, regra de rastreamento e progressão. O ID de Mind Spike de XGE permanece como outra ficha, separada.

**Fonte primária:** [D&D Beyond — Basic Rules 2024, Mind Spike](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#MindSpike); [SRD 5.2.1 oficial, página 149](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=149).

### Enfeitiçar Monstro — `55-enfeiticar-monstro` (*Charm Monster*)

**Estado:** Revisada e corrigida. A fonte oficial confirma 4º círculo, Encantamento, Bardo/Druida/Feiticeiro/Bruxo/Mago, 1 ação, alcance 9 m (30 pés), V/S, duração de 1 hora e salvaguarda de Sabedoria com Vantagem se o conjurador ou aliados estiverem lutando contra a criatura. Em falha, o alvo fica Enfeitiçado e Amigável ao conjurador; o efeito termina quando a magia acaba ou quando o conjurador/aliados causam dano ao alvo. Ao fim, a criatura sabe que foi enfeitiçada. Espaços superiores afetam um alvo adicional por nível acima do 4º.

**Correções aplicadas:** alcance de 27 m para 9 m e inclusão expressa da condição de encerramento por dano, preservando a duração e progressão da fonte.

**Fonte primária:** [D&D Beyond — Basic Rules 2024, Charm Monster](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#CharmMonster); [SRD 5.2.1 oficial](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf).

### Acalmar Emoções — `55-acalmar-emocoes` (*Calm Emotions*)

**Estado:** Revisada e corrigida contra o SRD 5.2.1, página 114. A ficha mantém 2º círculo, Encantamento, Bardo/Clérigo, 1 ação, alcance de 18 m (60 pés), componentes V/S e Concentração de até 1 minuto. A área é uma Esfera de 6 m de raio centrada em um ponto escolhido dentro do alcance. Cada **Humanoide** na área faz teste de resistência de Carisma; em falha, recebe um dos dois efeitos, escolhido individualmente por criatura:

1. Imunidade às condições Enfeitiçado e Amedrontado até o fim da magia; condições preexistentes ficam suprimidas durante a duração, não encerradas.
2. Indiferença às criaturas escolhidas pelo conjurador às quais o alvo é Hostil; o efeito termina se o alvo sofrer dano ou testemunhar seus aliados sofrerem dano. Quando a magia termina, a atitude retorna ao normal.

**Divergência encontrada:** a descrição anterior dizia genericamente “criaturas na área”, não limitava o alvo a Humanoides e não explicava a escolha separada de um efeito para cada alvo. A regra também omitia o retorno explícito da atitude ao normal. A correção foi aplicada somente ao ID `55-acalmar-emocoes`.

**Falha voluntária:** mantida. Embora a descrição individual da magia não repita essa opção, a regra geral de testes de resistência de 2024 permite escolher falhar sem rolar; isso não é uma divergência da ficha.

**Proteção de regressão:** `tools/tests/test_v240_spell_editorial_review.py` agora verifica a restrição a Humanoides, a esfera centrada no ponto escolhido, os dois efeitos, a supressão de condições, o gatilho de término e o retorno da atitude ao normal; também protege os alvos, os raios e a progressão de Relâmpago em Cadeia, além do alcance e dos sensores de Clarividência.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024, Calm Emotions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#CalmEmotions); [SRD 5.2.1 oficial, página 114](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=114); [SRD 5.2.1 oficial, regra geral de testes de resistência, página 7](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=7).

### Relâmpago em Cadeia — `55-relampago-encadeado` (*Chain Lightning*)

**Estado:** Revisada e corrigida contra o SRD 5.2.1, página 114. A ficha mantém 6º círculo, Evocação, Feiticeiro/Mago, 1 ação, alcance de 45 m (150 pés), componentes V/S/M (três alfinetes de prata) e duração instantânea. O conjurador escolhe um alvo visível dentro do alcance; três raios saltam dele para até três outros alvos escolhidos, cada um a até 9 m do alvo inicial. O alvo inicial e cada alvo adicional podem ser criaturas ou objetos, e cada alvo só pode ser atingido uma vez. Todos fazem teste de resistência de Destreza, sofrendo 10d8 de dano elétrico em falha ou metade em sucesso. Cada nível de espaço acima do 6º acrescenta um raio que salta do alvo inicial para outro alvo.

**Divergência corrigida:** o resumo anterior dizia apenas que o raio inicial saltava para alvos próximos; não registrava que o alvo inicial precisava estar visível, que os alvos adicionais podiam ser objetos, nem que o raio adicional dos espaços superiores parte do alvo inicial.

**Proteção de regressão:** `tools/tests/test_v240_spell_editorial_review.py` verifica visibilidade do alvo inicial, limite dos alvos, distância em relação ao primeiro alvo, criaturas/objetos, alvo único por raio, salvaguarda/dano e progressão.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024, Chain Lightning](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#ChainLightning); [SRD 5.2.1 oficial, página 114](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=114).

### Clarividência — `55-clarividencia` (*Clairvoyance*)

**Estado:** Revisada e corrigida contra o SRD 5.2.1, página 115. A ficha mantém 3º círculo, Adivinhação, Bardo/Clérigo/Feiticeiro/Mago, 10 minutos de conjuração, componentes V/S/M, Concentração de até 10 minutos e o sensor invisível. O alcance foi corrigido de 1,5 km para 1 milha (aproximadamente 1,6 km). O foco material vale pelo menos 100 PO e deve ser um chifre adornado para ouvir ou um olho de vidro para ver. O sensor pode ser colocado em local familiar que o conjurador já tenha visitado ou visto, ou em local óbvio ainda desconhecido. Ao conjurar, escolhe-se visão ou audição; como ação bônus, pode-se alternar entre os sentidos. O sensor é intangível e invulnerável; criaturas capazes de enxergá-lo por efeitos como Ver o Invisível ou Visão Verdadeira percebem um orbe luminoso aproximadamente do tamanho de um punho.

**Divergências corrigidas:** alcance métrico abaixo da distância da fonte; foco genérico sem indicar qual objeto corresponde ao sentido escolhido; ausência das opções para local desconhecido, da troca de sentidos por ação bônus e da aparência do sensor para percepção especial.

**Proteção de regressão:** `tools/tests/test_v240_spell_editorial_review.py` verifica o alcance, os dois focos, a escolha do local, a intangibilidade/invulnerabilidade, a troca por ação bônus e a aparência do sensor.

**Fontes primárias:** [D&D Beyond — Basic Rules 2024, Clairvoyance](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#Clairvoyance); [SRD 5.2.1 oficial, página 115](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115).

### Proteção de regressão

`tools/tests/test_v240_spell_editorial_review.py` agora verifica nível, escola, alcance, componentes, duração, classes, efeito de rastreamento e progressão de Espinho Mental, além do alcance e término de Enfeitiçar Monstro e dos alvos/efeitos de Acalmar Emoções. Essas duas correções foram feitas apenas na branch da 2.40; a `main` 2.39 permanece intacta.

## Reimpressões EEPC/XGE

O relatório `SPELL_AUDIT.md` registra o cotejo individual de 43 pares EEPC/XGE (43/43), com 86 registros separados. Diferenças corrigidas por errata e divergências nas listas de classe, incluindo Onda de Maré e Redemoinho, foram preservadas.

Este resultado cobre somente esses 43 pares. Não significa que toda a coleção de Xanathar, EEPC ou os demais suplementos esteja integralmente revisada.

## Segunda rodada — oito fichas do SRD 5.2.1 (2024)

**Inventário completo:** [`SRD_5_2_1_INVENTORY.md`](SRD_5_2_1_INVENTORY.md), com as 339 entradas oficiais, a distribuição por círculo e o estado individual de cobertura. Nesta rodada, oito fichas adicionais foram comparadas com as páginas oficiais pertinentes; o total individualmente revisado chega a 22.

| ID | Magia | Página do SRD | Estado e resultado |
|---|---|---:|---|
| `55-augurio` | Augúrio (*Augury*) | 111 | **Revisada e corrigida.** O quarto presságio foi identificado como Indifference (nem bom nem mau), e a regra agora inclui circunstâncias que podem mudar o resultado e a chance cumulativa de 25% por conjuração após a primeira de não receber resposta. [Fonte oficial, p. 110](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=111). |
| `55-aura-da-vida` | Aura da Vida (*Aura of Life*) | 111 | **Revisada.** Emanação, Resistência a dano necrótico, proteção contra redução do máximo de PV e recuperação de 1 PV por aliado com 0 PV no início do turno correspondem à fonte; nenhum ajuste foi necessário. [Fonte oficial, p. 110](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=111). |
| `55-banimento` | Banimento (*Banishment*) | 112 | **Revisada e corrigida.** Substituída a regra de retorno ao plano natal da versão 2014 pela regra 2024: pentáculo como componente, semiplano inofensivo, condição Incapacitado, destino especial para Aberrações/Celestiais/Elementais/Feéricos/Corruptores se a duração completa for mantida e escalonamento de alvos. [Fonte oficial, p. 111](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=112). |
| `55-barreira-laminas` | Barreira de Lâminas (*Blade Barrier*) | 113 | **Revisada e corrigida.** Dano alterado para força; cobertura ajustada para três quartos; Terreno Difícil, espessura da parede e gatilhos de entrada/fim do turno foram incluídos, com limite de uma salvaguarda por turno. [Fonte oficial, p. 112](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-bencao` | Bênção (*Bless*) | 113 | **Revisada e corrigida.** Componente material corrigido para símbolo sagrado avaliado em pelo menos 5 PO, e a regra agora afirma que o alvo soma 1d4 às jogadas de ataque e testes de resistência. [Fonte oficial, p. 112](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-bom-fruto` | Bom Fruto (*Goodberry*) | 137 | **Revisada e corrigida.** Escola Conjuração, alcance Pessoal, duração de 24 horas e consumo como Ação Bônus corrigidos; incluídos nutrição diária e desaparecimento de bagas não consumidas. [Fonte oficial, p. 136](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=137). |
| `55-bordao-magico` | Bordão Místico (*Shillelagh*) | 162 | **Revisada e corrigida.** Removida a concessão indevida da propriedade mágica à arma; mantidos o dado de dano, a escolha entre força e tipo normal e os aprimoramentos por nível de personagem. [Fonte oficial, p. 161](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=162). |
| `55-casca-arvore` | Pele de Árvore (*Barkskin*) | 112 | **Revisada.** Ação bônus, Toque, duração de 1 hora, ausência de Concentração e CA 17 quando a CA atual for inferior correspondem à fonte; nenhum ajuste foi necessário. [Fonte oficial, p. 111](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=112). |

**Proteção de regressão:** sete testes adicionais foram incluídos em `tools/tests/test_v240_spell_editorial_review.py`, cobrindo as seis correções e a confirmação sem ajustes de Aura da Vida e Pele de Árvore. A execução da CI será vinculada ao novo head da PR; a aprovação anterior não é reaproveitada como aprovação deste commit.

## Terceira rodada — oito magias do SRD 5.2.1 (2024)

Foram revisadas mais oito magias, incluindo IDs duplicados/aliases que representam o mesmo título inglês. O total sobe para **30 fichas revisadas individualmente**.

| ID(s) | Magia | Página do SRD | Estado e resultado |
|---|---|---:|---|
| `55-embotamento` / `55-enfraquecer-intelecto` | Suplício (*Befuddlement*) | 112 | **Revisada e corrigida.** Os dois IDs agora compartilham a regra: 10d12 psíquico em falha, bloqueio de magias e ação Mágica, novo teste ao fim de cada período de 30 dias, e encerramento por Restauração Maior, Curar ou Desejo. [Fonte oficial, p. 112](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=112). |
| `55-tentaculos-negros` | Tentáculos Negros (*Black Tentacles*) | 113 | **Revisada.** Área de 6 m quadrados, Terreno Difícil, teste de Força, dano contundente, condição Contida, limite de uma tentativa por turno e ação para escapar correspondem à fonte nos campos auditados. [Fonte oficial, p. 113](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-malogro` / `55-murchar` | Malogro (*Blight*) | 113 | **Revisada e corrigida.** Criaturas do tipo Planta agora falham automaticamente no teste; uma planta não mágica que não seja criatura murcha e morre sem teste. Removida a regra antiga de imunidade a mortos-vivos e constructos. [Fonte oficial, p. 113](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-cegueira-surdez` | Cegueira/Surdez (*Blindness/Deafness*) | 113 | **Revisada e corrigida.** Alcance corrigido de 9 m para 36 m; alvo, escolha da condição, repetição de teste e escalonamento conferidos. [Fonte oficial, p. 113](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-piscar` | Piscar (*Blink*) | 113 | **Revisada e corrigida.** Substituída a rolagem incorreta de 1d20/11+ pela rolagem 1d6/4–6; completadas a interação com o Plano Etéreo e as regras de retorno. [Fonte oficial, p. 113](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=113). |
| `55-nublar` / `55-desfoque` | Turvar (*Blur*) | 114 | **Revisada e corrigida.** A imunidade ao efeito fica restrita a atacantes que percebam o alvo com Visão às Cegas ou Visão Verdadeira; removida a exceção ampla baseada em não depender da visão ou perceber ilusões. [Fonte oficial, p. 114](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=114). |
| `55-maos-flamejantes` | Mãos Flamejantes (*Burning Hands*) | 114 | **Revisada.** Cone de 4,5 m, 3d6 de fogo, teste de Destreza, objetos inflamáveis e progressão foram conferidos sem divergência nos campos auditados. [Fonte oficial, p. 114](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=114). |
| `55-convocar-relampagos` / `55-invocar-relampago` | Convocar Relâmpagos (*Call Lightning*) | 114 | **Revisada e corrigida.** Corrigida a altura do cilindro de 18 m para 3 m e completados ponto visível, raio de 1,5 m, dano de 3d10, Ação Mágica, bônus por tempestade e escalonamento. Os dois IDs agora compartilham a mesma regra. [Fonte oficial, p. 114](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=114). |

**Regressão:** oito novos testes cobrem os registros e aliases desta rodada. Os testes distinguem a regra de 2024 das variantes antigas, especialmente em Blight, Blink e Blur.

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


## Rodada adicional — cinco primeiras fichas alfabéticas do SRD 5.2.1 (2024)

**Fonte primária do lote:** SRD 5.2.1 oficial, página impressa 107. As cinco entradas foram conferidas separadamente pelo ID 2024; a ficha 2014 homônima de Flecha Ácida permanece independente.

### Flecha Ácida — `55-flecha-acida` (*Acid Arrow*)

**Estado:** Revisada; identidade bibliográfica corrigida. Nível 2, Evocação, Mago, 1 ação, 90 pés (27 m), V/S/M (pó de folha de ruibarbo), duração instantânea e ataque mágico à distância. Em acerto, causa 4d4 de dano ácido e mais 2d4 ao final do próximo turno; em erro, causa metade do dano inicial e nenhum dano posterior. Cada nível de espaço acima do 2º acrescenta 1d4 aos dois danos.

**Correção de identidade:** o alias inglês da ficha 2024 estava incorretamente rotulado como *Melf's Acid Arrow*, nome da publicação 2014. O ID `55-flecha-acida` agora usa *Acid Arrow*; o ID `5e-flecha-acida` continua usando *Melf's Acid Arrow*. Nenhuma regra 2014 foi alterada.

### Auxílio — `55-auxilio` (*Aid*)

**Estado:** Revisada. Nível 2, Abjuração, Bardo/Clérigo/Druida/Paladino/Patrulheiro, 1 ação, 30 pés (9 m), V/S/M (uma tira de tecido branco) e duração de 8 horas. Até três criaturas no alcance têm seus pontos de vida atuais e máximos aumentados em 5 durante a duração. O aumento cresce em 5 por nível do espaço acima do 2º.

### Alarme — `55-alarme` (*Alarm*)

**Estado:** Revisada e corrigida. Nível 1, Abjuração, Patrulheiro/Mago, 1 minuto ou ritual, 30 pés (9 m), V/S/M (um sino pequeno e fio de prata) e duração de 8 horas. A área escolhida é uma porta, janela ou cubo de até 20 pés (6 m). A magia alerta quando uma criatura toca ou entra na área protegida, exceto as criaturas que o conjurador designar como não acionadoras. O alarme pode ser audível (som de sino por 10 segundos, audível a até 60 pés/18 m) ou mental (aviso se o conjurador estiver a até 1 milha/1,6 km, acordando-o se estiver dormindo).

**Divergência corrigida:** a ficha dizia que o alarme avisava quando alguém atravessava a área, mas omitia o gatilho de tocar a área protegida e não explicitava o evento de entrada como condição mecânica. A descrição e as regras agora incluem ambos os gatilhos e as criaturas isentas.

### Alterar-se — `55-alterar-se` (*Alter Self*)

**Estado:** Revisada e corrigida. Nível 2, Transmutação, Feiticeiro/Mago, 1 ação, Pessoal, V/S e Concentração até 1 hora. A magia oferece Adaptação Aquática (brânquias e membranas entre os dedos, respiração aquática e deslocamento de natação igual ao deslocamento), Mudar Aparência e Armas Naturais. A aparência não pode mudar estatísticas, tamanho nem forma básica do corpo; uma nova aparência pode ser escolhida por Ação Mágica. Armas Naturais permitem escolher garras (Cortante), presas (Perfurante), chifres (Perfurante) ou cascos (Contundente). Ao usar Ataque Desarmado para causar dano com essa estrutura, o dano passa a 1d6 do tipo escolhido e usa o modificador do atributo de conjuração para ataque e dano, em vez de Força; a opção também pode ser alterada por Ação Mágica.

**Divergência corrigida:** a ficha não limitava a mudança de aparência em relação ao tamanho e à forma básica, nem explicava que o dano especial das armas naturais só substitui o dano de um Ataque Desarmado. Também foram detalhados os tipos de dano associados às opções.

### Amizade Animal — `55-amizade-animal` (*Animal Friendship*)

**Estado:** Revisada. Nível 1, Encantamento, Bardo/Druida/Patrulheiro, 1 ação, 30 pés (9 m), V/S/M (um bocado de comida) e duração de 24 horas. Uma Besta visível no alcance faz um teste de resistência de Sabedoria; em falha, recebe a condição Enfeitiçado durante a duração. A magia termina se o conjurador ou um aliado causar dano ao alvo. Cada nível de espaço acima do 1º permite escolher uma Besta adicional.

**Fontes primárias:** [SRD 5.2.1 oficial, página 107](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=107); [D&D Beyond — SRD 5.2.1](https://www.dndbeyond.com/srd).



## Quarta rodada — oito magias do SRD 5.2.1 (2024)

As entradas desta rodada foram comparadas com o texto oficial nas páginas impressas 115–116 do SRD 5.2.1. O total chega a **38 fichas distintas revisadas individualmente**. Os aliases da biblioteca são citados juntos, para impedir divergência de regra entre IDs que representam a mesma magia.

| ID(s) | Magia | Página impressa | Estado e resultado |
|---|---|---:|---|
| `55-enfeiticar-pessoa` | Enfeitiçar Pessoa (*Charm Person*) | 115 | **Revisada e corrigida.** Incluídos o término do efeito quando o conjurador ou aliados causarem dano ao alvo e a atitude Amigável da criatura Enfeitiçada. [Fonte oficial, p. 115](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115). |
| `55-toque-arrepiante` | Toque Necrótico (*Chill Touch*) | 115 | **Revisada e corrigida.** Removido o acréscimo indevido de que a mão espectral permanece agarrada ao alvo. [Fonte oficial, p. 115](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115). |
| `55-orbe-cromatico` | Orbe Cromático (*Chromatic Orb*) | 115 | **Revisada e corrigida.** Detalhados os seis tipos de dano, o salto quando dois ou mais d8 mostram o mesmo resultado, a distância de salto e o número máximo de saltos conforme o espaço usado. [Fonte oficial, p. 115](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115). |
| `55-circulo-da-morte` / `55-circulo-morte` | Círculo da Morte (*Circle of Death*) | 115 | **Revisada.** Alcance de 45 m, componente de pérola negra de pelo menos 500 PO, esfera de 18 m de raio, 8d8 necrótico e progressão de +2d8 foram conferidos sem divergências nos campos auditados. [Fonte oficial, p. 115](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115). |
| `55-clone` | Clone (*Clone*) | 115–116 | **Revisada e corrigida.** A carne tocada ou a polegada cúbica de carne é parte do alvo, não componente material consumido. O diamante é consumido; o recipiente selável é o outro componente material. [Fonte oficial, pp. 115–116](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=115). |
| `55-nuvem-mortifera` / `55-nevoa-mortal` | Névoa Mortal (*Cloudkill*) | 116 | **Revisada e corrigida.** Unificadas as variantes: salvaguarda na criação, quando a esfera se move para o espaço da criatura, quando entra ou termina turno nela; uma salvaguarda por turno; deslocamento de 3 m para longe do conjurador e dispersão por vento forte. [Fonte oficial, p. 116](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=116). |
| `55-leque-colorido` / `55-leque-cromatico` | Leque Cromático (*Color Spray*) | 116 | **Revisada e corrigida.** Removida a reserva de pontos de vida da versão antiga; a regra 2024 usa um teste de Constituição para evitar a condição Cego até o final do próximo turno. [Fonte oficial, p. 116](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=116). |
| `55-comando` | Comando (*Command*) | 116 | **Revisada.** Os cinco comandos, o teste de Sabedoria, o alcance de 18 m e o escalonamento por espaços superiores foram conferidos sem divergências nos campos auditados. [Fonte oficial, p. 116](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=116). |

**Regressão:** oito novos testes foram adicionados para as oito magias desta rodada, incluindo a validação das variantes duplicadas de Névoa Mortal e Leque Cromático.



## Ficha revisada — SRD 5.2.1 (2024): Mensageiro Animal

**ID:** `55-mensageiro-animal` · **Nome original:** *Animal Messenger* · **Estado:** Revisada.

Conferência individual da ficha canônica com a descrição oficial de *Animal Messenger* nas Basic Rules 2024 e no SRD 5.2.1:

- Identidade e classificação: 2º círculo, Encantamento; Bardo, Druida e Patrulheiro.
- Conjuração: 1 ação ou Ritual; alcance 9 m (30 pés); V, S, M (uma porção de alimento); duração de 24 horas.
- Alvo e salvaguarda: Besta Miúda que o conjurador possa ver; teste de Carisma. Se o ND da Besta não for 0, ela obtém sucesso automaticamente.
- Mensagem: local que o conjurador já tenha visitado, destinatário descrito genericamente e mensagem de até 25 palavras.
- Viagem e entrega: cerca de 40 km por 24 horas, ou 80 km se a Besta puder voar; ao chegar, entrega a mensagem imitando a comunicação do conjurador. Se não alcançar o destino antes do fim da magia, a mensagem se perde e a Besta retorna ao local da conjuração.
- Progressão: duração aumenta em 48 horas por nível do espaço acima do 2º.

**Resultado:** os valores e cláusulas registrados na ficha correspondem à descrição oficial. As conversões de 25/50 milhas para aproximadamente 40/80 km são arredondamentos métricos coerentes, não divergências mecânicas. Nenhuma alteração no código foi necessária.

**Fonte primária:** [D&D Beyond — Basic Rules 2024, Spell Descriptions, Animal Messenger](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#AnimalMessenger); [SRD 5.2.1 oficial, Spell Descriptions](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=109).



## Quinta rodada — oito magias do SRD 5.2.1 (2024)

As oito fichas seguintes foram conferidas com as páginas impressas 117–118 do SRD 5.2.1. O total chega a **46 fichas distintas revisadas individualmente**.

| ID(s) | Magia | Página impressa | Estado e resultado |
|---|---|---:|---|
| `55-comunhao` | Comunhão (*Commune*) | 117 | **Revisada e corrigida.** Material ajustado para incenso; incluídos o limite de três perguntas, as respostas incertas em assuntos desconhecidos e a chance cumulativa de 25% de não receber resposta após conjurações repetidas antes de um Descanso Longo. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-comunhao-com-natureza` / `55-comunhao-natureza` | Comunhão com a Natureza (*Commune with Nature*) | 117 | **Revisada.** Dois aliases conferidos quanto ao alcance de 3 milhas ao ar livre/300 pés em cavernas, limite em locais construídos e cinco categorias de fatos; sem ajuste necessário. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-compreender-idiomas` | Compreender Idiomas (*Comprehend Languages*) | 117 | **Revisada.** Compreensão literal de idiomas ouvidos/sinalizados, toque na superfície escrita, leitura de uma página por minuto e exclusão de símbolos/mensagens secretas conferidos. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-compulsao` | Compulsão (*Compulsion*) | 117 | **Revisada.** Direção horizontal designada por Ação Bônus, movimento pelo caminho mais seguro e repetição do teste ao final do movimento correspondem à fonte nos campos auditados. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-cone-frio` | Cone de Frio (*Cone of Cold*) | 117 | **Revisada e corrigida.** Druida foi acrescentado à lista de classes de 2024. Cone de 18 m, 8d8 de frio, teste de Constituição, estátua congelada e progressão foram conferidos. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-confusao` | Confusão (*Confusion*) | 117 | **Revisada e corrigida.** Reposta a tabela completa de comportamento d10, proibição de Ações Bônus/Reações, repetição do teste ao fim do turno e aumento de 1,5 m no raio por nível de espaço acima do 4º. [Fonte oficial, p. 117](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=117). |
| `55-conjurar-animais` | Conjurar Animais (*Conjure Animals*) | 118 | **Revisada.** Área de matilha Grande, movimento, gatilhos de aproximação/entrada/fim de turno, dano e limite de uma salvaguarda por criatura por turno conferidos sem ajuste. [Fonte oficial, p. 118](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |
| `55-conjurar-celestial` | Conjurar Celestial (*Conjure Celestial*) | 118 | **Revisada.** Cilindro de 3 m de raio por 12 m de altura, escolha entre luz curativa/radiante, movimento de 9 m, recorrência por turno e escalonamento conferidos sem ajuste. [Fonte oficial, p. 118](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |

**Regressão:** oito testes novos cobrem as fichas desta rodada, incluindo ambos os aliases de Comunhão com a Natureza.




## Sexta rodada — oito magias do SRD 5.2.1 (2024)

As oito fichas foram cotejadas com o texto oficial nas páginas impressas 118–119 do SRD 5.2.1. O total chega a **54 fichas distintas revisadas individualmente**.

| ID | Magia | Página impressa | Estado e resultado |
|---|---|---:|---|
| `55-conjurar-elemental` | Conjurar Elemental (*Conjure Elemental*) | 118 | **Revisada e corrigida.** A progressão foi ajustada para +1d8 de dano por nível de espaço acima do 5º, conforme o SRD. [Fonte oficial, p. 118](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |
| `55-conjurar-feerico` | Conjurar Feérico (*Conjure Fey*) | 118 | **Revisada e corrigida.** A progressão foi ajustada para +1d12 por nível de espaço acima do 6º; a ficha já correspondia nos demais campos auditados. [Fonte oficial, p. 118](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |
| `55-conjurar-elementais-menores` | Conjurar Elementais Menores (*Conjure Minor Elementals*) | 118 | **Revisada e corrigida.** A progressão foi ajustada para +1d8 por nível de espaço acima do 4º; o dano base adicional de +2d8 por ataque e a emanação foram conferidos. [Fonte oficial, p. 118](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |
| `55-conjurar-seres-floresta` | Conjurar Seres da Floresta (*Conjure Woodland Beings*) | 118–119 | **Revisada.** Classes Druida/Patrulheiro, emanação de 3 m, gatilhos, salvaguarda de Sabedoria, 5d8 de força, uma salvaguarda por turno e Desengajar como Ação Bônus correspondem à fonte nos campos auditados. [Fonte oficial, pp. 118–119](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=118). |
| `55-contato-extraplanar` | Contato Extraplanar (*Contact Other Plane*) | 119 | **Revisada e corrigida.** Incluídos teste de Inteligência CD 15, perguntas em caso de sucesso, 6d6 de dano psíquico e condição Incapacitado até Descanso Longo em falha, além do encerramento por Restauração Maior. [Fonte oficial, p. 119](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=119). |
| `55-contagio` | Contágio (*Contagion*) | 119 | **Revisada.** Dano 11d8, condição Envenenado, testes repetidos até três sucessos/falhas e salvaguarda para impedir a remoção do envenenamento foram conferidos sem divergências. [Fonte oficial, p. 119](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=119). |
| `55-contingencia` | Contingência (*Contingency*) | 119 | **Revisada e corrigida.** Explicitado que o efeito contingente é ativado imediatamente na primeira ocorrência do gatilho, queira o conjurador ou não, e que Contingência termina após a ativação. [Fonte oficial, p. 119](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=119). |
| `55-chama-continua` | Chama Contínua (*Continual Flame*) | 119 | **Revisada.** Custo e consumo do pó de rubi, duração, raios de Luz Plena/Penumbra e propriedades da chama correspondem à fonte nos campos auditados. [Fonte oficial, p. 119](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=119). |

**Regressão:** oito testes novos cobrem as três progressões de dano, o efeito de Contato Extraplanar, Contingência e as quatro fichas sem alterações necessárias.




## Sétima rodada — oito magias do SRD 5.2.1 (2024)

As oito fichas seguintes foram conferidas nas páginas impressas 120–121 do SRD 5.2.1. O total chega a **62 magias distintas revisadas individualmente**.

| ID | Magia | Página impressa | Estado e resultado |
|---|---|---:|---|
| `55-controlar-agua` | Controlar Água (*Control Water*) | 120 | **Revisada e corrigida.** Classes corrigidas para Clérigo/Druida/Mago; componente ajustado para mistura de água e poeira; completados Inundação, Separar Água, Redirecionar Fluxo e Redemoinho, com todas as medidas, testes e efeitos de veículos. [Fonte oficial, p. 120](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=120). |
| `55-controlar-clima` | Controlar o Clima (*Control Weather*) | 120 | **Revisada.** Alcance de 5 milhas (aproximadamente 8 km), exigência de estar ao ar livre, tabela de estágios e intervalo de 1d4 × 10 minutos correspondem à fonte nos campos auditados. [Fonte oficial, p. 120](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=120). |
| `55-contramagica` | Contramágica (*Counterspell*) | 120 | **Revisada.** Gatilho de Reação, componentes da magia interrompida, teste de Constituição e não gasto do espaço em falha do alvo correspondem à fonte. [Fonte oficial, p. 120](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=120). |
| `55-criar-comida-agua` | Criar Comida e Água (*Create Food and Water*) | 120 | **Revisada.** 45 libras (aproximadamente 20 kg) de comida, 30 galões (aproximadamente 114 litros) de água fresca e deterioração da comida após 24 horas foram conferidos. [Fonte oficial, p. 120](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=120). |
| `55-criar-destruir-agua` | Criar ou Destruir Água (*Create or Destroy Water*) | 121 | **Revisada e corrigida.** Componente ajustado para mistura de água e areia; adicionada progressão de 10 galões (aproximadamente 38 litros) ou 5 pés (aproximadamente 1,5 m) de Cubo por nível de espaço acima do 1º. [Fonte oficial, p. 121](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=121). |
| `55-criar-mortos-vivos` | Criar Mortos-Vivos (*Create Undead*) | 121 | **Revisada e corrigida.** Especificados cadáveres de Humanoides Médios/Pequenos; adicionadas as regras de comando, comportamento sem ordem e manutenção do controle; corrigidos os tipos de criaturas disponíveis nos espaços de 8º/9º círculos. [Fonte oficial, p. 121](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=121). |
| `55-criacao` | Criação (*Creation*) | 121 | **Revisada e corrigida.** Componente alterado para pincel; incluídos limite de Cubo de 5 pés, forma/material já vistos, tabela de duração por material e aumento do Cubo por nível de espaço. [Fonte oficial, p. 121](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=121). |
| `55-curar-ferimentos` | Curar Ferimentos (*Cure Wounds*) | 121 | **Revisada e corrigida.** Removida a exclusão de Mortos-Vivos e Constructos; o SRD 2024 determina apenas recuperação de 2d8 + modificador de atributo de conjuração. [Fonte oficial, p. 121](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=121). |

**Regressão:** oito testes novos cobrem esta rodada, incluindo a distinção das regras 2024 em Criar Mortos-Vivos, Criação e Curar Ferimentos.



## Oitava ficha — Luzes Dançantes (*Dancing Lights*)

**ID:** `55-luzes-dancantes` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 121 · **Estado:** Revisada e corrigida.

Conferência campo a campo com o texto oficial:

- Identidade e classificação: truque de Ilusão; Bardo, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 120 pés (36 m); V/S/M (um pouco de fósforo); Concentração até 1 minuto.
- Efeito: cria até quatro luzes do tamanho de tochas, que podem parecer tochas, lanternas ou orbes brilhantes flutuantes; alternativamente, as quatro luzes podem ser combinadas em uma única forma luminosa Média e vagamente humanoide.
- Iluminação: cada luz emite Penumbra em um raio de 10 pés (aproximadamente 3 m).
- Movimento e restrições: como Ação Bônus, move as luzes até 60 pés (18 m) para espaços dentro do alcance. Cada luz deve ficar a até 20 pés (aproximadamente 6 m) de outra luz criada pela magia; uma luz desaparece se ultrapassar o alcance da magia.
- Progressão: não há escalonamento por espaços superiores, pois é um truque.

**Divergências encontradas:** a ficha anterior inventava um limite de Cubo de 9 m, omitia o raio de Penumbra, o espaçamento obrigatório entre as luzes e o desaparecimento quando uma luz sai do alcance. Também incluía aplicações narrativas de distrair observadores e marcar caminhos, que não fazem parte do texto mecânico do SRD.

**Correção aplicada:** removido o campo de área incorreto; a descrição e as regras agora refletem os quatro pontos de luz, a forma combinada, a iluminação, o movimento e todas as restrições de posição.

**Proteção de regressão:** `tools/tests/test_v240_spell_editorial_review.py` valida os campos principais e impede o retorno do Cubo de 9 m e das cláusulas não sustentadas pelo SRD.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 121](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=121).


## Ficha individual — Escuridão (*Darkness*)

**ID:** `55-escuridao` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 122 · **Estado:** Revisada, sem correção necessária.

Comparação da ficha 2024 com o texto oficial:

- **Identidade e classificação:** *Darkness*, 2º círculo, Evocação; Feiticeiro, Bruxo e Mago.
- **Conjuração:** 1 ação; alcance 60 pés (18 m); V/M (pele de morcego e um pedaço de carvão); Concentração até 10 minutos.
- **Forma e área:** Esfera de raio de 15 pés (4,5 m) a partir de um ponto dentro do alcance; alternativamente, Emanação de 15 pés (4,5 m) originada em objeto que não esteja sendo vestido ou carregado.
- **Visão e iluminação:** Visão no Escuro não atravessa a área; luz não mágica não ilumina a escuridão.
- **Objeto:** cobrir o objeto escolhido com algo opaco, como tigela ou elmo, bloqueia a escuridão.
- **Interação mágica:** se a área se sobrepõe a Luz Plena ou Penumbra criadas por magia de 2º círculo ou inferior, a outra magia é dissipada.
- **Progressão:** não há efeito de espaços superiores descrito no SRD.

**Resultado:** os campos e efeitos conferidos já correspondiam ao SRD 5.2.1. Não foi encontrada divergência comprovada e nenhuma linha de `SpellLibrary.kt` foi modificada.

**Proteção de regressão:** `tools/tests/test_v240_spell_editorial_review.py` recebeu uma verificação específica que protege os dados de conjuração, geometrias, restrições do objeto, Visão no Escuro, iluminação e dissipação de luz mágica.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 122](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Ficha individual — Visão no Escuro (*Darkvision*)

**IDs:** `55-visao-no-escuro` e `55-visao-noturna` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 122 · **Estado:** Revisada.

Os dois registros 2024 foram cotejados separadamente com a descrição oficial e correspondem à mesma magia, sem diferença de regra: 2º círculo, Transmutação; Druida, Patrulheiro, Feiticeiro e Mago; 1 ação; toque; componentes V, S, M (uma cenoura seca); duração de 8 horas; uma criatura voluntária tocada recebe Visão no Escuro com alcance de 150 pés (45 m). O primeiro registro expressa o efeito em `fx`; o segundo, em `rules`. Essa diferença de representação não cria uma variante de magia. Ambos os IDs permanecem intactos e cobertos pelo teste de regressão.

**Resultado:** nenhum ajuste em `SpellLibrary.kt`; sem divergência editorial ou mecânica confirmada.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 122](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Ficha individual — Luz do Dia (*Daylight*)

**IDs:** `55-luz-do-dia` e `55-luz-dia` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 122 · **Estado:** Revisada.

Os dois IDs foram revisados individualmente e mapeiam para Daylight. Ambos correspondem à regra oficial: 3º círculo, Evocação; Clérigo, Druida, Paladino, Patrulheiro e Feiticeiro; 1 ação; alcance de 60 pés (18 m); componentes V/S; duração de 1 hora. A área é uma Esfera de raio de 60 pés (18 m), com Luz Plena e Penumbra por mais 60 pés (18 m). A alternativa em objeto gera Emanação de 60 pés (18 m), desde que o objeto não esteja sendo vestido ou carregado; uma cobertura opaca bloqueia a luz. A sobreposição com Escuridão de magia de 3º círculo ou inferior dissipa essa outra magia. Os dois registros expressam esses dados em campos equivalentes (fx/area e rules/area), sem divergência de regra. Nenhum ID foi removido ou fundido.

**Resultado:** nenhuma correção necessária em SpellLibrary.kt; teste de regressão adicionado para os dois IDs.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 122](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Ficha individual — Proteção contra a Morte (*Death Ward*)

**ID:** `55-protecao-morte` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 122 · **Estado:** Revisada e corrigida.

A conferência confirmou 4º círculo, Abjuração; Clérigo e Paladino; 1 ação; toque; componentes V/S; duração de 8 horas. A primeira proteção atua na primeira vez em que o alvo seria reduzido a 0 PV antes do fim da magia: ele fica com 1 PV e a magia termina. Separadamente, se a magia ainda estiver ativa quando o alvo for sujeito a efeito que o mataria instantaneamente sem causar dano, esse efeito é negado e a magia termina.

**Divergência:** o resumo anterior restringia a primeira cláusula aos casos em que o alvo não fosse morto instantaneamente. A redação do SRD 5.2.1 não contém essa restrição; a primeira cláusula refere-se à redução a 0 PV, sem limitar a causa. A morte instantânea sem dano está tratada na cláusula seguinte. A ficha 2024 foi corrigida, com teste de regressão dedicado. A ficha 2014 permanece inalterada para auditoria própria.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 122](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Ficha individual — Bola de Fogo Retardada (*Delayed Blast Fireball*)

**IDs:** `55-bola-fogo-retardada` e `55-bola-fogo-adiavel` · **Edição:** 2024 · **Fonte:** SRD 5.2.1 · **Página impressa:** 122 · **Estado:** Revisada.

Os dois registros são provenientes de lotes do SRD 5.2.1 e compartilham o ajuste mecânico aplicado aos dois IDs. A ficha corresponde ao 7º círculo, Evocação; Feiticeiro e Mago; 1 ação; alcance de 150 pés (45 m); V/S/M (uma bola de guano de morcego e enxofre); Concentração até 1 minuto; Esfera de raio de 20 pés (6 m); dano-base de 12d6, acumulando +1d6 ao fim de cada turno do conjurador enquanto a magia não terminar; teste de Destreza para o dano acumulado; interação de toque com teste, explosão em falha e arremesso de até 40 pés em sucesso; detonação se a conta arremessada entrar no espaço de criatura ou colidir com objeto sólido; ignição de objetos inflamáveis não vestidos/carregados; +1d6 ao dano-base por círculo acima do 7º.

**Ajuste editorial:** retirado “pequena” de um dos componentes materiais, detalhe ausente na fonte primária. A mecânica compartilhada foi verificada para ambos os IDs; nenhuma identidade foi fundida ou removida.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 122](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Oitava rodada — três magias de detecção do SRD 5.2.1 (2024)

### Detectar o Bem e o Mal — *Detect Evil and Good*

**ID:** `55-detectar-bem-mal` · **Página impressa:** 123 · **Estado:** Revisada, sem correção necessária.

1º círculo, Adivinhação; Clérigo e Paladino; 1 ação; Pessoal; V/S; Concentração até 10 minutos. A ficha identifica a localização de Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-Vivos a até 9 m e detecta se Consagrar está ativa no local e onde. A barreira de detecção corresponde ao SRD: 30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo. Não houve alteração no catálogo.

### Detectar Magia — *Detect Magic*

**ID:** `55-detectar-magia` · **Página impressa:** 123 · **Estado:** Revisada e corrigida.

A ficha estava sem Bruxo na lista de classes; o tempo de conjuração estava representado como “1 ação (ritual)”; e o texto não distinguia a detecção geral de magia da identificação da escola de um efeito criado por uma magia. Também qualificava o metal bloqueador como “comum”, restrição ausente na fonte. Corrigidos para incluir Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo e Mago; “1 ação ou ritual”; uso da Ação Mágica para observar a aura; identificação da escola somente quando o efeito foi criado por uma magia; e bloqueio por 30 cm de pedra, terra ou madeira, 2,5 cm de metal ou fina folha de chumbo.

### Detectar Veneno e Doença — *Detect Poison and Disease*

**ID:** `55-detectar-veneno-doenca` · **Página impressa:** 123 · **Estado:** Revisada e corrigida.

O resumo anterior era genérico demais. A regra foi completada para explicitar a presença e a localização de venenos, criaturas venenosas ou peçonhentas e contágios mágicos dentro de 9 m; identificação do tipo de veneno, criatura ou contágio em cada caso; e bloqueio da detecção por 30 cm de pedra, terra ou madeira, 2,5 cm de metal ou fina folha de chumbo. Círculo, escola, classes, tempo, alcance, componentes e duração coincidem com a fonte.

**Teste de regressão:** `tools/tests/test_v240_spell_editorial_review.py::test_detect_spells_2024_match_srd_page_123_and_regressions` protege os três registros e as duas correções.

**Fonte primária das três fichas:** [SRD 5.2.1 oficial, página impressa 123](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=123).


## Décima rodada — Detectar Pensamentos e Porta Dimensional

### Detectar Pensamentos — *Detect Thoughts*

**ID:** `55-detectar-pensamentos` · **Página impressa:** 123 · **Estado:** Revisada, sem correção necessária.

O registro já contempla Sentir Pensamentos e Ler Pensamentos, incluindo a restrição a criaturas que conheçam idiomas ou sejam telepáticas, o limite de 9 m, a sondagem profunda com Ação Mágica e salvaguarda de Sabedoria, a percepção do alvo sondado e a tentativa posterior de encerrar o efeito com Inteligência (Arcana). Componentes, duração e lista de classes também conferem. A ficha existia no catálogo, mas seu ID não estava ligado na linha do inventário; a ligação foi corrigida na matriz. Nenhuma alteração em `SpellLibrary.kt`.

### Porta Dimensional — *Dimension Door*

**ID:** `55-porta-dimensional` · **Página impressa:** 123 · **Estado:** Revisada, sem correção necessária.

Conferidos o 4º círculo, Conjuração; Bardo, Feiticeiro, Bruxo e Mago; ação; 500 pés (150 m, arredondamento métrico adotado no catálogo); V; duração instantânea; destino visível, visualizado ou descrito por distância/direção; uma criatura voluntária a até 1,5 m; chegada em espaço a até 1,5 m do destino; e dano de 4d6 de força por viajante quando o destino está ocupado ou completamente preenchido por objetos, com falha do teletransporte. Nenhuma divergência foi encontrada e nenhum campo precisou ser alterado.

**Teste de regressão:** `tools/tests/test_v240_spell_editorial_review.py` protege ambos os registros.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 123](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=123).


## Décima primeira rodada — Semiplano, Disfarçar-se e Desintegrar

### Semiplano — *Demiplane*

**ID:** `55-semiplano` · **Página impressa:** 122–123 · **Estado:** Revisada e corrigida.

A ficha corresponde ao 8º círculo, Conjuração; Feiticeiro, Bruxo e Mago; 1 ação; alcance de 60 pés (18 m); componente S; duração de 1 hora. A comparação revelou que o resumo anterior mantinha criaturas e objetos no semiplano, mas omitia a opção de uma criatura sair quando a porta desaparece e o resultado de cair no espaço desocupado mais próximo. Também não distinguia a conexão com um semiplano criado por conjuração anterior sua da conexão com o semiplano de outro conjurador, que exige conhecer sua natureza e conteúdo. O override agora descreve a porta Média, a sala vazia de 9 m em cada dimensão, a permanência de objetos, a saída voluntária das criaturas com a condição Caído e as duas formas de conexão.

### Disfarçar-se — *Disguise Self*

**ID:** `55-disfarcar-se` · **Página impressa:** 124 · **Estado:** Revisada e corrigida.

Conferidos o 1º círculo, Ilusão; Bardo, Feiticeiro e Mago; 1 ação; Pessoal; V/S; duração de 1 hora. O texto agora registra os limites da ilusão: pode alterar a aparência de quem conjura e de seus pertences, fazer a pessoa parecer até 30 cm mais alta ou mais baixa e mais pesada ou mais leve, mas deve conservar a disposição básica dos membros. A inspeção física atravessa as partes ilusórias; para identificar o disfarce, outra criatura usa a Ação de Estudar e obtém sucesso em Inteligência (Investigação) contra a CD de magia. A descrição genérica anterior foi substituída por esses limites explícitos.

### Desintegrar — *Disintegrate*

**ID:** `55-desintegrar` · **Página impressa:** 124 · **Estado:** Revisada e corrigida.

A ficha corresponde ao 6º círculo, Transmutação; Feiticeiro e Mago; 1 ação; alcance de 60 pés (18 m); V/S/M (lodestone e poeira); duração instantânea. A ficha explicita que o alvo deve ser visível, que criaturas fazem salvaguarda de Destreza contra 10d6 + 40 de dano de força, e que, se esse dano reduzir a criatura a 0 PV, ela e seus itens não mágicos são desintegrados. Também registra a restauração somente por Ressurreição Verdadeira ou Desejo, a destruição automática de objetos não mágicos Grandes ou menores e criações de força, o limite de um Cubo de 3 m para objetos Enormes ou maiores e o aumento de +3d6 por nível do espaço acima do 6º.

**Regressão:** `tools/tests/test_v240_spell_editorial_review.py` agora contém verificações individuais para Semiplano, Disfarçar-se e Desintegrar; os testes de Detectar Pensamentos e Porta Dimensional protegem a rodada anterior.

**Fonte primária:** [SRD 5.2.1 oficial, páginas impressas 122–124](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=122).


## Décima segunda rodada — Dissipar o Bem e o Mal (*Dispel Evil and Good*)

**ID:** `55-dissipar-bem-mal` · **Página impressa:** 124 · **Estado:** Revisada e corrigida.

O registro corresponde a 5º círculo, Abjuração; Clérigo e Paladino; 1 ação; Pessoal; V/S/M (prata e ferro em pó); Concentração até 1 minuto. O efeito contínuo de Desvantagem em ataques de Celestiais, Elementais, Fadas, Corruptores e Mortos-Vivos estava presente. A divergência estava na função Dismissal: o resumo só dizia que o alvo retornava ao plano natal. O SRD especifica que Mortos-Vivos fora de seu plano natal são enviados ao Shadowfell e Fadas ao Feywild. A salvaguarda de Carisma também foi movida para o campo próprio. Break Enchantment foi conferida: uma Ação Mágica para tocar uma criatura Possuída ou com Enfeitiçado/Amedrontado causado por esses tipos e encerrar tais efeitos.

**Teste de regressão:** `test_dispel_evil_and_good_2024_matches_srd_dismissal_destinations` protege as duas funções, a salvaguarda e os destinos excepcionais.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 124](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=124).


## Décima terceira rodada — Dissipar Magia (*Dispel Magic*)

**ID:** `55-dissipar-magia` · **Página impressa:** 124 · **Estado:** Revisada e corrigida.

A ficha já trazia o 3º círculo, Abjuração; 1 ação; alcance de 36 m; V/S; duração instantânea; e o teste de atributo de conjuração contra CD 10 + o círculo para magias de 4º círculo ou superior. O cotejo encontrou duas omissões: Patrulheiro estava fora da lista de classes, e faltava a regra de espaço de círculo superior que encerra automaticamente qualquer magia no alvo cujo círculo seja igual ou inferior ao espaço utilizado. Corrigidas as duas.

**Teste de regressão:** `test_dispel_magic_2024_includes_ranger_and_upcast_automatic_dispel`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 124](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=124).


## Décima segunda rodada — Dissipar Magia, Divinação e magias de D

### Dissipar o Bem e o Mal — *Dispel Evil and Good*

**ID:** `55-dissipar-bem-mal` · **Página impressa:** 124 · **Estado:** Revisada e corrigida.

A ficha agora explicita as duas opções de encerramento antecipado com Ação Mágica: quebrar possessão/Enfeitiçamento/Amedrontamento causado pelos tipos indicados; ou tentar expulsar uma criatura visível a até 1,5 m com salvaguarda de Carisma. Também registra que Mortos-Vivos fora de seu plano natal são enviados ao Shadowfell e Fadas ao Feywild. As demais criaturas são enviadas ao plano natal, se ainda não estiverem nele.

### Dissipar Magia — *Dispel Magic*

**ID:** `55-dissipar-magia` · **Página impressa:** 124 · **Estado:** Revisada, sem correção de regra pendente.

A lista de classes inclui Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo e Mago. Magias de 3º círculo ou inferior no alvo terminam automaticamente; para cada magia de 4º círculo ou superior, faz-se teste de atributo de conjuração contra CD 10 + círculo. Ao usar espaço superior, uma magia no alvo termina automaticamente se seu círculo for igual ou inferior ao espaço usado. A correção de classes e o efeito de espaço superior estão cobertos por teste.

### Divinação — *Divination*

**ID:** `55-divinacao` · **Página impressa:** 125 · **Estado:** Ficha adicionada e revisada.

Não havia ficha local ligada a esta entrada. Foi criada a ficha 2024 de 4º círculo, Adivinhação; Clérigo, Druida e Mago; 1 ação ou ritual; Pessoal; V/S/M (incenso de 25 PO ou mais, consumido); instantânea. A descrição inclui pergunta sobre objetivo, evento ou atividade nos próximos sete dias, resposta verdadeira do Mestre (possivelmente breve ou enigmática), circunstâncias que podem alterar a resposta e chance cumulativa de 25% de não obter resposta por conjurações adicionais antes do próximo Descanso Longo.

### Favor Divino — *Divine Favor*

**ID:** `55-favor-divino` · **Página impressa:** 125 · **Estado:** Revisada, sem correção necessária.

A ficha já confere: 1º círculo, Transmutação; Paladino; Ação Bônus; Pessoal; V/S; 1 minuto; ataques com arma causam +1d4 de dano radiante adicional. A versão 2024 não exige Concentração.

### Destruição Divina — *Divine Smite*

**ID:** `55-golpe-divino` · **Página impressa:** 125 · **Estado:** Revisada, sem correção necessária.

A ficha já corresponde à magia de 1º círculo, Evocação, do Paladino: Ação Bônus imediatamente após acertar com arma corpo a corpo ou Ataque Desarmado; dano radiante adicional de 2d8, +1d8 se o alvo for Corruptor ou Morto-Vivo, e +1d8 por nível do espaço acima do 1º.

### Palavra Sagrada — *Divine Word*

**ID:** `55-palavra-divina` · **Página impressa:** 125 · **Estado:** Revisada e esclarecida.

A tabela é aplicada a alvos com 50 PV ou menos: 41–50 ficam Surdos; 31–40 ficam Cegos e Surdos; 21–30 ficam Cegos, Surdos e Atordoados; 20 ou menos morrem. A expulsão de Celestiais, Elementais, Fadas e Corruptores que falhem é independente dos PV atuais: são enviados ao plano natal, se ainda não estiverem nele, e não podem retornar ao plano atual por 24 horas, exceto por Desejo.

### Dominar Besta — *Dominate Beast*

**ID:** `55-dominar-besta` · **Página impressa:** 125 · **Estado:** Revisada e corrigida.

Corrigida a lista de classes para Druida, Patrulheiro e Feiticeiro. O texto agora descreve o alvo Enfeitiçado, o elo telepático no mesmo plano, os comandos sem gastar ação, a volta ao comportamento de autopreservação quando a ordem é concluída, o custo da Reação do conjurador ao comandar uma Reação e a repetição da salvaguarda sempre que o alvo sofre dano. A progressão foi corrigida: espaço de 5º círculo, 10 minutos; 6º, 1 hora; 7º ou superior, 8 horas. Removida a regra indevida de controle preciso por ação.

### Dominar Monstro — *Dominate Monster*

**ID:** `55-dominar-monstro` · **Página impressa:** 125–126 · **Estado:** Revisada, sem correção necessária.

A ficha já contempla alvo visível, salvaguarda de Sabedoria com Vantagem se o alvo estiver lutando contra você ou aliados, condição Enfeitiçado, repetição da salvaguarda ao sofrer dano, elo telepático no mesmo plano, comandos sem ação, retorno à autopreservação após concluir a ordem, gasto da Reação do conjurador para comandar uma Reação e duração de 8 horas com espaço de 9º círculo.

### Sonho — *Dream*

**ID:** `55-sonho` · **Página impressa:** 126 · **Estado:** Revisada e corrigida.

A ficha agora registra que o mensageiro entra em transe, fica Incapacitado e com Deslocamento 0; conversa com o alvo enquanto ele dorme e pode moldar o cenário; pode sair do transe a qualquer momento, encerrando a magia; e o alvo recorda perfeitamente o sonho. Se o alvo estiver acordado, o mensageiro sabe disso e pode encerrar o efeito ou esperar até que adormeça. Na versão aterrorizante, a mensagem tem até dez palavras, seguida de salvaguarda de Sabedoria; em falha, o alvo não recebe benefício do descanso e sofre 3d6 de dano psíquico ao despertar.

### Druidismo — *Druidcraft*

**ID:** `55-druidismo` · **Página impressa:** 126 · **Estado:** Revisada e corrigida.

A ficha distingue os quatro efeitos: Sensor do Tempo (previsão para as próximas 24 horas, com sinal sensorial por 1 rodada); Florescimento (flor, vagem ou broto); Efeito Sensorial (efeito inofensivo limitado a um Cubo de 1,5 m); e Brincadeira com Fogo (acender ou apagar vela, tocha ou fogueira).

**Testes de regressão:** `tools/tests/test_v240_spell_editorial_review.py` cobre Dissipar Magia, Divinação, Favor Divino, Destruição Divina, Palavra Sagrada, Dominar Besta, Dominar Monstro, Sonho e Druidismo, além do teste já existente de Dissipar o Bem e o Mal.

**Fonte primária:** [SRD 5.2.1 oficial, páginas impressas 124–126](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=123).


## Décima quarta rodada — Terremoto (*Earthquake*)

**ID:** `55-terremoto` · **Página impressa:** 127 · **Estado:** Revisada, sem alteração de catálogo.

A ficha existente corresponde ao SRD 5.2.1: 8º círculo, Transmutação; Clérigo, Druida e Feiticeiro; ação; 500 pés (150 m); V/S/M (pedra fraturada); Concentração até 1 minuto; círculo de 100 pés de raio (30 m); solo como Terreno Difícil; salvaguarda de Destreza quando conjurada e ao final de cada turno; falha causa Caído e encerra a Concentração. No turno da conjuração surgem 1d6 fissuras escolhidas pelo conjurador, sem ocorrer sob estruturas; cada fissura mede 1d10 × 10 pés de profundidade (1d10 × 3 m), 10 pés de largura (3 m) e atravessa de borda a borda; salvaguarda de Destreza evita a queda, e sucesso acompanha a borda. Estruturas em contato com o solo sofrem 50 de dano contundente na conjuração e no fim de cada turno do conjurador até a magia terminar; ao chegar a 0 PV, colapsam. Criaturas a até metade da altura da estrutura fazem salvaguarda de Destreza; falha causa 12d6, Caído e Soterrado, com fuga por ação e Força (Atletismo) CD 20; sucesso causa metade do dano.

**Teste de regressão:** `test_earthquake_2024_matches_srd_fissures_structures_and_collapse` protege o conjunto de efeitos. Nenhum texto de regra foi alterado.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 127](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=127).


## Décima quinta rodada — Rajada Mística (*Eldritch Blast*) e Elementalismo (*Elementalism*)

### Rajada Mística — *Eldritch Blast*

**ID:** `55-rajada-mistica` · **Página impressa:** 126 · **Estado:** Adicionada e revisada.

O SRD 5.2.1 inclui o truque para Bruxo: Evocação, 1 ação, alcance 120 pés, V/S, Instantânea; ataque mágico à distância contra uma criatura ou objeto; 1d10 de dano de força; dois feixes no nível 5, três no 11 e quatro no 17, com ataque separado por feixe e escolha de alvos iguais ou diferentes. O inventário não tinha ID local ligado e a ficha estava ausente do catálogo 2024. Foi incluída com título local “Rajada Mística” e nome original em inglês, além do alias “Raio Místico” para busca.

### Elementalismo — *Elementalism*

**ID:** `55-elementalismo` · **Página impressa:** 127 · **Estado:** Revisada e completada.

A ficha já existia, mas seu efeito era resumido como utilidade genérica. O SRD traz cinco opções: Chamar o Ar, Chamar a Terra, Chamar o Fogo, Chamar a Água e Esculpir Elemento. Foram documentados os limites de Cubo de 1,5 m/quadrado de 1,5 m, o Cubo de 30 cm para esculpir matéria, a exceção para portas e venezianas mantidas abertas, a duração do aroma e da água criada (1 minuto) e a forma esculpida (1 hora). Círculo, escola, classe, conjuração, alcance, componentes e duração geral já conferiam; foram preservados.

**Testes de regressão:** `test_eldritch_blast_2024_targets_creature_or_object_and_scales_beams` e `test_elementalism_2024_includes_all_five_effects_and_area_limits`.

**Fontes primárias:** [SRD 5.2.1 oficial, página impressa 126](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=126) e [página impressa 127](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=127).


## Décima sexta rodada — Aprimorar Atributo (*Enhance Ability*)

**ID:** `55-aprimorar-habilidade` · **Página impressa:** 127 · **Estado:** Revisada e corrigida.

O registro já correspondia ao 2º círculo, Transmutação; Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro e Mago; ação, Toque, Concentração até 1 hora; escolha entre Força, Destreza, Inteligência, Sabedoria e Carisma; Vantagem em testes de atributo que usem a habilidade escolhida; e progressão de +1 criatura por nível de espaço acima do 2º, com escolha de atributo independente por alvo. O componente material havia sido restringido a pelo ou pena de uma Besta. O SRD diz somente “fur or a feather”; retiramos a qualificação não prevista. Nenhuma outra regra foi alterada.

**Teste de regressão:** `test_enhance_ability_2024_matches_srd_components_targets_and_upcasting`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 127](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=127).


## Décima sétima rodada — Aumentar/Reduzir (*Enlarge/Reduce*)

**ID:** `55-ampliar-reduzir` · **Página impressa:** 128 · **Estado:** Revisada, sem alteração de catálogo.

Conferidos 2º círculo, Transmutação; Bardo, Druida, Feiticeiro e Mago; 1 ação, 30 pés, V/S/M (pitada de ferro em pó), Concentração até 1 minuto. A ficha cobre criatura ou objeto visível; objetos não podem estar vestidos/carregados; criatura involuntária tem salvaguarda de Constituição; vestimentas e equipamentos acompanham a mudança de tamanho; itens soltos, armas arremessadas e munições retornam ao tamanho normal. O efeito Aumentar confere uma categoria de tamanho maior, Vantagem em testes e salvaguardas de Força e +1d4 em ataques com armas aumentadas/Ataques Desarmados. Reduzir aplica o inverso e -1d4 de dano, mínimo 1. Todos os campos conferem com a fonte; nenhuma alteração em `SpellLibrary.kt`.

**Teste de regressão:** `test_enlarge_reduce_2024_matches_srd_size_saves_and_equipment_rules`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 128](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=128).


## Décima oitava rodada — Golpe Constritor (*Ensnaring Strike*)

**ID:** `55-golpe-constritor` · **Página impressa:** 128 · **Estado:** Revisada, sem alteração de catálogo.

A ficha existente corresponde ao SRD 5.2.1: 1º círculo, Conjuração, Patrulheiro; Ação Bônus imediatamente após acertar uma criatura com um ataque usando arma; Pessoal; V; Concentração até 1 minuto. O alvo faz salvaguarda de Força, com Vantagem para criaturas Grandes ou maiores; em falha fica Contido. Enquanto Contido, sofre 1d6 de dano perfurante no início de cada turno. O alvo ou uma criatura ao seu alcance pode usar uma ação para fazer Força (Atletismo) contra a CD de magia e encerrar o efeito. O dano aumenta em 1d6 por nível do espaço acima do 1º. Nenhuma alteração em `SpellLibrary.kt`; o ID existente foi ligado à linha do inventário.

**Teste de regressão já presente:** `test_ensnaring_strike_2024_exists_and_matches_ranger_restrain_damage_escape`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 128](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=128).


## Décima nona rodada — Emaranhar (*Entangle*)

**ID:** `55-emaranhar` · **Página impressa:** 128 · **Estado:** Revisada, sem alteração de catálogo.

A ficha já corresponde ao SRD: 1º círculo, Conjuração; Druida e Patrulheiro; ação; 90 pés (27 m); V/S; Concentração até 1 minuto. Plantas brotam em quadrado de 20 pés (6 m), tornam a área Terreno Difícil e desaparecem quando a magia termina. Criaturas que não sejam o conjurador e estejam na área ao conjurar fazem salvaguarda de Força; em falha ficam Contidas. A criatura Contida pode usar ação e teste de Força (Atletismo) contra a CD de magia para se libertar. Nenhuma alteração em `SpellLibrary.kt`; o inventário foi atualizado e o teste reforçado para cobrir a duração visual das plantas.

**Teste de regressão:** `test_entangle_2024_uses_restrained_condition_and_athletics_escape`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 128](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=128).

## Vigésima rodada — Cativar (*Enthrall*)

**ID:** `55-cativar` · **Página impressa:** 128 · **Estado:** Revisada, sem alteração de catálogo.

Conferidos 2º círculo, Encantamento; Bardo e Bruxo; 1 ação; 60 pés (18 m); V/S; Concentração até 1 minuto. Criaturas escolhidas e visíveis no alcance fazem salvaguarda de Sabedoria; criaturas com as quais o conjurador ou seus aliados estejam lutando são automaticamente bem-sucedidas. Em falha, o alvo sofre penalidade de −10 em testes de Sabedoria (Percepção) e Percepção Passiva até a magia terminar. Nenhuma alteração em `SpellLibrary.kt`; o ID existente foi ligado ao inventário e o teste de regressão foi reforçado.

**Teste:** `test_enthrall_2024_is_mapped_and_applies_perception_penalty_except_combatants`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 128](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=128).
## Vigésima primeira rodada — Eterealidade (*Etherealness*)

**ID:** `55-eterealidade` · **Página impressa:** 128 · **Estado:** Revisada e corrigida.

A ficha corresponde ao 7º círculo, Conjuração; Bardo, Clérigo, Feiticeiro, Bruxo e Mago; ação, Pessoal, V/S, duração até 8 horas. O cotejo confirmou a Fronteira Etérea, movimentação vertical com custo dobrado, percepção monocromática até 60 pés, restrição de interação entre planos, retorno ao espaço correspondente e deslocamento/dano caso o espaço esteja ocupado, além do término imediato quando conjurada no Plano Etéreo ou fora de um plano fronteiriço. A divergência estava na progressão: a ficha dizia até três criaturas “no total” para qualquer espaço superior. O SRD concede até três criaturas por nível de espaço acima do 7º; removida a restrição indevida.

**Teste:** `test_etherealness_2024_matches_border_plane_movement_and_shunting` protege a progressão e os demais detalhes de movimento e retorno.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 128](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=128).
## Vigésima segunda rodada — Retirada Acelerada (*Expeditious Retreat*)

**ID:** `55-retirada-expedita` · **Página impressa:** 129 · **Estado:** Revisada, sem alteração de catálogo.

A ficha existente corresponde ao SRD 5.2.1: 1º círculo, Transmutação; Feiticeiro, Bruxo e Mago; Ação Bônus; Pessoal; V/S; Concentração até 10 minutos. A regra de 2024 exige a ação Disparada imediatamente no momento da conjuração e permite usá-la novamente como Ação Bônus em cada turno subsequente enquanto a magia durar. Os dois efeitos já estão registrados no catálogo e cobertos por teste; nenhuma alteração em `SpellLibrary.kt`.

**Teste:** `test_expeditious_retreat_2024_takes_dash_when_cast_and_bonus_action_later`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 129](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=129).
## Vigésima terceira rodada — Olhar Voraz (*Eyebite*)

**ID:** `55-olhar-maligno` · **Página impressa:** 129 · **Estado:** Revisada, sem alteração de catálogo.

A ficha existente corresponde ao 6º círculo, Necromancia; Bardo, Feiticeiro, Bruxo e Mago; ação, Pessoal, V/S, Concentração até 1 minuto. Foram cotejados os três efeitos: Sono (Inconsciente até sofrer dano ou alguém usar uma ação para despertá-lo), Pânico (Amedrontado, ação Disparada e movimento de afastamento; encerra ao fim de turno a pelo menos 60 pés e sem visão do conjurador) e Náusea (Envenenado). A regra de usar Ação Mágica em turnos posteriores para afetar outra criatura e a proibição de repetir o alvo que teve sucesso na salvaguarda também estão presentes. Nenhuma alteração no código; o ID existente foi ligado ao inventário.

**Teste:** `test_eyebite_2024_matches_three_effects_and_repeat_magic_action`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 129](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=129).
## Vigésima quarta rodada — Fabricar (*Fabricate*)

**ID:** `55-fabricar` · **Página impressa:** 129 · **Estado:** Revisada, sem alteração de catálogo.

Conferidos 4º círculo, Transmutação; Mago; 10 minutos; alcance 120 pés (36 m); V/S; Instantânea. A ficha permite converter matérias-primas visíveis em produtos acabados do mesmo material. O limite é objeto Grande em Cubo de 10 pés (3 m) ou oito Cubos contíguos de 5 pés (1,5 m), com material suficiente. Para metal, pedra e outras substâncias minerais, o limite é objeto Médio em Cubo de 5 pés. A qualidade depende da matéria-prima; criaturas e itens mágicos não podem ser criados; itens que exigem alto grau de perícia, como armas e armaduras, dependem de proficiência nas Ferramentas de Artesão usadas. Todos os pontos já estavam presentes na ficha; o teste foi ampliado e o inventário foi ligado ao ID.

**Teste:** `test_fabricate_2024_matches_material_size_skill_and_quality_limits`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 129](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=129).

## Vigésima quinta rodada — Fogo das Fadas e Rogar Maldição (*Faerie Fire*, *Bestow Curse*)

### Fogo das Fadas — *Faerie Fire*

**IDs:** `55-fogo-das-fadas` e `55-fogo-fadas` · **Página impressa:** 129 · **Estado:** Revisada e corrigida.

O SRD 5.2.1 determina que objetos no Cubo de 6 m são delineados automaticamente; criaturas só ficam delineadas se falharem na salvaguarda de Destreza. Objetos e criaturas afetados emitem Penumbra em raio de 3 m, não recebem benefício da condição Invisível e concedem Vantagem em ataques contra eles quando o atacante consegue vê-los. A síntese anterior omitia o delineamento automático de objetos e a emissão de Penumbra, e não explicitava a diferença entre objetos e criaturas na salvaguarda. A regra comum foi aplicada aos dois IDs, sem fundi-los.

**Teste:** `test_faerie_fire_2024_outlines_objects_automatically_and_creatures_on_failed_save`.

### Rogar Maldição — *Bestow Curse*

**ID:** `55-maldicao` · **Página impressa:** 112 · **Estado:** Revisada e corrigida.

A ficha misturava opções da versão anterior da magia com a lista do SRD 5.2.1. Foram removidas a opção de impor Desvantagem em testes de Concentração e a opção incorreta de conceder Vantagem nos ataques contra o alvo. As quatro opções atuais são: Desvantagem em testes e salvaguardas de um atributo; Desvantagem nos ataques do alvo contra o conjurador; salvaguarda de Sabedoria no início de cada turno para evitar ser forçado a Esquivar; ou 1d8 necrótico adicional sempre que o conjurador causar dano ao alvo com uma jogada de ataque ou magia. A progressão de duração por espaço superior foi preservada e conferida separadamente.

**Teste:** `test_bestow_curse_2024_uses_all_four_srd_options_and_upcasting`.

**Fontes primárias:** [SRD 5.2.1, página impressa 129, Fogo das Fadas](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=129) e [página impressa 112, Rogar Maldição](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=112).


## Vigésima sexta rodada — Golpe Brilhante (*Shining Smite*)

**ID:** `55-golpe-brilhante` · **Página impressa:** 162 · **Estado:** Revisada e corrigida.

Conferidos 2º círculo, Transmutação, Paladino; Ação Bônus imediatamente após acertar uma criatura com arma corpo a corpo ou Ataque Desarmado; alcance Pessoal; componente V; dano radiante adicional de 2d6 e progressão de +1d6 por nível do espaço acima do 2º. Até o fim da magia, o alvo emite Luz Plena em raio de 1,5 m, concede Vantagem nas jogadas de ataque contra ele e não pode se beneficiar da condição Invisível. **Divergência corrigida:** a duração local constava como “1 minuto”, mas o SRD exige **Concentração, até 1 minuto**. Os demais campos mecânicos estavam alinhados à fonte.

**Teste:** `test_shining_smite_2024_matches_srd_duration_light_and_upcast`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 162](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=162).


## Vigésima sétima rodada — Toque Chocante (*Shocking Grasp*)

**ID:** `55-toque-chocante` · **Página impressa:** 162 · **Estado:** Revisada e corrigida.

O ID já existia no catálogo 2024, mas não estava ligado no inventário. O cotejo confirmou truque de Evocação para Feiticeiro e Mago; ação, Toque, V/S e duração instantânea; ataque mágico corpo a corpo; 1d8 de dano elétrico e progressão para 2d8, 3d8 e 4d8 nos níveis de personagem 5, 11 e 17. Em acerto, o alvo não pode realizar Ataques de Oportunidade até o início do próximo turno dele. **Divergência corrigida:** removida apenas da ficha 2024 a Vantagem contra alvos usando armadura metálica, regra presente na ficha 2014 mas ausente no texto do SRD 5.2.1. A entrada 2014 e sua Vantagem foram preservadas e protegidas por assertion separada. Também foram adicionados os mapeamentos de identidade dos dois IDs por edição.

**Teste:** `test_shocking_grasp_2024_matches_srd_and_keeps_2014_metal_armor_rule_separate`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 162](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=162).


## Vigésima oitava rodada — Silêncio (*Silence*)

**IDs:** `5e-silencio` e `55-silencio` · **Página impressa:** 162 · **Estado:** Revisada, sem alteração mecânica.

O registro SRD 5.2.1 corresponde a 2º círculo, Ilusão; Bardo, Clérigo e Patrulheiro; 1 ação ou ritual; alcance de 36 m; V/S; Concentração por até 10 minutos; esfera de 6 m de raio. Nenhum som pode ser criado dentro da esfera ou atravessá-la. Criaturas e objetos inteiramente dentro dela têm Imunidade a dano Trovejante; somente criaturas inteiramente dentro da área ficam Surdas. Magias com componente Verbal não podem ser conjuradas dentro da esfera. A ficha já estava mecanicamente correta no helper compartilhado; o inventário não tinha o ID vinculado e a identidade canônica dos dois registros por edição não estava cadastrada. Ambos os IDs foram mapeados sem fundir as edições.

**Teste:** `test_silence_2024_matches_srd_and_keeps_creature_deafened_rule_precise`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 162](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=162).


## Vigésima nona rodada — Imagem Silenciosa (*Silent Image*)

**IDs:** `5e-imagem-silenciosa` e `55-imagem-silenciosa` · **Página impressa:** 162 · **Estado:** Revisada e corrigida na edição 2024.

Conferidos 1º círculo, Ilusão; Bardo, Feiticeiro e Mago; 1 ação; alcance de 18 m; V/S/M (um pouco de lã); Concentração por até 10 minutos; imagem visual de objeto, criatura ou fenômeno em um Cubo de até 4,5 m de lado. **Divergência corrigida:** o texto 2024 dizia apenas “com uma ação” para mover e alterar a imagem, sem especificar a Ação Mágica. Também não identificava corretamente a ação Estudar nem a salvaguarda editorial correspondente: Inteligência (Investigação) contra a CD de magia. O texto foi corrigido para refletir a Ação Mágica e a ação Estudar, além de deixar explícito que objetos e criaturas podem atravessar a imagem. O registro 2014 foi preservado separadamente.

**Teste:** `test_silent_image_2024_uses_magic_action_and_study_action_separately_from_2014`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 162](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=162).


## Trigésima rodada — Simulacro (*Simulacrum*)

**IDs:** `5e-simulacro` e `55-simulacro` · **Página impressa:** 163 · **Estado:** Revisada; diferenças entre edições protegidas por teste.

O SRD 5.2.1 confirma 7º círculo, Ilusão, Mago; conjuração de 12 horas; Toque; V/S/M (rubi em pó no valor mínimo de 1.500 PO, consumido); duração até ser dissipada. A criatura original deve ser uma Besta ou Humanoide a até 3 m durante toda a conjuração. Ao final, o conjurador toca a criatura e uma pilha de gelo/neve do mesmo tamanho, que se transforma no simulacro. O simulacro é Constructo, usa as estatísticas do original, tem metade do máximo de PV e não pode conjurar esta magia. É Amigável ao conjurador e criaturas designadas; obedece comandos e age no turno do conjurador em combate. Não ganha níveis nem realiza Descansos Curtos ou Longos. Após sofrer dano, só recupera PV por reparo durante um Descanso Longo do conjurador, com componentes de 100 PO por PV, permanecendo a até 1,5 m dele. A 0 PV, volta a ser neve e derrete; uma nova conjuração destrói instantaneamente os simulacros anteriores do mesmo conjurador.

**Diferença de 2014 preservada:** a ficha antiga exige neve/gelo e parte do corpo como materiais adicionais, não concede equipamento, não recupera espaços de magia gastos e descreve reparo em laboratório alquímico. Esses detalhes não foram transportados para a ficha 2024, cujo componente consumido é apenas o rubi em pó.

**Teste:** `test_simulacrum_2024_matches_srd_and_keeps_2014_materials_separate`.

**Fonte primária:** [SRD 5.2.1 oficial, páginas impressas 162–163](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=163).


## Trigésima primeira rodada — Sono (*Sleep*)

**IDs:** `5e-sono` e `55-sono` · **Página impressa:** 163 · **Estado:** Revisada e corrigida na edição 2024.

O SRD 5.2.1 confirma 1º círculo, Encantamento; Bardo, Feiticeiro e Mago; ação; alcance de 18 m; V/S/M (uma pitada de areia ou pétalas de rosa); Concentração por até 1 minuto; esfera de 1,5 m de raio. Cada criatura escolhida na área faz salvaguarda de Sabedoria. Em falha, fica Incapacitada até o fim do próximo turno dela; ao término desse turno, repete a salvaguarda. Uma segunda falha deixa o alvo Inconsciente pela duração. O efeito termina para o alvo se sofrer dano ou se alguém a até 1,5 m usar uma ação para sacudi-lo. Criaturas que não dormem e criaturas imunes à condição Exaustão são automaticamente bem-sucedidas.

**Divergência corrigida:** a regra 2024 já indicava dois testes, mas não esclarecia que o segundo ocorre ao fim do próximo turno. A redação foi explicitada. A ficha 2014 continua separada, com sua rolagem de 5d8 e seleção de criaturas em ordem crescente de PV atuais, sem importar a nova sequência de salvaguardas.

**Teste:** `test_sleep_2024_repeats_wisdom_save_after_next_turn_and_preserves_2014_pool`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 163](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=163).


## Trigésima segunda rodada — Nevasca (*Sleet Storm*, 2024) e Tempestade de Granizo (2014)

**IDs:** `55-tempestade-granizo` e `5e-tempestade-granizo` · **Página impressa:** 163 (2024) · **Estado:** Revisadas, com correções nas duas edições.

**2024:** 3º círculo, Conjuração; Druida, Feiticeiro e Mago; 1 ação; alcance 45 m; V/S/M (um guarda-chuva em miniatura); Concentração por até 1 minuto. A área é um Cilindro de 6 m de raio e 12 m de altura, Pesadamente Obscurecido; chamas expostas se apagam e o chão é Terreno Difícil. Uma criatura que entra na área pela primeira vez em um turno ou começa o turno nela faz salvaguarda de Destreza; em falha, fica Caída e perde a Concentração. O campo de dano foi removido, pois a magia não causa dano.

**2014:** mantida a mesma duração e alcance, mas corrigida a área para Cilindro de 12 m de raio e 6 m de altura. Removidos os 5d6 de concussão indevidos. A salvaguarda de Destreza pode deixar a criatura Caída; a perda de Concentração é um teste separado de Constituição contra a CD da magia, exigido quando a criatura começa o turno na área enquanto está Concentrando. O componente material permanece poeira e gotas de água, sem substituição pelo guarda-chuva de 2024.

**Teste:** `test_sleet_storm_2024_and_2014_keep_area_and_concentration_rules_separate`.

**Fontes primárias:** [SRD 5.2.1 oficial, página impressa 163](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=163); [Basic Rules 2014, Sleet Storm](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#SleetStorm).


## Trigésima terceira rodada — Lentidão (*Slow*)

**IDs:** `55-lentidao` e `5e-lentidao` · **Página impressa:** 163 (2024) · **Estado:** Revisadas e corrigidas nas duas edições.

**2024:** 3º círculo, Transmutação; Bardo, Feiticeiro e Mago; 1 ação; alcance 36 m; V/S/M (uma gota de melaço); Concentração por até 1 minuto; até seis criaturas em um Cubo de 12 m; salvaguarda de Sabedoria inicial e repetida no fim de cada turno, encerrando o efeito em sucesso. O alvo afetado tem Deslocamento reduzido à metade, −2 na CA e salvaguardas de Destreza, não pode realizar Reações, pode usar ação ou ação bônus (não ambas), faz apenas um ataque se usar Atacar e tem 25% de chance de falhar ao conjurar uma magia com componente Somático.

**2014:** preservada a mesma duração e área, mas corrigida a regra de conjuração. Em vez dos 25% de falha somática de 2024, o alvo que tenta conjurar uma magia com tempo de conjuração de 1 ação rola 1d20; com 11 ou mais, a magia é adiada para o próximo turno, quando o alvo deve usar a ação para concluí-la, ou a magia é desperdiçada. Também foi explicitado que não pode fazer mais de um ataque corpo a corpo ou à distância, independentemente de habilidades ou itens mágicos. As salvaguardas de Sabedoria são repetidas ao fim de cada turno em ambas as edições.

**Teste:** `test_slow_2024_and_2014_keep_spell_failure_rules_separate`.

**Fontes primárias:** [SRD 5.2.1 oficial, página impressa 163](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=163); [Basic Rules 2014, Slow](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#Slow).


## Trigésima quarta rodada — Explosão Feiticeira (*Sorcerous Burst*)

**ID:** `55-explosao-feiticeira` · **Página impressa:** 163 · **Estado:** Revisada; ID do catálogo vinculado ao inventário.

Conferidos truque de Evocação para Feiticeiro; 1 ação; alcance de 36 m; componentes V/S; duração instantânea; ataque mágico à distância contra uma criatura ou objeto; 1d8 de dano de um tipo escolhido entre ácido, frio, fogo, elétrico, veneno, psíquico ou trovejante. Sempre que qualquer d8 mostrar 8, rola-se outro d8 e soma-se ao dano; a quantidade máxima de dados adicionais é limitada pelo modificador de atributo de conjuração. A progressão do truque eleva os dados básicos para 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17. O registro já estava mecanicamente alinhado ao SRD; faltavam o vínculo do ID no inventário e o alias canônico para reconhecimento.

**Teste:** `test_sorcerous_burst_2024_matches_srd_damage_types_dice_cascade_and_scaling`.

**Fonte primária:** [SRD 5.2.1 oficial, página impressa 163](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=163).


## Trigésima quinta rodada — Acudir os Moribundos (*Spare the Dying*)

**IDs:** `5e-poupar-moribundos` e `55-poupar-moribundos` · **Página impressa:** 163 · **Estado:** Revisadas; diferenças de alcance entre edições protegidas por teste.

**2024:** truque de Necromancia para Clérigo e Druida; 1 ação; alcance de 4,5 m; componentes V/S; duração instantânea. Escolha uma criatura viva no alcance com 0 PV; ela fica Estável e não recupera PV. O alcance dobra nos níveis de personagem 5 (9 m), 11 (18 m) e 17 (36 m).

**2014:** truque de Necromancia para Clérigo; 1 ação; Toque; componentes V/S; duração instantânea. Você toca uma criatura viva com 0 PV, que fica Estável e não recupera PV. Mortos-Vivos e Constructos não são afetados. A ficha antiga não recebe o alcance à distância nem a progressão do truque de 2024.

**Teste:** `test_spare_the_dying_2024_range_and_2014_touch_exceptions_stay_separate`.

**Fontes primárias:** [Basic Rules 2024, Spare the Dying](https://www.dndbeyond.com/sources/dnd/br-2024/spells#SparetheDying); [Basic Rules 2014, Spare the Dying](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#SparetheDying).


## Trigésima sexta rodada — Falar com Animais (*Speak with Animals*)

**IDs:** `5e-falar-com-animais` e `55-falar-animais` · **Estado:** Revisadas e corrigidas nas duas edições.

**2024:** 1º círculo, Adivinhação; Bardo, Druida, Patrulheiro e Bruxo; 1 ação ou ritual; alcance Pessoal; V/S; duração de 10 minutos, sem Concentração. O conjurador compreende e se comunica verbalmente com Bestas e pode usar com elas qualquer uma das opções de perícia da ação Influenciar. A ficha foi corrigida para incluir Bruxo, registrar a ação Influenciar e limitar as informações mínimas que uma Besta pode oferecer a locais e monstros próximos e ao que percebeu no último dia.

**2014:** 1º círculo, Adivinhação (ritual); Bardo, Druida e Patrulheiro; 1 ação; alcance Pessoal; V/S; duração de 10 minutos, também sem Concentração. A regra permite tentar persuadir uma Besta a realizar um pequeno favor, a critério do Mestre. **Divergências corrigidas:** removidos Concentração e Vantagem em testes de Carisma, que não constam no texto oficial de 2014. A opção de perícia Influenciar de 2024 não foi importada para a ficha antiga.

**Teste:** `test_speak_with_animals_2024_influence_and_2014_favor_remain_separate`.

**Fontes primárias:** [Basic Rules 2024, Speak with Animals](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#SpeakwithAnimals); [Basic Rules 2014, Speak with Animals](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#SpeakwithAnimals).


## Trigésima sétima rodada — Falar com os Mortos (*Speak with Dead*)

**IDs:** `5e-falar-mortos` e `55-falar-mortos` · **Estado:** Revisadas e completadas nas duas edições.

As duas versões são magias de 3º círculo, Necromancia; Bardo, Clérigo e Mago; 1 ação; alcance de 3 m; V/S/M (incenso aceso); duração de 10 minutos. O cadáver deve ter boca, não pode ter sido alvo desta magia nos últimos 10 dias, responde até cinco perguntas, conhece apenas o que sabia em vida (incluindo idiomas) e costuma responder de forma breve, enigmática ou repetitiva. A magia não devolve a alma ao corpo, apenas o espírito animador; o cadáver não aprende informações novas, não entende o que ocorreu depois da morte e não especula sobre o futuro.

**Diferença de redação preservada:** a edição 2014 diz que o cadáver não é obrigado a responder com verdade se o conjurador for hostil a ele ou se for reconhecido como inimigo. A edição 2024 usa “antagonista” no lugar de “hostil”. Ambas falham se o morto era Morto-Vivo quando morreu. Os dois IDs foram ligados ao nome canônico sem fundir os registros.

**Teste:** `test_speak_with_dead_2024_and_2014_preserve_corpse_limits_and_hostility_wording`.

**Fontes primárias:** [Basic Rules 2024, Speak with Dead](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#SpeakwithDead); [Basic Rules 2014, Speak with Dead](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#SpeakwithDead).


## Trigésima oitava rodada — Falar com Plantas (*Speak with Plants*)

**IDs:** `5e-falar-plantas` e `55-falar-plantas` · **Estado:** Revisadas e completadas nas duas edições.

**2024:** 3º círculo, Transmutação; Bardo, Druida e Patrulheiro; 1 ação; alcance Pessoal; V/S; duração de 10 minutos; Emanação imóvel de 9 m. As plantas recebem senciência e animação limitadas, podem comunicar eventos da área no último dia, incluindo criaturas que passaram, clima e outras circunstâncias, e obedecem comandos simples. A magia altera Terreno Difícil causado por plantas para terreno normal, ou terreno normal com plantas para Terreno Difícil, até o fim da magia. As plantas não arrancam raízes, mas movem galhos, gavinhas e caules para o conjurador. Criaturas Planta na área podem conversar como se compartilhassem idioma comum.

**2014:** preservados os efeitos adicionais próprios da edição: plantas podem realizar outras tarefas a critério do Mestre; podem mover livremente galhos, gavinhas e caules, mas não arrancar raízes; comunicar-se com criaturas Planta não concede influência mágica; e a magia pode libertar uma criatura Contida por plantas de Emaranhar. Esses efeitos não foram copiados para 2024.

**Teste:** `test_speak_with_plants_2024_and_2014_keep_plant_effects_separate`.

**Fontes primárias:** [Basic Rules 2024, Speak with Plants](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions#SpeakwithPlants); [Basic Rules 2014, Speak with Plants](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells#SpeakwithPlants).


## Ficha revisada — Acid Splash: diferenças entre 2014 e 2024

**SRD 5.2.1 (2024):** IDs `55-bolha-acida` e `55-respingos-acidos` · **Estado:** Revisada.

- Identidade: truque de Evocação; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S; duração instantânea.
- Área e alvos: esfera de 1,5 m de raio centrada em um ponto dentro do alcance; todas as criaturas na esfera fazem o teste de resistência de Destreza.
- Efeito: cada criatura que falhar sofre 1d6 de dano ácido; sucesso evita o dano.
- Progressão: 2d6 no nível de personagem 5, 3d6 no 11 e 4d6 no 17.
- Os dois IDs 2024 permanecem preservados e apontam para a mesma magia; as descrições foram ajustadas para explicitar a esfera, a salvaguarda e o dano, sem fundir ou apagar registros.

**SRD 5.1 (2014):** ID `5e-respingos-acidos` — Borrifo Ácido · **Conferência específica:** comparado separadamente; esta verificação não altera a contagem de revisão do SRD 5.2.1.

- Identidade: truque de Conjuração; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S; duração instantânea.
- Alvos: uma criatura visível, ou duas criaturas visíveis a até 1,5 m uma da outra.
- Efeito: cada alvo escolhido faz seu próprio teste de resistência de Destreza; em falha, sofre 1d6 de dano ácido.
- Progressão: 2d6 no nível 5, 3d6 no 11 e 4d6 no 17.
- O registro 2014 foi preservado sem importar a esfera de área da versão 2024.

A comparação confirma que os dois textos precisam permanecer distintos: em 2014 a magia seleciona uma ou duas criaturas; em 2024 ela afeta todas as criaturas na esfera. Os metadados de cada edição, especialmente escola de magia, permanecem separados.


## Ficha revisada — SRD 5.2.1 (2024): Animar Mortos

**ID:** `55-animar-mortos` · **Estado:** Revisada.

Conferência da ficha com a descrição oficial do SRD 5.2.1, p. 108:

- Identidade: Animar Mortos (*Animate Dead*); 3º círculo; Necromancia; Clérigo e Mago.
- Conjuração: 1 minuto; alcance 3 m; componentes V, S, M (gota de sangue, pedaço de carne e pitada de pó de osso); duração instantânea.
- Alvo: pilha de ossos ou cadáver de Humanoide Médio ou Pequeno; ossos geram um Esqueleto e cadáver gera um Zumbi.
- Comando: ação bônus para comandar mentalmente criaturas criadas pela magia a até 18 m; pode comandar várias simultaneamente com a mesma ordem.
- Comportamento: o conjurador determina ação e movimento do próximo turno ou emite ordem geral; sem comando, a criatura usa Esquivar e só se move para evitar dano; uma ordem persiste até a tarefa terminar.
- Controle: dura 24 horas; para renová-lo, conjure novamente na criatura antes do fim do prazo. A renovação reafirma o controle de até quatro criaturas já animadas, em vez de criar outra.
- Espaços superiores: duas criaturas mortas-vivas adicionais por nível acima do 3º; cada uma deve vir de um cadáver ou pilha de ossos diferente.

O registro existente corresponde aos campos e cláusulas mecânicas conferidos. Nenhuma alteração de regra foi necessária; foi acrescentado teste de regressão para proteger os limites de alvo, comando, duração, renovação e escalonamento.


## Ficha revisada — SRD 5.2.1 (2024): Animar Objetos

**ID:** `55-animar-objetos` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, pp. 108–109:

- Identidade: Animar Objetos (*Animate Objects*); 5º círculo; Transmutação; Bardo, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 36 m; componentes V, S; Concentração, até 1 minuto.
- Alvos: objetos não mágicos dentro do alcance que não estejam sendo vestidos ou carregados, não estejam fixados a uma superfície e não sejam Colossais. O máximo é igual ao modificador de conjuração: Médio ou menor conta como um objeto, Grande como dois e Enorme como três.
- Criaturas criadas: cada objeto se torna um Constructo com o bloco de estatísticas Objeto Animado; é aliado do conjurador e dos aliados dele, compartilha a iniciativa e age imediatamente depois do conjurador.
- Comando: ação bônus para comandar mentalmente criaturas criadas a até 150 m; múltiplas podem receber a mesma ordem. Sem comando, usam Esquivar e só se movem para evitar dano.
- Ataque Pancada: bônus de ataque igual ao modificador de ataque mágico; alcance 1,5 m; dano de Força de 1d4 + 3 (Médio ou menor), 2d6 + 3 + modificador de conjuração (Grande) ou 2d12 + 3 + modificador de conjuração (Enorme).
- Sobrevivência: ao chegar a 0 PV, a criatura retorna à forma de objeto e o dano excedente é transferido ao objeto.
- Espaços superiores: o dano de Pancada aumenta por nível acima do 5º em 1d4 (Médio ou menor), 1d6 (Grande) ou 1d12 (Enorme).

**Correções aplicadas:** a restrição indevida a objetos genericamente “em uso” foi substituída pela condição específica de estar sendo vestido ou carregado; o dano foi rotulado como Pancada e a categoria do dano básico foi normalizada para “Médio ou menor”. Um teste de regressão protege essas regras.


## Ficha revisada — SRD 5.2.1 (2024): Perdição

**IDs:** `55-desventura`, `55-perdicao` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 112:

- Identidade: Perdição (*Bane*); 1º círculo; Encantamento; Bardo, Clérigo e Bruxo.
- Conjuração: 1 ação; alcance 9 m; componentes V, S, M (uma gota de sangue); Concentração, até 1 minuto.
- Alvos: até três criaturas à escolha do conjurador que ele possa ver dentro do alcance; cada uma faz um teste de resistência de Carisma.
- Efeito: somente as criaturas que falharem subtraem 1d4 de cada jogada de ataque ou teste de resistência que fizerem antes do fim da magia.
- Espaços superiores: uma criatura adicional por nível do espaço acima do 1º.

**Correção aplicada:** a descrição passou a explicitar que as criaturas devem ser escolhidas e vistas dentro do alcance; a regra foi ajustada para deixar inequívoco que a penalidade só se aplica a quem falhar na salvaguarda. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Sinal de Esperança

**IDs:** `55-sinal-de-esperanca`, `55-farol-esperanca` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 112:

- Identidade: Sinal de Esperança (*Beacon of Hope*); 3º círculo; Abjuração; Clérigo.
- Conjuração: 1 ação; alcance 9 m; componentes V, S; Concentração, até 1 minuto.
- Alvos: qualquer número de criaturas dentro do alcance.
- Benefícios: cada alvo tem Vantagem em testes de resistência de Sabedoria e em salvaguardas contra a morte.
- Cura: sempre que um alvo receber cura durante a duração, recupera o número máximo possível de pontos de vida.

**Resultado da auditoria:** os campos e efeitos da entrada existente correspondem ao SRD. Nenhuma correção mecânica foi necessária; foi acrescentado teste de regressão para alvos, salvaguardas, duração e cura máxima.


## Ficha revisada — SRD 5.2.1 (2024): Sopro Dracônico

**ID:** `55-sopro` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 126:

- Identidade: Sopro Dracônico (*Dragon's Breath*); 2º círculo; Transmutação; Feiticeiro e Mago.
- Conjuração: 1 ação bônus; alcance Toque; componentes V, S, M (pimenta picante); Concentração, até 1 minuto.
- Alvo: uma criatura voluntária tocada.
- Efeito: a criatura pode usar a Ação Mágica para exalar um cone de 4,5 m. Cada criatura na área faz um teste de resistência de Destreza e sofre 3d6 de dano do tipo escolhido em falha ou metade em sucesso.
- Tipos: ácido, frio, fogo, elétrico ou veneno.
- Espaços superiores: +1d6 de dano por nível do espaço acima do 2º.

**Correção aplicada:** a descrição-base não explicitava que o alvo precisava ser voluntário. A qualificação foi adicionada e o teste de regressão passou a conferir em conjunto a declaração-base e a sobreposição mecânica específica de 2024.


## Ficha revisada — SRD 5.2.1 (2024): Queda Suave

**ID:** `55-queda-suave` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 130:

- Identidade: Queda Suave (*Feather Fall*); 1º círculo; Transmutação; Bardo, Feiticeiro e Mago.
- Conjuração: Reação, quando você ou uma criatura que possa ver a até 18 m cai; alcance 18 m; componentes V, M (uma pequena pena ou penugem); duração 1 minuto.
- Alvos: até cinco criaturas em queda dentro do alcance.
- Efeito: a velocidade de descida de cada criatura é reduzida para 18 m por rodada até o fim da magia.
- Aterrissagem: se uma criatura aterrissar antes do fim da magia, não sofre dano da queda e o efeito termina para ela.

**Resultado da auditoria:** campos e efeitos conferem; nenhum ajuste mecânico foi necessário. Teste de regressão adicionado para gatilho da Reação, limite de cinco criaturas, velocidade de descida e encerramento individual.

## Ficha revisada — SRD 5.2.1 (2024): Raio de Fogo

**ID:** `55-raio-de-fogo` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 132:

- Identidade: Raio de Fogo (*Fire Bolt*); truque de Evocação; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 36 m; componentes V, S; duração instantânea.
- Alvo e ataque: uma criatura ou objeto no alcance; ataque mágico à distância.
- Efeito: em um acerto, o alvo sofre 1d10 de dano de fogo. Um objeto inflamável atingido começa a queimar se não estiver sendo vestido ou carregado.
- Progressão: 2d10 no nível de personagem 5, 3d10 no 11 e 4d10 no 17.

**Correção aplicada:** a descrição em português foi reescrita para explicitar o mote de fogo, o ataque mágico à distância, o dano em caso de acerto e a condição exata para incendiar um objeto. Os campos de dano, ataque, efeito e progressão existentes foram preservados. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Medo

**ID:** `55-medo` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 130:

- Identidade: Medo (*Fear*); 3º círculo; Ilusão; Bardo, Feiticeiro, Bruxo e Mago.
- Conjuração: 1 ação; alcance Pessoal; componentes V, S, M (uma pena branca); Concentração, até 1 minuto.
- Área e salvaguarda: Cone de 9 m; cada criatura na área faz um teste de resistência de Sabedoria.
- Falha: larga tudo o que estiver segurando e fica Amedrontada pela duração.
- Movimento: em cada turno, a criatura usa a ação Disparada e se afasta do conjurador pelo caminho mais seguro, salvo se não houver para onde se mover.
- Repetição: se terminar o turno em um espaço sem linha de visão para o conjurador, faz novo teste de Sabedoria; em sucesso, a magia termina apenas para aquela criatura.

**Resultado da auditoria:** a ficha existente já representa os efeitos oficiais. Nenhuma alteração de regra foi necessária; foi acrescentado teste para proteger área, salvaguarda, perda dos itens segurados, fuga e repetição do teste ao perder linha de visão.


## Ficha revisada — SRD 5.2.1 (2024): Escudo de Fogo

**IDs:** `55-escudo-de-fogo`, `55-escudo-fogo` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 132:

- Identidade: Escudo de Fogo (*Fire Shield*); 4º círculo; Evocação; Druida, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance Pessoal; componentes V, S, M (um pouco de fósforo ou um vaga-lume); duração 10 minutos.
- Luz: o corpo emite Luz Plena em um raio de 3 m e Penumbra por mais 3 m.
- Escolha do escudo: o escudo quente concede Resistência a dano de frio; o escudo frio concede Resistência a dano de fogo.
- Retaliação: quando uma criatura a até 1,5 m acerta o conjurador com um ataque corpo a corpo, sofre 2d8 de dano de fogo (escudo quente) ou frio (escudo frio).

**Correções aplicadas:** removida a afirmação incorreta de que a magia dificulta a aproximação de criaturas; incluída a emissão de luz que estava ausente da explicação mecânica; esclarecida a correspondência entre escudo quente/frio, resistência e dano retaliatório. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Convocar Familiar

**ID:** `55-encontrar-familiar` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 130:

- Identidade: Convocar Familiar (*Find Familiar*); 1º círculo; Conjuração; Mago.
- Conjuração: 1 hora ou Ritual; alcance 3 m; componentes V, S, M (incenso aceso no valor de pelo menos 10 PO, consumido); duração instantânea.
- Forma: espírito assume uma forma animal escolhida entre as listadas ou outra Besta de ND 0; aparece em espaço desocupado no alcance; tipo Celestial, Feérico ou Ínfero, em vez de Besta.
- Combate: aliado do conjurador e aliados; age independentemente, obedece comandos, rola sua própria iniciativa e age em seu próprio turno; não pode atacar, mas pode realizar outras ações.
- Ligação telepática: comunicação telepática enquanto estiver a até 30 m; como ação bônus, conjurador vê e ouve pelos sentidos do familiar até o início do próximo turno, recebendo os benefícios de sentidos especiais.
- Entrega de toque: quando conjura uma magia com alcance Toque, o familiar pode entregá-la se estiver a até 30 m e usar sua Reação no momento da conjuração.
- Desaparecimento: ao chegar a 0 PV, desaparece e retorna quando a magia for conjurada novamente. Como Ação Mágica, pode ser dispensado temporariamente para um espaço extradimensional ou permanentemente. Enquanto temporariamente dispensado, pode ser trazido de volta como Ação Mágica para espaço desocupado a até 9 m. Ao chegar a 0 PV ou entrar no espaço extradimensional, deixa no espaço o que estiver vestindo ou carregando.
- Limite: não pode haver mais de um familiar; conjurar novamente enquanto já possui um faz com que ele adote outra forma elegível.

**Resultado da auditoria:** a ficha já contempla os detalhes e limites oficiais, inclusive os gatilhos e ações da ligação. Nenhuma correção mecânica foi necessária; foi adicionado teste de regressão para proteger as regras completas.


## Ficha revisada — SRD 5.2.1 (2024): Encontrar Armadilhas

**ID:** `55-detectar-armadilhas` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 131:

- Identidade: Encontrar Armadilhas (*Find Traps*); 2º círculo; Adivinhação; Clérigo, Druida e Patrulheiro.
- Conjuração: 1 ação; alcance 36 m; componentes V, S; duração instantânea.
- Detecção: sente qualquer armadilha dentro do alcance e da linha de visão.
- Definição: armadilha é um objeto ou mecanismo criado para causar dano ou outro perigo. Inclui efeitos como Alarme e Glifo de Proteção e armadilhas mecânicas, como fossos.
- Limites: não revela fraquezas naturais no piso, tetos instáveis ou sumidouros ocultos.
- Informação: revela que uma armadilha está presente, mas não sua localização; informa a natureza geral do perigo.

**Resultado da auditoria:** a ficha existente já preserva a definição, a linha de visão, os exemplos e os limites de detecção da regra. Nenhuma mudança mecânica foi necessária; foi adicionado teste de regressão para impedir que a magia seja interpretada como localização automática de armadilhas.


## Ficha revisada — SRD 5.2.1 (2024): Dedo da Morte

**IDs:** `55-dedo-da-morte`, `55-dedo-morte` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 131:

- Identidade: Dedo da Morte (*Finger of Death*); 7º círculo; Necromancia; Feiticeiro, Bruxo e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S; duração instantânea.
- Alvo: uma criatura que o conjurador possa ver dentro do alcance.
- Salvaguarda e dano: Constituição; 7d8 + 30 de dano necrótico em falha ou metade em sucesso.
- Efeito adicional: um Humanoide morto pela magia ergue-se no início do próximo turno do conjurador como Zumbi e segue suas ordens verbais.

**Resultado da auditoria:** campos, dano, salvaguarda, gatilho de morte e momento de criação do Zumbi correspondem ao SRD. Os dois IDs 2024 foram preservados e cobertos por teste, sem fundi-los nem alterar os IDs legados 2014.


## Ficha revisada — SRD 5.2.1 (2024): Bola de Fogo

**ID:** `55-bola-fogo` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 131:

- Identidade: Bola de Fogo (*Fireball*); 3º círculo; Evocação; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 45 m; componentes V, S, M (uma bola de guano de morcego e enxofre); duração instantânea.
- Área: esfera de 6 m de raio centrada em um ponto dentro do alcance.
- Efeito: cada criatura na esfera faz salvaguarda de Destreza; sofre 8d6 de dano de fogo em falha ou metade em sucesso.
- Exceções: a explosão contorna esquinas; objetos inflamáveis na área que não estejam sendo vestidos ou carregados começam a queimar.
- Espaços superiores: +1d6 de dano por nível do espaço acima do 3º.

**Correção de mapeamento:** o registro `55-bola-fogo` já existia na ficha 2024, com os efeitos e campos confirmados, mas estava ausente do mapa canônico de nomes e aparecia como “Pendente de mapeamento” no inventário. O ID foi vinculado explicitamente a *Fireball* / “Bola de Fogo” no mapa canônico e registrado no inventário. O registro `5e-bola-fogo` de 2014 foi preservado e não foi auditado nem alterado nesta etapa.


## Ficha revisada — SRD 5.2.1 (2024): Vitalidade Vazia

**ID:** `55-vida-falsa` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 129, e com a regra geral de Pontos de Vida Temporários, p. 18:

- Identidade: Vitalidade Vazia (*False Life*); 1º círculo; Necromancia; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance Pessoal; componentes V, S, M (uma gota de álcool); duração instantânea.
- Efeito: recebe 2d4 + 4 PV temporários.
- Espaços superiores: recebe 5 PV temporários adicionais por nível do espaço acima do 1º.
- Duração dos PV temporários: permanecem até serem perdidos ou até o personagem concluir um Descanso Longo.
- Não acumulação: PV temporários não se somam; quando recebe novos PV temporários, o personagem escolhe manter os atuais ou substituí-los pelos novos.

**Correção aplicada:** removida a frase incorreta de que os PV temporários durariam “até a magia terminar”. Como a magia tem duração Instantânea, a persistência dos PV temporários segue a regra geral: até serem esgotados ou até o próximo Descanso Longo. A ficha também explicita a regra de não acumulação e a escolha entre valores atuais e novos. Teste de regressão atualizado.


## Ficha revisada — SRD 5.2.1 (2024): Palavra Curativa

**ID:** `55-palavra-curativa` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 139:

- Identidade: Palavra Curativa (*Healing Word*); 1º círculo; Abjuração; Bardo, Clérigo e Druida.
- Conjuração: 1 ação bônus; alcance 18 m; componente V; duração instantânea.
- Alvo: uma criatura à escolha do conjurador que ele possa ver dentro do alcance.
- Efeito: o alvo recupera 2d4 + modificador do atributo de conjuração em PV.
- Espaços superiores: a cura aumenta em 2d4 por nível do espaço acima do 1º.

**Correção aplicada:** removida a restrição “não afeta mortos-vivos nem constructos”, que não consta no texto do SRD 5.2.1. A descrição agora explicita a escolha de uma criatura visível no alcance, sem impor restrições de tipo de criatura que não existem na versão de 2024. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Repreensão Diabólica

**ID:** `55-retaliacao-infernal` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 140:

- Identidade: Repreensão Diabólica (*Hellish Rebuke*); 1º círculo; Evocação; Bruxo.
- Conjuração: Reação, em resposta a sofrer dano de uma criatura que você possa ver a até 18 m; alcance 18 m; componentes V, S; duração instantânea.
- Alvo: a criatura que causou o dano.
- Salvaguarda e dano: teste de resistência de Destreza; 2d10 de dano de fogo em falha ou metade em sucesso.
- Espaços superiores: +1d10 de dano por nível do espaço acima do 1º.

**Resultado da auditoria:** o gatilho da reação, o alcance, o alvo, a salvaguarda, o dano e a progressão já estavam corretos no registro. Nenhuma correção mecânica foi necessária; teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Névoa Obscurecente

**ID:** `55-nevoa` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 133:

- Identidade: Névoa Obscurecente (*Fog Cloud*); 1º círculo; Conjuração; Druida, Patrulheiro, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 36 m; componentes V, S; Concentração, até 1 hora.
- Área: esfera de névoa com raio de 6 m, centrada em um ponto dentro do alcance.
- Efeito: a esfera é Pesadamente Obscurecida.
- Dissipação: dura até o fim da Concentração ou até ser dispersada por vento forte, como o produzido por Lufada de Vento.
- Espaços superiores: o raio aumenta em 6 m por nível do espaço acima do 1º.

**Resultado da auditoria:** área, obscurecimento, Concentração, condição de dissipação e progressão estavam corretos. Nenhuma correção mecânica foi necessária; teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Graxa

**ID:** `55-gordura` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 137:

- Identidade: Graxa (*Grease*); 1º círculo; Conjuração; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S, M (um pouco de torresmo ou manteiga); duração 1 minuto.
- Área: graxa não inflamável cobre o chão em um quadrado de 3 m e o transforma em Terreno Difícil.
- Gatilho inicial: quando a graxa surge, cada criatura que já esteja na área faz um teste de resistência de Destreza ou fica Caída.
- Gatilhos contínuos: uma criatura que entrar na área ou terminar o turno nela também faz o teste de Destreza ou fica Caída.

**Correção aplicada:** a ficha anterior usava “começar o turno” no lugar de “terminar o turno” e não deixava explícito o teste de quem já estava na área quando a magia surgiu. A descrição e a regra mecânica foram corrigidas para cobrir os três gatilhos exatos. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Graxa

**ID:** `55-gordura` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 137:

- Identidade: Graxa (*Grease*); 1º círculo; Conjuração; Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S, M (um pouco de torresmo ou manteiga); duração 1 minuto.
- Área: graxa não inflamável cobre o chão em um quadrado de 3 m e o transforma em Terreno Difícil.
- Gatilho inicial: quando a graxa surge, cada criatura que já esteja na área faz um teste de resistência de Destreza ou fica Caída.
- Gatilhos contínuos: uma criatura que entrar na área ou terminar o turno nela também faz o teste de Destreza ou fica Caída.

**Correção aplicada:** a ficha anterior usava “começar o turno” no lugar de “terminar o turno” e não deixava explícito o teste de quem já estava na área quando a magia surgiu. A descrição e a regra mecânica foram corrigidas para cobrir os três gatilhos exatos. Teste de regressão adicionado.

## Ficha revisada — SRD 5.2.1 (2024): Guardião da Fé

**ID:** `55-guardiao-fe` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 137:

- Identidade: Guardião da Fé (*Guardian of Faith*); 4º círculo; Conjuração; Clérigo.
- Conjuração: 1 ação; alcance 9 m; componente V; duração 8 horas.
- Manifestação: guardião espectral Grande aparece e paira em espaço desocupado visível dentro do alcance; é invulnerável e assume forma apropriada à divindade ou panteão do conjurador.
- Gatilhos: um inimigo que se mover para um espaço a até 3 m dele pela primeira vez em um turno ou começar seu turno nessa distância faz teste de resistência de Destreza.
- Efeito: sofre 20 de dano radiante em falha ou metade em sucesso.
- Limite: o guardião desaparece depois de causar 60 de dano no total.

**Correções aplicadas:** incluído o gatilho de início de turno, acrescentado o teste de resistência e o dano pela metade em sucesso. A descrição também foi ampliada para incluir o pairar e a invulnerabilidade. Teste de regressão adicionado.


## Ficha revisada — SRD 5.2.1 (2024): Raio Guia

**IDs:** `55-raio-guia`, `55-raio-guiador` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1:

- Identidade: Raio Guia (*Guiding Bolt*); 1º círculo; Evocação; Clérigo.
- Conjuração: 1 ação; alcance 36 m; componentes V, S; duração 1 rodada.
- Alvo e ataque: uma criatura dentro do alcance; ataque mágico à distância.
- Dano: 4d6 radiante em acerto.
- Marca: a próxima jogada de ataque contra o alvo antes do fim do próximo turno do conjurador tem Vantagem.
- Espaços superiores: +1d6 de dano por nível do espaço acima do 1º.

**Resultado da auditoria:** o registro existente corresponde aos campos e efeitos conferidos. Os dois IDs de 2024 continuam vinculados ao mesmo título canônico, sem criar cópia da ficha ou mesclar com a versão de 2014. Teste de regressão adicionado para dano, ataque, janela da Vantagem, progressão e aliases.


## Ficha revisada — SRD 5.2.1 (2024): Esfera Flamejante

**ID:** `55-esfera-flamejante` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 132:

- Identidade: Esfera Flamejante (*Flaming Sphere*); 2º círculo; Conjuração; Druida, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S, M (uma bola de cera); Concentração, até 1 minuto.
- Criação: esfera de fogo com 1,5 m de diâmetro em espaço desocupado no chão dentro do alcance.
- Dano por proximidade: uma criatura que terminar o turno a até 1,5 m da esfera faz salvaguarda de Destreza; sofre 2d6 de dano de fogo em falha ou metade em sucesso.
- Movimento: como Ação Bônus, mover até 9 m rolando pelo chão. Se entrar no espaço de uma criatura, ela faz a salvaguarda e a esfera para de se mover naquele turno.
- Obstáculos: pode ser conduzida sobre barreiras de até 1,5 m de altura e saltar vãos de até 3 m de largura.
- Incêndio e luz: objetos inflamáveis tocados começam a queimar se não estiverem sendo vestidos ou carregados. A esfera emite Luz Plena em 6 m e Penumbra por mais 6 m.
- Espaços superiores: +1d6 de dano por nível do espaço acima do 2º.

**Correção editorial aplicada:** a regra mecânica foi reescrita para explicitar a salvaguarda, o dano e sua redução em sucesso, o movimento com Ação Bônus, os limites de obstáculos e a condição exata dos objetos inflamáveis. Teste de regressão cobre cada cláusula.


## Ficha revisada — SRD 5.2.1 (2024): Carne para Pedra

**ID:** `55-transformar-em-pedra` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 133:

- Identidade: Carne para Pedra (*Flesh to Stone*); 6º círculo; Transmutação; Druida, Feiticeiro e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S, M (uma pena de cocatriz); Concentração, até 1 minuto.
- Alvo: uma criatura que o conjurador possa ver dentro do alcance; teste de resistência de Constituição.
- Falha inicial: o alvo fica Contido pela duração e repete o teste no fim de cada turno.
- Três sucessos: a magia termina. Três falhas: o alvo fica Petrificado pela duração. Sucessos e falhas não precisam ser consecutivos; conte cada grupo até chegar a três.
- Sucesso inicial: o deslocamento do alvo fica 0 até o início do próximo turno do conjurador.
- Constructos: têm sucesso automático na salvaguarda.
- Concentração completa: se o conjurador mantiver a Concentração durante toda a duração possível, o alvo permanece Petrificado até a condição ser encerrada por Restauração Maior ou magia semelhante.

**Resultado da auditoria:** o registro já inclui os efeitos específicos de 2024, sem importar a condição de que o alvo tenha corpo de carne da redação de 2014. Teste de regressão adicionado para a sequência de salvaguardas, resultado inicial, regra de Constructos e Petrificação prolongada.


## Ficha revisada — SRD 5.2.1 (2024): Forma Gasosa

**ID:** `55-forma-gasosa` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, pp. 134–135:

- Identidade: Forma Gasosa (*Gaseous Form*); 3º círculo; Transmutação; Feiticeiro, Bruxo e Mago.
- Conjuração: 1 ação; alcance Toque; componentes V, S, M (um pouco de gaze); Concentração, até 1 hora.
- Alvo: uma criatura voluntária tocada; ela e tudo o que veste e carrega se transformam em nuvem de névoa.
- Movimento: somente deslocamento de voo de 3 m, podendo pairar; pode entrar e ocupar o espaço de outra criatura e atravessar aberturas estreitas.
- Defesas: Resistência a dano Contundente, Perfurante e Cortante; Imunidade à condição Caído; Vantagem em testes de resistência de Força, Destreza e Constituição.
- Limite ambiental: líquidos são tratados como superfícies sólidas.
- Restrições: não pode falar, atacar, conjurar magias ou manipular objetos. O que estiver carregando ou segurando não pode ser largado, usado ou manipulado.
- Encerramento: a magia termina para o alvo se ele chegar a 0 PV ou usar uma Ação Mágica para encerrá-la.
- Espaços superiores: uma criatura adicional por nível do espaço acima do 3º.

**Correção aplicada:** a ficha agora distingue tudo o que a criatura veste do que carrega ou segura. A restrição de largar, usar ou interagir aplica-se aos objetos carregados/segurados, como no SRD; a descrição também foi ajustada para “nuvem de névoa”. Teste de regressão atualizado para impedir que a restrição seja estendida indevidamente aos itens vestidos.


## Ficha revisada — SRD 5.2.1 (2024): Gaiola de Força

**IDs:** `55-gaiola-de-forca`, `55-jaula-forca` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 134:

- Identidade: Gaiola de Força (*Forcecage*); 7º círculo; Evocação; Bardo, Bruxo e Mago.
- Conjuração: 1 ação; alcance 30 m; componentes V, S, M (pó de rubi no valor de pelo menos 1.500 PO, consumido); Concentração, até 1 hora.
- Estrutura: prisão imóvel e Invisível de força mágica. O conjurador escolhe jaula (cubo de até 6 m de lado, barras de 1,3 cm de diâmetro espaçadas 1,3 cm) ou caixa sólida (cubo de até 3 m de lado).
- Captura: criaturas completamente dentro ficam presas; criaturas apenas parcialmente dentro ou grandes demais são empurradas para fora até ficarem totalmente fora.
- Caixa sólida: impede a passagem de matéria e bloqueia magias conjuradas para dentro ou para fora da área. A jaula tem barras e intervalos.
- Fuga: não é possível sair por meios não mágicos. Teletransporte ou viagem planar exige teste de resistência de Carisma; sucesso permite sair, falha impede a saída e desperdiça o uso da magia ou efeito.
- Plano Etéreo: a prisão também se estende ao Plano Etéreo e bloqueia viagem etérea.
- Dissipação: Dissipar Magia não encerra a prisão.

**Resultado da auditoria:** os dados e efeitos estavam corretos no registro. O teste existente foi ampliado para cobrir os dois formatos, dimensões, espaçamento das barras, criaturas parcialmente dentro, bloqueio de fuga planar e a imunidade a Dissipar Magia. Os dois aliases de 2024 foram preservados.


## Ficha revisada — SRD 5.2.1 (2024): Portal

**IDs:** `55-portal`, `55-portao` · **Estado:** Revisada.

Conferência com a descrição oficial do SRD 5.2.1, p. 134:

- Identidade: Portal (*Gate*); 9º círculo; Conjuração; Clérigo, Feiticeiro, Bruxo e Mago.
- Conjuração: 1 ação; alcance 18 m; componentes V, S, M (diamante no valor de pelo menos 5.000 PO); Concentração, até 1 minuto.
- Destino: um espaço desocupado que o conjurador possa ver dentro do alcance e uma localização precisa em um plano de existência diferente.
- Abertura: portal circular de 1,5 m a 6 m de diâmetro, orientável em qualquer direção; o destino pode ser visto através dele.
- Travessia: o portal tem frente e verso em cada plano, mas só pode ser atravessado pela frente. Quem atravessa surge no espaço desocupado mais próximo do outro lado.
- Bloqueio: divindades e governantes planares podem impedir a abertura em sua presença ou domínio.
- Criatura nomeada: ao conjurar, o conjurador pode pronunciar o nome exato de uma criatura específica. Pseudônimo, título ou apelido não funciona. Se ela estiver em outro plano, o portal abre perto dela e a transporta para o espaço desocupado mais próximo do lado do conjurador.
- Agência: a criatura transportada não fica sob controle do conjurador, não se torna aliada nem é obrigada a cooperar; pode sair, atacar ou ajudar conforme decisão do Mestre.

**Correção aplicada:** a descrição 2024 agora explicita que o destino deve ser uma localização precisa em um plano diferente. O registro de 2014 (`5e-portal`) foi preservado sem alteração, e um teste garante que a nova redação não seja aplicada à edição antiga.

## Ficha revisada — SRD 5.2.1 (2024): Encontrar Montaria

**ID:** `55-encontrar-montaria` · **Estado:** Revisada e completada · **Fonte:** SRD 5.2.1, pp. 130–131.

O cotejo confirmou a ficha de 2º círculo, Conjuração, da lista do Paladino; conjuração de 1 ação, alcance de 9 m, componentes V/S e duração instantânea. A montaria aparece em um espaço desocupado dentro do alcance, é Grande, montável e tem tipo Celestial, Feérico ou Corruptor. Se o conjurador já tiver uma montaria desta magia, ela é substituída pela nova; ao conjurar novamente, também pode escolher a montaria que desapareceu ou uma diferente.

**Bloco Montaria Sobrenatural:** alinhamento Neutro; CA 10 + nível do espaço; PV 5 + 10 por nível, com um Dado de Vida d10 por nível; deslocamento 18 m e voo 18 m a partir de espaço de 4º círculo. Atributos: For 18 (+4), Des 12 (+1), Con 14 (+2), Int 6 (-2), Sab 12 (+1), Car 8 (-1); salvaguardas For +4, Des +1, Con +2, Int -2, Sab +1 e Car -1; Percepção passiva 11; telepatia a 1,6 km somente com o conjurador; ND inexistente (0 XP) e Bônus de Proficiência igual ao do conjurador.

**Características e ações:** a montaria compartilha a iniciativa e, se o conjurador ficar Incapacitado, age imediatamente após seu turno para protegê-lo. Vínculo Vital compartilha a cura recebida pelo conjurador por magia de 1º círculo ou superior quando a montaria está a até 1,5 m. Pancada Sobrenatural usa o bônus de ataque mágico e causa 1d8 + nível do espaço de dano Radiante, Psíquico ou Necrótico conforme o tipo. As três ações bônus próprias do tipo foram separadas e descritas: Toque Curativo (Celestial), Passo Feérico (Feérico) e Olhar Terrível (Corruptor), cada uma recuperada após Descanso Longo. O Passo Feérico agora especifica que a montaria e o cavaleiro surgem em espaço desocupado escolhido pelo conjurador, dentro de 18 m da montaria.

**Correções aplicadas:** completados alinhamento, salvaguardas, ND/XP e Bônus de Proficiência; esclarecida a substituição de uma montaria ainda ativa; detalhadas as ações bônus específicas e a escolha do espaço desocupado no teleporte. Nenhuma ficha 2014 ou de suplemento foi alterada.

**Regressão:** o teste `test_find_steed_2024_matches_full_otherworldly_steed_stat_block_and_actions` valida classificação, conjuração, substituição, atributos, salvaguardas, proficiência, telepatia, características e as três ações bônus.
 
**Fonte primária:** [SRD 5.2.1 oficial, descrição de Encontrar Montaria e bloco Montaria Sobrenatural, páginas impressas 130–131](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=130).

## Ficha revisada — SRD 5.2.1 (2024): Sexto Sentido

**IDs:** `55-previsao`, `55-sexto-sentido` · **Estado:** Revisada e corrigida · **Fonte:** SRD 5.2.1, página impressa 134.

O cotejo confirmou: 9º círculo, Adivinhação; Bardo, Druida, Bruxo e Mago; conjuração de 1 minuto; alcance Toque; componentes V, S, M (uma pena de beija-flor); duração de 8 horas. O alvo deve ser uma criatura voluntária. Durante a duração, recebe Vantagem em todos os Testes de D20, enquanto outras criaturas têm Desvantagem nas jogadas de ataque contra ele. A magia termina antecipadamente se o conjurador a conjurar novamente.

**Divergência corrigida:** uma sobrescrita compartilhada aplicava aos dois IDs 2024 o texto de 2014: impossibilidade de ser Surpreendido e Vantagem separada em jogadas de ataque, testes de habilidade e testes de resistência. Essa redação não corresponde ao SRD 5.2.1 e omitia a cláusula de encerramento ao conjurar novamente.

**Correção aplicada:** a sobrescrita foi separada por edição. Os IDs `55-previsao` e `55-sexto-sentido` agora usam Testes de D20 e o encerramento antecipado de 2024. O ID `5e-previsao` continua com a regra de 2014; nenhuma ficha legada foi alterada.

**Regressão:** o teste `test_foresight_2024_uses_d20_tests_and_keeps_2014_rules_separate` confere os dois IDs modernos, as respectivas atribuições de identidade e a permanência da redação 2014 isolada.

**Fonte primária:** [SRD 5.2.1 oficial, Foresight, página impressa 134](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=133).

## Ficha revisada — SRD 5.2.1 (2024): Proteger Fortaleza

**ID:** `55-guardioes-protecao` · **Estado:** Revisada e completada · **Fonte:** SRD 5.2.1, pp. 137–138.

O cotejo confirmou: 6º círculo, Abjuração; Bardo e Mago; conjuração de 1 hora; alcance Toque; componentes V, S, M (bastão de prata no valor mínimo de 10 PO); duração de 24 horas. A proteção cobre até 232 m² de piso e 6 m de altura, configurada como um quadrado de 15,2 m de lado, 100 quadrados contíguos de 1,5 m ou 25 quadrados contíguos de 3 m. Ao conjurar, o usuário escolhe indivíduos não afetados e pode definir uma senha dita em voz alta a até 1,5 m da área protegida.

**Quatro grupos de efeitos:** corredores com névoa Pesadamente Obscurecida e 50% de chance de confundir a direção em interseções; portas trancadas como por Tranca Arcana, com até dez ocultadas por ilusão; escadas preenchidas por teias que se regeneram em 10 minutos; e um efeito mágico adicional escolhido entre Luzes Dançantes, Boca Mágica, Nuvem Fétida, Lufada de Vento ou Sugestão, preservando as quantidades, locais e condições de cada opção.

**Correções aplicadas:** detalhados os formatos possíveis da área, a distância e forma de ativação da senha, a confusão direcional, a tranca das portas, a regeneração das teias e as condições de cada efeito adicional. Também foi explicitado que Dissipar Magia não encerra a magia principal: apenas os quatro grupos de efeitos podem ser dissipados; quando todos forem dissipados, a magia termina. A conjuração diária durante 365 dias na mesma área mantém a magia até a dissipação de todos os efeitos.

**Regressão:** o teste `test_guards_and_wards_2024_matches_layout_password_four_effects_and_dispel_rules` protege os parâmetros de conjuração, as dimensões e configurações da área, a senha, os quatro efeitos e a regra de dissipação.

**Fonte primária:** [SRD 5.2.1 oficial, Guards and Wards, páginas impressas 137–138](https://media.dndbeyond.com/compendium-images/srd/5.2/SRD_CC_v5.2.1.pdf#page=137).
