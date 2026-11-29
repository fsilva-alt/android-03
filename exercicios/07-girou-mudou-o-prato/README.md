# 07 · Girou, mudou o prato

App: **Prato do Dia** · Conceito: `ViewModel` e `viewModelScope` · ⏱ 14 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 7 do curso.

## Como começa

O app busca um prato ao abrir. Quando o aparelho gira, a tela é montada de novo, a receita se perde, e o app busca outro prato.

## Tarefa

1. **TODO 1.** Em `PratoViewModel.kt`, guarde a receita: `var receita by mutableStateOf<Receita?>(null)`, com `private set`.
2. **TODO 2.** No mesmo arquivo, crie `fun sortear()`, que busca uma receita dentro de `viewModelScope.launch`, e chame-a em um bloco `init`.
3. **TODO 3.** Em `MainActivity.kt`, faça `PratoDoDia` receber `vm: PratoViewModel = viewModel()`. Apague o `remember`, o `scope` e o `LaunchedEffect`, e use `vm.receita` e `vm.sortear()`.

## Resultado

Depois de girar o aparelho, o prato continua o mesmo.

Solução: [solucoes/07-girou-mudou-o-prato](../../solucoes/07-girou-mudou-o-prato)
