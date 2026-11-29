---
duration: 12
---

# A imagem do prato

{.lead}
Falta a imagem de cada prato. Ela não está no projeto: cada receita traz, no campo `imagem`, o endereço de um desenho guardado no servidor. Baixar a imagem, guardar uma cópia e mostrá-la quando chegar é trabalho para o **Coil**.

::::columns
:::card Neste módulo
- `AsyncImage`: uma imagem que vem de um endereço.
- `placeholder` e `error`: o que aparece antes de ela chegar e se ela não vier.
:::
:::card Projeto
- Abra `exercicios/10-a-imagem-do-prato`.
- App **Livro de Receitas**, com a lista do módulo 9. Os cartões só têm texto.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/10-antes.png" alt="Tela do Livro de Receitas com a lista de cartões só com texto"></div></div>
<figcaption>Como começa: a lista do módulo 9.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/10-depois.png" alt="Tela do Livro de Receitas com a lista de cartões, cada um com o desenho do seu prato: brigadeiro, pão de queijo, bolo de cenoura, pudim de leite, coxinha e açaí na tigela"></div></div>
<figcaption>Como fica: cada cartão com o desenho do seu prato, baixado do servidor.</figcaption>
</figure>
</div>

## O que já vem pronto

O Gradle do projeto já tem as duas linhas do Coil:

| Linha | O que traz |
| --- | --- |
| `coil.compose` | O `AsyncImage`, para o Compose. |
| `coil.network.okhttp` | A parte que baixa imagens da internet. Usa o OkHttp, o mesmo motor do Ktor. |

O projeto também traz o desenho `prato_vazio`, em `res/drawable`. Ele entra no fim do desafio.

:::warning As duas linhas são necessárias
No Coil 3, a parte de rede é uma biblioteca separada. Só com `coil.compose`, o app compila, mas nenhuma imagem da internet aparece.
:::

## O endereço vem no JSON

```json
"imagem": "https://fsilva-alt.github.io/android-03/api/imagens/brigadeiro.png"
```

Esse campo sempre esteve na resposta. O app passava por cima dele, graças ao `ignoreUnknownKeys`. Para usá-lo, basta a classe pedir:

```kotlin
val imagem: String
```

Nada muda no `Api.kt` nem no ViewModel. A classe diz o que quer do JSON, e a conversão entrega.

## AsyncImage

```kotlin
AsyncImage(
    model = receita.imagem,
    contentDescription = null,
    modifier = Modifier.size(88.dp)
)
```

| Parâmetro | Papel |
| --- | --- |
| `model` | De onde vem a imagem. Aqui, um endereço. |
| `contentDescription` | O texto para leitores de tela. É `null` quando a imagem só enfeita: o nome do prato já está ao lado. |
| `modifier` | Como em qualquer composable. Dê um tamanho: antes de a imagem chegar, não há como saber quanto espaço ela ocupa. |

O `AsyncImage` faz sozinho, para a imagem, o que os módulos anteriores fizeram à mão para o JSON:

- baixa em uma corrotina, sem travar a tela;
- guarda uma cópia na memória e outra no aparelho, para não baixar de novo;
- cancela o pedido quando o item sai da tela.

| | `Image` | `AsyncImage` |
| --- | --- | --- |
| **Mostra** | Um desenho que está dentro do app. | Uma imagem que está em um endereço. |
| **Recebe** | `painter = painterResource(R.drawable.pudim)` | `model = "https://…/pudim.png"` |
| **Vem de** | Compose | Coil |

## Antes de a imagem chegar

```kotlin
AsyncImage(
    model = receita.imagem,
    contentDescription = null,
    placeholder = painterResource(R.drawable.prato_vazio),
    error = painterResource(R.drawable.prato_vazio),
    modifier = Modifier.size(88.dp)
)
```

| Parâmetro | Aparece |
| --- | --- |
| `placeholder` | Enquanto a imagem está sendo baixada. |
| `error` | Se a imagem não puder ser baixada. |

Os dois recebem um desenho que já está no app. Aqui, o mesmo: um prato vazio.

## Para saber mais

- [Coil](https://coil-kt.github.io/coil/) e [Coil no Compose](https://coil-kt.github.io/coil/compose/), na documentação da biblioteca (em inglês).
- [Carregar imagens](https://developer.android.com/develop/ui/compose/graphics/images/loading?hl=pt-br): imagens do app e imagens da internet no Compose.
- Codelab oficial: [Carregar e mostrar imagens da Internet](https://developer.android.com/codelabs/basic-android-kotlin-compose-load-images?hl=pt-br).

## O desafio

O projeto tem três `TODO`, numerados: um em `Receita.kt` e dois em `CartaoDaReceita.kt`.

:::steps
1. Rode o projeto. É a lista do módulo 9, só com texto.
2. **TODO 1.** Em `Receita.kt`, peça o campo novo. Repare na vírgula depois de `porcoes`:

   ```kotlin title="Receita.kt" hl_lines="1 2"
       val porcoes: String,
       val imagem: String
   )
   ```

3. **TODO 2.** Em `CartaoDaReceita.kt`, dentro da `Row` e antes da `Column`, mostre a imagem e deixe um espaço depois dela:

   ```kotlin title="CartaoDaReceita.kt"
   AsyncImage(
       model = receita.imagem,
       contentDescription = null,
       modifier = Modifier
           .size(88.dp)
           .clip(RoundedCornerShape(12.dp))
   )
   Spacer(modifier = Modifier.width(16.dp))
   ```

4. Importe com <kbd>Alt</kbd>+<kbd>Enter</kbd> o que ficou vermelho: `AsyncImage`, `size`, `clip`, `RoundedCornerShape`, `Spacer` e `width`. Rode. Cada cartão ganha o seu desenho. Role a lista até o fim.
5. **TODO 3.** Diga o que mostrar enquanto a imagem não chega, e se ela não vier:

   ```kotlin title="CartaoDaReceita.kt" hl_lines="4 5"
   AsyncImage(
       model = receita.imagem,
       contentDescription = null,
       placeholder = painterResource(R.drawable.prato_vazio),
       error = painterResource(R.drawable.prato_vazio),
       modifier = Modifier
           .size(88.dp)
           .clip(RoundedCornerShape(12.dp))
   )
   ```

6. Importe `painterResource`. No painel Preview, os cartões passam a mostrar o prato vazio: o Preview não baixa imagens, e o `placeholder` fica no lugar.
7. Rode o app. Com a internet rápida, quase não dá para ver o prato vazio. Para vê-lo, estrague o endereço de propósito:

   ```kotlin title="CartaoDaReceita.kt"
   model = receita.imagem + "x",
   ```

   Rode: todos os cartões mostram o prato vazio. Tire o `+ "x"` e rode de novo.
:::

:::warning Qual AsyncImage importar?
O certo é `coil3.compose.AsyncImage`.
:::

## Resultado

- [ ] Cada cartão mostra o desenho do seu prato.
- [ ] Com o endereço estragado de propósito, aparece o prato vazio.
- [ ] Com o endereço certo de volta, os desenhos voltam.

## Missão extra

:::exercise Imagens redondas
Troque os cantos arredondados por um círculo.
:::

:::solution
```kotlin title="CartaoDaReceita.kt" hl_lines="3"
modifier = Modifier
    .size(88.dp)
    .clip(CircleShape)
```

`clip` corta o composable no formato pedido. `CircleShape` vem de `androidx.compose.foundation.shape`.
:::

:::exercise De volta ao modo avião
Com as imagens já carregadas, feche o app pela lista de recentes, ligue o modo avião e abra de novo. O que aparece? As imagens não estavam guardadas?
:::

:::solution
Aparece o aviso de erro, com **Tentar de novo**. As imagens estão mesmo guardadas pelo Coil, mas a lista de receitas não está: o app pede `receitas.json` de novo ao abrir, o pedido falha, e sem a lista não há cartão para mostrar imagem nenhuma.

Guardar no aparelho os dados que vieram do servidor, para o app abrir sem internet, é um passo adiante, feito com um banco de dados local.
:::

## Teste o que aprendeu

:::quiz De onde vem o endereço que o `AsyncImage` recebe em `model`?
- [ ] De `res/drawable`
- [ ] Do `AndroidManifest.xml`
- [x] Do campo `imagem` de cada receita, que veio no JSON
- [ ] Do `build.gradle.kts`

O servidor manda, junto com cada receita, o endereço do desenho. O app só repassa esse endereço ao Coil.
:::

:::quiz Qual é a diferença entre `placeholder` e `error`?
- [ ] Nenhuma: são dois nomes para o mesmo parâmetro
- [x] `placeholder` aparece enquanto a imagem é baixada; `error`, se ela não puder ser baixada
- [ ] `placeholder` é para o modo claro; `error`, para o escuro
- [ ] `placeholder` aparece no emulador; `error`, no celular

Um cobre a espera, e o outro, a falha. Neste app os dois usam o mesmo desenho, mas poderiam ser diferentes.
:::

:::quiz Para receber o endereço da imagem, o que precisou mudar no pedido feito pelo Ktor?
- [x] Nada: bastou a `data class` ganhar o campo `imagem`
- [ ] O caminho do pedido
- [ ] A configuração do cliente
- [ ] O ViewModel

O campo já vinha no JSON e era ignorado. Quando a classe passou a pedi-lo, a conversão passou a entregá-lo.
:::
