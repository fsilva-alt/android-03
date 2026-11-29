---
duration: 10
---

# Sem apertar nada

{.lead}
O Prato do Dia abre vazio e fica esperando um toque. Um app que mostra dados da internet costuma abrir já buscando. Para fazer um pedido assim que a tela aparece, sem botão nenhum, o Compose tem o `LaunchedEffect`.

::::columns
:::card Neste módulo
- `LaunchedEffect`: uma corrotina que começa quando o composable entra na tela.
- A chave: o que faz o efeito rodar de novo.
:::
:::card Projeto
- Abra `exercicios/06-sem-apertar-nada`.
- App **Prato do Dia**, com a receita em um cartão. Ele só busca quando alguém toca em **Sortear**.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/06-antes.png" alt="Tela do Prato do Dia com o texto Toque em Sortear e o botão Sortear"></div></div>
<figcaption>Como começa: o app abre sem prato nenhum.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/06-depois.png" alt="Tela do Prato do Dia com o nome Pudim de leite, a linha Doce · 90 min, a linha 10 fatias e o botão Sortear"></div></div>
<figcaption>Como fica: o app abre e, um instante depois, o prato já está lá.</figcaption>
</figure>
</div>

## O que já vem pronto

O cliente e o pedido saíram de `MainActivity.kt` e ganharam um arquivo só deles:

```kotlin title="Api.kt"
suspend fun buscarReceita(numero: Int): Receita {
    return cliente.get("$API/receitas/$numero.json").body()
}
```

É o código dos módulos 4 e 5, agora com nome. `buscarReceita` é `suspend` porque `get` e `body` são.

| Arquivo | O quê |
| --- | --- |
| `Api.kt` | O endereço da API, o cliente e a função `buscarReceita`. |
| `Receita.kt` | A `data class` do módulo 5. |
| `MainActivity.kt` | A tela. É o arquivo deste módulo. |

:::note Um Preview com receita de exemplo
O painel Preview do Android Studio não tem internet. Por isso o Preview do fim de `MainActivity.kt` não mostra a tela inteira: ele mostra só o `CartaoDaReceita`, com uma receita escrita no código. É o jeito de ver, sem rodar o app, uma parte da tela que depende do servidor.
:::

## Por que não chamar direto

Escrever `receita = buscarReceita(…)` solto, no meio do composable, não funciona, por dois motivos:

- `buscarReceita` é `suspend`, e um composable não é uma corrotina. Nem compila.
- Um composable roda de novo a cada recomposição. Se compilasse, o pedido seria repetido sem parar.

## LaunchedEffect

```kotlin
LaunchedEffect(Unit) {
    receita = buscarReceita(numero = (1..12).random())
}
```

| Peça | Papel |
| --- | --- |
| `LaunchedEffect` | Começa uma corrotina quando o composable entra na tela. Nas recomposições seguintes, não roda de novo. Se o composable sair da tela, a corrotina é cancelada. |
| `Unit` | A **chave**. O efeito roda de novo quando a chave muda. `Unit` nunca muda: o efeito roda uma vez só. |
| O bloco | Uma corrotina. Pode chamar funções `suspend`. |

Com o `scope.launch` do módulo 3, são dois jeitos de começar uma corrotina em uma tela:

| Para | Use |
| --- | --- |
| Fazer algo quando alguém toca | `scope.launch`, dentro do `onClick` |
| Fazer algo quando a tela aparece | `LaunchedEffect` |

## Para saber mais

- [Efeitos colaterais no Compose](https://developer.android.com/develop/ui/compose/side-effects?hl=pt-br#launchedeffect): `LaunchedEffect` e as suas chaves.
- [Ciclo de vida dos composables](https://developer.android.com/develop/ui/compose/lifecycle?hl=pt-br): o que é entrar na tela, recompor e sair.

## O desafio

O projeto tem dois `TODO`, numerados, em `MainActivity.kt`.

:::steps
1. Rode o projeto. A tela abre com "Toque em Sortear."
2. **TODO 1.** Em `PratoDoDia`, antes da `Column`, busque uma receita assim que a tela aparecer:

   ```kotlin title="MainActivity.kt"
   LaunchedEffect(Unit) {
       receita = buscarReceita(numero = (1..12).random())
   }
   ```

3. Importe `LaunchedEffect` e rode. O prato aparece sozinho.
4. O convite "Toque em Sortear." ainda pisca na tela antes de o prato chegar, e deixou de fazer sentido. **TODO 2.** Em `CartaoDaReceita`, troque o texto:

   ```kotlin title="MainActivity.kt"
   Text(text = stringResource(R.string.buscando))
   ```

5. Rode de novo. Feche o app e abra algumas vezes: cada abertura traz um prato.
:::

## Resultado

- [ ] O app abre e mostra um prato sem nenhum toque.
- [ ] Enquanto o prato não chega, aparece "Buscando o prato do dia…".
- [ ] **Sortear** continua trocando o prato.

## Missão extra

:::exercise A chave que muda
Faça o botão só sortear o número e deixe o pedido por conta do efeito: quando o número mudar, o efeito busca a receita nova.
:::

:::solution
```kotlin title="MainActivity.kt"
var numero by remember { mutableStateOf((1..12).random()) }
var receita by remember { mutableStateOf<Receita?>(null) }

LaunchedEffect(numero) {
    receita = buscarReceita(numero)
}
```

```kotlin title="MainActivity.kt"
Button(onClick = { numero = (1..12).random() }) {
```

A chave agora é `numero`. Cada vez que ele muda, o efeito roda de novo e busca a receita daquele número. O `scope` deixa de ser necessário.

Um detalhe: se o sorteio repetir o número, a chave não muda, e nada acontece.
:::

:::exercise Gire o aparelho
Com um prato na tela, gire o emulador. O que acontece? Por quê?
:::

:::solution
O prato muda. Girar faz o Android montar a tela de novo: o `remember` esquece a receita, e o `LaunchedEffect` roda outra vez, com outro sorteio. O próximo módulo resolve.
:::

## Teste o que aprendeu

:::quiz A tela está aberta e é recomposta dez vezes. Quantas vezes o bloco de `LaunchedEffect(Unit)` roda?
- [x] Uma
- [ ] Dez
- [ ] Onze
- [ ] Nenhuma

O efeito roda quando o composable entra na tela e só repete se a chave mudar. `Unit` não muda.
:::

:::quiz Por que `buscarReceita` não pode ser chamada direto no corpo do composable?
- [ ] Porque ela devolve uma `Receita`
- [ ] Porque o `Scaffold` não deixa
- [x] Porque ela é `suspend`, e o corpo de um composable não é uma corrotina
- [ ] Porque o cliente está em outro arquivo

Funções `suspend` só podem ser chamadas de uma corrotina. O `LaunchedEffect` cria uma, ligada ao tempo em que o composable fica na tela.
:::
