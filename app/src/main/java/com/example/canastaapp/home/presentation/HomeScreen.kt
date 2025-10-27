package com.example.canastaapp.home.presentation

/**
 * Pantalla principal (Home) que muestra acciones principales como botones.
 *
 * Proporciona una vista centralizada con cinco botones que siguen el diseño
 * mostrado en el mock: un botón superior azul y tres botones verdes con
 * separación vertical, y un botón inferior amarillo para configuración.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


/**
 * Composable que renderiza la pantalla Home con botones estilizados.
 *
 * @param modifier Modifier opcional para personalizar la disposición
 * @param actions Agrupación de callbacks para cada botón
 *
 * @example
 * ```kotlin
 * HomeScreen(modifier = Modifier, actions = HomeActions(onAuthenticate = { /*...*/ }))
 * ```
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    actions: HomeActions = HomeActions()
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp, alignment = Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HomeActionButton(
            label = "Autenticarse",
            backgroundColor = Color(0xFF00A2E8), // azul
            onClick = actions.onAuthenticate,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        HomeActionButton(
            label = "Crear quedan",
            backgroundColor = Color(0xFF5FE400), // verde claro
            onClick = actions.onCreateQuedan,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        HomeActionButton(
            label = "Quedan creados",
            backgroundColor = Color(0xFF5FE400), // verde claro
            onClick = actions.onQuedansCreated,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        HomeActionButton(
            label = "Catalogos",
            backgroundColor = Color(0xFF5FE400), // verde claro
            onClick = actions.onCatalogs,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        HomeActionButton(
            label = "Configuración",
            backgroundColor = Color(0xFFF2E800), // amarillo
            onClick = actions.onSettings,
            modifier = Modifier.fillMaxWidth(0.8f)
        )
    }
}