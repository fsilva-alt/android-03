package com.example.livrodereceitas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.livrodereceitas.ui.theme.ReceitasTheme

// Uma receita da lista, em um cartão.
@Composable
fun CartaoDaReceita(receita: Receita, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // O Coil baixa a imagem do endereço e a mostra quando ela chega.
            AsyncImage(
                model = receita.imagem,
                contentDescription = null,
                placeholder = painterResource(R.drawable.prato_vazio),
                error = painterResource(R.drawable.prato_vazio),
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = receita.nome,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = stringResource(R.string.detalhes, receita.categoria, receita.minutos),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = receita.porcoes,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartaoDaReceitaPreview() {
    ReceitasTheme {
        CartaoDaReceita(receita = receitasDeExemplo[0])
    }
}
