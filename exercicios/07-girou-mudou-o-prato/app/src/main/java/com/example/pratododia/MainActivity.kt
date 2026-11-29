package com.example.pratododia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pratododia.ui.theme.ReceitasTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceitasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PratoDoDia(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// TODO 3: a receita e o sorteio passam a ser do ViewModel.
//         Receba o ViewModel aqui e apague o que a tela não precisa mais guardar.
@Composable
fun PratoDoDia(modifier: Modifier = Modifier) {
    // A receita sorteada. Antes de a primeira chegar, nenhuma.
    var receita by remember { mutableStateOf<Receita?>(null) }
    val scope = rememberCoroutineScope()

    // Roda uma vez, quando a tela aparece.
    LaunchedEffect(Unit) {
        receita = buscarReceita(numero = (1..12).random())
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.prato_do_dia),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        CartaoDaReceita(receita = receita)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                scope.launch {
                    receita = buscarReceita(numero = (1..12).random())
                }
            }
        ) {
            Text(text = stringResource(R.string.sortear))
        }
    }
}

// Mostra a receita. Enquanto não há receita, mostra um aviso.
@Composable
fun CartaoDaReceita(receita: Receita?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (receita == null) {
            Text(text = stringResource(R.string.buscando))
        } else {
            Text(
                text = receita.nome,
                style = MaterialTheme.typography.headlineLarge
            )
            Text(text = stringResource(R.string.detalhes, receita.categoria, receita.minutos))
            Text(text = receita.porcoes)
        }
    }
}

// O painel Preview do Android Studio não tem internet: ele mostra o cartão com uma receita de exemplo.
@Preview(showBackground = true)
@Composable
fun CartaoDaReceitaPreview() {
    ReceitasTheme {
        CartaoDaReceita(
            receita = Receita(nome = "Brigadeiro", categoria = "Doce", minutos = 25, porcoes = "30 unidades")
        )
    }
}
