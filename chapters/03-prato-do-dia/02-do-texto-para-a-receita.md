---
duration: 18
---

# Do texto para a receita

{.lead}
O servidor mandou um texto. Para mostrar só o nome da receita, o app teria de procurar `"nome"` no meio das aspas e das vírgulas. O **Kotlinx Serialization** faz esse trabalho: você descreve a receita em uma classe, e ele transforma o JSON em um objeto dessa classe.

::::columns
:::card Neste módulo
- `data class`: uma classe que só guarda dados.
- `@Serializable`: a marca que liga a classe ao JSON.
- `ContentNegotiation` e `body()`: o Ktor entregando o objeto pronto.
:::
:::card Projeto
- Abra `exercicios/05-do-texto-para-a-receita`.
- App **Prato do Dia**, como ficou no módulo 4: o JSON aparece na tela como texto.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/05-antes.png" alt="Tela do Prato do Dia com uma caixa mostrando o JSON da receita do bolo de cenoura e o botão Sortear"></div></div>
<figcaption>Como começa: a resposta inteira, do jeito que veio.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/05-depois.png" alt="Tela do Prato do Dia com o nome Açaí na tigela, a linha Doce · 10 min, a linha 2 tigelas e o botão Sortear"></div></div>
<figcaption>Como fica: o nome, a categoria, o tempo e o rendimento, cada um no seu lugar.</figcaption>
</figure>
</div>

## O que já vem pronto

O Gradle do projeto já traz o que este módulo usa. Além do Ktor, que você acrescentou no módulo 4, são quatro linhas:

| Linha | Para quê |
| --- | --- |
| O plugin `kotlin.serialization` | Faz o Kotlin entender o `@Serializable`. |
| `kotlinx.serialization.json` | Lê e escreve JSON. |
| `ktor.client.content.negotiation` | Deixa o Ktor converter o conteúdo das respostas. |
| `ktor.serialization.kotlinx.json` | Liga o Ktor ao Kotlinx Serialization. |

## Uma classe para a receita

```kotlin
data class Receita(
    val nome: String,
    val categoria: String,
    val minutos: Int,
    val porcoes: String
)
```

Uma `data class` é uma classe feita para guardar dados. Cada `val` entre os parênteses é um campo, e cada campo é lido com um ponto:

```kotlin
val receita = Receita(nome = "Beijinho", categoria = "Doce", minutos = 25, porcoes = "30 unidades")

receita.nome       // "Beijinho"
receita.minutos    // 25
```

## Do JSON para a classe

| No JSON | Na classe |
| --- | --- |
| `"nome": "Beijinho"` | `val nome: String` |
| `"minutos": 25` | `val minutos: Int` |
| `"vegetariana": true` | `val vegetariana: Boolean` |
| `"ingredientes": [ … ]` | `val ingredientes: List<String>` |

Duas regras ligam um lado ao outro:

- **O nome é o mesmo.** `minutos` no JSON, `minutos` na classe. Maiúsculas e minúsculas contam.
- **O tipo combina.** Texto é `String`, número inteiro é `Int`, `true` ou `false` é `Boolean`.

`@Serializable`, em cima da classe, manda o Kotlin gerar o código que faz a conversão:

```kotlin
@Serializable
data class Receita(
    val nome: String,
    // …
)
```

:::note Quando o nome não combina
Se a classe precisar de um nome diferente do que está no JSON, `@SerialName` faz a ponte: `@SerialName("minutos") val tempo: Int` lê o campo `minutos` e o guarda em `tempo`.
:::

## Só os campos que o app usa

O JSON de uma receita tem dez campos; a classe, quatro. Por padrão isso é um erro: a biblioteca para no primeiro campo que não conhece. `ignoreUnknownKeys` manda pular os que sobram.

```kotlin
Json { ignoreUnknownKeys = true }
```

Com isso, a classe descreve só o que o app precisa, e o servidor pode ganhar campos novos sem quebrar o app.

## O cliente aprende JSON

```kotlin
val cliente = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}
```

| Peça | Papel |
| --- | --- |
| `HttpClient(OkHttp) { … }` | As chaves abrem a configuração do cliente. |
| `install(ContentNegotiation)` | Instala a peça que converte o conteúdo das respostas. |
| `json(…)` | Diz que o conteúdo em JSON é lido com o Kotlinx Serialization. |

Com o cliente configurado, `body()` entrega o objeto pronto, no lugar do `bodyAsText()`:

```kotlin
val receita: Receita = cliente.get("$API/receitas/7.json").body()
```

`body()` descobre o que entregar pelo tipo de quem recebe. Aqui, uma `Receita`.

:::note O mesmo, sem o Ktor
A conversão também pode ser feita à mão: `Json.decodeFromString<Receita>(texto)` recebe o texto e devolve a receita. O `body()` faz isso por você.
:::

## Pode não haver receita

Antes do primeiro sorteio, não há receita para mostrar. Em Kotlin, "pode não haver" é um tipo com `?`:

```kotlin
var receita by remember { mutableStateOf<Receita?>(null) }
```

- `Receita?` aceita uma receita ou `null`, que quer dizer "nenhuma".
- O estado começa em `null` e recebe uma receita quando a resposta chega.

Quem recebe uma `Receita?` precisa conferir antes de usar:

```kotlin
if (receita == null) {
    Text(text = "Toque em Sortear.")
} else {
    Text(text = receita.nome)
}
```

Dentro do `else`, o Kotlin sabe que há uma receita e deixa usar `receita.nome`. É a mesma cautela do `toIntOrNull()` do curso anterior.

## Para saber mais

- [Serialização](https://kotlinlang.org/docs/serialization.html), na documentação do Kotlin (em inglês).
- [Data classes](https://kotlinlang.org/docs/data-classes.html) e [segurança contra nulos](https://kotlinlang.org/docs/null-safety.html), também do Kotlin.
- [Negociação de conteúdo e serialização](https://ktor.io/docs/client-serialization.html), no cliente do Ktor.
- O [guia de JSON](https://github.com/Kotlin/kotlinx.serialization/blob/master/docs/json.md) do Kotlinx Serialization, com `ignoreUnknownKeys` e as outras opções.

## O desafio

O projeto tem quatro `TODO`, numerados: o primeiro em `Receita.kt`, os outros em `MainActivity.kt`.

:::steps
1. Rode o projeto e toque em **Sortear**. O JSON aparece como texto, igual ao fim do módulo 4.
2. **TODO 1.** Abra `Receita.kt`. O comentário mostra o JSON. Descreva a receita, com os mesmos nomes:

   ```kotlin title="Receita.kt"
   @Serializable
   data class Receita(
       val nome: String,
       val categoria: String,
       val minutos: Int,
       val porcoes: String
   )
   ```

3. **TODO 2.** Em `MainActivity.kt`, ensine o cliente a ler JSON:

   ```kotlin title="MainActivity.kt" hl_lines="1-5"
   val cliente = HttpClient(OkHttp) {
       install(ContentNegotiation) {
           json(Json { ignoreUnknownKeys = true })
       }
   }
   ```

4. **TODO 3.** Em `PratoDoDia`, o estado deixa de guardar um texto e passa a guardar uma receita:

   ```kotlin title="MainActivity.kt"
   var receita by remember { mutableStateOf<Receita?>(null) }
   ```

5. No `onClick`, o pedido passa a entregar a receita:

   ```kotlin title="MainActivity.kt" hl_lines="2"
   scope.launch {
       receita = cliente.get("$API/receitas/$numero.json").body()
   }
   ```

6. **TODO 4.** Abaixo de `PratoDoDia`, escreva o cartão da receita:

   ```kotlin title="MainActivity.kt"
   @Composable
   fun CartaoDaReceita(receita: Receita?) {
       Column(horizontalAlignment = Alignment.CenterHorizontally) {
           if (receita == null) {
               Text(text = stringResource(R.string.toque_em_sortear))
           } else {
               Text(
                   text = receita.nome,
                   style = MaterialTheme.typography.headlineLarge
               )
               Text(text = stringResource(R.string.detalhes, receita.categoria, receita.minutos))
               Text(text = receita.porcoes)
           }
       }
   }
   ```

7. Em `PratoDoDia`, troque a caixa pelo cartão:

   ```kotlin title="MainActivity.kt"
   CartaoDaReceita(receita = receita)
   ```

8. Importe com <kbd>Alt</kbd>+<kbd>Enter</kbd> o que ficou vermelho. Os imports novos são estes:

   ```kotlin
   import io.ktor.client.call.body
   import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
   import io.ktor.serialization.kotlinx.json.json
   import kotlinx.serialization.Serializable
   import kotlinx.serialization.json.Json
   ```

9. Rode e toque em **Sortear**. No lugar do texto, a receita.
:::

:::warning Qual importar?
São três nomes com mais de uma oferta no <kbd>Alt</kbd>+<kbd>Enter</kbd>:

- `Serializable`: o certo é `kotlinx.serialization.Serializable`, e não `java.io.Serializable`.
- `Json`, com maiúscula: `kotlinx.serialization.json.Json`.
- `json`, com minúscula: `io.ktor.serialization.kotlinx.json.json`.
:::

:::tip Sobrou a CaixaDaResposta
A função `CaixaDaResposta` não é mais usada. Pode apagar, junto com os imports que ficarem cinza.
:::

## Resultado

- [ ] Cada toque em **Sortear** mostra o nome, a categoria, o tempo e o rendimento de uma receita.
- [ ] Antes do primeiro toque, a tela mostra "Toque em Sortear."
- [ ] O JSON não aparece mais na tela.

## Missão extra

:::exercise Os ingredientes
O JSON traz os ingredientes em uma lista de textos. Acrescente o campo à classe e mostre um ingrediente por linha, abaixo do rendimento.
:::

:::solution
```kotlin title="Receita.kt" hl_lines="2 3"
    val minutos: Int,
    val porcoes: String,
    val ingredientes: List<String>
)
```

```kotlin title="MainActivity.kt"
Text(text = receita.porcoes)
receita.ingredientes.forEach { ingrediente ->
    Text(text = "• $ingrediente")
}
```

Uma lista no JSON vira uma `List` no Kotlin. O `forEach` repete o bloco para cada item.
:::

:::exercise Sem o ignoreUnknownKeys
Troque `json(Json { ignoreUnknownKeys = true })` por `json()`, rode e toque em **Sortear**. O que acontece? Procure o motivo no **Logcat**. Desfaça ao terminar.
:::

:::solution
O app fecha. No Logcat, em vermelho:

```text
JsonConvertException: Illegal input: Unexpected JSON token at offset 5: Encountered an unknown key 'id' at path: $
Use 'ignoreUnknownKeys = true' in 'Json {}' builder …
```

A biblioteca achou no JSON o campo `id`, que a classe não tem, e parou. A própria mensagem diz como resolver.
:::

## Teste o que aprendeu

:::quiz O JSON traz `"minutos": 25`. Que campo da classe recebe esse valor?
- [ ] `val tempo: Int`
- [ ] `val minutos: String`
- [x] `val minutos: Int`
- [ ] `val Minutos: Int`

O nome precisa ser o mesmo, letra por letra, e o tipo precisa combinar: um número inteiro vai para um `Int`.
:::

:::quiz O JSON tem dez campos, e a classe, quatro. O que `ignoreUnknownKeys = true` faz?
- [ ] Apaga os campos que sobram no servidor
- [x] Pula os campos do JSON que a classe não tem
- [ ] Preenche com `null` os campos que faltam na classe
- [ ] Renomeia os campos para combinar

Sem essa opção, a biblioteca para no primeiro campo desconhecido, e o pedido termina em erro.
:::

:::quiz O que quer dizer o tipo `Receita?`
- [ ] Uma receita que talvez esteja errada
- [ ] Uma lista de receitas
- [x] Uma receita ou `null`, que significa "nenhuma"
- [ ] Uma receita que ainda vai ser baixada

O `?` avisa que o valor pode não existir. O Kotlin só deixa usar `receita.nome` depois de conferir que não é `null`.
:::
