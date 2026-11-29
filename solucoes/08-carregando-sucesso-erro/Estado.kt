package com.example.pratododia

// Os estados em que a tela pode estar. Ela está sempre em um deles, e só em um.
sealed interface Estado {
    // O pedido saiu e a resposta ainda não chegou.
    data object Carregando : Estado

    // A resposta chegou. A receita vem junto.
    data class Sucesso(val receita: Receita) : Estado

    // O pedido falhou.
    data object Erro : Estado
}
