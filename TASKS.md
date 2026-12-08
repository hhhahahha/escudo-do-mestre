# Quadro de continuidade

**Revisado em:** 8 de dezembro de 2026  
**Versão-base:** EDM2.0 v1.96  
**Último build confirmado em `main`:** workflow #292, sucesso  
**Último merge documentado em `main`:** `9a39e93dc86696707e7c93c3e4c68266db65af98`

A auditoria detalhada está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído e validado

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Adicionar 15 magias oficiais de D&D Beyond Drops somente à biblioteca 5.5e.
- [x] Substituir 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- [x] Substituir 92 instruções genéricas de níveis superiores por progressões individualizadas.
- [x] Completar os registros de *Ravenous Void*, *Life Transference*, *Galder's Tower* e *Galder's Speedy Courier*.
- [x] Incorporar erratas de Xanathar para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.
- [x] Integrar as correções iniciais em `main` pelo PR #3.
- [x] Integrar o primeiro lote de regras e fontes de magias por meio do PR #4.
- [x] Compilar o APK após o PR #4 no workflow #289.
- [x] Integrar o segundo lote de regras por meio do PR #5.
- [x] Confirmar o build #290 após o PR #5.
- [x] Compilar o APK assinado e verificar a assinatura no workflow #288.
- [x] Gerar e salvar os artefatos APK e projeto-fonte.

## Em andamento — revisão editorial

- Lote 1: 17 regras mecânicas detalhadas e fontes corrigidas para EEPC.
- Lote 2: mais 11 regras mecânicas detalhadas; oito fontes corrigidas para EEPC.
- A auditoria corrigida partiu de 89 pendências reais no subconjunto `supp-xge-`.
- Lotes 1 a 4 preencheram 47 campos mecânicos que estavam vazios; lotes 3 e 5 também ampliaram dois registros com nota parcial.
- Branch `spell-mechanics-batch-05`: dez novas fichas com mecânicas detalhadas e ampliação de Escrita Celeste; a varredura atual identifica 32 pendências restantes. Aguardar PR e compilação.

## Próximas prioridades

- [ ] Revisar individualmente classes, descrições e regras resumidas de cada magia contra as fontes oficiais.
- [ ] Remover 50 declarações redundantes na fonte 5e e 48 na fonte 5.5e, preservando dados completos e diferenças entre edições.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion*, separando o conteúdo crossover.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em dispositivo ou emulador.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.
