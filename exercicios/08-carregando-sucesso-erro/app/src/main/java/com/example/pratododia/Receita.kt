package com.example.pratododia

import kotlinx.serialization.Serializable

// Uma receita, com os campos que este app usa. Os nomes são os mesmos do JSON.
@Serializable
data class Receita(
    val nome: String,
    val categoria: String,
    val minutos: Int,
    val porcoes: String
)
