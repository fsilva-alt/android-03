# 03 · Enquanto o prato não chega

App: **Pedido** · Conceito: corrotinas (`suspend`, `delay`, `scope.launch`) · ⏱ 14 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 3 do curso.

Este é o único projeto do curso que não usa a internet.

## Como começa

Um toque em **Pedir**, e o prato aparece no mesmo instante. Falta a espera da cozinha.

## Tarefa

Tudo em `MainActivity.kt`:

1. **TODO 1.** No `onClick` de **Pedir**, mude o passo para 2, espere três segundos com `delay(3000)` e só então mude para 3. O `delay` fica vermelho: ele só pode ser chamado de uma corrotina.
2. **TODO 2.** Crie `val scope = rememberCoroutineScope()` e ponha as três linhas dentro de `scope.launch { … }`.
3. **TODO 3.** Leve a espera para uma função `suspend fun prepararPrato()` e chame-a no lugar do `delay`.

## Resultado

Depois do toque em **Pedir**, aparece "Preparando…" por três segundos, e então o prato. Durante a espera, o botão **Comer um pão de queijo** continua funcionando.

Solução: [solucoes/03-enquanto-o-prato-nao-chega](../../solucoes/03-enquanto-o-prato-nao-chega)
