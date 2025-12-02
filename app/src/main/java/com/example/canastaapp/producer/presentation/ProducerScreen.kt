package com.example.canastaapp.producer.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.canastaapp.core.presentation.CatalogosBaseLayout
import com.example.canastaapp.core.presentation.ui.components.EmptyStateMessage
import com.example.canastaapp.core.presentation.ui.components.EntityCard
import com.example.canastaapp.producer.data.database.ProducerEntity

@Composable
fun ProducerScreen(
    modifier: Modifier = Modifier,
    viewModel: ProducerViewModel,
    onItemClick: (ProducerEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {}
) {
    val producerList by viewModel.listProducers.collectAsState()
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        if (producerList.isEmpty()) {
            EmptyStateMessage(modifier = Modifier)
        } else
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(producerList, key = { it.id }) { producer ->
                ProducerCard(producer = producer, onClick = { onItemClick(producer) })
            }
        }
    }

}


@Composable
private fun ProducerCard(
    producer: ProducerEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Productor #${producer.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${producer.name}")
        if (producer.communityId != null) {
            Text(text = "Comunidad ID: ${producer.communityId}")
        }
        Text(text = "Es Productor: ${if (producer.isProducer) "Sí" else "No"}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${producer.id}", style = MaterialTheme.typography.bodySmall)
    }
}

