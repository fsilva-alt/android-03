package com.example.livrodereceitas

// Os estados em que a tela pode estar. Ela está sempre em um deles, e só em um.
sealed interface Estado {
    // O pedido saiu e a resposta ainda não chegou.
    data object Carregando : Estado

    // A resposta chegou. As receitas vêm junto.
    data class Sucesso(val receitas: List<Receita>) : Estado

    // O pedido falhou.
    data object Erro : Estado
}
