# Testes e ferramentas do Escudo do Mestre

A biblioteca de magias permanece incorporada ao APK. Não há gerador de pacotes, instalador de GZIP ou exportação ZIP por livro.

## Seleção individual de fontes

Os controles em Configurações salvam preferências locais para cada fonte, separadas entre D&D 5e (2014) e D&D 5.5e (2024). Os testes de regressão em `tools/tests/test_spell_library_source_toggles.py` protegem:

- Persistência das preferências por edição.
- Filtragem da Biblioteca e do seletor de magia.
- Preservação de magias personalizadas.
- Tratamento de reimpressões com mais de uma fonte.
- Ausência da implementação antiga de pacotes e exportação compactada.

## Executar os testes

```bash
PYTHONPATH=tools python3 -m unittest discover -s tools/tests -p 'test_*.py'
```

A compilação e assinatura do APK são realizadas por `.github/workflows/android.yml`. A CI não substitui o teste de instalação e uso em aparelho Android.
