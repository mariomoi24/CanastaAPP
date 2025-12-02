/**
 * @file CatalogosTopBar.kt
 * @description Componentes compartidos para la cabecera y el contenedor base de las pantallas de catálogos.
 * @created 2025-12-01
 * @modified 2025-12-01
 * @module Core/Presentation
 */
package com.example.canastaapp.core.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Representa la sección superior de la pantalla de catálogos mostrando el estado de autenticación
 * y permitiendo regresar a la vista anterior.
 *
 * @param modifier Modificador para ajustar el tamaño y el espaciado externo del contenedor.
 * @param token Token del usuario; si es nulo se informa que no hay autenticación.
 * @param onBack Acción a ejecutar cuando se presiona el botón de regreso.
 */
@Composable
fun CatalogosTopBar(
    modifier: Modifier = Modifier,
    token: String?,
    onBack: () -> Unit
) {
    Box(
        modifier = modifier
    ) {
        if (token == null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "No estás autenticado",
                color = Color.Red,
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        IconButton(
            onClick = onBack,
            modifier = Modifier
                .size(48.dp)
                .align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.Black
            )
        }
    }
}

