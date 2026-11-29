package com.example.garcom

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsBytes
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders

// Este arquivo já vem pronto. Ele usa o Ktor, que é o assunto do módulo 4.

// O endereço da API do curso. Todo pedido começa por ele.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O que volta de um pedido: o código de status, o tipo do conteúdo e o conteúdo.
class Resposta(val codigo: Int, val tipo: String, val corpo: String)

private val cliente = HttpClient(OkHttp)

// Faz um GET no endereço da API seguido do caminho e devolve o que o servidor respondeu.
suspend fun pedir(caminho: String): Resposta {
    return try {
        val resposta = cliente.get("$API/$caminho")
        val tipo = resposta.headers[HttpHeaders.ContentType] ?: "sem tipo"
        val corpo = if (tipo.startsWith("application/json") || tipo.startsWith("text/")) {
            resposta.bodyAsText()
        } else {
            "(${resposta.bodyAsBytes().size} bytes que não são texto)"
        }
        Resposta(codigo = resposta.status.value, tipo = tipo, corpo = corpo)
    } catch (e: Exception) {
        // O pedido nem chegou ao servidor: sem internet, por exemplo. O código 0 marca esse caso.
        Resposta(codigo = 0, tipo = "", corpo = e.message ?: "")
    }
}
