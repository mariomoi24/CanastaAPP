package com.example.canastaapp.home.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Modelo que representa una acción en la pantalla Home.
 *
 * Contiene la etiqueta mostrada, el icono, el color de fondo y el callback
 * asociado que será invocado cuando el usuario pulse la tarjeta.
 *
 * Además soporta un estado alterno (dual-state) que permite mostrar una
 * versión diferente del mismo elemento dependiendo de un booleano proporcionado
 * por `toggleStateProvider`. Esto es útil para elementos como "Autenticarse" / "Cerrar sesión".
 *
 * @property label Texto visible en la tarjeta (estado principal)
 * @property icon Icono mostrado al inicio de la tarjeta (estado principal)
 * @property color Color del fondo de la tarjeta (estado principal)
 * @property action Callback que se ejecuta al pulsar la tarjeta (estado principal)
 * @property toggleStateProvider Proveedor opcional que retorna true si debe usarse el estado alterno
 * @property altLabel Texto alterno mostrado cuando toggleStateProvider() == true
 * @property altIcon Icono alterno mostrado cuando toggleStateProvider() == true
 * @property altColor Color alterno mostrado cuando toggleStateProvider() == true
 * @property altAction Callback alterno que se ejecuta cuando toggleStateProvider() == true
 *
 * @example
 * ```kotlin
 * // Crear item que cambia entre Autenticarse y Cerrar sesión según isAuthenticated
 * val authItem = HomeActionItem(
 *   label = "Autenticarse",
 *   icon = Icons.Filled.Person,
 *   color = Color(0xFF00A2E8),
 *   action = { navController.navigate(AppRoutes.AUTH) },
 *   toggleStateProvider = { authViewModel.state.value.isAuthenticated },
 *   altLabel = "Cerrar sesión",
 *   altIcon = Icons.Filled.Person,
 *   altColor = Color(0xFFD32F2F),
 *   altAction = { authViewModel.signOut() }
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
    val action: () -> Unit,
    val toggleStateProvider: (() -> Boolean)? = null,
    val altLabel: String? = null,
    val altIcon: ImageVector? = null,
    val altColor: Color? = null,
    val altAction: (() -> Unit)? = null
)