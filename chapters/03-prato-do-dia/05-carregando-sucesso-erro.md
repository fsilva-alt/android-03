---
duration: 18
---

# Carregando, sucesso, erro

{.lead}
Ligue o modo avião e toque em **Sortear**: o app fecha. O pedido falhou, ninguém tratou a falha, e o Android encerrou o app. Um pedido à internet tem três momentos, e a tela precisa ter o que mostrar em cada um: enquanto a resposta não vem, quando ela chega e quando dá errado.

::::columns
:::card Neste módulo
- `sealed interface`: um tipo com um número fechado de formas.
- `try` e `catch`: o que fazer quando o pedido falha.
- `when`: uma tela para cada estado.
:::
:::card Projeto
- Abra `exercicios/08-carregando-sucesso-erro`.
- App **Prato do Dia**, com o ViewModel do módulo 7. Sem internet, ele fecha.
:::
::::

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/08-carregando.png" alt="Tela do Prato do Dia com um indicador de carregamento no lugar da receita"></div></div>
<figcaption>Carregando: o pedido saiu, e a resposta ainda não chegou.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/08-sucesso.png" alt="Tela do Prato do Dia com o nome Bolo de fubá, a linha Doce · 50 min e a linha 10 fatias"></div></div>
<figcaption>Sucesso: a receita chegou.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/08-erro.png" alt="Tela do Prato do Dia com o aviso, em vermelho, Não deu para buscar o prato. Confira a internet e toque em Sortear"></div></div>
<figcaption>Erro: o pedido falhou, e o app continua de pé.</figcaption>
</figure>
</div>

## Três momentos

| Momento | O que o app faz hoje | O que deveria fazer |
| --- | --- | --- |
| O pedido saiu, a resposta não chegou | Mostra "Buscando…" na primeira vez; depois, o prato antigo. | Mostrar um indicador de carregamento. |
| A resposta chegou | Mostra a receita. | Mostrar a receita. |
| O pedido falhou | Fecha. | Avisar e deixar tentar de novo. |

Hoje o ViewModel guarda só `receita: Receita?`. O `null` quer dizer "ainda não chegou", e não sobra jeito de dizer "deu errado".

## Um tipo com três formas

```kotlin
sealed interface Estado {
    data object Carregando : Estado
    data class Sucesso(val receita: Receita) : Estado
    data object Erro : Estado
}
```

| Peça | Papel |
| --- | --- |
| `sealed interface Estado` | Um tipo cujas formas são só as que estão ali dentro. Não existe um quarto estado. |
| `data object Carregando` | Uma forma sem dados: o nome basta. |
| `data class Sucesso(val receita: Receita)` | Uma forma que carrega um dado. A receita só existe no sucesso. |

A tela está sempre em um desses estados, e só em um. O `null` some: quem está em `Sucesso` tem receita.

## try e catch

Quando o pedido falha, `buscarReceita` lança uma **exceção**: ela para no meio e avisa quem chamou. Se ninguém tratar, o app fecha.

```kotlin
try {
    val receita = buscarReceita(numero)
    estado = Estado.Sucesso(receita)
} catch (e: Exception) {
    estado = Estado.Erro
}
```

- O `try` tenta. Se tudo correr bem, o `catch` é ignorado.
- Se uma linha do `try` lançar uma exceção, o resto do `try` é pulado, e o `catch` roda.

Sem internet, servidor fora do ar, resposta que não era a esperada: tudo isso chega como exceção e cai no mesmo `catch`.

## Uma tela para cada estado

```kotlin
when (val estado = vm.estado) {
    Estado.Carregando -> CircularProgressIndicator()
    is Estado.Sucesso -> CartaoDaReceita(receita = estado.receita)
    Estado.Erro -> Text(text = "Não deu para buscar o prato.")
}
```

| Peça | Papel |
| --- | --- |
| `val estado = vm.estado` | Guarda o estado em um nome, para usar dentro do `when`. |
| `is Estado.Sucesso` | Pergunta: "é um `Sucesso`?" Dentro desse ramo, `estado.receita` existe. |
| Sem `else` | O `when` conhece as três formas. Se faltar uma, o código não compila. |

`CircularProgressIndicator()` é o indicador de carregamento do Material 3: o círculo que gira.

## Para saber mais

- [Classes e interfaces seladas](https://kotlinlang.org/docs/sealed-classes.html) e [exceções](https://kotlinlang.org/docs/exceptions.html), na documentação do Kotlin (em inglês).
- [Camada de UI](https://developer.android.com/topic/architecture/ui-layer?hl=pt-br): o estado da tela como um objeto só.
- [Indicadores de progresso](https://developer.android.com/develop/ui/compose/components/progress?hl=pt-br): `CircularProgressIndicator` e `LinearProgressIndicator`.
- Codelab oficial: [Buscar dados da Internet](https://developer.android.com/codelabs/basic-android-kotlin-compose-getting-data-internet?hl=pt-br), que monta os mesmos três estados em outro app.

## O desafio

O projeto tem quatro `TODO`, numerados: um em `Estado.kt`, um em `PratoViewModel.kt` e dois em `MainActivity.kt`.

:::steps
1. Rode o projeto. No emulador, ligue o **modo avião** e toque em **Sortear**. O app fecha. No **Logcat**, em vermelho, está `FATAL EXCEPTION`. Desligue o modo avião.
2. **TODO 1.** Abra `Estado.kt` e escreva os três estados:

   ```kotlin title="Estado.kt"
   sealed interface Estado {
       data object Carregando : Estado
       data class Sucesso(val receita: Receita) : Estado
       data object Erro : Estado
   }
   ```

3. **TODO 2.** Em `PratoViewModel.kt`, troque a receita pelo estado:

   ```kotlin title="PratoViewModel.kt"
   var estado: Estado by mutableStateOf(Estado.Carregando)
       private set
   ```

   O `: Estado` é necessário. Sem ele, o Kotlin entenderia que esse estado só pode ser `Carregando`.
4. Ainda no ViewModel, cada desfecho do pedido vira um estado:

   ```kotlin title="PratoViewModel.kt" hl_lines="2 4-9"
   fun sortear() {
       estado = Estado.Carregando
       viewModelScope.launch {
           try {
               val receita = buscarReceita(numero = (1..12).random())
               estado = Estado.Sucesso(receita)
           } catch (e: Exception) {
               estado = Estado.Erro
           }
       }
   }
   ```

5. **TODO 3.** Em `MainActivity.kt`, dentro do `Box`, troque o cartão por uma coisa para cada estado:

   ```kotlin title="MainActivity.kt"
   when (val estado = vm.estado) {
       Estado.Carregando -> CircularProgressIndicator()
       is Estado.Sucesso -> CartaoDaReceita(receita = estado.receita)
       Estado.Erro -> Text(
           text = stringResource(R.string.erro),
           color = MaterialTheme.colorScheme.error,
           textAlign = TextAlign.Center
       )
   }
   ```

6. **TODO 4.** O cartão agora só aparece no sucesso, e ali sempre há receita. Tire o `?` do parâmetro e o `if`:

   ```kotlin title="MainActivity.kt"
   @Composable
   fun CartaoDaReceita(receita: Receita) {
       Column(horizontalAlignment = Alignment.CenterHorizontally) {
           Text(
               text = receita.nome,
               style = MaterialTheme.typography.headlineLarge
           )
           Text(text = stringResource(R.string.detalhes, receita.categoria, receita.minutos))
           Text(text = receita.porcoes)
       }
   }
   ```

7. Importe `CircularProgressIndicator` e `TextAlign`. Rode: o prato aparece.
8. **Veja o erro.** Ligue o modo avião e toque em **Sortear**. O aviso aparece, e o app continua aberto. Desligue o modo avião, espere a internet voltar e toque de novo: o prato volta.
9. **Veja o carregamento.** A internet costuma ser rápida, e o indicador mal aparece. Para vê-lo girar, ponha uma espera antes do pedido, dentro do `try`:

   ```kotlin title="PratoViewModel.kt" hl_lines="1"
   delay(2000)
   val receita = buscarReceita(numero = (1..12).random())
   ```

   Importe `delay`, rode e toque em **Sortear** algumas vezes. Depois apague a linha.
:::

## Resultado

- [ ] Ao abrir, o indicador aparece por um instante e dá lugar ao prato.
- [ ] No modo avião, **Sortear** mostra o aviso, e o app não fecha.
- [ ] De volta à internet, **Sortear** traz um prato.

## Missão extra

:::exercise O botão espera
Enquanto o estado é `Carregando`, um segundo toque em **Sortear** dispara outro pedido. Deixe o botão apagado durante o carregamento.
:::

:::solution
```kotlin title="MainActivity.kt" hl_lines="3"
Button(
    onClick = { vm.sortear() },
    enabled = vm.estado != Estado.Carregando
) {
```
:::

:::exercise Diga o que houve
Faça o `Erro` levar uma mensagem. No `catch`, guarde a mensagem da exceção; na tela, mostre essa mensagem no lugar do aviso.
:::

:::solution
```kotlin title="Estado.kt"
data class Erro(val mensagem: String) : Estado
```

```kotlin title="PratoViewModel.kt"
} catch (e: Exception) {
    estado = Estado.Erro(e.message ?: "Erro desconhecido")
}
```

```kotlin title="MainActivity.kt"
is Estado.Erro -> Text(
    text = estado.mensagem,
    color = MaterialTheme.colorScheme.error,
    textAlign = TextAlign.Center
)
```

`Erro` deixou de ser `data object` e virou `data class`, porque agora carrega um dado. No `when`, o ramo ganha o `is`.

A mensagem de uma exceção é escrita para quem programa, em inglês. Em um app publicado, o texto da tela continua vindo de `strings.xml`, e a mensagem da exceção vai para o Logcat.
:::

## Teste o que aprendeu

:::quiz Por que `Sucesso` é uma `data class`, e `Carregando`, um `data object`?
- [ ] Porque `Sucesso` é mais importante
- [x] Porque `Sucesso` carrega um dado, a receita, e `Carregando` não carrega nada
- [ ] Porque só pode haver uma `data class` por interface
- [ ] Porque `Carregando` dura pouco

Uma forma que leva dados precisa de um construtor, e por isso é uma classe. Uma forma sem dados é sempre igual, e um objeto único basta.
:::

:::quiz Uma linha dentro do `try` lança uma exceção. O que acontece?
- [ ] O app fecha
- [ ] O `try` começa de novo
- [x] O resto do `try` é pulado, e o bloco do `catch` roda
- [ ] A linha é ignorada, e o `try` continua

O `catch` existe para isso: receber a falha e decidir o que fazer. Aqui, mudar o estado para `Erro`.
:::

:::quiz O `when` dos estados não tem `else`. E se alguém acrescentar um quarto estado à `sealed interface`?
- [ ] Nada: o `when` ignora o estado novo
- [ ] O app fecha quando o estado novo aparecer
- [x] O código deixa de compilar até o `when` ganhar um ramo para o estado novo
- [ ] O estado novo cai no ramo do `Erro`

Como as formas de uma `sealed interface` são conhecidas, o Kotlin confere se o `when` trata todas. Esquecer uma é erro de compilação, e não surpresa na mão do usuário.
:::
