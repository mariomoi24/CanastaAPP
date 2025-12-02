package com.example.canastaapp.delivery.presentation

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
import com.example.canastaapp.delivery.data.database.DeliveryEntity

@Composable
fun DeliveryScreen(
    modifier: Modifier = Modifier,
    viewModel: DeliveryViewModel,
    onItemClick: (DeliveryEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {}
) {
    val deliveryList by viewModel.listDeliveries.collectAsState()
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        if (deliveryList.isEmpty()) {
            EmptyStateMessage(modifier = Modifier)
        } else
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(deliveryList, key = { it.id }) { delivery ->
                DeliveryCard(delivery = delivery, onClick = { onItemClick(delivery) })
            }
        }
    }

}

@Composable
private fun DeliveryCard(
    delivery: DeliveryEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Entrega #${delivery.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${delivery.name}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${delivery.id}", style = MaterialTheme.typography.bodySmall)
    }
}

