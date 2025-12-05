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

fun defaultHomeItems(actions: HomeActions, authStateProvider: (() -> Boolean)?): List<HomeActionItem> {
    return listOf(
        HomeActionItem(
            label = "Autenticarse",
            icon = Icons.Filled.Person,
            color = Color(0xFF00A2E8),
            action = actions.onAuthenticate,
            toggleStateProvider = authStateProvider,
            altLabel = "Cerrar sesión",
            altIcon = Icons.Filled.Person,
            altColor = Color(0xFFD32F2F),
            altAction = actions.onLogout
        ),
        HomeActionItem(
            label = "Crear quedan",
            icon = Icons.Filled.Add,
            color = Color(0xFF528832),
            action = actions.onCreateQuedan
        ),
        HomeActionItem(
            label = "Quedan creados",
            icon = Icons.AutoMirrored.Filled.List,
            color = Color(0xFF528832),
            action = actions.onQuedansCreated
        ),
        HomeActionItem(
            label = "Catálogos",
            icon = Icons.Filled.Book,
            color = Color(0xFF528832),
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

fun homeActionsList(
    navController: NavController,
    onLogout: () -> Unit,
    finish: () -> Unit,
): HomeActions {
    return HomeActions(
        onAuthenticate = { navController.navigate(AppRoutes.AUTH) },
        onCreateQuedan = { navController.navigate(AppRoutes.CREATE) },
        onQuedansCreated = { navController.navigate(AppRoutes.LIST) },
        onCatalogs = { navController.navigate(AppRoutes.CATALOG) },
        onSettings = { navController.navigate(AppRoutes.SETTINGS) },
        onLogout = onLogout
    )
}
