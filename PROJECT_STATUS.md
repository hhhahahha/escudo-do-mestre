# Estado atual do projeto — Escudo do Mestre

**Última revisão:** 8 de dezembro de 2026  
**Repositório:** [hhhahahha/escudo-do-mestre](https://github.com/hhhahahha/escudo-do-mestre)  
**Branch principal:** `main`  
**Versão-base:** EDM2.0 v1.96 / versionCode 97  
**Branch com correções:** `audit/spell-data-completion-dec-2026`

## Situação

A versão-base v1.96 teve compilação CI bem-sucedida antes desta atualização. As alterações atuais estão isoladas em uma branch para revisão e ainda não têm resultado de compilação confirmado.

## Biblioteca de magias nesta branch

Após a deduplicação atual:
- D&D 5e (2014): **485 magias únicas**.
- D&D 5.5e (2024): **566 magias únicas**.

A branch adiciona 15 magias oficiais de D&D Beyond Drops à 5.5e; substitui 215 marcadores genéricos de classe por mapeamentos específicos; e substitui 92 instruções genéricas de níveis superiores por regras individualizadas.

Também completa os registros de *Ravenous Void* (Vazio Voraz), *Life Transference* (Transferência de Vida), *Galder's Tower* (Torre de Galder) e *Galder's Speedy Courier*, além de aplicar erratas a quatro magias de Xanathar.

A contagem ainda não significa que todos os suplementos foram integralmente auditados. Permanecem a revisão editorial magia por magia, a limpeza das declarações redundantes no código e a análise separada de *D&D: World of Warcraft Gameplay Expansion*.

## Arquitetura de atualização

A raiz do repositório não é a árvore Android extraída. O workflow usa `EDM2.0.zip` como projeto-base e aplica as alterações persistentes de `overlay/`.

Arquivos centrais:
- `EDM2.0.zip`: projeto-base utilizado na compilação.
- `overlay/SpellLibrary.kt`: fonte canônica da biblioteca.
- `overlay/spell-libraries.patch`: integração da tela na `MainActivity.kt`.
- `overlay/apply-update.sh`: aplica o patch e substitui os arquivos overlay.
- `.github/workflows/android.yml`: validação, compilação, assinatura e geração dos artefatos.

O workflow dispara por push em `main` ou manualmente. Push somente na branch de auditoria não aciona o build.

## Próxima etapa

Abrir PR da branch de correção para `main`, integrar após revisão, e acompanhar a compilação CI real. Não declarar APK validado antes de o workflow concluir com sucesso. Não declarar teste em dispositivo físico quando apenas CI tiver sido executado.
