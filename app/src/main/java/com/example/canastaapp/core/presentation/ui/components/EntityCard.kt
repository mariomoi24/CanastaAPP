package com.example.canastaapp.core.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Componente Card reutilizable para mostrar entidades de forma consistente.
 *
 * Proporciona un contenedor visual con estilo uniforme (fondo gris, elevación, etc.)
 * que puede ser usado en diferentes pantallas para mostrar distintos tipos de datos.
 * El contenido interno se define a través del parámetro [content] (lambda composable).
 *
 * Sigue el patrón de composición de Jetpack Compose permitiendo máxima flexibilidad
 * en los datos mostrados mientras mantiene coherencia visual en toda la aplicación.
 *
 * @author Diego Rubi
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @param modifier Modifier para personalizar el layout desde el caller
 * @param onClick Callback cuando el usuario toca la tarjeta
 * @param content Lambda composable que define el contenido interno de la tarjeta
 *
 * @example
 * ```kotlin
 * EntityCard(onClick = { /* navegar */ }) {
 *     Text(text = "Datos específicos de la entidad")
 * }
 * ```
 */
@Composable
fun EntityCard(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.Gray),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            content()
        }
    }
}

