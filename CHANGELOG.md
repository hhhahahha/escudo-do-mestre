## EDM2.0 v2.40 — auditoria editorial de magias (em preparação)

- Próxima atualização dedicada exclusivamente à revisão editorial e mecânica das fichas já existentes.
- Mantém separados D&D 5e (2014), D&D 5.5e (2024) e cada fonte de suplemento.
- Não adiciona interface, compactação, download ou alterações de arquitetura.
- A linha de base atual na `main` é de 1.054 declarações e 1.052 IDs únicos: 368 IDs `5e-`, 384 IDs `55-` e 300 IDs `supp-`; duas declarações repetidas são consolidadas por identidade.
- Versão alvo: versionName 2.40 / versionCode 143; não aplicada até concluir auditoria, regressões, CI e teste físico.

## EDM2.0 v2.40 — auditoria editorial de magias (em preparação)

- Inventário completo do SRD 5.2.1 (2024) registrado em `SRD_5_2_1_INVENTORY.md`: 339 magias listadas, 62 fichas revisadas individualmente, 162 títulos com IDs candidatos (100 ainda sem cotejo) e 177 títulos sem ID local vinculado; 277 fichas ainda aguardam revisão integral. A segunda rodada acrescenta Augúrio, Aura da Vida, Banimento, Barreira de Lâminas, Bênção, Bom Fruto, Bordão Místico e Pele de Árvore.
- Corrigida a ficha de Espinho Mental, que estava incorretamente convertida em truque de Evocação; restaurados nível 2, escola Adivinhação, alcance 36 m, componente S, concentração, rastreamento e progressão do SRD 5.2.1.
- Corrigido o alcance de Enfeitiçar Monstro de 27 m para 9 m e completada a regra de término quando o conjurador ou aliados causam dano ao alvo.
- Corrigidas também as fichas de Acalmar Emoções, Relâmpago em Cadeia e Clarividência, com restrições de alvo, efeitos, visibilidade, objetos, alcance, foco e sensor alinhados ao SRD 5.2.1.
- Corrigidas as atribuições compartilhadas de Chuva de Meteoros, Ilusão Menor e Mente em Branco, preservando a disponibilidade nas bibliotecas SRD e PHB 2024.
- No lote seguinte, completados os gatilhos de toque/entrada e as exceções de Alarme; corrigidas as limitações de Mudar Aparência e a regra de Ataque Desarmado em Alterar-se.
- Corrigida a identidade inglesa de Flecha Ácida: *Acid Arrow* em 2024, mantendo *Melf's Acid Arrow* exclusivamente na ficha 2014.
- Acrescentadas assertions de regressão para impedir o retorno dessas divergências.
- Corrigidos nesta segunda rodada: regra de presságio de Augúrio; identidade mecânica 2024 de Banimento; dano/cobertura/terreno de Barreira de Lâminas; componente de Bênção; escola, alcance, duração e Ação Bônus de Bom Fruto; removida a propriedade mágica indevida de Bordão Místico. Aura da Vida e Pele de Árvore foram confirmadas sem divergências nos campos auditados.
- Terceira rodada: corrigidos os testes periódicos e formas de encerramento de Befuddlement; a falha automática das criaturas Planta em Blight; o alcance de Blindness/Deafness; a rolagem e o retorno planar de Blink; a exceção de Blindsight/Truesight em Blur; e a geometria, os alvos e o dano de Call Lightning. Black Tentacles e Burning Hands passaram sem divergências nos campos auditados.
- A matriz e os testes de regressão foram atualizados; a PR #59 continua em draft, sem alterações na `main`. A CI do novo head ainda precisa ser executada e aprovada.
- Trabalho restrito ao conteúdo editorial; nenhuma funcionalidade do app ou configuração R8/minificação foi alterada. A PR #59 permanece em rascunho e não há release 2.40 publicada.

## EDM2.0 v2.39 — bibliotecas por fonte (concluída em 16 de dezembro de 2026)

- Abandona a distribuição da biblioteca em pacotes compactados; os catálogos 5e (2014) e 5.5e (2024) permanecem incorporados ao aplicativo.
- Adiciona controles independentes para ativar/desativar cada livro e suplemento em Configurações.
- Salva preferências localmente e separadamente por edição; aplica a seleção à Biblioteca e ao seletor de magias das notas.
- Preserva magias personalizadas e reimpressões enquanto pelo menos uma de suas fontes permanece ativa.
- Remove o gerenciador GZIP, o exportador ZIP e a infraestrutura de publicação/geração de pacotes.
- Preserva a base funcional 2.38: persistência local/nuvem, autosave das caixinhas, correções de capa/editor e R8/minificação desativado.
- Versão principal: versionName 2.39 / versionCode 142.
- CI #1993 aprovada no commit ac879a14e2f9d06a369ee84facb4155355470a4f: testes, auditoria do overlay, compilação Android, assinatura, verificação do APK e upload dos artefatos.
- Teste em Android físico confirmado pelo responsável do projeto; atualização aprovada para a main.

## EDM2.0 v2.38 — consolidação e estabilidade (15 de dezembro de 2026)

- Reúne numa única linha destinada à main a base de recuperação já validada pela v2.37 e os trabalhos acumulados de catálogo/pacotes, auditoria, desempenho, capa e persistência.
- Preserva as proteções de sincronização local/nuvem e o salvamento explícito das caixinhas da v2.37.
- Confirma por CI que o patch de exclusão da capa e estabilidade do editor está presente e conectado ao processo de build.
- Acrescenta assertions para os marcadores de exclusão intencional da capa, cancelamento de snapshots e limites/liberação de memória.
- Atualiza o APK candidato para versionName 2.38 / versionCode 139.
- A compilação e assinatura automatizadas não substituem o teste prolongado em aparelho Android físico.

---

# Histórico de versões documentado

## EDM2.0 v2.37 — recuperação local/nuvem e salvamento das caixinhas (15 de dezembro de 2026)

- A importação da nuvem agora mescla os registros locais e remotos em vez de substituir a lista local inteira.
- Cada ficha possui timestamp de edição; conflitos preservam a versão mais recente. Para dados legados da v2.36 sem timestamp, conteúdo local divergente é preservado.
- A cópia mesclada é confirmada localmente antes da sincronização de retorno.
- Caixinhas de magia salvam após 450 ms sem edição e também ao fechar a janela ou tocar em “Concluir”.
- O checkpoint de segundo plano aguarda até 1,5 segundo a confirmação da gravação executada fora da thread principal.
- CI adiciona verificações das rotas de mesclagem, timestamps e salvamento explícito das caixinhas.

**Validação pendente:** CI/compilação assinada e teste em aparelho físico. Dados que já não existem no aparelho e nunca foram sincronizados à conta não podem ser recuperados por esta correção.

## EDM2.0 v2.36 — desempenho e salvamento automático reforçado (15 de dezembro de 2026)

- Mantém o debounce do editor para evitar gravações por tecla e continua executando serialização, gravação local e preparação de mídia fora da thread principal.
- A gravação local das notas e marcadores usa confirmação síncrona no executor de fundo dedicado, reduzindo a janela entre aceitar uma alteração e efetivamente persistir o checkpoint.
- Ao receber `onStop`, o app recolhe o rascunho ativo do editor, força um checkpoint local e solicita uma sincronização imediata das notas já preparadas para a nuvem.
- A sincronização de notas passa a aguardar 700 ms após a pausa de edição, em vez de 1,1 s; operações continuam coalescidas e fora da thread principal.
- O perfil passa a salvar nome e foto automaticamente após 650 ms de pausa, primeiro no aparelho e depois na conta autenticada.
- Perfil local mais recente tem prioridade sobre uma cópia antiga da nuvem; alterações feitas enquanto a leitura inicial da conta está em andamento não são sobrescritas.
- A rotina de saída também tenta gravar o rascunho do perfil e iniciar a sincronização; o botão “Salvar perfil” continua disponível como ação manual.
- **Limite:** o Android pode encerrar um processo sem chamar `onStop` em situações como encerramento forçado ou falta súbita de energia. O checkpoint contínuo é a proteção principal; o salvamento ao sair é uma última tentativa. A recuperação após reinstalação depende de a sincronização na conta ter concluído antes da desinstalação. Perfil sem login continua protegido apenas no aparelho.
- **Validação:** CI e teste prolongado em dispositivo ainda pendentes.


## Auditoria WoW — Fase 13 (14 de dezembro de 2026)

- Conferidas individualmente Nova Gélida (Frost Nova) e Golpe do Flagelo (Scourge Strike), de 1º círculo, contra transcrições secundárias do Mace Compendium.
- As fichas já coincidiam nos campos mecânicos comparados; nenhuma alteração foi feita no catálogo.
- A matriz distingue comparação secundária de validação final contra o texto licenciado.
- A auditoria das 69 magias continua aberta; a divergência de progressão de Eye Beam permanece sem alteração por falta de fonte primária.

## Pacote de dados — D&D 5.5e v1.0.0 (14 de dezembro de 2026)

- Publica o primeiro catálogo externo independente para D&D 5.5e em `packages/spells/55e/`.
- Inclui 338 registros do catálogo atual com origem SRD 5.2.1, consolidados por identidade para evitar aliases duplicados; não inclui magias personalizadas nem conteúdo identificado como exclusivo de outros livros.
- Gera manifesto de esquema 1 com tamanho compactado de 346.181 bytes e SHA-256 `0586fbae6961be8b45a84040559ddab9267887fc86c333f3272cb2b889c6c472`.
- Inclui a atribuição exigida pela licença Creative Commons BY 4.0 do SRD 5.2.1.
- A instalação, o uso offline, atualização e remoção ainda precisam ser testados no aplicativo; a auditoria da cobertura integral do SRD também permanece aberta.

## EDM2.0 v2.30 — controles de pacotes oficiais de magia (14 de dezembro de 2026)

- Adiciona em Configurações a opção “Gerenciar pacotes de magias”, com ações para baixar/instalar, verificar atualizações e remover pacotes 5e/5.5e.
- Remove o painel de gerenciamento da Biblioteca, deixando a tela dedicada à pesquisa, filtros e consulta das magias.
- A verificação consulta apenas o manifesto; o download valida o catálogo completo antes de ativá-lo.
- As operações de rede e armazenamento acontecem em segundo plano, e a lista é atualizada após instalar ou remover.
- A remoção exige confirmação e preserva as magias personalizadas; o catálogo embutido continua como fallback.
- Os manifestos e pacotes ainda precisam ser gerados e publicados. A interface informa quando o manifesto da edição não está disponível.
- Candidata Android: versionCode 131 / versionName 2.30. CI e testes funcionais em dispositivo/emulador pendentes.

## EDM2.0 v2.29 — fundação para pacotes oficiais de biblioteca (14 de dezembro de 2026)

- Adiciona `OfficialSpellPackageStore`, com leitura offline de catálogos oficiais em GZIP/JSON.
- Define manifesto com edição, versão, versão de esquema, quantidade de registros, tamanho compactado, SHA-256 e URL HTTPS.
- Valida tamanho, hash, esquema, contagem, IDs únicos, origem oficial e separação entre registros 2014 e 2024 antes de ativar um pacote.
- Faz o download em segundo plano e ativa a nova versão somente depois da validação, gravando o ponteiro com `AtomicFile`.
- Permite remover somente o pacote oficial da edição, mantendo as magias personalizadas nos armazenamentos existentes.
- Mantém o catálogo embutido como fallback. Ainda não há pacotes publicados, manifesto hospedado nem controles de download/remoção na interface.
- Candidata Android: versionCode 130 / versionName 2.29. CI e testes funcionais em dispositivo/emulador pendentes.

## EDM2.0 v2.28 — completar Auxílio na biblioteca 2014 (14 de dezembro de 2026)

- Adiciona **Auxílio (Aid)** à lista de magias D&D 5e 2014, com até três alvos, aumento de 5 nos PV atuais e máximos e progressão de +5 por nível de espaço acima do 2º.
- Mantém a ficha separada da versão 2024 e registra o nome original em inglês como alias pesquisável.
- A auditoria da lista geral de Paladino 2014 passa a cobrir a entrada que faltava; Aid permanece no 2º círculo, Abjuração, disponível para Clérigo e Paladino.
- Mantém a correção de Controlar Chamas e o conjunto de reconhecimento de nomes da v2.27.
- Candidata Android: versionCode 129 / versionName 2.28. Aguardar CI completa e teste em dispositivo.

## EDM2.0 v2.27 — aliases de nomes alternativos de magia (13 de dezembro de 2026)

- Correção do alias “Prisão”: agora aponta para a identidade canônica normalizada “aprisionamento”, compatível com os registros 5e e 5.5e. O slug inglês “imprisonment” não correspondia à chave calculada a partir do título localizado.

- Acrescenta “Imagem Espelhada” → “Reflexos” (Mirror Image), “Voar” → “Voo” (Fly), “Previsão” → “Sexto Sentido” (Foresight) e “Prisão” → “Aprisionamento” (Imprisonment).
- As quatro formas passam a ser reconhecidas como aliases exatos no catálogo e nas notas, por meio do mapa central de identidade de magias.
- “Prisão” permanece distinta de “Prisão Mental”.
- Corrige a duplicação de **Controlar Chamas** no catálogo: as reimpressões EEPC/XGE, com regras idênticas, passam a aparecer como uma única entrada com as duas fontes preservadas. Variantes com diferenças mecânicas continuam separadas.
- Mantém a correção v2.26 de reaplicação dos sublinhados após criar caixinhas e de até três sugestões manuais ao tocar em marcações amarelas.
- Candidata Android: versionCode 128 / versionName 2.27. CI e teste em dispositivo pendentes.

## EDM2.0 v2.26 — reconhecimento contínuo e até três sugestões de magia (13 de dezembro de 2026)

- Reaplica o reconhecimento das magias quando o editor recria o texto após converter ou atualizar caixinhas, preservando os sublinhados das outras magias.
- Invalida o cache dos spans anteriores mesmo quando o texto final é igual e repete a indexação quando o catálogo termina de carregar.
- Ao tocar em uma marcação amarela, apresenta até três correspondências prováveis, ordenadas por semelhança e identificadas por edição/círculo/escola.
- O usuário escolhe uma opção e confirma antes de substituir o texto da nota.
- Candidata Android: versionCode 127 / versionName 2.26. CI #1593 aprovada para auditoria, build, assinatura e empacotamento; teste funcional em dispositivo pendente.

## EDM2.0 v2.25 — aliases completos e sugestão de magia sempre disponível (13 de dezembro de 2026)

- A indexação das notas passa a consultar o mapa completo de aliases/traduções de SpellLibrary, além do título localizado e do nome inglês.
- Acrescentados “Identificação” e “Identificar” como aliases da identidade canônica Identify, cobrindo a diferença de grafia presente entre entradas das edições 5e e 5.5e.
- As traduções alternativas em português já existentes em spellIdentityAliases são incluídas automaticamente na busca do editor.
- A sugestão amarela não é mais descartada por comprimento mínimo, pontuação mínima ou empate entre resultados. Com catálogo carregado, o sistema sempre retorna uma única melhor correspondência; o diálogo não fica sem opções.
- O texto da nota só é substituído após confirmação explícita. A conversão em lote segue limitada a correspondências exatas.
- Candidata Android: versionCode 126 / versionName 2.25. CI e teste em dispositivo pendentes.

## EDM2.0 v2.24 — desempenho e estabilidade de fichas extensas (13 de dezembro de 2026)

- O catálogo e o índice de magias são carregados em segundo plano e reaproveitados entre notas, evitando reconstruir as duas edições a cada abertura.
- A detecção do texto é executada em executor de segundo plano com debounce; mudanças rápidas e editores fechados invalidam callbacks obsoletos.
- Sugestões aproximadas para nomes amarelos agora são calculadas somente ao tocar na linha, não para cada item durante a abertura da ficha.
- Caixinhas de magia sem imagem evitam StaticLayout e reutilizam TextPaint, pincéis e geometria durante a renderização.
- Caches de miniaturas reduzidos e resolução máxima de imagem limitada a 1440px para diminuir o consumo de memória ao abrir a imagem de uma nota com muito conteúdo.
- Candidata Android: versionCode 125 / versionName 2.24. CI e teste funcional em aparelho ainda pendentes.

## EDM2.0 v2.23 — traduções e sugestões no reconhecimento de magias (13 de dezembro de 2026)

- Ampliado o reconhecimento de nomes alternativos em português usados nas notas, mapeando-os para a ficha correta da biblioteca por identidade em inglês.
- Incluídos aliases para Acelerar, Contrafeitiço, Gravidade Reversa, Onda de Pulso, Dolina Gravitacional, Amarrar Essência, Dádiva da Presteza, Bolso no Pulso e outros títulos equivalentes.
- O cabeçalho “Truques (à vontade)” passa a ativar o reconhecimento de truques, além dos cabeçalhos de círculo.
- Marcação azul continua reservada a correspondências exatas. Marcações amarelas agora são tocáveis e apresentam somente a melhor sugestão calculada, sem lista de alternativas.
- A sugestão amarela só substitui o texto após confirmação explícita. A conversão em lote continua limitada a nomes reconhecidos com exatidão.
- Candidata Android: versionCode 124 / versionName 2.23. CI e teste em dispositivo pendentes.

## EDM2.0 v2.22 — reconhecimento automático de magias nas notas (13 de dezembro de 2026)

- O editor identifica títulos de magias nas linhas de listas e compara com os catálogos de D&D 5.5e e D&D 5e, priorizando 5.5e em caso de duplicidade.
- Correspondências recebem sublinhado azul e podem ser convertidas, mediante confirmação, em uma caixinha completa no local do nome.
- Itens não reconhecidos em listas sob cabeçalhos de círculo recebem sublinhado amarelo; eles não são incluídos na conversão automática.
- A seleção de várias magias reconhecidas adiciona a ação “Criar N caixinhas” ao menu de seleção do Android e converte cada magia em uma caixinha individual.
- A implementação reutiliza os modelos LibrarySpell e NoteBox e o renderizador de caixinhas existente. A candidata usa versionCode 123 / versionName 2.22; CI e teste em dispositivo ainda pendentes.

## EDM2.0 v2.21 — auditoria EEPC/XGE lotes 5 a 9 (13 de dezembro de 2026)

- Cotejados 23 pares (cinco em cada um dos lotes 5, 6, 7 e 8; três no lote 9) entre EEPC 2015 e XGE 2017, completando 43/43 no conjunto geral.
- Mantidas 46 fichas independentes nos lotes 5 a 9, 23 por publicação, preservando os 40 registros dos lotes 1 a 4. A errata oficial EEPC v1.5 (2017) corrige Investidura da Pedra e Pirotecnia para as mesmas redações de XGE; o mesmo alinhamento por errata é aplicado a Faca de Gelo e Imolação.
- As diferenças da primeira impressão de 2015 ficam documentadas no histórico, mas não são mantidas nas fichas ativas corrigidas. Foram preservadas duas diferenças de lista de classes: Onda de Maré e Redemoinho têm Druida/Mago no EEPC impresso e Druida/Feiticeiro/Mago em XGE. Os demais pares dos lotes 5 a 9 não apresentam diferença mecânica residual ou de classe. O conjunto de 43 reimpressões está cotejado; esta conclusão não fecha toda a auditoria de suplementos.
- Acrescentadas assertions de CI para os 23 pares novos desta candidata, os textos EEPC corrigidos pela errata oficial v1.5, as listas de classes XGE e as diferenças de classe dos clones EEPC. Corrigido o mapa de classes de Transmutar Rocha para incluir Mago, além de Druida.
- Candidata Android: versionCode 122 / versionName 2.21. Workflow #1562 concluiu com sucesso auditoria estática, compilação, assinatura, verificação e empacotamento; os dois artefatos v2.21 foram conferidos. Teste em dispositivo permanece pendente.

## EDM2.0 v2.20 — rolagens rápidas nas notas (CI aprovada)

- Corrige a detecção de toque em expressões de dados, exigindo que o toque atinja os caracteres da expressão.
- Adiciona o atalho N.DANO para configurar bônus de dados nas rolagens do texto da nota, separado do dano das caixas de magia.
- Permite excluir rolagens com d20 do bônus de dano das notas.
- Adiciona histórico persistente por nota, com limpeza manual e confirmação.
- Reúne quatro controles independentes em Configurações → Rolagens rápidas.
- As quatro opções (botões extras, rolagens dentro da nota, dano das caixas de magia e dano extra nas notas) começam desativadas em instalações sem escolha salva; cada usuário pode ativar somente as que deseja. Preferências já escolhidas são preservadas.
- Execução #1532 corrigiu os nomes dos artefatos e #1536 confirmou CI, padrões iniciais desativados e os rótulos v2.20 corretos.
- Versão candidata: versionCode 121 / versionName 2.20. Testes físicos/funcionais em dispositivo ainda pendentes.

## EDM2.0 v2.00 — atualização da biblioteca de magias (11 de dezembro de 2026)

- Integradas as revisões auditadas do 8º círculo 2014 e do 9º círculo 2014/suplementos.
- Mantidas as reimpressões EEPC/XGE como registros separados por publicação.
- Integrados os registros de suplementos auditados, com edição, origem e aliases preservados.
- Mantidos no catálogo os nove blocos completos de invocação de Tasha.
- Versão Android: versionCode 101 / versionName 2.00. A validade final depende da CI da versão de release.


Este arquivo resume apenas mudanças confirmadas nos arquivos de notas e commits consultados. Para detalhes incrementais, consultar `overlay/release-notes-vX.YY.txt`.

## Correção de dados da biblioteca de magias — integrada e compilada

- Adiciona 15 magias oficiais de D&D Beyond Drops à edição 5.5e, sem inseri-las automaticamente na 5e 2014.
- Substitui 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- Substitui 92 instruções genéricas de níveis superiores por progressões individualizadas.
- Completa os registros de Vazio Voraz (*Ravenous Void*), Transferência de Vida (*Life Transference*) e Torre de Galder (*Galder's Tower*).
- Completa os detalhes de *Galder's Speedy Courier* e aplica erratas de Xanathar a quatro magias.
- Integrado ao `main` pelo PR #3. Workflow #284: compilação do APK, verificação da assinatura, empacotamento e salvamento dos artefatos concluídos com sucesso.
- Mantém a versão EDM2.0 v1.96 / versionCode 97; esta alteração de biblioteca não criou um novo número de versão.

## Revisão editorial de Elemental Evil Player's Companion — lote 1 (integrado)

- Acrescenta resumos mecânicos individualizados e corrige a fonte para 17 magias de *Elemental Evil Player's Companion* que não tinham regras detalhadas no campo próprio.
- Complementa áreas, dano, testes, condições, limites e efeitos recorrentes com base nas páginas oficiais de magias do D&D Beyond.
- A auditoria corrigida identifica 89 pendências reais no subconjunto de 94 registros; após este lote restaram 72. Esta rodada não altera o número da versão do aplicativo.

## Revisão editorial de Elemental Evil Player's Companion e Xanathar — lote 2 (integrado)

- Acrescenta regras mecânicas individualizadas a 11 magias: Absorver Elementos, Criar Fogueira, Mordida Gélida, Rajada, Onda de Maré, Estouro Trovejante, Investidura das Chamas, Imolação, Aurora, Passo Distante e Inimigos por Toda Parte.
- Corrige a fonte de oito entradas para *Elemental Evil Player's Companion* e registra detalhes de áreas, dano, resistências, condições, teleporte e escalonamento de truques.
- Mantém EDM2.0 v1.96 / versionCode 97. Os PRs #4 e #5 foram integrados; os workflows #289 e #290 compilaram o APK com sucesso.
- Após o lote 2, restaram 61 entradas das 89 pendências reais.

## Revisão editorial de magias — lote 3 (integrado)

- Acrescenta regras detalhadas a Cerimônia, Criar Homúnculo, Bosque Druídico, Encontrar Montaria Superior, Infestação, Escuridão Enlouquecedora, Aperto Terrestre de Maximilian, Prisão Mental, Toque dos Mortos e Palavra Radiante.
- Corrige a fonte de Aperto Terrestre de Maximilian para *Elemental Evil Player's Companion*.
- Após o lote 3, restaram 52 entradas das 89 pendências reais. O PR #6 foi integrado e o workflow #291 concluiu com sucesso.

## Revisão editorial de magias — lote 4 (integrado)

- Acrescenta regras a Guardião da Natureza, Inundação de Energia Negativa, Grito Psíquico, Sombra de Moil, Radiação Nauseante, Aprimorar Perícia, Armadilha, Golpe do Vento de Aço, Estática Sináptica e Golpe de Zéfiro.
- Após o lote 4, restaram 42 entradas das 89 pendências reais. O PR #7 foi integrado e o workflow #292 concluiu com sucesso.

## Revisão editorial de magias — lote 5 (integrado)

- Acrescenta regras completas a Dragão Ilusório, Metamorfose em Massa, Meteoros Minúsculos de Melf, Selvageria Primitiva, Cárcere da Alma, Transformação de Tenser, Transmutar Rocha, Muralha de Areia, Muralha de Água e Ira da Natureza.
- Expande a descrição mecânica de Escrita Celeste e corrige sua atribuição para EEPC/XGE.
- Corrige as fontes de Meteoros Minúsculos de Melf, Transmutar Rocha, Muralha de Areia e Muralha de Água para EEPC.
- A auditoria corrigida indica 32 registros restantes sem mecânicas detalhadas, a partir de 89 pendências reais no início da série. O PR #8 foi integrado e o workflow #293 concluiu com sucesso.

## Revisão editorial de magias — lote 6 (integrado)

- Acrescenta regras a Chama Escaldante de Aganazzar, Ossos da Terra, Catapulta, Sesta Mágica, Causar Medo, Raio do Caos, Enfeitiçar Monstro, Coroa Estelar, Dança Macabra e Demônio da Poeira.
- Corrige a fonte de Aganazzar, Ossos da Terra e Demônio da Poeira para *Elemental Evil Player's Companion*.
- A verificação reduz o saldo do subconjunto acompanhado para 22 registros sem regras próprias. Este lote aguarda PR e compilação.

## Revisão editorial de magias — lote 7 (em validação)

- Acrescenta regras a Tremor Terrestre, Flagelo Elemental, Drenar Vitalidade, Terra em Erupção, Flechas Flamejantes, Faca de Gelo, Convocação Infernal, Invulnerabilidade, Espinho Mental e Dispersar.
- Corrige cinco fontes para *Elemental Evil Player's Companion* e detalhes de encerramento de Drenar Vitalidade, munição de Flechas Flamejantes, componente consumido de Invulnerabilidade e distância de Dispersar.
- Após o lote 7, a auditoria projeta 12 entradas restantes das 89 pendências reais. Este lote aguarda PR e compilação.

## EDM2.0 v1.96 — versionCode 97

- Completa o conjunto de magias ausentes do SRD 5.2.1 indicado nas notas: Ilusão Programada, Transporte via Plantas e Projetar Imagem.
- Consolida nomes alternativos e registros repetidos nas bibliotecas 5e e 5.5e, preservando os campos mecânicos mais completos.
- Mantém as duas edições separadas e preserva magias adicionais já cadastradas.
- O escopo de auditoria declarado nas notas é SRD 5.1 e SRD 5.2.1; não equivale a auditoria de todos os suplementos oficiais.

## EDM2.0 v1.95 — versionCode 96

- Otimiza a rolagem das bibliotecas.
- Renderiza apenas cartões próximos da área visível.
- Mantém o catálogo-base em cache por edição e reduz filtros repetidos ao abrir/fechar magias.
- Preserva descrições, regras e entradas personalizadas de ambas as edições.

## Histórico anterior

As notas incrementais mantidas no overlay começam na v1.68 (dependência ativa do script) e seguem pelas versões v1.71 a v1.96. Notas antigas não usadas foram removidas da árvore atual; versões anteriores podem ser recuperadas pelo histórico do Git.

## Regra para próximas versões

1. Criar `overlay/release-notes-vX.YY.txt`.
2. Atualizar a lógica de aplicação das notas em `overlay/apply-update.sh`.
3. Sincronizar `versionCode` e `versionName` no Gradle-base e nas verificações do workflow.
4. Atualizar este changelog e `PROJECT_STATUS.md`.
5. Registrar o commit e o resultado da compilação.


## 11 de dezembro de 2026 — auditoria de magias 8º círculo 2024

- Corrigidas seis fichas mecânicas: Suplício/Befuddlement, Explosão Solar, Palavra de Poder: Atordoar, Labirinto, Semiplano e Tsunami.
- Adicionada Telepatia (Telepathy) ao catálogo 2024.
- Conferidas Dominar Monstro, Terremoto, Loquacidade, Aura Sagrada e Nuvem Incendiária.
- Registros 2014 preservados.
- CI Android #1159 aprovada: APK assinado, verificação, empacotamento e auditoria estática.


## 11 de dezembro de 2026 — auditoria de suplementos 8º círculo 2024

- Completadas as regras de Espelhos Fascinantes, Corpo de Ferro, Anel Relampejante, Momento de Presciência e Estrela Sagrada de Mystra.
- Conferido Dragão Ilusório 2024 e mantida a versão XGE 2014 separada.
- XGE/EGW e Tree of Life (WoW) classificados fora do conjunto de magias D&D 2024.
- Assertions de CI adicionadas para os campos mecânicos críticos.


- Metadado de Espelhos Fascinantes: preenchido o campo material específico (fragmento de espelho).


## 11 de dezembro de 2026 — rechecagem individual do 8º círculo 2024

- Reabertas as 18 magias do PHB 2024 e rechecadas as seis entradas suplementares 2024 já catalogadas.
- Campo Antimagia: incluída a supressão das propriedades mágicas de itens mágicos dentro da emanação.
- Controlar o Clima: incluídas as tabelas de estágios para precipitação, temperatura e vento, a progressão de um estágio por vez e a alteração da direção do vento.
- Aura Sagrada: registrada no campo próprio a salvaguarda de Constituição do efeito contra Corruptores e Mortos-vivos.
- Adicionadas assertions de CI para proteger os ajustes e as regras críticas rechecadas.
- Variantes 2014 permanecem separadas; conteúdo crossover de World of Warcraft não foi classificado como magia oficial 2024.
- A execução CI do lote suplementar 3 (#1162 / 48813804439) passou; a validação do novo commit do lote 4 ainda aguarda execução.

## 11 de dezembro de 2026 — auditoria mecânica do 9º círculo 2024

- Confirmadas as dez magias de 9º círculo do PHB 2024.
- Corrigidos Aprisionamento, Muralha Prismática, Alterar Forma e Polimorfia Total.
- Rechecadas Cura Completa em Massa, Palavra de Poder: Curar, Palavra de Poder: Matar, Tempestade da Vingança, Encarnação Fantasmagórica e Desejo.
- Adicionadas assertions de CI para as regras críticas; variantes 2014 preservadas.
- Build Android e teste funcional aguardam validação do novo head.

## 11 de dezembro de 2026 — auditoria mecânica do 9º círculo 2024, lote 2

- Corrigidas Projeção Astral, Sexto Sentido, Chuva de Meteoros, Parar o Tempo e Ressurreição Verdadeira.
- Reconfirmado Portal sem alteração mecânica.
- Com os dois lotes, concluída a revisão individual das 16 magias de 9º círculo do PHB 2024.
- Assertions de CI adicionadas; build Android e teste funcional aguardam validação.

## 12 de dezembro de 2026 — EDM2.0 v2.01: consolidação das magias auditadas

- Adicionada Levitação 2014 como registro próprio, separada da versão 2024.
- Adicionada Tempestade Radiante de Jallarzi (PHB 2024), com área, dano, salvaguarda, condições e progressão.
- Corrigidos tempo de conjuração de Salto 2014, componentes e regras de Levitação 2024 e Relâmpago 2014/2024.
- Corrigidas a área, a exigência de encapsulamento e as limitações mágicas de Pequeno Refúgio 2024.
- Preservadas as diferenças mecânicas entre Restauração Menor 2014 e 2024.
- CI passa a validar as novas entradas, a versão Android 2.01 e os artefatos correspondentes.

A auditoria integral dos pares de reimpressões EEPC/XGE e dos suplementos ainda não está concluída. Esta versão consolida somente o conteúdo já revisado e identificado.

## 12 de dezembro de 2026 — EDM2.0 v2.02: auditoria de Localizar Animais ou Plantas

- Revisadas individualmente as versões 2014 e 2024, preservando as diferenças de redação e escopo.
- Restaurada na ficha 2014 a regra de concentrar-se na voz da natureza ao redor; a ficha 2024 mantém a distinção entre Besta, criatura Planta e planta não mágica.
- Confirmados nível, escola, conjuração, alcance, componentes, duração, classes e raio de detecção de ambas as versões.
- Confirmada a ausência de salvaguarda, ataque, dano e progressão por nível de espaço.
- Assertions CI adicionadas para impedir regressão ou mistura entre as duas edições.

## 12 de dezembro de 2026 — EDM2.0 v2.03: auditoria de Localizar Objeto

- Revisadas individualmente as versões 2014 e 2024.
- Corrigida a ficha 2014 com a direção de movimento, o critério de familiaridade de 9 m e o bloqueio por qualquer espessura de chumbo no caminho direto.
- Corrigida a lista principal de classes da versão 2014, incluindo Paladino.
- Confirmadas as regras da versão 2024 e mantidas as duas edições como registros independentes.
- Confirmados nível, escola, conjuração, alcance, componentes, duração e limite de detecção de 300 m; não há salvaguarda, dano, condições ou progressão por nível de espaço.
- Adicionadas assertions CI para as duas fichas.

## 12 de dezembro de 2026 — EDM2.0 v2.04: auditoria de Passos Longos

- Revisadas individualmente as versões 2014 e 2024.
- Corrigida a lista 2014 para incluir Bardo e Artífice, conforme as listas de classe aplicáveis.
- Adicionada à versão 2014 a progressão de um alvo adicional por nível do espaço acima do 1º.
- Simplificada a descrição mecânica de 2014; a ficha 2024 permaneceu sem alterações mecânicas.
- Confirmados nível, escola, conjuração, alcance, componentes, duração sem Concentração e efeito de aumento de deslocamento em ambas as edições.
- Adicionadas assertions CI para impedir regressões nas classes e na progressão de alvos.


## 12 de dezembro de 2026 — EDM2.0 v2.05: auditoria mecânica de cinco magias

Auditoria mecânica individual — lote alfabético 1:
- Mage Armor / Armadura Arcana: corrigida a ficha 2014 com Feiticeiro na lista de classes e o componente material específico (pedaço de couro curtido). A ficha 2024 foi conferida e mantida.
- Mage Hand / Mãos Mágicas: completadas as regras de desaparecimento, controle, deslocamento e dispensa da edição 2014; corrigida a economia de ação e explicitado o limite de distância da edição 2024.
- Magic Circle / Círculo Mágico: corrigido o componente material 2014, preenchido o teste de Carisma condicional e recuperados o sentido reverso, as runas e a progressão de duração. Na edição 2024, preenchido o campo estruturado de salvaguarda e explicitadas as runas; preservados seus componentes próprios.
- Magic Jar / Receptáculo Arcano: completadas separadamente nas duas edições as regras de resistência bem-sucedida, bloqueio por 24 horas, controle do corpo possuído, retorno da alma, morte do hospedeiro e destruição do recipiente. Preservada a distinção de estatísticas substituídas em 2014 e 2024.
- Magic Missile / Mísseis Mágicos: explicitada nas duas edições a exigência de ver cada alvo; mantidos os três dardos, dano de 1d4 + 1 de força por dardo e o aumento de um dardo por nível de espaço acima do 1º.
- Adicionadas assertions de CI para os campos mecânicos auditados, com versões 2014 e 2024 tratadas separadamente.

Versão Android: versionCode 106 / versionName 2.05.


## 12 de dezembro de 2026 — EDM2.0 v2.06: complemento de lista de classe

Complemento de auditoria do lote alfabético 1 — listas de classe:
- Mage Hand / Mãos Mágicas: Artífice adicionado às listas de classes das versões 2014 e 2024, conforme as listas oficiais de magia do Artífice.
- Adicionadas validações de CI para impedir que a classe seja removida dessas duas fichas.

Versão Android: versionCode 107 / versionName 2.06.


## 12 de dezembro de 2026 — EDM2.0 v2.07: auditoria mecânica de cinco magias

Auditoria mecânica individual — lote alfabético 2:
- Magic Mouth / Boca Encantada: completadas as regras de objeto elegível, mensagem de até 25 palavras, gatilho visual/audível a 9 m, boca no objeto, volume da voz, opção de uso único ou repetição; incluído Artífice nas listas de classe 2014 e 2024. Mantidos os componentes materiais diferentes de cada edição.
- Magic Weapon / Arma Mágica: corrigida a lista de classes 2014 (Artífice, Paladino e Mago; removido Patrulheiro) e incluído Artífice na lista 2024. Preservadas a Concentração de 2014 e a duração sem Concentração de 2024, com limiares próprios de progressão.
- Magnificent Mansion / Mansão Magnífica: conferidas separadamente as duas versões, incluindo componentes, entrada, dimensão da morada, banquete, criados, limites dos criados e expulsão ao término. Nenhuma correção mecânica necessária.
- Major Image / Imagem Maior: completados os limites sensoriais e de interação, detecção da ilusão e enfraquecimento dos sentidos em ambas as edições. Restaurada a progressão de duração sem Concentração: 6º círculo ou superior em 2014; 4º círculo ou superior em 2024.
- Mass Cure Wounds / Curar Ferimentos em Massa: confirmadas escola, alvo máximo, esfera, valores de cura e progressão. Mantidas as diferenças: Evocação e 3d8, sem efeito em mortos-vivos/constructos (2014); Abjuração e 5d8, sem essa restrição no texto da magia (2024).
- Assertions de CI adicionadas para proteger as duas fichas de cada edição e suas progressões.

Fontes cotejadas: Basic Rules 2014, Basic Rules 2024 / SRD 5.2.1 e fichas individuais D&D Beyond de Magic Mouth, Magic Weapon e Mordenkainen's Magnificent Mansion.

Versão Android: versionCode 108 / versionName 2.07.


## 12 de dezembro de 2026 — EDM2.0 v2.08: auditoria mecânica de cinco magias

EDM2.0 v2.08 — 12 de dezembro de 2026

Auditoria mecânica individual — lote alfabético 3, sem misturar as edições:

- Fundir-se à Pedra (Meld into Stone): adicionada separadamente ao catálogo 2014 e 2024. Preservados tempo ritual, alcance, duração, movimento para entrar/sair, percepção durante a fusão e as diferenças de dano na expulsão (contundente em 2014; força em 2024), além da condição Caído.
- Flecha Ácida de Melf (Melf's Acid Arrow): adicionada a ficha 2014 ausente e completada a ficha 2024. Preservados componentes materiais diferentes, ataque mágico à distância, dano inicial e posterior, metade do dano inicial em erro e progressão de ambos os danos.
- Meteoros Minúsculos de Melf: completadas as regras individuais dos seis meteoros, ação bônus para gastar um ou dois, alcance de 36 m, explosões separadas, raio de 1,5 m, dano de 2d6 e progressão de dois meteoros por nível de espaço acima do 3º. EEPC e XGE continuam como registros independentes; não foi criada uma ficha 2024 inexistente.
- Consertar/Reparar (Mending): completados limite de 30 cm e reparo sem vestígios. Mantida a diferença: 2014 permite reparo físico de item mágico ou Constructo sem restaurar magia; 2024 só registra o reparo físico de item mágico sem restaurar magia. Confirmados componentes e listas de classe.
- Mensagem (Message): corrigidos componentes e listas de classe por edição. 2014 preserva V, S e fio de cobre; 2024 usa S e fio de cobre. Diferenciados os bloqueios: metal comum com espessura de 2,5 cm e madeira de 90 cm em 2014; pedra, metal ou madeira de 30 cm em 2024. A edição 2014 também mantém a regra explícita de contornar esquinas e atravessar aberturas.

As assertions do workflow protegem os IDs, os componentes, as distinções de edição, as progressões e as fontes. A conclusão da compilação, assinatura e empacotamento depende da CI acionada por esta atualização.

Versão Android: versionCode 109 / versionName 2.08.


## EDM2.0 v2.09 — auditoria mecânica do lote alfabético 4 (12 de dezembro de 2026)

- Rechecadas Chuva de Meteoros 2014/2024 e Ilusão Menor 2014/2024, preservando diferenças de cada edição.
- Adicionadas as fichas ausentes de Mente em Branco 2014 e 2024.
- Corrigido Espinho Mental 2024: agora é truque de Evocação sem Concentração; a versão XGE 2014 permanece como magia de 2º círculo.
- Revisada Farpas Mentais TCE 2014 e adicionada sua reimpressão PHB 2024 como registro separado.
- Incluídas assertions de regressão e versão Android v2.09 / versionCode 110. A validação final depende da CI Android.

## EDM2.0 v2.10 — auditoria mecânica do lote alfabético 5 (12 de dezembro de 2026)

- Despistar (Mislead): separados os efeitos de 2014 e 2024, incluindo a troca de sentidos por Ação Bônus apenas em 2014 e o término adicional da Invisibilidade ao causar dano em 2024.
- Modificar Memória (Modify Memory): completados os testes, condições, interrupções, fala compreensível, fixação da memória, restauração e progressões de espaços superiores.
- Cão Fiel de Mordenkainen: corrigidos os modos de ataque e as diferenças entre 2014 (ataque, perfurante, 100 pés) e 2024 (salvaguarda, força, 300 pés).
- Mansão Magnífica de Mordenkainen: rechecados dimensões, cubos, servos, objetos e término nas duas edições.
- Mover Terra: completados os limites geométricos, o intervalo de 10 minutos, as restrições de pedra e os efeitos sobre estruturas e vegetação; componentes 2014/2024 separados.
- Acrescentadas assertions de regressão para os dez registros.
- Corrigida a identificação dos artefatos do workflow, que antes nomeava os artefatos da candidata v2.09 como v2.08.

A CI Android da candidata v2.10 ainda precisa confirmar auditoria estática, APK assinado, verificação de assinatura e empacotamento.

## EDM2.0 v2.11 — auditoria mecânica do lote alfabético 6 (12 de dezembro de 2026)

- Indetectável (Nondetection): corrigidos os alvos válidos, limite de 10 pés em qualquer dimensão e componentes consumidos, preservando 25 PO (2014) e 25+ PO (2024).
- Aura Mágica de Nystul: completados Aura Falsa e Máscara; preservada a diferença de tendência (2014) e criatura voluntária/objeto não vestido ou carregado (2024).
- Esfera Congelante de Otiluke: corrigidos congelamento de água, contenção de nadadores, globo retido e progressão de dano; removida a regra falsa de congelar criatura reduzida a 0 PV.
- Esfera Resiliente de Otiluke: completadas barreira, imunidades, movimento e Desintegrar; corrigidos escola, classes e duração sem Concentração de 2024.
- Dança Irresistível de Otto: separadas as regras de 2014 e 2024, incluindo teste inicial apenas em 2024 e duração sem Concentração em 2024.
- Adicionadas assertions de regressão para os dez registros e atualizada a candidata para versionCode 112 / versionName 2.11.

A CI Android e os testes em dispositivo ainda precisam confirmar a candidata v2.11.

## EDM2.0 v2.12 — auditoria dos lotes alfabéticos 7–9 (12 de dezembro de 2026)

- **Lote 7:** Passwall, Pass without Trace, Phantasmal Force, Phantasmal Killer e Phantom Steed. Corrigidos estrutura/dimensões de passagem, aura e rastreamento, ilusões e testes, gatilhos de dano e regras/equipamento da montaria. Criada a ficha 2014 de Phantasmal Force.
- **Lote 8:** Planar Ally, Planar Binding, Plane Shift, Plant Growth e Poison Spray. Adicionada a ficha 2024 de Planar Ally; completadas negociação/pagamento, vínculo, opção de banimento exclusiva de 2014, enriquecimento vegetal e diferença entre salvaguarda de veneno 2014 e ataque mágico 2024.
- **Lote 9:** Polymorph, Power Word Stun, Power Word Kill, Power Word Heal e Prayer of Healing. Corrigidas exceções e PV de Polymorph, limiares de palavras de poder, dano adicional da versão 2024 de Power Word Kill, cura e benefícios de descanso. Criada a ficha 2014 de Power Word Heal; ajustados escola, alcance e componentes.
- Mantidas as redações de edição distintas; não foram criadas equivalências 2024 sem fonte oficial.
- Adicionadas assertions de regressão para IDs e diferenças mecânicas dos três lotes.
- Versão candidata: versionCode 113 / versionName 2.12.

A CI Android e os testes em dispositivo ainda precisam confirmar a candidata v2.12.

## EDM2.0 v2.13 — auditoria dos lotes alfabéticos 10–12 (12 de dezembro de 2026)

- **Lote 10:** Muralha Prismática, Ilusão Programada, Projetar Imagem, Proteção contra Energia e Proteção contra o Bem e o Mal. Corrigidas diferenças de dano por camada (10d6/12d6), gatilhos e reativação de ilusão, alternância de sentidos e componente material.
- **Lote 11:** Proteção contra Veneno, Purificar Alimentos e Bebidas, Regeneração, Remover Maldição e Revivificar. Separados neutralização de veneno versus condição Envenenado, doença versus deterioração, regeneração/reanexação, quebra de Sintonia, componente de diamantes de 300 PO em 2014 e exceção de morte por velhice em 2024.
- **Lote 12:** Reviver os Mortos, Vínculo Telepático de Rary, Reencarnação, Ressurreição e Ressurreição Verdadeira. Corrigidos requisitos da alma, cura de doenças, penalidades de retorno, tabela d100/d10, classes e componentes.
- Mantidas diferenças próprias de 2014 e 2024 sem fundir fichas.
- Três helpers independentes e assertions de CI adicionados para os trinta registros.
- Candidata atualizada para versionCode 114 / versionName 2.13.

A CI Android e os testes em dispositivo ainda precisam confirmar a candidata v2.13.

## EDM2.0 v2.14 — auditoria dos lotes alfabéticos 13–15 (12 de dezembro de 2026)

- **Lote 13:** Santuário, Silêncio, Sugestão, Sono e Simulacro. Separados os gatilhos de término, componentes, pool de PV versus testes repetidos e as diferenças de criação/reparo do Simulacro.
- **Lote 14:** Semiplano, Símbolo, Sinal de Esperança, Sugestão em Massa e Sentido da Besta. Detalhados os efeitos, gatilhos, alvos, limites e durações.
- **Lote 15:** Servo Invisível, Salto, Sexto Sentido, Santuário Particular de Mordenkainen e Vidência. Corrigidos limites operacionais, salto por edição, proteções e regras do sensor.
- Mantidas as fichas 2014 e 2024 independentes; 30 registros/variantes protegidos por assertions.
- Candidata Android: versionCode 115 / versionName 2.14.

A CI Android e os testes em dispositivo ainda precisam confirmar a candidata v2.14.

## EDM2.0 v2.15 — colecionar magias nas caixinhas (12 de dezembro de 2026)

- Adiciona a ação **Colecionar magia da biblioteca** no editor das caixinhas de notas.
- O seletor permite alternar entre D&D 5e 2014 e D&D 5.5e 2024, pesquisar por nome em português/inglês e aliases e filtrar por círculo.
- Inclui magias personalizadas salvas separadamente por edição.
- A escolha preenche o título com o nome da magia e o conteúdo com os metadados, descrição, regras, bloco de estatísticas e progressões disponíveis.
- Persiste um snapshot da magia e da edição na caixinha; substituição de texto pessoal exige confirmação e mantém a imagem existente.
- Candidata Android: versionCode 116 / versionName 2.15.

Validação: a função foi incorporada à candidata v2.17, cuja compilação, assinatura e empacotamento foram aprovados nas execuções #1480 e #1487. O usuário confirmou o uso da coleção e da rolagem de dados em testes anteriores.


## EDM2.0 v2.16 — ficha visual e dados tocáveis

- A ficha de magia ganhou apresentação visual própria e expressões de dados destacadas e tocáveis.
- A rolagem chama o mecanismo de dados já existente no aplicativo.

## EDM2.0 v2.17 — layout compacto das notas de magia

- Removidos os mini cartões que comprimiam textos longos.
- Conjuração, alcance, componentes, duração, classes, área, ataque e teste de resistência passaram a usar linhas de largura total.
- Descrição, dano/cura, efeitos e progressão usam seções simples com divisores discretos.
- As expressões de dados mantêm destaque e interação por toque.
- CI #1480 e #1487: auditoria estática, compilação, assinatura, verificação e empacotamento concluídos com sucesso.

## Manutenção — limpeza geral, ronda 1

- Inspecionada a árvore do repositório e a fonte Android expandida do build v2.17.
- Não foram encontrados arquivos temporários, backups, logs de debug, marcadores TODO/FIXME/XXX ou duplicatas binárias na fonte expandida.
- Os recursos examinados estão referenciados; não foram apagados assets, layouts ou dados históricos que ainda têm função.
- Corrigido o loop de incorporação das notas incrementais para incluir as versões v1.71, v1.72 e v1.73, já presentes em overlay/ mas anteriormente ignoradas.


## Manutenção — limpeza geral, ronda 2 (12 de dezembro de 2026)

- Removido do ZIP-base o workflow antigo android.yml da raiz; o workflow ativo em .github/workflows/android.yml permanece.
- Removido o helper sem chamadas appendDiceTerm.
- Removidos três Composables de textura sem consumidores (PaperGrungeOverlay, PaperCloudOverlay e PaperLeavesOverlay) e a estrutura PaperLeafMark.
- Removidos três imports sem uso: StrokeCap, drawscope.rotate e android.view.Gravity em NoteWidgetConfigureActivity.
- Removidas duas declarações de IDs XML sem referências (widget_note_root e widget_note_separator); as views do widget foram preservadas.
- Removida a rotina redundante que repetia essa limpeza em cada build, pois o ZIP-base passou a manter a fonte limpa.
- Corrigido o backup MainActivity.kt.orig, gerado automaticamente pelo patch: o script o elimina e a CI bloqueia arquivos .orig, .rej, .bak, ~ e .tmp.
- ZIP-base: 949.229 → 944.329 bytes; 27 → 26 arquivos.
- Projeto-fonte final: 28 arquivos, sem backups ou temporários.
- Workflow #1480: auditoria estática, compilação Gradle, assinatura APK, verificação e empacotamento aprovados.
- Sem alteração de versionCode/versionName; a limpeza não altera as funcionalidades da v2.17.


## Manutenção — limpeza geral, ronda 3 (12 de dezembro de 2026)

- Consolidada a documentação de continuidade: README, PROJECT_STATUS, TASKS, CHANGELOG e SPELL_AUDIT sincronizados com a candidata v2.17 e CI final #1487.
- Removida uma segunda seção redundante da v2.15 no CHANGELOG, mantendo o histórico individual das versões e sem apagar notas históricas usadas pelo script. O SPELL_AUDIT foi alinhado à contagem atual: 1.036 declarações, 1.036 IDs únicos e nenhuma duplicata.
- Revisados os arquivos Gradle, plugins, dependências diretas, Manifest, IDs, strings, caminhos do FileProvider, layouts e imagens; todos os elementos examinados têm uso confirmado.
- Projeto-fonte final: 28 arquivos e 2.655.450 bytes descompactados; sem arquivos vazios, duplicatas de conteúdo, backups, temporários ou marcadores TODO/FIXME/XXX/HACK/TEMP.
- ZIP-base: 944.329 bytes e 26 arquivos, 4.900 bytes menor que a versão inicial.
- Artefato APK #1487: 15.367.811 bytes; artefato de projeto-fonte #1487: 1.243.485 bytes. Em comparação com #1480, variação de +3 bytes e +10 bytes.
- CI #1487: auditoria estática, Gradle, assinatura, verificação e empacotamento aprovados.
- Nenhum outro arquivo de código, dependência ou asset foi removido nesta ronda por não haver prova de redundância.



## EDM2.0 v2.18 — atalhos de rolagem no editor (12 de dezembro de 2026)

- Adicionados três botões independentes no canto inferior direito da área de edição da nota.
- ATQ: rolagem imediata da expressão configurada; toque longo abre a configuração de dado, quantidade, modificador e dado extra opcional.
- DANO: permite configurar um bônus fixo aplicado às expressões roladas no campo de dano das magias colecionadas; campos reconhecidos como cura não recebem o bônus.
- O terceiro atalho abre a mesa completa de dados existente.
- As configurações são salvas localmente e permanecem disponíveis entre notas e reinicializações.
- Versão Android candidata: versionCode 119 / versionName 2.18. A validação final depende da CI desta atualização.


## EDM2.0 v2.19 — gaveta de rolagem configurável (12 de dezembro de 2026)

- Reorganiza os atalhos ATQ, DANO e mesa de dados numa gaveta vertical recolhível no canto inferior direito.
- Os botões passam a ter formato quadrado e fundos mais translúcidos.
- A configuração do dano adicional de magia aceita expressões completas de dados e modificadores, como 1d8+4.
- Permite criar até oito atalhos personalizados, cada um com rótulo e expressão de rolagem; toque longo permite editar ou remover.
- A gaveta e as preferências ficam salvas no aparelho; as configurações de acerto existentes são preservadas.
- Versão Android candidata: versionCode 120 / versionName 2.19. CI #1510 e #1511 aprovadas: auditoria, compilação, APK assinado, verificação da assinatura e pacote-fonte concluídos com sucesso.


## EDM2.0 v2.20 — rolagens rápidas nas notas e histórico (12 de dezembro de 2026)

- Corrige o hit-testing das expressões de dados no texto: somente toques sobre os caracteres da expressão acionam a rolagem.
- Adiciona o atalho **N.DANO** para configurar bônus de dano nas expressões roladas no corpo da nota, separado do bônus aplicado às magias colecionadas.
- Permite excluir expressões com d20 do bônus de dano das notas, incluindo modificadores isolados interpretados como testes d20.
- Adiciona histórico persistente por nota, que só é removido pela ação explícita **Limpar**, mediante confirmação.
- Reúne quatro controles independentes em **Configurações → Rolagens rápidas**: botões extras, rolagens no texto das notas, dano das caixas de magia e bônus de dano nas notas.
- Versão Android candidata: versionCode 121 / versionName 2.20.

Validação: a CI #1529 passou na auditoria estática, compilação, assinatura, verificação e empacotamento. Os artefatos dessa execução receberam incorretamente rótulos v2.19; a correção dos nomes está nesta branch e aguarda nova execução da CI. Teste em dispositivo/emulador permanece pendente.


- Quarta rodada do SRD 5.2.1: corrigidos Enfeitiçar Pessoa, Toque Necrótico, Orbe Cromático, Clone, Névoa Mortal e Leque Cromático; Círculo da Morte e Comando conferidos sem alterações. Os aliases de Névoa Mortal e Leque Cromático agora compartilham regras uniformes.
- A correção de Clone separa corretamente o material consumido (diamante) do alvo alternativo (uma polegada cúbica de carne). Toque Necrótico não acrescenta mais a mão espectral persistente da redação antiga; Leque Cromático deixa de usar a reserva de PV de 2014.
- Acrescentados oito testes de regressão para a quarta rodada. CI do novo head ainda precisa concluir; teste manual do APK continua pendente.


- Quinta rodada do SRD 5.2.1: corrigidos componente e presságios de Comunhão, lista de classes de Cone de Frio e tabela d10/progressão de Confusão. Comunhão com a Natureza, Compreender Idiomas, Compulsão, Conjurar Animais e Conjurar Celestial foram conferidas sem alterações.
- Oito testes de regressão novos cobrem esta rodada; a CI do novo head segue pendente até concluir os testes, auditoria e build. O teste manual do APK no dispositivo ainda não foi feito.


- Sexta rodada do SRD 5.2.1: corrigidas as progressões de dano de Conjure Elemental (+1d8), Conjure Fey (+1d12) e Conjure Minor Elementals (+1d8), conforme o espaço acima do nível-base. Contact Other Plane recebeu a CD 15 e os efeitos completos de sucesso/falha; Contingency agora registra a ativação inevitável no primeiro gatilho. Conjure Woodland Beings, Contagion e Continual Flame passaram sem divergências nos campos auditados.
- Foram adicionados oito testes de regressão para a sexta rodada. CI do novo head está em execução; o APK ainda precisa de teste manual no dispositivo.


- Sétima rodada do SRD 5.2.1: Control Water recebeu as classes oficiais e os quatro efeitos completos; Create or Destroy Water ganhou o componente e escalonamento corretos; Create Undead foi alinhada às categorias de cadáver e às opções de Ghast/Wight/Mummy por círculo; Creation recebeu pincel, tabela de materiais e limites; Cure Wounds deixou de excluir Mortos-Vivos e Constructos. Control Weather, Counterspell e Create Food and Water foram confirmadas sem divergências nos campos auditados.
- Oito testes de regressão da sétima rodada foram adicionados. As primeiras execuções identificaram assertions imprecisas, já corrigidas no head atual; a CI precisa concluir novamente.
