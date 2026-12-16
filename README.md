# Escudo do Mestre

Aplicativo Android de apoio para mestres de RPG.

## Documentação do projeto

Leia estes documentos antes de iniciar qualquer alteração:

- [Estado atual do projeto](PROJECT_STATUS.md)
- [Auditoria e contagem de magias](SPELL_AUDIT.md)
- [Auditoria da lista de Paladino 2014](PALADIN_2014_AUDIT.md)
- [Auditoria das magias de World of Warcraft](WOW_SPELL_AUDIT.md)
- [Controles individuais das bibliotecas de magia](SPELL_LIBRARY_TOGGLES.md)
- [Arquitetura e fluxo de atualização](ARCHITECTURE.md)
- [Decisões técnicas e regras permanentes](DECISIONS.md)
- [Instruções para assistentes de IA](AI_INSTRUCTIONS.md)
- [Quadro de continuidade e pendências](TASKS.md)
- [Histórico de versões](CHANGELOG.md)

## Compilação

O workflow oficial está em [.github/workflows/android.yml](.github/workflows/android.yml). Ele extrai o projeto-base EDM2.0.zip, aplica as alterações de overlay/, executa as verificações e compila o APK de release.

A fonte de continuidade das bibliotecas de magias está em overlay/SpellLibrary.kt. Consulte a documentação antes de alterar o projeto-base ou o overlay.

## Versão documentada

EDM2.0 v2.39 — versionCode 142 (versão principal; bibliotecas ativáveis individualmente por livro e suplemento; CI e teste em Android físico aprovados).
