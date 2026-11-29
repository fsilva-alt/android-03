package com.example.pratododia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pratododia.ui.theme.ReceitasTheme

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

// A tela só mostra o que o ViewModel guarda e avisa quando alguém toca no botão.
@Composable
fun PratoDoDia(modifier: Modifier = Modifier, vm: PratoViewModel = viewModel()) {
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
        // A altura fixa evita que o botão mude de lugar quando o conteúdo troca.
        Box(modifier = Modifier.height(120.dp), contentAlignment = Alignment.Center) {
            // TODO 3: mostre uma coisa para cada estado
            CartaoDaReceita(receita = vm.receita)
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { vm.sortear() }) {
            Text(text = stringResource(R.string.sortear))
        }
    }
}

// Mostra a receita. Enquanto não há receita, mostra um aviso.
// TODO 4: o cartão só aparece no estado Sucesso, e ali sempre há receita. Tire o que sobrou.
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
