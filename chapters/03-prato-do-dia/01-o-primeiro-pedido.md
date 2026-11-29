---
duration: 18
---

# O primeiro pedido

{.lead}
O **Prato do Dia** sorteia um número de 1 a 12, mas não sabe que receita é essa: as receitas estão no servidor. Neste módulo o app faz o seu primeiro pedido. Quem leva e traz é o **Ktor**, a biblioteca de rede da JetBrains, escrita em Kotlin.

::::columns
:::card Neste módulo
- A biblioteca no Gradle e a permissão de internet.
- `HttpClient`: o cliente que faz os pedidos.
- `get` e `bodyAsText()`: o pedido e o texto da resposta.
:::
:::card Projeto
- Abra `exercicios/04-o-primeiro-pedido`.
- App **Prato do Dia**. O botão sorteia um número; a caixa da resposta está vazia.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/04-antes.png" alt="Tela do Prato do Dia com o texto Receita 9, o botão Sortear e uma caixa com o texto A resposta do servidor vai aparecer aqui"></div></div>
<figcaption>Como começa: o número muda, e a caixa continua vazia.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/04-depois.png" alt="Tela do Prato do Dia com o texto Receita 12 e, na caixa, o JSON da receita Romeu e Julieta"></div></div>
<figcaption>Como fica: a cada sorteio, o texto que o servidor mandou.</figcaption>
</figure>
</div>

## Três preparos

Antes do primeiro pedido, o projeto precisa de três coisas:

| O quê | Onde | Para quê |
| --- | --- | --- |
| A biblioteca | `app/build.gradle.kts` | Trazer o Ktor para o projeto. |
| A permissão | `AndroidManifest.xml` | Avisar ao Android que o app usa a internet. |
| O cliente | No código | Ter quem faça os pedidos. |

## A biblioteca

```kotlin
implementation(libs.ktor.client.core)
implementation(libs.ktor.client.okhttp)
```

| Linha | O que traz |
| --- | --- |
| `ktor.client.core` | O Ktor em si: o cliente, o `get`, a resposta. |
| `ktor.client.okhttp` | O **motor**: a peça que abre a conexão de verdade. O Ktor tem vários; no Android, o mais usado é o OkHttp. |

Os nomes `libs.ktor…` vêm do catálogo de versões, o arquivo `gradle/libs.versions.toml`, que já tem o Ktor anotado:

```toml
[versions]
ktor = "3.6.2"

[libraries]
ktor-client-core = { group = "io.ktor", name = "ktor-client-core", version.ref = "ktor" }
ktor-client-okhttp = { group = "io.ktor", name = "ktor-client-okhttp", version.ref = "ktor" }
```

O catálogo diz que bibliotecas e versões existem. O `build.gradle.kts` diz quais delas este app usa.

## A permissão

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Um app Android só usa a internet se declarar isso no manifesto. Essa permissão não abre nenhuma pergunta para a pessoa: basta a linha.

:::note O OkHttp também declara
A biblioteca do OkHttp traz essa mesma linha no manifesto dela, e o Android junta os manifestos ao montar o app. Por isso este projeto funcionaria mesmo sem a sua declaração. Declare assim mesmo: quem usa a internet é o seu app, e isso não deve depender de um detalhe de uma biblioteca. Com o `AndroidManifest.xml` aberto, a aba **Merged Manifest**, embaixo do editor, mostra o resultado da junção.
:::

## O cliente

```kotlin
val cliente = HttpClient(OkHttp)
```

- `HttpClient` é quem faz os pedidos. `OkHttp` é o motor escolhido.
- Criar um cliente custa caro. O app cria **um** e usa o mesmo em todos os pedidos. Por isso a linha fica fora das funções, no começo do arquivo.

## O pedido

```kotlin
val resposta = cliente.get("$API/receitas/7.json")
val texto = resposta.bodyAsText()
```

| Código | O que faz |
| --- | --- |
| `cliente.get(endereco)` | Faz um `GET` e espera a resposta. |
| `resposta.bodyAsText()` | Lê o conteúdo da resposta como texto. |

As duas são funções `suspend`: só podem ser chamadas dentro de uma corrotina, como o `delay` do módulo 3. No toque de um botão, isso quer dizer `scope.launch`:

```kotlin
scope.launch {
    resposta = cliente.get("$API/receitas/$numero.json").bodyAsText()
}
```

`"$API/receitas/$numero.json"` monta o endereço: `$API` e `$numero` são trocados pelos seus valores. Com o número 7, o pedido vai para `…/api/receitas/7.json`.

:::note A resposta traz mais que o texto
O que `get` devolve é a resposta inteira. `resposta.status` é o código de status do módulo 2, e `resposta.status.value` é o número, como 200.
:::

## Para saber mais

- [Criar e configurar um cliente](https://ktor.io/docs/client-create-and-configure.html), na documentação do Ktor (em inglês).
- [Fazer pedidos](https://ktor.io/docs/client-requests.html) e [receber respostas](https://ktor.io/docs/client-responses.html), também do Ktor.
- [Motores do cliente](https://ktor.io/docs/client-engines.html): o que é um motor e quais existem.
- [Conectar-se à rede](https://developer.android.com/develop/connectivity/network-ops/connecting?hl=pt-br): a permissão de internet no Android.
- [Catálogos de versões](https://developer.android.com/build/migrate-to-catalogs?hl=pt-br): o `libs.versions.toml`.

## O desafio

O projeto tem quatro `TODO`, numerados: um em `app/build.gradle.kts`, um em `AndroidManifest.xml` e dois em `MainActivity.kt`.

:::steps
1. Rode o projeto e toque em **Sortear**. O número muda; a caixa continua vazia.
2. **TODO 1.** Abra o `build.gradle.kts` do app: em **Gradle Scripts**, é o que traz **(Module :app)** ao lado do nome. Em `dependencies`, acrescente o Ktor:

   ```kotlin title="app/build.gradle.kts" hl_lines="2 3"
   implementation(libs.androidx.lifecycle.runtime.ktx)
   implementation(libs.ktor.client.core)
   implementation(libs.ktor.client.okhttp)
   ```

3. Clique em **Sync Now**, na faixa que aparece no alto do editor, e espere a sincronização terminar.
4. **TODO 2.** Abra `AndroidManifest.xml`, em **app › manifests**, e declare a permissão, antes de `<application`:

   ```xml title="AndroidManifest.xml"
   <uses-permission android:name="android.permission.INTERNET" />
   ```

5. **TODO 3.** Em `MainActivity.kt`, abaixo de `API`, crie o cliente:

   ```kotlin title="MainActivity.kt"
   val cliente = HttpClient(OkHttp)
   ```

6. **TODO 4.** No `onClick` de **Sortear**, peça a receita sorteada:

   ```kotlin title="MainActivity.kt" hl_lines="3-5"
   onClick = {
       numero = (1..12).random()
       scope.launch {
           resposta = cliente.get("$API/receitas/$numero.json").bodyAsText()
       }
   }
   ```

7. Importe com <kbd>Alt</kbd>+<kbd>Enter</kbd> o que ficou vermelho. Ao final, o arquivo ganha estas cinco linhas:

   ```kotlin title="MainActivity.kt"
   import io.ktor.client.HttpClient
   import io.ktor.client.engine.okhttp.OkHttp
   import io.ktor.client.request.get
   import io.ktor.client.statement.bodyAsText
   import kotlinx.coroutines.launch
   ```

8. Rode e toque em **Sortear**. O texto que o servidor mandou aparece na caixa.
:::

:::warning Qual OkHttp importar?
O <kbd>Alt</kbd>+<kbd>Enter</kbd> oferece dois. O certo é `io.ktor.client.engine.okhttp.OkHttp`, o motor do Ktor. O outro, `okhttp3.OkHttp`, é da biblioteca OkHttp e não serve aqui.
:::

:::tip HttpClient não aparece no Alt+Enter?
O Android Studio só conhece o Ktor depois da sincronização. Confira as duas linhas do `build.gradle.kts` e sincronize de novo, em **File › Sync Project with Gradle Files**.
:::

## Resultado

- [ ] O projeto sincroniza com as duas linhas do Ktor.
- [ ] Cada toque em **Sortear** mostra na caixa o JSON de uma receita.
- [ ] O `"id"` do JSON é o número sorteado.

## Missão extra

:::exercise O cardápio inteiro
Acrescente um segundo botão, **Ver todas**, que pede `receitas.json` e mostra a resposta na mesma caixa.
:::

:::solution
```kotlin title="MainActivity.kt"
OutlinedButton(
    onClick = {
        scope.launch {
            resposta = cliente.get("$API/receitas.json").bodyAsText()
        }
    }
) {
    Text(text = "Ver todas")
}
```

O cliente é o mesmo; só o caminho muda. A lista é mais comprida que a tela, e a caixa rola.
:::

:::exercise A receita 99
Troque o sorteio por `numero = 99`, rode e toque em **Sortear**. O que aparece na caixa? O app fechou? Desfaça ao terminar.
:::

:::solution
Aparece a página HTML do erro 404, e o app continua aberto. Para o Ktor, um `404` é uma resposta como outra qualquer: ele entrega o que o servidor mandou. Conferir se deu certo é trabalho do seu código, com `resposta.status`.
:::

## Teste o que aprendeu

:::quiz Por que `cliente.get(…)` fica dentro de `scope.launch { … }`?
- [ ] Porque o Ktor só funciona com botões
- [x] Porque `get` é uma função `suspend`: ela espera a resposta, e essa espera não pode travar a tela
- [ ] Para o pedido ir mais rápido
- [ ] Porque o `Scaffold` exige

`get` só termina quando a resposta chega. Como toda função `suspend`, ela precisa de uma corrotina, e `scope.launch` cria uma.
:::

:::quiz Para que serve a linha `implementation(libs.ktor.client.okhttp)`?
- [ ] Para dar a permissão de internet ao app
- [ ] Para transformar JSON em objetos
- [x] Para trazer o motor, a peça que abre a conexão de verdade
- [ ] Para mostrar imagens

O `ktor.client.core` traz o cliente; o motor é escolhido à parte. Sem um motor no projeto, o cliente não tem como chegar à rede.
:::

:::quiz Onde o `HttpClient` deve ser criado?
- [ ] Dentro do `onClick`, um para cada toque
- [ ] Dentro do composable, a cada recomposição
- [x] Uma vez, fora das funções, para o app inteiro usar
- [ ] No `AndroidManifest.xml`

Criar um cliente custa caro. Um só atende a todos os pedidos do app.
:::
