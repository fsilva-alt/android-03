package com.example.livrodereceitas

import kotlinx.serialization.json.Json

// Receitas de exemplo para o painel Preview do Android Studio, que não tem internet.
// Elas estão em JSON, como as do servidor, e passam pela mesma conversão.
private const val JSON_DE_EXEMPLO = """
[
  {
    "id": 1,
    "nome": "Brigadeiro",
    "categoria": "Doce",
    "minutos": 25,
    "porcoes": "30 unidades",
    "imagem": "https://fsilva-alt.github.io/android-03/api/imagens/brigadeiro.png"
  },
  {
    "id": 2,
    "nome": "Pão de queijo",
    "categoria": "Salgado",
    "minutos": 40,
    "porcoes": "25 unidades",
    "imagem": "https://fsilva-alt.github.io/android-03/api/imagens/pao-de-queijo.png"
  },
  {
    "id": 3,
    "nome": "Bolo de cenoura",
    "categoria": "Doce",
    "minutos": 50,
    "porcoes": "8 fatias",
    "imagem": "https://fsilva-alt.github.io/android-03/api/imagens/bolo-de-cenoura.png"
  }
]
"""

val receitasDeExemplo: List<Receita> =
    Json { ignoreUnknownKeys = true }.decodeFromString(JSON_DE_EXEMPLO)
