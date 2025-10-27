package com.example.canastaapp.home.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.canastaapp.core.domain.navigation.AppRoutes

/**
 * Lista predeterminada de acciones para la pantalla Home.
 *
 * Proporciona una fábrica sencilla para crear la lista de
 * `HomeActionItem` con iconos y colores por defecto, separando
 * la definición de datos de la composición UI.
 *
 * @param actions Contenedor de callbacks para cada acción (ver `HomeActions`)
 * @return Lista de elementos `HomeActionItem` lista para usar en `HomeScreen`
 *
 * @example
 * ```kotlin
 * val items = defaultHomeItems(HomeActions(onAuthenticate = { /* navigate */ }))
 * HomeScreen(actions = HomeActions(onAuthenticate = { /* navigate */ }))
 * ```
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */
fun defaultHomeItems(actions: HomeActions): List<HomeActionItem> {
    return listOf(
        HomeActionItem(
            label = "Autenticarse",
            icon = Icons.Filled.Person,
            color = Color(0xFF00A2E8),
            action = actions.onAuthenticate
        ),
        HomeActionItem(
            label = "Crear quedan",
            icon = Icons.Filled.Add,
            color = Color(0xFF5FE400),
            action = actions.onCreateQuedan
        ),
        HomeActionItem(
            label = "Quedan creados",
            icon = Icons.AutoMirrored.Filled.List,
            color = Color(0xFF5FE400),
            action = actions.onQuedansCreated
        ),
        HomeActionItem(
            label = "Catálogos",
            icon = Icons.Filled.Book,
            color = Color(0xFF5FE400),
            action = actions.onCatalogs
        ),
        HomeActionItem(
            label = "Configuración",
            icon = Icons.Filled.Settings,
            color = Color(0xFFF2E800),
            action = actions.onSettings
        )
    )
}

fun homeActionsList(navController: NavController, finish: () -> Unit): HomeActions {
    return HomeActions(
        onAuthenticate = { navController.navigate(AppRoutes.AUTH) },
        onCreateQuedan = { navController.navigate(AppRoutes.CREATE) },
        onQuedansCreated = { navController.navigate(AppRoutes.LIST) },
        onCatalogs = { navController.navigate(AppRoutes.CATALOG) },
        onSettings = { navController.navigate(AppRoutes.SETTINGS) },
    )
}
