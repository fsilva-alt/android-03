package com.example.livrodereceitas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.livrodereceitas.ui.theme.ReceitasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceitasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Livro(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// A tela do livro: o título e, embaixo, uma coisa para cada estado.
@Composable
fun Livro(modifier: Modifier = Modifier, vm: LivroViewModel = viewModel()) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
        )
        when (val estado = vm.estado) {
            Estado.Carregando -> Aviso {
                CircularProgressIndicator()
            }
            is Estado.Sucesso -> ListaDeReceitas(receitas = estado.receitas)
            Estado.Erro -> Aviso {
                Text(text = stringResource(R.string.erro), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { vm.carregar() }) {
                    Text(text = stringResource(R.string.tentar_de_novo))
                }
            }
        }
    }
}

// As receitas que chegaram do servidor, uma embaixo da outra.
@Composable
fun ListaDeReceitas(receitas: List<Receita>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(receitas) { receita ->
            CartaoDaReceita(receita = receita)
        }
    }
}

// Um recado no meio da tela: o indicador de carregamento, o erro...
@Composable
fun Aviso(conteudo: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        conteudo()
    }
}

// O painel Preview do Android Studio não tem internet: ele mostra a lista com receitas de exemplo.
@Preview(showBackground = true)
@Composable
fun ListaDeReceitasPreview() {
    ReceitasTheme {
        ListaDeReceitas(receitas = receitasDeExemplo)
    }
}
