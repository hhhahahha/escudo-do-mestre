# Estado do projeto — EDM2.0 v2.39

**Versão principal:** EDM2.0 v2.39 / versionCode 142.  
**Branch principal:** `main`, commit `141d2f480a028677dd49a13dac69b432d6c0f4dd`.  
**PR #58:** integrada em 16 de dezembro de 2026.  
**CI pós-merge:** execução #2001 aprovada; testes, auditoria, compilação Android, assinatura e verificação passaram.  
**R8/minificação:** desativado; manter esta configuração até que exista plano separado, testes e evidência de que o catálogo não será removido.  
**Base de estabilidade:** a linha 2.38 foi preservada; a 2.39 altera apenas a seleção/filtragem das bibliotecas de magia e remove a abordagem de pacotes compactados.

## Próxima atualização — EDM2.0 v2.40

**Objetivo:** auditoria editorial exclusiva das magias já presentes no catálogo.  
**Branch:** `audit/editorial-audit-v240`, criada sobre a `main` da 2.39.  
**Alvo de versão:** versionName 2.40 / versionCode 143, ainda não aplicado ao build.
**Última CI:** head `5d9f72073c52cfc1d95351b82e8e703d6cf38453` aprovado nas execuções #49863892808 (push) e #49863904127 (pull_request). Testes de bibliotecas ativáveis, auditoria, compilação Android, geração do APK assinado, verificação da assinatura e empacotamento do projeto-fonte passaram. APK ainda precisa de instalação e teste manual em dispositivo.  
**Escopo:** conferir cada ficha contra a fonte correta, edição, publicação e errata; manter as regras de 2014 e 2024 independentes.

A 2.40 não deve alterar interface, downloads, compactação, sincronização, armazenamento ou arquitetura do APK. Não adicionar novos livros nesta entrega. Correções de catálogo só entram com evidência documentada e teste de regressão.

### Ponto de controle atual — inventário SRD 5.2.1 (16 de dezembro de 2026)

- Inventário-mestre criado em `SRD_5_2_1_INVENTORY.md`, com as **339 magias** do SRD 5.2.1 e distribuição por círculo.
- **62 fichas revisadas individualmente**: 14 da primeira rodada e seis rodadas adicionais de 8 fichas. O inventário liga 162 títulos oficiais a IDs candidatos; 100 desses ainda aguardam cotejo. Outros 177 títulos permanecem sem ID local ligado. No total, **277 fichas ainda aguardam revisão integral**; o grupo SRD 5.2.1 não está concluído.
- Correções da segunda rodada: Augúrio, Banimento, Barreira de Lâminas, Bênção, Bom Fruto e Bordão Místico. Aura da Vida e Pele de Árvore foram conferidas sem ajustes.
- Terceira rodada: Befuddlement, Black Tentacles, Blight, Blindness/Deafness, Blink, Blur, Burning Hands e Call Lightning; correções aplicadas a Befuddlement, Blight, Blindness/Deafness, Blink, Blur e Call Lightning. Black Tentacles e Burning Hands foram confirmadas sem ajustes.
- Quarta rodada: Charm Person, Chill Touch, Chromatic Orb, Circle of Death, Clone, Cloudkill, Color Spray e Command. Corrigidos Charm Person, Chill Touch, Chromatic Orb, Clone, Cloudkill e Color Spray; Circle of Death e Command foram confirmadas sem ajustes.
- Quinta rodada: Commune, Commune with Nature, Comprehend Languages, Compulsion, Cone of Cold, Confusion, Conjure Animals e Conjure Celestial. Corrigidos Commune, Cone of Cold e Confusion; as outras cinco foram conferidas sem alterações nos campos auditados.
- Sexta rodada: Conjure Elemental, Conjure Fey, Conjure Minor Elementals, Conjure Woodland Beings, Contact Other Plane, Contagion, Contingency e Continual Flame. Corrigidas três progressões de dano, o resultado de falha de Contact Other Plane e o gatilho de Contingency; as outras três conferidas sem divergências nos campos auditados.
- Sétima rodada: Control Water, Control Weather, Counterspell, Create Food and Water, Create or Destroy Water, Create Undead, Creation e Cure Wounds. Corrigidos Control Water, Create or Destroy Water, Create Undead, Creation e Cure Wounds; as outras três foram conferidas sem divergências.
- Oito testes de regressão acrescentados na quarta rodada e oito na quinta em `tools/tests/test_v240_spell_editorial_review.py`.
- Arquivos de catálogo, matriz e testes alterados exclusivamente na branch `audit/editorial-audit-v240`. Nenhuma alteração na `main`, interface, arquitetura, armazenamento ou funções do APK.
- **Validação pendente:** CI do novo head após as alterações e teste manual do APK em dispositivo. A aprovação de CI do commit anterior não valida este novo commit.
- PR #59 continua em draft. Não integrar nem publicar v2.40 até concluir as 339 revisões, as etapas 2014/PHB/suplementos e o teste do dispositivo.

### Linha de base editorial verificada

A leitura direta de `overlay/SpellLibrary.kt` na versão principal encontrou **1.054 declarações e 1.052 IDs únicos**: 369 declarações/368 IDs únicos `5e-`, 385/384 `55-` e 300/300 `supp-`. A extração inicial deixou de contar 17 declarações feitas com argumentos nomeados/`wish(...)`; a comparação robusta com as branches históricas encontrou os mesmos 1.052 IDs únicos. Duas IDs repetem declaração: `5e-flecha-acida` e `55-inverter-gravidade`, sob consolidação por identidade no carregador. O total histórico de 1.230 não é reproduzível e é tratado como divergência de contagem/documentação, não como prova de perda.

Foram encontrados 214 campos-base genéricos de classe e 92 marcadores-base de progressão em espaços superiores. A resolução em runtime possui mapeamento para todas as 214 IDs de classe e para todas as 92 IDs de progressão; a 2.40 deve confirmar os valores contra as respectivas fontes, não apenas confiar na existência do helper.

**Estado inicial da revisão:** a matriz editorial está sendo reconciliada com os lotes de `SPELL_AUDIT.md`, por ficha e publicação. Quatorze fichas do SRD 5.2.1 (2024) foram cotejadas individualmente com a fonte primária: Sussurros Dissonantes, Fundir-se à Pedra, Mensagem, Reparar, Espinho Mental, Enfeitiçar Monstro, Acalmar Emoções, Relâmpago em Cadeia, Clarividência, Flecha Ácida, Auxílio, Alarme, Alterar-se e Amizade Animal. No primeiro lote foram corrigidas cinco divergências mecânicas: Mind Spike estava sobrescrita como truque de Evocação; Charm Monster tinha alcance incorreto e omitia uma condição de término; Calm Emotions não limitava o alvo a Humanoides nem detalhava os dois efeitos; Chain Lightning omitia o alvo inicial visível e a possibilidade de alvos adicionais serem objetos; Clairvoyance tinha alcance métrico abaixo da fonte e não registrava foco e detalhes essenciais do sensor. No lote alfabético seguinte, foram completados os gatilhos de Alarme (toque ou entrada), corrigidas as limitações de Mudar Aparência e o uso das armas naturais em Alterar-se, e corrigida a identidade inglesa de Acid Arrow para 2024, mantendo Melf's Acid Arrow na ficha 2014. Auxílio e Amizade Animal foram confirmadas sem divergência nos campos auditados. Os testes de regressão foram ampliados em `tools/tests/test_v240_spell_editorial_review.py`. Também foi corrigida a atribuição bibliográfica de Chuva de Meteoros, Ilusão Menor e Mente em Branco: as três constam no SRD 5.2.1 e são reimpressas no Player’s Handbook 2024; a fonte agora lista ambas as bibliotecas para preservar a ativação independente. A CI do head `35581988d8afb6a5585414aafba47e8a0910a207` foi aprovada na execução #49859789310: testes de regressão, auditoria, build Android, APK assinado e verificação de assinatura concluídos. A CI #2108 do head `d87c44566820881c6a39ea20e24e2e9ff59c8f85` falhou na etapa de auditoria estática porque uma assertion antiga exigia o alias de *Melf's Acid Arrow* para o ID 2024. O workflow foi corrigido para distinguir *Acid Arrow* (2024) de *Melf's Acid Arrow* (2014) e agora inclui checks das correções de Alarme e Alterar-se. Uma nova execução depois da correção ainda não foi observada; build/assinatura da v2.40 não estão aprovados por enquanto. O restante do SRD, os dois PHBs e os suplementos continuam pendentes.



---

# Candidata de recuperação de dados — EDM2.0 v2.37

**Base:** candidata v2.36, branch `feat/performance-autosave-v236`.  
**Trabalho atual:** `fix/durable-note-sync-v237`, versionName 2.37 / versionCode 138.

A v2.36 ainda permitia que a carga do Firestore substituísse toda a lista local, apagando da memória alterações que não tinham sido sincronizadas. A v2.37 troca a substituição por mesclagem, preserva fichas locais ausentes na nuvem e resolve conflitos com timestamps por ficha. Registros antigos sem timestamp mantêm prioridade local quando o conteúdo diverge.

As caixinhas têm autosave mais curto e salvamento explícito ao fechar/concluir. O checkpoint de saída aguarda até 1,5 segundo por uma gravação local confirmada no executor em segundo plano.

**Estado:** patch integrado ao overlay e assertions adicionadas à CI. Compilação/assinatura e teste físico ainda pendentes. Dados que já foram apagados do aparelho e nunca chegaram à nuvem não podem ser reconstruídos pela aplicação.

---

# Candidata de estabilidade e persistência — EDM2.0 v2.36

**Base funcional:** branch `recovery/v2.30-stable-base`, EDM2.0 v2.35 / versionCode 136.  
**Trabalho atual:** branch `feat/performance-autosave-v236`; candidata versionName 2.36 / versionCode 137.

A próxima versão concentra-se em desempenho sem reduzir a fluidez do editor e em minimizar perda de dados:

- O salvamento de notas e marcadores continua fora da thread principal e agora confirma o checkpoint local no executor dedicado.
- O rascunho de editor ativo é recolhido pelo registro de ciclo de vida em `onStop()`; o app solicita também sincronização de nuvem imediata.
- A espera da sincronização de notas após a pausa de edição foi reduzida para 700 ms, mantendo o cancelamento/coalescência dos snapshots.
- Nome e foto do perfil são salvos automaticamente após 650 ms sem edição e sincronizados ao Firestore quando a conta está pronta.
- O carregamento inicial do perfil compara timestamps local/remoto e preserva alterações locais ainda não enviadas.
- Gravações de perfil usam o executor de fundo existente; a restauração não faz `commit()` bloqueante na thread principal.

**Estado de validação:** implementação registrada na branch; CI v2.36 ainda precisa concluir. Não há teste físico executado nesta etapa.  
**Limite de recuperação:** salvar ao sair é best-effort; após desinstalar, somente dados já sincronizados à conta podem ser recuperados. Para perfil sem login, a cópia é local.

---

# Registro histórico — auditoria editorial e exportação de catálogo (14 de dezembro de 2026)

A PR #50 e os relatórios relacionados documentaram uma auditoria por fonte em uma linha anterior de desenvolvimento. O resumo histórico mencionou 1.230 registros (685 de 5.5e e 545 de 5e), mas essa soma não é reproduzível a partir do arquivo canônico `overlay/SpellLibrary.kt` no head atual.

Na preparação da v2.40, a extração direta da `main` encontrou 1.037 declarações/IDs únicos (362 5e, 375 5.5e e 300 suplementos). A comparação da lista de IDs da main com `feat/audit-export-catalogs-v231` e `recovery/v2.30-stable-base` confirmou o mesmo conjunto de 1.037 IDs. Portanto, a diferença entre 1.230 e 1.037 é tratada como divergência histórica de relatório/contagem, não como evidência de que 193 IDs tenham sido removidos.

As correções documentadas nos lotes anteriores continuam como evidência histórica, mas devem ser reconciliadas com a matriz atual por ID. Uma correção pontual ou comparação secundária não será automaticamente promovida a revisão editorial integral.

**Referências históricas mantidas:** as auditorias de SRD 5.1/5.2.1, os lotes de círculo, Tasha, Wildemount, Fizban, Arcana Unleashed, Forgotten Realms: Heroes of Faerûn, EEPC/XGE e WoW permanecem registradas em `SPELL_AUDIT.md`, `WOW_SPELL_AUDIT.md` e nos relatórios de cobertura. A 2.40 deverá consolidar seus estados sem repetir silenciosamente trabalho nem declarar conclusão sem evidência por ficha.

---

# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 14 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main` — EDM2.0 v2.28 / versionCode 129.  
**Branch de trabalho:** `feat/official-spell-packages-v229-final`.  
**PR ativa:** #48 — fundação de pacotes oficiais, em revisão.  
**Versão candidata:** EDM2.0 v2.30 / versionCode 131.  
**Pull requests:** PR #43 e #44 integradas; PR #45 encerrada como duplicata da #48; PR #32 permanece draft para revisão mecânica de WoW.  
**CI:** v2.27 (#1603), v2.28 (#1620 e #1640) e implementação anterior v2.29 (#1639) aprovadas. A CI da candidata v2.30 ainda precisa validar a interface e o APK.  
**Teste físico/emulador:** pendente; não há aparelho Android conectado nesta sessão.
## Cobertura WoW — Fase 13

Nova Gélida (Frost Nova) e Golpe do Flagelo (Scourge Strike) foram comparadas individualmente com transcrições secundárias. Os campos examinados já coincidem com o catálogo; não houve mudança de regra. A revisão e a conferência final contra o texto licenciado das 69 magias continuam abertas. A divergência de progressão de Eye Beam permanece sem decisão por falta de fonte primária.

A documentação da rodada está em [WOW_SPELL_AUDIT.md](WOW_SPELL_AUDIT.md).

## Estado integrado — EDM2.0 v2.27

- PR #43 foi mesclada à `main`; ela também contém as alterações da PR #41.
- A duplicação EEPC/XGE de **Controlar Chamas** foi corrigida: a biblioteca e o seletor de coleção mostram uma ficha, preservando as duas fontes.
- A regra de deduplicação só consolida esse par porque a identidade mecânica foi conferida; variantes com diferenças continuam separadas.
- A CI #1603 aprovou auditoria estática, compilação Gradle, APK assinado, verificação de assinatura e artefato-fonte.
- A conferência visual no Android físico/emulador continua pendente.

## Candidata de conteúdo — EDM2.0 v2.28

- A biblioteca 2014 recebe a ficha **Auxílio (Aid)**, que faltava no catálogo 2014 apesar de aparecer na lista de Paladino.
- O registro inclui nível 2, Abjuração, alcance de 9 m, duração de 8 horas, até três alvos, +5 PV atuais e máximos e +5 adicionais por nível de espaço acima do 2º.
- A ficha usa o ID 2014 próprio e o alias em inglês `Aid`; a entrada 2024 permanece independente.
- A classe Paladino para **Luz do Dia** já está no mapeamento efetivo da ficha 2014; não foi criada uma segunda ficha para essa magia nem para as destruições que já usam IDs canônicos.
- A CI #1620 aprovou a declaração, classes, alias, efeito e progressão de Auxílio.

A auditoria completa da lista de 53 magias está em [PALADIN_2014_AUDIT.md](PALADIN_2014_AUDIT.md).

## Auditorias e dependências

- PR #29: encerrada como substituída. A cobertura suplementar e os blocos de invocação abrangidos já aparecem no catálogo atual; a única diferença nominal identificada era um ID alternativo de Rajada Prismática, cuja ficha 2014 já existe sob ID canônico.
- PR #37: encerrada como substituída. O helper de regras revisadas do 9º círculo 2014 já coincide com o código atual; correções EEPC/XGE antigas não foram reintroduzidas porque a main aplica a errata posterior.
- PR #40: encerrada como já incorporada. A regra de Localizar Animais ou Plantas 2014 e sua assertion já estão na main.
- PR #41: encerrada como integrada pela PR #43.
- PR #33: o inventário de Paladino tem 53 magias no escopo auditado. A candidata v2.28 adiciona Auxílio 2014, que estava ausente no head atual, sem duplicar IDs alternativos que já correspondem a fichas canônicas.
- PR #32: continua em rascunho. Os 69 IDs de WoW já existem no catálogo, mas a revisão de regras individuais permanece incompleta; não importar descrições não verificadas só para fechar a contagem.

## Cobertura de suplementos — atualização de 14 de dezembro de 2026

- *Obojima: Tales from Yatamon*: editora confirma 20 magias novas; lista nominal e cotejo das conversões 2014/2024 ainda pendentes.
- *Frontiers of Eberron: Quickstone*: sete títulos identificados no índice oficial; quatro candidatos a reimpressão/revisão, Magecraft exige comparação com *Exploring Eberron*, Gray Gaze e Orien Step aguardam cotejo mecânico.
- Esta rodada atualiza o inventário, sem adicionar fichas não verificadas. Detalhes em [SPELL_COVERAGE_AUDIT_2026-12-11.md](SPELL_COVERAGE_AUDIT_2026-12-11.md).

## Bibliotecas de magia — ativação individual por fonte

**Estado:** candidata v2.39 em desenvolvimento. O plano de pacotes GZIP/ZIP foi abandonado.

- Os catálogos completos de 5e (2014) e 5.5e (2024) permanecem embutidos no aplicativo.
- Configurações apresenta uma lista separada de livros e suplementos, cada um com um controle de ativar/desativar.
- A escolha é salva no aparelho e não remove dados.
- A seleção afeta a Biblioteca e o seletor de magias das notas.
- Reimpressões com múltiplas atribuições são mantidas quando pelo menos uma fonte relacionada está ativa.
- Magias personalizadas continuam sempre disponíveis.
- Não há download, instalação, remoção de pacotes ou exportação ZIP/GZIP da biblioteca.

A CI e a instalação no Android físico ainda precisam validar essa implementação.

## Observação sobre o histórico

As seções seguintes preservam registros de trabalho de versões anteriores. Seus status históricos de CI e PR não substituem o estado atual descrito acima.

## Busca completa de magias e sugestões garantidas — v2.25 (CI pendente)

- A busca das notas agora reutiliza o mapa completo de aliases/traduções da biblioteca, em vez de comparar apenas o nome exibido e o nome em inglês.
- Adicionado o alias “Identificação” e “Identificar” para a identidade canônica Identify, cobrindo a grafia usada no conteúdo da nota e as variantes das edições 5e/5.5e.
- As outras traduções PT-BR já existentes em spellIdentityAliases também passam a ser pesquisáveis pelo reconhecimento do editor.
- Ao tocar em um item amarelo, o algoritmo sempre retorna uma única melhor correspondência quando o catálogo está carregado; não descarta todos os candidatos por limite de pontuação nem por empate.
- A conversão só ocorre após confirmação explícita. A seleção em lote continua limitada aos nomes reconhecidos exatamente.
- Candidata v2.25 / versionCode 126. CI e teste real em dispositivo pendentes.

## Desempenho de fichas extensas — v2.24 (CI aprovada)

- O catálogo e o índice de magias são carregados fora da thread principal e reutilizados entre notas enquanto os dados das edições permanecerem iguais.
- O reconhecimento completo do texto é adiado e executado em executor de segundo plano com debounce; callbacks obsoletos são descartados se o texto mudar ou o editor fechar.
- A busca aproximada que escolhe a melhor sugestão amarela só acontece quando o usuário toca naquela linha. A abertura da nota não compara cada linha desconhecida com o catálogo inteiro.
- Caixinhas de magia sem imagem desenham o título diretamente em uma linha, sem criar StaticLayout; pincéis, TextPaint e retângulos são reutilizados.
- Os caches de miniaturas foram reduzidos e a decodificação de imagens é limitada a 1440px, diminuindo o pico de memória ao abrir a imagem de uma ficha grande.
- Candidata v2.24 / versionCode 125. CI aprovada no workflow #1583; teste real em dispositivo ainda pendente.

## Reconhecimento de magias nas notas — v2.23 (CI pendente)

- O índice reconhece traduções alternativas presentes nas notas, incluindo Acelerar/Celeridade, Contrafeitiço/Contramagia, Gravidade Reversa/Inverter Gravidade, Onda de Pulso/Onda Pulsante, Dolina/Sumidouro Gravitacional, Amarrar/Vínculo Essencial, Dádiva da Presteza/Alacridade e Bolso no Pulso/Bolso Dimensional.
- A lista de magias também reconhece o cabeçalho “Truques (à vontade)”.
- Correspondências exatas ficam azuis. Itens incertos ficam amarelos e, ao tocar, mostram somente a melhor sugestão calculada, sem lista de alternativas.
- O usuário precisa confirmar “Usar sugestão” antes da conversão; sugestões amarelas não entram na conversão em lote.
- A conversão em lote continua limitada às correspondências exatas selecionadas.
- Reutiliza os dados e as caixinhas existentes, mantendo o texto da nota até a confirmação explícita.
- Candidata v2.23 / versionCode 124; CI e teste visual em dispositivo ainda pendentes.

## Correções de rolagem e histórico — v2.20 (CI aprovada)

A PR #42 acrescenta as seguintes alterações ao editor de notas:

- O hit-testing de dados foi restringido à área real dos caracteres da expressão. Abrir painéis, tocar em espaços próximos ou selecionar outras partes do texto não deve iniciar rolagens.
- O atalho **N.DANO** configura um bônus exclusivo das expressões de dados roladas no corpo da nota, sem alterar o bônus das caixas de magia.
- A configuração do bônus permite excluir expressões com d20; modificadores isolados tratados como testes d20 também são excluídos.
- O histórico é salvo localmente por nota. Ele permanece até o usuário escolher **Limpar** dentro do histórico e confirmar.
- **Configurações → Rolagens rápidas** reúne quatro opções independentes: botões extras, rolagens dentro da nota, rolagens de dano das caixas de magia e bônus de dano nas notas. Todas começam desativadas quando ainda não há preferência salva; cada pessoa pode ativar somente as que deseja.

**Estado de validação:** a execução #1532 passou na auditoria estática, compilação, assinatura, verificação e empacotamento. Os dois artefatos foram confirmados com rótulos v2.20. A auditoria da CI também exige que as quatro opções de rolagem usem `false` como padrão nas duas leituras de preferências. Teste em dispositivo físico/emulador permanece pendente.



## Atualização da biblioteca — cotejo EEPC/XGE lotes 5 a 9 (v2.21)

Os lotes 5 a 9 completam o cotejo individual das 43 reimpressões entre *Elemental Evil Player's Companion* e *Xanathar's Guide to Everything*. As diferenças da primeira impressão em Faca de Gelo, Imolação, Investidura da Pedra e Pirotecnia foram corrigidas pela errata oficial EEPC v1.5 (2017), e as fichas EEPC ativas usam o texto corrigido. O lote 7 não encontrou diferenças mecânicas. Nos lotes 8 e 9, Onda de Maré e Redemoinho têm uma diferença de lista: o EEPC impresso lista Druida/Mago, enquanto XGE também inclui Feiticeiro; os clones EEPC agora preservam a lista impressa e os registros XGE mantêm a lista ampliada. As outras seis magias finais não apresentaram diferenças mecânicas ou de classe. A CI detectou e a biblioteca corrigiu a ausência de Mago na lista de Transmutar Rocha. Foram cotejados **43/43 pares** e preservados **86 registros independentes**, 43 por livro.

A candidata Android v2.21 / versionCode 122 inclui os lotes 5 a 9, o cotejo das 43 reimpressões e assertions para preservar fontes, registros, listas XGE e as duas diferenças de classe dos clones EEPC. A CI v2.21 foi aprovada no workflow #1562 e os dois artefatos v2.21 foram conferidos. Teste físico em dispositivo/emulador permanece pendente.

## Estado atual da aplicação

A candidata v2.19 reorganiza os atalhos de rolagem numa gaveta vertical no canto inferior direito do editor:

- ATQ, DANO e mesa de dados ficam empilhados verticalmente, em botões quadrados com fundo translúcido.
- Uma alça independente recolhe ou expande a gaveta; a preferência fica salva no aparelho.
- O bônus de dano das magias aceita expressão completa de dados e modificadores (por exemplo, 1d8+4), somada à rolagem do campo de dano das magias colecionadas.
- O botão + permite criar até oito atalhos personalizados, com rótulo e expressão próprios. Toque rola; toque longo edita ou remove.
- As configurações existentes de acerto e o bônus numérico anterior são preservados.

**Validação desta candidata:** workflows #1510 e #1511 concluídos com sucesso. Auditoria estática, compilação Gradle, APK assinado, verificação da assinatura e empacotamento do projeto-fonte aprovados. O teste visual/funcional em dispositivo ou emulador continua pendente.

## Ronda 1 — limpeza geral do projeto

Inspeção da árvore do repositório, scripts, workflow e fonte Android expandida produzida pelo build v2.17:

- Foram inventariados os arquivos da raiz, overlay e workflow, além dos 28 arquivos da fonte Android expandida.
- Os layouts de widgets, XMLs, IDs, strings, ícone e três texturas foram encontrados referenciados no código ou no manifesto.
- Na inspeção inicial da ronda 1 não foram encontrados temporários ou duplicatas na fonte expandida; a ronda 2 rastreou a geração de um backup `.orig` pelo patch e eliminou sua inclusão no artefato final.
- A auditoria CI contou 1.036 declarações de catálogo e 1.036 IDs únicos, sem duplicatas apontadas.
- Na ronda 2, os resíduos foram removidos diretamente do pacote-base e a rotina redundante de limpeza por build foi retirada de `apply-update.sh`.
- Foi corrigido um salto no script de notas: as versões históricas v1.71–v1.73 existiam no overlay, mas não eram incorporadas ao histórico de release do aplicativo. O loop agora inclui as notas v1.71–v1.99.
- A ronda 1 não apagou recursos; as inspeções aprofundadas foram concluídas nas rondas 2 e 3, e a limpeza geral está encerrada.

**Resultado:** manutenção documental e correção do script de notas concluídas. Nenhuma funcionalidade ou recurso usado foi removido.

## Ronda 2 — auditoria profunda do código e do ZIP-base (concluída)

A inspeção foi feita no pacote-base original, no código extraído e no artefato-fonte final da v2.17. A limpeza foi aplicada ao próprio `EDM2.0.zip`, e não apenas à pasta temporária do build.

Itens removidos:
- 1 workflow obsoleto `android.yml` na raiz do pacote-base (workflow ativo permanece em `.github/workflows/android.yml`).
- 1 helper de rolagem sem chamadas: `appendDiceTerm`.
- 3 geradores antigos de textura sem consumidores: `PaperGrungeOverlay`, `PaperCloudOverlay` e `PaperLeavesOverlay`.
- 1 estrutura sem consumidor: `PaperLeafMark`.
- 3 imports sem uso: `StrokeCap`, `drawscope.rotate` e `android.view.Gravity` na tela de configuração do widget.
- 2 declarações de ID XML sem referências: `widget_note_root` e `widget_note_separator`; as views e a aparência do widget foram preservadas.
- 1 cópia de segurança gerada automaticamente pelo patch (`MainActivity.kt.orig`, 407.473 bytes). O script agora a apaga após aplicar o patch, e o workflow rejeita arquivos `.orig`, `.rej`, `.bak`, `~` e `.tmp`.

Também foram removidos aproximadamente 3.010 caracteres de limpeza redundante do `overlay/apply-update.sh`, pois o ZIP-base agora já é armazenado limpo.

Resultado quantitativo:
- ZIP-base: 949.229 → 944.329 bytes; redução de 4.900 bytes.
- Arquivos no ZIP-base: 27 → 26.
- Projeto-fonte final: 28 arquivos, sem backups ou temporários.
- Os 3 assets de textura atuais, layouts ativos, widgets, catálogos de magia e dependências Gradle usadas foram preservados.

Nenhuma outra dependência Gradle, função, classe, asset ou recurso XML foi comprovadamente sem uso nesta inspeção. Não foram encontrados arquivos duplicados nem marcadores TODO/FIXME/XXX em comentários.

**Validação:** workflow #1480 passou na auditoria estática, compilação Android, verificação de assinatura e empacotamento. A cópia-fonte do artefato foi aberta e inspecionada; nenhum arquivo temporário permaneceu.

## Ronda 3 — revisão final e fechamento (concluída)

A última revisão concentrou-se em documentação, consistência dos registros de versão, workflow, recursos Android, dependências e pacote-fonte entregue.

- O README aponta para o fluxo oficial de build e identifica a candidata v2.17 / versionCode 118.
- PROJECT_STATUS, TASKS, CHANGELOG e SPELL_AUDIT foram sincronizados com o estado final das três rondas e com as execuções de CI mais recentes.
- Removida uma seção duplicada da v2.15 no CHANGELOG; preservadas as notas individuais v2.15, v2.16, v2.17 e todo o histórico incremental ainda necessário ao script.
- Corrigida a ordem cronológica das seções das rondas 1 e 2, normalizada a marcação Markdown e atualizado SPELL_AUDIT com a contagem atual de 1.036 IDs únicos e zero duplicatas.
- Confirmado que o repositório contém apenas o workflow Android ativo; o workflow temporário de inspeção da ronda 2 foi removido.
- Confirmado que os loops do apply-update.sh encontram todas as notas de versão obrigatórias mantidas no overlay.
- Revisados o Manifest, os quatro arquivos Gradle, IDs, strings, FileProvider paths, widget XML e imagens. Os três IDs de recurso declarados são referenciados; os recursos visuais e caminhos de arquivo têm consumidores.
- Revisadas as dependências e plugins diretos do Gradle. Firebase Auth/Firestore, Gson, Compose, Activity e Core aparecem usados no código; não foi comprovada dependência Gradle órfã.
- A inspeção do pacote-fonte final encontrou 28 arquivos, 2.655.450 bytes descompactados, nenhum arquivo vazio, nenhuma duplicata binária por SHA-256, nenhum backup/temporário e nenhum marcador TODO/FIXME/XXX/HACK/TEMP.
- O artefato do APK da execução #1487 tem 15.367.811 bytes; o artefato do projeto-fonte tem 1.243.485 bytes. O artefato anterior #1480 tinha 15.367.808 e 1.243.475 bytes, respectivamente: diferença de +3 bytes e +10 bytes, sem alteração funcional atribuída à limpeza.
- O ZIP-base permanece em 944.329 bytes (redução de 4.900 bytes desde os 949.229 bytes iniciais) e 26 arquivos.
- A auditoria estática e o build da execução #1487 passaram; APK assinado, assinatura verificada, projeto-fonte empacotado e artefatos salvos.

**Resultado:** nenhuma remoção adicional de código ou recurso foi justificada na terceira ronda. O único arquivo duplicado documental comprovado foi a seção repetida da v2.15, já consolidada. A limpeza geral de três rondas está concluída.

## Biblioteca de magias

A auditoria estática atual da fonte canônica overlay/SpellLibrary.kt, usando a mesma expressão de contagem do workflow Android, encontrou:

- IDs com prefixo 5e-: **361**.
- IDs com prefixo 55-: **375**.
- IDs com prefixo supp-: **300**.
- Total: **1.036 declarações e 1.036 IDs únicos**, sem declarações duplicadas.

Esses números são uma contagem estrutural dos identificadores estáticos. Magias personalizadas salvas pelo usuário não entram nessa contagem.

A biblioteca mantém D&D 5e 2014 e D&D 5.5e 2024 separadas. As 15 magias D&D Beyond Drops foram adicionadas apenas à edição 5.5e. A revisão editorial das fichas e a auditoria de materiais crossover, incluindo *D&D: World of Warcraft Gameplay Expansion*, continuam sendo tarefas de conteúdo, não duplicatas de código.

A atualização também completa os registros de *Ravenous Void* (Vazio Voraz), *Life Transference* (Transferência de Vida), *Galder's Tower* (Torre de Galder) e *Galder's Speedy Courier*, além de aplicar erratas de Xanathar a quatro magias.

## Revisão editorial em andamento

Os lotes editoriais anteriores foram integrados à branch `main` e seus builds CI documentados. A branch de trabalho `spell-contextual-rules-dec-2026`, baseada no lote 8, fecha o subconjunto de Xanathar acompanhado pela auditoria: uma verificação estática encontrou 94 identificadores `supp-xge-` e 94 casos correspondentes, todos atribuindo conteúdo ao campo `mechanics`.

Essa branch também amplia as regras de Portal/Portão em ambas as edições, esclarece que a criatura nomeada não fica sob controle nem se torna aliada automaticamente, corrige a lista de classes do registro 2014 e completa Esfera Vitriólica e Muralha de Luz. O trabalho ainda não foi integrado à `main` e não tem build CI confirmado.

O lote adicional desta revisão foi limitado à 5.5e e não alterou registros 2014. Corrige ou amplia Flecha Ácida, Mensageiro Animal, Queda Suave, Convocar Familiar, Forma Gasosa, Respingos Ácidos e Círculo da Morte com base no SRD 5.2.1. A auditoria identificou e tratou as três entradas 5.5e sem regra mecânica explícita no campo próprio; a revisão editorial dos demais registros continua pendente.

Uma segunda rodada, também limitada à 5.5e e sem alterações na edição 2014, completa Marca do Caçador, Imagem Espelhada, Esfera Flamejante, Raio Lunar, Padrão Hipnótico e Medo conforme o SRD 5.2.1.

Uma terceira rodada, também exclusiva da 5.5e, alinha Comando, Santuário, Passos Largos, Passos sem Pegadas, Localizar Objeto, Muralha de Vento, Caminhar Sobre as Águas e Vínculo Planar às regras de 2024. Foram corrigidas classes, duração, comandos, efeitos de área, detalhes de movimento, restrições e progressões.

Uma quarta rodada, exclusiva da 5.5e, atualiza Escuridão, Visão no Escuro, Luz do Dia, Sugestão, Encontrar Montaria e Muralha de Fogo. Uma quinta rodada completa Contramágica, Convocar Familiar, Encontrar Montaria, Animar Mortos e Animar Objetos. A conferência final também corrigiu Santuário para manter o encerramento do efeito e limitar o teste de cada atacante a uma vez por turno.

As alterações não criam uma nova versão do aplicativo e mantêm os campos opcionais ausentes quando não se aplicam. A branch ainda precisa de build CI e testes no aplicativo.

## Artefatos gerados

- Último conjunto totalmente confirmado: workflow #303, artefatos `EDM2.0-APK-v1.98` e `EDM2.0-PROJETO-FONTE-v1.98`.

Os artefatos confirmados estão na página do [workflow #303](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48173953966). A candidata v1.99 ainda aguarda integração e build.

## Arquitetura de atualização

A raiz do repositório não é a árvore Android extraída. O workflow usa `EDM2.0.zip` como projeto-base e aplica as alterações persistentes de `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: projeto-base utilizado na compilação.
- `overlay/SpellLibrary.kt`: fonte canônica da biblioteca.
- `overlay/spell-libraries.patch`: integração da tela na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch e substitui os arquivos overlay.
- `.github/workflows/android.yml`: validação, compilação, assinatura e geração dos artefatos.

## Evolução arquitetural planejada

A biblioteca oficial ainda está embutida em `overlay/SpellLibrary.kt`. Foi registrada a direção de migrá-la para pacotes de dados compactados e opcionais, baixáveis por edição, com consulta offline, atualização validada por versão/hash e remoção pelo usuário. As magias personalizadas deverão permanecer independentes. **Esse fluxo ainda não foi implementado** e não deve ser apresentado como recurso disponível.

## Próxima etapa

Revisar e integrar a branch `fix/spell-library-content-audit-2026-12-09`, executar o workflow Android e verificar o resultado real. Continuar a revisão editorial da biblioteca 5.5e, limpar os duplicados no código-fonte sem fundir edições diferentes e investigar o catálogo crossover separadamente. Não declarar teste em dispositivo físico quando somente a CI foi executada.


Uma sexta rodada da auditoria 5.5e revisa Conjurar Animais, Conjurar Elemental, Conjurar Elementais Menores e Conjurar Celestial, além de adicionar Conjurar Feérico, que ainda não constava no catálogo. As duplicatas de Conjurar Animais e Conjurar Elemental também foram atualizadas.

Uma sétima rodada revisa Compulsão, Tentáculos Negros, Névoa Mortal, Dominar Monstro e Dominar Pessoa, completando gatilhos de turno, testes de resistência, movimento, dano persistente, comandos e regras de Reação.

Uma oitava rodada detalha Globo de Invulnerabilidade, Desintegrar, Inverter a Gravidade, Jaula de Força, Tempestade de Fogo e Terremoto. As correções incluem barreiras contra magia, regras de desintegração, fuga de prisões, ignição e efeitos de fissuras e colapso estrutural. Todos esses lotes permaneceram restritos aos registros `55-`; nenhum deles alterou fichas 2014.

A branch `spell-contextual-rules-dec-2026` foi integrada pelo PR #11; suas alterações editoriais estão na `main`, embora não tenham sido validadas em build próprio. A nova branch `fix/spell-library-content-audit-2026-12-09` prepara a rodada seguinte de conteúdo e nomenclatura; ainda aguarda revisão, integração e CI. A biblioteca opcional compactada continua sendo uma proposta arquitetural, ainda não implementada.


## Nona rodada — padronização de nomes e dados de magias

Foi iniciada uma revisão de nomes PT-BR baseada no glossário inglês–português do SRD 5.1/5.2.1. Corrigidos nomes desatualizados ou literais em registros 2014 e 2024 sem fundir as edições. O nome original em inglês foi incluído como alias pesquisável nos registros ajustados.

As 15 magias D&D Beyond Drops receberam traduções editoriais e mantêm o título original pesquisável. Cinco fichas 2014 tiveram as regras contextuais completadas; cinco situações da 5.5e tiveram dano, salvaguarda ou ataque movidos para os campos estruturados apropriados.

Esta rodada ainda exige compilação Android e revisão manual do diff antes de ser considerada validada.
A segunda conferência de nomenclatura acrescenta 24 equivalências inglês–português do SRD; o catálogo mantém o inglês pesquisável. A regra de Sonho foi ampliada com o funcionamento do mensageiro e a condição do alvo adormecido.
A rodada passa a totalizar 160 nomes/aliases normalizados. A documentação distingue explicitamente o glossário editorial do Pocket DM das traduções oficiais da Wizards e identifica os D&D Beyond Drops como traduções editoriais.


## Décima rodada — branch em preparação

A branch `fix/spell-library-kotlin-ptbr-197` corrige a falha de compilação Kotlin identificada no workflow #301, detalha o bloco de estatísticas de Animar Objetos e amplia para 190 o mapa acumulado de nomes/aliases PT-BR e inglês. A proposta prepara o app para EDM2.0 v1.97 / versionCode 98. Ela ainda depende de revisão, integração na `main` e resultado positivo do workflow; até essa confirmação, não há APK v1.97 validado.


## Décima primeira rodada — correção de Identificar 2024

A branch `fix/identify-2024-data-198` corrige o componente material e amplia o texto de regras de **Identificar**, conforme o SRD 5.2.1. A versão candidata passa a EDM2.0 v1.98 / versionCode 99. A compilação e a assinatura desta nova candidata permanecem pendentes da CI após a integração.


## Décima segunda rodada — revisão de regras da 5.5e

A branch `fix/spell-review-1.99` corrige três registros comparados ao SRD 5.2.1: **Aprimorar Atributo**, **Aumentar/Reduzir** e **Banquete de Heróis**. A edição 2014 não foi modificada. O overlay, as notas incrementais e o workflow foram preparados para EDM2.0 v1.99 / versionCode 100; a validação Android desta candidata depende da integração e do workflow da `main`.


## Atualização de 9 de dezembro de 2026 — revisão suplementar

A base `main` está em EDM2.0 v1.99 / versionCode 100; o workflow #305 concluiu com sucesso. A branch `fix/spell-library-content-audit-2026-12-09` acrescenta 18 regras mecânicas de *Arcana Unleashed* e amplia o mapa de nomes inglês/PT-BR para 291 pares, incluindo registros de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn*. As mudanças preservam os IDs.

A branch ainda aguarda integração e build próprio. As regras de outras magias de *Forgotten Realms: Heroes of Faerûn*, a cobertura integral dos suplementos e a limpeza das declarações duplicadas permanecem pendentes. Não declarar a biblioteca completa antes da comparação individual com as fontes oficiais e dos testes funcionais.


## Continuidade da auditoria de suplementos — Tasha's Cauldron of Everything

A branch `audit/tashas-cauldron-individual-review-2026-12-09`, baseada na branch de conteúdo `fix/spell-library-content-audit-2026-12-09`, acrescenta regras individualizadas às 21 entradas TCE do catálogo. Os metadados de nomes e classes foram conferidos, os componentes materiais foram detalhados e o workflow recebeu assertions para proteger os 21 overrides.

A revisão ainda não está integrada nem possui build CI confirmado. Os nove blocos completos de estatísticas das magias de invocação não foram incorporados ao visualizador. Também permanece uma decisão de deduplicação para Lâmina do Desastre, que aparece com regras de Tasha e em uma reimpressão 2024 de FRHOF. As referências públicas permitem cotejo mecânico, mas não certificação literal contra o texto integral licenciado.


## Continuidade da auditoria de suplementos — Wildemount

Na branch `audit/tashas-cauldron-individual-review-2026-12-09), a rodada seguinte à revisão TCE acrescenta regras mecânicas individualizadas às 15 entradas de *Explorer's Guide to Wildemount*. A rodada também detalha componentes consumidos, corrige mapeamentos de classes de Cronurgia/Graviturgia e adiciona assertions para proteger as correções.

A branch ainda não está integrada e o build Android precisa ser executado após integração. As regras foram cotejadas com referências secundárias públicas; a conferência literal contra o texto licenciado permanece pendente.


## Continuidade da auditoria de suplementos — Fizban's Treasury of Dragons

Na branch `audit/tashas-cauldron-individual-review-2026-12-09`, a auditoria individual das sete magias de *Fizban's Treasury of Dragons* acrescenta os efeitos detalhados e suas progressões. O bloco de estatísticas de Invocar Espírito Dracônico também foi incorporado à ficha para que a magia não dependa de um bloco externo ausente no visualizador.

A documentação e o workflow foram atualizados com assertions. A branch ainda não tem build Android confirmado; a cópia de referência consultada não substitui o texto licenciado para conferência editorial final.


## Continuidade da auditoria de suplementos — Acquisitions Incorporated

A branch de auditoria adiciona regras individualizadas às sete magias de *Acquisitions Incorporated*. As taxas e a regra geral dos componentes de realeza foram documentadas; as classes seguem a alocação tradicional do suplemento, com a liberdade opcional de aprovação pelo Mestre registrada no relatório.

A branch ainda não foi integrada nem possui build Android confirmado. O próximo lote permanece em outros suplementos ainda cadastrados sem regras individuais.


## Continuidade da auditoria de suplementos — Strixhaven

A branch atual acrescenta regras individualizadas às cinco magias de *Strixhaven: A Curriculum of Chaos*. Foram conferidos os mapeamentos de classes, componentes, salvaguardas, restrições de teleporte e efeitos combinados de dano/cura. O workflow passou a exigir a presença dos cinco overrides.

A branch permanece sem build Android confirmado até integração e execução da CI.


## Continuidade da auditoria de suplementos — The Book of Many Things

A branch atual acrescenta regras individualizadas às três magias BMT. A ficha do Espírito da Morte agora inclui o bloco completo do Espírito Ceifador, que faltava para que o conjurador pudesse usar a invocação sem consultar um segundo registro externo. As outras duas magias receberam seus gatilhos, danos, salvaguardas e progressões.

As alterações ainda aguardam integração e CI Android.


## Continuidade da auditoria — suplementos menores

A branch `audit/tashas-cauldron-individual-review-2026-12-09` agora inclui revisão individual de dez magias provenientes de *Guildmasters' Guide to Ravnica*, *Astral Adventurer's Guide*, *Icewind Dale: Rime of the Frostmaiden*, *Lost Laboratory of Kwalish* e *Planescape: Adventures in the Multiverse*. Os efeitos, componentes, condições, destinos, progressões e classes foram documentados, e o workflow protege os dez registros.

Criar Magen agora apresenta os blocos de Demos, Galvan e Hypnos Magen dentro da ficha da magia. A branch ainda não foi integrada à `main`.


## Continuidade da auditoria — fechamento de Arcana Unleashed

A branch agora contém regras individualizadas para todas as **33/33 magias de Arcana Unleashed** do catálogo. Esta rodada completou as 13 que faltavam e acrescentou os blocos completos de estatísticas do Familiar de Batalha e do Espírito Vegetal, além de componentes, salvaguardas, danos, condições e progressões.

O workflow recebeu assertions para impedir que os novos overrides ou blocos sejam removidos. A branch ainda não foi integrada e não há build Android confirmado.


## Continuidade da auditoria — Forgotten Realms: Heroes of Faerûn e Eberron

A branch atual recebeu regras individualizadas para as 19 magias de *Forgotten Realms: Heroes of Faerûn* e para *Servo Homúnculo* de *Eberron: Forge of the Artificer*. O registro Eberron agora contém também o bloco de estatísticas da criatura. As versões de Magia de Círculo foram incluídas nas quatro fichas correspondentes.

A colisão de nome entre as duas versões de Lâmina do Desastre foi resolvida na deduplicação: FRHOF 2024 tem precedência explícita e mantém 10d6 de força/crítico com 18–20. O workflow recebeu assertions para os 20 registros e detalhes críticos. A branch ainda não foi integrada e precisa executar CI Android para confirmar compilação, assinatura e pacote do projeto-fonte.


## Consolidação da cobertura de suplementos — 9 de dezembro de 2026

A revisão desta branch fecha o inventário de **230 registros suplementares**: 94 registros de Xanathar com casos de dados verificados, 15 D&D Beyond Drops com mecânica nos próprios registros e 121 overrides individuais em outros 14 grupos de suplementos. A lista e a forma de cobertura estão detalhadas em `SPELL_AUDIT.md`.

O workflow foi ampliado para proteger cada lote de magias e agora pode executar em pull requests para a branch-base de auditoria. Ainda não há confirmação de compilação, assinatura ou artefatos desta atualização. Os três blocos de criatura usados por Criar Magen também permanecem como pendência separada.


## Atualização — nove blocos de invocação de Tasha (9 de dezembro de 2026)

A branch `audit/tashas-cauldron-individual-review-2026-12-09` recebeu os nove blocos de estatísticas de `Tasha's Cauldron of Everything`: Espírito Aberrante, Espírito Bestial, Espírito Celestial, Espírito Construto, Espírito Elemental, Espírito Feérico, Espírito Ínfero, Espírito das Sombras e Espírito Morto-Vivo.

O modelo `LibrarySpell` agora possui o campo opcional `statBlock`, renderizado em seção própria na ficha expandida e pesquisável junto dos demais dados. O campo é opcional e não altera registros personalizados anteriores. Os blocos incluem fórmulas de escalonamento, seis atributos, sentidos, idiomas, resistências/imunidades, traços, ações e variantes de forma.

As verificações do workflow foram ampliadas para exigir os nove IDs, nove títulos e os campos de Desafio e Bônus de Proficiência. A compilação Android, assinatura e empacotamento foram validados no workflow 48366134373. A PR #27 foi integrada à branch de conteúdo; a consolidação dessa branch com a main está na PR #29.


## Atualização — Demos, Galvan e Hypnos Magen (9 de dezembro de 2026)

A ficha de **Criar Magen** agora apresenta, em uma seção de estatísticas própria, as três criaturas que a magia pode criar: Demos Magen, Galvan Magen e Hypnos Magen. Cada bloco inclui CA, PV e fórmula de dados de vida, seis atributos, deslocamento, imunidades, sentidos, idiomas, Desafio/XP, bônus de proficiência, características e ações. Galvan inclui voo, ataque elétrico e descarga em linha; Hypnos inclui telepatia, Chicote Psíquico e Sugestão.

A implementação reutiliza o campo opcional `statBlock` e o componente de exibição já criado para as nove invocações de Tasha. Assim, as três fichas são consultáveis ao expandir **Criar Magen**, sem uma nova tela de criaturas ou alteração da navegação principal. Assertions foram adicionadas ao workflow para exigir os três títulos, os valores de Desafio/XP e as ações especiais.

Os valores foram conferidos com páginas públicas de referência para as fichas de *Icewind Dale: Rime of the Frostmaiden*. Essas referências secundárias não substituem o cotejo literal com o livro licenciado. O workflow [48368367763](https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48368367763) concluiu com sucesso: auditoria estática, compilação do APK assinado, verificação da assinatura e empacotamento do projeto-fonte.


## Atualização — limpeza de cinco duplicatas da biblioteca 5.5e (9 de dezembro de 2026)

Na branch `integration/supplement-audit-main-2026-12-09`, foram consolidadas cinco entradas 5.5e que apareciam duas vezes em lotes diferentes: Nuvem Incendiária, Nevasca, Conjurar Elemental, Telecinese e Muralha de Pedra. Foram preservadas as versões com regras mais completas e removidas as declarações parciais.

A mesma rodada corrigiu a ficha de Nuvem Incendiária, incluiu os efeitos de controle preciso de Telecinese e completou as dimensões, regras de cerco, suporte e resistência estrutural de Muralha de Pedra. O nome canônico em inglês e português de Nuvem Incendiária também foi incluído no mapa de pesquisa.

As assertions do workflow agora exigem exatamente uma declaração de cada uma dessas cinco magias e verificam pontos críticos das regras. Esta é uma limpeza localizada; não significa que todas as duplicatas do catálogo foram removidas.

A consolidação principal segue na PR #29. O workflow anterior da PR #29 (48370105097) passou na compilação e assinatura antes desta rodada; o novo commit, com a deduplicação e assertions adicionais, ainda precisa de CI própria.


## Correção em andamento — preservação de magias personalizadas

Foi corrigida na branch de integração da PR #29 uma colisão entre o catálogo oficial e magias criadas pelo usuário: nomes iguais não devem causar deduplicação entre origens diferentes. A rotina agora mantém a entrada oficial e a personalizada separadas e seleciona a personalizada após o salvamento. O workflow contém assertions para essa proteção; a nova execução Android e o teste funcional no aplicativo ainda estão pendentes.


## Atualização — segunda leva de deduplicação 5.5e (9 de dezembro de 2026)

A auditoria comparou os campos estruturados das duas declarações de Desintegrar, Inverter a Gravidade, Dominar Monstro, Terremoto e Tentáculos Negros. As regras, salvaguardas, áreas e progressões aplicáveis eram equivalentes. Foi preservada uma declaração canônica por ID e removida a cópia redundante.

O workflow foi ampliado para exigir uma única chamada de catálogo do tipo `sp` para cada um desses IDs e nenhuma chamada secundária do tipo `s`. Esta etapa não altera a biblioteca 2014 nem declara a deduplicação de todo o catálogo concluída. O novo commit ainda depende de CI Android própria.


## Atualização — terceira leva de deduplicação 5.5e (9 de dezembro de 2026)

A terceira leva da limpeza removeu as declarações secundárias de Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais. As fichas remanescentes preservam os detalhes mecânicos mais extensos; foram incorporados os elementos que estavam apenas nas cópias redundantes: retorno ao plano de origem/ao plano de conjuração em Banimento, possibilidade de percepção do sensor em Clarividência e resposta limitada ao conhecimento da entidade em Comunhão.

O workflow agora verifica que cada ID possui somente uma declaração e exige a presença desses detalhes. A limpeza geral de duplicatas permanece em andamento; as edições 2014 e 2024 não são fundidas.


## Atualização — quarta leva de deduplicação 5.5e (9 de dezembro de 2026)

A quarta leva consolidou cinco IDs adicionais: Explosão Solar, Ressurreição Verdadeira, Animar Objetos, Animar Mortos e Encontrar Montaria. As declarações secundárias foram removidas depois de combinar os campos distintos das fichas.

Explosão Solar mantém o componente fogo/pedra solar e a regra de Constituição que reduz o dano à metade e evita a cegueira em sucesso. Ressurreição Verdadeira mantém água benta e diamantes consumidos, cura completa, restauração do corpo/membros e possibilidade de restaurar uma criatura que morreu-viva à forma não-morta-viva. Animar Objetos preserva o bloco detalhado de Objeto Animado e seu dano por tamanho; Animar Mortos preserva os comandos detalhados e a progressão; Encontrar Montaria recebe a fórmula de CA/PV e voo por nível do espaço junto de sua ficha completa.

O workflow agora exige uma única declaração de cada ID e verifica detalhes críticos. A limpeza da biblioteca 5.5e foi concluída para os 20 pares identificados nesta auditoria de duplicações locais; ainda restam grupos duplicados na biblioteca 2014. O novo commit precisa concluir a CI Android antes de ser considerado validado.


## Atualização — primeira leva de deduplicação da biblioteca 2014 (9 de dezembro de 2026)

Foram consolidadas as duplicatas 2014 de Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais. As cópias redundantes foram removidas após comparar os campos e preservar/mesclar os detalhes mais completos.

As regras foram cotejadas com o Basic Rules/SRD 5.1 oficial: Banimento ganhou o retorno correto do alvo e progressão; Piscar passou a refletir o retorno ao espaço escolhido e os limites de percepção/interação no Etéreo; Clarividência passou a usar 1,6 km e componentes de foco específicos; Comunhão recebeu o limite de conhecimento, respostas e chance cumulativa de não resposta; Conjurar Animais recebeu o comportamento completo, desaparecimento e progressão por espaços superiores.

O workflow agora exige uma única declaração por ID e verifica os detalhes críticos. O build da consolidação prévia 5.5e (workflow 48372433496) passou; este lote 2014 ainda depende de CI própria.


## Atualização — segunda leva de deduplicação e correção 2014 (9 de dezembro de 2026)

Foram consolidados cinco IDs adicionais da biblioteca 2014: Desintegrar, Nuvem Incendiária, Terremoto, Compulsão e Conjurar Elemental. As correções não foram feitas apenas por comparação entre cópias: as regras foram cotejadas com as descrições do Basic Rules/SRD 5.1 da Wizards/D&D Beyond.

As correções críticas são: sucesso na salvaguarda de Desintegrar evita o dano; Nuvem Incendiária usa Destreza e tem gatilhos ao surgir, entrar ou terminar o turno na área; Terremoto é Evocação e inclui salvaguardas de Constituição para concentração e Destreza para queda/fissuras, além dos danos estruturais; Compulsão inclui sucesso automático de criaturas que não podem ser Enfeitiçadas; Conjurar Elemental recebe os componentes específicos de cada elemento, ND, comportamento e progressão por espaço.

O workflow passou a exigir uma declaração única por ID e verificar os efeitos críticos. A validação do commit atual permanece pendente até conclusão da CI Android.


## Atualização — conclusão da deduplicação local da biblioteca 2014 (9 de dezembro de 2026)

A revisão desta rodada consolidou as 12 declarações redundantes que ainda permaneciam na biblioteca 2014: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água. Foi preservada uma única entrada de catálogo por ID, sem misturar as edições 2014 e 2024.

Também foram completadas regras de Telecinese e Muralha de Pedra, removida a Concentração incorreta de Globo de Invulnerabilidade, detalhadas as regras de Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro e Parar o Tempo, corrigida a condição de Tentáculos Negros para Impedido e completado o bloco de Animar Objetos, incluindo o retorno à forma original e a transferência do dano excedente. Imobilizar Monstro recebeu o componente material descrito no SRD.

A varredura estática da branch encontrou 867 chamadas de catálogo s(...)/sp(...) e nenhum ID repetido. O workflow Android agora falha se uma duplicata for reintroduzida e verifica os 17 IDs 2014 auditados, além dos detalhes mecânicos críticos desta rodada.

A PR #29 foi encerrada como supersedida. A PR #30 está aberta contra a `main`, sem conflitos estruturais. A varredura global da branch de validação encontrou 872 declarações e 872 IDs únicos. A compilação do head final ainda não está confirmada: as execuções recentes de push terminaram sem jobs, e a última execução real de PR utilizou um commit anterior à correção do argumento `higher` de Banimento. Permanecem pendentes a CI Android do head atual, os testes funcionais no aplicativo e o cotejo editorial literal com livros licenciados e erratas.


## Estado corrente — 9 de dezembro de 2026 (branch de validação)

A varredura global da fonte `overlay/SpellLibrary.kt`, usando a mesma expressão do workflow Android, encontrou **872 declarações de catálogo (`s(...)` e `sp(...)`) e 872 IDs únicos**: não há declaração de magia repetida entre as bibliotecas 2014, 2024 e os registros suplementares.

A limpeza preservou a separação entre 2014 e 2024. Foram consolidados os 20 pares locais identificados na biblioteca 5.5e e as 17 fichas 2014 auditadas (5+5+12), com regras corrigidas e assertions específicas. As fichas de Tasha, os três Magen e as demais criaturas invocadas também estão na branch.

O argumento Kotlin de progressão da ficha 2014 de Banimento foi alinhado à assinatura `higher` do helper. A execução de PR anterior (#48373828854) falhou num commit anterior à correção; as tentativas de `push` posteriores no branch de validação não criaram jobs. Portanto, **o build/assinatura/empacotamento do head final ainda não está confirmado**. A PR #30 está aberta e sem conflitos: https://github.com/hhhahahha/escudo-do-mestre/pull/30.

Ainda faltam teste funcional em dispositivo/emulador e cotejo editorial literal com livros licenciados e erratas.


## Estado corrente — PR #30 (9 de dezembro de 2026)

A branch de validação é `validation/supplement-audit-current-2026-12-09`. A PR #30 é a única proposta ativa para integrar a auditoria suplementar e as correções das bibliotecas na `main`; a PR #29 foi encerrada como supersedida.

A fonte atual tem 872 declarações de catálogo e 872 IDs únicos. O argumento Kotlin de progressão de Banimento está alinhado à assinatura `higher` de `nextSpellBatch`. A última execução de PR que chegou à etapa de compilação ainda usava o commit anterior a essa correção; os pushes posteriores do branch de validação não criaram jobs. Portanto, APK, assinatura e pacote-fonte do head atual ainda não estão confirmados.

Não integrar na `main` até obter CI real aprovada e completar testes funcionais em aplicativo/dispositivo. O cotejo editorial literal com livros licenciados e erratas também permanece pendente.


## Atualização — metadados de Dunamancia (9 de dezembro de 2026)

A branch de validação acrescenta os aliases originais em inglês às 15 magias de *Explorer's Guide to Wildemount*, elevando o mapa canônico de 291 para 306 pares inglês/PT-BR. O rótulo da subclasse de Estrela Negra foi corrigido para “Graviturgista”. As regras mecânicas completas já estavam presentes no helper; esta rodada também protege alias, classe, área, dano e silêncio com verificações do workflow. A compilação Android após este commit ainda precisa ser confirmada.


## Correção do workflow Android — 9 de dezembro de 2026

A execução após a rodada de metadados falhou antes de criar qualquer job. A inspeção encontrou duas cópias extras de etapas e fragmentos soltos após o primeiro fluxo completo. A branch foi corrigida para manter uma única definição de workflow, um job de build e uma sequência de assinatura, compilação, verificação e empacotamento. As verificações novas de Estrela Negra permanecem no fluxo. A correção precisa de nova execução CI para confirmar a validação.


## Ajuste da auditoria Python na CI — 9 de dezembro de 2026

O primeiro build com jobs ativos identificou um erro de sintaxe no bloco Python da auditoria estática: a expressão de busca de Animar Objetos estava truncada, e a verificação de Globo de Invulnerabilidade havia perdido sua expressão. Ambas foram recompostas. A assertion de Globo foi atualizada para a regra correta (Concentração por 1 minuto), evitando reintroduzir a verificação antiga. Novo workflow necessário para confirmar a etapa de auditoria, compilação, assinatura e empacotamento.


## Correção da assertion de Globo de Invulnerabilidade — 9 de dezembro de 2026

A execução CI mostrou que a assertion de teste introduzida durante a reparação do workflow estava invertida. O registro da magia já estava correto: duração de 1 minuto sem Concentração. Apenas a assertion foi corrigida; a ficha da magia não foi alterada.


## Aliases em inglês para XGE — 9 de dezembro de 2026

A rodada 22 associa os títulos originais em inglês às 94 entradas de *Xanathar's Guide to Everything* presentes na biblioteca. Os nomes exibidos em português foram preservados; o título inglês agora alimenta o campo `englishName`, usado pela busca e também exibido na ficha. A fonte de conferência dos nomes é a lista de magias e o capítulo 3 de *Xanathar's Guide to Everything*, disponível no índice oficial de D&D Beyond. A auditoria mecânica/classificação já estava coberta por regras individualizadas e mapeamento de classes; esta rodada é de descoberta e identificação.


## Completar lista XGE — Sopro de Dragão (9 de dezembro de 2026)

A comparação da lista de magias de *Xanathar's Guide to Everything* com o catálogo encontrou a 95ª entrada: *Dragon's Breath* (Sopro de Dragão, p. 154). A biblioteca continha apenas a versão 2024 (ID `55-sopro`). Foi criada a entrada de D&D 5e 2014, com o ID `5e-sopro-de-dragao` e origem XGE, mantendo separada a entrada 2024. A versão 2024 agora especifica a Ação Mágica para exalar o cone, enquanto a versão 2014 usa uma ação. Foram adicionadas assertions para evitar que qualquer uma das versões desapareça ou perca seu alias.


## Aliases em inglês para os demais suplementos — 10 de dezembro de 2026

A rodada 24 adiciona o título original em inglês às 54 magias suplementares que ainda não tinham alias no mapa canônico. Os grupos abrangidos são TCE (21), FTD (7), GGR (1), AI (7), AAG (2), BMT (3), SCC (5), IDRotF (2), LLK (3), Planescape (2) e Eberron: Forge of the Artificer (1). Os rótulos PT-BR existentes foram preservados. Com os 94 aliases XGE, 15 EGW e demais aliases já existentes, o objetivo passa a ser cobertura de 230/230 IDs suplementares. O workflow agora verifica a cobertura exata dos 54 IDs destes grupos.


## Auditoria global de aliases e escalonamento — 10 de dezembro de 2026

A biblioteca suplementar contém 230 IDs únicos e agora tem 230 aliases originais em inglês ligados aos nomes PT-BR. A revisão também comparou os 92 registros que usam o marcador genérico de progressão com o mapa de 92 regras individualizadas de espaço superior: os conjuntos coincidem exatamente, sem placeholders sem regra e sem regras de progressão órfãs. O workflow Android passa a impor ambas as igualdades.


## Servo Homúnculo — ficha completa de criatura (10 de dezembro de 2026)

A magia de 2º círculo de *Eberron: Forge of the Artificer* recebeu uma descrição completa, componente material consumido (gema ou cristal de pelo menos 100 PO), regra de substituição e bloco de estatísticas próprio. O bloco inclui CA 13, PV 5 + 5 por nível do espaço, Dados de Vida d4, atributos, deslocamento terrestre/aéreo, imunidades, visão no escuro, telepatia, Evasão, Vínculo Mágico, Golpe de Força e a reação Canalizar Magia. O estatuto e os valores são específicos da magia de 2025 e não devem ser confundidos com o antigo Homúnculo Servo concedido pela infusão de Artífice de 2014.


## Invocar Espírito Dracônico — ficha da criatura (10 de dezembro de 2026)

A magia de 5º círculo de *Fizban's Treasury of Dragons* agora inclui o bloco completo do Espírito Dracônico, com escolha de família cromática, de gema ou metálica, resistências variáveis, CA e PV escaláveis, deslocamentos, atributos, imunidades, sentidos, idiomas, Resistências Compartilhadas, Multiataque, Rasgar e Arma de Sopro. Os valores que dependem do espaço utilizado são expressos por fórmula, conforme a regra de espaços de 6º círculo ou superior.


## Correção da contagem das fichas TCE — 10 de dezembro de 2026

A CI falhou porque a assertion antiga contava globalmente nove frases de Desafio/Bônus de Proficiência no arquivo inteiro. A nova ficha do Espírito Dracônico também contém essa frase, fazendo o total global chegar a dez. A verificação foi limitada ao trecho da função `withTashaSummonStatBlocks()`, mantendo a exigência exata das nove fichas TCE sem interferir em outros blocos.

## Atualização — auditoria completa de cadastro e lacuna de Borrifo Ácido (9 de dezembro de 2026)

A auditoria global foi corrigida para contemplar os quatro construtores usados pelo catálogo: `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`. A contagem integral da versão atual encontrou **953 declarações estáticas e 953 IDs únicos**. O valor anterior de 872 não era uma contagem completa: abrangia apenas `s(...)` e `sp(...)`. A CI agora usa a expressão ampliada.

A revisão das 230 magias suplementares encontrou regras mecânicas individualizadas em todos os registros, diretamente ou por meio de complementos do pipeline. As 94 magias XGE também têm complementos individuais e mapeamento de classes completo. Entre os registros-base, foi corrigida a descrição de **Borrifo Ácido 2014**, que descrevia incorretamente uma esfera de efeito; agora o cadastro especifica uma ou duas criaturas visíveis, separadas por no máximo 1,5 m, com salvaguarda individual de Destreza.

O modelo da biblioteca também recebeu um campo dedicado para **Ritual**, exibido separadamente na ficha expandida, preservado pela deduplicação, pesquisável e disponível no cadastro de magias personalizadas. A pesquisa da biblioteca passou a considerar também tempo de conjuração, alcance, componentes, duração e fonte.

O commit está sendo submetido à CI Android. Compilação, assinatura e empacotamento só devem ser considerados confirmados após a conclusão verde do workflow. Nenhuma alteração foi mesclada à `main` nem publicada como versão.


## Componentes específicos de XGE — 10 de dezembro de 2026

Foram preenchidos 31 componentes materiais anteriormente representados apenas por `V, S, M`. A tabela separada preserva o tipo de componente e descreve o objeto exigido, custo mínimo e consumo quando aplicável. Exemplos: prata em pó consumida de Cerimônia, materiais e punhal valioso de Criar Homúnculo, pingente solar de Aurora, adamantina consumida de Invulnerabilidade, diamante consumido de Fortaleza Imponente e gaiola de prata de Cárcere da Alma. O workflow verifica a cobertura exata dos 31 IDs e bloqueia o retorno do marcador genérico.


## Componentes de suplementos adicionais — 10 de dezembro de 2026

A tabela de componentes específicos cresceu de 31 para 61 entradas. Foram adicionados materiais de 12 magias de *Tasha's Cauldron of Everything*, nove de *Explorer's Guide to Wildemount*, três de *Fizban's Treasury of Dragons*, além de *Incite Greed*, *Create Spelljamming Helm*, *Borrowed Knowledge*, *Create Magen* e duas magias de Planescape. Componentes caros ou consumidos são explicitados, incluindo pérola de 100 PO, pó de ouro de 25 PO, cordão de platina de 250 PO, ampulheta de 5.000 PO, haste de cristal de 5.000 PO e chave de portal quebrada consumida. A CI agora exige 61 IDs distintos na tabela e rejeita componentes materiais genéricos.


## Componentes de BMT, Strixhaven e Lost Laboratory — 10 de dezembro de 2026

A tabela de componentes específicos passou de 61 para 66 entradas. Foram acrescentados materiais para Antagonizar (carta representando um ladino), Espírito da Morte (carta dourada de pelo menos 400 PO representando um avatar da Morte), Leque de Cartas (baralho), Murchar e Florescer (videira murcha torcida em laço) e Torre de Galder (fragmento de pedra, madeira ou outro material de construção). A CI exige agora 66 IDs específicos.

## Atualização — variantes 5.5e, aliases alternativos e auditoria integral (9 de dezembro de 2026)
A revisão corrigiu **Bolha Ácida** 2024 para atingir todas as criaturas na esfera de 1,5 m, cada uma com salvaguarda de Destreza. A versão 2014, **Borrifo Ácido**, permanece separada e escolhe uma ou duas criaturas próximas, com teste individual. Também foram harmonizadas duas fichas redundantes: **Fogo das Fadas** agora lista Bardo e Druida, e **Luz do Dia** lista as cinco classes da fonte e descreve as duas formas de conjuração.

Foram adicionados aliases ingleses e títulos PT-BR a 41 IDs alternativos, sem apagar os registros nem misturar as edições. A busca por nome original pode localizar as variantes mesmo quando a deduplicação escolhe outra declaração do mesmo feitiço. A CI verifica a presença desses aliases e impede chaves duplicadas no mapa.

A conferência da fonte atual encontrou **953 declarações estáticas e 953 IDs únicos**, considerando os quatro construtores do catálogo. Os 230 suplementos têm aliases; as 94 magias XGE têm regras e classes individuais; há 66 componentes materiais suplementares específicos e 92 progressões em espaços superiores. Os 953 registros têm preenchidos os campos obrigatórios de nome, escola, tempo de conjuração, alcance, componentes, duração, classes e descrição.

A CI Android #520 passou em um commit anterior ao lote mais recente. O head atual ainda precisa validar compilação, assinatura e empacotamento. A PR #30 permanece aberta; nenhuma alteração foi mesclada à `main` ou publicada como versão.


## Busca do mapa canônico na CI — 10 de dezembro de 2026

Uma assertion antiga procurava a declaração literal `private val canonicalPtBrSpellNames = mapOf(`, mas o código declara o tipo do mapa explicitamente. O teste agora procura apenas o identificador da variável, mantendo a detecção de chaves duplicadas e a validação do conteúdo.


## Correção da assertion de componentes — 10 de dezembro de 2026

A execução apontou que a expressão de teste contava apenas IDs com prefixo XGE, embora a tabela contivesse componentes de outros suplementos. O padrão foi ampliado para todos os IDs `supp-*`, e a assertion agora exige 66 pares e 66 IDs distintos. O catálogo não foi alterado nesta correção.


## Componentes de Arcana Unleashed e Heroes of Faerûn — 10 de dezembro de 2026

A tabela de componentes específicos cresceu de 66 para 90 entradas. Foram completados os 14 materiais de *Arcana Unleashed* e os 10 de *Forgotten Realms: Heroes of Faerûn* que estavam genéricos. Os itens incluem terra de sepultura, ampulheta de 500 PO consumida, adamantina de 500 PO consumida, pó de diamante de 250 PO consumido, bandeira de seda de 100 PO, gemas pulverizadas de 100 PO consumidas, ônix de 50 PO consumido e a miniatura de mão de argila de Wardaway. Doomtide também registra o requisito adicional de três pérolas negras de Pandemônio consumidas quando conjurada como Magia de Círculo. A CI agora exige 90 pares e 90 IDs únicos.


## Fechamento dos componentes materiais — 10 de dezembro de 2026

A tabela de componentes específicos agora contém 91 entradas. A revisão final identificou que a variante de *Wither and Bloom* de *Arcana Unleashed* precisava do mesmo material específico da versão de Strixhaven: uma videira murcha torcida em laço. O Servo Homúnculo 2025 também foi protegido por teste dedicado para exigir uma gema ou cristal de pelo menos 100 PO consumido.

## Atualização — variantes atualizadas de Arcana Unleashed preservadas (10 de dezembro de 2026)

A deduplicação da biblioteca 5.5e agora preserva cinco pares de versões de magias que aparecem tanto em fontes antigas quanto em Arcana Unleashed: Drenar Vitalidade, Dragão Ilusório, Inundação de Energia Negativa, Palavra de Poder: Dor e Murchar e Florescer. As versões têm alterações mecânicas verificadas, então os 10 IDs são mantidos separadamente. A origem de cada versão aparece também na ficha recolhida.

O Dragão Ilusório AU recebeu regras completas de soltura de objetos, medo, sopro de 6d6 em cone de 18 m, salvaguardas e identificação da ilusão. Sesta Mágica foi consolidada após a confirmação de que XGE e AU têm a mesma progressão de alvos; o mapeamento XGE agora inclui Artífice e a ficha mantém as duas fontes e a pitada de areia como componente. A progressão revisada de Drenar Vitalidade AU foi preservada. Invulnerabilidade permanece unificada por não ter alteração mecânica; Lâmina do Desastre continua priorizando a versão 2024 de Forgotten Realms: Heroes of Faerûn no catálogo 5.5e.

A estrutura atual permanece em **953 declarações/953 IDs únicos**, 496 aliases únicos, 230/230 suplementos com alias, 94/94 magias XGE com regras e classes individuais, 93 componentes materiais específicos e 92 progressões em espaços superiores. Não há campos obrigatórios vazios.

A auditoria estática e a preparação de assinatura do workflow atual foram aprovadas; a compilação do APK ainda está em andamento. O head atual ainda não está validado até que compilação, verificação da assinatura e empacotamento terminem com sucesso. PR #30 continua aberta; nenhuma alteração foi mesclada à `main` ou publicada.


## Correção editorial — Devastação Temporal (10 de dezembro de 2026)

O texto mecânico de *Devastação Temporal* agora inclui as duas formas oficiais de encerrar o envelhecimento e restaurar a idade anterior: *Desejo* ou *Restauração Maior* conjurada com espaço de 9º círculo. Foi adicionada uma assertion dedicada ao workflow. A correção está registrada, mas só será considerada validada após a CI do novo head.


## Atualização editorial — Comando 2014 (10 de dezembro de 2026)

A ficha `5e-comando` foi completada com as restrições de alvo, o encerramento quando a ordem não pode ser cumprida, o comportamento de criaturas voadoras sob Parar e a proximidade exigida para múltiplos alvos em espaços superiores. A versão `55-comando` não foi alterada. A CI Android desta atualização ainda precisa ser confirmada.


## Revisão de Estrela Negra — 10 de dezembro de 2026

A regra de desintegração de Estrela Negra foi refinada para deixar explícito que a criatura e todos os itens que veste ou carrega viram pó cinzento, exceto itens mágicos. A CI recebeu uma assertion específica para impedir regressão desse detalhe. A alteração está na branch de revisão e aguarda o resultado do workflow Android do novo commit.


## Revisão de Círculo da Morte 2014/2024 — 10 de dezembro de 2026

Corrigidas três descrições redundantes do catálogo que diziam incorretamente que a magia atingia apenas criaturas vivas. Agora todas dizem que a esfera afeta todas as criaturas na área, em linha com os textos oficiais. As mecânicas e valores de dano distintos de 2014 (8d6/+2d6) e 2024 (8d8/+2d8) foram preservados. A CI recebeu uma assertion para impedir que a descrição restritiva volte a aparecer. A validação Android deste novo head ainda precisa ser concluída.


## Revisão de Criar Mortos-Vivos 2014 — 10 de dezembro de 2026

Completados os componentes materiais, condição de conjuração noturna, alvos válidos, quantidade inicial, comando, alcance de comando, duração de controle e regra de renovação. A progressão dos espaços de 7º a 9º círculos foi detalhada. A entrada independente 2024 permaneceu inalterada. Foram adicionadas assertions para componentes, alvos, duração e progressão; aguarda validação Android deste head.


Ajuste posterior: a falha da CI foi localizada em uma assertion textual excessivamente específica, não em erro de Kotlin ou nas regras da magia. A assertion agora procura o trecho real dentro do campo de progressão; o componente material explicita os dois potes de argila.


## Revisão de Catapulta — 10 de dezembro de 2026

Corrigida a fonte bibliográfica (Elemental Evil Player's Companion, não XGE), completados dano, teste de Destreza, peso, trajetória e interação com objetos/superfícies. Corrigida a progressão de níveis superiores para +5 lb no peso máximo e +1d8 de dano por espaço acima do 1º. O ID histórico foi preservado por compatibilidade. A CI recebeu assertions para fonte, classes, dano e progressão.


Ajuste de precisão: conversão de 1–5 lb para aproximadamente 0,45–2,27 kg e incremento de 5 lb para aproximadamente 2,27 kg por espaço superior.


## Correção estrutural de Catapulta e auditoria — 10 de dezembro de 2026

A auditoria estática identificou que a progressão individualizada de Catapulta ainda estava marcada como progressão genérica no registro, mas não conectada ao campo `higherLevels` esperado pelo helper. O registro agora mantém o marcador no campo correto, e o mapa verificado fornece o texto individualizado. O override também corrige a fonte e as regras, e o mapa de classes inclui Artífice, Feiticeiro e Mago. O ID legado foi mantido para compatibilidade com referências internas.


Ajuste de assertions da CI: as verificações agora conferem o valor de dano armazenado no campo mecânico e o texto efetivamente mantido no mapa de progressão. A lista de classes do registro-base também mantém as três classes documentadas, enquanto o helper continua derivando a lista final do mapa verificado.


A assertion preexistente da classe Artífice foi atualizada para aceitar Catapulta além de Sesta Mágica, refletindo a ampliação correta do mapa de classes. Nenhuma regra de magia foi alterada nesta correção de teste.


## Revisão de Sesta Mágica — 10 de dezembro de 2026

Corrigida a ligação da progressão de espaços superiores: cada espaço acima do 3º permite afetar uma criatura voluntária adicional. A regra já existia no mapa verificado, mas o registro não a encaminhava ao campo de níveis superiores. Foi adicionada assertion de CI para impedir regressão.


Correção de compilação: os registros XGE usam a assinatura local `s(..., area, damage, save, rules, up)`, com cinco argumentos opcionais após a fonte. Catapulta e Sesta Mágica foram ajustadas a essa assinatura; a progressão fica no argumento `up`, e a mecânica detalhada de Catapulta continua sendo fornecida pelo override verificado.


Ajuste final do marcador de progressão: os registros usam o texto literal do marcador no argumento `up`, conforme o contrato do auditor estático. Como o texto é idêntico à constante de runtime, o helper continua substituindo-o pela regra verificada; isso preserva a assinatura de cinco argumentos opcionais e evita erro de compilação.


## Revisão integral das regras — primeira rodada (11 de dezembro de 2026)

A revisão editorial começou por uma comparação direta com as descrições oficiais de D&D 2024. Foram encontrados e corrigidos dois registros com discrepâncias mecânicas: Hex estava com escola incorreta e progressão incompleta de duração; Destruição Divina estava sendo sobrescrita como Favor Divino. O registro de Favor Divino foi mantido separado. Assertions específicas foram adicionadas ao workflow Android. A revisão do catálogo completo ainda está em andamento e a CI desta rodada aguarda execução.

Sussurros Dissonantes 2024 também recebeu correção da descrição da Reação e do movimento máximo do alvo, com assertion de CI dedicada.
Orbe Cromático 2024 recebeu a trava de ricochete e o limite de saltos por nível do espaço, com assertions dedicadas no workflow.


## Auditoria 2024 — 8º círculo, lote 1 (11 de dezembro de 2026)

A revisão da biblioteca 5.5e avançou para o 8º círculo. Foram atualizadas seis fichas: Formas Animais, Campo Antimagia, Antipatia/Simpatia, Clone, Controlar o Clima e Limpar a Mente. As mudanças incluem regras que estavam resumidas demais ou incompletas, com os campos de componente, área e salvaguarda corrigidos quando aplicável. As seis alterações são exclusivas dos IDs 2024 (55-); nenhuma ficha 2014 foi modificada.

O workflow Android agora contém assertions específicas para os pontos críticos do lote. A CI #1113 (run `48793617279`) já validou com sucesso as alterações anteriores de revisão de 7º círculo 2024, incluindo auditoria estática, build do APK assinado, verificação, empacotamento e salvamento dos artefatos. O novo lote 8º círculo aguarda sua própria execução CI; não herda a validação anterior.

A auditoria mecânica do 7º círculo 2024 está coberta pelos lotes 2–6 e validada na CI #1113; continuam pendentes testes de busca/exibição no aplicativo. A revisão do 8º círculo permanece aberta.


### CI do lote 1 — correção de assertions (11 de dezembro de 2026)

A execução #1153 falhou na etapa de auditoria estática antes da compilação do APK. A causa foi estritamente textual: duas assertions de Clone e Controlar o Clima esperavam as frases sem a letra inicial maiúscula, embora o catálogo estivesse correto. As assertions foram alinhadas à capitalização efetiva. A regra mecânica das seis fichas não foi alterada. A nova CI ainda precisa passar pela auditoria estática, build, assinatura e empacotamento.


A execução #1154 falhou ainda na auditoria estática por uma terceira divergência de capitalização em uma assertion de Limpar a Mente. A ficha está com o efeito presente; somente o texto esperado do teste foi corrigido. É necessário revalidar a auditoria, build e artefatos em nova execução.


### Resultado final da CI — 8º círculo 2024, lote 1

A execução #1155 (run `48807207345`, commit `6c955f7`) concluiu com sucesso. Auditoria estática, configuração do Gradle, compilação do APK assinado, verificação de assinatura, empacotamento e salvamento do APK/projeto-fonte passaram. A primeira leva de seis magias de 8º círculo 2024 está validada pelo pipeline Android. Permanecem pendentes a revisão das demais fichas do círculo e os testes funcionais de busca/exibição no aplicativo.


## Atualização — auditoria de 8º círculo 2024, lote 2 (11 de dezembro de 2026)

A segunda rodada avançou pelas demais magias de 8º círculo do PHB 2024. Foram corrigidos Befuddlement (dois IDs 2024 normalizados), Explosão Solar, Palavra de Poder: Atordoar, Labirinto, Semiplano e Tsunami; Telepatia foi adicionada ao catálogo 5.5e porque estava ausente. Dominar Monstro, Terremoto, Loquacidade, Aura Sagrada e Nuvem Incendiária foram conferidas e não exigiram alteração mecânica.

A revisão permaneceu restrita aos registros 2024 (55-). A correção de Tsunami remove os metadados legados incorretos de alcance, componentes e duração da ficha 2024, mantendo 5e-tsunami separado. O workflow recebeu assertions específicas para os campos mecânicos do lote. A CI deste commit ainda precisa confirmar auditoria estática, compilação, assinatura e empacotamento; teste funcional no aplicativo permanece pendente.


A primeira execução de CI do lote 2 (#1157) parou na auditoria estática por diferença de capitalização na assertion do limite planar de Telepatia; a regra estava presente no catálogo. A assertion foi ajustada e a CI deve ser reexecutada antes de confirmar a validação do lote.


A checagem final da descrição de Befuddlement refinou a repetição do teste para cada período de 30 dias e padronizou a tradução do componente material. O workflow ganhou assertion específica para esse intervalo.


### Resultado final da CI — 8º círculo 2024, lote 2

A execução #1159 (run `48812042827`) concluiu com sucesso no head de código `0cbc219b2843a2ca2ee20d293142a1aecb5a3cc9`. A auditoria estática, preparação de assinatura, configuração do Gradle, build do APK assinado, verificação do APK/assinatura e empacotamento/salvamento dos artefatos passaram. O commit seguinte atualiza apenas documentação e não modifica o código validado. Testes funcionais de busca e exibição no aplicativo continuam pendentes.

Execução: https://github.com/hhhahahha/escudo-do-mestre/actions/runs/48812042827


## Atualização — suplementos de 8º círculo 2024, lote 3 (11 de dezembro de 2026)

A auditoria avançou para as magias de suplementos 2024: cinco entradas de *Arcana Unleashed* e Estrela Sagrada de Mystra de *Forgotten Realms: Heroes of Faerûn*. Espelhos Fascinantes, Corpo de Ferro, Anel Relampejante, Momento de Presciência e Estrela Sagrada de Mystra receberam os detalhes mecânicos faltantes/corrigidos; Dragão Ilusório 2024 foi conferido e permanece separado da variante XGE 2014. As entradas XGE/EGW foram mantidas como legado 2014. Tree of Life está identificado como World of Warcraft, portanto fora da lista oficial D&D 2024. A CI recebeu assertions para os pontos críticos deste lote. O lote aguarda sua execução Android; testes funcionais permanecem pendentes.


Correção adicional no lote 3: Espelhos Fascinantes agora registra também no campo `components` o fragmento de espelho, além de descrevê-lo na ficha. Assertion de CI já presente.


## Atualização — rechecagem individual do 8º círculo 2024, lote 4 (11 de dezembro de 2026)

A revisão individual reabriu as **18 magias do Player's Handbook 2024** e cruzou novamente as seis entradas suplementares 2024 de 8º círculo já presentes no catálogo. As fichas de 2014 permaneceram separadas.

Três ajustes foram aplicados ao catálogo:
- **Campo Antimagia:** agora explicita que propriedades mágicas de itens mágicos não funcionam na emanação nem em qualquer coisa dentro dela.
- **Controlar o Clima:** agora apresenta os estágios das tabelas de precipitação, temperatura e vento; a mudança avança ou recua apenas um estágio por vez, e a direção do vento também pode ser alterada.
- **Aura Sagrada:** a salvaguarda de Constituição do efeito contra Corruptores e Mortos-vivos também foi registrada no campo estruturado próprio.

Dominar Monstro, Terremoto, Loquacidade e Nuvem Incendiária foram reabertas e conferidas individualmente; não exigiram alteração de regra. As outras fichas dos lotes anteriores também foram rechecadas contra as descrições de 2024. As seis entradas suplementares — Espelhos Fascinantes, Corpo de Ferro, Anel Relampejante, Momento de Presciência, Dragão Ilusório e Estrela Sagrada de Mystra — foram novamente cotejadas. XGE/EGW 2014 e o conteúdo *Tree of Life* de World of Warcraft continuam fora do conjunto 2024.

O workflow recebeu novas assertions para impedir regressões nos três ajustes e nos detalhes críticos das fichas rechecadas. **A CI do lote suplementar 3 foi confirmada com sucesso** na execução #1162 (run 48813804439), incluindo auditoria estática, build do APK assinado, verificação da assinatura e empacotamento. O novo commit do lote 4 ainda precisa de sua própria execução CI; testes funcionais no aplicativo Android continuam pendentes.

Fonte primária do PHB 2024: [D&D Beyond — Basic Rules 2024, Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

## Atualização — auditoria mecânica do 9º círculo 2024, lote 1 (11 de dezembro de 2026)

A biblioteca já continha as dez magias de 9º círculo do PHB 2024. A auditoria individual confirmou seis fichas sem necessidade de ajuste mecânico e identificou quatro que precisavam de correção/complementação:

- **Aprisionamento:** corrigidos componente material e classes; incluídos os efeitos de sucesso/falha, proteções do alvo, gatilho observável de encerramento e exigência de espaço de 9º círculo para Dissipar Magia.
- **Muralha Prismática:** completadas as regras de luz, cegueira por proximidade, CA, proteção de criaturas designadas, sete camadas, condições para destruí-las e interações com Campo Antimagia/Dissipar Magia.
- **Alterar Forma:** corrigida a aplicação de PV temporários a cada transformação e o término quando não restam PV temporários.
- **Polimorfia Total:** detalhados os limites de ND/tamanho, PV temporários, restrições da forma, equipamento, controle da criatura criada e transformação em objeto.

Cura Completa em Massa, Palavra de Poder: Curar, Palavra de Poder: Matar, Tempestade da Vingança, Encarnação Fantasmagórica e Desejo foram reabertas e comparadas com a descrição 2024, sem nova correção necessária. As fichas 2014 e as entradas de suplementos não foram alteradas neste lote. Assertions específicas foram adicionadas ao workflow Android; build e testes funcionais ainda aguardam validação.

Fonte primária: [D&D Beyond — Basic Rules 2024: Spell Descriptions](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).

## Atualização — auditoria mecânica do 9º círculo 2024, lote 2 (11 de dezembro de 2026)

A segunda rodada cobriu as seis magias de 9º círculo do PHB 2024 que não estavam entre as dez entradas novas/revisadas destacadas no resumo oficial de mudanças. Foram corrigidas Projeção Astral (componentes consumidos por alvo e duração), Sexto Sentido (vantagem em todos os Testes de D20), Chuva de Meteoros (sobreposição das esferas e objetos), Parar o Tempo (gatilhos de encerramento e limite de distância) e Ressurreição Verdadeira (componente e criação de novo corpo). Portal foi reaberta e conferida sem alteração mecânica. Assertions de CI específicas foram adicionadas; build Android e teste funcional ainda aguardam validação.

Com os lotes 1 e 2, as **16 magias de 9º círculo do PHB 2024** presentes na biblioteca foram revisadas individualmente. As entradas de 2014 e as magias suplementares de 9º círculo continuam fora deste escopo e serão auditadas separadamente.

 
## Atualização da auditoria do 7º círculo — 11 de dezembro de 2026

A revisão mecânica comparativa de *Forcecage* e *Delayed Blast Fireball* foi aplicada às duas edições. Corrigidas as diferenças de duração e consumo do componente material de *Forcecage* 2014/2024; completadas as regras de *Delayed Blast Fireball* 2014; preservada a regra de impacto de *Bola de Fogo Adiável* 2024. Os títulos alternativos continuam agrupados como uma única magia por edição e agora também são reconhecidos pela busca após a deduplicação. O workflow recebeu verificações estáticas para as distinções. A auditoria restante das demais magias de 7º círculo continua aberta até o cotejo individual das fichas restantes.


## Revisão do 7º círculo — Teleporte 2024 (11 de dezembro de 2026)

A entrada `55-teletransporte` recebeu uma expansão de regras no helper de mecânicas suplementares. Agora a ficha exibe as definições completas das seis categorias de familiaridade da tabela, os intervalos de 1d100, o dano por contratempo e sua repetição, a chegada em área semelhante e o desvio de 2d12 milhas com direção aleatória. Os dados-base da ficha (nível, escola, tempo, alcance, componentes, duração e classes) foram mantidos. A edição 2014 não foi alterada.

O workflow Android ganhou assertions específicas para as definições de familiaridade e os resultados da tabela. A alteração foi registrada no commit `22c4dc5` na branch de auditoria. O workflow ainda precisa confirmar auditoria estática, compilação, assinatura e empacotamento no head novo; não considerar a build validada antes do resultado.


## Revisão do 7º círculo — Miragem Arcana 2014/2024 (11 de dezembro de 2026)

A ficha `5e-miragem-arcana` recebeu a restrição de que o formato geral do terreno permanece o mesmo, omitida no resumo anterior. A ficha `55-miragem-arcana` continua independente e sem essa restrição, pois a versão 2024 não contém a cláusula de 2014. O workflow ganhou assertions para assegurar que a limitação não desapareça do registro 2014 e que a ficha 2024 continue com um override próprio.

Alteração registrada na branch de auditoria. O build Android do novo head ainda precisa concluir auditoria, compilação, assinatura e empacotamento.


## Revisão do 7º círculo — Teletransporte 2014 (11 de dezembro de 2026)

A ficha `5e-teletransporte` agora contém a tabela de familiaridade da edição 2014 e os detalhes de destino: objeto associado, muito familiar, visto casualmente, visto uma vez, descrição e destino falso. O objeto deve caber em um cubo de 3 m. O desvio usa 1d10 × 1d10 por cento da distância pretendida e direção aleatória em 1d8; o contratempo causa 3d10 de força por criatura/objeto e repete a rolagem. A ficha `55-teletransporte` mantém seus dados de 2024, incluindo objetos Grandes ou menores e desvio de 2d12 milhas.

O workflow Android recebeu assertions para proteger os dados 2014. A validação do novo head depende da conclusão da CI.


## Revisão do 7º círculo — Transição Planar 2014/2024 (11 de dezembro de 2026)

Os dois IDs 2014 (`5e-mudanca-plano` e `5e-viagem-planar`) agora compartilham um complemento mecânico que descreve viagem voluntária, chegada em ou perto do destino, uso de círculo de teletransporte com sigilos conhecidos e banimento de criatura involuntária por ataque mágico corpo a corpo seguido de salvaguarda de Carisma. O componente foi completado com a haste metálica bifurcada de 250 PO ou mais, sintonizada a um plano. A ficha 2024 permanece sem a opção de banimento, conforme sua redação própria. O workflow recebeu assertions para proteger os detalhes 2014; CI do head atual ainda precisa ser concluída.


## Revisão do 7º círculo — Transição Planar e Rajada Prismática (11 de dezembro de 2026)

O lote acrescenta mecânicas completas para os registros 2014 de Transição Planar e Rajada Prismática, sem misturar as regras 2024. Transição Planar agora cobre viagem voluntária, círculos de teletransporte e banimento por ataque mágico corpo a corpo/salvaguarda de Carisma nos dois IDs históricos. Rajada Prismática agora inclui a tabela de oito resultados e os 10d6 de dano da edição 2014; a entrada 2024 mantém seus 12d6. O workflow Android ganhou assertions para as diferenças. Código no commit `2098d0b`, assertions no commit `f3c362f`; build do head atualizado ainda não confirmado.


## Ajuste de componente — Espada de Mordenkainen 2014 (11 de dezembro de 2026)

A ficha 2014 `5e-espada-arcana` agora especifica empunhadura e pomo de cobre e zinco na miniatura de platina de 250 PO. A ficha 2024 não foi modificada. O workflow verifica a descrição completa do componente; o head mais recente ainda depende de CI Android.


## Continuidade da auditoria do 7º círculo — 11 de dezembro de 2026

A revisão desta etapa encontrou e corrigiu dois erros mecânicos em fichas da edição 2014, preservando as entradas 5.5e independentes:

- **Tempestade de Fogo (2014):** removida uma progressão indevida de +1d10 por nível de espaço acima do 7º. As versões 2014 e 2024 causam 7d10 e não têm regra de aprimoramento por espaço superior; a opção de poupar vida vegetal permanece somente no texto 2014.
- **Palavra Divina (2014):** corrigidos os quatro limiares de condição/morte e o banimento extraplanar. O banimento de Celestiais, Elementais, Fadas e Corruptores que falham ocorre independentemente dos PV atuais. A ficha 2024 permanece com seus próprios limiares e condições.

O workflow recebeu assertions para proteger essas correções. O workflow Android #940, associado ao commit de código `d9d8d71`, já concluiu auditoria estática e configuração do Gradle; no último estado consultado, a compilação do APK assinado estava em andamento. Ainda não declarar assinatura, verificação de APK ou empacotamento concluídos até o resultado final.

A comparação das listas oficiais de classe de 7º círculo também foi iniciada. A cobertura de classes deve continuar sendo cotejada antes de fechar o círculo. Relatórios detalhados: `TASKS.md` e `SPELL_AUDIT.md`.


## Correção complementar — Espada de Mordenkainen 2024 (11 de dezembro de 2026)

A revisão da ficha individual da magia corrigiu a duração anteriormente omitida como **Concentração, até 1 minuto**. O registro continua com 4d12 + modificador de conjuração, alcance de 27 m e Ação Bônus para mover e repetir o ataque. A CI ganhou assertions para impedir o retorno da indicação incorreta de que não exigia Concentração. A página agregada de Basic Rules 2024 omite o marcador, mas a ficha individual do D&D Beyond para o *Player's Handbook* 2024 o declara expressamente.

Código: `847a338`; assertion CI: `b2078fd`. A execução Android deve ser conferida no head atualizado antes de declarar compilação, assinatura e artefatos aprovados.


## Atualização de auditoria e validação — 11 de dezembro de 2026

O lote desta etapa acrescentou três correções mecânicas na edição 2014/2024 e uma proteção de cobertura por classe:

- **Tempestade de Fogo 2014:** removida progressão inexistente de +1d10 por nível de espaço acima do 7º; ambas as edições permanecem com 7d10 e sem aprimoramento por espaço superior.
- **Palavra Divina 2014:** restaurados os limites corretos de PV/condições e o banimento extraplanar independente dos PV. A ficha 2024 não foi alterada.
- **Espada de Mordenkainen 2024:** duração corrigida para Concentração até 1 minuto, em vez de “1 minuto sem Concentração”.
- **Cobertura de classes:** comparação das seis listas oficiais de 7º círculo concluída; Símbolo já incluía Druida e Palavra de Poder: Fortificar está cadastrada para Bardo/Clérigo. Assertions foram adicionadas para proteger esses dois pontos.

A execução CI #949 (run `48783918737`) concluiu com sucesso para o commit de código/testes `b2078fd`: auditoria estática, compilação Android, verificação da assinatura do APK e empacotamento/salvamento dos artefatos passaram. Esse run inclui a correção de Concentração de Espada de Mordenkainen, mas antecede a assertion adicional de cobertura por classe. A nova execução #957 (run `48784155558`), disparada pelo commit `e6a0609`, já concluiu a auditoria estática, a preparação de assinatura e Gradle; a compilação do APK está em andamento no último estado consultado.

Portanto, o head com as correções mecânicas já tem build validado em #949. A camada mais nova de assertions de cobertura ainda aguarda o resultado de #957. Não houve teste de instalação em dispositivo físico.


## Revisão de duplicatas 2014 — Dedo da Morte (11 de dezembro de 2026)

As duas declarações 2014 de Dedo da Morte, `5e-dedo-da-morte` e `5e-dedo-morte`, receberam um override compartilhado para garantir que a deduplicação mantenha o texto completo: Humanoide morto pela magia ergue-se no início do próximo turno como Zumbi, permanentemente sob o comando do conjurador e obedecendo às ordens verbais da melhor forma possível. As fichas 2024 não foram alteradas.

Código: `4515185`; assertions CI: `a244fac`. O workflow #973 (run `48784443100`) foi iniciado para este head. A execução #957 (run `48784155558`), que testa as assertions da cobertura de classes, já passou pela auditoria estática e preparou Gradle/assinatura; no último estado consultado, a construção do APK permanecia em andamento. O workflow #949 continua sendo a última execução totalmente concluída com sucesso para a correção de Concentração da Espada de Mordenkainen; ele antecede a nova correção de Dedo da Morte.


## Continuidade da auditoria de 7º círculo — 11 de dezembro de 2026 (segunda rodada)

Duas fichas 2014 receberam correções mecânicas após comparação com fontes oficiais, mantendo os registros 2024 independentes:

- **Regeneração:** componente 2014 corrigido para roda de orações e água benta; acrescentada a regra de que uma parte decepada disponível pode ser unida instantaneamente ao coto, além da regeneração após 2 minutos. O registro 2024 manteve apenas a roda de orações e a regra própria da edição.
- **Mansão Magnífica:** componente 2014 corrigido para portal em miniatura esculpido em marfim, mármore polido e colher minúscula de prata, cada item de pelo menos 5 PO. A mecânica foi ampliada para entrada, planta, servos, tarefas, limites e expulsão de objetos ao final. A versão 2024 mantém a porta em miniatura de 15+ PO.

As assertions CI correspondentes foram adicionadas. A execução #983 (run `48784832055`), iniciada para as correções de Regeneração, passou pela auditoria estática, preparo de assinatura e Gradle; no último estado consultado, a construção do APK estava em andamento. A execução #991 (run `48785003127`), disparada após as assertions para Mansão Magnífica, foi iniciada e ainda está no início do fluxo. Não declarar o head final validado até a conclusão da compilação, verificação de assinatura, empacotamento e salvamento dos artefatos.

As correções anteriores de Dedo da Morte 2014 e as assertions de cobertura por classe do 7º círculo foram validadas com sucesso em #973 e #957, respectivamente. Nenhum desses resultados substitui o build das correções posteriores de Regeneração e Mansão Magnífica.


## Resultado de CI e novas fichas corrigidas — 11 de dezembro de 2026

A execução Android **#983** (run `48784832055`) concluiu com sucesso para a correção de Regeneração 2014: auditoria estática, compilação do APK assinado, verificação da assinatura, empacotamento e salvamento dos artefatos passaram.

Na sequência, a ficha 2014 de Mansão Magnífica recebeu o componente do SRD 5.1 (portal de marfim, mármore polido e colher de prata, cada item de pelo menos 5 PO) e regras completas para entrada, planta, mobília, banquete, criados e expulsão de objetos. O workflow **#991** (run `48785003127`) foi disparado para essa alteração e está na etapa de construção do APK no último estado consultado.

A ficha 2014 de Símbolo foi ampliada com detecção por Investigação, limites e quebra do glifo se o objeto for deslocado, gatilhos de superfície/objeto, filtros por criatura/senha e os oito efeitos com salvaguardas/durações. A ficha 2024 permanece separada com seis opções e detecção por Percepção. O workflow **#1001** (run `48785199641`) está em execução para as assertions desta rodada; a conclusão da auditoria estática, build, assinatura e empacotamento ainda precisa ser observada.

Os resultados #983, #991 e #1001 validam commits e conjuntos de alterações diferentes; não tratar o sucesso de #983 como validação da Mansão Magnífica ou de Símbolo.


## Estado atual — auditoria de 7º círculo 2014 (11 de dezembro de 2026)

- Repositório: `hhhahahha/escudo-do-mestre`.
- Branch de trabalho: `validation/seventh-circle-2014-audit-2026-12-11`.
- PR: [#35 — corrigir regras de magias de 7º círculo 2014](https://github.com/hhhahahha/escudo-do-mestre/pull/35), ainda aberto em modo draft e baseado na branch `validation/supplement-audit-current-2026-12-09`.
- Inventário reconciliado: 28 magias distintas, sendo 20 do PHB 2014 e 8 de suplementos; 33 IDs locais/aliases cobertos por assertions.
- CI #1150 (run `48799723975`) no head `f87216eb5760a68cfc221d84e69dfacc640ed99a`: sucesso em auditoria estática, compilação do APK assinado, verificação da assinatura, empacotamento e salvamento dos artefatos.
- As revisões mecânicas individuais das 28 magias estão registradas em `SPELL_AUDIT.md`; esta varredura não encontrou outra ficha 2014 de 7º círculo fora do inventário.
- **Ainda não integrado à main.** A etapa permanece aberta até a integração da branch-base/PR e uma CI válida sobre o estado integrado. Não há teste em aparelho físico registrado.


## Proteção adicional de regra — Transformação Dracônica (11 de dezembro de 2026)

A revisão da versão publicada de *Fizban's Treasury of Dragons* confirmou que a ficha 2014 já tinha os valores corretos: conjuração com 1 ação bônus; cone de 18 m; dano de 6d8 de força; Visão às Cegas de 9 m; voo de 18 m; duração de Concentração até 1 minuto. A redação preliminar de Unearthed Arcana não deve substituir a versão publicada. Não foi necessária alteração da ficha.

O workflow recebeu assertions específicas dentro do override de FTD para proteger esses valores e o tempo de conjuração. A CI #1151, acionada pelo commit documental anterior, ainda estava em execução no último estado consultado; o novo commit com as assertions deve gerar a próxima execução Android.


## Continuidade da auditoria mecânica do 7º círculo — 11 de dezembro de 2026 (terceira rodada)

Novas correções na edição 2014, preservando as fichas 2024 independentes:

- **Projetar Imagem:** separadas as ações de controle e de alternância de sentidos; incluídos cegueira/surdez enquanto usa os sentidos da cópia e o teste de Investigação para reconhecer a ilusão.
- **Eterealidade:** completadas as regras de entrada, interação com o Plano Etéreo, atravessar objetos e retorno a espaço ocupado. Uma revisão de unidade corrigiu o dano para duas vezes o número de pés deslocados (aprox. 6,56 pontos por metro), não duas vezes os metros.
- **Simulacro:** explicitado que a cópia 2014 é uma criatura do tipo Constructo, com metade do máximo de PV e sem equipamento.
- **Conjurar Celestial:** completados iniciativa própria, comandos verbais limitados pelo alinhamento, comportamento sem ordens e limite ND 5 com espaço de 9º círculo.
- **Miragem Arcana:** explicitado o desaparecimento imediato de partes do terreno ilusório removidas da área e a possibilidade de interação física com os elementos sensoriais restantes mesmo quando a criatura percebe a ilusão.
- **Ressurreição:** acrescentada a ressalva de que doenças mágicas, maldições e efeitos semelhantes não são removidos pela magia 2014 e continuam afetando o alvo se não forem removidos antes.

Validações concluídas desde a rodada anterior:
- #1026: Eterealidade 2014 (primeira versão da correção) — auditoria estática, APK assinado, verificação e empacotamento concluídos. Foi posteriormente feita correção da unidade de dano, que requer nova CI.
- #1038 e #1040: Simulacro 2014 — auditoria estática, compilação, assinatura, verificação e empacotamento concluídos.
- #1046: Conjurar Celestial 2014 — build completo com sucesso.
- #1057: Miragem Arcana 2014 — build completo com sucesso.

Execuções ainda em andamento no último estado consultado:
- #1066 e #1068: Ressurreição 2014; ambas já passaram pela auditoria estática e configuração, e estavam construindo o APK. Não substituem a CI da conversão de Eterealidade.
- #1076: Eterealidade 2014 com unidade de dano corrigida; auditoria/build Android em execução.

A validação de cada execução cobre apenas o commit a que está associada. A branch de trabalho ainda não foi integrada à `main`. Não houve teste de instalação em dispositivo físico. A auditoria do 7º círculo continua aberta até concluir a revisão dos registros restantes, obter CI do head final e revisar o diff consolidado.

## Estado — auditoria 2014 e suplementos de 8º círculo (11 de dezembro de 2026)
- Branch de trabalho: audit/supplements-2014-8th-circle-2026-12-11.
- A auditoria de Antipatia/Simpatia, Clone e Controlar o Clima foi realizada sobre os registros 5e-* (2014), mantendo os registros 55-* (2024) separados.
- O componente de Clone agora especifica 1 polegada cúbica de carne (aproximadamente 16,4 cm³); o componente de Controlar o Clima foi completado; os gatilhos e salvaguardas de Antipatia/Simpatia foram detalhados.
- Seis registros suplementares de 8º círculo foram reabertos: quatro de XGE/EEPC e dois de EGW. A fonte final de Definhamento Horrendo de Abi-Dalzim está identificada como EEPC, apesar do prefixo histórico supp-xge.
- Escuridão Enlouquecedora agora apresenta o componente material específico, além da área, da restrição de iluminação e do dano psíquico com teste no início do turno.
- O workflow Android recebeu assertions estáticas para os três registros 2014 e para a fonte, o círculo e as listas de acesso dos suplementos.
- A PR desta rodada ainda precisa de CI concluída e revisão antes de qualquer integração. O trabalho não declara encerrada a auditoria geral de suplementos ou de variantes 2014.


## Candidata EDM2.0 v2.00 — atualização da biblioteca (11 de dezembro de 2026)

- Integra a revisão 2014 de 8º círculo (PR #36) e as correções da revisão 2014 de 9º círculo e suplementos por publicação (PR #37, reconciliada sobre a main atual).
- Mantém separados D&D 5e 2014, D&D 5.5e 2024 e registros de reimpressões suplementares.
- Os nove blocos de invocação de Tasha já constavam no catálogo principal e foram preservados.
- A candidata altera a versão Android para versionCode 101 / versionName 2.00.
- Estado da validação: aguardando CI da candidata; não declarar APK validado até auditoria estática, compilação, assinatura e empacotamento concluírem.
- Pendências mantidas: auditoria lado a lado dos 43 pares EEPC/XGE, demais variantes e suplementos, testes funcionais e instalação em dispositivo/emulador.


## Continuidade — lote alfabético 4

A candidata v2.09 corrige a ficha 2024 de Espinho Mental, adiciona Mente em Branco nas duas edições, separa Farpas Mentais TCE 2014 da reimpressão PHB 2024 e completa a revisão de Chuva de Meteoros e Ilusão Menor. O build #1313 da v2.08 está confirmado como sucesso; a CI da v2.09 ainda precisa validar o novo head. Não há teste em dispositivo físico registrado.

## Continuidade — auditoria alfabética dos lotes 13–15 (12 de dezembro de 2026)

- A branch `audit/alphabetical-spell-batch-05-2026-12-12` recebeu três novos helpers de revisão mecânica, cobrindo Santuário, Silêncio, Sugestão, Sono, Simulacro, Semiplano, Símbolo, Sinal de Esperança, Sugestão em Massa, Sentido da Besta, Servo Invisível, Salto, Sexto Sentido, Santuário Particular e Vidência.
- As fichas 2014 e 2024 permanecem separadas, com diferenças explícitas para Sono, Simulacro, Salto e demais efeitos revisados.
- O workflow recebeu assertions para os 30 IDs/variantes e a candidata passou a EDM2.0 v2.14 / versionCode 115.
- A nota incremental v2.14 e o overlay de atualização foram preparados.
- A CI da v2.14 ainda precisa confirmar auditoria estática, compilação Android, assinatura, verificação e empacotamento. Não declarar APK pronto antes dessa execução.
- Não há teste de instalação em dispositivo físico/emulador registrado nesta rodada.
- A auditoria integral da biblioteca e dos suplementos/reimpressões permanece aberta.


## Atualização — reconhecimento de magias e sugestões múltiplas (13 de dezembro de 2026)

- O editor agora invalida e reaplica os spans de reconhecimento depois de recriar o texto ao inserir/atualizar caixinhas, evitando que as marcações das magias restantes desapareçam.
- A indexação também é refeita quando o catálogo é carregado e ao trocar de página; a atualização forçada não depende de o texto final ter mudado.
- Marcações amarelas passam a abrir uma lista de até três candidatas, ordenadas por semelhança, com edição, círculo e escola. A substituição continua condicionada à escolha e confirmação explícitas.
- Versão candidata: EDM2.0 v2.26 / versionCode 127. A CI Android e o teste funcional em dispositivo/emulador ainda precisam validar esta rodada.


## Correção dos quatro nomes sem marcação — EDM2.0 v2.27 (13 de dezembro de 2026)

- O teste de tela identificou quatro nomes usados nas notas que não correspondiam ao título canônico atual da biblioteca: Imagem Espelhada/Reflexos, Voar/Voo, Previsão/Sexto Sentido e Prisão/Aprisionamento.
- Acrescentados os aliases `imagemespelhada` → `mirrorimage`, `voar` → `fly`, `previsao` → `foresight` e `prisao` → `imprisonment` no mapa central de identidade.
- O índice do editor já reutiliza os aliases de `noteSpellSearchAliases`; com isso, as grafias usadas na nota passam a ser correspondências exatas para a mesma magia. Prisão Mental continua separada.
- A CI v2.26 #1593 passou em auditoria, Gradle, assinatura, verificação e empacotamento. O teste funcional em dispositivo continua pendente.
- Candidata atual: EDM2.0 v2.27 / versionCode 128. CI e teste no aparelho ainda pendentes.


## Correção final do alias Prisão — 14 de dezembro de 2026

- A captura do aparelho confirmou que “Previsão” já recebia o sublinhado, mas “Prisão” ainda não.
- A causa foi identificada no algoritmo: `spellIdentityKey` compara a chave normalizada de `LibrarySpell.name`, não o slug inglês do registro. O título canônico é “Aprisionamento”, portanto o alias correto é `"prisao" to "aprisionamento"`.
- Corrigido o destino do alias e adicionadas assertions para a função de identidade e para os registros canônicos 5e e 5.5e de Aprisionamento.
- A validação da v2.27 precisa ser repetida no novo commit; testar no aparelho após instalar o APK resultante.
