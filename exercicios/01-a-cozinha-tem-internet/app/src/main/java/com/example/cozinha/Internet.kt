package com.example.cozinha

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Este arquivo já usa o que o curso ensina: Ktor, Kotlinx Serialization e Coil.
// Você não precisa entender nada daqui agora. Ao fim do curso, volte e leia de novo.

// O endereço da API do curso.
const val API = "https://fsilva-alt.github.io/android-03/api"

// O que este app aproveita de uma receita.
@Serializable
data class Prato(val nome: String, val imagem: String)

// "by lazy": o cliente só é criado na hora do primeiro pedido.
private val cliente by lazy {
    HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
}

// O que pode acontecer com um pedido.
private sealed interface Pedido {
    data object Esperando : Pedido
    data class Chegou(val prato: Prato) : Pedido
    data object NaoExiste : Pedido
    data class Falhou(val motivo: String) : Pedido
}

// Busca a receita com esse número na API e mostra o prato.
// Se não der certo, mostra um prato vazio e diz o que houve.
@Composable
fun PratoDaInternet(numero: Int, modifier: Modifier = Modifier) {
    // O painel Preview do Android Studio não tem internet. Lá, no lugar do pedido, vai um aviso.
    if (LocalInspectionMode.current) {
        Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
            PratoVazio()
            Legenda(
                titulo = stringResource(R.string.preview_titulo),
                texto = stringResource(R.string.preview_texto)
            )
        }
        return
    }

    var pedido by remember { mutableStateOf<Pedido>(Pedido.Esperando) }

    LaunchedEffect(numero) {
        pedido = try {
            val resposta = cliente.get("$API/receitas/$numero.json")
            if (resposta.status == HttpStatusCode.NotFound) {
                Pedido.NaoExiste
            } else {
                Pedido.Chegou(resposta.body())
            }
        } catch (e: Exception) {
            Pedido.Falhou(e::class.simpleName ?: "erro")
        }
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        when (val atual = pedido) {
            Pedido.Esperando -> {
                Box(modifier = Modifier.size(260.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                Legenda(
                    titulo = stringResource(R.string.buscando),
                    texto = ""
                )
            }

            is Pedido.Chegou -> {
                AsyncImage(
                    model = atual.prato.imagem,
                    contentDescription = null,
                    modifier = Modifier
                        .size(260.dp)
                        .clip(CircleShape)
                )
                Legenda(
                    titulo = atual.prato.nome,
                    texto = stringResource(R.string.veio_da_internet, numero)
                )
            }

            Pedido.NaoExiste -> {
                PratoVazio()
                Legenda(
                    titulo = stringResource(R.string.nao_existe_titulo, numero),
                    texto = stringResource(R.string.nao_existe_texto)
                )
            }

            is Pedido.Falhou -> {
                PratoVazio()
                Legenda(
                    titulo = stringResource(R.string.sem_resposta_titulo),
                    texto = stringResource(R.string.sem_resposta_texto, atual.motivo)
                )
            }
        }
    }
}

@Composable
private fun PratoVazio() {
    Image(
        painter = painterResource(R.drawable.prato_vazio),
        contentDescription = null,
        modifier = Modifier.size(260.dp)
    )
}

@Composable
private fun Legenda(titulo: String, texto: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = titulo,
        style = MaterialTheme.typography.headlineSmall,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = texto,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
}
