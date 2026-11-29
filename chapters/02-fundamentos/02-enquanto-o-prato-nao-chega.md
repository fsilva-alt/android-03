---
duration: 14
---

# Enquanto o prato não chega

{.lead}
Um pedido à internet demora. Pode ser meio segundo, podem ser dez. Enquanto a resposta não vem, o app precisa continuar funcionando. Em Kotlin, quem cuida dessa espera são as **corrotinas**. Neste módulo a demora é de mentira, três segundos contados no relógio, para a espera ficar bem visível.

::::columns
:::card Neste módulo
- `delay`: uma espera que não trava a tela.
- `suspend`: a marca das funções que podem esperar.
- `scope.launch`: onde uma corrotina começa.
:::
:::card Projeto
- Abra `exercicios/03-enquanto-o-prato-nao-chega`.
- App **Pedido**. O prato chega no instante do toque; falta a espera.
- É o único módulo que não usa a internet.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/03-antes.png" alt="Tela do app Pedido com um prato vazio, o texto Faça o seu pedido, o botão Pedir e o botão Comer um pão de queijo"></div></div>
<figcaption>Como começa: um toque em Pedir, e o prato aparece na hora.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/03-meio.png" alt="Tela do app Pedido com um indicador de carregamento, o texto Preparando, o botão Pedir apagado e três pães de queijo comidos"></div></div>
<figcaption>Como fica: a cozinha leva três segundos, e dá para comer pão de queijo enquanto isso.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/03-depois.png" alt="Tela do app Pedido com uma coxinha e o texto Chegou"></div></div>
<figcaption>Três segundos depois, o prato chega.</figcaption>
</figure>
</div>

## Esperar sem travar

O app desenha a tela e atende aos toques em uma fila só, a **thread principal**. Se um código ocupar essa fila por três segundos, nada mais anda: a tela não é redesenhada e os botões não respondem.

Uma **corrotina** é um bloco de código que sabe esperar de outro jeito. Quando chega a uma espera, ela sai da fila, deixa o resto do app trabalhar e volta depois, do ponto em que parou.

```kotlin
passo = 2          // mostra "Preparando…"
delay(3000)        // espera 3 segundos, fora da fila
passo = 3          // volta e mostra o prato
```

O código continua sendo lido de cima para baixo. A espera fica no meio, e a tela segue viva.

## delay e suspend

`delay(3000)` espera 3000 milissegundos. Ela é uma função **`suspend`**: uma função que pode parar no meio e continuar depois.

```kotlin
suspend fun prepararPrato() {
    delay(3000)
}
```

| | |
| --- | --- |
| `suspend` | Marca a função: "posso esperar". |
| Quem pode chamar | Só uma corrotina, ou outra função `suspend`. |

Chamar uma função `suspend` de um lugar comum, como um `onClick`, não compila. O Android Studio sublinha em vermelho e explica: *Suspend function … can only be called from a coroutine or another suspend function.*

## scope.launch: onde a corrotina começa

```kotlin
val scope = rememberCoroutineScope()

Button(
    onClick = {
        scope.launch {
            // aqui dentro é uma corrotina
        }
    }
) { /* … */ }
```

| Peça | Papel |
| --- | --- |
| `rememberCoroutineScope()` | Devolve o lugar onde as corrotinas desta tela rodam. Se a tela sair, elas são canceladas. |
| `scope.launch { … }` | Começa uma corrotina. O `onClick` termina na hora; o bloco segue por conta própria. |

:::note Por que isso vem antes do Ktor
Buscar dados na internet é uma espera, como o `delay`. As funções do Ktor que fazem pedidos são `suspend`, e o que você fizer aqui com três segundos de mentira vale para um pedido de verdade.
:::

:::note Só o necessário
Este módulo traz das corrotinas o que um pedido à internet precisa. A thread principal, o que a trava e as outras formas de usar corrotinas são assunto do curso seguinte.
:::

## Para saber mais

- [Corrotinas do Kotlin no Android](https://developer.android.com/kotlin/coroutines?hl=pt-br): o que são e por que o Android as recomenda.
- [Noções básicas de corrotinas](https://kotlinlang.org/docs/coroutines-basics.html), na documentação do Kotlin (em inglês).
- [Efeitos colaterais no Compose](https://developer.android.com/develop/ui/compose/side-effects?hl=pt-br#remembercoroutinescope): `rememberCoroutineScope` e corrotinas disparadas por um toque.
- Codelab oficial: [Introdução às corrotinas no Playground do Kotlin](https://developer.android.com/codelabs/basic-android-kotlin-compose-coroutines-kotlin-playground?hl=pt-br).

## O desafio

O projeto tem três `TODO`, numerados, todos em `MainActivity.kt`.

:::steps
1. Rode o projeto e toque em **Pedir**. O prato chega no mesmo instante: o passo pula do 1 para o 3.
2. **TODO 1.** No `onClick` de **Pedir**, ponha a espera entre os dois passos:

   ```kotlin title="MainActivity.kt" hl_lines="2 3"
   onClick = {
       passo = 2
       delay(3000)
       passo = 3
   },
   ```

3. Importe `delay` com <kbd>Alt</kbd>+<kbd>Enter</kbd>. Ele continua vermelho. Passe o mouse por cima e leia a mensagem: o `onClick` não é uma corrotina.
4. **TODO 2.** Acima da `Column`, crie o lugar das corrotinas:

   ```kotlin title="MainActivity.kt"
   val scope = rememberCoroutineScope()
   ```

5. Volte ao `onClick` e ponha as três linhas dentro de `scope.launch`:

   ```kotlin title="MainActivity.kt" hl_lines="2 6"
   onClick = {
       scope.launch {
           passo = 2
           delay(3000)
           passo = 3
       }
   },
   ```

6. Importe `rememberCoroutineScope` e `launch`. Rode e toque em **Pedir**. "Preparando…" fica três segundos na tela. Durante a espera, toque em **Comer um pão de queijo**: o contador sobe. A tela não travou.
7. **TODO 3.** Dê um nome à espera. No fim do arquivo, crie a função:

   ```kotlin title="MainActivity.kt"
   suspend fun prepararPrato() {
       delay(3000)
   }
   ```

8. No `onClick`, troque `delay(3000)` por `prepararPrato()`. Rode de novo: o app faz o mesmo, e o código agora diz o que aquela espera significa.
:::

:::tip Qual launch importar?
O <kbd>Alt</kbd>+<kbd>Enter</kbd> pode oferecer mais de um `launch`. O certo é `kotlinx.coroutines.launch`.
:::

## Resultado

- [ ] Depois do toque em **Pedir**, aparece "Preparando…" por três segundos, e então o prato.
- [ ] Durante a espera, **Comer um pão de queijo** continua contando.
- [ ] Durante a espera, o botão **Pedir** fica apagado.

## Missão extra

:::exercise E se a espera travasse?
`Thread.sleep(3000)` também espera três segundos, mas sem sair da fila. Em `prepararPrato()`, troque `delay(3000)` por `Thread.sleep(3000)`, rode e toque em **Pedir**. Tente comer um pão de queijo durante a espera. O que mudou? Volte para o `delay` ao terminar.
:::

:::solution
O app congela por três segundos. "Preparando…" nem chega a aparecer, e os toques em **Comer um pão de queijo** só são contados depois que o prato chega.

`Thread.sleep` ocupa a thread principal: enquanto ele não termina, a tela não é redesenhada e nenhum toque é atendido. O `delay` espera sem ocupar a fila.
:::

:::exercise A mesa é limpa
Dois segundos depois de o prato chegar, faça o app voltar sozinho para "Faça o seu pedido".
:::

:::solution
```kotlin title="MainActivity.kt" hl_lines="5 6"
scope.launch {
    passo = 2
    prepararPrato()
    passo = 3
    delay(2000)
    passo = 1
}
```

Uma corrotina pode ter quantas esperas precisar. O código continua em ordem, uma linha depois da outra.
:::

## Teste o que aprendeu

:::quiz O que acontece ao chamar `delay(3000)` direto em um `onClick`, fora de `scope.launch`?
- [ ] O app espera três segundos, travado
- [ ] O app ignora a espera
- [x] O código não compila
- [ ] O app fecha ao tocar no botão

`delay` é uma função `suspend`, e essas só podem ser chamadas de uma corrotina ou de outra função `suspend`. O erro aparece antes de o app rodar.
:::

:::quiz Enquanto uma corrotina está parada em um `delay`, o que acontece com o resto do app?
- [ ] Fica parado junto
- [x] Continua funcionando: a tela é redesenhada e os toques são atendidos
- [ ] Só os botões funcionam; a tela não muda
- [ ] O app vai para segundo plano

Na espera, a corrotina sai da fila da thread principal e só volta quando o tempo acaba.
:::

:::quiz O que `scope.launch { … }` faz?
- [ ] Espera o bloco terminar e só então deixa o `onClick` acabar
- [x] Começa uma corrotina com o bloco e deixa o `onClick` terminar na hora
- [ ] Roda o bloco a cada recomposição
- [ ] Transforma o `onClick` em uma função `suspend`

O toque termina imediatamente. O bloco segue por conta própria e pode esperar o quanto precisar.
:::
