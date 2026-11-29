# Consumindo APIs com Ktor e Coil

Continuação do curso de Android com Kotlin e Jetpack Compose ([Parte 1](https://github.com/fsilva-alt/android-01), [Parte 2](https://github.com/fsilva-alt/android-02)), em português (pt-BR). Nas partes anteriores, as receitas moravam dentro do app. Nesta, elas vêm de um servidor: o app pede, trata a resposta e mostra o que chegou, com imagem.

São 10 módulos. Cada um explica **um conceito**, ou dois que andam juntos, e termina com um **desafio** de poucas linhas em um projeto do Android Studio que já vem pela metade. Todo módulo termina com algo novo acontecendo no emulador.

| # | Módulo | Conceito | App | Tempo |
| --- | --- | --- | --- | --- |
| 1 | A cozinha tem internet? | abrir e rodar um projeto que busca dados na internet | Cozinha | 15 min |
| 2 | O pedido e a resposta | API REST, `GET`, código de status, JSON | Garçom | 16 min |
| 3 | Enquanto o prato não chega | corrotinas: `suspend`, `delay`, `scope.launch` | Pedido | 14 min |
| 4 | O primeiro pedido | Ktor: `HttpClient`, `get`, `bodyAsText()` | Prato do Dia | 18 min |
| 5 | Do texto para a receita | Kotlinx Serialization: `data class`, `@Serializable`, `body()` | Prato do Dia | 18 min |
| 6 | Sem apertar nada | `LaunchedEffect` | Prato do Dia | 10 min |
| 7 | Girou, mudou o prato | `ViewModel`, `viewModelScope` | Prato do Dia | 14 min |
| 8 | Carregando, sucesso, erro | `sealed interface`, `try` e `catch`, `when` | Prato do Dia | 18 min |
| 9 | O livro inteiro | `List`, `LazyColumn`, `items` | Livro de Receitas | 14 min |
| 10 | A imagem do prato | Coil: `AsyncImage` | Livro de Receitas | 12 min |

Cerca de 2h30. Nenhum módulo depende de o aluno ter terminado o anterior: cada projeto já começa com o que os anteriores construíram.

O curso trata do assunto da Unidade 5 do curso oficial [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course?hl=pt-br), com outros apps e com o Ktor no lugar do Retrofit. Corrotinas, `ViewModel` e `LazyColumn` aparecem só no que um pedido à internet precisa; o curso seguinte volta a eles com mais detalhes.

## A API do curso

Os apps buscam os dados em uma API que mora neste repositório, na pasta `docs/api`, e é publicada pelo GitHub Pages:

```text
https://fsilva-alt.github.io/android-03/api/receitas.json       a lista das 12 receitas
https://fsilva-alt.github.io/android-03/api/receitas/1.json     uma receita completa (1 a 12)
https://fsilva-alt.github.io/android-03/api/imagens/pudim.png   o desenho de um prato
```

São arquivos, e não um programa: não há chave, limite de uso nem servidor para manter. A API só responde a `GET`. Um endereço que não existe devolve `404`, com o `docs/404.html`.

**Para publicar**, uma vez: no GitHub, em **Settings › Pages**, escolha **Deploy from a branch**, o ramo `main` e a pasta `/docs`. Um ou dois minutos depois, confira o endereço `https://fsilva-alt.github.io/android-03/api/` no navegador. Sem essa publicação, os apps mostram o erro de "sem resposta".

## Para o aluno

**Antes da primeira aula**, deixe o módulo 1 pronto:

1. Instale o curso. Aperte <kbd>Win</kbd>+<kbd>R</kbd>, cole a linha abaixo e dê <kbd>Enter</kbd>:

   ```bat
   cmd /c "cd /d "%TEMP%" && curl -fsSL https://raw.githubusercontent.com/fsilva-alt/android-03/main/install.cmd -o install.cmd && .\install.cmd & del install.cmd"
   ```

   O instalador baixa o repositório como ZIP (não precisa de Git) e o deixa em `Downloads\android-03`. Se a pasta já existir, ela é guardada como `android-03-anterior-…`: nada é apagado. No PowerShell, a linha equivalente é:

   ```powershell
   irm https://raw.githubusercontent.com/fsilva-alt/android-03/main/install.ps1 | iex
   ```

   Também serve `git clone https://github.com/fsilva-alt/android-03`, ou **Code › Download ZIP**, em uma pasta sem acentos no caminho.

2. Abra o curso (`index.html`) e faça o módulo 1: abrir o primeiro projeto no Android Studio e rodar o app. É nessa hora que o Android Studio baixa as bibliotecas do curso inteiro; leva alguns minutos em uma boa conexão. Os outros projetos usam as mesmas versões e abrem sem baixar mais nada. O módulo 1 também confere se o emulador tem internet: o app só mostra o prato se conseguir falar com a API. O instalador baixa o `index.html` junto quando existe um Release publicado; sem Release, o instrutor distribui o arquivo.

Na aula, siga os módulos na ordem. Em cada um, abra no Android Studio a pasta de mesmo número em `exercicios/` (**File › Open**): a pasta do módulo, não a do curso inteiro.

**A sala precisa de internet.** Todos os apps, menos o do módulo 3, buscam dados na API do curso.

Se o seu Android Studio estiver com zoom, barras ou janelas diferentes do padrão, `ferramentas\studio-padrao.cmd` guarda a sua configuração e volta a aparência de fábrica; `ferramentas\studio-restaurar.cmd` devolve a configuração guardada. Os dois rodam com dois cliques, com o Android Studio fechado, e não mexem em tema, atalhos, plugins nem projetos.

Cada pasta de `exercicios/` é um projeto independente, com o seu `README.md`: como o app começa, a tarefa e o resultado esperado.

Os projetos foram validados no Windows 11 com o Android Studio 2026.2.2, usando o JDK e o SDK que vêm com ele (Gradle 9.6.0, AGP 9.4.1, Kotlin 2.4.21, SDK 37, Ktor 3.6.2, Kotlinx Serialization 1.13.0, Coil 3.6.3).

## Estrutura

```
course.yml                 título, cores, idioma e outras configurações
chapters/                  um capítulo por módulo, agrupados por app
exercicios/NN-nome/        projeto do Android Studio de cada módulo, no estado inicial
solucoes/NN-nome/          os arquivos de cada exercício já resolvidos
docs/                      o que o GitHub Pages publica: a API do curso (docs/api)
assets/telas/              capturas das telas dos apps, usadas nos capítulos
assets/pratos/             os desenhos dos pratos (SVG) e a versão para Android (android/*.xml)
assets/roadmap.svg         o diagrama da abertura
styles/, scripts/          identidade visual do curso, a mesma das partes anteriores
ferramentas/ilustracoes.py gera os desenhos dos pratos
ferramentas/api.py         gera a API: os JSON e as imagens de docs/api
.github/workflows/         build manual do index.html no GitHub Actions
install.cmd, install.ps1   instalador para os alunos: baixa o ZIP e põe o curso em Downloads\android-03
ferramentas/studio-*       deixam o Android Studio com a aparência padrão e depois restauram a do usuário
.gitattributes             fins de linha: scripts do Windows em CRLF, scripts de shell em LF
```

Para usar uma solução, copie os arquivos de `solucoes/NN-nome/` sobre os de mesmo nome no projeto. Os `.kt` ficam ao lado do `MainActivity.kt`. No módulo 4, a solução traz também o `build.gradle.kts`, que vai para a pasta `app/`, e o `AndroidManifest.xml`, que vai para `app/src/main/`.

## Gerar o index.html

**Só o `dist/index.html` é distribuído.** Ele é gerado com o [coursekit](https://github.com/fsilva-alt/coursekit) e é autocontido: estilos, scripts e imagens ficam dentro dele.

### No GitHub

**Actions › Build do curso › Run workflow**. Ao terminar, baixe o arquivo em **Summary › Artifacts**. Informe uma tag (ex.: `v1.0`) para publicar também um Release com o `index.html` anexado: é desse Release que o instalador dos alunos baixa a página do curso.

### Localmente

Precisa do coursekit ao lado deste repositório (`../coursekit`) e de Python 3.9+.

```bash
git clone https://github.com/fsilva-alt/coursekit ../coursekit   # uma vez
./build.sh            # gera dist/index.html
./build.sh dev        # pré-visualização em http://127.0.0.1:8000, recarregada ao salvar
./build.sh --strict   # falha em qualquer aviso
```

No Windows, rode os mesmos comandos no **Git Bash**, que vem com o [Git para Windows](https://git-scm.com/download/win). Se o `build.sh` não achar o Python, indique o executável: `PYTHON=python ./build.sh`. Com um Python recém-lançado, para o qual o PyYAML ainda não tem pacote pronto, o `pip` tenta compilá-lo e pede o Visual C++; nesse caso, rode a primeira vez com `PYYAML_FORCE_LIBYAML=0 ./build.sh`.

## Para alterar o curso

- **Um exercício:** edite o projeto em `exercicios/NN-nome/` e, se a solução mudar, os arquivos em `solucoes/NN-nome/`. Os trechos de código do capítulo correspondente precisam acompanhar. Como cada projeto começa com o resultado do anterior, uma mudança em um módulo costuma pedir a mesma mudança nos seguintes.
- **Versões do Gradle e das bibliotecas:** são as mesmas nos 10 projetos, em `gradle/libs.versions.toml` e `gradle/wrapper/gradle-wrapper.properties`. Atualize todos juntos. O Ktor e o Coil recentes pedem um Kotlin recente: se o build reclamar de *metadata*, suba a versão `kotlin` do catálogo. O projeto do módulo 1 declara todas as bibliotecas do curso, de propósito: é o que deixa os outros abrirem sem baixar nada.
- **Uma receita, ou uma receita nova:** altere a lista `RECEITAS` em `ferramentas/api.py` e rode `python3 ferramentas/api.py`. O script regrava os JSON e as imagens de `docs/api`. As imagens precisam do Pillow (`pip install pillow`). Se o número de receitas mudar, acerte os sorteios `(1..12)` dos projetos e o texto dos capítulos.
- **Um desenho:** altere `ferramentas/ilustracoes.py` e rode `python3 ferramentas/ilustracoes.py --apps`, que regrava os SVG e as cópias dentro dos projetos. Depois rode `python3 ferramentas/api.py`, para a imagem da API acompanhar.
- **O endereço da API:** se o repositório tiver outro nome ou outro dono, o endereço `https://fsilva-alt.github.io/android-03/api` muda. Ele aparece nos arquivos `.kt` de `exercicios/` e `solucoes/`, nos capítulos, neste README e nos JSON. Troque com uma busca no repositório inteiro e rode `python3 ferramentas/api.py --base NOVO_ENDERECO` para regravar os JSON.
- **Os Previews:** todo projeto tem ao menos um `@Preview`. O painel Preview do Android Studio não tem internet, então as telas que dependem do servidor aparecem ali com dados de exemplo: uma receita escrita no código, nos módulos 6 a 8, e o arquivo `Exemplos.kt`, nos módulos 9 e 10. Se uma `data class` mudar, confira os exemplos.
- **Uma tela dos capítulos:** as imagens de `assets/telas/` são capturas dos apps. Se a tela de um app mudar, substitua a captura.
