# 10 · A imagem do prato

App: **Livro de Receitas** · Conceito: Coil (`AsyncImage`) · ⏱ 12 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 10 do curso.

## Como começa

A lista do módulo 9: doze cartões, só com texto. O endereço da imagem de cada prato já vem no JSON, no campo `imagem`, mas o app não o usa.

## Tarefa

1. **TODO 1.** Em `Receita.kt`, acrescente o campo `val imagem: String`.
2. **TODO 2.** Em `CartaoDaReceita.kt`, dentro da `Row`, mostre a imagem com `AsyncImage(model = receita.imagem, …)`, com 88 dp e os cantos arredondados, seguida de um `Spacer`.
3. **TODO 3.** Dê ao `AsyncImage` um `placeholder` e um `error`, os dois com `painterResource(R.drawable.prato_vazio)`.

## Resultado

Cada cartão mostra o desenho do seu prato, baixado do servidor.

Solução: [solucoes/10-a-imagem-do-prato](../../solucoes/10-a-imagem-do-prato)
