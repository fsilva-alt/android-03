# 05 · Do texto para a receita

App: **Prato do Dia** · Conceito: Kotlinx Serialization (`data class`, `@Serializable`, `body()`) · ⏱ 18 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 5 do curso.

## Como começa

Como o módulo 4 terminou: cada toque em **Sortear** mostra o JSON da receita como texto.

## Tarefa

1. **TODO 1.** Em `Receita.kt`, descreva a receita em uma `data class` com `@Serializable` e os campos `nome`, `categoria`, `minutos` e `porcoes`.
2. **TODO 2.** Em `MainActivity.kt`, configure o cliente com `install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }`.
3. **TODO 3.** Troque o estado de texto por `mutableStateOf<Receita?>(null)` e, no pedido, troque `bodyAsText()` por `body()`.
4. **TODO 4.** Escreva o composable `CartaoDaReceita(receita: Receita?)` e use-o no lugar da caixa.

## Resultado

Cada toque em **Sortear** mostra o nome, a categoria, o tempo e o rendimento de uma receita. O JSON não aparece mais na tela.

Solução: [solucoes/05-do-texto-para-a-receita](../../solucoes/05-do-texto-para-a-receita)
