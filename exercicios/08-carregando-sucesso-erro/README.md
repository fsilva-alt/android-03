# 08 · Carregando, sucesso, erro

App: **Prato do Dia** · Conceito: os estados da tela (`sealed interface`, `try` e `catch`, `when`) · ⏱ 18 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 8 do curso.

## Como começa

Com internet, o app funciona. No modo avião, um toque em **Sortear** fecha o app: o pedido falha, e ninguém trata a falha.

## Tarefa

1. **TODO 1.** Em `Estado.kt`, escreva a `sealed interface Estado` com `Carregando`, `Sucesso(val receita: Receita)` e `Erro`.
2. **TODO 2.** Em `PratoViewModel.kt`, troque `receita` por `var estado: Estado by mutableStateOf(Estado.Carregando)`. Em `sortear()`, mude o estado para `Carregando` antes do pedido, para `Sucesso` quando a receita chegar e, em um `catch`, para `Erro`.
3. **TODO 3.** Em `MainActivity.kt`, mostre uma coisa para cada estado, com um `when`: o `CircularProgressIndicator`, o cartão ou o aviso de `R.string.erro`.
4. **TODO 4.** Tire de `CartaoDaReceita` o `?` do parâmetro e o `if`: no sucesso, sempre há receita.

## Resultado

Ao abrir, o indicador de carregamento dá lugar ao prato. No modo avião, **Sortear** mostra um aviso, e o app continua aberto.

Solução: [solucoes/08-carregando-sucesso-erro](../../solucoes/08-carregando-sucesso-erro)
