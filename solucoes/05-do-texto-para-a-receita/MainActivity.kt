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
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

// O endereço da API do curso. Todo pedido começa por ele.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O cliente do Ktor: um só para o app inteiro. Ele sabe transformar JSON em objetos.
val cliente = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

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

@Composable
fun PratoDoDia(modifier: Modifier = Modifier) {
    // A receita sorteada. Antes do primeiro sorteio, nenhuma.
    var receita by remember { mutableStateOf<Receita?>(null) }
    val scope = rememberCoroutineScope()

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
                val numero = (1..12).random()
                scope.launch {
                    receita = cliente.get("$API/receitas/$numero.json").body()
                }
            }
        ) {
            Text(text = stringResource(R.string.sortear))
        }
    }
}

// Mostra a receita. Enquanto não há receita, mostra um convite.
@Composable
fun CartaoDaReceita(receita: Receita?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (receita == null) {
            Text(text = stringResource(R.string.toque_em_sortear))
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

@Preview(showBackground = true)
@Composable
fun PratoDoDiaPreview() {
    ReceitasTheme {
        PratoDoDia()
    }
}
