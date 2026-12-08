# Quadro de continuidade

**Revisado em:** 8 de dezembro de 2026  
**Versão-base documentada:** EDM2.0 v1.96

Este quadro separa verificações concluídas de trabalho ainda pendente. A auditoria detalhada das magias está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído e confirmado

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Registrar a arquitetura, o workflow Android e as regras permanentes para assistentes de IA.
- [x] Confirmar que o último commit funcional v1.96 concluiu a compilação com sucesso.
- [x] Contar o catálogo estático após a deduplicação atual: 485 magias 5e e 551 magias 5.5e.
- [x] Identificar os grupos de duplicatas ocultados em tempo de execução: 50 grupos na 5e e 47 na 5.5e.
- [x] Identificar e incorporar as 15 magias oficiais de D&D Beyond Drops à biblioteca 5.5e.\n- [x] Substituir 215 placeholders de classes por listas específicas por suplemento.\n- [x] Substituir 92 instruções genéricas de níveis superiores por progressões verificadas.

## Próximas prioridades

- [ ] Adicionar as 15 magias de D&D Beyond Drops à biblioteca 5.5e, com resumo mecânico original em português e fonte rastreável.
- [ ] Remover as declarações redundantes na fonte Kotlin: 50 declarações excedentes na 5e e 48 na 5.5e, preservando os dados mecânicos mais completos e as diferenças entre edições.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion* e decidir a separação do catálogo crossover antes de incorporá-las.
- [ ] Verificar aliases, acentos, títulos em português/inglês e diferenças de regras entre 2014 e 2024 com testes automatizados.
- [ ] Testar pesquisa, filtros, abertura de detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Verificar o APK e o ZIP do projeto-fonte em dispositivo ou emulador após as mudanças.
- [ ] Planejar a organização dos ZIPs históricos sem removê-los até confirmar a função de cada pacote.

## Regra de manutenção

Selecionar apenas tarefas relacionadas à próxima mudança. Marcar como concluído somente após validar o resultado. Atualizar este quadro e `SPELL_AUDIT.md` quando a auditoria ou os catálogos mudarem. Não declarar a biblioteca completa enquanto ainda houver fontes oficiais pendentes.
