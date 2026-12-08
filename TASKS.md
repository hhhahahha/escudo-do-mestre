# Quadro de continuidade

**Revisado em:** 8 de dezembro de 2026  
**Versão-base:** EDM2.0 v1.96  
**Último build em `main`:** workflow #288, sucesso  
**Último commit documentado em `main`:** `c3259c33e77acf0812b2965bdf785128593dd2de`

A auditoria detalhada está em [SPELL_AUDIT.md](SPELL_AUDIT.md).

## Concluído e validado

- [x] Identificar o repositório ativo, a branch principal, o projeto-base ZIP e o mecanismo de overlay.
- [x] Adicionar 15 magias oficiais de D&D Beyond Drops somente à biblioteca 5.5e.
- [x] Substituir 215 marcadores provisórios de classe por mapeamentos específicos de magia e suplemento.
- [x] Substituir 92 instruções genéricas de níveis superiores por progressões individualizadas.
- [x] Completar os registros de *Ravenous Void*, *Life Transference*, *Galder's Tower* e *Galder's Speedy Courier*.
- [x] Incorporar erratas de Xanathar para *Healing Spirit*, *Holy Weapon*, *Life Transference* e *Mind Spike*.
- [x] Integrar as mudanças em `main` pelo PR #3.
- [x] Compilar o APK assinado e verificar a assinatura no workflow #288.
- [x] Gerar e salvar os artefatos APK e projeto-fonte.

## Em andamento — revisão editorial

- Branch `spell-metadata-xge-rules-batch-01`: 17 magias de *Elemental Evil Player's Companion* (EEPC) receberam resumos mecânicos detalhados e correção de fonte; faltam 46 das 63 entradas inicialmente identificadas. O lote aguarda revisão/compilação antes de ser considerado validado.

## Próximas prioridades

- [ ] Revisar individualmente classes, descrições e regras resumidas de cada magia contra as fontes oficiais.
- [ ] Remover 50 declarações redundantes na fonte 5e e 48 na fonte 5.5e, preservando dados completos e diferenças entre edições.
- [ ] Auditar as 60+ magias anunciadas em *D&D: World of Warcraft Gameplay Expansion*, separando o conteúdo crossover.
- [ ] Testar pesquisa, filtros, detalhes, rolagem e persistência de magias personalizadas nas duas edições.
- [ ] Instalar e testar o APK em dispositivo ou emulador.

## Regra de manutenção

Marcar uma tarefa como concluída somente depois de validar o resultado. Não declarar a biblioteca completa enquanto houver fontes oficiais pendentes ou conteúdo não revisado.
