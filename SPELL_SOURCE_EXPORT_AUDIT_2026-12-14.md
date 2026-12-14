# Auditoria real de exportação por fonte — 14/12/2026

## Resultado da exportação

A execução de CI #15 executou writeAuditedSpellSourceJsonZip sobre o catálogo Kotlin real, nas duas edições, e publicou o relatório por fonte.

- Total: **1.230 registros em 60 fontes**.
- D&D 5.5e (2024): **682 registros em 37 fontes**; 34 fontes aprovadas, 1 para revisão e 2 reprovadas.
- D&D 5e (2014): **548 registros em 23 fontes**; 21 fontes aprovadas e 2 reprovadas.
- Total por fonte: **55 aprovadas, 1 para revisão e 4 reprovadas**.
- IDs únicos no arquivo exportado: 681 na 5.5e e 547 na 5e 2014. A diferença para a contagem de registros decorre das colisões descritas abaixo.

## Fontes reprovadas — D&D 5.5e (2024)

1. **Player's Handbook (2024), p. 259** — Mente em Branco usa o ID duplicado 55-mente-em-branco.
2. **SRD 5.2.1 (2024)** — Limpar a Mente reutiliza 55-mente-em-branco, também usado pela entrada de Mente em Branco. O teste independente encontrou a colisão no registro 231 do grupo SRD.

## Fonte para revisão — D&D 5.5e (2024)

- **SRD 5.2.1** — Sussurros Dissonantes não possui mecânica detalhada no registro exportado. Conferir a ficha contra a fonte e completar os campos mecânicos.

## Fontes reprovadas — D&D 5e (2014)

1. **Player's Handbook (2014), p. 259** — Mente em Branco usa o ID duplicado 5e-mente-em-branco.
2. **SRD 5.1 (2014)** — três registros usam prefixo de ID de 2024:
   - Convocar Montaria: 55-encontrar-montaria;
   - Animar Mortos: 55-animar-mortos;
   - Animar Objetos: 55-animar-objetos.

   O mesmo grupo também contém colisão do ID 5e-mente-em-branco em Limpar a Mente.

## Alertas que exigem cotejo, sem deduplicação automática

- **SRD 5.1 (2014)** — Convocar Montaria aparece em duas entradas (55-encontrar-montaria e 5e-encontrar-montaria). Comparar regra, fonte e edição antes de decidir se é duplicata indevida ou variante legítima.
- A existência de nomes iguais entre livros não autoriza apagar uma entrada. Reimpressões e variantes precisam ser comparadas campo a campo.

## Escopo de aprovação

As outras **55 fontes** passaram na auditoria estrutural dos registros que estavam presentes no catálogo exportado. Isso não certifica que cada livro esteja completo nem que suas regras tenham sido cotejadas integralmente com o livro licenciado.

Em particular, as 69 magias de **D&D: World of Warcraft Gameplay Expansion** passaram nesta validação estrutural, mas a revisão mecânica individual das 69 fichas continua pendente. Não tratar esse resultado como aprovação editorial final.

A auditoria estrutural também não concede direitos de redistribuição. A licença de cada fonte precisa ser avaliada separadamente antes da publicação de pacotes.

## Próximas correções

1. Resolver os IDs de Mente em Branco / Limpar a Mente mantendo identidades e variantes corretas.
2. Corrigir o prefixo de edição dos três IDs 2024 presentes no SRD 2014.
3. Cotejar as duas entradas de Convocar Montaria no SRD 2014.
4. Completar e validar mecanicamente Sussurros Dissonantes no SRD 5.2.1.
5. Depois das correções, executar novamente o exportador e a auditoria independente para comprovar que os estados mudaram.

**Execução de referência:** GitHub Actions, workflow Audit real spell catalog export, run #15, artifact EDM2.0-AUDITORIA-EXPORTACAO-REAL-POR-FONTE.
