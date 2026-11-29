package com.example.pratododia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pratododia.ui.theme.ReceitasTheme
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.launch

// O endereço da API do curso. Todo pedido começa por ele.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O cliente do Ktor: um só para o app inteiro.
// TODO 2: ensine o cliente a ler JSON
val cliente = HttpClient(OkHttp)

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
    // O texto que o servidor respondeu.
    // TODO 3: no lugar do texto, guarde uma Receita
    var resposta by remember { mutableStateOf("") }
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
        // TODO 4: no lugar da caixa, mostre o CartaoDaReceita
        CaixaDaResposta(texto = resposta)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                val numero = (1..12).random()
                scope.launch {
                    resposta = cliente.get("$API/receitas/$numero.json").bodyAsText()
                }
            }
        ) {
            Text(text = stringResource(R.string.sortear))
        }
    }
}

// TODO 4: escreva aqui o CartaoDaReceita

// A caixa que mostra o texto que veio do servidor, do jeito que veio.
@Composable
fun CaixaDaResposta(texto: String, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = 420.dp)
    ) {
        Text(
            text = if (texto == "") stringResource(R.string.nada_ainda) else texto,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(12.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PratoDoDiaPreview() {
    ReceitasTheme {
        PratoDoDia()
    }
}
