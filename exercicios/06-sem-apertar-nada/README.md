# 06 · Sem apertar nada

App: **Prato do Dia** · Conceito: `LaunchedEffect` · ⏱ 10 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 6 do curso.

## Como começa

O app abre com "Toque em Sortear." e só busca uma receita quando alguém toca no botão. O cliente e o pedido, dos módulos 4 e 5, agora estão em `Api.kt`.

## Tarefa

Tudo em `MainActivity.kt`:

1. **TODO 1.** Em `PratoDoDia`, busque uma receita assim que a tela aparecer, com `LaunchedEffect(Unit) { … }`.
2. **TODO 2.** Em `CartaoDaReceita`, troque o convite por `R.string.buscando`.

## Resultado

O app abre e, um instante depois, mostra um prato, sem nenhum toque. **Sortear** continua trocando o prato.

Solução: [solucoes/06-sem-apertar-nada](../../solucoes/06-sem-apertar-nada)
