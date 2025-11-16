package com.example.canastaapp.community.presentation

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
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.core.presentation.ui.components.EntityCard

/**
 * Pantalla que muestra en tarjetas las comunidades disponibles.
 *
 * Consume `listCommunities` desde el [CommunityViewModel] y renderiza cada elemento mediante
 * el componente genérico [EntityCard] con la información relevante (id y nombre de la comunidad).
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
 * @param viewModel ViewModel que expone `listCommunities` (proveer desde el caller)
 * @param onItemClick Callback cuando el usuario toca una Card; recibe la entidad seleccionada
 *
 * @example
 * ```kotlin
 * // En un NavHost/Activity
 * CommunityScreen(viewModel = viewModel(), onItemClick = { community -> navigateToDetails(community.id) })
 * ```
 */
@Composable
fun CommunityScreen(
    modifier: Modifier = Modifier,
    viewModel: CommunityViewModel,
    onItemClick: (CommunityEntity) -> Unit = {}
) {
    val communityList by viewModel.listCommunities.collectAsState()

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(communityList, key = { it.id }) { community ->
            CommunityCard(community = community, onClick = { onItemClick(community) })
        }
    }
}

/**
 * Tarjeta para mostrar información de una Comunidad.
 *
 * Usa el componente genérico [EntityCard] para mantener consistencia visual
 * con otras pantallas de listado (ej: ProductScreen, ListQuedanScreen, UOFScreen, ProducerScreen).
 *
 * @param community Entidad a mostrar
 * @param onClick Callback cuando el usuario toca la tarjeta
 */
@Composable
private fun CommunityCard(
    community: CommunityEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Comunidad #${community.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${community.name}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${community.id}", style = MaterialTheme.typography.bodySmall)
    }
}

