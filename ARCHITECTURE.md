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
- `OfficialSpellPackage.kt`: leitor e instalador atômico de pacotes oficiais, aplicado ao projeto extraído.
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

## Bibliotecas oficiais opcionais — pacotes ZIP

**Candidata:** EDM2.0 v2.39. A base é a `main` com as correções da v2.38; esta integração não substitui nem retrocede os patches de estabilidade.

- A Biblioteca e o seletor de magias usam apenas os pacotes oficiais instalados para a edição escolhida e as magias personalizadas locais. O catálogo embutido deixa de ser fallback de runtime.
- Novas publicações usam schema 2 em ZIP, contendo somente `catalog.json`. O leitor mantém compatibilidade com schema 1/GZIP para instalações antigas.
- Cada livro/suplemento continua independente dentro da edição. Índices, manifestos, IDs, edição, quantidade de registros, tamanho e SHA-256 são validados.
- A instalação ativa uma versão somente depois da validação e da gravação atômica. Atualização e remoção afetam somente o pacote selecionado; magias personalizadas ficam em armazenamento separado.
- R8 é habilitado após a retirada das referências de runtime ao catálogo estático. A CI verifica se um identificador exclusivo do catálogo ainda aparece no DEX do APK.
- O gerador ZIP é determinístico. A migração do SRD 5.2.1 mantém o GZIP legado e prepara a versão ZIP 1.0.1.
- Não publicar livros ou suplementos comerciais sem confirmar os direitos de redistribuição. A auditoria estrutural não substitui revisão editorial nem autorização de licença.

A aprovação da candidata depende dos testes Python, da CI Android, da verificação do DEX e de testes em aparelho cobrindo instalação, leitura offline, atualização, remoção e preservação de dados personalizados.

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
