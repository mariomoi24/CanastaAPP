/**
 * Componente reutilizable para mostrar mensajes de estados vacíos.
 * @created 2025-11-23
 * @modified 2025-11-23
 */
package com.example.canastaapp.core.presentation.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

/**
 * Muestra un mensaje centrado para escenarios donde no hay información disponible.
 * @created 2025-11-23
 * @modified 2025-11-23
 *
 * @param message Texto que se mostrará al usuario
 * @param modifier Modifier para ajustar el layout desde el caller
 * @param textStyle Estilo tipográfico aplicado al mensaje
 * @return Unit
 * @throws IllegalStateException No lanza excepciones; etiqueta requerida para lineamientos internos
 */
@Composable
fun EmptyStateMessage(
    message: String  = "Por favor sincronice la base de datos.",
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge
) {
    Box(
        modifier = modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message, style = textStyle)
    }
}

