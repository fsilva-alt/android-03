# 09 · O livro inteiro

App: **Livro de Receitas** · Conceito: `List`, `LazyColumn` e `items` · ⏱ 14 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 9 do curso.

## Como começa

O app pede as receitas ao abrir, mas `buscarReceitas()` ainda devolve uma lista vazia. A tela diz "Chegaram 0 receitas." O ViewModel e os três estados, como no módulo 8, já vêm prontos.

## Tarefa

1. **TODO 1.** Em `Api.kt`, faça `buscarReceitas()` pedir `receitas.json` e devolver a lista: `cliente.get("$API/receitas.json").body()`.
2. **TODO 2.** Em `MainActivity.kt`, na função `ListaDeReceitas`, troque o aviso por uma `LazyColumn` com um `CartaoDaReceita` para cada receita, usando `items(receitas)`.

## Resultado

O app abre e mostra as doze receitas em uma lista que rola.

Solução: [solucoes/09-o-livro-inteiro](../../solucoes/09-o-livro-inteiro)
