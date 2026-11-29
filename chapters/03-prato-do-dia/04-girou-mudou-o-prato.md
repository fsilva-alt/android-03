---
duration: 14
---

# Girou, mudou o prato

{.lead}
Abra o Prato do Dia, espere o prato chegar e gire o aparelho: o prato muda. Ao girar, o Android desmonta a tela e monta outra. A receita que estava em `remember` se perde, e o app faz outro pedido. O lugar dos dados de uma tela é o **ViewModel**, que continua existindo enquanto a tela gira.

::::columns
:::card Neste módulo
- `ViewModel`: os dados da tela, guardados fora da tela.
- `viewModelScope`: as corrotinas do ViewModel.
- `viewModel()`: como a tela recebe o seu ViewModel.
:::
:::card Projeto
- Abra `exercicios/07-girou-mudou-o-prato`.
- App **Prato do Dia**, que já busca um prato ao abrir. Quando o aparelho gira, ele busca outro.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/07-antes.png" alt="Tela do Prato do Dia, com o aparelho em pé, mostrando Romeu e Julieta"></div></div>
<figcaption>O app abriu, e o prato do dia é Romeu e Julieta.</figcaption>
</figure>
<figure class="figure deitada">
<div class="phone deitado"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/07-meio.png" alt="Tela do Prato do Dia, com o aparelho deitado, mostrando Bolo de fubá"></div></div>
<figcaption>Como começa: girou, e o prato virou bolo de fubá.</figcaption>
</figure>
<figure class="figure deitada">
<div class="phone deitado"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/07-depois.png" alt="Tela do Prato do Dia, com o aparelho deitado, mostrando Romeu e Julieta"></div></div>
<figcaption>Como fica: girou, e o prato continua o mesmo.</figcaption>
</figure>
</div>

## Girar é recomeçar

Para montar a tela com as medidas novas, o Android destrói a Activity e cria outra. A composição começa do zero:

| No código | Ao girar |
| --- | --- |
| `remember { mutableStateOf<Receita?>(null) }` | Volta a `null`: a receita se perde. |
| `LaunchedEffect(Unit)` | Roda de novo: outro pedido, outro sorteio. |

Além de trocar o prato, o app gasta internet para buscar o que já tinha.

:::note E o rememberSaveable?
Ele resiste ao giro, mas guarda só valores pequenos, como um número ou um texto curto. A resposta de um servidor não é para caber ali.
:::

## O ViewModel

Um **ViewModel** é uma classe que guarda os dados de uma tela. O Android o cria na primeira vez em que a tela pede e o mantém enquanto a tela existir, girando ou não. Ele só é descartado quando a tela é fechada de vez.

```kotlin
class PratoViewModel : ViewModel() {
    var receita by mutableStateOf<Receita?>(null)
        private set
}
```

| Peça | Papel |
| --- | --- |
| `: ViewModel()` | Faz da classe um ViewModel. |
| `mutableStateOf` | O estado de sempre. Aqui vai sem `remember`: quem lembra é o ViewModel. |
| `private set` | Só o ViewModel muda a receita. A tela apenas lê. |

## O pedido muda de lugar

```kotlin
init {
    sortear()
}

fun sortear() {
    viewModelScope.launch {
        receita = buscarReceita(numero = (1..12).random())
    }
}
```

| Peça | Papel |
| --- | --- |
| `viewModelScope` | O lugar das corrotinas do ViewModel. Elas atravessam o giro e são canceladas quando o ViewModel é descartado. |
| `init { … }` | Roda uma vez, quando o ViewModel é criado. Faz o papel que era do `LaunchedEffect(Unit)`. |

## A tela pede o ViewModel

```kotlin
@Composable
fun PratoDoDia(modifier: Modifier = Modifier, vm: PratoViewModel = viewModel()) {
    // …
    CartaoDaReceita(receita = vm.receita)
    Button(onClick = { vm.sortear() }) { /* … */ }
}
```

`viewModel()` devolve o ViewModel da tela: cria na primeira vez e, depois de um giro, entrega o mesmo.

A tela fica com dois trabalhos: mostrar o que o ViewModel guarda e avisar quando alguém toca. É a elevação de estado do curso anterior, um degrau acima.

| Onde guardar | Resiste ao giro? | Bom para |
| --- | --- | --- |
| `remember` | Não | Um detalhe da tela, que pode recomeçar. |
| `rememberSaveable` | Sim | Valores pequenos: um número, um texto digitado. |
| `ViewModel` | Sim | Os dados da tela e os pedidos que os buscam. |

:::note Só o necessário
Do ViewModel, este módulo traz o que basta para a receita não se perder. O curso seguinte volta a ele com mais calma.
:::

## Para saber mais

- [Visão geral do ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel?hl=pt-br): o que é e quanto tempo dura.
- [Onde elevar o estado](https://developer.android.com/develop/ui/compose/state-hoisting?hl=pt-br): quando o estado fica no composable e quando vai para o ViewModel.
- [Corrotinas e o ciclo de vida](https://developer.android.com/topic/libraries/architecture/coroutines?hl=pt-br): o `viewModelScope`.
- Codelab oficial: [ViewModel e estado no Compose](https://developer.android.com/codelabs/basic-android-kotlin-compose-viewmodel-and-state?hl=pt-br).

## O desafio

O projeto tem três `TODO`, numerados: dois em `PratoViewModel.kt` e um em `MainActivity.kt`.

:::steps
1. Rode o projeto. No emulador, confira se o giro automático está ligado: deslize do alto da tela para baixo e procure **Auto-rotate**. Espere o prato chegar e gire o emulador com os botões de girar da barra dele. O prato muda.
2. **TODO 1.** Abra `PratoViewModel.kt`. A receita passa a morar ali:

   ```kotlin title="PratoViewModel.kt"
   var receita by mutableStateOf<Receita?>(null)
       private set
   ```

3. **TODO 2.** Logo abaixo, o sorteio:

   ```kotlin title="PratoViewModel.kt"
   init {
       sortear()
   }

   fun sortear() {
       viewModelScope.launch {
           receita = buscarReceita(numero = (1..12).random())
       }
   }
   ```

4. Importe `mutableStateOf`, `viewModelScope`, `launch` e, sobre o `by`, `getValue` e `setValue`.
5. **TODO 3.** Em `MainActivity.kt`, faça `PratoDoDia` receber o ViewModel:

   ```kotlin title="MainActivity.kt"
   fun PratoDoDia(modifier: Modifier = Modifier, vm: PratoViewModel = viewModel()) {
   ```

6. Apague de `PratoDoDia` o que agora é do ViewModel: a linha de `receita`, a linha de `scope` e o `LaunchedEffect` inteiro.
7. Use o ViewModel no cartão e no botão:

   ```kotlin title="MainActivity.kt"
   CartaoDaReceita(receita = vm.receita)
   ```

   ```kotlin title="MainActivity.kt"
   Button(onClick = { vm.sortear() }) {
   ```

8. Importe `viewModel`. Rode, espere o prato e gire: ele fica.
:::

:::warning Qual viewModel importar?
O certo é `androidx.lifecycle.viewmodel.compose.viewModel`, com `v` minúsculo: é a função que entrega o ViewModel a um composable.
:::

:::tip O emulador não gira?
O giro automático precisa estar ligado no aparelho. No celular de verdade, ele fica no mesmo lugar: nos atalhos do alto da tela.
:::

## Resultado

- [ ] O app abre com um prato, como antes.
- [ ] Depois de girar, o prato é o mesmo.
- [ ] **Sortear** continua trocando o prato.
- [ ] `PratoDoDia` não tem mais `remember`, `scope` nem `LaunchedEffect`.

## Missão extra

:::exercise Quantos sorteios?
Conte no ViewModel quantos pratos já foram sorteados e mostre o total na tela, abaixo do botão. Gire o aparelho: a conta se mantém?
:::

:::solution
```kotlin title="PratoViewModel.kt" hl_lines="1 2 5"
var sorteios by mutableStateOf(0)
    private set

fun sortear() {
    sorteios++
    viewModelScope.launch {
        receita = buscarReceita(numero = (1..12).random())
    }
}
```

```kotlin title="MainActivity.kt"
Text(text = "Pratos sorteados: ${vm.sorteios}")
```

A conta se mantém: ela mora no ViewModel, e o ViewModel não é refeito no giro.
:::

:::exercise Feche de verdade
Feche o app pela lista de recentes e abra de novo. O prato é o mesmo de antes? Por quê?
:::

:::solution
Não. Fechar o app pela lista de recentes encerra a tela de vez, e o ViewModel é descartado junto. Na abertura seguinte, o Android cria outro, e o `init` faz um sorteio novo.

O ViewModel guarda os dados enquanto a tela existe. Para guardar entre uma abertura e outra, os dados teriam de ir para o armazenamento do aparelho.
:::

## Teste o que aprendeu

:::quiz A receita está em um ViewModel, e o aparelho gira. O que acontece?
- [ ] O ViewModel é recriado, e o app faz outro pedido
- [x] A tela é montada de novo e recebe o mesmo ViewModel, com a mesma receita
- [ ] A receita volta a `null`
- [ ] O app fecha

O giro refaz a Activity e a composição, mas não o ViewModel. `viewModel()` entrega o que já existia.
:::

:::quiz O que o `init { sortear() }` faz?
- [ ] Sorteia a cada recomposição
- [ ] Sorteia a cada giro
- [x] Sorteia uma vez, quando o ViewModel é criado
- [ ] Sorteia quando o botão é tocado

O bloco `init` roda na criação do objeto. Como o ViewModel é criado uma vez por tela, o pedido inicial também acontece uma vez.
:::

:::quiz Para que serve o `private set` em `var receita`?
- [ ] Para a receita resistir ao giro
- [ ] Para esconder a receita da tela
- [x] Para só o ViewModel poder mudar a receita, enquanto a tela apenas lê
- [ ] Para a receita ser salva no aparelho

Com o `private set`, toda mudança passa pelas funções do ViewModel, como `sortear()`.
:::
