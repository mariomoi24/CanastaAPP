package com.example.canastaapp.catalog.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pantalla de catálogos con botones para navegar a secciones (Productos, Productores, etc.)
 *
 * Proporciona una UI centrada con botones estilizados que, por ahora, disparan acciones TODO
 * dentro del ViewModel. Está diseñada para ser usada con Hilt y Jetpack Compose.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 *
 * @example
 * ```kotlin
 * CatalogosScreen(viewModel = hiltViewModel(), onBack = { navController.popBackStack() })
 * ```
 */
@Composable
fun CatalogosScreen(
    viewModel: CatalogosViewModel,
    onBack: () -> Unit = {}
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top row: status text + back button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Sin autenticar",
                    modifier = Modifier.align(Alignment.CenterStart),
                    fontSize = 14.sp
                )

                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.CenterEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            }

            // Espacio superior
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                val buttonModifier = Modifier
                    .width(260.dp)
                    .height(52.dp)

                // Botón principal de actualización
                StyledButton(
                    text = "Actualizar catálogos",
                    background = Color(0xFFc68a1a), // ámbar similar
                    onClick = { viewModel.onUpdateCatalogs() },
                    modifier = buttonModifier
                )

                // Otros botones verdes
                StyledButton(
                    text = "Productos",
                    background = Color(0xFF2ECC40),
                    onClick = { viewModel.onProductosClick() },
                    modifier = buttonModifier
                )

                StyledButton(
                    text = "Productores",
                    background = Color(0xFF2ECC40),
                    onClick = { viewModel.onProductoresClick() },
                    modifier = buttonModifier
                )

                StyledButton(
                    text = "Comunidades",
                    background = Color(0xFF2ECC40),
                    onClick = { viewModel.onComunidadesClick() },
                    modifier = buttonModifier
                )

                StyledButton(
                    text = "Entregas",
                    background = Color(0xFF2ECC40),
                    onClick = { viewModel.onEntregasClick() },
                    modifier = buttonModifier
                )

                StyledButton(
                    text = "Unidades de medida",
                    background = Color(0xFF2ECC40),
                    onClick = { viewModel.onUnidadesClick() },
                    modifier = buttonModifier
                )
            }
        }
    }
}

/**
 * Botón estilizado reutilizable para la pantalla de catálogos
 *
 * @param text Texto mostrado en el botón
 * @param background Color de fondo del botón
 * @param onClick Acción a ejecutar al pulsar
 * @param modifier Modificador de Compose para dimensionar/posicionar
 *
 * @example
 * ```kotlin
 * StyledButton("Productos", Color.Green, onClick = { /* TODO */ })
 * ```
 */
@Composable
private fun StyledButton(
    text: String,
    background: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = background)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

