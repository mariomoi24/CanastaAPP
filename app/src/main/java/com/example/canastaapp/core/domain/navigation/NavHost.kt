package com.example.canastaapp.core.domain.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.canastaapp.home.presentation.HomeScreen
import com.example.canastaapp.home.presentation.defaultHomeItems
import com.example.canastaapp.home.presentation.homeActionsList

/**
 * Archivo que define el NavHost principal de la aplicación.
 *
 * Contiene la configuración de navegación usando Jetpack Compose Navigation.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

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
    val actions = homeActionsList(navController, finish)
    val homeItems = defaultHomeItems(actions)
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .consumeWindowInsets(innerPadding)
        ) {
            composable(AppRoutes.HOME) { backStackEntry ->
                HomeScreen(
                    modifier = Modifier.padding(innerPadding),
                    items = homeItems
                )
            }
            composable(AppRoutes.AUTH) { backStackEntry ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "Autenticarse")
                }
            }
            composable(AppRoutes.CREATE) { backStackEntry ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "Crear quedan")
                }
            }
            composable(AppRoutes.LIST) { backStackEntry ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "Quedan creados")
                }
            }
            composable(AppRoutes.CATALOG) { backStackEntry ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "Catálogos")
                }
            }
            composable(AppRoutes.SETTINGS) { backStackEntry ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "Configuración")
                }
            }
        }
    }
}