package com.example.livrodereceitas

import kotlinx.serialization.Serializable

// Uma receita da lista, com os campos que este app usa. Os nomes são os mesmos do JSON.
@Serializable
data class Receita(
    val id: Int,
    val nome: String,
    val categoria: String,
    val minutos: Int,
    val porcoes: String
    // TODO 1: o JSON traz também o endereço da imagem, no campo "imagem"
)
