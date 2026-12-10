# Quadro de continuidade

**Revisado em:** 8 de dezembro de 2026  
**Versão-base:** EDM2.0 v1.96  
**Branch de atualização:** `audit/spell-data-completion-dec-2026`

A auditoria detalhada está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído nesta branch

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Registrar a arquitetura, o workflow Android e as regras de continuidade.
- [x] Confirmar que o último build funcional da versão-base v1.96 terminou com sucesso.
- [x] Adicionar 15 magias oficiais de D&D Beyond Drops somente à biblioteca 5.5e.
- [x] Substituir 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- [x] Substituir 92 instruções genéricas de níveis superiores por progressões individualizadas.
- [x] Completar os três registros destacados nas capturas e corrigir *Galder's Speedy Courier*.
- [x] Incorporar correções de errata de Xanathar para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.

## Próximas prioridades

- [ ] Revisar classes, descrições e regras de cada magia contra as respectivas fontes oficiais; os mapeamentos e resumos ainda exigem revisão editorial individual.
- [ ] Remover 50 declarações redundantes na fonte 5e e 48 na fonte 5.5e, preservando dados completos e diferenças entre edições.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion*, separando o conteúdo crossover.
- [ ] Executar compilação CI após integração em `main`.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Verificar APK e ZIP do projeto-fonte em dispositivo ou emulador.
- [ ] Atualizar a auditoria com o resultado real da compilação e dos testes.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.


## Rodada editorial — Devastação Temporal (10 de dezembro de 2026)

- [x] Conferir a condição de reversão do envelhecimento na regra de *Time Ravage*.
- [x] Incluir as duas opções oficiais de reversão: *Desejo* ou *Restauração Maior* conjurada com espaço de 9º círculo.
- [x] Adicionar assertion no workflow para preservar a regra completa.
- [ ] Executar a validação automatizada e a compilação Android desta branch.
