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
import com.example.canastaapp.core.presentation.ui.components.EntityCard
import com.example.canastaapp.producer.data.database.ProducerEntity

/**
 * Pantalla que muestra en tarjetas los productores disponibles.
 *
 * Consume `listProducers` desde el [ProducerViewModel] y renderiza cada elemento mediante
 * el componente genérico [EntityCard] con la información relevante (id, nombre,
 * comunidad y estado de productor).
 *
 * El [viewModel] debe ser proporcionado por el caller (por ejemplo usando Hilt
 * con `hiltViewModel()` en el NavHost/Activity). Esto evita dependencias directas
 * a la librería de navegación Hilt en esta pantalla.
 *
 * Usa Material3 y sigue el flujo UI -> ViewModel -> Repository.
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @param modifier Modifier para personalizar el layout desde el caller
 * @param viewModel ViewModel que expone `listProducers` (proveer desde el caller)
 * @param onItemClick Callback cuando el usuario toca una Card; recibe la entidad seleccionada
 *
 * @example
 * ```kotlin
 * // En un NavHost/Activity
 * ProducerScreen(viewModel = viewModel(), onItemClick = { producer -> navigateToDetails(producer.id) })
 * ```
 */
@Composable
fun ProducerScreen(
    modifier: Modifier = Modifier,
    viewModel: ProducerViewModel,
    onItemClick: (ProducerEntity) -> Unit = {}
) {
    val producerList by viewModel.listProducers.collectAsState()

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(producerList, key = { it.id }) { producer ->
            ProducerCard(producer = producer, onClick = { onItemClick(producer) })
        }
    }
}

/**
 * Tarjeta para mostrar información de un Productor.
 *
 * Usa el componente genérico [EntityCard] para mantener consistencia visual
 * con otras pantallas de listado (ej: ProductScreen, ListQuedanScreen, UOFScreen).
 *
 * @param producer Entidad a mostrar
 * @param onClick Callback cuando el usuario toca la tarjeta
 */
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

