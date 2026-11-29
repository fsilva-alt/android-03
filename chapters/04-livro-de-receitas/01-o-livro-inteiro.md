---
duration: 14
---

# O livro inteiro

{.lead}
Um prato de cada vez já funciona. Agora o app pede a lista inteira, `receitas.json`, e mostra as doze receitas, uma embaixo da outra. É uma lista no JSON, que vira uma lista no Kotlin, que vira uma lista na tela.

::::columns
:::card Neste módulo
- `List<Receita>`: a lista do JSON, no Kotlin.
- `LazyColumn`: a coluna que rola e só monta o que aparece.
- `items`: um composable para cada item da lista.
:::
:::card Projeto
- Abra `exercicios/09-o-livro-inteiro`.
- App **Livro de Receitas**, novo. O ViewModel e os três estados vêm prontos; a lista chega vazia.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/09-antes.png" alt="Tela do Livro de Receitas com o texto Chegaram 0 receitas"></div></div>
<figcaption>Como começa: o livro não recebe receita nenhuma.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/09-meio.png" alt="Tela do Livro de Receitas com o texto Chegaram 12 receitas"></div></div>
<figcaption>No meio do caminho: as doze chegam, e a tela só sabe contar.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/09-depois.png" alt="Tela do Livro de Receitas com uma lista de cartões: Brigadeiro, Pão de queijo, Bolo de cenoura, Pudim de leite, Coxinha, Açaí na tigela e Beijinho"></div></div>
<figcaption>Como fica: um cartão para cada receita, em uma lista que rola.</figcaption>
</figure>
</div>

## O que já vem pronto

É o Prato do Dia do módulo 8, com outro nome e uma lista no lugar de uma receita.

| Arquivo | O quê |
| --- | --- |
| `Api.kt` | O cliente e a função `buscarReceitas()`, que por enquanto devolve uma lista vazia. |
| `Estado.kt` | Os três estados. O `Sucesso` agora carrega `receitas: List<Receita>`. |
| `LivroViewModel.kt` | Pede as receitas ao ser criado e guarda o estado. |
| `CartaoDaReceita.kt` | O cartão de uma receita. |
| `MainActivity.kt` | A tela, com o `when` dos estados e o botão **Tentar de novo** no erro. |
| `Exemplos.kt` | Três receitas de exemplo para o painel Preview, que não tem internet. |

## Uma lista no JSON, uma lista no Kotlin

O conteúdo de `receitas.json` começa com `[`: é uma lista de objetos. Os dois primeiros, com parte dos campos:

```json
[
  { "id": 1, "nome": "Brigadeiro", "categoria": "Doce", "minutos": 25, "porcoes": "30 unidades" },
  { "id": 2, "nome": "Pão de queijo", "categoria": "Salgado", "minutos": 40, "porcoes": "25 unidades" }
]
```

Em Kotlin, uma lista de receitas é `List<Receita>`. O `body()` entrega o que o tipo pedir:

```kotlin
suspend fun buscarReceitas(): List<Receita> {
    return cliente.get("$API/receitas.json").body()
}
```

A `data class Receita` é a mesma de antes. Só muda o tipo em volta dela.

| Código | O que dá |
| --- | --- |
| `receitas.size` | Quantos itens a lista tem. |
| `receitas[0]` | O primeiro item. A contagem começa do zero. |

## LazyColumn

Uma `Column` monta todos os filhos de uma vez, mesmo os que não cabem na tela, e não rola sozinha. Para listas, o Compose tem a `LazyColumn`: ela rola e só monta os itens que estão aparecendo.

```kotlin
LazyColumn {
    items(receitas) { receita ->
        CartaoDaReceita(receita = receita)
    }
}
```

| Peça | Papel |
| --- | --- |
| `LazyColumn { … }` | A lista. Dentro das chaves, você descreve os itens. |
| `items(receitas) { receita -> … }` | Para cada receita da lista, o composable do bloco. `receita` é o item da vez. |

Dois parâmetros cuidam do espaço:

```kotlin
LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) { /* … */ }
```

| Parâmetro | Papel |
| --- | --- |
| `contentPadding` | A margem em volta da lista inteira. |
| `verticalArrangement` | Com `spacedBy`, o espaço entre um item e o seguinte. |

:::note Só o necessário
A `LazyColumn` tem bem mais que isso, e o curso seguinte é dedicado às listas. Aqui fica o que basta para mostrar o que veio do servidor.
:::

## Para saber mais

- [Listas e grades](https://developer.android.com/develop/ui/compose/lists?hl=pt-br): `LazyColumn`, `LazyRow` e `items`.
- [Coleções](https://kotlinlang.org/docs/collections-overview.html), na documentação do Kotlin (em inglês): o que é uma `List`.

## O desafio

O projeto tem dois `TODO`, numerados: um em `Api.kt` e um em `MainActivity.kt`.

:::steps
1. Rode o projeto. A tela diz "Chegaram 0 receitas."
2. **TODO 1.** Em `Api.kt`, peça a lista ao servidor:

   ```kotlin title="Api.kt" hl_lines="2"
   suspend fun buscarReceitas(): List<Receita> {
       return cliente.get("$API/receitas.json").body()
   }
   ```

3. Rode de novo: "Chegaram 12 receitas." Elas já estão no app; falta mostrar.
4. **TODO 2.** Em `MainActivity.kt`, na função `ListaDeReceitas`, troque o aviso pela lista:

   ```kotlin title="MainActivity.kt" hl_lines="3-11"
   @Composable
   fun ListaDeReceitas(receitas: List<Receita>, modifier: Modifier = Modifier) {
       LazyColumn(
           modifier = modifier,
           contentPadding = PaddingValues(16.dp),
           verticalArrangement = Arrangement.spacedBy(12.dp)
       ) {
           items(receitas) { receita ->
               CartaoDaReceita(receita = receita)
           }
       }
   }
   ```

5. Importe `LazyColumn`, `PaddingValues` e `items`. Com o editor em **Split**, o Preview já mostra a lista, com as três receitas de exemplo.
6. Rode e role a lista até o fim: no app, são as doze do servidor.
:::

:::warning Qual items importar?
O certo é `androidx.compose.foundation.lazy.items`. Sem essa linha, `items(receitas)` fica vermelho com a mensagem `Argument type mismatch: actual type is 'List<Receita>', but 'Int' was expected`: o Kotlin achou o outro `items`, que recebe um número.
:::

## Resultado

- [ ] O app abre e mostra as doze receitas, do brigadeiro ao Romeu e Julieta.
- [ ] A lista rola.
- [ ] Aberto no modo avião, o app mostra o aviso e o botão **Tentar de novo**.

## Missão extra

:::exercise Só os doces
Mostre na lista só as receitas da categoria "Doce". Quantas são?
:::

:::solution
```kotlin title="MainActivity.kt"
items(receitas.filter { it.categoria == "Doce" }) { receita ->
    CartaoDaReceita(receita = receita)
}
```

São oito. `filter` devolve uma lista nova, só com os itens que passam no teste. Dentro das chaves, `it` é o item da vez.
:::

:::exercise As mais rápidas primeiro
Ordene a lista pelo tempo de preparo, da receita mais rápida para a mais demorada.
:::

:::solution
```kotlin title="MainActivity.kt"
items(receitas.sortedBy { it.minutos }) { receita ->
    CartaoDaReceita(receita = receita)
}
```

`sortedBy` devolve uma lista nova, em ordem. A primeira passa a ser o Romeu e Julieta, que fica pronto em cinco minutos.
:::

## Teste o que aprendeu

:::quiz O conteúdo de `receitas.json` começa com `[`. Que tipo `buscarReceitas()` deve devolver?
- [ ] `Receita`
- [ ] `String`
- [x] `List<Receita>`
- [ ] `Receita?`

Colchetes no JSON são uma lista. Com `List<Receita>` como tipo, o `body()` converte cada objeto da lista em uma `Receita`.
:::

:::quiz Uma lista tem mil itens, e dez cabem na tela. Quantos a `LazyColumn` monta ao abrir?
- [ ] Mil
- [x] Só os que aparecem, e mais alguns por perto
- [ ] Nenhum, até alguém rolar
- [ ] Cem

É o "lazy" do nome: os itens são montados quando estão para entrar na tela. Uma `Column` montaria os mil.
:::

:::quiz Em `items(receitas) { receita -> … }`, o que é `receita`?
- [ ] A lista inteira
- [ ] O número do item
- [x] O item da vez: uma `Receita` da lista
- [ ] O cartão que vai ser desenhado

O bloco roda uma vez para cada item, e `receita` é o nome dado a esse item dentro do bloco.
:::
