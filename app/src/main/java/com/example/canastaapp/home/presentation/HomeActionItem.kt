package com.example.canastaapp.home.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Modelo que representa una acción en la pantalla Home.
 *
 * Contiene la etiqueta mostrada, el icono, el color de fondo y el callback
 * asociado que será invocado cuando el usuario pulse la tarjeta.
 *
 * @property label Texto visible en la tarjeta
 * @property icon Icono mostrado al inicio de la tarjeta
 * @property color Color del fondo de la tarjeta
 * @property action Callback que se ejecuta al pulsar la tarjeta
 *
 * @example
 * ```kotlin
 * val item = HomeActionItem(
 *   label = "Autenticarse",
 *   icon = Icons.Filled.Person,
 *   color = Color(0xFF00A2E8),
 *   action = { /* navigate to auth */ }
 * )
 * ```
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */
data class HomeActionItem(
    val label: String,
    val icon: ImageVector,
    val color: Color,
    val action: () -> Unit
)