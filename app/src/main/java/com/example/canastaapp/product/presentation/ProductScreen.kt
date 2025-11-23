package com.example.canastaapp.product.presentation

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
import com.example.canastaapp.core.presentation.ui.components.EmptyStateMessage
import com.example.canastaapp.core.presentation.ui.components.EntityCard
import com.example.canastaapp.product.data.database.ProductEntity

/**
 * Pantalla que muestra en tarjetas los productos disponibles.
 *
 * Consume `listProducts` desde el [ProductViewModel] y renderiza cada elemento mediante
 * el componente genérico [EntityCard] con la información relevante (id, nombre,
 * precio estándar y ID de unidad de medida).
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
 * @param viewModel ViewModel que expone `listProducts` (proveer desde el caller)
 * @param onItemClick Callback cuando el usuario toca una Card; recibe la entidad seleccionada
 *
 * @example
 * ```kotlin
 * // En un NavHost/Activity
 * ProductScreen(viewModel = viewModel(), onItemClick = { product -> navigateToDetails(product.id) })
 * ```
 */
@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel,
    onItemClick: (ProductEntity) -> Unit = {}
) {
    val productList by viewModel.listProducts.collectAsState()
    if (productList.isEmpty()) {
        EmptyStateMessage(modifier = modifier)
        return
    }
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(productList, key = { it.id }) { product ->
            ProductCard(product = product, onClick = { onItemClick(product) })
        }
    }
}

/**
 * Tarjeta para mostrar información de un Producto.
 *
 * Usa el componente genérico [EntityCard] para mantener consistencia visual
 * con otras pantallas de listado (ej: ListQuedanScreen).
 *
 * @param product Entidad a mostrar
 * @param onClick Callback cuando el usuario toca la tarjeta
 */
@Composable
private fun ProductCard(
    product: ProductEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Producto #${product.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${product.name}")
        Text(text = "UOM ID: ${product.uomId}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${product.id}", style = MaterialTheme.typography.bodySmall)
    }
}

