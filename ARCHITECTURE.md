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

## Biblioteca oficial em pacotes — primeira camada em desenvolvimento

**Estado:** leitor/instalador de pacotes implementado na candidata v2.29; ainda não há pacote publicado nem URL pública de manifesto. A especificação operacional está em [SPELL_PACKAGE_FORMAT.md](SPELL_PACKAGE_FORMAT.md).

O arquivo `overlay/OfficialSpellPackage.kt` define o formato e o armazenamento de pacotes oficiais:

- Manifesto com edição, versão do pacote, versão do esquema, quantidade de registros, tamanho comprimido, SHA-256 e URL HTTPS do catálogo GZIP/JSON.
- Download em `Dispatchers.IO`, limites de tamanho, validação de HTTPS e verificação SHA-256 antes de descompactar.
- Validação do número de registros, IDs não vazios e únicos, ausência de entradas personalizadas e separação dos IDs exclusivos 2014/2024.
- Armazenamento privado em `filesDir/official_spell_packages/`, por edição e versão.
- Ativação por ponteiro `active.json` gravado com `AtomicFile`; uma versão só passa a ser ativa após download e validação integral.
- Leitura offline do pacote instalado por `baseSpellCatalog`, com fallback para o catálogo embutido quando o pacote está ausente ou inválido.
- Remoção limitada ao diretório do pacote oficial e invalidação do cache. As preferências `custom_spells_5e` e `custom_spells_55e` não são lidas nem alteradas pelo gerenciador.

**Limite desta primeira camada:** o catálogo continua embutido no APK como fallback e ainda não existe exportador/release de pacotes, manifesto hospedado, ação de download na interface ou fluxo de remoção visível. Não anunciar a biblioteca como baixável até publicar os arquivos, ligar o endereço do manifesto à interface e validar todo o ciclo em dispositivo.

O próximo passo é gerar os pacotes a partir do catálogo resolvido, publicar um manifesto por edição e acrescentar ações de baixar, verificar atualização e remover. Começar pela edição 5.5e; manter 2014 independente.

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
