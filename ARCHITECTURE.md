# Arquitetura do Escudo do Mestre

## Visão geral

O Escudo do Mestre é um aplicativo Android de apoio a mestres de RPG. O repositório mantém um pacote-fonte Android usado como base e um overlay versionado que injeta as atualizações antes da compilação.

A implementação observada utiliza Kotlin, Jetpack Compose e componentes Android. O pacote Kotlin identificado é `br.com.escudodomestre`.

## Organização do repositório

### Raiz
- `EDM2.0.zip`: pacote-fonte-base que o workflow descompacta para compilar.
- `EDM2.0.zip` é o único pacote-fonte mantido na raiz. Pacotes ZIP de versões anteriores foram removidos da árvore atual por organização; permanecem recuperáveis no histórico do Git.
- `README.md`: entrada da documentação.

### `overlay/`
- `SpellLibrary.kt`: biblioteca de magias aplicada ao projeto extraído.
- `spell-libraries.patch`: patch de integração da interface de bibliotecas em `MainActivity.kt`.
- `apply-update.sh`: script responsável por aplicar as alterações do overlay e sincronizar alguns dados de versão.
- `release-notes-vX.YY.txt`: notas incrementais de versões.
- `SRD_ATTRIBUTION.txt`: atribuição dos materiais SRD usados.
  
### `.github/workflows/`
- `android.yml`: pipeline automatizado de auditoria, compilação e empacotamento.

## Componentes do aplicativo

O workflow aponta para os seguintes arquivos do projeto Android extraído:

- `app/src/main/java/br/com/escudodomestre/MainActivity.kt`: tela principal, navegação e integração da biblioteca.
- `app/src/main/java/br/com/escudodomestre/SpellLibrary.kt`: tela, modelo de dados e catálogos de magias.
- `app/build.gradle.kts`: versão e configuração de build do aplicativo.
- `app/src/main/AndroidManifest.xml`: declaração dos componentes Android.
- Classes `NoteWidget*`: widgets de notas.
- Recursos XML em `app/src/main/res`: layouts e configurações de widgets.

O workflow também verifica integrações com Firebase Authentication e Firestore. Não assumir detalhes adicionais do backend sem inspecionar o código-fonte atual.

## Biblioteca de magias

O arquivo `overlay/SpellLibrary.kt` declara o modelo `LibrarySpell`, com campos para:
- Identidade, nome, nível, escola e fonte.
- Tempo de conjuração, alcance, componentes e duração.
- Classes e descrição.
- Área de efeito, dano/cura, teste de resistência e ataque.
- Mecânicas e efeitos em níveis superiores.
- Marcação de entradas personalizadas.

O arquivo também contém:
- Normalização de nomes para comparação.
- Mapa de aliases de identidade para reconhecer nomes alternativos.
- Cache dos catálogos por edição.
- Rotinas de deduplicação.
- Catálogos e armazenamento personalizados separados por edição, incluindo identificadores `custom_spells_5e` e `custom_spells_55e`.

A interface oferece bibliotecas distintas para D&D 5e e D&D 5.5e. Manter essa separação: nomes semelhantes não significam necessariamente que uma magia tenha regras idênticas nas duas edições.

## Evolução prevista — biblioteca opcional e atualizável

**Estado: proposta registrada; ainda não implementada no aplicativo.**

A biblioteca oficial deverá deixar de fazer parte do código Kotlin empacotado no APK e passar a ser distribuída como pacote de dados versionado. A direção recomendada é:

- Manter no APK o modelo, a interface, a pesquisa, os filtros e o leitor de catálogo, sem incorporar todas as fichas como código.
- Publicar pacotes independentes por edição, começando pela 5.5e. O catálogo de 2014 permanece separado.
- Armazenar o pacote compactado no armazenamento privado do aplicativo e lê-lo por fluxo, descompactando durante a leitura para evitar manter uma segunda cópia permanente.
- Exibir ações claras para baixar, verificar atualização e remover a biblioteca. Depois do primeiro download, a consulta deve funcionar offline.
- Publicar um manifesto pequeno com edição, versão do pacote, versão do esquema, tamanho, URL e hash SHA-256.
- Validar o hash e o conteúdo antes de ativar uma atualização; substituir o arquivo de forma atômica e manter a versão anterior caso o download ou a validação falhe.
- Manter as magias personalizadas em armazenamento separado, preservando-as durante download, atualização e remoção do catálogo oficial.
- Ao remover o pacote oficial, limpar também o cache derivado daquela edição, sem apagar os registros personalizados.

Para a primeira implementação, preferir download integral do pacote da edição (em vez de atualização diferencial), por ser mais simples de validar e recuperar. A hospedagem final — por exemplo, GitHub Releases ou Firebase Storage — deve ser escolhida após conferir o custo, a estabilidade e as permissões já disponíveis no projeto.

A compactação reduz o espaço ocupado pelo catálogo baixado, mas não torna o pacote automaticamente atualizável: o leitor, o manifesto, a validação, a persistência, o fluxo de atualização e a recuperação de falhas também precisam ser implementados.
 
## Fluxo de atualização e compilação

1. O GitHub Actions faz checkout da branch `main`.
2. O workflow extrai `EDM2.0.zip` para um diretório temporário.
3. `overlay/apply-update.sh` aplica `spell-libraries.patch` quando necessário e copia `overlay/SpellLibrary.kt` para o local da biblioteca no projeto extraído.
4. O script também preserva a atribuição SRD, acrescenta notas incrementais ainda ausentes e sincroniza `versionCode`/ `versionName` no Gradle.
5. O workflow verifica arquivos, funções, marcadores de catálogo, XMLs e widgets.
6. O Gradle compila o APK de release; o workflow verifica a assinatura e publica o APK e o projeto-fonte como artefatos da execução.

## Pontos de atenção arquitetural

- O overlay é parte do código-fonte do processo de atualização. Não removê-lo nem contorná-lo sem uma migração deliberada.
- Alterações em `MainActivity.kt` precisam considerar o patch e o arquivo-base dentro de `EDM2.0.zip`.
- Alterações de biblioteca devem ser feitas na fonte canônica `overlay/SpellLibrary.kt`, e não apenas em uma cópia temporária.
- Alterações de versão podem exigir sincronização entre `apply-update.sh`, notas de versão, `app/build.gradle.kts` do projeto-base e verificações do workflow.
- O workflow verifica presença e estrutura de dados; isso não substitui testes visuais e funcionais em dispositivo Android.
