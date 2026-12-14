# Formato e ciclo de vida dos pacotes oficiais de magia

**Estado:** leitor, instalador e controles de gerenciamento em Configurações implementados em `overlay/OfficialSpellPackage.kt` e `overlay/SpellLibrary.kt`. O pacote D&D 5.5e v1.0.0 já está publicado na `main`; o pacote 2014 ainda não foi publicado.

## Objetivo

Separar o conteúdo oficial de magias do APK, mantendo no aplicativo o modelo `LibrarySpell`, o leitor, a pesquisa, os filtros, a renderização, as regras e o armazenamento das magias personalizadas.

A primeira distribuição será para D&D 5.5e (2024). D&D 5e (2014) será publicada em pacote próprio, sem misturar os registros das duas edições.

## Estrutura do pacote

Cada edição terá um manifesto JSON e um catálogo compactado em GZIP. O conteúdo descompactado é um array JSON de objetos compatíveis com `LibrarySpell`.

Exemplo ilustrativo de manifesto, não publicado nem apontando para um download real:

```json
{
  "edition": "5.5e",
  "version": "1.0.0",
  "schemaVersion": 1,
  "recordCount": 567,
  "compressedBytes": 123456,
  "sha256": "0000000000000000000000000000000000000000000000000000000000000000",
  "packageUrl": "https://downloads.example.invalid/spells/5.5e/1.0.0/catalog.json.gz"
}
```

Os valores de tamanho, hash, contagem, versão e URL acima são apenas exemplos. Um manifesto publicado deve conter os valores medidos do pacote real.

### Campos obrigatórios

| Campo | Regra |
|---|---|
| `edition` | `5e` ou `5.5e`; deve coincidir com a edição solicitada |
| `version` | Identificador curto de versão, limitado a letras, números, ponto, hífen e sublinhado |
| `schemaVersion` | Versão do esquema suportada pelo aplicativo; atualmente 1 |
| `recordCount` | Quantidade exata de registros no JSON descompactado |
| `compressedBytes` | Tamanho exato do arquivo GZIP baixado |
| `sha256` | SHA-256 hexadecimal de 64 caracteres calculado sobre os bytes compactados |
| `packageUrl` | URL HTTPS do catálogo GZIP |

O SHA-256 é calculado sobre o arquivo `catalog.json.gz`, antes de descompactá-lo. A versão do esquema é separada da versão editorial do pacote: mudanças incompatíveis na estrutura exigem um novo `schemaVersion`.

## Validação antes da ativação

O instalador deve rejeitar o pacote quando:

- A URL, edição, versão, esquema, tamanho, hash ou quantidade de registros for inválida.
- O download não terminar com sucesso ou exceder os limites de tamanho.
- O hash dos bytes compactados não corresponder ao manifesto.
- O conteúdo GZIP/JSON não puder ser lido.
- A contagem de registros for diferente de `recordCount`.
- Houver ID vazio ou repetido, registro marcado como personalizado ou ID de outra edição.
- O esquema não for suportado pela versão instalada do aplicativo.

Limites iniciais no leitor: manifesto até 256 KiB, pacote compactado até 64 MiB e conteúdo descompactado até 128 MiB. Esses limites poderão ser elevados por uma mudança deliberada de implementação e testes.

## Armazenamento local

Os pacotes são guardados no armazenamento privado do aplicativo:

```text
filesDir/
  official_spell_packages/
    55e/
      1.0.0/
        manifest.json
        catalog.json.gz
      active.json
    5e/
      1.0.0/
        manifest.json
        catalog.json.gz
      active.json
```

Cada edição tem diretório e ponteiro ativo independentes. O ponteiro identifica a versão e o hash que foram validados.

## Atualização transacional

1. Baixar o manifesto por HTTPS.
2. Validar a edição, o esquema e os metadados.
3. Baixar o GZIP e validar tamanho e SHA-256.
4. Descompactar e validar todo o catálogo, inclusive IDs e edição.
5. Gravar o conteúdo e o manifesto no diretório da nova versão.
6. Somente depois de tudo validado, substituir `active.json` com `AtomicFile`.
7. Invalidar o cache do catálogo da edição para a próxima leitura.

Se o download ou a validação falhar, o ponteiro ativo não muda e a versão anteriormente instalada continua disponível. Uma versão já ativa não pode ser reutilizada com um hash diferente.

## Integração com as magias personalizadas

Os pacotes oficiais não contêm registros `custom=true`. As magias personalizadas continuam nos armazenamentos existentes:

- `custom_spells_5e`
- `custom_spells_55e`

A leitura combina o catálogo oficial da edição com as magias personalizadas desse mesmo armazenamento. Instalar, atualizar ou remover um pacote oficial não pode apagar, sobrescrever ou migrar as magias personalizadas.

Ao remover um pacote oficial, o aplicativo remove apenas os arquivos oficiais da edição e invalida o cache correspondente. O armazenamento personalizado permanece intacto.

## Endereços dos manifestos

A interface consulta estes endereços HTTPS, conforme a edição selecionada:

- D&D 5.5e: `https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/55e/manifest.json`
- D&D 5e 2014: `https://raw.githubusercontent.com/hhhahahha/escudo-do-mestre/main/packages/spells/5e/manifest.json`

O manifesto D&D 5.5e v1.0.0 e o catálogo compactado já estão publicados na `main`. O pacote contém 338 registros do catálogo atual com origem SRD 5.2.1, 346.181 bytes compactados e SHA-256 `0586fbae6961be8b45a84040559ddab9267887fc86c333f3272cb2b889c6c472`. O manifesto aponta para `packages/spells/55e/1.0.0/catalog.json.gz`. O manifesto 2014 ainda não foi publicado. O catálogo embutido continua funcionando como fallback.

## Estado de implementação

<badge>Leitor e instalador em desenvolvimento</badge>

Implementado na branch `feat/official-spell-packages-2026-12-14`:

- Modelo do manifesto e ponteiro local por edição.
- Leitura offline e validação de GZIP/JSON, esquema, contagem, IDs e edição.
- Download HTTPS em segundo plano com limites de tamanho e SHA-256.
- Verificação de atualizações consultando somente o manifesto por edição.
- Controles de interface para baixar/instalar, verificar atualizações e remover, com estados de operação e mensagens de indisponibilidade.
- Confirmação de remoção, invalidação do catálogo atual e preservação do armazenamento personalizado.
- Ativação atômica depois de validar o pacote completo.
- Remoção limitada aos dados oficiais e invalidação do cache.
- Fallback para o catálogo embutido quando ainda não há pacote válido.

Ainda pendente:

- Exportador que produza o catálogo JSON/GZIP diretamente do catálogo auditado.
- Gerar um exportador repetível para reconstruir o pacote diretamente do catálogo auditado (a v1.0.0 foi exportada a partir da branch validada).
- Testar download/instalação, atualização, rollback, remoção, modo offline e preservação de magias personalizadas em dispositivo/emulador.
- Auditar a cobertura integral do SRD 5.2.1 e identificar qualquer magia ausente; os 338 registros publicados refletem o catálogo SRD atual, não uma garantia de cobertura completa.
- Gerar o pacote 2014 em diretório independente, sem misturar IDs ou registros 2024.
- Testes funcionais em aparelho/emulador, incluindo falha de rede, interrupção, hash incorreto, esquema desconhecido, atualização, remoção e preservação de magias personalizadas.

Até que essas etapas terminem, a biblioteca oficial ainda é fornecida pelo catálogo embutido no APK. O leitor de pacotes sozinho não disponibiliza um botão de download ao usuário.
