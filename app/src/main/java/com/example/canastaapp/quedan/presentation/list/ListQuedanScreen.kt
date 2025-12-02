package com.example.canastaapp.quedan.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.canastaapp.core.presentation.CatalogosBaseLayout
import com.example.canastaapp.core.presentation.ui.components.EntityCard
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanViewModel

@Composable
fun ListQuedanScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onItemClick: (QuedanEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {},
    goToCreateQuedan : () -> Unit = {}
) {
    val quedanList by viewModel.listQuedan.collectAsState()
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        if (quedanList.isEmpty()){
            Column(
                modifier = modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Por favor Crea un Quedan")
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = goToCreateQuedan,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Crear Quedan")
                }
            }
        }else{
            LazyColumn(
                modifier = modifier.fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(quedanList, key = { it.localId }) { quedan ->
                    QuedanCard(quedan = quedan, onClick = { onItemClick(quedan) })
                }
            }
        }
    }

}

@Composable
private fun QuedanCard(
    quedan: QuedanEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "#${quedan.numero}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Fecha: ${quedan.fecha}")
        Text(text = "Contacto ID: ${quedan.contactoId}")
        Text(text = "Entrega ID: ${quedan.entregaId}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Total: ${quedan.total}", style = MaterialTheme.typography.bodyLarge)
    }
}
