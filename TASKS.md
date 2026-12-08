# Quadro de continuidade

**Revisado em:** 8 de dezembro de 2026  
**Versão-base documentada:** EDM2.0 v1.96

Este quadro separa verificações já concluídas de melhorias ainda recomendadas. Não representa um issue tracker externo.

## Concluído e confirmado

- [x] Identificar o repositório ativo e a branch principal.
- [x] Identificar o projeto-base ZIP e o mecanismo de overlay.
- [x] Registrar a arquitetura observada da biblioteca de magias e do workflow Android.
- [x] Conferir o commit atual `589922639b`.
- [x] Confirmar que a execução do workflow associada ao commit atual terminou com sucesso.
- [x] Registrar o estado da versão 1.96 / versionCode 97.

## Próximas verificações recomendadas

- [ ] Fazer uma auditoria específica das magias de suplementos oficiais adicionadas recentemente, registrando livro/fonte, edição aplicável e situação de licença para cada grupo.
- [ ] Confirmar, em testes funcionais no aplicativo, pesquisa, filtros, abertura de detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Testar a deduplicação com aliases em português/inglês, nomes alternativos, acentos, pontuação e entradas personalizadas, garantindo que diferenças reais de regras entre edições não sejam apagadas.
- [ ] Verificar o APK e o ZIP do projeto-fonte produzidos pela execução CI mais recente em dispositivo/emulador.
- [ ] Planejar uma organização futura dos muitos ZIPs históricos na raiz, sem remover arquivos até confirmar qual pacote cada um representa.
- [ ] Avaliar testes automatizados de unidade para normalização, aliases e deduplicação.

## Regra de manutenção

Ao iniciar uma tarefa nova, selecionar apenas os itens relacionados. Marcar um item como concluído somente depois de verificar o resultado. Adicionar novos itens quando surgirem pendências reais e remover itens apenas quando deixarem de ser necessários, preservando o histórico importante.
