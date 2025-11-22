package com.example.canastaapp.catalog.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.canastaapp.core.domain.navigation.AppRoutes

/**
 * Pantalla de catálogos con botones para navegar a secciones (Productos, Productores, etc.)
 *
 * Proporciona una UI centrada con botones estilizados que disparan navegación
 * hacia las pantallas de Productos, Productores, Comunidades, Entregas y Unidades.
 * Está diseñada para ser usada con Hilt y Jetpack Compose.
 *
 * @param modifier Modificador para posicionar la pantalla
 * @param viewModel ViewModel que gestiona la lógica de catálogos
 * @param isLoggedIn Indicador de autenticación del usuario
 * @param navController Controlador de navegación para acceder a otras pantallas
 * @param onBack Callback para volver a la pantalla anterior
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 *
 * @example
 * ```kotlin
 * CatalogosScreen(
 *     viewModel = hiltViewModel(),
 *     navController = navController,
 *     onBack = { navController.popBackStack() }
 * )
 * ```
 */
@Composable
fun CatalogosScreen(
    modifier: Modifier,
    token: String?,
    viewModel: CatalogosViewModel,
    isLoggedIn: Boolean,
    navController: NavController,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            if (token == null) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "No estás autenticado",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }

            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterEnd)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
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
                background = Color(0xFFc68a1a),
                onClick = {
                    if (token != null) {
                        viewModel.onUpdateCatalogs(
                            token = token,
                            onSuccess = {
                                Toast.makeText(
                                    context,
                                    "Catálogos actualizados",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            onError = {
                                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                            }
                        )
                    } else {
                        Toast.makeText(context, "No estás autenticado", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = buttonModifier
            )

            // Otros botones verdes - Navegación a pantallas específicas
            StyledButton(
                text = "Productos",
                background = Color(0xFF2ECC40),
                onClick = { navController.navigate(AppRoutes.PRODUCT) },
                modifier = buttonModifier
            )

            StyledButton(
                text = "Productores",
                background = Color(0xFF2ECC40),
                onClick = { navController.navigate(AppRoutes.PRODUCTORS) },
                modifier = buttonModifier
            )

            StyledButton(
                text = "Comunidades",
                background = Color(0xFF2ECC40),
                onClick = { navController.navigate(AppRoutes.COMUNITY) },
                modifier = buttonModifier
            )

            StyledButton(
                text = "Entregas",
                background = Color(0xFF2ECC40),
                onClick = { navController.navigate(AppRoutes.DELIVERY) },
                modifier = buttonModifier
            )

            StyledButton(
                text = "Unidades de medida",
                background = Color(0xFF2ECC40),
                onClick = { navController.navigate(AppRoutes.UNIT_OF_MEASURE) },
                modifier = buttonModifier
            )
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

