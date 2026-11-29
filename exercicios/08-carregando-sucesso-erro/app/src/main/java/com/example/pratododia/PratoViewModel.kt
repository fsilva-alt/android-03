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
    // A receita sorteada. A tela lê; só o ViewModel muda.
    // TODO 2: no lugar da receita, guarde o estado da tela
    var receita by mutableStateOf<Receita?>(null)
        private set

    // Roda uma vez, quando o ViewModel é criado.
    init {
        sortear()
    }

    fun sortear() {
        viewModelScope.launch {
            // TODO 2: o pedido pode falhar. Cada desfecho é um estado.
            receita = buscarReceita(numero = (1..12).random())
        }
    }
}
