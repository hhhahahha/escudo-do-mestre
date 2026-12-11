# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 9 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão-base em `main`:** EDM2.0 v1.99 / versionCode 100  
**Atualização de conteúdo em revisão:** `fix/spell-library-content-audit-2026-12-09`  
**Último commit em `main`:** `e40008810a6f9a21bc26e47837092c74db769be6` (correção Kotlin após o PR #20)  
**PRs integrados:** [#3](https://github.com/hhhahahha/escudo-do-mestre/pull/3) · [#4](https://github.com/hhhahahha/escudo-do-mestre/pull/4) · [#5](https://github.com/hhhahahha/escudo-do-mestre/pull/5) · [#6](https://github.com/hhhahahha/escudo-do-mestre/pull/6) · [#7](https://github.com/hhhahahha/escudo-do-mestre/pull/7) · [#8](https://github.com/hhhahahha/escudo-do-mestre/pull/8) · [#9](https://github.com/hhhahahha/escudo-do-mestre/pull/9) · [#11](https://github.com/hhhahahha/escudo-do-mestre/pull/11) · [#18](https://github.com/hhhahahha/escudo-do-mestre/pull/18) · [#19](https://github.com/hhhahahha/escudo-do-mestre/pull/19) · [#20](https://github.com/hhhahahha/escudo-do-mestre/pull/20)

## Situação

A versão v1.99 está integrada à `main`. O workflow **#305** concluiu com sucesso a compilação Kotlin/Android, a verificação da assinatura e o empacotamento do APK e do projeto-fonte. A atualização editorial seguinte está isolada na branch `fix/spell-library-content-audit-2026-12-09` e aguarda integração e novo build.

Etapas confirmadas:
- Extração e auditoria do projeto.
- Configuração Gradle.
- Compilação Kotlin e construção do APK assinado.
- Verificação do APK e da assinatura.
- Empacotamento e salvamento dos artefatos.

## Biblioteca de magias

Após a deduplicação atual:
- D&D 5e (2014): **485 magias únicas**.
- D&D 5.5e (2024): **566 magias únicas**.

A atualização adiciona 15 magias oficiais de D&D Beyond Drops somente à 5.5e; substitui os 215 marcadores genéricos de classe por mapeamentos específicos; e dá regras individualizadas às 92 entradas que antes exibiam progressão genérica em níveis superiores.

Também completa os registros de *Ravenous Void* (Vazio Voraz), *Life Transference* (Transferência de Vida), *Galder's Tower* (Torre de Galder) e *Galder's Speedy Courier*, além de aplicar erratas de Xanathar a quatro magias.

A compilação passou, mas isso não equivale a teste de jogabilidade em dispositivo. Permanecem a revisão editorial magia por magia, a remoção das declarações redundantes no código e a auditoria separada do conteúdo *D&D: World of Warcraft*.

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


## Correção pós-PR #21 — 9 de dezembro de 2026

O workflow #306 (commit `4e7e3ef`) passou na etapa de auditoria estática e falhou em `compileReleaseKotlin`. A causa foi uma segunda cópia parcial/extensa do arquivo `SpellLibrary.kt`, gerando imports, propriedades e funções duplicadas. A branch `fix/spell-library-duplicate-kotlin-block-2026-12-09` remove o trecho repetido. A validação estática nessa branch encontrou exatamente uma declaração de pacote, uma definição de `LibrarySpell`, uma função de deduplicação e um componente de tela, mantendo 291 nomes e 20 regras suplementares. A validação Android desta correção ainda está pendente.


## Rodada de FRHOF — 9 de dezembro de 2026

A branch `fix/frhof-spell-mechanics-2026-12-09` amplia para **28** o total de overrides mecânicos próprios no helper: 20 de *Arcana Unleashed* e oito de *Forgotten Realms: Heroes of Faerûn*. As oito novas fichas são Manto Lunar de Alustriel, Esferas Radiantes de Elminster, Maré da Ruína, Lança Prateada de Laeral, Escudo Cacofônico, Armadura da Morte, Canto Fúnebre e Sinostodweômero de Simbul. A branch mantém as 291 equivalências PT-BR/inglês e aguarda revisão, integração e build Android.


## Correção de sintaxe do mapa de nomes — 9 de dezembro de 2026

O build #310 confirmou que a duplicação de declarações foi eliminada, mas falhou por fechamento prematuro do `mapOf` de nomes. A branch `fix/spell-catalog-map-syntax-2026-12-09` corrige o fechamento e mantém 291 equivalências, 28 overrides mecânicos e a revisão FRHOF. Ainda é necessária compilação CI.


## Fechamento de FRHOF — 9 de dezembro de 2026

A branch `fix/frhof-remaining-spells-2026-12-09` completa as 11 regras mecânicas FRHOF que faltavam. O subconjunto totaliza 19/19 entradas com regras individualizadas. O helper passa de 28 para 39 overrides (20 Arcana Unleashed + 19 FRHOF). O mapa mantém 291 pares inglês/PT-BR e a separação 2014/2024. A branch ainda aguarda revisão, integração e build Android.


## Comparação com a página de referência — suplementos de Paladino (11 de dezembro de 2026)

A página apresentada na conversa lista 47 magias e não inclui sete opções de suplementos que fazem parte da lista expandida adotada pelo projeto: **Repouso Tranquilo, Prece de Cura, Vínculo Protetor, Sudário Espiritual, Encontrar Montaria Superior, Arma Sagrada e Invocar Celestial**. Cerimônia já está presente na página. As sete opções estão incluídas na branch `fix/paladin-phb-2014-spells-2026-12-10`, elevando a lista correta a 53. A entrada “Trovoada” foi distinguida de Destruição Trovejante: Onda Trovejante não integra a lista geral de Paladino 2014.

## Conclusão da segunda auditoria — Paladino 2014 (11 de dezembro de 2026)

A conferência cruzada da lista expandida foi concluída: **53/53 magias corretas**, sem magia faltante, indevida ou duplicada dentro do escopo. A composição foi confirmada como 45 do PHB 2014, três de Xanathar e cinco do recurso opcional de Tasha. *Warding Bond* (Vínculo de Proteção) permanece corretamente atribuído ao Paladino pela opção *Additional Paladin Spells* de Tasha; *Zone of Truth* é Zona da Verdade e não deve ser confundida com *Sanctuary* (Santuário), que permanece fora da lista de Paladino. Os testes estáticos do workflow foram reforçados para proteger essa distinção.

## Atualização de 11 de dezembro de 2026 — Paladino 2014

A branch `fix/paladin-phb-2014-spells-2026-12-10` completa a lista expandida de Paladino 2014 adotada pelo catálogo: **53 magias**, distribuídas em 16 do 1º círculo, 11 do 2º, 11 do 3º, 7 do 4º e 8 do 5º. O escopo cobre a lista geral do *Player's Handbook* 2014, as três adições de *Xanathar's Guide to Everything* e as cinco opções adicionais de classe de *Tasha's Cauldron of Everything*, sem incorporar magias de juramento ou Unearthed Arcana e sem misturar os registros da edição 2024.

Foram adicionadas 16 entradas ausentes ao catálogo; seis listas de classes foram corrigidas ao longo da auditoria, incluindo as três opções de Tasha que já existiam no catálogo sem a classe Paladino; e as assertions do workflow Android foram ampliadas para conferir os 53 IDs. O lote usa a função `paladin2014SpellBatch`, que só retorna registros quando a biblioteca selecionada é `5e`.

**Estado:** commitado na branch de trabalho; ainda não integrado à `main`. A CI da pull request, a validação do APK assinado e o teste funcional em dispositivo/emulador continuam pendentes.
