# 02 · O pedido e a resposta

App: **Garçom** · Conceito: API REST, código de status e JSON · ⏱ 16 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 2 do curso.

## Como começa

O Garçom faz o pedido e mostra o que o servidor respondeu: o código de status, o tipo do conteúdo e o conteúdo. O status aparece em cinza, sem tradução: "200 · Outro código".

## Tarefa

Tudo no fim de `MainActivity.kt`:

1. **TODO 1.** Em `significadoDe`, devolva `R.string.deu_certo` para 200 e `R.string.nao_encontrado` para 404, com um `when`.
2. **TODO 2.** Em `corDe`, devolva `Verde` para os códigos de 200 a 299 e `Vermelho` para os outros.

Depois peça `receitas.json`, `receitas/99.json` e `imagens/pudim.png` e compare as respostas.

## Resultado

Com `receitas/1.json`, aparece "200 · Deu certo", em verde. Com `receitas/99.json`, "404 · Não encontrado", em vermelho.

Solução: [solucoes/02-o-pedido-e-a-resposta](../../solucoes/02-o-pedido-e-a-resposta)
