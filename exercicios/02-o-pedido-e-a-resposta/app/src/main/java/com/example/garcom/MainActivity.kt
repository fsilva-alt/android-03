package com.example.garcom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.garcom.ui.theme.ReceitasTheme
import kotlinx.coroutines.launch

val Verde = Color(0xFF2E8B45)
val Vermelho = Color(0xFFD0443A)
val Cinza = Color(0xFF85736C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceitasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Garcom(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Garcom(modifier: Modifier = Modifier) {
    // O caminho do pedido, depois do endereço da API.
    var caminho by remember { mutableStateOf("receitas/1.json") }
    // O que o servidor respondeu. Antes do primeiro pedido, nada.
    var resposta by remember { mutableStateOf<Resposta?>(null) }
    val scope = rememberCoroutineScope()
    val foco = LocalFocusManager.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedTextField(
            value = caminho,
            onValueChange = { caminho = it },
            label = { Text(text = stringResource(R.string.pedido)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "GET $API/$caminho",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = {
                foco.clearFocus()
                // O garçom leva o pedido e volta com a resposta. O pedir() está em Garcom.kt.
                scope.launch { resposta = pedir(caminho) }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.pedir))
        }
        Resultado(resposta = resposta)
    }
}

// Mostra o que o servidor respondeu: o status, o tipo do conteúdo e o conteúdo.
@Composable
fun Resultado(resposta: Resposta?) {
    if (resposta == null) {
        Text(
            text = stringResource(R.string.esperando),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    } else {
        Text(
            text = if (resposta.codigo == 0) {
                stringResource(R.string.sem_resposta)
            } else {
                "${resposta.codigo} · ${stringResource(significadoDe(resposta.codigo))}"
            },
            style = MaterialTheme.typography.titleLarge,
            color = corDe(resposta.codigo)
        )
        Text(
            text = resposta.tipo,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = resposta.corpo,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            modifier = Modifier.verticalScroll(rememberScrollState())
        )
    }
}

// O que quer dizer cada código de status. Devolve um texto de strings.xml.
fun significadoDe(codigo: Int): Int {
    // TODO 1: devolva R.string.deu_certo para 200 e R.string.nao_encontrado para 404
    return R.string.outro_codigo
}

// A cor do status na tela.
fun corDe(codigo: Int): Color {
    // TODO 2: Verde para os códigos de 200 a 299, Vermelho para os outros
    return Cinza
}

// A tela, no painel Preview do Android Studio. Ali o botão não faz pedidos.
@Preview(showBackground = true)
@Composable
fun GarcomPreview() {
    ReceitasTheme {
        Garcom()
    }
}

// O Resultado com duas respostas de exemplo: uma que deu certo e uma que não.
@Preview(showBackground = true)
@Composable
fun ResultadoPreview() {
    ReceitasTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Resultado(
                resposta = Resposta(
                    codigo = 200,
                    tipo = "application/json; charset=utf-8",
                    corpo = """{ "id": 1, "nome": "Brigadeiro" }"""
                )
            )
            Resultado(
                resposta = Resposta(
                    codigo = 404,
                    tipo = "text/html; charset=utf-8",
                    corpo = "<h1>404</h1>"
                )
            )
        }
    }
}
