# Auditoria real de exportação por fonte — 14/12/2026

## Resultado após correção de identidade e edição

A execução **#31** do workflow Audit real spell catalog export rodou o exportador Kotlin sobre o catálogo real, leu o ZIP produzido, executou o auditor Python independente e publicou o relatório.

- **1.230 registros** exportados.
- **D&D 5.5e (2024): 685 registros, 685 IDs únicos, em 36 grupos de fonte.**
- **D&D 5e (2014): 545 registros, 545 IDs únicos, em 22 grupos de fonte.**
- **58 grupos de fonte** no total: 57 aprovados estruturalmente e 1 com revisão editorial.
- **Zero IDs duplicados** e zero registros com prefixo de edição incorreta detectados pelo teste independente.
- Nenhuma fonte reprovada por mistura 2014/2024 nesta execução.

Os três registros antes encontrados no ramo SRD 2014 foram movidos para o catálogo 5.5e:
- Animar Objetos — 55-animar-objetos no SRD 5.2.1; a ficha 2014 permanece 5e-animar-objetos.
- Animar Mortos — 55-animar-mortos no SRD 5.2.1; a ficha 2014 permanece 5e-animar-mortos.
- Convocar Montaria — 55-encontrar-montaria no SRD 5.2.1; a ficha 2014 permanece 5e-encontrar-montaria.

As entradas SRD de **Limpar a Mente** também receberam IDs próprios, sem sobrescrever as fichas de **Mente em Branco** do Livro do Jogador:
- 5.5e SRD: 55-srd-limpar-a-mente; PHB 2024: 55-mente-em-branco.
- 5e SRD: 5e-srd-limpar-a-mente; PHB 2014: 5e-mente-em-branco.

O teste JVM agora confere que esses IDs pertencem ao grupo de fonte e à edição corretos, e rejeita qualquer ID 5e- exportado para 5.5e ou 55- exportado para 5e.

## Única revisão editorial pendente

- **SRD 5.2.1 (2024) — Sussurros Dissonantes:** a ficha exportada continua sem mecânica detalhada. A origem/edição e a identidade estão corretas; falta completar e conferir a mecânica contra a fonte autorizada.

Essa pendência deixa a edição 5.5e como **REVISAR**, não REPROVADA. A edição 5e (2014) ficou **APROVADA estruturalmente**.

## Limites da aprovação

A aprovação significa que os registros exportados passaram pelas verificações de identidade, edição, campos, IDs e estrutura. Não certifica cobertura integral de todos os livros, nem revisão editorial de cada regra. Em particular, a revisão mecânica individual das 69 magias de **D&D: World of Warcraft Gameplay Expansion** continua pendente.

A auditoria estrutural também não concede direitos de redistribuição. A licença de cada fonte precisa ser avaliada separadamente antes da publicação de pacotes.

## Próximas correções

1. Completar e validar mecanicamente **Sussurros Dissonantes** no SRD 5.2.1.
2. Continuar a revisão mecânica individual das 69 magias de World of Warcraft.
3. Manter a verificação de edição/ID como teste obrigatório para cada futura exportação.
4. Revisar licenças e direitos de distribuição por fonte antes de publicar pacotes.

**Execução de referência:** GitHub Actions, Audit real spell catalog export, run **#31**, artifact EDM2.0-AUDITORIA-EXPORTACAO-REAL-POR-FONTE.
