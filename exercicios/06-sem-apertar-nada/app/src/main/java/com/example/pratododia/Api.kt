package com.example.pratododia

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// O que os módulos 4 e 5 construíram, agora em um arquivo só: a conversa com o servidor.

// O endereço da API do curso. Todo pedido começa por ele.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O cliente do Ktor: um só para o app inteiro. Ele sabe transformar JSON em objetos.
val cliente = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

// Pede ao servidor a receita com esse número.
suspend fun buscarReceita(numero: Int): Receita {
    return cliente.get("$API/receitas/$numero.json").body()
}
