package com.example.canastaapp.quedan.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.canastaapp.quedan.data.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanViewModel

/**
 * Pantalla que muestra en tarjetas (Cards) los registros de "quedan" creados localmente.
 *
 * Consume `listQuedan` desde el [QuedanViewModel] y renderiza cada elemento en una Card
 * con la información relevante (numero, fecha, contacto, entrega y total).
 *
 * El [viewModel] debe ser proporcionado por el caller (por ejemplo usando Hilt
 * con `hiltViewModel()` en el NavHost/Activity). Esto evita dependencias directas
 * a la librería de navegación Hilt en esta pantalla.
 *
 * Usa Material3 y sigue el flujo UI -> ViewModel -> Repository.
 *
 * @created 2025-11-05
 * @modified 2025-11-05
 *
 * @param modifier Modifier para personalizar el layout desde el caller
 * @param viewModel ViewModel que expone `listQuedan` (proveer desde el caller)
 * @param onItemClick Callback cuando el usuario toca una Card; recibe la entidad seleccionada
 *
 * @example
 * ```kotlin
 * // En un NavHost/Activity
 * ListQuedanScreen(viewModel = hiltViewModel(), onItemClick = { quedan -> navigateToDetails(quedan.localId) })
 * ```
 */
@Composable
fun ListQuedanScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onItemClick: (QuedanEntity) -> Unit = {}
) {
    val quedanList by viewModel.listQuedan.collectAsState()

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

@Composable
private fun QuedanCard(
    quedan: QuedanEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.Gray),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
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
}
