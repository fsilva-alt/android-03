package com.example.pedido

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pedido.ui.theme.ReceitasTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceitasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Pedido(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Pedido(modifier: Modifier = Modifier) {
    // O passo do pedido: 1 = ninguém pediu ainda, 2 = preparando, 3 = o prato chegou.
    var passo by remember { mutableStateOf(1) }
    // Quantos pães de queijo foram comidos durante a espera.
    var paes by remember { mutableStateOf(0) }
    // O lugar onde as corrotinas desta tela rodam.
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(240.dp), contentAlignment = Alignment.Center) {
            when (passo) {
                1 -> Image(
                    painter = painterResource(R.drawable.prato_vazio),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
                2 -> CircularProgressIndicator(modifier = Modifier.size(72.dp))
                else -> Image(
                    painter = painterResource(R.drawable.coxinha),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = when (passo) {
                1 -> stringResource(R.string.faca_o_pedido)
                2 -> stringResource(R.string.preparando)
                else -> stringResource(R.string.chegou)
            },
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                scope.launch {
                    passo = 2
                    prepararPrato()
                    passo = 3
                }
            },
            enabled = passo != 2
        ) {
            Text(text = stringResource(R.string.pedir))
        }
        Spacer(modifier = Modifier.height(40.dp))
        OutlinedButton(onClick = { paes++ }) {
            Text(text = stringResource(R.string.comer_pao))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.paes_comidos, paes),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// O tempo que a cozinha leva. Por ter uma espera dentro, só pode ser chamada de uma corrotina.
suspend fun prepararPrato() {
    delay(3000)
}

@Preview(showBackground = true)
@Composable
fun PedidoPreview() {
    ReceitasTheme {
        Pedido()
    }
}
