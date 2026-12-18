# EDM2.0 v2.40 — auditoria editorial de magias

**Estado:** planejamento e levantamento inicial concluídos; auditoria editorial em andamento.  
**Base:** `main`, EDM2.0 v2.39 / versionCode 142.  
**Branch:** `audit/editorial-audit-v240`.  
**Alvo de release:** versionName 2.40 / versionCode 143, não aplicado até o aceite editorial.

- [x] Criar branch exclusiva sobre a main estável.
- [x] Confirmar linha de base do catálogo em `overlay/SpellLibrary.kt`: 1.054 declarações, 1.052 IDs únicos.
- [x] Confirmar a contagem por prefixo: 369 declarações/368 IDs únicos (2014), 385/384 (2024), 300/300 (suplementos).
- [x] Comparar os IDs com as branches históricas de auditoria e recuperação; os 1.052 IDs únicos coincidem, sem perda de IDs em relação a essas bases.
- [x] Confirmar que os 214 campos-base genéricos de classe possuem resolução dinâmica e os 92 marcadores de progressão possuem entradas de mapeamento.
- [x] Criar o plano de auditoria e atualizar a matriz editorial.
- [ ] Reconciliar todos os lotes de `SPELL_AUDIT.md` com a matriz, por ID e publicação.
- [ ] Marcar separadamente revisão integral, correção pontual, evidência secundária e ficha bloqueada.
- [x] Cotejar Sussurros Dissonantes (`55-sussurros`) com Basic Rules 2024 e SRD 5.2.1 oficial.
- [x] Cotejar Fundir-se à Pedra (`55-fundir-pedra`) com Basic Rules 2024 e SRD 5.2.1 oficial.
- [x] Cotejar Mensagem (`55-mensagem`) com Basic Rules 2024 e SRD 5.2.1 oficial.
- [x] Cotejar Reparar (`55-consertar`) com Basic Rules 2024 e SRD 5.2.1 oficial.
- [x] Corrigir Espinho Mental (`55-espinho-mental`): remover sobrescrita incorreta de truque/Evocação e alinhar nível 2, Adivinhação, componentes, alcance, concentração, rastreamento e progressão ao SRD 2024.
- [x] Corrigir Enfeitiçar Monstro (`55-enfeiticar-monstro`): corrigir alcance para 9 m e registrar o encerramento quando o conjurador/aliados causam dano ao alvo.
- [x] Cotejar Acalmar Emoções (`55-acalmar-emocoes`) com SRD 5.2.1 e corrigir restrição a Humanoides, área, escolha de efeitos e encerramento.
- [x] Criar testes de regressão para os sete registros revisados.
- [x] Revisar individualmente as três magias de detecção da p. 123: Detectar o Bem e o Mal, Detectar Magia e Detectar Veneno e Doença; conferir classes, alcance, barreiras e modos de detecção.
- [x] Revisar Detectar Pensamentos (`55-detectar-pensamentos`): Sentir/Ler Pensamentos, restrições de idioma/telepatia, sondagem profunda, ciência do alvo e contramedida de Inteligência (Arcana).
- [x] Revisar Porta Dimensional (`55-porta-dimensional`): distância/direção, criatura voluntária, espaços de chegada e falha com dano de força.
- [x] Corrigir Semiplano (`55-semiplano`): saída voluntária de criaturas com condição Caído e ligação a semiplanos anteriores ou de outro conjurador conhecidos.
- [x] Corrigir Disfarçar-se (`55-disfarcar-se`): variação de altura/peso, restrição de membros e inspeção pela Ação de Estudar.
- [x] Revisar Desintegrar (`55-desintegrar`): alvo visível, dano, desintegração, tamanho de objetos e progressão de +3d6.
- [x] Adicionar testes de regressão individuais para Detectar Pensamentos, Porta Dimensional, Semiplano, Disfarçar-se e Desintegrar.
- [x] Reconciliar o inventário SRD 5.2.1: 87 revisadas, 252 pendentes, 177 títulos mapeados e 162 ainda sem ID vinculado.
- [x] Revisar Dissipar o Bem e o Mal (`55-dissipar-bem-mal`): funções de quebra de encantamento e expulsão, destinos de Mortos-Vivos e Fadas.
- [x] Revisar Dissipar Magia (`55-dissipar-magia`): classes completas, testes contra CD e encerramento automático com espaço superior.
- [x] Adicionar Adivinhação/Divinação (`55-divinacao`) ao catálogo 5.5e e testar pergunta de até sete dias e chance cumulativa de não resposta.
- [x] Cotejar Favor Divino (`55-favor-divino`) e Destruição Divina (`55-golpe-divino`) com a fonte 2024.
- [x] Corrigir Palavra Sagrada (`55-palavra-divina`): limites de PV e expulsão planar independente dos PV.
- [x] Corrigir Dominar Besta (`55-dominar-besta`): Patrulheiro, comandos telepáticos, Reações e progressão de duração nos espaços 5º–7º.
- [x] Cotejar Dominar Monstro (`55-dominar-monstro`) com a progressão de 9º círculo e comandos telepáticos.
- [x] Corrigir Sonho (`55-sonho`): mensageiro Incapacitado, alvo acordado, moldagem do sonho e efeito aterrorizante.
- [x] Corrigir Druidismo (`55-druidismo`): quatro efeitos, sinal do clima por 1 rodada e limite do Cubo de 1,5 m.
- [x] Criar testes de regressão para as fichas revisadas na rodada 12.
- [x] Atualizar o inventário SRD 5.2.1 para 87 revisadas e 252 pendentes.
- [ ] Cotejar todas as demais fichas do SRD 5.2.1 (2024), com status por ID.
- [x] Corrigir atribuição de fonte para Chuva de Meteoros (`55-chuva-meteoros`), Ilusão Menor (`55-ilusao-menor`) e Mente em Branco (`55-mente-em-branco`): SRD 5.2.1 e reimpressão no Player’s Handbook 2024.
- [ ] Auditar mecanicamente estas três fichas, além das demais fichas SRD ainda sem revisão integral.
- [ ] Cotejar todas as fichas do SRD 5.1 (2014).
- [ ] Cotejar todas as fichas do Player’s Handbook 2024.
- [ ] Cotejar todas as fichas do Player’s Handbook 2014.
- [ ] Revisar os suplementos já presentes no catálogo, livro por livro, preservando reimpressões e variantes.
- [ ] Confirmar listas de classe, componentes, tempo, alcance, duração, mecânica, exceções e progressão.
- [ ] Adicionar testes de regressão para cada correção e para todos os mapeamentos de classe/progressão.
- [ ] Executar CI, compilar e assinar o APK sem alterar R8/minificação.
- [ ] Testar a versão candidata no Android físico antes de promovê-la.

**Limites:** não adicionar novos livros nesta entrega; não misturar 2014 e 2024; não inferir regras ausentes; conteúdo D&D: World of Warcraft permanece em trilha separada. Não declarar um livro revisado enquanto houver IDs sem status individual.



---

# EDM2.0 v2.37 — correção de perda de notas e caixinhas

**Branch:** `fix/durable-note-sync-v237`, baseada na candidata v2.36.

- [x] Mesclar notas locais e remotas na carga do Firestore.
- [x] Preservar notas exclusivamente locais durante a mesclagem.
- [x] Resolver conflitos por timestamp de edição por ficha.
- [x] Preservar conteúdo local divergente de fichas legadas da v2.36 sem timestamp.
- [x] Confirmar a cópia local mesclada antes de sincronizar novamente.
- [x] Marcar edições de ficha e operações de organização com timestamp.
- [x] Salvar caixinhas após 450 ms e também ao fechar ou concluir a edição.
- [x] Aguardar confirmação limitada do checkpoint em segundo plano.
- [x] Acrescentar assertions de regressão à CI.
- [ ] Confirmar compilação e artefatos assinados na CI.
- [ ] Testar no Android físico: editar nota, criar/editar caixinha, fechar/reabrir, testar offline/online e reinstalar apenas depois de confirmar a sincronização.

**Limite:** esta atualização protege dados locais que ainda existem no aparelho. Ela não recria dados apagados anteriormente que nunca chegaram à nuvem.

---

# EDM2.0 v2.36 — desempenho e salvamento automático reforçado

**Branch:** `feat/performance-autosave-v236`, baseada em `recovery/v2.30-stable-base` (v2.35 funcional).  
**Objetivo:** reduzir a janela de perda de alterações locais/nuvem e salvar o perfil automaticamente sem trabalho pesado na thread principal.

- [x] Manter debounce de edição para não gravar a cada tecla.
- [x] Confirmar gravações locais de notas/marcadores no executor de fundo dedicado.
- [x] Registrar o rascunho ativo do editor no ciclo de vida e recolhê-lo em `Activity.onStop()`.
- [x] Forçar checkpoint local e solicitar sincronização imediata das notas ao entrar em segundo plano.
- [x] Reduzir o debounce de sincronização da nuvem para 700 ms, mantendo coalescência e execução fora da thread principal.
- [x] Salvar automaticamente alterações do perfil após 650 ms de pausa, primeiro no aparelho e depois no Firestore quando autenticado.
- [x] Comparar `updated_at` local com `updatedAt` remoto para não substituir um perfil local mais recente por uma cópia antiga.
- [x] Manter rascunhos feitos enquanto a leitura inicial da conta está pendente.
- [ ] Concluir CI v2.36: auditoria estrutural, compilação Gradle, APK assinado, verificação da assinatura e artefatos.
- [ ] Testar em Android físico: editar uma nota e fechar imediatamente, reabrir, testar offline/online, editar nome/foto do perfil e reinstalar após confirmar sincronização.
- [ ] Verificar por Logcat o uso de memória e fluidez em sessões longas.

**Limites:** `onStop()` é uma última tentativa, não uma garantia contra encerramento forçado, falta súbita de energia ou desinstalação imediata. A cópia recuperável após reinstalação depende da sincronização na conta ter concluído; perfil sem login permanece somente no aparelho. A CI não substitui o teste em dispositivo real.

---

# Continuidade — revisão editorial por edição e fonte

**PR:** #50 — branch `feat/audit-export-catalogs-v231`.  
**Data:** 14 de dezembro de 2026.

## Sussurros Dissonantes — SRD 5.2.1 (2024)
- [x] Completar mecânica detalhada: alvo visível, resistência de Sabedoria, dano, movimento pela Reação disponível, sucesso e progressão.
- [x] Adicionar teste de regressão no JSON exportado da fonte 2024.
- [ ] Confirmar teste e auditoria na CI do novo head.

## Revisão editorial detalhada
- [x] Criar matriz separada por edição e grupo de fonte em `SPELL_EDITORIAL_REVIEW_MATRIX.md`.
- [ ] Revisar todas as fichas do SRD 5.2.1 (2024), uma por uma.
- [ ] Revisar todas as fichas do SRD 5.1 (2014), uma por uma.
- [ ] Revisar o Player’s Handbook 2024 separadamente do SRD 5.2.1.
- [ ] Revisar o Player’s Handbook 2014 separadamente do SRD 5.1.
- [ ] Revisar suplementos individualmente, preservando reimpressões e variantes mecânicas.
- [ ] Registrar fonte consultada, campos comparados, divergências, correções e testes para cada ficha.
- [ ] Não marcar fonte/livro como revisado enquanto houver fichas pendentes ou bloqueadas.

**Regra de aceite:** passar na auditoria estrutural não significa estar editorialmente revisado. Não inferir mecânicas ausentes; bloquear a ficha até obter fonte primária/licenciada.

---

# Quadro de continuidade

**Revisado em:** 16 de dezembro de 2026  
**Branch principal:** `main` — EDM2.0 v2.39 / versionCode 142, baseada na restauração funcional v2.38 / code 141.  
**Branch integrada:** `feat/individual-spell-library-toggles`.  
**PR:** #58 — integrada após CI e teste em Android físico aprovados.  
**CI:** execução #1993 aprovada; APK assinado e verificado, artefatos gerados.  
**Teste físico:** confirmado pelo responsável do projeto.
## WoW — Fase 13

- [x] Comparar Nova Gélida (Frost Nova) com transcrição secundária e registrar os campos examinados.
- [x] Comparar Golpe do Flagelo (Scourge Strike) com transcrição secundária e registrar gatilho, dano, condição e progressão.
- [x] Confirmar que os campos já coincidem com o catálogo; não criar alterações mecânicas sem necessidade.
- [x] Atualizar a matriz para distinguir comparação mecânica secundária de validação contra texto licenciado.
- [x] Acrescentar assertions de regressão para IDs e regras centrais das duas fichas.
- [ ] Conferir as duas fichas com o texto licenciado da publicação.
- [ ] Continuar a auditoria das 69 magias; resolver Eye Beam somente com fonte primária/licenciada.

## Biblioteca de magias — seleção individual por fonte (concluída na v2.39)

- [x] Mostrar cada livro/suplemento como opção independente em Configurações para D&D 5e e 5.5e.
- [x] Guardar as preferências separadamente por edição.
- [x] Aplicar as opções à Biblioteca e ao seletor de magia das notas.
- [x] Ao desativar um livro, manter magias reimpressas que ainda tenham outra fonte ativa.
- [x] Manter magias personalizadas sempre visíveis.
- [x] Remover os fluxos antigos de download GZIP, exportação ZIP e publicação de pacotes.
- [x] Confirmar que desativar/reativar fontes não apaga dados e persiste após reiniciar o aplicativo.

## V2.28 — reconciliar a lista de Paladino 2014

- [x] Adicionar Auxílio (Aid) 2014, que faltava no catálogo atual.
- [x] Preservar a ficha 2024 em ID independente.
- [x] Adicionar o título original `Aid` como alias pesquisável de `Auxílio`.
- [x] Registrar o efeito nos PV atuais e máximos, três alvos, duração e progressão de círculos.
- [x] Proteger a ficha com assertions de CI.
- [x] Documentar a auditoria de cobertura 53/53 no arquivo `PALADIN_2014_AUDIT.md`.
- [x] Executar CI completa: auditoria estática, compilação, assinatura, verificação e empacotamento (#1620).
- [ ] Testar busca por `Aid`/Auxílio e filtro Paladino 2014 em dispositivo/emulador.
- [x] Encerrar PR #33 como substituída após integração da PR #44.

## PRs e auditorias reconciliadas

- [x] Integrar PR #43 (v2.27); ela também inclui o trabalho da PR #41.
- [x] Encerrar PR #41 como já integrada.
- [x] Encerrar PR #40: regra de Localizar Animais ou Plantas 2014 e teste já estão na main.
- [x] Encerrar PR #37: regras revisadas de 9º círculo 2014 já estão na main; não reintroduzir texto antigo do EEPC que foi corrigido por errata.
- [x] Encerrar PR #29 como substituída; os dados presentes no catálogo atual já cobrem seu escopo e o ID alternativo de Rajada Prismática não deve virar segunda ficha.
- [ ] Continuar a revisão mecânica das 69 magias de WoW. Os IDs já estão no catálogo, mas a PR #32 não é prova de revisão mecânica completa; continuar a comparação por fonte e manter separadas as regras que divergirem.

## Cobertura de suplementos — atualização de 14 de dezembro de 2026

- [x] Confirmar a contagem de 20 magias novas de *Obojima: Tales from Yatamon* com a editora e localizar a seção de magias no sumário oficial do D&D Beyond.
- [ ] Extrair os 20 títulos de Yatamon e comparar com o catálogo; confrontar 5.5e original com a conversão 2014 sem duplicar por nome.
- [x] Identificar os sete títulos de magia de *Frontiers of Eberron: Quickstone* no índice oficial.
- [ ] Cotejar as fichas de Absorb Elements, Earthbind, Earth Tremor e Mold Earth contra as respectivas fontes de origem.
- [ ] Comparar Magecraft com *Exploring Eberron* e decidir se é reimpressão ou variante mecânica.
- [ ] Obter e revisar as fichas de Gray Gaze e Orien Step antes de cadastrar.
- [ ] Manter *Obojima: Tales from Yatamon* (20, 5.5e com conversão) separado de *Tales from the Tall Grass* (50, 2014).

## Testes pendentes de produto

- [ ] Testar Biblioteca de Magias e “Colecionar magia”, incluindo a duplicata Controlar Chamas.
- [ ] Testar pesquisa em português/inglês, filtros por círculo e classe, detalhes e rolagem.
- [ ] Testar persistência das magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em aparelho físico ou emulador.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.

## Busca completa de magias e sugestões garantidas — v2.25

- [x] Fazer o reconhecimento nas notas consultar todos os aliases PT-BR já registrados na biblioteca, não apenas nome e título inglês.
- [x] Mapear “Identificação” e “Identificar” para a magia canônica Identify nas edições 5e/5.5e.
- [x] Incluir aliases derivados de spellIdentityAliases no índice de reconhecimento de notas.
- [x] Remover o descarte da melhor sugestão por comprimento mínimo, score mínimo ou empate.
- [x] Garantir que cada toque amarelo devolva uma única melhor sugestão sempre que o catálogo tiver entradas.
- [x] Preservar confirmação explícita antes de substituir o texto e manter conversão em lote apenas para correspondências exatas.
- [ ] Confirmar auditoria estática, compilação Gradle, APK assinado e empacotamento na CI v2.25.
- [ ] Testar em dispositivo: “Identificação”, aliases já usados nas notas, itens com erro de digitação, toque amarelo e confirmação.

## Desempenho de fichas extensas — v2.24

- [x] Carregar catálogos e índice de reconhecimento de magias em segundo plano.
- [x] Reutilizar os catálogos e o índice entre fichas, invalidando-os quando magias personalizadas mudarem.
- [x] Executar a varredura de texto com debounce em thread de trabalho e descartar resultados antigos.
- [x] Calcular sugestões aproximadas amarelas somente ao tocar na linha correspondente.
- [x] Evitar StaticLayout e alocações repetidas nas caixinhas de magia sem imagem.
- [x] Reduzir cache de bitmaps e limitar a decodificação de imagens a 1440px para reduzir pressão de memória.
- [ ] Confirmar auditoria estática, compilação Gradle, APK assinado e empacotamento na CI v2.24.
- [ ] Testar em dispositivo uma ficha extensa com várias magias/caixinhas, rolagem, toque em sugestões e abertura/fechamento de imagem.

## Reconhecimento e sugestões de magias nas notas — v2.23

- [x] Adicionar traduções alternativas PT-BR para nomes de magias usados nas notas.
- [x] Reconhecer listas de truques e listas de círculos numerados.
- [x] Manter azul para correspondência exata e amarelo para reconhecimento incerto.
- [x] Fazer o toque amarelo mostrar uma única sugestão mais provável, sem lista de alternativas.
- [x] Exigir confirmação explícita antes de transformar a sugestão amarela em caixinha.
- [x] Manter a conversão em lote restrita a correspondências exatas.
- [ ] Confirmar auditoria estática, compilação Gradle, APK assinado e empacotamento na CI v2.23.
- [ ] Testar em dispositivo: Acelerar, Contrafeitiço, Gravidade Reversa, Onda de Pulso, Dolina Gravitacional, Amarrar Essência, Dádiva da Presteza, Bolso no Pulso, seleção múltipla e sugestões amarelas.

## Biblioteca EEPC/XGE — estado final do cotejo de reimpressões

- [x] Concluir a comparação dos 43 pares EEPC/XGE, mantendo 86 registros independentes (43 por livro).
- [x] Preservar as correções da errata EEPC v1.5 (2017) em Faca de Gelo, Imolação, Investidura da Pedra e Pirotecnia.
- [x] Manter as diferenças de classe de Onda de Maré e Redemoinho: EEPC impresso Druida/Mago; XGE Druida/Feiticeiro/Mago.
- [x] Corrigir o mapa de classes para incluir Mago em Transmutar Rocha, além de Druida.
- [x] Adicionar assertions para os 43 pares, as listas XGE e as duas diferenças de classes EEPC/XGE.
- [x] Confirmar CI Android v2.21 completa no workflow #1562.
- [ ] Testar instalação, biblioteca, pesquisa e filtros em dispositivo/emulador.

## Correções das rolagens rápidas — v2.20

- [x] Restringir o hit-test para que só role ao tocar nos caracteres da expressão de dados.
- [x] Adicionar o atalho N.DANO com expressão de bônus separada do dano das caixas de magia.
- [x] Permitir excluir rolagens com d20 do bônus das notas, incluindo modificadores isolados tratados como teste d20.
- [x] Adicionar histórico persistente por nota no cabeçalho e ação explícita Limpar com confirmação.
- [x] Criar Configurações → Rolagens rápidas com quatro controles independentes.
- [x] Integrar as mudanças no overlay e atualizar a versão para v2.20 / versionCode 121.
- [x] Atualizar as verificações estáticas do workflow para a nova ligação do toque, versão e padrões iniciais desativados das quatro opções de rolagem.
- [x] Confirmar auditoria, compilação Gradle, assinatura, verificação e empacotamento na CI v2.20 (#1532 e #1536).
- [x] Confirmar os artefatos `EDM2.0-APK-v2.20` e `EDM2.0-PROJETO-FONTE-v2.20`.
- [ ] Testar o toque, os bônus, as quatro configurações e o histórico em dispositivo ou emulador.

## Gaveta de rolagem configurável — v2.19

- [x] Empilhar ATQ, DANO e mesa de dados em uma coluna no canto inferior direito.
- [x] Tornar os botões quadrados e reduzir a opacidade dos fundos.
- [x] Adicionar alça para recolher/expandir a gaveta e persistir a preferência.
- [x] Permitir expressão completa de dados e modificadores no bônus de dano das magias.
- [x] Permitir criar até oito atalhos extras com rótulo e expressão próprios; toque rola e toque longo edita/remove.
- [x] Preservar configurações de acerto e migrar bônus numérico anterior.
- [x] Confirmar auditoria, compilação, assinatura e empacotamento na CI Android v2.19 (#1510 e #1511).
- [ ] Testar visual e funcionalmente a gaveta, o dano extra e os atalhos personalizados em dispositivo ou emulador.

## Atalhos de rolagem no editor — v2.18

- [x] Adicionar botão ATQ no canto inferior direito, com toque para rolar e toque longo para configurar dado, quantidade, modificador e dado extra.
- [x] Persistir as configurações de acerto e o bônus de dano nas preferências locais do aplicativo.
- [x] Adicionar configuração do bônus fixo e aplicá-lo às rolagens no campo de dano das magias colecionadas, sem somá-lo a campos reconhecidos como cura.
- [x] Adicionar terceiro atalho para abrir a mesa completa de dados existente.
- [x] Integrar a alteração ao overlay oficial e preparar versão v2.18 / versionCode 119.
- [ ] Confirmar auditoria, compilação, assinatura e empacotamento na CI Android da v2.18.
- [ ] Testar visual e funcionalmente os três botões em dispositivo ou emulador.

## Limpeza geral — plano de três rondas

### Ronda 1 — inventário e limpeza segura (concluída)
- [x] Inventariar arquivos rastreados na raiz, overlay e workflow.
- [x] Inspecionar a fonte Android expandida e conferir referências de layouts, XMLs, IDs, strings, ícone e texturas.
- [x] Procurar backups, temporários, logs de depuração, marcadores TODO/FIXME/XXX e duplicatas binárias.
- [x] Confirmar 1.036 declarações de catálogo e 1.036 IDs únicos.
- [x] Corrigir a incorporação das notas históricas v1.71–v1.73.
- [x] Atualizar README, PROJECT_STATUS, TASKS e CHANGELOG para refletirem a candidata v2.17.
- [x] Validar o script atualizado na CI #1462; build assinado, assinatura e empacotamento passaram.

### Ronda 2 — auditoria profunda do código e do ZIP-base (concluída)
- [x] Inspecionar o ZIP-base original e a fonte extraída.
- [x] Remover o workflow antigo android.yml da raiz do ZIP-base.
- [x] Remover o helper sem chamadas appendDiceTerm.
- [x] Remover PaperGrungeOverlay, PaperCloudOverlay, PaperLeavesOverlay e a estrutura PaperLeafMark, todos sem consumidores.
- [x] Remover imports sem uso StrokeCap, drawscope.rotate e android.view.Gravity na tela de configuração.
- [x] Remover as declarações de IDs XML sem referências widget_note_root e widget_note_separator, preservando as views e o visual do widget.
- [x] Remover a geração de backup MainActivity.kt.orig do artefato final; o workflow também rejeita .orig, .rej, .bak, ~ e .tmp.
- [x] Retirar a rotina de limpeza redundante de apply-update.sh, pois o ZIP-base já está limpo.
- [x] Reduzir o ZIP-base de 949.229 para 944.329 bytes e de 27 para 26 arquivos.
- [x] Inspecionar o artefato-fonte final: 28 arquivos, sem temporários ou backups.
- [x] Validar auditoria estática, compilação, assinatura, empacotamento e salvamento dos artefatos na CI #1480.

### Ronda 3 — higiene final e validação (concluída)
- [x] Revisar README, PROJECT_STATUS, TASKS, CHANGELOG e SPELL_AUDIT; remover a seção v2.15 duplicada, corrigir informações de CI desatualizadas e atualizar a contagem global do catálogo para 1.036 IDs únicos sem duplicatas.
- [x] Confirmar que o workflow temporário foi removido e que apenas o Android workflow oficial permanece.
- [x] Conferir scripts, intervalos e presença de todas as notas incrementais exigidas pelo apply-update.sh.
- [x] Revisar Manifest, Gradle, IDs, strings, FileProvider paths, layouts de widget e assets visuais.
- [x] Confirmar 28 arquivos no pacote-fonte final, sem arquivos vazios, backups/temporários, marcadores de trabalho ou duplicatas binárias.
- [x] Comparar os tamanhos dos artefatos #1480 e #1487 e registrar o tamanho final do ZIP-base.
- [x] Executar a CI final #1487; auditoria, compilação, assinatura, empacotamento e salvamento dos artefatos aprovados.


A auditoria detalhada está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído e validado

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Adicionar 15 magias oficiais de D&D Beyond Drops somente à biblioteca 5.5e.
- [x] Substituir 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- [x] Substituir 92 instruções genéricas de níveis superiores por progressões individualizadas.
- [x] Completar os registros de *Ravenous Void*, *Life Transference*, *Galder's Tower* e *Galder's Speedy Courier*.
- [x] Incorporar erratas de Xanathar para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.
- [x] Integrar as correções iniciais em `main` pelo PR #3.
- [x] Integrar o primeiro lote de regras e fontes de magias por meio do PR #4.
- [x] Compilar o APK após o PR #4 no workflow #289.
- [x] Integrar o segundo lote de regras por meio do PR #5.
- [x] Confirmar o build #290 após o PR #5.
- [x] Compilar o APK assinado e verificar a assinatura no workflow #288.
- [x] Gerar e salvar os artefatos APK e projeto-fonte.

## Em andamento — revisão editorial

- A auditoria corrigida partiu de 89 pendências reais no subconjunto `supp-xge-`.
- Os lotes seguintes completaram as fichas em etapas; a branch `spell-contextual-rules-dec-2026` registra o fechamento do subconjunto: 94 identificadores XGE têm casos próprios com conteúdo em `mechanics`.
- A mesma branch detalha os quatro registros Portal/Portão e completa Esfera Vitriólica e Muralha de Luz, além de corrigir a lista de classes do registro 2014.
- Um lote adicional, também restrito à 5.5e, detalha Marca do Caçador, Imagem Espelhada, Esfera Flamejante, Raio Lunar, Padrão Hipnótico e Medo conforme o SRD 5.2.1.
- Um lote posterior, restrito a IDs `55-`, corrige ou amplia Flecha Ácida, Mensageiro Animal, Queda Suave, Convocar Familiar, Forma Gasosa, Respingos Ácidos e Círculo da Morte conforme o SRD 5.2.1.
- Uma terceira rodada 5.5e corrige Comando, Santuário, Passos Largos, Passos sem Pegadas, Localizar Objeto, Muralha de Vento, Caminhar Sobre as Águas e Vínculo Planar conforme as regras de 2024.
- Uma quarta rodada, limitada à 5.5e, corrige Escuridão, Visão no Escuro, Luz do Dia, Sugestão, Encontrar Montaria e Muralha de Fogo conforme o SRD 5.2.1.
- Uma quinta rodada, também exclusiva da 5.5e, completa Contramágica, Convocar Familiar, Encontrar Montaria, Animar Mortos e Animar Objetos; uma conferência final corrige Santuário.
- Uma sexta rodada, exclusiva da 5.5e, completa Conjurar Animais, Conjurar Elemental, Conjurar Elementais Menores e Conjurar Celestial; também adiciona Conjurar Feérico, ausente do catálogo.
- Uma sétima rodada 5.5e corrige Compulsão, Tentáculos Negros, Névoa Mortal, Dominar Monstro e Dominar Pessoa, incluindo as duas declarações duplicadas de algumas magias.
- Uma oitava rodada, limitada à 5.5e, completa Globo de Invulnerabilidade, Desintegrar, Inverter a Gravidade, Jaula de Força, Tempestade de Fogo e Terremoto, incluindo as declarações duplicadas.
- A auditoria estática encontrou e tratou as três entradas 5.5e sem regras mecânicas explícitas no campo próprio. O restante da edição ainda precisa de revisão editorial; esta branch aguarda compilação CI e testes no aplicativo.

## Próximas prioridades

- [ ] Integrar/revisar a branch `spell-contextual-rules-dec-2026` e executar o workflow Android; confirmar build antes de declarar validação.
- [ ] Continuar a revisão editorial da biblioteca 5.5e, confrontando classes, componentes, descrição, efeitos, exceções e progressões com as fontes de 2024.
- [ ] Planejar e implementar a biblioteca oficial como pacote compacto opcional: download sob demanda, leitura offline, verificação de versão/hash, atualização atômica e remoção sem apagar magias personalizadas.
- [ ] Separar os dados da biblioteca 5.5e do Kotlin/APK; validar tamanho real do pacote e testar download, falha de rede, atualização e remoção antes de publicar.
- [x] Remover as declarações duplicadas de catálogo: a auditoria estática atual encontrou 872 declarações e 872 IDs únicos, sem duplicatas nas bibliotecas 2014, 2024 ou suplementares.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion*, separando o conteúdo crossover.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em dispositivo ou emulador.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.

## Rodada 9 — nomes e fichas

- [x] Padronizar nomes de magias identificadas da 5e/2014 e 5.5e/2024 pelo glossário inglês–português do SRD.
- [x] Manter nome original em inglês pesquisável para os registros normalizados.
- [x] Traduzir editorialmente as 15 magias D&D Beyond Drops e preservar o original em inglês.
- [x] Completar o campo `mechanics` das cinco fichas 2014 sem regras contextualizadas.
- [x] Completar campos estruturados de dano, salvaguarda, ataque e progressão nas fichas 5.5e identificadas.
- [ ] Continuar revisão nominal e editorial de magias de suplementos que não constam do glossário SRD.
- [x] Segunda conferência do glossário: corrigir outros nomes de SRD que ainda usavam literalizações antigas, incluindo Turvar, Esquentar Metal, Tempestade Glacial, Lendas e Histórias, Identificar, Remeter, Terreno Alucinatório, Vínculo Telepático, De Carne para Pedra, Encontrar Armadilhas, Despedaçar, Suplício, Moléstia e Dominar Fera.
- [x] Completar a regra contextual de Sonho, incluindo o alvo acordado, a espera pelo sono, o mensageiro em transe e o limite da mensagem.
- [x] Ampliar a normalização para 160 nomes/aliases PT-BR e registrar que traduções D&D Beyond Drops são editoriais.


## Rodada 10 — correção do build e nomenclatura 5.5e

- [x] Corrigir os argumentos Kotlin incompatíveis em Animar Objetos, Animar Mortos e Convocar Montaria (`rules/up` para `mechanics/higher`).
- [x] Completar os dados do bloco de estatísticas de Animar Objetos com imunidades, sentidos, idiomas e atributos.
- [x] Acrescentar 30 aliases PT-BR/EN da 5.5e, incluindo os nomes da lista SRD consultada.
- [x] Corrigir o título-base de Identify para **Identificar** e manter Blur como **Turvar** para a edição 2024.
- [x] Executar e validar o build assinado v1.97 / versionCode 98; os commits posteriores de v1.98 também foram compilados.
- [ ] Continuar o cotejo das demais magias 5.5e, priorizando campos de dano, salvaguarda, ataque, área, duração e progressão que ainda possam estar incompletos.


## Rodada 11 — revisão de Identificar 2024

- [x] Remover a pena de coruja do componente material; manter a pérola de 100 PO ou mais do SRD 5.2.1.
- [x] Explicitar o toque durante toda a conjuração, o nome da magia criadora do objeto e os efeitos mágicos ativos em itens e criaturas.
- [x] Validar o build assinado v1.98 / versionCode 99 após a integração (workflow #303).
- [ ] Prosseguir a comparação das fichas 5.5e restantes com o SRD 5.2.1.


## Rodada 12 — correções mecânicas 5.5e

- [x] Corrigir **Aprimorar Atributo**: cinco atributos elegíveis, sem Constituição e sem PV temporários; incluir Patrulheiro e Mago e progressão por espaço superior.
- [x] Completar **Aumentar/Reduzir**: lista de classes 2024, salvaguarda, mudança de categoria, itens redimensionados, Ataques Desarmados e campos estruturados de dano.
- [x] Atualizar **Banquete de Heróis** conforme 2024: Bardo/Clérigo/Druida, alcance Pessoal, cubo de 3 m, Resistência a veneno, imunidades a condições e PV máximos/atuais.
- [x] Padronizar aliases em inglês e PT-BR, preservando os IDs internos e a biblioteca 2014.
- [x] Atualizar overlay, nota de versão, assertions do CI e versionCode/versionName para v1.99 / 100.
- [ ] Integrar a atualização e validar o APK assinado e o pacote de projeto-fonte no workflow Android.
- [ ] Prosseguir a revisão editorial das demais magias 5.5e após a validação.


## Rodada 13 — regras suplementares e nomenclatura (9 de dezembro de 2026)

- [x] Criar branch isolada `fix/spell-library-content-audit-2026-12-09`, baseada na `main`.
- [x] Acrescentar `withCompletedSupplementMechanics()` ao pipeline do catálogo.
- [x] Adicionar regras mecânicas individualizadas a 20 registros de *Arcana Unleashed*.
- [x] Ampliar o mapa inglês/PT-BR para 291 pares, preservando os IDs persistentes e a busca em inglês.
- [x] Atualizar *Enervation*, *Negative Energy Flood*, *Wither and Bloom* e *Power Word Pain* conforme os resumos de regras 2024 consultados.
- [x] Padronizar nomes do SRD nas duas edições, incluindo Celeridade, Contramagia, Convocar Relâmpagos, Portal, Âncora Planar, Transição Planar, Forma Etérea, Bolha Ácida, Rajada Prismática, Chuva de Meteoros, Névoa Mortal, Malogro e Muralha de Energia.
- [x] Manter as versões 2014/2024 separadas e preservar as fichas personalizadas.
- [ ] Revisar individualmente as regras restantes de *Arcana Unleashed* e *Forgotten Realms: Heroes of Faerûn* contra o texto integral das fontes.
- [ ] Integrar a branch e confirmar build Android, assinatura e pacote do projeto-fonte.
- [ ] Executar testes funcionais de pesquisa por PT-BR/inglês, expansão de ficha, deduplicação e campos estruturados.
- [ ] Continuar a limpeza dos 50 grupos/48 declarações excedentes sem fundir regras de edições diferentes.


## Rodada 18 — revisão individual de Tasha's Cauldron of Everything (9 de dezembro de 2026)

- [x] Identificar as 21 entradas TCE presentes no catálogo.
- [x] Acrescentar regras mecânicas individualizadas às 21 entradas, incluindo efeitos, alvos, salvaguardas, áreas, danos e progressões.
- [x] Completar os componentes materiais e seus valores mínimos quando aplicáveis.
- [x] Conferir os 21 nomes canônicos inglês/PT-BR e os 21 mapeamentos de classe.
- [x] Registrar a exceção do Bruxo do Patrono Abissal para Invocar Elemental (somente Água).
- [x] Adicionar assertions ao workflow Android para proteger os 21 overrides TCE.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Incorporar os nove blocos completos de estatísticas dos feitiços de invocação.
- [ ] Resolver a precedência da versão de Lâmina do Desastre de Tasha (2014) frente à reimpressão de FRHOF (2024).
- [ ] Prosseguir com Explorer's Guide to Wildemount, Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica e demais fontes suplementares.


## Rodada 19 — revisão individual de Explorer's Guide to Wildemount (9 de dezembro de 2026)

- [x] Identificar as 15 entradas EGW presentes no catálogo.
- [x] Completar as 15 regras mecânicas, incluindo áreas, salvaguardas, danos, condições, duração e gatilhos.
- [x] Corrigir componentes materiais e identificar os que são consumidos.
- [x] Conferir aliases PT-BR/inglês e mapeamentos de classe; refinar as opções de Cronurgia e Graviturgia.
- [x] Corrigir distinção entre testes que reduzem dano e testes que resistem a puxões.
- [x] Adicionar assertions de regressão no workflow Android.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Prosseguir com Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica, Acquisitions Incorporated, Spelljammer e demais fontes.


## Rodada 20 — revisão individual de Fizban's Treasury of Dragons (9 de dezembro de 2026)

- [x] Identificar e revisar as sete entradas FTD do catálogo.
- [x] Completar regras, efeitos, áreas, salvaguardas, componentes e progressões.
- [x] Conferir as classes pela tabela de magias do suplemento.
- [x] Incorporar o bloco de estatísticas do Espírito Dracônico ao registro da magia.
- [x] Proteger os sete overrides com assertions no workflow.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.
- [ ] Continuar a revisão individual dos demais suplementos.


## Rodada 21 — revisão individual de Acquisitions Incorporated (9 de dezembro de 2026)

- [x] Revisar individualmente as sete magias AI.
- [x] Conferir lista de classes tradicional do suplemento.
- [x] Completar a regra geral de componentes de realeza e taxas específicas.
- [x] Corrigir alvos, raios, salvaguardas, ataques, efeitos e progressões.
- [x] Adicionar assertions do workflow para os sete overrides.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 22 — revisão individual de Strixhaven: A Curriculum of Chaos (9 de dezembro de 2026)

- [x] Revisar individualmente as cinco magias SCC.
- [x] Conferir os mapeamentos de classes e componentes.
- [x] Completar salvaguardas, alcance, áreas, efeitos e progressões.
- [x] Adicionar assertions de regressão para os cinco registros.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 23 — revisão individual de The Book of Many Things (9 de dezembro de 2026)

- [x] Revisar individualmente as três magias BMT.
- [x] Conferir as listas de classes e os componentes materiais.
- [x] Completar Antagonizar e Leque de Cartas com salvaguardas, efeitos e progressões.
- [x] Incorporar o bloco completo do Espírito Ceifador ao registro de Espírito da Morte.
- [x] Adicionar assertions para os três overrides.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 24 — dez magias de suplementos menores (9 de dezembro de 2026)

- [x] Revisar Codificar Pensamentos (GGR) e preservar o requisito do antecedente Agente Dimir.
- [x] Revisar Bolha de Ar e Criar Leme de Navegação (AAG).
- [x] Revisar Criar Magen e Dedos Gélidos (IDRotF).
- [x] Revisar Bando de Familiares, Mensageiro Veloz de Galder e Torre de Galder (LLK).
- [x] Revisar Selo de Portal e Sentir Portais (Planescape).
- [x] Completar componentes, áreas, condições, salvaguardas e progressões.
- [x] Adicionar assertions para os dez overrides.
- [x] Incorporar os blocos completos de Demos, Galvan e Hypnos Magen à ficha de Criar Magen, em seção própria de estatísticas pesquisável; o aplicativo ainda não possui uma biblioteca de criaturas separada.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 25 — fechamento de Arcana Unleashed (9 de dezembro de 2026)

- [x] Acrescentar regras individualizadas às 13 entradas que ainda faltavam.
- [x] Completar os 33/33 registros do suplemento no helper de mecânicas.
- [x] Incluir o bloco de estatísticas do Familiar de Batalha.
- [x] Incluir o bloco de estatísticas do Espírito Vegetal.
- [x] Conferir a tabela de classes e os componentes de custo elevado/consumidos.
- [x] Adicionar assertions do workflow para os 13 overrides e pontos críticos.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 26 — fechamento de Forgotten Realms: Heroes of Faerûn e Eberron: Forge of the Artificer (9 de dezembro de 2026)

- [x] Revisar individualmente as 19 magias FRHOF.
- [x] Completar a magia Servo Homúnculo de Eberron e incluir seu bloco de estatísticas completo.
- [x] Conferir classes e nomes, inclusive a grafia Wardaway.
- [x] Registrar as variantes de Magia de Círculo de Canto Fúnebre, Maré da Ruína, Infusão Elemental de Songal e Tempestade de Fogo Mágico.
- [x] Resolver a precedência da versão 2024 de Lâmina do Desastre sobre a ficha de Tasha.
- [x] Adicionar assertions do workflow para os 20 registros e detalhes críticos.
- [ ] Validar compilação, assinatura e empacotamento Android após integração.


## Rodada 27 — fechamento do inventário de suplementos (9 de dezembro de 2026)

- [x] Contar os 230 registros suplementares únicos por fonte.
- [x] Confirmar 94 casos XGE individualizados no helper de dados verificados.
- [x] Confirmar 15 D&D Beyond Drops com fichas mecânicas no lote próprio.
- [x] Confirmar 121 overrides individualizados nos 14 outros grupos.
- [x] Proteger todas as 33 magias de Arcana Unleashed com assertions do CI.
- [x] Proteger as 19 magias FRHOF e Servo Homúnculo de Eberron com assertions do CI.
- [x] Adicionar execução do workflow em pull requests para permitir validação da branch.
- [x] Executar e validar compilação, assinatura e artefatos da auditoria suplementar na branch de conteúdo (workflows 48368367763 e 48370105097).
- [x] Integrar a PR #27 à branch-base de conteúdo após CI bem-sucedida.
- [x] Completar os blocos de estatísticas separados de Demos Magen, Galvan Magen e Hypnos Magen.
- [ ] Integrar a consolidação à main após a CI Android do head atual da PR #30.


## Rodada 28 — blocos de estatísticas das nove invocações de Tasha (9 de dezembro de 2026)

- [x] Adicionar o campo opcional `statBlock` ao modelo de magia, preservando a compatibilidade com dados personalizados já salvos.
- [x] Exibir os blocos em seção própria na ficha expandida e incluí-los na pesquisa da biblioteca.
- [x] Completar Espírito Aberrante, Espírito Bestial, Espírito Celestial, Espírito Construto, Espírito Elemental, Espírito Feérico, Espírito Ínfero, Espírito das Sombras e Espírito Morto-Vivo.
- [x] Incluir escalonamento de CA/PV/dano, atributos, sentidos, resistências, imunidades, traços, ações e variantes de cada invocação.
- [x] Adicionar assertions do workflow para os nove IDs, os nove títulos e a integração do novo campo.
- [x] Confirmar o build Android, assinatura e empacotamento do lote de Tasha (workflow 48366134373).
- [x] Integrar a PR #27 à branch-base de conteúdo.
- [ ] Fazer cotejo editorial final com o exemplar licenciado de Tasha's Cauldron of Everything.


## Rodada 29 — blocos de estatísticas de Criar Magen (9 de dezembro de 2026)

- [x] Integrar a ficha completa de Demos Magen à seção de estatísticas da magia Criar Magen.
- [x] Integrar a ficha completa de Galvan Magen, incluindo voo, imunidade elétrica, Toque Eletrizante e Descarga Estática.
- [x] Integrar a ficha completa de Hypnos Magen, incluindo telepatia, Chicote Psíquico e Sugestão.
- [x] Incluir CA, PV e fórmula de dados de vida, atributos, deslocamento, imunidades, sentidos, idiomas, Desafio/XP, bônus de proficiência, características e ações.
- [x] Aplicar os três blocos ao registro pelo pipeline do catálogo sem alterar IDs ou dados personalizados.
- [x] Adicionar assertions do workflow para os três títulos, ND/XP e ações especiais.
- [x] Confirmar compilação Kotlin, assinatura e empacotamento Android dos commits desta rodada (workflow 48368367763, sucesso).
- [ ] Cotejar a tradução e os detalhes finais com o exemplar licenciado de Icewind Dale: Rime of the Frostmaiden.


## Rodada 30 — consolidação de cinco duplicatas 5.5e (9 de dezembro de 2026)

- [x] Consolidar as declarações repetidas de Nuvem Incendiária, Nevasca, Conjurar Elemental, Telecinese e Muralha de Pedra.
- [x] Preservar as versões com dados mecânicos mais completos e remover as cópias parciais.
- [x] Completar a regra de Nuvem Incendiária: esfera de 6 m, 10d8 de fogo, testes recorrentes limitados a uma vez por turno, movimento e dispersão por vento forte.
- [x] Completar Telecinese com o uso de Ação Mágica, alvo Enorme ou menor, salvaguarda de Força, deslocamento, condição Contido e controle preciso de objetos.
- [x] Completar Muralha de Pedra com dimensões, regra de cerco, suporte em pedra, painéis danificáveis e permanência após Concentração integral.
- [x] Acrescentar o nome canônico inglês/PT-BR de Nuvem Incendiária.
- [x] Adicionar assertions para exigir exatamente uma declaração de cada uma das cinco IDs.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Prosseguir para outros grupos duplicados, preservando as diferenças entre as edições.
- [ ] Fazer cotejo literal final com os livros licenciados e erratas.


## Correção de preservação das magias personalizadas — 9 de dezembro de 2026

- [x] Separar a chave de deduplicação por origem (catálogo oficial ou magia personalizada), evitando que uma magia personalizada com nome igual a uma magia oficial desapareça da lista.
- [x] Ao salvar uma magia personalizada, expandir a própria entrada personalizada, e não a entrada oficial homônima.
- [x] Adicionar verificações estáticas no workflow Android para proteger a separação entre as duas origens.
- [ ] Aguardar uma execução Android com job real no head atual da PR #30 e confirmar APK/assinatura/artefatos.
- [ ] Testar no aplicativo a criação, pesquisa, expansão, edição e exclusão de uma magia personalizada que tenha o mesmo nome de uma magia oficial.


## Rodada 31 — segunda leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar as declarações repetidas de Desintegrar, Inverter a Gravidade, Dominar Monstro, Terremoto e Tentáculos Negros.
- [x] Comparar os campos estruturados de dano, salvaguarda, área, regras e progressão antes de remover as cópias.
- [x] Manter uma única declaração por ID sem alterar a mecânica compartilhada entre as duas cópias.
- [x] Ampliar as assertions para exigir uma declaração canônica e ausência da declaração secundária para cada ID.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Continuar a revisão de outras duplicatas 5.5e e 5e/2014 sem misturar edições.


## Rodada 32 — terceira leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais.
- [x] Preservar as regras completas das declarações mais detalhadas.
- [x] Reunir o retorno do alvo de Banimento nativo do plano, a percepção possível do sensor de Clarividência e o limite de conhecimento da entidade em Comunhão.
- [x] Adicionar assertions para uma única declaração por ID e para os detalhes mecânicos preservados.
- [ ] Validar o novo commit em CI Android, assinatura e empacotamento.
- [ ] Continuar a auditoria das duplicatas restantes, principalmente na biblioteca 2014.


## Rodada 33 — quarta leva de deduplicação 5.5e (9 de dezembro de 2026)

- [x] Consolidar Explosão Solar, Ressurreição Verdadeira, Animar Objetos, Animar Mortos e Encontrar Montaria.
- [x] Preservar o bloco detalhado de Objeto Animado em Animar Objetos e a manutenção de controle/progressão em Animar Mortos.
- [x] Combinar componente, salvaguarda e efeito de cegueira de Explosão Solar.
- [x] Combinar água benta, diamantes consumidos, recriação do corpo, restauração de membros e reversão de morto-vivo em Ressurreição Verdadeira.
- [x] Incorporar a progressão por nível do espaço de Encontrar Montaria à ficha detalhada.
- [x] Adicionar assertions para uma declaração por ID e para os campos mecânicos combinados.
- [ ] Validar o commit atual por CI Android, assinatura e empacotamento.
- [ ] Prosseguir a limpeza de duplicatas restantes na biblioteca 2014.


## Rodada 34 — primeira leva de deduplicação D&D 5e 2014 (9 de dezembro de 2026)

- [x] Consolidar Banimento, Piscar, Clarividência, Comunhão e Conjurar Animais na biblioteca 2014.
- [x] Atualizar Banimento com retorno ao espaço original/mais próximo, banimento extraplanar permanente após a duração integral e progressão por nível do espaço.
- [x] Atualizar Piscar com limites de percepção e interação no Plano Etéreo e escolha/fallback do espaço de retorno.
- [x] Corrigir alcance, foco e sensor de Clarividência.
- [x] Completar perguntas, respostas, conhecimento divino e chance cumulativa de silêncio em Comunhão.
- [x] Completar opções por ND, comportamento, iniciativa, duração e progressão de Conjurar Animais.
- [x] Adicionar assertions de uma declaração por ID e dos campos críticos.
- [ ] Validar CI Android do commit atual, assinatura e empacotamento.
- [ ] Continuar a revisão dos grupos duplicados restantes da edição 2014.


## Rodada 35 — segunda leva de deduplicação e correção D&D 5e 2014 (9 de dezembro de 2026)

- [x] Consolidar Desintegrar, Nuvem Incendiária, Terremoto, Compulsão e Conjurar Elemental.
- [x] Corrigir Desintegrar para não causar dano em sucesso na salvaguarda e completar efeitos sobre criaturas, objetos, criações de força e itens mágicos.
- [x] Corrigir Nuvem Incendiária para salvaguarda de Destreza, gatilhos e movimento corretos.
- [x] Corrigir Terremoto para Evocação e detalhar testes de Concentração, testes de Destreza, fissuras, estruturas e soterramento.
- [x] Completar Compulsão com imunidade a Enfeitiçado, direção horizontal, movimento máximo, teste recorrente e perigo mortal.
- [x] Completar componentes elementais, aparição, comportamento, perda de controle e progressão de Conjurar Elemental.
- [x] Adicionar assertions de uma declaração por ID e de detalhes críticos.
- [ ] Validar CI Android, assinatura e empacotamento do commit atual.


## Rodada 36 — conclusão da deduplicação local da biblioteca 2014 (9 de dezembro de 2026)

- [x] Consolidar as 12 declarações secundárias restantes: Animar Objetos, Imobilizar Monstro, Telecinese, Muralha de Pedra, Globo de Invulnerabilidade, Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro, Parar o Tempo, Tentáculos Negros e Criar Comida e Água.
- [x] Manter uma única chamada canônica por ID, preservando a edição e a ficha mais completa.
- [x] Corrigir Telecinese para teste de habilidade contestado, movimento, agarrão telecinético e manipulação de objetos.
- [x] Corrigir Muralha de Pedra com empurrão, teste de escape do cerco, fusão/suporte em pedra e painéis danificáveis.
- [x] Corrigir Globo de Invulnerabilidade para duração de 1 minuto sem Concentração e detalhar bloqueio por círculo.
- [x] Completar Raio Solar, Tempestade de Fogo, Inverter a Gravidade, Dominar Monstro e Parar o Tempo.
- [x] Corrigir Tentáculos Negros para a condição Impedido e gatilhos de salvaguarda.
- [x] Corrigir Animar Objetos com os perfis por tamanho, sem progressão inexistente por espaços superiores, e transferir o dano excedente ao objeto.
- [x] Atualizar o componente de Imobilizar Monstro.
- [x] Acrescentar auditoria global no workflow Android: falha se houver qualquer ID de catálogo declarado mais de uma vez.
- [x] Proteger os 17 IDs 2014 auditados e as correções mecânicas por assertions.
- [ ] Concluir CI Android, verificação de assinatura e empacotamento do APK/projeto-fonte.
- [ ] Fazer teste funcional no aplicativo e cotejo editorial literal com as fontes licenciadas/erratas.


## Rodada 37 — varredura global de duplicatas e consolidação final da branch (9 de dezembro de 2026)

- [x] Executar a mesma auditoria estática do workflow sobre todos os construtores de catálogo `s(...)` e `sp(...)`.
- [x] Confirmar 872 declarações e 872 IDs únicos na fonte atual.
- [x] Confirmar zero IDs declarados mais de uma vez entre as bibliotecas 2014, 2024 e os 230 registros suplementares.
- [x] Consolidar as 12 fichas 2014 finais registradas na Rodada 36 e as 20 fichas 5.5e tratadas nas rodadas 30–33.
- [x] Corrigir o argumento Kotlin de progressão de Banimento para corresponder à assinatura `higher` do helper.
- [ ] Obter uma execução CI Android com job real sobre o head atual da PR #30, incluindo APK assinado e artefatos.
- [ ] Testar a criação, pesquisa, expansão, edição e exclusão de magias personalizadas no aplicativo.
- [ ] Fazer cotejo literal final com exemplares licenciados e erratas.


## Rodada 38 — consolidação do estado de integração (9 de dezembro de 2026)

- [x] Encerrar a PR #29 como supersedida.
- [x] Manter a PR #30 como proposta única de integração para `main`.
- [x] Confirmar a auditoria global de 872 declarações e 872 IDs únicos.
- [x] Corrigir o argumento Kotlin de progressão de Banimento para `higher`.
- [ ] Obter CI Android com job real sobre o head atual da PR #30, incluindo compilação, assinatura e empacotamento.
- [ ] Testar o fluxo no aplicativo/dispositivo e concluir cotejo editorial literal com as fontes licenciadas.


## Rodada 18 — metadados e busca de Dunamancia (9 de dezembro de 2026)

- [x] Corrigir o rótulo da subclasse de **Estrela Negra** para “Graviturgista”.
- [x] Adicionar o nome original em inglês como alias pesquisável às 15 magias de *Explorer's Guide to Wildemount*.
- [x] Acrescentar verificações no workflow para o alias, classe, área, dano e efeito de silêncio de Estrela Negra.
- [ ] Confirmar o resultado do workflow Android após o commit desta rodada.
- [ ] Continuar a revisão editorial das demais fontes, conferindo separadamente os campos estruturados que realmente se aplicam a cada magia.


## Rodada 19 — recuperação do workflow Android (9 de dezembro de 2026)

- [x] Identificar por que a execução anterior terminou sem criar jobs.
- [x] Remover os blocos duplicados e os fragmentos soltos após o fluxo completo.
- [x] Manter uma única sequência de assinatura, compilação, verificação do APK e empacotamento.
- [x] Preservar as verificações de Estrela Negra e das bibliotecas de magias.
- [ ] Confirmar um workflow Android verde no commit corrigido.


## Rodada 20 — corrigir as expressões da auditoria estática Python (9 de dezembro de 2026)

- [x] Reparar a expressão interrompida de Animar Objetos.
- [x] Restaurar a busca de Globo de Invulnerabilidade.
- [x] Atualizar a assertion de Globo para exigir duração de 1 minuto sem Concentração (correspondente ao registro da magia).
- [x] Manter as demais verificações e o fluxo único de build.
- [ ] Confirmar a aprovação da auditoria estática e das etapas Android.


## Rodada 21 — alinhar a assertion de Globo de Invulnerabilidade ao registro (9 de dezembro de 2026)

- [x] Corrigir a verificação para exigir duração de 1 minuto sem Concentração.
- [x] Manter intacto o registro mecânico da magia.
- [ ] Reexecutar a auditoria e continuar com build/assinatura caso a etapa estática passe.


## Rodada 22 — aliases pesquisáveis de Xanathar's Guide to Everything (9 de dezembro de 2026)

- [x] Associar os títulos originais em inglês às 94 magias XGE do catálogo.
- [x] Preservar os nomes em português já publicados na interface.
- [x] Confirmar que a pesquisa usa o campo `englishName` e que o nome original também aparece na ficha.
- [x] Acrescentar uma assertion para exigir os 94 aliases XGE e impedir lacunas ou repetições no mapa canônico.
- [ ] Reexecutar CI Android após a atualização do catálogo.


## Verificação da rodada 22 — correção do teste de aliases

- [x] Corrigir o recuo do bloco Python que verifica os 94 aliases XGE.
- [x] Confirmar 94 aliases no código e três blocos Python fechados corretamente.
- [ ] Revalidar a CI com o workflow corrigido.


## Rodada 23 — completar a 95ª magia de Xanathar's Guide to Everything (9 de dezembro de 2026)

- [x] Identificar Sopro de Dragão (*Dragon's Breath*) como a entrada XGE que faltava: o catálogo tinha 94 registros suplementares próprios e somente a variante 2024 do feitiço.
- [x] Adicionar a ficha 2014 de Sopro de Dragão com sua fonte XGE, classe, componentes, ação, alcance, duração, área, dano, salvaguarda e progressão.
- [x] Manter separada a versão 2024 e corrigir seu uso de Ação Mágica.
- [x] Adicionar alias inglês próprio às duas entradas e assertions para proteger ambas.
- [ ] Confirmar a nova auditoria e a compilação Android na CI.


## Ajuste da verificação de Sopro de Dragão — CI

- [x] Alterar a assertion para buscar o ID, nome, círculo e escola na linha em que são declarados, sem presumir que tempo e alcance estejam nessa mesma linha.
- [x] Manter verificações separadas para alias inglês, ação da versão 2014 e Ação Mágica da versão 2024.
- [ ] Confirmar CI verde após o ajuste.


## Rodada 24 — completar aliases originais dos demais suplementos (10 de dezembro de 2026)

- [x] Identificar as 54 magias suplementares que ainda não tinham título original em inglês no mapa canônico.
- [x] Adicionar aliases para Tasha's Cauldron of Everything, Fizban's Treasury of Dragons, Guildmasters' Guide to Ravnica, Acquisitions Incorporated, Astral Adventurer's Guide, The Book of Many Things, Strixhaven, Icewind Dale, Lost Laboratory of Kwalish, Planescape e Eberron: Forge of the Artificer.
- [x] Preservar todos os títulos em português da interface.
- [x] Ampliar a assertion Python para exigir correspondência exata dos IDs dessas 54 entradas.
- [ ] Confirmar CI Android, assinatura e artefatos no commit mais recente.


## Rodada 25 — auditoria integral de aliases e progressões (10 de dezembro de 2026)

- [x] Comparar os 230 IDs suplementares com os 230 aliases PT-BR/inglês do mapa canônico.
- [x] Confirmar cobertura de 230/230, sem IDs repetidos ou aliases ausentes.
- [x] Comparar os 92 placeholders de progressão com as 92 regras individualizadas de espaços superiores.
- [x] Confirmar igualdade exata entre os conjuntos de IDs, sem regra órfã nem placeholder sem regra.
- [x] Incorporar ambas as verificações à CI Android.
- [ ] Validar o novo commit com compilação, assinatura e artefatos.


## Rodada 26 — bloco de estatísticas de Servo Homúnculo (10 de dezembro de 2026)

- [x] Completar tempo de conjuração, alcance, componente material consumido, duração, descrição e regra de substituição do homúnculo anterior.
- [x] Adicionar o bloco de estatísticas escalável por nível do espaço: CA, PV, Dados de Vida, deslocamento, seis atributos, imunidades, sentidos, idiomas e proficiência.
- [x] Incluir Evasão, Vínculo Mágico, Golpe de Força e a reação Canalizar Magia.
- [x] Separar esta versão de 2025 do antigo Homúnculo Servo da infusão de Artífice de 2014.
- [x] Conectar o bloco à ficha expandida da magia e adicionar assertions no workflow.
- [ ] Validar CI Android, assinatura e empacotamento do commit.


## Rodada 27 — bloco de estatísticas de Invocar Espírito Dracônico (10 de dezembro de 2026)

- [x] Completar componentes materiais e descrição de invocação de *Summon Draconic Spirit*.
- [x] Adicionar bloco de estatísticas escalável por nível do espaço: CA, PV, Dados de Vida, deslocamentos, atributos, resistências, imunidades, sentidos e idiomas.
- [x] Incluir as três famílias (cromática, de gema e metálica), Resistências Compartilhadas, Multiataque, Rasgar e Arma de Sopro.
- [x] Conectar o bloco à ficha expandida da magia e adicionar assertions no workflow.
- [ ] Validar CI Android, assinatura e empacotamento do commit.


## Correção da CI para as fichas TCE — 10 de dezembro de 2026

- [x] Isolar a contagem dos campos Desafio e Bônus de Proficiência dentro de `withTashaSummonStatBlocks()`.
- [x] Evitar que o bloco adicional de Espírito Dracônico seja contado como uma décima invocação de Tasha.
- [x] Manter a exigência de exatamente nove blocos TCE.
- [ ] Confirmar auditoria, compilação Android, assinatura e empacotamento no head atualizado.

## Rodada 39 — revisão de lacunas do catálogo e metadados de Ritual (9 de dezembro de 2026)

- [x] Recontar todas as formas estáticas de cadastro: `s(...)`, `sp(...)`, `spell(...)` e `LibrarySpell(...)`.
- [x] Corrigir a auditoria da CI para incluir todos os quatro construtores, não apenas `s(...)` e `sp(...)`.
- [x] Confirmar 953 declarações estáticas e 953 IDs únicos na varredura completa atual.
- [x] Comparar os 230 suplementos: todos possuem mecânica detalhada no registro ou em um complemento aplicado no pipeline do catálogo.
- [x] Confirmar que as 94 entradas XGE possuem regras mecânicas individuais e mapeamento de classe completo.
- [x] Corrigir Borrifo Ácido 2014: remover a falsa área em esfera e especificar a seleção de uma ou duas criaturas.
- [x] Criar o campo estruturado `ritual`, preservar o dado na deduplicação, exibi-lo na ficha e permitir marcá-lo em magias personalizadas.
- [x] Incluir busca por tempo de conjuração, alcance, componentes, duração, fonte e Ritual.
- [ ] Confirmar CI Android, compilação, assinatura e empacotamento no commit atual.


## Rodada 28 — completar componentes materiais das magias XGE (10 de dezembro de 2026)

- [x] Criar tabela de 31 componentes específicos de XGE, substituindo os valores genéricos `V, S, M`.
- [x] Registrar materiais de preço mínimo e componentes consumidos quando previsto.
- [x] Aplicar os componentes durante a normalização do catálogo.
- [x] Adicionar assertion para exigir os 31 IDs específicos e impedir o retorno de `V, S, M` sem descrição.
- [ ] Confirmar auditoria, compilação Android, assinatura e empacotamento após o commit.


## Rodada 29 — componentes de Tasha, Wildemount e outros suplementos (10 de dezembro de 2026)

- [x] Acrescentar 30 componentes específicos para TCE, EGW, FTD, AI, AAG, SCC, IDRotF e Planescape.
- [x] Detalhar componentes das nove magias de invocação de Tasha e das outras magias TCE da lista.
- [x] Corrigir requisitos de Dunamancia, incluindo pérola consumida de Favor da Fortuna, pó de ouro consumido de Objeto Imóvel, estrela de ferro de Vazio Voraz, cordão de platina consumido de Vínculo Essencial e ampulheta consumida de Devastação Temporal.
- [x] Completar componentes de Criar Magen, Selo de Portal, Sentir Portais, Conhecimento Emprestado, Criar Leme de Navegação e magias de Fizban.
- [x] Aumentar a assertion da CI para 61 componentes específicos, sem valores genéricos.
- [ ] Confirmar a nova auditoria e o build Android.


## Rodada 30 — componentes de BMT, Strixhaven e Lost Laboratory (10 de dezembro de 2026)

- [x] Corrigir os componentes de Antagonizar, Espírito da Morte e Leque de Cartas.
- [x] Corrigir o componente de Murchar e Florescer para uma videira murcha torcida em laço.
- [x] Corrigir o componente de Torre de Galder para fragmento de material de construção.
- [x] Ampliar a assertion da CI para 66 componentes suplementares específicos.
- [ ] Confirmar auditoria e build Android.

## Rodada 40 — harmonização de variantes 5.5e e aliases por ID alternativo (9 de dezembro de 2026)
- [x] Corrigir **Bolha Ácida (2024)** para atingir todas as criaturas na esfera de 1,5 m, cada uma com salvaguarda de Destreza; preservar separadamente a regra 2014 de escolher uma ou duas criaturas em **Borrifo Ácido**.
- [x] Corrigir as classes da ficha redundante de **Fogo das Fadas** para Bardo e Druida.
- [x] Corrigir a lista de classes da ficha redundante de **Luz do Dia** para Clérigo, Druida, Paladino, Patrulheiro e Feiticeiro e completar sua descrição.
- [x] Manter os IDs alternativos em vez de apagá-los, mas garantir aliases ingleses/PT-BR para que a busca continue funcionando em qualquer registro escolhido pela deduplicação.
- [x] Cobrir com aliases os IDs alternativos de Detectar Magia, Boca Encantada, Relâmpago, Perdição, Visão no Escuro, Círculo da Morte, Dedo da Morte, Palavras de Poder, Parar o Tempo, Sinal de Esperança, Comunhão com a Natureza, Bordão Místico e Sexto Sentido.
- [x] Ampliar a verificação estática da CI para exigir os aliases alternativos e proibir chaves duplicadas no mapa canônico.
- [x] Reexecutar a auditoria completa do catálogo: 953 declarações e 953 IDs únicos; 230 aliases suplementares, 94 regras/classes XGE, 66 componentes específicos e 92 regras de progressão.
- [ ] Obter CI Android verde no head mais recente, incluindo compilação, assinatura e empacotamento.
- [ ] Testar pesquisa, fichas expandidas, rituais e magias personalizadas em dispositivo/emulador.


## Correção da assertion do mapa canônico — 10 de dezembro de 2026

- [x] Ajustar a busca do mapa `canonicalPtBrSpellNames` para aceitar a declaração com tipagem explícita.
- [x] Preservar a verificação de IDs duplicados e aliases.
- [ ] Confirmar CI estática, build Android e assinatura no novo head.


## Correção da assertion do mapa canônico — 10 de dezembro de 2026

- [x] Ajustar a busca do mapa `canonicalPtBrSpellNames` para aceitar a declaração com tipagem explícita.
- [x] Preservar a verificação de IDs duplicados e aliases.
- [ ] Confirmar CI estática, build Android e assinatura no novo head.


## Correção da validação de componentes — 10 de dezembro de 2026

- [x] Ampliar o padrão do teste para IDs `supp-*`, não somente `supp-xge-*`.
- [x] Exigir 66 pares e 66 IDs únicos na tabela de componentes.
- [x] Manter a proibição de valores materiais genéricos sem especificação.
- [ ] Confirmar CI estática e build Android no head atualizado.


## Rodada 31 — completar componentes de Arcana Unleashed e Heroes of Faerûn (10 de dezembro de 2026)

- [x] Acrescentar os 14 componentes materiais específicos das magias de *Arcana Unleashed* que estavam genéricos.
- [x] Acrescentar os 10 componentes materiais de *Forgotten Realms: Heroes of Faerûn*.
- [x] Registrar preço mínimo e consumo em componentes caros, incluindo Hindsight, Invulnerability, Iron Body, Death Armor e Deryan's Helpful Homunculi.
- [x] Registrar a exigência adicional das três pérolas negras consumidas quando Doomtide é conjurada como Magia de Círculo.
- [x] Ampliar a CI para exigir 90 pares e 90 IDs distintos.
- [ ] Confirmar a nova auditoria e o build Android.


## Correção final dos componentes — AU Wither and Bloom e Servo Homúnculo (10 de dezembro de 2026)

- [x] Incluir o material específico da variante Arcana Unleashed de Murchar e Florescer.
- [x] Verificar que Servo Homúnculo usa gema ou cristal de pelo menos 100 PO, consumido.
- [x] Atualizar a assertion geral para 91 componentes e criar verificações dedicadas para essas duas fichas.
- [ ] Confirmar CI estática e build Android após a atualização.

## Rodada 41 — preservar reedições com mudanças mecânicas em Arcana Unleashed (10 de dezembro de 2026)

- [x] Identificar cinco pares de magias que foram reeditadas em Arcana Unleashed com alterações reais de regra: Drenar Vitalidade, Dragão Ilusório, Inundação de Energia Negativa, Palavra de Poder: Dor e Murchar e Florescer.
- [x] Manter os 10 IDs das cinco duplas separados na chave de deduplicação, impedindo que a ficha de uma fonte esconda a versão de outra.
- [x] Exibir a fonte dessas cinco duplas já na ficha recolhida, para distinguir as duas versões pelo nome e pela origem.
- [x] Completar Dragão Ilusório AU com o efeito de soltar objetos ao ficar Amedrontado, sopro de 6d6, cone de 18 m, salvaguardas e reconhecimento da ilusão.
- [x] Consolidar Sesta Mágica, pois a progressão de alvos já existe em XGE e AU; incluir Artífice no mapeamento XGE, preservar a fonte combinada e completar o componente material (uma pitada de areia) nas duas entradas. Preservar a progressão atualizada de Drenar Vitalidade AU.
- [x] Manter Invulnerabilidade unificada, pois a versão AU não altera a mecânica da versão XGE.
- [x] Manter Lâmina do Desastre com preferência explícita pela ficha 2024 de Forgotten Realms: Heroes of Faerûn no catálogo 5.5e.
- [x] Incluir assertions da CI para as cinco duplas de variantes, a consolidação de Sesta Mágica e os detalhes do Dragão Ilusório AU.
- [x] Revalidar a estrutura completa: 953 declarações/953 IDs únicos; 496 aliases sem repetição; 230/230 suplementos com alias; 94/94 XGE com regras e classes individuais; 93 componentes materiais; 92 progressões; nenhum campo obrigatório vazio.
- [ ] Concluir CI Android no head mais recente, incluindo compilação, assinatura e empacotamento.


## Rodada editorial — Devastação Temporal (10 de dezembro de 2026)

- [x] Conferir a condição de reversão do envelhecimento na regra de *Time Ravage*.
- [x] Incluir as duas opções oficiais: *Desejo* ou *Restauração Maior* conjurada com espaço de 9º círculo.
- [x] Adicionar assertion específica na CI para preservar a regra completa.
- [ ] Confirmar auditoria estática, compilação Android, assinatura e empacotamento no head atualizado.


## Rodada editorial — Comando 2014 (10 de dezembro de 2026)

- [x] Completar as imunidades e restrições do alvo: morto-vivo, idioma compreendido e ordem diretamente nociva.
- [x] Explicar que a magia termina quando o alvo não consegue cumprir a ordem.
- [x] Detalhar o comando Parar para criaturas voadoras e padronizar Grovel como Prostrar-se.
- [x] Incluir a exigência de distância máxima de 9 m entre alvos afetados por espaços superiores.
- [x] Preservar integralmente o registro independente de Comando 2024.
- [ ] Confirmar a auditoria estática e a compilação Android no head atualizado.


## Rodada editorial — Estrela Negra (10 de dezembro de 2026)

- [x] Conferir o efeito completo de Dark Star em *Explorer's Guide to Wildemount*.
- [x] Especificar que a desintegração também afeta tudo que a criatura veste e carrega, exceto itens mágicos.
- [x] Acrescentar assertion de CI para a regra de desintegração.
- [ ] Confirmar auditoria estática, compilação Android, assinatura e empacotamento no novo head.


## Rodada editorial — Círculo da Morte 2014/2024 (10 de dezembro de 2026)

- [x] Conferir o texto oficial de 2014 e 2024.
- [x] Corrigir as três descrições que restringiam incorretamente o efeito a criaturas vivas.
- [x] Preservar 8d6/+2d6 na versão 2014 e 8d8/+2d8 na versão 2024.
- [x] Preservar alcance, componentes, duração e salvaguarda já registrados.
- [x] Adicionar verificação de CI contra o retorno da descrição antiga.
- [ ] Confirmar auditoria estática, compilação Android, assinatura e empacotamento no novo head.


## Rodada editorial — Criar Mortos-Vivos 2014 (10 de dezembro de 2026)

- [x] Conferir a ficha com o texto oficial de 2014.
- [x] Corrigir os componentes materiais e o custo por cadáver.
- [x] Completar a restrição noturna, tipos/tamanhos dos alvos e quantidade inicial.
- [x] Explicar comando por ação bônus, alcance de 36 m e duração de 24 horas.
- [x] Explicar a renovação do controle sem criar novos mortos-vivos.
- [x] Detalhar a progressão para espaços de 7º, 8º e 9º círculos.
- [x] Preservar a ficha 2024 sem alterações.
- [ ] Confirmar auditoria estática, compilação Android, assinatura e empacotamento no novo head.


- [x] Corrigir assertion da CI que procurava o início errado da frase de progressão de 9º círculo.
- [x] Especificar que ambos os recipientes dos componentes materiais são potes de argila.


## Rodada editorial — Catapulta (10 de dezembro de 2026)

- [x] Corrigir a fonte bibliográfica de XGE para Elemental Evil Player's Companion.
- [x] Completar o peso permitido e a restrição a objetos não vestidos/carregados.
- [x] Registrar trajetória de até 27 m e interação com superfícies sólidas.
- [x] Registrar teste de Destreza e dano de 3d8 ao objeto e ao que ele atingir.
- [x] Corrigir a progressão: +2,5 kg no peso máximo e +1d8 por círculo acima do 1º.
- [x] Corrigir a assertion de componentes de Criar Mortos-Vivos para refletir os dois potes de argila.
- [x] Adicionar assertions de CI para fonte, classes, dano e progressão de Catapulta.
- [ ] Confirmar auditoria estática e compilação Android no novo head.


- [x] Refinar conversões imperiais de Catapulta para valores métricos precisos (0,45–2,27 kg; +2,27 kg por espaço).


- [x] Ligar a progressão de Catapulta ao campo `higherLevels` do helper verificado.
- [x] Incluir Artífice no mapeamento de classes de Catapulta.
- [x] Corrigir o override para manter fonte, dano e mecânica consistentes com o registro.


- [x] Alinhar assertions de Catapulta aos campos reais de dano e progressão do catálogo.


A assertion preexistente da classe Artífice foi atualizada para aceitar Catapulta além de Sesta Mágica, refletindo a ampliação correta do mapa de classes. Nenhuma regra de magia foi alterada nesta correção de teste.


## Rodada editorial — Sesta Mágica (10 de dezembro de 2026)

- [x] Conferir a progressão oficial: +1 criatura voluntária por espaço acima do 3º.
- [x] Ligar o marcador ao campo `higherLevels` para exibição no cartão da magia.
- [x] Preservar a mecânica detalhada fornecida pelo helper verificado.
- [x] Adicionar assertion de CI para a progressão individualizada.


Correção de compilação: os registros XGE usam a assinatura local `s(..., area, damage, save, rules, up)`, com cinco argumentos opcionais após a fonte. Catapulta e Sesta Mágica foram ajustadas a essa assinatura; a progressão fica no argumento `up`, e a mecânica detalhada de Catapulta continua sendo fornecida pelo override verificado.


Ajuste final do marcador de progressão: os registros usam o texto literal do marcador no argumento `up`, conforme o contrato do auditor estático. Como o texto é idêntico à constante de runtime, o helper continua substituindo-o pela regra verificada; isso preserva a assinatura de cinco argumentos opcionais e evita erro de compilação.


## Auditoria dedicada — World of Warcraft (10 de dezembro de 2026)

- [x] Conferir a cobertura das 69 magias anunciadas para *D&D: World of Warcraft Gameplay Expansion*.
- [x] Adicionar 69 registros exclusivos à biblioteca 5.5e com IDs supp-wow-*.
- [x] Manter nomes originais em inglês para pesquisa e nomes localizados distintos de magias já existentes.
- [x] Separar a versão WoW de *Mass Polymorph* da ficha XGE de *Metamorfose em Massa*.
- [x] Validar 69 IDs distintos, sem repetição, dentro de 1.022 declarações de catálogo.
- [ ] Confirmar CI, compilação Android, assinatura e empacotamento no head atualizado.


## Rodada editorial 1 — regras 2024 (11 de dezembro de 2026)

- [x] Comparar Hex e Destruição Divina com as descrições oficiais de D&D 2024.
- [x] Corrigir Hex: escola, material específico e progressão de duração para espaços de 2º a 5º+.
- [x] Corrigir Destruição Divina: remover a sobrescrita como Favor Divino e restaurar gatilho, escola, componentes, duração instantânea e dano.
- [x] Preservar Favor Divino em registro independente.
- [x] Adicionar assertions de CI específicas para essas regras.
- [x] Confirmar CI Android completa no novo head pela execução #1113 (build, assinatura, verificação e pacote-fonte).
- [ ] Continuar a revisão individual de regras por lotes, cobrindo separadamente 2014, 2024 e suplementos.

- [x] Completar o efeito de Sussurros Dissonantes 2024: reação apenas se disponível e movimento tão distante quanto possível pelo caminho mais seguro.
- [x] Completar Orbe Cromático 2024: trava de ricochete em espaço de 2º círculo ou superior e máximo de saltos igual ao nível do espaço.


## Rodada editorial — magias de 7º círculo, lote 2 (11 de dezembro de 2026)

- [x] Corrigir Espada Arcana 2024: alcance, Concentração até 1 minuto, dano, ataque inicial e movimento em turnos posteriores.
- [x] Completar Bola de Fogo Retardada 2024: toque, arremesso, colisão, incêndio e progressão em espaços superiores.
- [x] Completar Gaiola de Força 2024: dimensões, alvos parcialmente contidos, fuga mágica, Plano Etéreo e Dissipar Magia.
- [x] Completar Mansão Magnífica 2024: porta, planta, alimentos, servos e encerramento.
- [x] Completar Projetar Imagem 2024: localização, controle, movimento e detecção da ilusão.
- [x] Completar Símbolo 2024: glifo, gatilhos, detecção, exposição e seis efeitos.
- [x] Completar Simulacro 2024: gelo/neve, criação, comportamento e reparo.
- [x] Preservar as variantes e IDs 2014 sem alterações.
- [x] Adicionar assertions de CI para as regras críticas deste lote.
- [x] Confirmar CI Android completa, assinatura e empacotamento no novo head pela execução #1113.
- [ ] Testar visualização das fichas em dispositivo/emulador.


## Rodada editorial — magias de 7º círculo, lote 3 (11 de dezembro de 2026)

- [x] Completar a tabela de resultados de Teleporte 2024, incluindo familiaridade, contratempo, área similar, desvio e chegada no alvo.
- [x] Manter o texto conciso e alinhado à referência da Wiki.
- [x] Adicionar assertions de CI para a tabela e os efeitos principais.
- [x] Confirmar a CI completa deste commit pela execução #1113.


## Rodada editorial — magias suplementares de 7º círculo, lote 4

- [x] Completar Coroa Estelar (XGE).
- [x] Completar Palavra de Poder: Dor (XGE).
- [x] Completar Templo dos Deuses (XGE).
- [x] Completar Redemoinho (XGE).
- [x] Preservar a identificação da fonte suplementar e suas regras próprias.
- [x] Adicionar assertions de CI para os principais valores e efeitos.
- [x] Confirmar CI Android completa no head atualizado pela execução #1113.


## Rodada editorial — magias de 7º círculo, lote 5 (11 de dezembro de 2026)

- [x] Completar Ressurreição 2024: retorno, penalidade progressiva e custo após 365 dias.
- [x] Completar Refugiar/Sequester 2024: invisibilidade, proteção mágica, suspensão e condição de término.
- [x] Completar Eterealidade 2024: movimento, interação planar, retorno e dano por espaço ocupado.
- [x] Completar Transição Planar 2024: grupo voluntário, destino e círculo planar.
- [x] Completar Rajada Prismática 2024: oito raios, dano, condições e teleporte.
- [x] Completar Dedo da Morte 2024: salvaguarda, dano e criação de Zumbi.
- [x] Completar Tempestade de Fogo 2024: dez cubos contíguos, dano e incêndio.
- [x] Completar Inverter a Gravidade 2024: dimensões, salvaguarda, colisões e queda.
- [x] Adicionar assertions específicas de CI para as oito fichas.
- [x] Confirmar CI Android completa, compilação, assinatura e empacotamento no head atualizado pela execução #1113.
- [ ] Testar as fichas expandidas no aplicativo em dispositivo/emulador.


## Rodada editorial — magias de 7º círculo, lote 6 (11 de dezembro de 2026)

- [x] Adicionar Palavra de Poder: Fortalecer (*Power Word Fortify*) ao catálogo 5.5e, com origem PHB 2024 e ID exclusivo.
- [x] Registrar 120 PV temporários distribuídos entre até seis alvos.
- [x] Corrigir Palavra Sagrada: tabela limitada a alvos com 50 PV ou menos.
- [x] Preservar o banimento planar de Palavra Sagrada independentemente dos PV atuais.
- [x] Conferir Conjurar Celestial, Regeneração e Miragem Arcana contra as descrições de 2024; nenhuma alteração mecânica necessária.
- [x] Adicionar assertions de CI para os campos críticos do lote.
- [ ] Confirmar CI Android completa, compilação, assinatura e empacotamento no head atualizado.
- [ ] Testar busca e exibição de Palavra de Poder: Fortalecer no aplicativo.


## Revisão mecânica — magias de 8º círculo 2024, lote 1

- [x] Completar Formas Animais: formas posteriores, estatísticas preservadas, equipamento, PV temporários e término.
- [x] Completar Campo Antimagia: supressão, bloqueios, exceções e interações.
- [x] Corrigir Antipatia/Simpatia: alvo, componente, alcance, movimento e salvaguardas.
- [x] Completar Clone: amostra de carne, recipiente, idade, transferência da alma e corpo original.
- [x] Corrigir Controlar o Clima: mudanças oficiais, tempo de transição e retorno climático.
- [x] Completar Limpar a Mente: imunidades, proteção de alinhamento, informação, observação e controle.
- [x] Adicionar assertions de CI para os seis registros.
- [x] Preservar os registros 2014 sem alteração.
- [x] Validar CI Android completa no novo head pela execução #1155 (auditoria, build, assinatura e pacote-fonte).
- [x] Prosseguir para o próximo lote de magias 8º círculo 2024: lote 4 concluído; a revisão individual do círculo está registrada abaixo.


- [x] Corrigir as duas assertions de texto que falharam por capitalização (Clone e Controlar o Clima).
- [x] Reexecutar CI Android completa para o lote 1 de 8º círculo 2024: sucesso na #1155.


- [x] Ajustar a assertion de Limpar a Mente à capitalização exata da ficha.
- [x] Reexecutar CI Android do lote 1 de 8º círculo 2024 após a última correção de teste: sucesso na #1155.


- [x] Confirmar CI #1155 com auditoria estática, build do APK, verificação da assinatura e empacotamento dos artefatos.
- [x] Auditar individualmente as 18 magias do PHB 2024 de 8º círculo; incluir as seis entradas suplementares já catalogadas na rechecagem.
- [ ] Testar busca e exibição das seis fichas no aplicativo.


## Auditoria mecânica — 8º círculo 2024, lote 2

- [x] Unificar a nomenclatura e as regras de Befuddlement nos IDs 2024 duplicados, sem apagar os registros.
- [x] Corrigir o componente e completar as regras de Explosão Solar.
- [x] Completar o gatilho de Atordoado e a salvaguarda de Palavra de Poder: Atordoar.
- [x] Mover o teste de fuga de Labirinto para as regras, removendo-o do campo de salvaguarda.
- [x] Completar o destino das criaturas quando a porta de Semiplano desaparece.
- [x] Corrigir alcance, componentes, duração e movimento/dano de Tsunami 2024.
- [x] Adicionar Telepatia 2024, ausente do catálogo.
- [x] Conferir Dominar Monstro, Terremoto, Loquacidade, Aura Sagrada e Nuvem Incendiária; registros já estavam mecanicamente completos.
- [x] Adicionar assertions de CI para o lote 2 e preservar as fichas 2014.
- [x] Confirmar CI Android completa #1159 no head de código `0cbc219` (auditoria, build assinado, verificação e empacotamento).
- [ ] Testar busca e exibição no aplicativo.


- [x] Refinar Befuddlement para repetir o teste ao final de cada período de 30 dias e padronizar o componente como argola de chaves sem chaves.


- [x] CI #1159: sucesso no head de código do lote 2; commit documental posterior preserva o mesmo código validado.


## Auditoria mecânica — magias de 8º círculo de suplementos 2024, lote 3

- [x] Espelhos Fascinantes: até três alvos, fragmento de espelho, 7d6 psíquico, Inteligência, Atordoado e repetição.
- [x] Corpo de Ferro: pó de diamante de 250 PO consumido, Resistências, Imunidades e bloqueio de Exaustão.
- [x] Anel Relampejante: alcance pessoal, componente correto, gatilhos da Emanação, dano/Surdez e Linha separada com salvaguarda de Destreza.
- [x] Momento de Presciência: gatilhos completos e alteração do d20.
- [x] Dragão Ilusório de Arcana Unleashed conferido, mantendo a variante XGE 2014 separada.
- [x] Estrela Sagrada de Mystra: ataque de 4d10 + modificador, cobertura e reflexão de magia.
- [x] Classificar Tree of Life como WoW e manter XGE/EGW como entradas legadas 2014.
- [x] Adicionar assertions específicas ao workflow de auditoria.
- [x] Confirmar CI Android do lote 3: execução #1162 (run `48813804439`) concluída com sucesso.
- [ ] Testar as entradas no aplicativo.


- [x] Preencher no campo próprio o componente material de Espelhos Fascinantes: fragmento de espelho.



## Auditoria mecânica — 8º círculo 2024, lote 4: rechecagem individual

- [x] Reabrir e conferir individualmente as 18 magias do PHB 2024, inclusive as cinco fichas do lote 2 antes descritas como sem alterações.
- [x] Campo Antimagia: acrescentar supressão das propriedades mágicas de itens mágicos.
- [x] Controlar o Clima: completar estágios das tabelas de precipitação, temperatura e vento; incluir mudança de direção do vento.
- [x] Aura Sagrada: preencher o campo estruturado de salvaguarda de Constituição.
- [x] Revalidar Dominar Monstro, Terremoto, Loquacidade e Nuvem Incendiária.
- [x] Rechecagem cruzada das seis magias suplementares 2024 do lote 3.
- [x] Adicionar assertions de CI para os pontos corrigidos e as regras críticas rechecadas.
- [ ] Confirmar CI Android do novo commit do lote 4.
- [ ] Testar busca, abertura e exibição de todas as fichas no aplicativo Android.

## Auditoria mecânica — 9º círculo 2024, lote 1

- [x] Confirmar a presença das dez magias de 9º círculo do PHB 2024.
- [x] Aprisionamento: corrigir componente, classes, imunidade após sucesso, proteções, gatilho e Dissipar Magia.
- [x] Muralha Prismática: completar regras das sete camadas, luz, cegueira, CA e interações mágicas.
- [x] Alterar Forma: corrigir PV temporários por forma assumida e condição de término.
- [x] Polimorfia Total: completar os três modos de transformação e seus limites.
- [x] Reconfirmar Cura Completa em Massa, Palavra de Poder: Curar, Palavra de Poder: Matar, Tempestade da Vingança, Encarnação Fantasmagórica e Desejo.
- [x] Adicionar assertions de CI para os campos e regras críticas.
- [ ] Confirmar CI Android do novo commit.
- [ ] Testar busca, abertura e exibição das dez fichas no aplicativo Android.

## Auditoria mecânica — 9º círculo 2024, lote 2

- [x] Projeção Astral: corrigir duração, componentes por alvo, consumo, cordão astral, transição planar e término.
- [x] Sexto Sentido: substituir regra antiga por Vantagem em todos os Testes de D20 e término antecipado por nova conjuração.
- [x] Portal: reabrir e confirmar metadados e mecânica 2024.
- [x] Chuva de Meteoros: corrigir sobreposição das esferas e dano/incêndio em objetos não mágicos.
- [x] Parar o Tempo: completar término por efeitos e objetos vestidos/carregados, além do limite de distância.
- [x] Ressurreição Verdadeira: corrigir componente e completar criação de novo corpo.
- [x] Adicionar assertions de CI para os detalhes críticos.
- [ ] Confirmar CI Android do novo commit.
- [ ] Testar busca, abertura e exibição das fichas no aplicativo Android.


## Rodada de importação — Grim Hollow, The Crooked Moon e Obojima (11 de dezembro de 2026)

- [x] Registrar as listas nominais preliminares e comparar os títulos com o catálogo Kotlin da branch.
- [x] Conferir em fonte oficial do D&D Beyond que as Shadowsteel Curses integram a biblioteca de magias e usam tag Curse.
- [x] Confirmar no índice oficial filtrado de Grim Hollow 101 registros distribuídos por seis páginas, com círculo, escola, componentes e outros metadados públicos.
- [x] Confirmar oficialmente o anúncio de 102 magias para Grim Hollow; manter aberta a divergência de um registro em relação aos 101 exibidos no índice.
- [x] Confirmar oficialmente as 40 magias de The Crooked Moon e a exceção de alcance Special para Cursed Cacophony (não copiar Unlimited, que é apenas a limitação de exibição do D&D Beyond).
- [x] Confirmar oficialmente as 50 magias de Obojima, suas listas por oito classes e seis exemplos promocionais.
- [ ] Concluir a extração de metadados oficiais de Grim Hollow (classes e detalhes individuais ainda não expostos pela listagem).
- [ ] Localizar fichas mecânicas públicas e autorizadas para The Crooked Moon e Obojima; não tratar o sumário do livro como descrição mecânica.
- [ ] Importar as magias de Grim Hollow com tag Curse/Sangromancy e resolver o 102º título sem suposição.
- [ ] Importar as 40 magias de The Crooked Moon, comparando as regras 2014 e 2024 e preservando somente variantes com diferença mecânica.
- [ ] Importar as 50 magias de Obojima: Tales from the Tall Grass, sem misturar com Tales from Yatamon.
- [ ] Criar aliases PT-BR/EN, IDs estáveis e assertions para os registros realmente importados.
- [ ] Rodar CI Android e testar pesquisa/detalhes das fichas importadas.

**Estado atual:** pesquisa e documentação atualizadas; overlay/SpellLibrary.kt ainda não recebeu registros dessas três fontes. As páginas oficiais acessíveis confirmam contagens e parte dos metadados, mas as descrições individuais e campos essenciais estão protegidos por acesso ao conteúdo. Não inserir fichas incompletas, regras inferidas ou placeholders. Continuar a pesquisa em fontes públicas autorizadas, sem depender de arquivos do usuário.


## Rodada 12 — saneamento de registros sem fonte mecânica (11/12/2026)

- [x] Reinspecionar o arquivo completo `overlay/SpellLibrary.kt` na branch de auditoria para localizar placeholders de Grim Hollow, The Crooked Moon e Obojima.
- [x] Confirmar que não existem registros, stubs ou IDs dessas três fontes no catálogo atual; portanto, não havia fichas incompletas desses suplementos a apagar.
- [x] Preservar `Summon Plant` de Arcana Unleashed: é um registro de outra fonte, não um placeholder de Grim Hollow.
- [x] Corrigir o relatório de cobertura para distinguir títulos catalogados em índices de fichas efetivamente importadas.
- [ ] Importar as magias desses livros somente após obter descrições mecânicas completas e verificáveis; comparar versões 2014/2024 antes de decidir se há variantes distintas.
- [ ] Resolver a divergência de contagem de Grim Hollow (102 anunciadas versus 101 títulos atualmente localizados) com o compêndio completo, sem inventar o título ausente.

**Resultado desta rodada:** nenhum registro foi removido de `SpellLibrary.kt`, pois a inspeção não encontrou placeholders dessas fontes. Nenhum código Kotlin foi alterado nesta rodada; a alteração é documental. Não foi disparado build Android, pois não houve mudança de código. A compilação continua exigindo uma execução própria antes de qualquer declaração de validação do APK.


## Rodada editorial — Rajada Prismática 5.5e (11 de dezembro de 2026)

- [x] Conferir a ficha com as Basic Rules 2024 do D&D Beyond: círculo 7, Bardo/Feiticeiro/Mago, ação, alcance Pessoal, componentes V/S, duração instantânea, cone de 18 m e tabela de oito resultados.
- [x] Reescrever a descrição e a mecânica em sequência de resolução: teste inicial de Destreza, rolagem individual de 1d8 por criatura, cinco resultados de dano, resultado índigo, violeta e especial.
- [x] Diferenciar o teste inicial de Destreza dos testes posteriores de Constituição (índigo) e Sabedoria (violeta), esclarecendo quando cada condição termina.
- [x] Remover do lote 5.5e um registro resumido e obsoleto que duplicava a magia; preservar o alias antigo para compatibilidade de pesquisa/identificadores.
- [ ] Confirmar auditoria estática e build Android no novo head.
- [ ] Prosseguir com a revisão editorial das **37 magias distintas** filtradas no 7º círculo da biblioteca 5.5e, validando descrição, classes, componentes, efeitos e exceções por fonte. Inventário atualizado em 11/12/2026: 38 declarações estáticas `55-`/`supp-` reduzem-se a 35 entradas após deduplicação de três pares de aliases; somam-se `supp-wow-laywaste` (Devastação, WoW) e a entrada dinâmica `55-palavra-de-poder-fortificar`. A segunda declaração de Inverter a Gravidade é o mesmo ID/identidade e não soma outra magia.
- [x] Primeira conferência da sequência: Regeneração 5.5e está alinhada às Basic Rules 2024 (4d8 + 15 PV iniciais, 1 PV no início de cada turno e regeneração das partes decepadas após 2 minutos).
- [x] Conferir e corrigir Ressurreição 5.5e: remover o requisito de alma livre e disposta, ausente nas Basic Rules 2024; manter o limite de 100 anos, exclusão de morte por velhice/Morto-vivo, retorno com PV completos, penalidade de –4 em Testes de D20 e desgaste do conjurador quando o alvo está morto há 365 dias ou mais.

Fonte oficial consultada: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions (Prismatic Spray, linhas 4482–4505).

**Próxima etapa iniciada:** auditoria editorial das magias de 7º círculo da biblioteca 5.5e. A primeira correção foi Rajada Prismática; as outras fichas continuam pendentes de conferência individual.
## Rodada editorial em lote — 7º círculo 5.5e (11 de dezembro de 2026)

- [x] Completar a segunda rodada de revisão em lote das magias 5.5e de 7º círculo, sem alterar as fichas 2014 correspondentes.
- [x] Corrigir Conjurar Celestial: aplicar cura/dano somente às criaturas visíveis no cilindro na conjuração; remover gatilhos de entrada/turnos e progressão superior que não constam nas Basic Rules 2024.
- [x] Completar Dedo da Morte: dano de 7d8 + 30 e transformação do Humanoide morto em Zumbi no início do próximo turno, obedecendo ordens verbais.
- [x] Completar Jaula de Força: Concentração até 1 hora e teste de Carisma apenas para tentativa de fuga por teletransporte/viagem planar.
- [x] Completar Palavra Sagrada e Símbolo com faixas de PV, condições, duração, gatilhos e salvaguardas.
- [x] Corrigir a descrição e área de Miragem Arcana.
- [x] Corrigir a progressão de Eterealidade: até três criaturas voluntárias no total por nível de espaço acima do 7º, contando o conjurador.
- [x] Completar a tabela de resultados de Teleporte, incluindo Contratempo (3d10 de força), Área Semelhante, Fora do Alvo e No Alvo.
- [x] Completar Bola de Fogo Adiável com acúmulo por turno, interação com a esfera e progressão de dano-base em espaços superiores.
- [x] Atualizar Espada de Mordenkainen 2024 para 4d12 + modificador de conjuração, alcance de 27 m, componente de 250 PO, ação bônus para mover e atacar e Concentração até 1 minuto.
- [x] Adicionar Inverter a Gravidade 2024 (ID 55-inverter-gravidade), ausente na biblioteca 5.5e, com cilindro, salvaguarda e retorno da queda.
- [x] Executar auditoria estática do projeto (etapa “Extrair e auditar EDM2.0” passou nos workflows #822 e #823), conferir a unicidade do novo ID `55-inverter-gravidade` e revisar o diff; remover a declaração duplicada da correção de Jaula de Força.
- [x] Confirmar compilação Android, assinatura do APK e empacotamento do projeto-fonte: workflows #822 (push) e #823 (pull_request) concluíram com sucesso, incluindo construção do APK assinado, verificação da assinatura e salvamento dos artefatos.
- [ ] Prosseguir com as demais magias do 7º círculo, priorizando as entradas suplementares cujos metadados e regras contextualizadas ainda precisam de cotejo individual.

Fonte oficial usada para a revisão das regras básicas de 2024: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions (Conjure Celestial, Divine Word, Finger of Death, Forcecage, Mirage Arcane, Mordenkainen's Sword, Plane Shift, Prismatic Spray, Regenerate, Resurrection, Reverse Gravity, Sequester, Simulacrum, Symbol, Teleport e Etherealness).

Status: código atualizado com dez correções de ficha e uma nova entrada 5.5e. Auditoria estática, compilação Android, verificação da assinatura e empacotamento foram concluídos com sucesso nos workflows #822 e #823. O APK foi gerado e a assinatura foi verificada; ainda não houve teste de instalação em dispositivo físico.
### Correção pós-auditoria — Conjurar Celestial e Eterealidade (11 de dezembro de 2026)

- [x] Reabrir as Basic Rules 2024 e conferir diretamente os gatilhos de Conjurar Celestial.
- [x] Restaurar Conjurar Celestial: o cilindro pode afetar criaturas quando se move para seus espaços, quando entram nele ou encerram o turno nele; cada criatura só pode ser afetada uma vez por turno.
- [x] Restaurar a progressão de Conjurar Celestial: +1d12 para cura e dano por nível do espaço acima do 7º.
- [x] Corrigir a progressão superior de Eterealidade 2024: três criaturas voluntárias por nível do espaço acima do 7º, incluindo o conjurador; todas devem estar a até 3 m dele na conjuração.
- [x] Confirmar que as entradas anteriores de Conjurar Celestial e Eterealidade foram revisadas; a auditoria do código e o APK foram posteriormente validados em #850, mas commits seguintes alteraram Aura de Evasão e restauraram a progressão correta de Eterealidade. A validação do estado mais recente é o workflow #858.

Fonte oficial: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions (Conjure Celestial e Etherealness).

## Rodada editorial em lote — suplementares de 7º círculo (11 de dezembro de 2026)

- [x] Completar **Coroa Estelar**: sete orbes, ataque mágico à distância como Ação Bônus, 4d12 radiante, luz conforme os orbes restantes e +2 orbes por nível acima do 7º.
- [x] Completar **Palavra de Poder: Dor** de Xanathar: limite de 100 PV, restrições de movimento e ataques/testes, salvaguarda de Constituição ao conjurar e no fim de cada turno.
- [x] Completar **Templo dos Deuses**: cubo de 36 m, categorias de criaturas repelidas, salvaguarda de Carisma, penalidade de 1d4, proteção contra Adivinhação, cura adicional e interação com Plano Etéreo/antimagia.
- [x] Completar **Redemoinho**: cilindro, movimento, dano de 10d6, salvaguardas de Destreza e Força, condição Contido, elevação por turno e teste de escape.
- [x] Completar **Aura de Evasão** com a emanação e os benefícios exatos às salvaguardas de Destreza.
- [x] Completar **Percepção Fraturada** com 12d10 psíquico, metade em sucesso e repetição da salvaguarda de Inteligência.
- [x] Diferenciar **Palavra de Poder: Dor** de Arcana Unleashed da versão de Xanathar: dano de 6d8 de força, condição Enfeitiçado, desperdício da ação sem gastar o espaço e duração de até 1 minuto.
- [x] Completar **Recompor o Destino**: Reação ao fracasso em Teste de D20, nova rolagem com Vantagem e 6d10 PV temporários se houver sucesso.
- [x] Completar **Fixar**: deslocamento forçado em direção ao conjurador, dano no fim do turno a 1,5 m, Ataques de Oportunidade, salvaguarda antes de entrar em terreno nocivo, alvos adicionais e progressão.
- [x] Conferir que as fichas de Sonho do Véu Azul, Vínculo Essencial, Transformação Dracônica, Criar Magen, Sinostodweômero de Simbul e Void Star já possuem regras detalhadas na camada de complementos.
- [x] Conferir **Devastação (Lay Waste)**: a entrada pertence ao catálogo customizado *D&D: World of Warcraft Gameplay Expansion* e já possui mecânica explícita (linha de 36 m × 3 m, 12d6 de fogo, salvaguarda de Destreza e teleporte ao fim da linha). Mantê-la identificada como adaptação de terceiros, não como magia padrão/oficial de D&D.
- [x] Conferir **Sinostodweômero de Simbul** com a referência de *Forgotten Realms: Heroes of Faerûn*: lista de classes Feiticeiro/Mago e mecânica de gastar Dados de Vida não gastos conforme o nível do espaço de magia, já registradas na camada de complementos.
- [ ] Executar auditoria estática e build Android no head atual, incluindo assinatura e empacotamento do APK.
- [ ] Encerrar os itens restantes de 7º círculo 5.5e antes de iniciar a auditoria do 8º círculo.

Referências consultadas: D&D Beyond, “Master the Weave: 12 New High-Level Spells from Arcana Unleashed” (29/07/2026); fichas de Arcana Unleashed para Fractured Awareness, Power Word Pain, Reweave Fate e Transfix; fichas de Xanathar's Guide to Everything para Crown of Stars, Power Word Pain, Temple of the Gods e Whirlwind.

- [x] Corrigir Ressurreição 5.5e conforme as Basic Rules 2024, removendo o requisito de alma livre/disposta que não consta nessa versão.

**Estado do código:** os lotes suplementares foram gravados nos commits `3561d8b` e `763f7a4`; Ressurreição 5.5e foi corrigida no commit `24412da`, na branch `validation/supplement-audit-current-2026-12-09`. O workflow #834 validava o commit anterior; é necessário aguardar o resultado do workflow iniciado para o novo head e conferir a auditoria estática, assinatura e APK antes de marcar a validação como concluída.

## Rodada editorial complementar — fichas básicas de 7º círculo (11 de dezembro de 2026)

- [x] Corrigir **Ressurreição** 5.5e: remover a exigência de alma livre e disposta, ausente nas Basic Rules 2024; preservar o limite de 100 anos, exclusão de morte por velhice ou condição de Morto-vivo, retorno com PV completos, penalidade progressiva de –4 em Testes de D20 e desgaste do conjurador quando o alvo está morto há 365 dias ou mais.
- [x] Completar **Simulacro**: exigir criatura e pilha de gelo/neve do mesmo tamanho ao concluir a conjuração; registrar que é criatura Constructo, amigável, age no turno do conjurador, só pode recuperar PV por reparo durante Descanso Longo e é destruído se o conjurador lançar a magia novamente.
- [x] Corrigir **Mansão Magnífica de Mordenkainen**: componente material correto (porta em miniatura de 15+ PO), porta de 1,5 m × 3 m, planta com até 50 cubos contíguos, banquete para 100 pessoas e regras dos 100 servos, objetos, acesso e expulsão ao fim.
- [ ] Ainda concluir a varredura das demais fichas básicas filtradas no 7º círculo, antes de considerar o círculo encerrado.
- [ ] Conferir a auditoria estática e o build Android no commit de código mais recente, incluindo assinatura e artefato APK.

Fonte oficial: D&D Beyond Basic Rules 2024, “Spell Descriptions”, entradas de Resurrection, Simulacrum e Mordenkainen's Magnificent Mansion: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** as três correções desta rodada foram gravadas no commit `b3f8f42`. O workflow #838 foi disparado para a correção anterior de Ressurreição (commit `24412da`); ainda não foi localizado um workflow associado ao commit `b3f8f42`. A validação do head atual permanece pendente e não deve ser confundida com o resultado de builds anteriores.

## Correção editorial — Projetar Imagem 5.5e (11 de dezembro de 2026)

- [x] Conferir que **Projetar Imagem** já possuía registro 5.5e; não criar um ID duplicado.
- [x] Completar a ficha existente com local previamente visto, alcance, desaparecimento ao sofrer dano, visão e audição através da cópia, movimento de 18 m com Ação Mágica, fala/gestos/comportamento e teste de Estudar (Inteligência/Investigação) para discernir a ilusão.
- [x] Rever a regra de **Aura de Evasão** após cotejo da fonte: restringir o efeito de dano a efeitos que normalmente permitem metade do dano em sucesso e registrar que criaturas Incapacitadas não recebem seus benefícios.
- [ ] Continuar a auditoria das outras fichas básicas de 7º círculo que ainda precisem de cotejo.
- [ ] Validar o head mais recente com auditoria estática, compilação e assinatura do APK; o workflow #858 está na fila para o commit `4f6b637`.

Fonte oficial: D&D Beyond Basic Rules 2024, “Project Image”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** ficha atualizada no commit `8f119b0`. O workflow Android #846 foi iniciado para esse commit; o workflow #842 ainda estava construindo o APK da alteração imediatamente anterior quando esta nota foi escrita.

## Inclusão de magia ausente — Palavra de Poder: Fortificar (11 de dezembro de 2026)

- [x] Cruzar as listas de magias de 7º círculo das classes com o catálogo 5.5e e identificar **Power Word Fortify**, do *Player's Handbook* 2024, como entrada ausente.
- [x] Incluir **Palavra de Poder: Fortificar** no catálogo 5.5e com círculo 7, Encantamento, Bardo/Clérigo, ação, alcance de 18 m, componente verbal e duração instantânea.
- [x] Registrar o efeito completo: até seis criaturas visíveis recebem um total de 120 PV temporários, dividido livremente entre os alvos.
- [x] Identificar a origem corretamente como *Player's Handbook* (2024), p. 306, sem atribuir ao SRD.
- [ ] Continuar a comparação das listas de classe e fichas do 7º círculo; manter o círculo em auditoria até concluir os registros restantes.
- [ ] Confirmar auditoria estática, compilação, assinatura e empacotamento no workflow do head mais recente.

Referências: D&D 2024 *Player's Handbook*, p. 306; lista de magias de 7º círculo do Bardo nas Basic Rules 2024; registro de Power Word Fortify em *Player's Handbook* (2024).

**Estado do código:** inclusão gravada no commit `af7b4d4`. O workflow Android #850 concluiu com sucesso a auditoria estática, compilação, assinatura, verificação do APK e empacotamento do projeto-fonte. A validação #850 corresponde ao código naquele commit, anterior ao ajuste posterior de Aura de Evasão.

## Correção pós-auditoria — progressão de Eterealidade (11 de dezembro de 2026)

- [x] Reabrir o texto oficial 2024 e identificar que a magia **mantém** a progressão de espaços superiores.
- [x] Remover a substituição anterior que apagava `higherLevels`.
- [x] Corrigir a regra para até três criaturas voluntárias por nível do espaço acima do 7º, **incluindo o conjurador**, todas a até 3 m dele no momento da conjuração.
- [x] Corrigir a redação da ficha básica e do complemento de regras para que ambos apresentem o mesmo limite e não contem três alvos adicionais além do conjurador.
- [x] Validar o código mais recente no workflow #862: auditoria estática, compilação do APK assinado, verificação da assinatura, empacotamento e salvamento dos artefatos concluídos com sucesso.

Fonte oficial: D&D Beyond Basic Rules 2024, “Etherealness”, seção “Using a Higher-Level Spell Slot”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** correção gravada no commit `4f6b637`. O workflow #858 foi criado para esse commit e estava na fila no momento do registro. O workflow #850 concluiu com sucesso, mas validou um commit anterior a esta correção.

## Revisão complementar — Templo dos Deuses (11 de dezembro de 2026)

- [x] Completar os detalhes do interior que faltavam na ficha: espaço aberto com ídolo ou altar, escolha entre Luz Plena ou Penumbra, aroma de incenso queimando e temperatura amena.
- [x] Registrar a dedicação do templo à divindade, panteão ou filosofia representada pelo símbolo sagrado usado como componente.
- [x] Preservar os efeitos já conferidos: controle da porta, tipos de criaturas repelidos, salvaguarda de Carisma, penalidade de 1d4, bloqueio contra Adivinhação, cura adicional, força opaca que se estende ao Etéreo, exceções de Dissipar Magia/Campo Antimagia e destruição por Desintegrar.
- [x] Confirmar o build e a assinatura no workflow #862, disparado pelo commit `9444316`; auditoria estática, APK assinado, verificação da assinatura, empacotamento e salvamento do APK/projeto-fonte concluídos com sucesso.

Referência da ficha: *Xanathar's Guide to Everything*, “Temple of the Gods”, p. 167; texto conferido em referência integral da magia.

**Estado do código:** correção gravada no commit `9444316`. O workflow #862 está em execução para o código que inclui esta alteração, a correção de Aura de Evasão e a progressão correta de Eterealidade.

**Validação do head de código — concluída:** commit `9444316a9305e7873cc7725871de20c2515b7ae5`, workflow Android #862, resultado `success`. Todas as etapas passaram, incluindo auditoria estática, construção do APK assinado, checagem da assinatura e empacotamento. A auditoria editorial do 7º círculo permanece aberta para o cotejo das fichas restantes; build aprovado não equivale a auditoria de regras encerrada.

 
## Auditoria mecânica de Forcecage e Delayed Blast Fireball — 11 de dezembro de 2026

- [x] Consolidar **Gaiola de Força**, **Jaula de Força** e **Cárcere de Energia** como aliases pesquisáveis de *Forcecage*, sem misturar as regras entre edições.
- [x] Corrigir **Forcecage 2014**: duração de 1 hora sem Concentração; pó de rubi de 1.500 PO não consumido; registrar jaula/caixa, empurrão de criaturas parcialmente dentro, salvaguarda de Carisma para teletransporte/viagem interplanar, bloqueio etéreo e impossibilidade de dissipar.
- [x] Corrigir **Forcecage 2024**: Concentração até 1 hora e pó de rubi de pelo menos 1.500 PO consumido; preservar as mesmas distinções mecânicas de jaula e caixa.
- [x] Completar **Bola de Fogo Retardada 2014** com o acúmulo de dano por turno, explosão ao encerrar Concentração, toque, salvaguarda e arremesso da conta, impacto, propagação ao redor de esquinas, dano a objetos e ignição, além do aprimoramento por espaço superior.
- [x] Manter a versão 2024 **Bola de Fogo Adiável** separada da redação 2014, preservando a regra de impacto quando a conta arremessada entra no espaço de uma criatura.
- [x] Fazer a busca aceitar os nomes alternativos mesmo depois que a deduplicação escolhe uma única ficha exibida.
- [x] Adicionar verificações estáticas ao workflow Android para impedir regressões dessas distinções.
- [ ] Concluir a auditoria editorial das demais fichas de 7º círculo; esta rodada não encerra a fila completa.
- [ ] Confirmar CI do commit desta rodada (auditoria estática, compilação, assinatura e empacotamento).

Fontes oficiais: [D&D Beyond — Basic Rules 2014, Forcecage e Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells); [D&D Beyond — Basic Rules 2024, Forcecage e Delayed Blast Fireball](https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions).


## Revisão mecânica — Jaula de Força 5.5e (11 de dezembro de 2026)

- [x] Cotejar as duas entradas PT-BR homônimas/variantes de Forcecage com as Basic Rules 2024.
- [x] Completar a ficha alternativa **Gaiola de Força** com a regra de criaturas parcialmente incluídas ou grandes demais serem empurradas para fora, diferença entre jaula e caixa sólida, fuga por teleporte/viagem planar com teste de Carisma, bloqueio do Plano Etéreo e imunidade a Dissipar Magia.
- [x] Corrigir a duração da entrada **Jaula de Força** para Concentração, até 1 hora.
- [ ] Continuar a auditoria individual das demais fichas básicas de 7º círculo antes de fechar o círculo.
- [ ] Validar o head atual em CI Android, incluindo auditoria estática, compilação, assinatura e empacotamento.

Fonte oficial: D&D Beyond Basic Rules 2024, “Forcecage”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** commit `313a66a` na branch `validation/supplement-audit-current-2026-12-09`. A alteração corrige duas entradas 5.5e com traduções alternativas; build e auditoria estática deste head ainda pendentes.


## Revisão mecânica — Teleporte 5.5e (11 de dezembro de 2026)

- [x] Confirmar os dados-base de *Teleport* 2024: 7º círculo, Conjuração, ação, alcance de 10 pés (3 m), V, instantânea e classes Bardo/Feiticeiro/Mago.
- [x] Manter a restrição de destino conhecido no mesmo plano e as opções de até oito criaturas voluntárias visíveis ou um objeto Grande ou menor não segurado/carregado por criatura não voluntária.
- [x] Completar as definições de familiaridade: círculo permanente com sequência de sigilos conhecida; objeto do destino possuído há no máximo seis meses; local muito familiar; visto casualmente; visto uma vez ou descrito; destino falso/inexistente.
- [x] Explicitar todos os intervalos da tabela 1d100 e os resultados de contratempo, área semelhante, fora do alvo e no alvo.
- [x] Completar o contratempo com 3d10 de dano de força por criatura transportada ou objeto-alvo e nova rolagem, permitindo contratempos sucessivos; fora do alvo, detalhar 2d12 milhas e as oito direções.
- [x] Adicionar assertions à CI para proteger as definições de familiaridade, os resultados e a repetição de contratempos.
- [ ] Executar e confirmar a CI Android no head atualizado, incluindo auditoria estática, compilação, assinatura e empacotamento.
- [ ] Prosseguir com as demais fichas básicas de 7º círculo antes de encerrar a auditoria do círculo.

Fonte oficial: D&D Beyond Basic Rules 2024, “Teleport”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions (consultado em 11/12/2026).

**Estado do código:** revisão gravada no commit `22c4dc5` (CI e documentação incluídas). O build Android do head atualizado ainda precisa ser verificado.


## Revisão comparativa — Miragem Arcana 2014/2024 (11 de dezembro de 2026)

- [x] Comparar a redação da magia nas Basic Rules 2014 e 2024.
- [x] Corrigir somente `5e-miragem-arcana`: acrescentar a restrição de que o formato geral do terreno permanece o mesmo.
- [x] Preservar a ficha `55-miragem-arcana` sem essa restrição, pois ela não consta na redação de 2024.
- [x] Adicionar assertions à CI para proteger a limitação de 2014 e a existência do override independente de 2024.
- [ ] Confirmar a CI Android no head atualizado e continuar o cotejo das demais magias do 7º círculo.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Mirage Arcane”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Mirage Arcane”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** correção da ficha 2014 e assertions de CI gravadas na branch de auditoria. O build do head que inclui esta alteração ainda precisa ser concluído.


## Revisão comparativa — Teletransporte 2014/2024 (11 de dezembro de 2026)

- [x] Completar `5e-teletransporte` com os critérios de familiaridade da tabela de 2014: círculo permanente, objeto associado, muito familiar, visto casualmente, visto uma vez, descrição e destino falso.
- [x] Corrigir o critério do objeto 2014: deve caber inteiramente em um cubo de 3 m; não usar o critério de tamanho Grande ou menor da versão 2024.
- [x] Completar o desvio 2014: 1d10 × 1d10 por cento da distância de viagem, mais direção aleatória em 1d8.
- [x] Registrar o contratempo 2014: 3d10 de dano de força por criatura transportada ou objeto-alvo, seguido de nova rolagem; contratempos podem se repetir.
- [x] Preservar a ficha 2024 separada: objeto Grande ou menor, e desvio fixo de 2d12 milhas.
- [x] Adicionar assertions de CI para as regras exclusivas da edição 2014.
- [ ] Confirmar a CI Android no head atualizado e continuar a auditoria das demais magias de 7º círculo.

Fonte oficial: D&D Beyond Basic Rules 2014, “Teleport”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells.

**Estado do código:** ficha 2014 e assertions gravadas na branch de auditoria; a CI do head atualizado ainda está pendente.


## Revisão mecânica — Transição Planar 2014/2024 (11 de dezembro de 2026)

- [x] Cotejar a ficha de 2014 com as Basic Rules 2014 e comparar a mudança de redação da edição 2024.
- [x] Completar a viagem voluntária de 2014: conjurador e até oito criaturas voluntárias de mãos dadas em círculo; destino indicado em termos gerais, com chegada em ou próximo dele.
- [x] Completar a alternativa de Círculo de Teletransporte: exige conhecer a sequência de sigilos; se o círculo for pequeno, o grupo aparece nos espaços desocupados mais próximos.
- [x] Restaurar a opção de banir criatura involuntária em 2014: ataque mágico corpo a corpo; em acerto, salvaguarda de Carisma; em falha, destino aleatório no plano escolhido, com retorno por meios próprios.
- [x] Corrigir os dois IDs históricos 2014 (`5e-mudanca-plano` e `5e-viagem-planar`) pelo mesmo complemento, sem fundir IDs.
- [x] Preservar `55-mudanca-plano` como a versão 2024: transporte voluntário apenas, sem a opção de banimento de criatura involuntária.
- [x] Completar o componente de 2014: haste metálica bifurcada de pelo menos 250 PO, sintonizada a um plano específico.
- [x] Adicionar assertions de CI para o ataque, a salvaguarda e o destino do banimento 2014.
- [ ] Confirmar CI Android do head atual e continuar a auditoria das demais magias do 7º círculo.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Plane Shift”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Plane Shift”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** complemento mecânico e assertions registrados na branch de auditoria; CI Android do head atualizado ainda não confirmada.


## Revisão mecânica em lote — Transição Planar e Rajada Prismática 2014/2024 (11 de dezembro de 2026)

### Transição Planar
- [x] Completar os dois IDs históricos de 2014 com viagem voluntária, círculo com até oito criaturas, destino aproximado, Círculo de Teletransporte por sequência de sigilos e espaços adjacentes quando não couber todo o grupo.
- [x] Completar banimento 2014 por ataque mágico corpo a corpo, salvaguarda de Carisma e chegada em local aleatório no plano especificado.
- [x] Especificar o componente como haste metálica bifurcada de pelo menos 250 PO, sintonizada a um plano.
- [x] Preservar a versão 2024 sem banimento de criaturas involuntárias.

### Rajada Prismática
- [x] Substituir o resumo genérico da ficha 2014 pela tabela completa dos oito resultados.
- [x] Corrigir os cinco resultados de dano para 10d6, com metade em sucesso na salvaguarda de Destreza; manter 12d6 na ficha 2024.
- [x] Detalhar os efeitos de Índigo (Contida/Petrificada), Violeta (Cega/banimento) e Especial (dois raios, repetindo 8).
- [x] Adicionar assertions de CI para dano e os resultados 6, 7 e 8.
- [ ] Confirmar build Android no head atualizado e continuar a auditoria do restante do 7º círculo.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Plane Shift” e “Prismatic Spray”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Plane Shift” e “Prismatic Spray”: https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** alterações de regras gravadas no commit `2098d0b`; assertions do workflow Android gravadas no commit `f3c362f`. O build mais recente ainda precisa ser confirmado.


## Revisão mecânica — Tempestade de Fogo 2014/2024 (11 de dezembro de 2026)

- [x] Cotejar a ficha 2014 com as Basic Rules 2014 e a ficha 2024 com as Basic Rules 2024.
- [x] Remover a progressão incorreta de **+1d10 por nível de espaço acima do 7º** que o helper adicionava à ficha 2014.
- [x] Preservar o dano-base de 7d10, a salvaguarda de Destreza e o dano pela metade em sucesso em ambas as edições.
- [x] Manter a opção de poupar vida vegetal apenas na versão 2014; a versão 2024 não inclui essa cláusula.
- [x] Acrescentar assertions ao workflow Android para impedir a regressão da falsa progressão e exigir a entrada 2024 separada.
- [ ] Executar CI Android no head atualizado, incluindo auditoria estática, compilação, assinatura e empacotamento.
- [ ] Prosseguir com o cotejo individual das demais fichas de 7º círculo.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Fire Storm”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** corrigido no commit `cda9939`; assertion CI registrada no commit `b6900bf`. A compilação e o APK deste head ainda não foram validados.


### Ajuste pontual — Espada de Mordenkainen 2014 (11 de dezembro de 2026)
- [x] Completar o componente material: espada em miniatura de platina com empunhadura e pomo de cobre e zinco, no valor de 250 PO.
- [x] Aplicar o detalhe somente ao ID `5e-espada-arcana`; preservar a descrição de componente própria da versão 2024.
- [x] Adicionar assertion de CI para o componente 2014.

Fonte oficial: D&D Beyond Basic Rules 2014, “Mordenkainen’s Sword”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells.

**Estado do código:** componente corrigido no commit `a590a5f`; assertion CI no commit `c1e02a5`.


## Revisão comparativa — Palavra Divina 2014/2024 (11 de dezembro de 2026)

- [x] Comparar a regra 2014 com as Basic Rules 2014 e manter a ficha 2024 independente.
- [x] Corrigir os quatro limiares da ficha 2014: 50 PV (Surda, 1 minuto); 40 PV (Surda e Cega, 10 minutos); 30 PV (Cega, Surda e Atordoada, 1 hora); 20 PV (morte instantânea).
- [x] Corrigir o banimento: Celestiais, Elementais, Fadas e Corruptores que falham na salvaguarda são enviados ao plano de origem independentemente dos PV atuais, não apenas quando têm até 20 PV.
- [x] Adicionar assertions ao workflow para os limiares corretos, o banimento independente dos PV e a ausência da condição Amedrontado errada.
- [ ] Executar CI Android no head atualizado e continuar a varredura de 7º círculo.

Fonte oficial: D&D Beyond Basic Rules 2014, “Divine Word”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells. A ficha 2024 foi preservada conforme Basic Rules 2024, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** correção gravada no commit `403a825`; assertions CI gravadas no commit `d9d8d71`. Build deste head pendente.


## Correção mecânica — Espada de Mordenkainen 2024 (11 de dezembro de 2026)

- [x] Reabrir a ficha individual de *Mordenkainen's Sword* 2024 e comparar com o resumo da magia.
- [x] Corrigir a duração da ficha: **Concentração, até 1 minuto**. O resumo anterior estava incorreto ao afirmar que a magia não exigia Concentração.
- [x] Manter o dano de 4d12 + modificador de conjuração, alcance de 27 m, componente de espada em miniatura de 250+ PO, ataque inicial e repetição/movimento com Ação Bônus.
- [x] Adicionar assertion CI para exigir a Concentração e bloquear a redação antiga.
- [ ] Confirmar a conclusão dos workflows Android para o head atualizado, incluindo compilação, assinatura, verificação e empacotamento.

Fonte de referência: D&D Beyond, ficha individual “Mordenkainen's Sword” (Player's Handbook 2024), https://www.dndbeyond.com/spells/2619118-mordenkainens-sword. A página resumida das Basic Rules 2024 omite o marcador de Concentração na linha de duração; a ficha individual o identifica explicitamente.

**Estado do código:** correção gravada no commit `847a338`; assertion CI no commit `b2078fd`. O APK do head atualizado ainda está pendente.


## Conferência de cobertura por classe — magias básicas de 7º círculo 2024 (11 de dezembro de 2026)

- [x] Comparar a lista oficial de 7º círculo de Bardo, Clérigo, Druida, Feiticeiro, Bruxo e Mago com os registros 5.5e da biblioteca.
- [x] Confirmar que **Símbolo** inclui Druida na ficha `55-simbolo`; a cobertura já estava correta, sem necessidade de alterar a magia.
- [x] Confirmar a presença de **Palavra de Poder: Fortificar** (`55-palavra-de-poder-fortificar`) com Bardo e Clérigo, como adição do *Player's Handbook* 2024.
- [x] Confirmar os demais mapeamentos das listas básicas e preservar as diferenças de edição nos registros 2014.
- [x] Adicionar assertions CI para impedir a remoção de Druida de Símbolo 2024 e para proteger a presença de Palavra de Poder: Fortificar.
- [ ] Concluir a auditoria editorial restante de 7º círculo e validar o head final em CI Android.

**Resultado:** nenhuma magia básica de 7º círculo ausente foi identificada nesta comparação de listas. As listas oficiais consultadas apresentam 12 entradas de Bardo, 8 de Clérigo, 6 de Druida, 8 de Feiticeiro, 4 de Bruxo e 13 de Mago; as listas de classe incluem Mordenkainen's Sword para Bardo/Mago, Forcecage para Bardo/Bruxo/Mago, e Symbol para Bardo/Clérigo/Druida/Mago. A cobertura de classes de Palavra de Poder: Fortificar foi conferida separadamente na ficha do PHB 2024.

Fontes oficiais: D&D Beyond Basic Rules 2024, “Character Classes” (listas de magias de 7º círculo das seis classes), https://www.dndbeyond.com/sources/dnd/br-2024/character-classes; *Player's Handbook* 2024, p. 306, “Power Word Fortify”.

**Estado do código:** nenhuma ficha teve classe corrigida; assertions de cobertura gravadas no commit `e6a0609`. Build Android atualizado ainda pendente.


## Revisão de variante — Dedo da Morte 2014 (11 de dezembro de 2026)

- [x] Comparar as duas declarações 2014 de *Finger of Death* com o texto oficial.
- [x] Uniformizar `5e-dedo-da-morte` e `5e-dedo-morte`: Humanoide morto pela magia ergue-se como Zumbi no início do próximo turno; o Zumbi fica permanentemente sob controle do conjurador e segue suas ordens verbais da melhor forma possível.
- [x] Preservar os registros 2024 sem misturar a redação da edição 2014.
- [x] Adicionar assertions CI para exigir a regra compartilhada nas duas variantes 2014.
- [ ] Validar o head atual em CI Android, incluindo auditoria estática, compilação, assinatura e empacotamento.

Fonte oficial: D&D Beyond Basic Rules 2014, “Finger of Death”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells. A versão 2024 foi mantida separada conforme Basic Rules 2024, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** override para as duas variantes no commit `4515185`; assertions CI no commit `a244fac`. Build deste head pendente.


## Revisão comparativa — Regeneração 2014/2024 (11 de dezembro de 2026)

- [x] Conferir os componentes materiais nas duas edições.
- [x] Corrigir `5e-regeneracao`: acrescentar **água benta** ao componente, junto da roda de orações.
- [x] Completar a regeneração de membros na ficha 2014: partes decepadas voltam a crescer após 2 minutos; quando a parte está disponível e é mantida contra o coto, a união ocorre instantaneamente.
- [x] Preservar `55-regeneracao` sem a água benta e sem a regra específica de recolocação imediata, conforme a redação 2024.
- [x] Adicionar assertions CI para proteger a diferença de componente e a regra de 2014.
- [ ] Confirmar auditoria estática, compilação Android, assinatura e empacotamento no head atualizado.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Regenerate”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Regenerate”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** correção no commit `43bccff`; assertions CI no commit `79d438c`. Build deste head pendente.


## Revisão mecânica — Mansão Magnífica 2014/2024 (11 de dezembro de 2026)

- [x] Conferir o componente material de *Magnificent Mansion* 2014 com o SRD 5.1: portal em miniatura esculpido em marfim, pequeno pedaço de mármore polido e colher minúscula de prata; cada item vale pelo menos 5 PO.
- [x] Substituir o componente genérico/incorreto da ficha `5e-mansao-magnifica` pelo conjunto material correto.
- [x] Completar a mecânica 2014 com entrada de 1,5 m × 3 m, abertura/fechamento sem ação a até 9 m, invisibilidade quando fechada, limite de 50 cubos de 3 m, banquete para 100, 100 criados com tarefas permitidas/proibidas, restrição de não sair da mansão e expulsão de criaturas e objetos ao final.
- [x] Preservar a ficha 2024 `55-mansao-magnifica` com sua porta em miniatura de 15+ PO e redação própria.
- [x] Adicionar assertions CI para impedir regressão do componente e das regras dos criados na ficha 2014 e manter o componente 2024 distinto.
- [ ] Validar o head atualizado com CI Android completa.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Mordenkainen's Magnificent Mansion”, https://www.dndbeyond.com/spells/2179-magnificent-mansion; SRD 5.1; D&D Beyond Basic Rules 2024, “Mordenkainen's Magnificent Mansion”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** registro 2014 corrigido no commit `9f444d3`; assertions CI no commit `80bda81`. Build deste head pendente.


## Revisão mecânica — Símbolo 2014/2024 (11 de dezembro de 2026)

- [x] Completar a ficha 2014 com as condições de detecção do glifo: teste de Inteligência (Investigação), limite de 3 m de diâmetro e encerramento sem ativação caso o objeto se afaste mais de 3 m do local da conjuração.
- [x] Detalhar gatilhos de superfície e de objeto, possibilidade de restringir por circunstâncias/características/tipo de criatura e exclusões por senha.
- [x] Completar as oito opções 2014 com salvaguardas, efeitos e durações, incluindo Desespero e Loucura.
- [x] Preservar a versão 2024 com seis opções e teste de Sabedoria (Percepção) para perceber o glifo; não importar as regras exclusivas de 2014.
- [x] Adicionar assertions CI para proteger Investigação, movimento do objeto, Desespero, Loucura e gatilhos.
- [ ] Validar o head atualizado em CI Android completa.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Symbol”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Symbol”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** correção 2014 no commit `c27b5cc`; assertions CI no commit `c8ce5bf`. Build deste head pendente.


## Revisão mecânica — Projetar Imagem 2014/2024 (11 de dezembro de 2026)

- [x] Conferir *Project Image* 2014 no texto das Basic Rules 2014.
- [x] Completar a ficha `5e-projetar-imagem`: mover a cópia e fazê-la gesticular/falar/comportar-se com uma Ação; alternar os sentidos com Ação Bônus; ficar Cego e Surdo em relação ao próprio ambiente enquanto usa os sentidos da cópia; a cópia imita perfeitamente os maneirismos do conjurador.
- [x] Adicionar o teste de Inteligência (Investigação) contra a CD de magia para que uma criatura examinando a cópia perceba a ilusão, enxergue através dela e ouça seus sons como ocos.
- [x] Preservar a ficha 2024 `55-projetar-imagem`, que já possui seus próprios detalhes de Ação Mágica e Estudar, sem importar os termos de ação de 2014.
- [x] Adicionar assertions CI para proteger a Ação Bônus, cegueira/surdez, Investigação e imitação de maneirismos.
- [ ] Validar o head atualizado em CI Android completa.

Fonte oficial: D&D Beyond Basic Rules 2014, “Project Image”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; lista de magias do Bardo 2014 na mesma fonte, que confirma a entrada de 7º círculo.

**Estado do código:** correção em `f0e30cd`; assertions CI em `8bc309c`. Build deste head pendente.

## Conferência de cobertura por classe — magias básicas de 7º círculo 2014 (11 de dezembro de 2026)

- [x] Comparar as listas oficiais de Bardo, Clérigo, Druida, Feiticeiro, Bruxo e Mago com os registros 2014 da biblioteca.
- [x] Confirmar que as fichas existentes cobrem todas as magias listadas nas seis classes e que as classes atribuídas correspondem às listas oficiais.
- [x] Confirmar que *Etherealness* não é magia de Druida nessa lista; que *Conjure Celestial* é exclusiva de Clérigo; e que *Symbol* não está na lista de Druida.
- [x] Confirmar que *Reverse Gravity* está nas listas de Druida, Feiticeiro e Mago; *Plane Shift* aparece em Clérigo, Druida, Feiticeiro, Bruxo e Mago; e *Finger of Death* aparece em Feiticeiro, Bruxo e Mago.
- [x] Não alterar classes na biblioteca, pois não foram encontradas lacunas ou atribuições extras nesta comparação.
- [ ] Continuar a auditoria mecânica individual das fichas remanescentes e validar a CI do head atual.

**Contagem por lista oficial:** Bardo 9; Clérigo 8; Druida 5; Feiticeiro 8; Bruxo 4; Mago 14. As listas se sobrepõem; a soma de atribuições não representa magias únicas.

Fonte oficial: D&D Beyond Basic Rules 2014, “Spells”, listas de magias do Bardo, Clérigo, Druida, Feiticeiro, Bruxo e Mago: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells.


## Revisão mecânica — Eterealidade 2014/2024 (11 de dezembro de 2026)

- [x] Conferir *Etherealness* 2014 com o texto das Basic Rules 2014.
- [x] Aplicar override comum às duas variantes legadas `5e-eterealidade` e `5e-forma-eterea`, preservando os IDs.
- [x] Completar encerramento voluntário com ação, movimento vertical com custo dobrado, visão em tons de cinza até 18 m, interação restrita a criaturas no Plano Etéreo e impossibilidade de interação por criaturas de fora sem habilidade/magia especial.
- [x] Acrescentar que objetos e efeitos fora do Etéreo são ignorados, permitindo atravessar objetos do plano de origem; ao terminar, retorna ao espaço correspondente, é deslocado se estiver ocupado e sofre dano de força igual ao dobro da distância percorrida.
- [x] Manter a proibição de conjurar a magia no Plano Etéreo ou em plano que não faça fronteira com ele.
- [x] Preservar `55-eterealidade` 2024 separada, sem importar a opção de encerrar com ação que pertence ao texto 2014.
- [x] Adicionar assertions CI para o override compartilhado, encerramento, objetos/efeitos ignorados e dano de retorno.
- [ ] Validar o head atualizado em CI Android completa.

Fontes oficiais: D&D Beyond Basic Rules 2014, “Etherealness”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Etherealness”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** regra 2014 no commit `52a975d`; assertions CI no commit `9b9078e`. Build deste head pendente.

 
## Rodada editorial — magias de 7º círculo 2014, lote inicial

- [x] Corrigir Conjurar Celestial: conjuração de 1 minuto e progressão para ND 5 com espaço de 9º círculo.
- [x] Completar comando, iniciativa e turnos próprios do Celestial.
- [x] Unificar a regra mecânica dos dois IDs locais de Bola de Fogo Retardada 2014 e remover o override duplicado.
- [x] Adicionar assertions de CI para tempo de conjuração, progressão e regras de toque.
- [x] Confirmar CI Android completa no head atualizado pela execução #1150.


- [x] Adicionar testes de regressão para Eterealidade, Transição Planar, Rajada Prismática, Símbolo, Teletransporte, Isolamento, Simulacro e Palavra Divina 2014.


- [x] Substituir listas genéricas pelas classes oficiais de Coroa Estelar, Palavra de Poder: Dor, Templo dos Deuses e Redemoinho (XGE).
- [x] Adicionar assertions de CI para as quatro listas de classe.


## Revisão mecânica — 7º círculo 2014, lote adicional

- [x] Completar ataque inicial e ataque recorrente da Espada Arcana 2014, incluindo movimento de 6 m e dano de 3d10 de força.
- [x] Corrigir Ressurreição 2014 e preservar a provação adicional quando a criatura estava morta há um ano ou mais.
- [x] Revalidar Cárcere de Energia e Isolamento sem alterações, pois as regras já estavam completas.
- [x] Adicionar assertions de regressão ao workflow Android.
- [ ] Confirmar CI Android completa no head atualizado.
- [ ] Continuar a auditoria mecânica das demais fichas 2014 de 7º círculo.


## Revisão mecânica — 7º círculo 2014, continuação e XGE

- [x] Completar o override individual de Inverter a Gravidade 2014.
- [x] Conferir Tempestade de Fogo, Dedo da Morte, Regeneração e Miragem Arcana 2014.
- [x] Revisar individualmente Coroa Estelar, Palavra de Poder: Dor, Templo dos Deuses e Redemoinho de Xanathar.
- [x] Adicionar assertions de CI para cilindro invertido, dano/efeitos das magias centrais e mecânicas especiais das quatro magias XGE.
- [ ] Confirmar CI Android completa do head atualizado.
- [ ] Continuar a auditoria individual dos demais registros de 7º círculo de suplementos 2014 presentes no catálogo.


## Revisão mecânica — 7º círculo 2014, TCE / EGW / FTD

- [x] Corrigir classes de Sonho do Véu Azul para Bardo, Feiticeiro, Bruxo e Mago.
- [x] Corrigir acesso de Vínculo Essencial para Mago (Cronurgia ou Graviturgia).
- [x] Corrigir classes de Transformação Dracônica para Druida, Feiticeiro e Mago.
- [x] Conferir condições de transporte, dano compartilhado, salvaguardas, encerramento, visão, voo e sopro.
- [x] Adicionar assertions de CI para as três fichas suplementares.
- [ ] Confirmar CI Android completa do head atualizado.
- [ ] Terminar a reconciliação de todos os registros do 7º círculo por edição e fonte.


## Revisão mecânica — Criar Magen / inventário 2014 de 7º círculo

- [x] Conferir classe, círculo, escola, conjuração, alcance, componentes e redução de PV de Criar Magen.
- [x] Revisar os blocos de Demos Magen, Galvan Magen e Hypnos Magen, incluindo CA, PV, atributos, imunidades, características, ações e ND.
- [x] Adicionar assertions de CI para os dados principais da magia e dos três blocos.
- [x] Reconciliar fontes do catálogo: 20 magias PHB, quatro XGE e uma magia de cada fonte TCE, EGW, FTD e IDRotF (28 magias distintas 2014).
- [ ] Fazer conferência final de cobertura/IDs/aliases e classificação de edição dos registros 7º círculo.
- [ ] Confirmar CI Android completa no head mais recente.
- [ ] Só encerrar a auditoria depois da reconciliação final e validação.


## Errata de classe — Redemoinho / Palavra de Poder: Dor

- [x] Aplicar a errata oficial da 5ª impressão de Princes of the Apocalypse: Redemoinho também pertence à lista de Feiticeiro 2014.
- [x] Ajustar assertion para exigir Druida, Feiticeiro e Mago em Redemoinho.
- [x] Confirmar que Palavra de Poder: Dor permanece na lista geral de Feiticeiro, Bruxo e Mago; acesso de subclasse não altera a lista geral.
- [x] Confirmar CI Android completa após as correções de classe e duração: CI #1150 passou.


- [x] Reconciliar *Redemoinho* como Druida, Feiticeiro e Mago após errata oficial de *Princes of the Apocalypse*, mantendo a distinção entre listas centrais PHB e adições de suplementos.
- [x] Confirmar que *Void Star* e outros registros novos de 2026 são carregados apenas na biblioteca 5.5e e não entram na contagem 2014.


## Proteção de cobertura — 7º círculo 2014

- [x] Adicionar ao workflow a lista dos 33 IDs/aliases do inventário 2014.
- [x] Exigir exatamente uma declaração de catálogo por ID e nível 7.
- [x] Conferir estaticamente os 33 IDs no catálogo atual; nenhum ausente ou em círculo incorreto.
- [x] CI #1137 passou: compilação Android, assinatura/verificação do APK e pacote-fonte.
- [x] Confirmar CI #1150 no head atualizado: cobertura, compilação, assinatura/verificação do APK e pacote-fonte concluídos.
- [ ] Só então realizar o encerramento formal da auditoria.


- [x] Preservar a duração Instantânea de Palavra de Poder: Dor 2014, mesmo com efeito de dor que termina após salvaguarda bem-sucedida.
- [x] Adicionar assertion para impedir que o override mecânico altere o campo de duração.
- [x] Validar a assertion de duração Instantânea de Palavra de Poder: Dor na CI #1150.


## Ponto de controle — auditoria do 7º círculo 2014 (11 de dezembro de 2026)

- [x] Reconciliar o inventário: 20 magias PHB 2014 + 8 suplementares = 28 magias distintas.
- [x] Conferir os 33 IDs locais/aliases e exigir declaração única no nível 7.
- [x] Proteger classes corrigidas de Redemoinho, Coroa Estelar, Palavra de Poder: Dor e Templo dos Deuses.
- [x] Proteger a duração Instantânea de Palavra de Poder: Dor.
- [x] Validar o head da branch pela CI #1150 (run `48799723975`): APK compilado, assinatura verificada e pacote-fonte salvo.
- [ ] Integrar a branch de auditoria após a integração de sua branch-base; executar/confirmar CI no estado integrado.
- [ ] Só fechar formalmente a etapa depois da validação integrada. Não há ficha 2014 de 7º círculo identificada como sem revisão mecânica individual neste inventário.


## Proteção adicional de versão — Transformação Dracônica (FTD)

- [x] Conferir a ficha com a versão publicada de *Fizban's Treasury of Dragons*, sem usar o texto preliminar de UA.
- [x] Confirmar Ação Bônus, Concentração de 1 minuto, componente de 500 PO, cone de 18 m, 6d8 de força, Visão às Cegas de 9 m e voo de 18 m.
- [x] Acrescentar assertions específicas e limitadas ao override de Transformação Dracônica.
- [ ] Confirmar a nova CI Android no head documental/mecânico atualizado.


## Revisão mecânica — Simulacro 2014/2024 (11 de dezembro de 2026)

- [x] Conferir a ficha 2014 com a descrição oficial de *Simulacrum*.
- [x] Explicitar que a duplicata é uma criatura parcialmente real, formada de gelo/neve e do tipo **Constructo**, mantendo metade do máximo de PV e sem equipamento.
- [x] Especificar que a cópia age no turno do conjurador e obedece comandos falados; preservar as regras de não aprender, não evoluir, não recuperar espaços de magia, reparo alquímico a 100 PO por PV e destruição ao chegar a 0 PV ou ao conjurar novamente.
- [x] Adicionar assertion CI para o tipo Constructo, as exceções de estatísticas e o turno de combate.
- [x] Preservar a ficha 2024 `55-simulacro` independente, com os requisitos de conjuração e reparo durante Descanso Longo.
- [ ] Validar o head atualizado em CI Android completa.

Fonte oficial: D&D Beyond Basic Rules 2014, “Simulacrum”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Simulacrum”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** regra 2014 no commit `07ea0d8`; assertions CI no commit `47405da`. Build deste head pendente.


## Revisão mecânica — Conjurar Celestial 2014/2024 (11 de dezembro de 2026)

- [x] Conferir a ficha 2014 com a descrição oficial de *Conjure Celestial*.
- [x] Completar o desaparecimento quando a criatura chega a 0 PV ou quando a magia termina.
- [x] Registrar que o Celestial é Amigável a você e seus companheiros, rola iniciativa própria e possui turnos próprios.
- [x] Especificar comandos verbais sem custo de ação, desde que não contrariem o alinhamento; sem ordens, defende-se de criaturas hostis, mas não realiza outras ações.
- [x] Registrar que as estatísticas são fornecidas pelo Mestre e que um espaço de 9º círculo eleva o limite a ND 5.
- [x] Preservar a mecânica independente de Conjurar Celestial 2024.
- [x] Adicionar assertions CI para comandos/alinhamento e progressão de 9º círculo.
- [ ] Validar o head atualizado em CI Android completa.

Fonte oficial: D&D Beyond Basic Rules 2014, “Conjure Celestial”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Conjure Celestial”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** regra 2014 no commit `fb39bc0`; assertions CI no commit `4dd1d4c`. Build deste head pendente.


## Revisão mecânica — Miragem Arcana 2014/2024 (11 de dezembro de 2026)

- [x] Revisar o texto 2014 e explicitar que partes de terreno ilusório removidas da área da magia desaparecem imediatamente.
- [x] Diferenciar a percepção do terreno real por Visão da Verdade da permanência dos outros elementos sensoriais da ilusão.
- [x] Esclarecer que os elementos ilusórios remanescentes ainda podem ser tocados e sofrer interação física.
- [x] Preservar a ficha 2024 independente e sua redação própria.
- [x] Adicionar assertions CI para o desaparecimento imediato do terreno removido e a interação física com os elementos restantes.
- [ ] Validar o head atualizado com auditoria estática, compilação Android, assinatura e empacotamento.

Fonte oficial: D&D Beyond Basic Rules 2014, “Mirage Arcane”, https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells; D&D Beyond Basic Rules 2024, “Mirage Arcane”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** override 2014 no commit `3aaf8e0`; assertions CI no commit `881fa3e`. Build deste head pendente.


## Revisão mecânica — Ressurreição 2014/2024 (11 de dezembro de 2026)

- [x] Conferir a descrição oficial 2014 de *Resurrection*.
- [x] Acrescentar à ficha 2014 que a magia cura doenças normais e neutraliza venenos, mas não remove doenças mágicas, maldições ou efeitos semelhantes; esses efeitos continuam ativos no alvo se não forem removidos antes da ressurreição.
- [x] Preservar o requisito de alma livre e disposta, o retorno com PV completos, a penalidade –4 progressiva, a restauração de partes do corpo e o desgaste do conjurador quando o alvo está morto há um ano ou mais.
- [x] Manter Ressurreição 2024 independente, sem importar a exigência 2014 de alma livre/disposta.
- [x] Adicionar assertion CI para a ressalva das doenças mágicas e maldições na edição 2014.
- [ ] Validar o head atualizado em CI Android completa.

Fonte oficial: Wizards of the Coast, D&D Player's Basic Rules 2014, “Resurrection”, https://media.wizards.com/2014/downloads/dnd/PlayerDnDBasicRules_v0.2.pdf (página 100); D&D Beyond Basic Rules 2024, “Resurrection”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** override 2014 no commit `3abca7c`; assertion CI no commit `66b61b1`. Build deste head pendente.


### Correção de conversão — dano de retorno de Eterealidade 2014 (11 de dezembro de 2026)

- [x] Reabrir a descrição oficial e corrigir a conversão anterior que usava duas vezes a distância em metros.
- [x] Registrar a regra original como dano de força igual ao dobro do número de pés de deslocamento, aproximadamente 6,56 pontos de dano por metro.
- [x] Atualizar a assertion CI para proteger o valor correto.
- [ ] Confirmar o novo build Android, assinatura e empacotamento deste head.

Fonte oficial: D&D Beyond Basic Rules 2014, “Etherealness”: https://www.dndbeyond.com/sources/dnd/basic-rules-2014/spells.

**Estado do código:** conversão corrigida no commit `3e72bff`; assertion CI no commit `35980f8`. Build atualizado pendente.


## Revisão de redação mecânica — Teleporte 5.5e (11 de dezembro de 2026)

- [x] Reabrir a ficha `55-teletransporte` e conferir a tabela 2024 de familiaridade, os resultados de 1d100 e as consequências.
- [x] Confirmar que a camada `withCompletedSupplementMechanics` já contém os seis níveis de familiaridade, os intervalos, dano de 3d10 em Contratempo, repetição da rolagem, Área Semelhante, Fora do Alvo (2d12 milhas e direção por d8) e No Alvo.
- [x] Corrigir a restrição do objeto-alvo: ele deve ser Grande ou menor e não pode estar **segurado ou carregado** por criatura não voluntária. Removida a tradução indevida “vestido”.
- [x] Adicionar assertions CI para exigir a redação correta e bloquear a expressão antiga.
- [x] Preservar a ficha Teleporte 2014 sem alterações.
- [ ] Executar CI Android no head atualizado, com auditoria estática, APK assinado, verificação e empacotamento.

Fonte oficial: D&D Beyond Basic Rules 2024, “Teleport”, https://www.dndbeyond.com/sources/dnd/br-2024/spell-descriptions.

**Estado do código:** ajuste de regra/texto no commit `cc6c59c`; proteção CI no commit `0b8c6f3`. Build do head final pendente.


## Atualização do inventário — 7º círculo 5.5e (11 de dezembro de 2026)

A contagem anterior de 35 entradas ficou desatualizada após duas inclusões posteriores. O inventário atual contém **37 magias distintas** na edição 5.5e:

- 38 declarações estáticas `55-` e `supp-` filtradas por nível 7, reduzidas a 35 fichas após deduplicar três pares de nomes/IDs equivalentes: Bola de Fogo Adiável/Retardada, Dedo da Morte e Gaiola/Jaula de Força.
- +1 `supp-wow-laywaste` (Devastação), magia de crossover de *D&D: World of Warcraft Gameplay Expansion*, identificada como conteúdo de terceiro e não como magia padrão do D&D.
- +1 `55-palavra-de-poder-fortificar`, adicionada dinamicamente pela `level7Rules2024SpellBatch` a partir do *Player's Handbook* 2024.

A entrada dinâmica de Inverter a Gravidade reutiliza o ID/identidade `55-inverter-gravidade` e é consolidada com a declaração já existente; não representa uma magia adicional. As versões 2014 não entram nesta contagem da biblioteca 5.5e.


## Auditoria individual — 9º círculo 2014 e suplementos (11 de dezembro de 2026)

- [x] Revisar individualmente as 15 magias distintas de 9º círculo do *Player's Handbook* (2014): Projeção Astral, Sexto Sentido, Portal, Aprisionamento, Cura Completa em Massa, Chuva de Meteoros, Palavra de Poder: Matar, Muralha Prismática, Alterar Forma, Tempestade da Vingança, Parar o Tempo, Polimorfia Verdadeira, Ressurreição Verdadeira, Encarnação Fantasmagórica e Desejo.
- [x] Tratar `5e-enxame-meteoros` como alias da mesma magia de `5e-chuva-meteoros`, sem contar duas fichas.
- [x] Corrigir detalhes individuais de PHB: escola Evocação em Cura Completa em Massa; Bruxo como classe de Aprisionamento; componente por Dado de Vida e cinco modalidades de Aprisionamento; colocação prévia do diadema em Alterar Forma; água benta em Ressurreição Verdadeira; repetição do teste de Encarnação Fantasmagórica no fim do turno; e regras completas de Muralha Prismática.
- [x] Cotejar separadamente os seis registros suplementares de 9º círculo: três de *Xanathar's Guide to Everything* (Invulnerabilidade, Metamorfose em Massa e Grito Psíquico), um de *Tasha's Cauldron of Everything* (Lâmina do Desastre) e dois de *Explorer's Guide to Wildemount* (Vazio Voraz e Devastação Temporal).
- [x] Corrigir a chave de deduplicação para preservar edições `5e`/`55` separadas e registros `supp-` por livro de origem.
- [x] Adicionar assertions de regressão para escopo de edição/fonte e para as fichas de 9º círculo revisadas.
- [ ] Confirmar a CI Android completa do head desta rodada, incluindo auditoria estática, compilação, assinatura e empacotamento.
- [ ] Continuar o cotejo individual dos demais suplementos e variantes ainda sem revisão. A biblioteca permanece aberta; esta rodada não representa conclusão do projeto.


## Auditoria individual — suplementos 5.5e de 9º círculo (11 de dezembro de 2026)

- [x] Cotejar *Arcana Unleashed* (2026), produto 5.5e, separadamente do material 2014: Detonar, Visão do Passado, Invulnerabilidade, Visão das Eras Passageiras e Lamento da Banshee.
- [x] Cotejar *Forgotten Realms: Heroes of Faerûn* (2025), produto 5.5e, separadamente da ficha original de *Lâmina do Desastre* em *Tasha's Cauldron of Everything* (2020).
- [x] Registrar a diferença mecânica entre as duas impressões de *Lâmina do Desastre*: a ficha TCE mantém 4d12 por acerto; a ficha FRHOF 2025 registra 10d6 por acerto, preservando o crítico em 18–20.
- [x] Preservar duas origens para *Invulnerabilidade*: *Xanathar's Guide to Everything* (2017) e *Arcana Unleashed* (2026), ainda que compartilhem o efeito central.
- [x] Adicionar assertions de regressão para as cinco entradas AU e a entrada FRHOF.
- [ ] Cotejar individualmente as demais fichas suplementares 5.5e ainda genéricas, priorizando 7º e 8º círculos de *Arcana Unleashed*, *Forgotten Realms: Heroes of Faerûn* e *D&D Beyond Drops*.
- [ ] Manter a revisão dos suplementos 2014 separada: o inventário antigo de 7º círculo contém 28 magias distintas, sendo 20 do PHB + oito suplementares (quatro XGE e uma de cada TCE, EGW, FTD e IDRotF); revalidar cobertura/aliases antes de fechar a etapa.
- [ ] Aguardar CI Android completa do head atualizado, incluindo compilação, assinatura, verificação e empacotamento.
- [ ] Continuar o cotejo dos demais suplementos; a biblioteca permanece aberta e esta rodada não conclui o projeto.


## Auditoria individual — suplementos 5.5e de 7º e 8º círculos (11 de dezembro de 2026)

- [x] *Arcana Unleashed* (2026), 7º círculo: Aura de Evasão, Percepção Fraturada, Palavra de Poder: Dor, Recompor o Destino e Fixar; todas mantidas como registros AU, sem importar automaticamente a versão de XGE 2014.
- [x] *Arcana Unleashed* (2026), 8º círculo: Espelhos Fascinantes, Dragão Ilusório, Corpo de Ferro, Anel Relampejante e Momento de Presciência; Dragão Ilusório mantém a regra AU (6d6) separada de XGE (7d6).
- [x] *Forgotten Realms: Heroes of Faerûn* (2025): Sinostodweômero de Simbul (7º) e Estrela Sagrada de Mystra (8º), com classes, duração, alvos e efeitos próprios.
- [x] *D&D Beyond Drops* (junho de 2026): Estrela do Vazio (7º), com ataque inicial, dano retardado, cura vinculada e progressão de círculos superiores.
- [x] Adicionar assertions de regressão de IDs e mecânicas centrais de cada uma dessas treze fichas.
- [ ] Cotejar os demais suplementos ainda sem revisão individual, incluindo outras fontes de D&D Beyond Drops e suplementos futuros, sem fundir nomes iguais de livros ou edições diferentes.
- [ ] Confirmar CI Android completa no head que contém esta rodada ampliada.
- [ ] Manter a biblioteca aberta até que toda a cobertura por livro, edição, círculo, alias e revisão mecânica individual seja revalidada; esta rodada não representa conclusão do projeto.


## Cotejo individual — XGE 8º círculo e reimpressão EEPC (11 de dezembro de 2026)

- [x] Completar o registro próprio de *Elemental Evil Player's Companion* para Definhamento Horrendo de Abi-Dalzim, com ID `supp-eepc-abidalzimshorridwilting`, sem reaproveitar o ID de XGE.
- [x] Restaurar a origem do registro `supp-xge-abidalzimshorridwilting` para *Xanathar's Guide to Everything* (2017); a ficha EEPC passa a ter fonte e ID próprios.
- [x] Conferir os quatro feitiços de 8º círculo do XGE: Definhamento Horrendo de Abi-Dalzim, Dragão Ilusório, Escuridão Enlouquecedora e Fortaleza Imponente.
- [x] Manter fontes, componentes e classes específicas em cada ficha: Abi-Dalzim (Feiticeiro/Mago), Dragão Ilusório (Mago), Escuridão Enlouquecedora (Bruxo/Mago) e Fortaleza Imponente (Mago).
- [x] Conferir os componentes específicos: esponja para Abi-Dalzim, piche e mercúrio para Escuridão Enlouquecedora e diamante de 500 PO consumido para Fortaleza Imponente.
- [x] Criar registros independentes para os 43 feitiços de EEPC e suas reimpressões XGE, com IDs `supp-eepc-` e `supp-xge-` e fontes separadas.
- [ ] Cotejar individualmente os 43 pares EEPC/XGE para registrar diferenças textuais, erratas e componentes por impressão; não presumir equivalência mecânica apenas porque as magias foram reimpressas.
- [ ] Continuar a auditoria dos demais livros e entradas suplementares, reconciliando cada reimpressão por ID e origem antes de deduplicar.


## Cotejo individual — D&D Beyond Drops 2026 (11 de dezembro de 2026)

- [x] Maio/2026: Buzzing Bee, Insidious Rhythm, Leomund's Lamentable Belaborment e Sticks to Snakes.
- [x] Junho/2026: Searing Orb e Tortoise Shell; Tortoise Shell incorpora a errata de agosto.
- [x] Setembro/2026: Feign Interest, Quick Clothier, Conjure Tools e Pinky Swear.
- [x] Maio/agosto/2026: Astral Flood, incorporando a correção de agosto para os efeitos adicionais da salvaguarda e para o alcance da condição Cego.
- [x] Dezembro/2026: Bolster from Death, Chilling Fog e Conjure Vermin.
- [x] Criar overrides individuais para as 14 entradas que anteriormente só tinham descrição resumida na lista-base; preservar mês de publicação e fonte em cada ficha.
- [ ] Revalidar todas as erratas futuras dos Drops, inclusive mudanças publicadas depois desta rodada.
- [ ] Continuar o cotejo individual de suplementos fora dos Drops e separar as reimpressões EEPC/XGE restantes. A varredura identificou 33 IDs XGE estavam sendo rotulados como EEPC. O catálogo agora cria os 43 pares EEPC/XGE com fontes e IDs próprios (Abi-Dalzim já tinha declaração EEPC explícita). O cotejo linha a linha de diferenças mecânicas entre as duas publicações continua pendente.
- [ ] Continuar as revisões individuais de fontes e círculos restantes; biblioteca permanece aberta.


## Reimpressões EEPC/XGE — separação estrutural (11 de dezembro de 2026)

- [x] Confirmar a lista de 43 magias de *Elemental Evil Player's Companion* reimpressas em *Xanathar's Guide to Everything*.
- [x] Criar 42 registros derivados `supp-eepc-` a partir dos registros `supp-xge-` existentes; o par de Abi-Dalzim permanece com declaração EEPC explícita e registro XGE próprio.
- [x] Forçar a origem dos 43 IDs `supp-xge-` para *Xanathar's Guide to Everything* e gerar os 43 IDs `supp-eepc-` com origem *Elemental Evil Player's Companion*.
- [x] Cotejar os pares 16–20: Frostbite, Gust, Ice Knife, Immolation e Investiture of Flame; registrar diferenças mecânicas, redação por impressão e listas de classe, mantendo os IDs EEPC/XGE separados.
- [ ] Cotejar os 23 pares EEPC/XGE restantes lado a lado para diferenças textuais, erratas, componentes e listas de classes. O espelhamento de registros separa a origem, mas não certifica identidade mecânica entre as publicações.

## Rodada seguinte — variantes 2014 de 8º círculo e suplementos
- [x] Reabrir individualmente Antipatia/Simpatia, Clone e Controlar o Clima na ficha 2014, sem reaproveitar o texto 2024.
- [x] Completar limites, gatilhos, testes, efeitos de término e componentes materiais dessas três fichas 2014.
- [x] Reconciliar fonte e lista de classes dos seis suplementos de 8º círculo presentes no catálogo: Abi-Dalzim, Dragão Ilusório, Escuridão Enlouquecedora, Fortaleza Imponente, Estrela Negra e Ruptura da Realidade.
- [x] Completar o componente material de Escuridão Enlouquecedora e preservar a fonte EEPC de Definhamento Horrendo apesar do prefixo histórico de seu ID.
- [x] Acrescentar assertions de CI para as correções e para a separação entre PHB 2014, XGE, EEPC e EGW.
- [ ] Continuar a revisão individual das demais variantes de 2014 de 8º círculo e dos suplementos ainda não cotejados por fonte.
- [ ] Confirmar CI completa, build Android assinado e empacotamento no head desta rodada antes de solicitar integração.


## Atualização de release — EDM2.0 v2.00 (11 de dezembro de 2026)

- [x] Integrar o lote auditado de variantes 2014 e suplementos de 8º círculo.
- [x] Reconciliar o lote auditado de 9º círculo 2014 e suplementos sobre a base atual, preservando as separações por edição e fonte.
- [x] Preservar os nove blocos completos de invocação de Tasha já existentes no catálogo.
- [x] Preparar a nota de versão v2.00 e elevar versionCode para 101.
- [ ] Confirmar CI completa da release v2.00: auditoria estática, APK assinado, verificação de assinatura e empacotamento.
- [ ] Fazer cotejo mecânico lado a lado dos 43 pares EEPC/XGE; registros separados não significam regras idênticas.
- [ ] Continuar auditorias restantes de variantes e suplementos e testar os fluxos de biblioteca em dispositivo/emulador.


## Auditoria mecânica — lote alfabético 3 (12 de dezembro de 2026)

- [x] Adicionar separadamente Fundir-se à Pedra (Meld into Stone) às edições 2014 e 2024.
- [x] Adicionar Flecha Ácida de Melf 2014 e completar sua ficha 2024, preservando componentes, dano no acerto/erro e progressão.
- [x] Completar Meteoros Minúsculos de Melf e manter EEPC e XGE como registros independentes; não criar variante PHB 2024.
- [x] Corrigir Consertar/Reparar (Mending) com limites, reparo de itens mágicos e diferenças entre 2014 e 2024.
- [x] Corrigir Mensagem (Message), componentes, classes e barreiras por edição.
- [x] Adicionar assertions de CI e atualizar overlay, changelog e versão Android para v2.08 / versionCode 109.
- [ ] Confirmar execução completa da CI Android do novo commit, APK assinado, verificação de assinatura e empacotamento.
- [ ] Testar instalação e fluxos de biblioteca em dispositivo/emulador; o build automatizado não substitui esse teste.
- [ ] Continuar a sequência alfabética de auditoria após Message e manter aberta a revisão de suplementos e variantes.


## Auditoria mecânica — lote alfabético 4 (12 de dezembro de 2026)

- [x] Rechecar Chuva de Meteoros 2014 e 2024, mantendo a diferença de propagação e a redação de dano a objetos.
- [x] Adicionar Mente em Branco 2014 e 2024, ausente nas duas bibliotecas.
- [x] Corrigir Espinho Mental 2024 para truque de Evocação sem Concentração; preservar Mind Spike 2014 de XGE como 2º círculo.
- [x] Revisar Farpas Mentais TCE 2014 e adicionar a reimpressão PHB 2024 como ficha separada.
- [x] Rechecar Ilusão Menor 2014 e 2024, incluindo componentes, classes, som, imagem e ação de exame.
- [x] Atualizar assertions de regressão, nota de versão e overlay para v2.09 / versionCode 110.
- [ ] Confirmar auditoria estática, compilação do APK, assinatura, verificação e empacotamento na CI.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador; não confundir build com teste físico.
- [ ] Prosseguir com o lote alfabético seguinte após Ilusão Menor.

## Auditoria mecânica — lote alfabético 5 (12 de dezembro de 2026)

- [x] Revisar Despistar 2014/2024 e preservar os diferentes gatilhos de término da Invisibilidade e o controle da duplicata.
- [x] Completar Modificar Memória 2014/2024, incluindo vantagem em combate, interrupções, fala necessária, momento de fixação, restauração e progressão.
- [x] Corrigir Cão Fiel de Mordenkainen 2014/2024, mantendo ataque de mordida 2014 separado da salvaguarda e dano de força 2024.
- [x] Rechecar Mansão Magnífica de Mordenkainen nas duas edições, inclusive os limites e o comportamento dos servos.
- [x] Completar Mover Terra 2014/2024, com componentes e regras de alteração do terreno próprios de cada edição.
- [x] Adicionar assertions de regressão para os dez registros e criar nota de versão v2.10.
- [x] Corrigir os nomes dos artefatos Android para corresponder à versão real do aplicativo; o workflow anterior #1315 havia publicado artefatos v2.08 apesar do código v2.09.
- [ ] Confirmar CI Android completa da branch: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Testar pesquisa, filtros e detalhes das fichas em dispositivo/emulador.
- [ ] Prosseguir com a sequência alfabética após Move Earth e manter abertas as auditorias de suplementos e reimpressões EEPC/XGE.

## Auditoria mecânica — lote alfabético 6

- [x] Indetectável 2014/2024: alvos, dimensões e componentes.
- [x] Aura Mágica de Nystul 2014/2024: Aura Falsa, Máscara e diferenças de alvo.
- [x] Esfera Congelante de Otiluke 2014/2024: água, contenção, globo e progressão.
- [x] Esfera Resiliente de Otiluke 2014/2024: barreira, imunidades, movimento, escola, classes e Concentração.
- [x] Dança Irresistível de Otto 2014/2024: teste inicial e encerramento separados.
- [x] Assertions de regressão e nota v2.11 / versionCode 112.
- [ ] CI Android completa, assinatura e empacotamento.
- [ ] Testes de pesquisa, filtros e detalhes em dispositivo/emulador.
- [ ] Prosseguir para o próximo lote alfabético e manter a auditoria de suplementos/reimpressões aberta.

## Auditoria mecânica — lotes alfabéticos 7–9

- [x] Lote 7: Passwall, Pass without Trace, Phantasmal Force, Phantasmal Killer e Phantom Steed.
- [x] Lote 8: Planar Ally, Planar Binding, Plane Shift, Plant Growth e Poison Spray.
- [x] Lote 9: Polymorph, Power Word Stun, Power Word Kill, Power Word Heal e Prayer of Healing.
- [x] Inclusão da ficha 2014 ausente de Força Fantasmagórica.
- [x] Inclusão da ficha 2014 ausente de Palavra de Poder: Curar.
- [x] Inclusão da ficha 2024 ausente de Aliado Planar.
- [x] Mantidas diferenças de classe, escola, componente, alcance, teste, dano e duração entre 2014 e 2024.
- [x] Assertions de regressão atualizadas e candidata elevada para versionCode 113 / versionName 2.12.
- [ ] CI Android completa, assinatura e empacotamento.
- [ ] Testes de pesquisa, filtros e detalhes em dispositivo/emulador.
- [ ] Prosseguir com os lotes seguintes; suplementos e reimpressões continuam pendentes.

## Auditoria mecânica — lotes alfabéticos 10–12

- [x] Lote 10: Prismatic Wall, Programmed Illusion, Project Image, Protection from Energy e Protection from Evil and Good.
- [x] Lote 11: Protection from Poison, Purify Food and Drink, Regenerate, Remove Curse e Revivify.
- [x] Lote 12: Raise Dead, Rary's Telepathic Bond, Reincarnate, Resurrection e True Resurrection.
- [x] Comparação individual entre 2014 e 2024, mantendo escolas, classes, componentes, gatilhos, dano, testes, custos e durações distintos.
- [x] Assertions de regressão para 30 registros/variantes.
- [x] Candidata atualizada para versionCode 114 / versionName 2.13.
- [ ] CI Android completa e verificação dos dois artefatos v2.13.
- [ ] Testes de pesquisa, filtros e detalhes em dispositivo/emulador.
- [ ] Prosseguir com as próximas sequências alfabéticas; suplementos e reimpressões continuam pendentes.

## Auditoria mecânica — lotes alfabéticos 13–15

- [x] Lote 13: Santuário, Silêncio, Sugestão, Sono e Simulacro.
- [x] Lote 14: Semiplano, Símbolo, Sinal de Esperança, Sugestão em Massa e Sentido da Besta.
- [x] Lote 15: Servo Invisível, Salto, Sexto Sentido, Santuário Particular de Mordenkainen e Vidência.
- [x] Preservar diferenças de regras entre 2014 e 2024, sem fundir fichas.
- [x] Adicionar três helpers independentes e assertions de CI para os 30 IDs/variantes.
- [x] Preparar overlay e notas para EDM2.0 v2.14 / versionCode 115.
- [ ] Confirmar CI Android completa: auditoria estática, compilação, assinatura, verificação e empacotamento.
- [ ] Conferir os APK e projeto-fonte gerados para v2.14.
- [ ] Testar pesquisa, filtros e fichas em dispositivo/emulador.
- [ ] Prosseguir para o próximo lote alfabético; auditoria de suplementos e reimpressões continua aberta.

## Nova função — colecionar magias em caixinhas (EDM2.0 v2.15)

- [x] Tornar o modelo de magia acessível ao editor de notas.
- [x] Disponibilizar no seletor as bibliotecas 2014 e 2024, com pesquisa PT-BR/inglês, aliases e filtros por círculo.
- [x] Incluir as magias personalizadas salvas de cada edição.
- [x] Adicionar ação no editor da caixinha para selecionar ou trocar a magia.
- [x] Ao selecionar, preencher automaticamente o título com o nome da magia e o corpo com os dados e regras disponíveis.
- [x] Persistir snapshot estruturado da magia e da edição dentro da caixinha.
- [x] Pedir confirmação antes de substituir texto pessoal e preservar a imagem existente.
- [ ] Confirmar CI Android completa da v2.15: compilação, assinatura, verificação e artefatos.
- [ ] Testar visualmente o seletor, a seleção/troca, a persistência após fechar/reabrir e a compatibilidade com caixinhas antigas em dispositivo/emulador.


## Preferências de rolagem rápida — padrão inicial

- [x] Desativar por padrão os botões extras, as rolagens dentro da nota, as rolagens de dano das caixas de magia e o dano extra nas notas.
- [x] Preservar escolhas já salvas pelo usuário; o padrão `false` só vale quando a preferência ainda não existe.
- [x] Adicionar assertions no workflow para impedir que qualquer uma das quatro opções volte a iniciar ativada.
- [ ] Testar a ativação e desativação individual das quatro opções em dispositivo ou emulador.

## Correção de empacotamento — EDM2.0 v2.20

- [x] Gerar o APK e o ZIP do projeto-fonte com nomes de arquivo internos correspondentes à v2.20.
- [x] Corrigir o rótulo do artefato APK para `EDM2.0-APK-v2.20`.
- [x] Corrigir o rótulo do upload do projeto-fonte para `EDM2.0-PROJETO-FONTE-v2.20` após detectar a divergência na execução #1530.
- [x] Confirmar na CI #1532 auditoria, compilação, assinatura, verificação, empacotamento e os dois nomes dos artefatos.
- [ ] Testar rolagens nas notas, hit-testing, bônus N.DANO, exclusão de d20, histórico persistente e ativação/desativação das quatro opções em dispositivo ou emulador.


## Auditoria EEPC/XGE — lote 5 (25/43) · EDM2.0 v2.21

- [x] Cotejar Investidura do Gelo (EEPC/XGE): sem diferença mecânica identificada.
- [x] Cotejar Investidura da Pedra: registrar a primeira impressão “armas não mágicas” e aplicar a errata v1.5 para “ataques não mágicos” na ficha EEPC ativa.
- [x] Cotejar Investidura do Vento, Vórtice Aquático e Pedra Mágica: sem diferença mecânica identificada.
- [x] Preservar os cinco pares como dez registros independentes, com fonte e identificadores próprios.
- [x] Aplicar a errata EEPC v1.5 à ficha ativa de Investidura da Pedra; manter a redação da primeira impressão apenas no histórico.
- [x] Acrescentar assertions à CI para os cinco registros e para exigir a ficha EEPC corrigida por errata.
- [x] Documentar o cotejo e registrar progresso em 25/43, com 18 pares restantes.
- [ ] Confirmar CI Android v2.21: auditoria estática, compilação Gradle, assinatura, verificação e empacotamento.
- [ ] Conferir os dois artefatos EDM2.0-APK-v2.21 e EDM2.0-PROJETO-FONTE-v2.21.
- [ ] Prosseguir para o lote 6 a partir de Aperto Terrestre de Maximilian.
- [ ] Testar a biblioteca atualizada em dispositivo/emulador.


## Auditoria EEPC/XGE — lote 6 (30/43) · EDM2.0 v2.21

- [x] Cotejar Aperto Terrestre de Maximilian, Meteoros Minúsculos de Melf, Moldar Terra e Proteção Primordial: sem diferença mecânica identificada entre os dois livros.
- [x] Cotejar Pirotecnia: registrar a primeira impressão e aplicar a errata v1.5 para “chama não mágica” na ficha EEPC ativa.
- [x] Preservar os cinco pares como dez registros independentes, com origem, identificadores, classes e componentes separados.
- [x] Aplicar a errata EEPC v1.5 à ficha ativa de Pirotecnia; o clone EEPC usa o mesmo texto corrigido de XGE.
- [x] Remover overrides locais que mantinham diferenças da primeira impressão quando a errata oficial exige o texto corrigido.
- [x] Acrescentar assertions de CI para os cinco registros e para exigir a ficha EEPC corrigida por errata.
- [x] Documentar o cotejo e registrar progresso em 30/43, com 13 pares restantes.
- [ ] Confirmar CI Android v2.21: auditoria estática, compilação Gradle, assinatura, verificação e empacotamento.
- [ ] Conferir os dois artefatos EDM2.0-APK-v2.21 e EDM2.0-PROJETO-FONTE-v2.21.
- [ ] Prosseguir para o lote 7 a partir de Moldar Água.
- [ ] Testar a biblioteca atualizada em dispositivo/emulador.


## Auditoria EEPC/XGE — lote 7 (35/43) · EDM2.0 v2.21

- [x] Cotejar Moldar Água, Escrita Celeste, Enxame de Bolas de Neve de Snilloc, Esfera Tempestuosa e Estouro Trovejante.
- [x] Comparar regras, classes, componentes, tempo, alcance, duração, dano e progressão: não foram identificadas diferenças mecânicas entre EEPC e XGE.
- [x] Confirmar as listas impressas de classes do EEPC contra o mapa de classes XGE, sem incluir disponibilidade de fontes posteriores.
- [x] Adicionar assertions de CI para os cinco pares e para as listas de classes.
- [x] Documentar progresso em 35/43, com oito pares restantes.
- [ ] Confirmar CI Android v2.21 no head atualizado: auditoria estática, compilação Gradle, assinatura, verificação e empacotamento.
- [ ] Conferir os dois artefatos EDM2.0-APK-v2.21 e EDM2.0-PROJETO-FONTE-v2.21.
- [ ] Prosseguir para o lote 8: Onda de Maré, Transmutar Rocha, Esfera Vitriólica, Muralha de Areia e Muralha de Água.
- [ ] Testar a biblioteca atualizada em dispositivo/emulador.


## Auditoria EEPC/XGE — lotes 8 e 9 (43/43) · EDM2.0 v2.21

- [x] Cotejar Onda de Maré, Transmutar Rocha, Esfera Vitriólica, Muralha de Areia e Muralha de Água.
- [x] Cotejar Vento Protetor, Esfera Aquática e Redemoinho.
- [x] Manter separadas as 86 fichas, 43 EEPC e 43 XGE, com IDs e fontes próprios.
- [x] Corrigir a lista EEPC de Onda de Maré para Druida/Mago; XGE permanece Druida/Feiticeiro/Mago.
- [x] Corrigir a lista EEPC de Redemoinho para Druida/Mago; XGE permanece Druida/Feiticeiro/Mago.
- [x] Confirmar que os outros seis pares mantêm as listas de classes e regras equivalentes entre as publicações.
- [x] Adicionar assertions para os oito registros, listas XGE e diferenças de classe dos clones EEPC.
- [x] Registrar 43/43 pares cotejados; encerrar somente o escopo específico das reimpressões EEPC/XGE.
- [x] Confirmar CI Android v2.21 no head atualizado: auditoria estática, compilação Gradle, assinatura, verificação e empacotamento.
- [x] Conferir os artefatos `EDM2.0-APK-v2.21` e `EDM2.0-PROJETO-FONTE-v2.21`.
- [ ] Testar a biblioteca atualizada e a pesquisa/filtros em dispositivo/emulador.


## Correção do reconhecimento e seleção de magias — EDM2.0 v2.26

- [x] Reaplicar a identificação e os sublinhados restantes após a inserção de caixinhas, invalidando spans/caches associados ao Editable anterior.
- [x] Forçar a reindexação mesmo quando o novo texto é igual ao texto previamente reconhecido.
- [x] Reindexar a nota quando o catálogo termina de carregar e ao mudar de página.
- [x] Ao tocar em uma marcação amarela, mostrar até três candidatas ordenadas por semelhança e permitir selecionar uma delas.
- [x] Preservar a confirmação explícita antes de substituir o nome original na nota.
- [x] Confirmar auditoria estática, compilação Android, assinatura, verificação e empacotamento da v2.26 na CI #1593.
- [ ] Testar em dispositivo/emulador a persistência dos sublinhados após criar múltiplas caixinhas e a escolha entre até três sugestões.


## Aliases dos nomes de magia sem marcação — EDM2.0 v2.27
- [x] Identificar os títulos canônicos diferentes dos nomes usados na nota: Imagem Espelhada, Voar, Previsão e Prisão.
- [x] Adicionar aliases para Mirror Image, Fly, Foresight e Imprisonment no mapa central de identidade.
- [x] Preservar a distinção entre Prisão e Prisão Mental.
- [x] Adicionar assertions de CI para os quatro aliases.
- [ ] Confirmar auditoria estática, compilação Gradle, assinatura, verificação e empacotamento da v2.27.
- [ ] Testar em aparelho se Imagem Espelhada, Voar, Previsão e Prisão recebem a marcação depois de converter outras magias em caixinhas.
- [ ] Testar se as marcações de todas as magias restantes reaparecem após cada conversão e se o toque mostra até três opções.


## Ajuste pontual: Prisão sem sublinhado
- [x] Reproduzir visualmente o problema pela captura enviada: Previsão já reconhecida; Prisão ainda sem marcação.
- [x] Rastrear a chave de identidade: o editor compara o nome canônico normalizado, não o slug inglês.
- [x] Corrigir `prisao` para `aprisionamento`.
- [x] Acrescentar assertions para a função de identidade e registros canônicos 5e/5.5e.
- [ ] Confirmar CI v2.27 após o novo commit e os artefatos correspondentes.
- [ ] Instalar/testar no aparelho que “Prisão” recebe a marcação azul.

## Exportação e auditoria real por livro/fonte — 14 de dezembro de 2026

- [x] Executar o exportador Kotlin sobre os catálogos incorporados reais de D&D 5e 2014 e D&D 5.5e 2024.
- [x] Gerar ZIP com JSON independente por fonte, índices por edição e relatórios de auditoria por fonte/edição.
- [x] Executar verificador Python independente e publicar relatório JSON/Markdown como artefato da CI.
- [x] Corrigir a identidade do registro SRD de Limpar a Mente sem reutilizar o ID de Mente em Branco do PHB, nas duas edições.
- [x] Mover Animar Objetos, Animar Mortos e Convocar Montaria do ramo de catálogo 2014 para o ramo 2024, mantendo as fichas 2014 existentes e independentes.
- [x] Normalizar aliases das origens SRD 5.1 (2014) e SRD 5.2.1 (2024) no exportador e no auditor.
- [x] Adicionar testes que exigem IDs do SRD na edição correta e proíbem prefixos 2014 no catálogo 2024 e vice-versa.
- [x] Reexecutar a exportação real e auditoria independente na CI #31: 1.230 registros; 685 registros/685 IDs únicos em 5.5e; 545 registros/545 IDs únicos em 5e; zero erros estruturais e zero mistura de prefixos de edição.
- [ ] Completar e conferir a mecânica de Sussurros Dissonantes no SRD 5.2.1; única revisão editorial independente pendente.
- [ ] Manter a revisão mecânica individual das 69 magias de World of Warcraft em aberto; aprovação estrutural não equivale a aprovação editorial.
- [ ] Conferir licença e direitos de distribuição de cada fonte antes de publicar pacotes externos.
- [ ] Reexecutar auditoria depois da correção editorial de Sussurros Dissonantes.
- Relatório atualizado: [SPELL_SOURCE_EXPORT_AUDIT_2026-12-14.md](SPELL_SOURCE_EXPORT_AUDIT_2026-12-14.md).
