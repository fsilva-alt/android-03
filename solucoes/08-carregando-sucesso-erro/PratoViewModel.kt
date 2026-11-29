package com.example.pratododia

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// Guarda os dados da tela do Prato do Dia.
// Quando o aparelho gira, a tela é montada de novo, mas o ViewModel continua o mesmo.
class PratoViewModel : ViewModel() {
    // O estado da tela. A tela lê; só o ViewModel muda.
    var estado: Estado by mutableStateOf(Estado.Carregando)
        private set

    // Roda uma vez, quando o ViewModel é criado.
    init {
        sortear()
    }

    fun sortear() {
        estado = Estado.Carregando
        viewModelScope.launch {
            try {
                val receita = buscarReceita(numero = (1..12).random())
                estado = Estado.Sucesso(receita)
            } catch (e: Exception) {
                estado = Estado.Erro
            }
        }
    }
}
