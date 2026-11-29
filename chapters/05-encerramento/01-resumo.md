---
duration: 5
---

# Resumo e próximos passos

:::success Parabéns!
Você concluiu o curso. O seu app pede dados a um servidor, transforma o JSON em objetos, mostra o carregamento e o erro e exibe uma lista com imagens baixadas da internet.
:::

## O que você aprendeu

| App | Módulos | Ideias principais |
| --- | --- | --- |
| Garçom | [O pedido e a resposta](#o-pedido-e-a-resposta) | API REST, endereço base e caminho, `GET`, código de status, JSON |
| Pedido | [Enquanto o prato não chega](#enquanto-o-prato-nao-chega) | corrotina, `suspend`, `delay`, `rememberCoroutineScope`, `scope.launch` |
| Prato do Dia | [O primeiro pedido](#o-primeiro-pedido), [Do texto para a receita](#do-texto-para-a-receita), [Sem apertar nada](#sem-apertar-nada), [Girou, mudou o prato](#girou-mudou-o-prato), [Carregando, sucesso, erro](#carregando-sucesso-erro) | Ktor, `HttpClient`, `get`, `data class`, `@Serializable`, `ContentNegotiation`, `body()`, `LaunchedEffect`, `ViewModel`, `viewModelScope`, `sealed interface`, `try` e `catch` |
| Livro de Receitas | [O livro inteiro](#o-livro-inteiro), [A imagem do prato](#a-imagem-do-prato) | `List`, `LazyColumn`, `items`, Coil, `AsyncImage`, `placeholder`, `error` |

## O caminho de um dado

Do servidor até a tela, uma receita passa por todas as peças do curso:

:::steps
1. **O pedido.** O ViewModel, em uma corrotina, chama `buscarReceitas()`. O estado é `Carregando`.
2. **A viagem.** O Ktor faz o `GET` e espera, sem travar a tela.
3. **A conversão.** O Kotlinx Serialization transforma o JSON em uma `List<Receita>`.
4. **O estado.** O ViewModel guarda `Sucesso(receitas)`. Se algo falhou no caminho, guarda `Erro`.
5. **A tela.** O `when` escolhe o que mostrar. No sucesso, a `LazyColumn` monta um cartão para cada receita.
6. **A imagem.** Em cada cartão, o Coil baixa o desenho do endereço que veio no JSON.
:::

## Glossário

API
: Um endereço em que um programa pede dados a outro.

API REST
: Uma API que usa o HTTP: um endereço para cada coisa e verbos como `GET`.

Código de status
: O número de três algarismos que acompanha toda resposta. `200` é sucesso; `404`, não encontrado.

JSON
: O formato de texto em que os dados viajam: objetos entre chaves, listas entre colchetes.

Corrotina
: Um bloco de código que pode esperar sem travar a tela.

`suspend`
: A marca de uma função que pode esperar. Só é chamada de uma corrotina ou de outra função `suspend`.

Ktor
: A biblioteca que faz os pedidos HTTP. O `HttpClient` é o cliente; o OkHttp, o motor.

Kotlinx Serialization
: A biblioteca que transforma JSON em objetos do Kotlin, e o contrário.

`data class`
: Uma classe feita para guardar dados. Com `@Serializable`, pode ser lida de um JSON.

`LaunchedEffect`
: Uma corrotina que começa quando um composable entra na tela e roda de novo se a chave mudar.

ViewModel
: A classe que guarda os dados de uma tela e não é refeita quando o aparelho gira.

`sealed interface`
: Um tipo com um número fechado de formas, como `Carregando`, `Sucesso` e `Erro`.

Exceção
: O aviso de que algo falhou no meio de uma função. Quem trata é o `try` com `catch`.

`LazyColumn`
: A coluna que rola e só monta os itens que estão aparecendo.

Coil
: A biblioteca que baixa imagens de um endereço e as mostra com o `AsyncImage`.

## Documentação

- [Ktor Client](https://ktor.io/docs/client-create-and-configure.html)
- [Kotlinx Serialization](https://kotlinlang.org/docs/serialization.html)
- [Coil](https://coil-kt.github.io/coil/)
- [Corrotinas do Kotlin no Android](https://developer.android.com/kotlin/coroutines?hl=pt-br)
- [Efeitos colaterais no Compose](https://developer.android.com/develop/ui/compose/side-effects?hl=pt-br)
- [Visão geral do ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel?hl=pt-br)
- [Listas e grades](https://developer.android.com/develop/ui/compose/lists?hl=pt-br)
- [Carregar imagens](https://developer.android.com/develop/ui/compose/graphics/images/loading?hl=pt-br)

## Próximos passos

- Abra de novo o `Internet.kt` do módulo 1. O que parecia complicado agora é uma soma do que você fez: um cliente, uma `data class`, um `LaunchedEffect`, estados e um `AsyncImage`.
- Dê uma segunda tela ao **Livro de Receitas**: ao tocar em um cartão, abra a receita completa, com os ingredientes e o preparo. É a navegação do curso anterior com um pedido novo, `receitas/{id}.json`.
- Troque de cozinha. Escolha uma API pública que entregue JSON e mostre os dados dela em uma lista. O caminho é o deste curso: ler a documentação, olhar o JSON, escrever a `data class`.
- No curso seguinte, as listas, a thread principal e o ViewModel com corrotinas voltam, com mais detalhes.

## Antes de fechar

- [ ] O Livro de Receitas está instalado no emulador ou no celular e mostra as doze receitas, com as imagens.
- [ ] Você sabe dizer o que é um `GET` e o que significa um `404`.
- [ ] Você sabe por que um pedido à internet precisa de uma corrotina.
- [ ] Você sabe como um JSON vira um objeto de uma `data class`.
- [ ] Você sabe o que o ViewModel guarda e por que ele resiste ao giro.
- [ ] Você sabe quais são os três estados de uma tela que busca dados.
- [ ] Você sabe a diferença entre `Image` e `AsyncImage`.
