package com.example.canastaapp.home.presentation

/**
 * Pantalla principal (Home) que muestra acciones principales como tarjetas en una sola columna.
 *
 * Dispone las acciones en una columna centrada, con tarjetas más grandes y mayor separación
 * para mejorar la accesibilidad y legibilidad en dispositivos móviles.
 *
 * @author Diego Rubi
 * @created 2025-10-27
 * @modified 2025-10-27
 */

import androidx.compose.foundation.background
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
 * Composable que renderiza la pantalla Home con acciones en tarjetas grandes (una columna).
 *
 * @param modifier Modifier opcional para personalizar la disposición
 * @param actions Agrupación de callbacks para cada acción (ver `HomeActions`)
 *
 * @example
 * ```kotlin
 * HomeScreen(actions = HomeActions(onAuthenticate = { /*navigate*/ }))
 * ```
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    actions: HomeActions = HomeActions()
) {
    val items = defaultHomeItems(actions)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp, alignment = Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items.forEach { item ->
            HomeActionCard(
                label = item.label,
                icon = item.icon,
                backgroundColor = item.color,
                onClick = item.action,
                modifier = Modifier.fillMaxWidth(0.92f),
                height = 84.dp
            )
        }
    }
}