# Controles individuais das bibliotecas de magia

## Objetivo

O Escudo do Mestre mantém o catálogo completo de magias dentro do aplicativo. O usuário pode escolher quais livros e suplementos aparecem, sem transferir, baixar, instalar ou apagar arquivos de biblioteca.

## Como funciona

Em **Configurações → Bibliotecas de magia**, os livros e suplementos são listados separadamente para:

- D&D 5e (2014).
- D&D 5.5e (2024).

Cada linha mostra o nome da fonte, a quantidade de magias associadas e uma caixa de seleção. A seleção é salva localmente e continua igual depois de fechar e abrir o aplicativo.

## Regras de filtragem

- Desativar uma fonte oculta as magias atribuídas somente àquela fonte.
- Ativar novamente restaura imediatamente a visualização das magias.
- Uma magia reimpressa em mais de um livro continua visível enquanto pelo menos uma das fontes associadas estiver ativa.
- Magias personalizadas são sempre exibidas, independentemente dos controles.
- A edição 2014 e a edição 2024 mantêm preferências independentes.
- As preferências são aplicadas tanto à tela da Biblioteca quanto ao seletor de magias dentro das caixinhas das notas.

## Integridade dos dados

Os controles apenas alteram a filtragem das listas. Eles não apagam nem reescrevem o catálogo incorporado, as magias personalizadas, as notas ou as fichas. Não existe rotina de exportação ZIP ou download GZIP para a biblioteca de magias.

## Nomes traduzidos

Os nomes dos livros e suplementos são apresentados em português na lista de bibliotecas, nos cartões de variantes e nos detalhes das magias. As siglas oficiais (como XGE, TCE e EEPC) e os anos das edições são mantidos para facilitar a identificação das fontes.

A tradução ocorre somente na camada visual. Os nomes originais das fontes continuam sendo usados internamente para filtros, reimpressões e preferências salvas; atualizar os rótulos não desativa nem redefine bibliotecas já selecionadas.

## Implementação

A implementação canônica fica em `overlay/SpellLibrary.kt`. O script `overlay/integrate-spell-library-source-toggles.py` conecta a tela de Configurações e atualiza o cache do seletor de magias no projeto Android extraído. A preferência usa o armazenamento `escudo_spell_libraries`, com chaves independentes `disabled_spell_sources_5e` e `disabled_spell_sources_55e`.
