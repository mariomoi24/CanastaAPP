package com.example.canastaapp.core.domain.navigation

/**
 * Archivo que define el NavHost principal de la aplicación.
 *
 * Contiene la configuración de navegación usando Jetpack Compose Navigation.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost  /* 📚 Navigation host for Compose */
import androidx.navigation.compose.composable  /* 📚 Route definition for navigation */
import androidx.navigation.compose.rememberNavController  /* 📚 State holder for navigation */

/**
 * Composable que configura el NavHost de navegación de la aplicación.
 *
 * Gestiona la navegación entre pantallas usando Jetpack Compose Navigation,
 * con un Scaffold que proporciona la estructura básica de la UI.
 */
@Composable
fun NavHost(
    finish: () -> Unit
) {
    val navController = rememberNavController()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .consumeWindowInsets(innerPadding)
        ) {
            composable(AppRoutes.HOME) { backStackEntry ->
                Text(
                    text = "Home",
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}