package com.example.livrodereceitas

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// A conversa com o servidor.

// O endereço da API do curso. Todo pedido começa por ele.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O cliente do Ktor: um só para o app inteiro. Ele sabe transformar JSON em objetos.
val cliente = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

// Pede ao servidor a lista com todas as receitas.
suspend fun buscarReceitas(): List<Receita> {
    // TODO 1: peça receitas.json ao servidor e devolva a lista que chegar
    return emptyList()
}
