# Decisões técnicas e regras permanentes

Estas decisões preservam a continuidade entre conversas e sessões de desenvolvimento. Uma mudança nelas deve ser deliberada e documentada.

## Fonte oficial do projeto

- Repositório canônico: `hhhahahha/escudo-do-mestre`.
- Branch de referência: `main`.
- O repositório privado `hhhahahha/Escudo-do-mestre-` contém um pacote antigo v1.45 corrigido e não é a fonte ativa identificada nesta revisão.
- Consultar sempre o estado atual do repositório antes de editar arquivos; não assumir que uma cópia local ou um ZIP antigo é a versão mais recente.

## Projeto-base e overlay

- `EDM2.0.zip` é o projeto-base que o workflow extrai.
- `overlay/SpellLibrary.kt`, `overlay/spell-libraries.patch` e `overlay/apply-update.sh` são partes fundamentais do processo de atualização.
- Alterações precisam sobreviver a uma nova execução do workflow. Não implementar uma mudança apenas em um diretório temporário ou em um APK/ZIP de saída.
- Manter apenas `EDM2.0.zip` como pacote-fonte na raiz. Pacotes históricos de versões anteriores devem ser recuperados pelo histórico do Git quando necessário, em vez de permanecerem como cópias soltas no diretório ativo.

## Bibliotecas 5e e 5.5e

- Manter os catálogos D&D 5e e D&D 5.5e separados.
- Não considerar duas magias duplicadas apenas por terem nomes iguais ou parecidos; comparar identidade, edição e regras.
- Ao deduplicar, considerar nomes em português, nomes originais, grafias alternativas e aliases já mapeados.
- Reimpressões de fontes diferentes só podem compartilhar uma entrada visível quando a auditoria confirmar identidade integral de regras e acesso; preservar todas as atribuições de fonte. Se houver diferença mecânica ou de classes, manter as entradas separadas.
- Preservar a entrada com os dados mecânicos mais completos. Não descartar alcance, componentes, duração, classes, descrição, área, dano/cura, teste, ataque, mecânicas ou efeitos em níveis superiores.
- Preservar as magias adicionais e entradas personalizadas; não substituir o catálogo inteiro por uma lista menor.
- Manter o armazenamento personalizado de cada edição independente.
- A futura migração para pacotes oficiais não pode alterar nem limpar os armazenamentos `custom_spells_5e` e `custom_spells_55e`; a precedência da biblioteca oficial e a união com magias personalizadas devem ser explícitas.
- Antes de adicionar uma magia, pesquisar primeiro no catálogo da edição, nos aliases e nas entradas personalizadas para evitar duplicação.

## Fontes, direitos e atribuição

- A atribuição SRD está em `overlay/SRD_ATTRIBUTION.txt` e deve ser preservada.
- As notas da v1.96 delimitam a auditoria de completude aos SRDs 5.1 e 5.2.1.
- Magias ou material de suplementos fora dos SRDs exigem verificação da origem, da licença e do que pode ser reproduzido. Não copiar texto protegido integralmente sem autorização/licença adequada; preferir resumos originais e registrar a fonte.
- Não declarar que todo o conteúdo oficial foi coberto sem uma auditoria documentada que sustente essa conclusão.

## Versionamento e compilação

- A versão Android precisa manter coerência entre as notas, `apply-update.sh`, `versionCode`, `versionName` e as verificações do workflow.
- O pipeline oficial é `.github/workflows/android.yml`.
- O segredo de assinatura `ANDROID_SIGNING_BUNDLE` deve permanecer apenas nos GitHub Actions Secrets. Nunca solicitar, imprimir, registrar ou incluir senhas/keystores nos documentos ou commits.
- Uma compilação CI bem-sucedida confirma o processo automatizado daquela revisão, mas não substitui testes de uso em dispositivo.

## Processo de desenvolvimento

- Preferir alterações pequenas, isoladas e fáceis de revisar.
- Para mudanças de código, preferir branch de trabalho e Pull Request quando isso não atrapalhar o fluxo combinado.
- Não executar duas tarefas simultâneas que alterem os mesmos arquivos.
- Não apagar ou reformatar arquivos grandes como `SpellLibrary.kt` sem necessidade concreta.
- Atualizar documentação e notas na mesma entrega quando houver mudança de versão, comportamento ou estrutura.

## Distribuição futura da biblioteca oficial

- A biblioteca oficial deverá ser um pacote de dados independente do APK, compactado e baixável sob demanda, começando pela edição 5.5e.
- O usuário deve poder baixar, atualizar e remover o pacote; depois do download, a consulta deve funcionar offline.
- A remoção do pacote oficial não pode apagar magias personalizadas, que permanecem em armazenamento separado.
- O pacote deve ter versão e hash SHA-256 verificável, e uma atualização só pode substituir a versão ativa depois de validada.
- Até a implementação e os testes dessa migração, o catálogo continua embutido no Kotlin; a proposta não deve ser descrita como funcionalidade já disponível.
