package com.example.canastaapp.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.auth.presentation.AuthViewModel

/**
 * Pantalla principal (Home) que muestra acciones principales como tarjetas en una sola columna.
 *
 * Dispone las acciones en una columna centrada, con tarjetas más grandes y mayor separación
 * para mejorar la accesibilidad y legibilidad en dispositivos móviles.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

/**
 * Composable que renderiza la pantalla Home con acciones en tarjetas grandes (una columna).
 *
 * Ahora soporta elementos con estado dual: si `item.toggleStateProvider` está presente
 * y devuelve `true`, se usará la versión alterna del item (altLabel/altIcon/altColor/altAction).
 * Esto permite, por ejemplo, cambiar la tarjeta de "Autenticarse" a "Cerrar sesión" según
 * el estado de autenticación del usuario.
 *
 * @param modifier Modifier opcional para personalizar la disposición
 * @param items Lista de `HomeActionItem` (soporta dual-state)
 * @param authViewModel ViewModel de autenticación para consultar estado si es necesario
 *
 * @example
 * ```kotlin
 * HomeScreen(items = defaultHomeItems(homeActionsList(navController, {}), authViewModel = authViewModel))
 * ```
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    items : List<HomeActionItem>,
    authViewModel: AuthViewModel,
    authData : AuthEntity?
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = if (authData != null) "Bienvenido ${authData.username}" else "Bienvenido",
            color = Color.Black,
            style = MaterialTheme.typography.h4,
            modifier = Modifier
        )
        if (authData == null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "No estás autenticado",
                color = Color.Red,
                style = MaterialTheme.typography.body1,
            )
        }
        Spacer(Modifier.height(8.dp))
        items.forEach { item ->
            val useAlt = item.toggleStateProvider?.invoke() ?: false
            val label = if (useAlt) item.altLabel ?: item.label else item.label
            val icon = if (useAlt) item.altIcon ?: item.icon else item.icon
            val color = if (useAlt) item.altColor ?: item.color else item.color
            val action = if (useAlt) item.altAction ?: item.action else item.action
            HomeActionCard(
                label = label,
                icon = icon,
                backgroundColor = color,
                onClick = action,
                modifier = Modifier.fillMaxWidth(0.92f),
                height = 84.dp
            )
        }
    }
}