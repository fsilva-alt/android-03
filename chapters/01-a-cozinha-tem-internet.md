---
duration: 15
---

# A cozinha tem internet?

![Diagrama com o caminho do curso: Garçom, Pedido, Prato do Dia e Livro de Receitas, ligados por setas](assets/roadmap.svg "Quatro apps, um conceito por módulo")

{.lead}
Até aqui, as receitas moravam dentro do app. Neste curso elas passam a vir **da internet**: o app pede, um servidor responde, e a tela mostra o que chegou. Este primeiro módulo prepara a cozinha: baixar os projetos, abrir um deles e conferir se o emulador consegue falar com o servidor.

## Como o curso funciona

::::columns
:::card Módulos curtos
São 10 módulos. Cada um explica **uma** ideia, ou duas que andam juntas, e termina com um desafio de poucas linhas.
:::
:::card Projetos pela metade
Você não cria projetos do zero. Cada desafio parte de um projeto que já tem a tela montada e deixa faltando só o assunto do módulo.
:::
:::card Resultado no emulador
Todo módulo termina com algo novo acontecendo na tela. Quase todos abrem com as telas do app: como ele começa e como deve ficar.
:::
::::

## O que você vai construir

::::columns
:::card Garçom
Leva um pedido ao servidor e mostra a resposta do jeito que ela vem. API REST, código de status e JSON. Módulo 2.
:::
:::card Pedido
Um prato que leva três segundos para chegar, sem travar a tela. Corrotinas. Módulo 3.
:::
:::card Prato do Dia
Sorteia uma receita do servidor. Ktor, Kotlinx Serialization, `LaunchedEffect`, `ViewModel` e os estados da tela. Módulos 4 a 8.
:::
:::card Livro de Receitas
As doze receitas em uma lista, cada uma com a sua imagem. `LazyColumn` e Coil. Módulos 9 e 10.
:::
::::

## Baixe os projetos

:::important Faça antes da primeira aula
Chegue à aula com este módulo pronto: projetos baixados e o app **Cozinha** mostrando um prato. Na primeira vez, o Android Studio baixa as bibliotecas do curso inteiro; leva alguns minutos em uma boa conexão. Os outros nove projetos usam as mesmas versões e abrem sem baixar mais nada.
:::

O instalador baixa o curso do GitHub e o deixa na sua pasta **Downloads**, em `android-03`. Não precisa de Git.

:::steps
1. Aperte <kbd>Win</kbd>+<kbd>R</kbd>. Abre a janela **Executar**.
2. Cole esta linha e dê <kbd>Enter</kbd>:

   ```bat
   cmd /c "cd /d "%TEMP%" && curl -fsSL https://raw.githubusercontent.com/fsilva-alt/android-03/main/install.cmd -o install.cmd && .\install.cmd & del install.cmd"
   ```

3. Uma janela preta mostra o andamento. No fim, ela diz onde o curso ficou e espera uma tecla para fechar.
:::

Os projetos estão em `Downloads\android-03\exercicios`, um por módulo. O número da pasta é o número do módulo: `01-a-cozinha-tem-internet`, `02-o-pedido-e-a-resposta`…

:::details Outras formas de baixar
**No PowerShell**, uma linha faz o mesmo que o instalador acima:

```powershell
irm https://raw.githubusercontent.com/fsilva-alt/android-03/main/install.ps1 | iex
```

**Com Git**, no Prompt de Comando:

```bat
cd /d "%USERPROFILE%\Downloads"
git clone https://github.com/fsilva-alt/android-03
```

**À mão:** abra [github.com/fsilva-alt/android-03](https://github.com/fsilva-alt/android-03), escolha **Code › Download ZIP**, extraia o ZIP na pasta **Downloads** e renomeie a pasta extraída, de `android-03-main` para `android-03`.
:::

:::note Rodou o instalador de novo?
Ele não apaga nada. A pasta `android-03` que já existia é guardada como `android-03-anterior-…`, com tudo o que você fez, e uma cópia nova é instalada.
:::

:::warning Sem acentos no caminho
O Android Studio não compila projetos em pastas com acentos, como `C:\Users\João\Downloads`. Se o seu nome de usuário do Windows tem acento, o instalador avisa e põe o curso em `C:\cursos\android-03`.
:::

## Deixe o Android Studio como o do instrutor

Zoom, barras escondidas e janelas fora do lugar atrapalham na hora de acompanhar a aula. Dois scripts em `Downloads\android-03\ferramentas` cuidam disso. Rode-os com o Android Studio **fechado**, com dois cliques:

| Script | O que faz |
| --- | --- |
| `studio-padrao.cmd` | Guarda a sua configuração e deixa a aparência como a de uma instalação nova: zoom, tamanho das fontes, barras, menus e posição das janelas. |
| `studio-restaurar.cmd` | Traz a sua configuração de volta, como estava antes. |

Tema, cores, atalhos de teclado, plugins e projetos não mudam.

## A API do curso

Uma **API** é um endereço em que um programa pede dados a outro. A deste curso guarda doze receitas brasileiras e responde a quem pedir: um app, ou o seu navegador.

Abra este endereço no navegador do computador:

```text
https://fsilva-alt.github.io/android-03/api/receitas/1.json
```

O que aparece é a receita do brigadeiro, em um formato de texto chamado **JSON**. É esse mesmo texto que o app **Cozinha** recebe. O [cardápio da API](https://fsilva-alt.github.io/android-03/api/) lista tudo o que ela entrega, e o próximo módulo ensina a ler.

## Para saber mais

- [Baixar o Android Studio](https://developer.android.com/studio?hl=pt-br): o instalador e os requisitos do computador.
- [Criar e gerenciar dispositivos virtuais](https://developer.android.com/studio/run/managing-avds?hl=pt-br): como criar um emulador.
- [Executar apps em um dispositivo de hardware](https://developer.android.com/studio/run/device?hl=pt-br): como ligar a depuração USB do celular.
- [Configurar a rede do Android Emulator](https://developer.android.com/studio/run/emulator-networking?hl=pt-br): como o emulador chega à internet do computador.

## O desafio

<div class="phones">
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/01-antes.png" alt="Tela do app Cozinha com o texto Cozinha de Android, o desenho de um brigadeiro e a legenda Receita 1 de 12, vinda da internet"></div></div>
<figcaption>Como começa: o brigadeiro, que acabou de chegar do servidor.</figcaption>
</figure>
<figure class="figure">
<div class="phone"><div class="status"><span>12:00</span><span>▾ ◢ ▮</span></div><div class="screen"><img src="assets/telas/01-depois.png" alt="Tela do app Cozinha com o texto Cozinha de Ana, o desenho de uma coxinha e a legenda Receita 5 de 12, vinda da internet"></div></div>
<figcaption>Como fica: o seu nome e a receita do número que você escolheu.</figcaption>
</figure>
</div>

:::steps
1. **Abra o projeto.** No Android Studio, **File › Open**, selecione a pasta `Downloads\android-03\exercicios\01-a-cozinha-tem-internet` e confirme. Abra a pasta do módulo, não a pasta do curso inteiro. Se aparecer **Trust Project**, confie.
2. **Espere a sincronização.** O Gradle baixa as bibliotecas; na primeira vez leva alguns minutos. Termina quando a barra inferior para.
3. **Rode.** Escolha o emulador ou o celular e clique em **Run 'app'** (<kbd>Shift</kbd>+<kbd>F10</kbd>). O app **Cozinha** abre e, um instante depois, mostra um brigadeiro. O desenho não está no projeto: ele acabou de ser baixado.
4. **Assine a cozinha.** Em `MainActivity.kt`, dentro de `onCreate()`, troque `"Android"` pelo seu nome:

   ```kotlin title="MainActivity.kt" hl_lines="2"
   BoasVindas(
       cozinheiro = "Ana",
       receita = 1,
       modifier = Modifier.padding(innerPadding)
   )
   ```

5. **Peça outro prato.** Troque o `1` de `receita` por outro número, de 1 a 12, e rode de novo:

   ```kotlin title="MainActivity.kt" hl_lines="3"
   BoasVindas(
       cozinheiro = "Ana",
       receita = 5,
       modifier = Modifier.padding(innerPadding)
   )
   ```

   O app pede outra receita ao servidor e baixa outro desenho.
6. **Peça um prato que não existe.** Tente `receita = 99` e rode. O servidor responde que não achou, e o app avisa. Volte para um número de 1 a 12.
:::

:::warning Apareceu "Sem resposta do servidor"?
O app não conseguiu chegar à internet. Confira, nesta ordem:

- **O computador tem internet?** Abra o endereço da receita no navegador.
- **O emulador está em modo avião?** Deslize do alto da tela para baixo e veja se o avião está ligado.
- **O emulador navega?** Abra o Chrome dentro dele e visite um site. Se não abrir, feche o emulador e, no **Device Manager**, escolha **⋮ › Cold Boot Now**.
- **É um celular de verdade?** Confira o Wi-Fi ou os dados móveis.
:::

## O que já vem pronto

Todos os projetos do curso têm a mesma estrutura:

| Onde | O quê |
| --- | --- |
| `MainActivity.kt` | A tela. É o arquivo que você mais edita. |
| Outros arquivos `.kt` | O que o módulo traz pronto. Neste, `Internet.kt` busca a receita e a imagem. |
| `ui/theme/` | O tema do curso, `ReceitasTheme`: cores de doce de leite e chocolate, nos modos claro e escuro. |
| `res/values/strings.xml` | Os textos do app. |
| `gradle/libs.versions.toml` | As bibliotecas e as versões, iguais nos dez projetos. |

:::tip Procure o TODO
A partir do próximo módulo, o ponto que falta no projeto vem marcado com um comentário `// TODO`. Quando há mais de um, eles vêm numerados, na ordem do desafio. A janela **TODO** (**View › Tool Windows › TODO**) lista todos.
:::

:::note Código em português
Os nomes que são do assunto (`receita`, `pedido`, `cliente`) estão em português, sem acento. O que vem do Kotlin, do Compose e das bibliotecas continua em inglês.
:::

:::note O painel Preview não tem internet
Com o editor em **Split**, o Preview de `BoasVindas` mostra o seu nome e, no lugar do prato, um prato vazio com um aviso. O painel Preview do Android Studio não faz pedidos à internet: o prato de verdade só aparece no emulador ou no celular. Nos próximos módulos, os Previews mostram dados de exemplo.
:::

:::note Guarde o Internet.kt para o fim
`Internet.kt` já usa o Ktor, o Kotlinx Serialization e o Coil, as três bibliotecas do curso. Hoje ele é só um arquivo que funciona. Depois do módulo 10, abra de novo: você vai reconhecer quase tudo.
:::

## Resultado

- [ ] O projeto abriu e sincronizou sem erros.
- [ ] O app **Cozinha** mostrou um prato que veio da internet.
- [ ] A tela mostra o seu nome e a receita do número que você escolheu.
- [ ] Você abriu uma receita da API no navegador.

## O que você precisa

| | |
| --- | --- |
| **Conhecimento** | O curso anterior: estado, `remember`, `Button`, `when` e elevação de estado. |
| **Android Studio** | O mesmo do curso anterior, com um emulador criado ou um celular com depuração USB. |
| **Internet** | Em todos os módulos, menos o 3: os apps buscam os dados em um servidor. |
| **Tempo** | Cerca de 2h30. |

:::note Sobre o curso oficial
Este curso trata do assunto da **Unidade 5** do [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course?hl=pt-br), trilhas [Get data from the internet](https://developer.android.com/courses/pathways/android-basics-compose-unit-5-pathway-1?hl=pt-br) e [Load and display images from the internet](https://developer.android.com/courses/pathways/android-basics-compose-unit-5-pathway-2?hl=pt-br), com outros apps. Lá os pedidos são feitos com o Retrofit; aqui, com o **Ktor**, a biblioteca da JetBrains, toda em Kotlin. As imagens, nos dois, ficam por conta do **Coil**.
:::

[Começar: o pedido e a resposta](02-fundamentos/01-o-pedido-e-a-resposta.md){.button}
