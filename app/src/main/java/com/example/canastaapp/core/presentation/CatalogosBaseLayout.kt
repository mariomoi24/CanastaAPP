package com.example.canastaapp.core.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Contenedor base reutilizable para pantallas de catálogos que muestra la barra superior
 * y expone un espacio inferior para contenido personalizado.
 *
 * @param modifier Modificador para ajustar el tamaño externo del layout.
 * @param token Token del usuario; si es nulo se muestra el aviso de sesión.
 * @param onBack Acción a ejecutar al presionar el botón de regreso.
 * @param content Contenido específico de la pantalla que se colocará debajo de la barra.
 */
@Composable
fun CatalogosBaseLayout(
    modifier: Modifier = Modifier,
    token: String?,
    onBack: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CatalogosTopBar(
            modifier = Modifier.fillMaxWidth(),
            token = token,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            content = content
        )
    }
}
