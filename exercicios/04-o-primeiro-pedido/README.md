# 04 · O primeiro pedido

App: **Prato do Dia** · Conceito: Ktor (`HttpClient`, `get`, `bodyAsText()`) · ⏱ 18 min

Abra esta pasta no Android Studio (**File › Open**). A explicação está no módulo 4 do curso.

## Como começa

O botão **Sortear** troca o número da receita. A caixa da resposta continua vazia: o app ainda não fala com o servidor.

## Tarefa

1. **TODO 1.** Em `app/build.gradle.kts`, acrescente `implementation(libs.ktor.client.core)` e `implementation(libs.ktor.client.okhttp)` e sincronize o projeto.
2. **TODO 2.** Em `AndroidManifest.xml`, declare a permissão `android.permission.INTERNET`.
3. **TODO 3.** Em `MainActivity.kt`, crie o cliente: `val cliente = HttpClient(OkHttp)`.
4. **TODO 4.** No `onClick` de **Sortear**, dentro de `scope.launch`, peça `"$API/receitas/$numero.json"` com `cliente.get` e guarde o `bodyAsText()` em `resposta`.

## Resultado

Cada toque em **Sortear** mostra na caixa o JSON da receita sorteada.

Solução: [solucoes/04-o-primeiro-pedido](../../solucoes/04-o-primeiro-pedido). Além do `MainActivity.kt`, a pasta traz o `build.gradle.kts` do app e o `AndroidManifest.xml`.
