package com.example.livrodereceitas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// Guarda os dados da tela do livro. É o ViewModel do módulo 8, agora com uma lista.
class LivroViewModel : ViewModel() {
    // O estado da tela. A tela lê; só o ViewModel muda.
    var estado: Estado by mutableStateOf(Estado.Carregando)
        private set

    // Roda uma vez, quando o ViewModel é criado.
    init {
        carregar()
    }

    fun carregar() {
        estado = Estado.Carregando
        viewModelScope.launch {
            try {
                val receitas = buscarReceitas()
                estado = Estado.Sucesso(receitas)
            } catch (e: Exception) {
                estado = Estado.Erro
            }
        }
    }
}
