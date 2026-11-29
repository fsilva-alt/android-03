---
duration: 16
---

# O pedido e a resposta

{.lead}
Antes de escrever código de rede, vale ver a conversa acontecer. O **Garçom** leva um pedido ao servidor e mostra a resposta inteira: o código de status, o tipo do conteúdo e o conteúdo. Falta ele dizer, em português, o que o código quer dizer.

::::columns
:::card Neste módulo
- API REST: o app pede com um endereço, o servidor responde.
- Código de status: o número que diz como foi.
- JSON: o formato em que os dados chegam.
:::
:::card Projeto
- Abra `exercicios/02-o-pedido-e-a-resposta` (**File › Open**).
- App **Garçom**. Ele já faz o pedido e mostra a resposta; só não explica o código de status.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/02-antes.png" alt="Tela do Garçom com o pedido receitas/1.json, o status 200 · Outro código em cinza e o JSON da receita do brigadeiro"></div></div>
<figcaption>Como começa: a resposta chega, mas o 200 fica sem tradução.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/02-depois.png" alt="Tela do Garçom com o status 200 · Deu certo em verde e o JSON da receita do brigadeiro"></div></div>
<figcaption>Como fica: 200 quer dizer que deu certo.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/02-erro.png" alt="Tela do Garçom com o pedido receitas/99.json, o status 404 · Não encontrado em vermelho e uma página HTML no lugar do JSON"></div></div>
<figcaption>E quando a receita não existe: 404, em vermelho.</figcaption>
</figure>
</div>

## Cliente e servidor

O app é o **cliente**: quem pede. O **servidor** é o computador que guarda as receitas e responde. Os dois conversam por **HTTP**, o mesmo protocolo dos sites.

:::steps
1. **O pedido.** O cliente manda um verbo e um endereço: `GET https://…/api/receitas/1.json`.
2. **A resposta.** O servidor devolve um código de status, o tipo do conteúdo e o conteúdo.
:::

Uma API que funciona assim, com um endereço para cada coisa e os verbos do HTTP, é uma **API REST**.

:::note Pedido ou requisição?
Na documentação, o pedido aparece como **requisição**, ou *request*, e a resposta, como *response*. É a mesma coisa. Este curso fica com "pedido".
:::

## O endereço

```text
https://fsilva-alt.github.io/android-03/api/receitas/1.json
```

| Parte | O que é |
| --- | --- |
| `https://fsilva-alt.github.io/android-03/api` | O endereço base: onde a API mora. É igual em todos os pedidos. |
| `/receitas/1.json` | O caminho: o que você quer. Aqui, a receita 1. |

O cardápio da API do curso tem três caminhos:

| Caminho | O que volta |
| --- | --- |
| `receitas.json` | A lista das doze receitas, resumidas. |
| `receitas/1.json` | A receita 1, completa. Vale de 1 a 12. |
| `imagens/brigadeiro.png` | O desenho de um prato. |

## O verbo

O verbo diz o que fazer com o endereço. `GET` é "me dê". Ele só lê: pedir a mesma receita dez vezes não muda nada no servidor.

| Verbo | Para |
| --- | --- |
| `GET` | Ler. |
| `POST` | Criar. |
| `PUT` | Trocar. |
| `DELETE` | Apagar. |

Este curso só usa o `GET`, e a API do curso só responde a ele.

## O código de status

Toda resposta traz um número de três algarismos. O primeiro diz a família:

| Família | Quer dizer | O mais comum |
| --- | --- | --- |
| `2xx` | Deu certo. | `200` |
| `4xx` | O pedido tem um problema. | `404`, não encontrado |
| `5xx` | O servidor teve um problema. | `500` |

`404` também é uma resposta: o servidor recebeu o pedido e avisou que não tem aquilo. Sem internet é outra história. O pedido nem chega, e não existe código nenhum.

## JSON

O conteúdo da resposta vem em **JSON**, um formato de texto que qualquer linguagem sabe ler. Um pedaço da receita 2:

```json
{
  "id": 2,
  "nome": "Pão de queijo",
  "minutos": 40,
  "vegetariana": true,
  "dica": null,
  "ingredientes": [
    "500 g de polvilho azedo",
    "1 xícara de leite"
  ]
}
```

| Peça | Como se escreve | No exemplo |
| --- | --- | --- |
| Objeto | Entre chaves. Dentro, pares `"nome": valor`, separados por vírgula. | A receita inteira |
| Lista | Entre colchetes. Dentro, valores separados por vírgula. | `ingredientes` |
| Texto | Entre aspas duplas. | `"Pão de queijo"` |
| Número | Sem aspas. | `40` |
| Verdadeiro ou falso | `true` ou `false`. | `vegetariana` |
| Vazio | `null`: o campo existe, mas está sem valor. | `dica` |

Um objeto pode ter listas, e uma lista pode ter objetos. `receitas.json` é uma lista com doze objetos.

## O que já vem pronto

| Arquivo | O quê |
| --- | --- |
| `MainActivity.kt` | A tela e as duas funções deste módulo. |
| `Garcom.kt` | A função `pedir(caminho)`, que faz o `GET` e devolve o código, o tipo e o conteúdo. Ela usa o Ktor, assunto do módulo 4. |

## Para saber mais

- [Uma visão geral do HTTP](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/Overview), na MDN: cliente, servidor, pedido e resposta.
- [Códigos de status de respostas HTTP](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/Status), na MDN: a lista completa.
- [Introdução ao JSON](https://www.json.org/json-pt.html): o formato inteiro em uma página.
- O [cardápio da API do curso](https://fsilva-alt.github.io/android-03/api/): os caminhos e os campos de uma receita.

## O desafio

O projeto tem dois `TODO`, numerados, em `MainActivity.kt`, logo depois da função `Resultado`.

:::steps
1. Rode o projeto e toque em **Pedir**. O Garçom traz a receita 1. O status aparece em cinza: "200 · Outro código".
2. **TODO 1.** Faça `significadoDe` devolver um texto para cada código:

   ```kotlin title="MainActivity.kt" hl_lines="2-6"
   fun significadoDe(codigo: Int): Int {
       return when (codigo) {
           200 -> R.string.deu_certo
           404 -> R.string.nao_encontrado
           else -> R.string.outro_codigo
       }
   }
   ```

   A função devolve um `Int` porque `R.string.deu_certo` é o número de um texto de `strings.xml`, como no curso anterior.
3. **TODO 2.** Logo abaixo, escolha a cor: verde para a família `2xx`, vermelho para o resto.

   ```kotlin title="MainActivity.kt" hl_lines="2"
   fun corDe(codigo: Int): Color {
       return if (codigo in 200..299) Verde else Vermelho
   }
   ```

   `codigo in 200..299` pergunta se o código está no intervalo. É o mesmo `..` de `(1..6).random()`.
4. Rode e toque em **Pedir**. Agora é "200 · Deu certo", em verde.
5. **Peça a lista.** No campo **Pedido**, troque o caminho por `receitas.json` e toque em **Pedir**. O conteúdo começa com `[`: é uma lista.
6. **Peça o que não existe.** Troque por `receitas/99.json`. Vem "404 · Não encontrado", em vermelho. O conteúdo é uma página HTML, e não JSON.
7. **Peça uma imagem.** Troque por `imagens/pudim.png`. O tipo passa a ser `image/png`: nem toda resposta é texto.
:::

:::tip Veja no Preview, sem rodar
`MainActivity.kt` termina com dois Previews. O `ResultadoPreview` mostra duas respostas de exemplo, uma `200` e uma `404`. Com o editor em **Split**, dá para ver ali o texto e a cor mudarem depois de cada `TODO`, antes de rodar o app. O painel Preview não faz pedidos: essas duas respostas estão escritas no código.
:::

:::tip O mesmo pedido, no navegador
A barra de endereços do navegador também faz um `GET`. Digite lá o endereço que o Garçom mostra em cinza, abaixo do campo, e compare as respostas.
:::

## Resultado

- [ ] Com `receitas/1.json`, aparece "200 · Deu certo", em verde.
- [ ] Com `receitas/99.json`, aparece "404 · Não encontrado", em vermelho.
- [ ] Com `receitas.json`, o conteúdo começa com `[`.

## Missão extra

:::exercise Sem internet
Ligue o modo avião do emulador e toque em **Pedir**. Que código aparece? Por quê? Desligue o modo avião ao terminar.
:::

:::solution
Nenhum: aparece "Sem resposta". O pedido não chegou ao servidor, então não houve resposta nem código de status. Um `404` é o servidor dizendo "não tenho"; aqui ninguém disse nada.

Em `Garcom.kt`, esse caso cai no `catch`. O módulo 8 explica.
:::

:::exercise A família 5xx
Acrescente ao `when` um caso para os erros do servidor, de 500 a 599, com o texto "Erro no servidor". O texto novo vai em `strings.xml`.
:::

:::solution
```xml title="strings.xml"
<string name="erro_no_servidor">Erro no servidor</string>
```

```kotlin title="MainActivity.kt" hl_lines="3"
200 -> R.string.deu_certo
404 -> R.string.nao_encontrado
in 500..599 -> R.string.erro_no_servidor
else -> R.string.outro_codigo
```

A API do curso nunca responde `5xx`, então aqui esse caso não dá para testar. Em outras APIs, ele aparece quando o servidor está fora do ar ou com defeito.
:::

## Teste o que aprendeu

:::quiz O app pede `receitas/99.json` e recebe `404`. O que aconteceu?
- [ ] O emulador está sem internet
- [x] O servidor recebeu o pedido e respondeu que essa receita não existe
- [ ] O app travou
- [ ] O JSON veio com defeito

`404` é uma resposta do servidor. Sem internet, não haveria código nenhum.
:::

:::quiz Em `"ingredientes": ["goma", "queijo"]`, o que é o valor de `ingredientes`?
- [ ] Um texto
- [ ] Um objeto
- [x] Uma lista de textos
- [ ] Um número

Colchetes marcam uma lista. Dentro dela, cada valor entre aspas é um texto.
:::

:::quiz De um pedido para outro, que parte do endereço muda?
- [ ] `https://`
- [ ] O endereço base, `fsilva-alt.github.io/android-03/api`
- [x] O caminho, como `/receitas/1.json`
- [ ] Nenhuma: o que muda é o verbo

O endereço base diz onde a API mora e é sempre o mesmo. O caminho diz o que você quer.
:::
