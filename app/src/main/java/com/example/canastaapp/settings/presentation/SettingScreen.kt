package com.example.canastaapp.settings.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pantalla de configuración de la aplicación.
 *
 * Permite al usuario configurar parámetros globales como la base de datos
 * y la dirección IP del servidor. Proporciona una UI limpia y elegante
 * con campos de entrada y botones de acción.
 *
 * @param modifier Modificador para posicionar la pantalla
 * @param onBack Callback para volver a la pantalla anterior
 * @param onSaveSettings Callback invocado al guardar los cambios
 * @param onTestConnection Callback para probar la conexión al servidor
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * SettingScreen(
 *     onBack = { navController.popBackStack() },
 *     onSaveSettings = { db, ip -> /* guardar */ },
 *     onTestConnection = { ip -> /* probar */ }
 * )
 * ```
 */
@Composable
fun SettingScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onSaveSettings: (database: String, ip: String) -> Unit = { _, _ -> },
    onTestConnection: (ip: String) -> Unit = {}
) {
    val databaseState = remember { mutableStateOf(TextFieldValue("")) }
    val ipState = remember { mutableStateOf(TextFieldValue("")) }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        // Header con botón de volver
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Configuración",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterEnd)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Sección de Base de Datos
        SettingSection(
            title = "Base de datos",
            content = {
                OutlinedTextField(
                    value = databaseState.value,
                    onValueChange = { databaseState.value = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    placeholder = { Text("Nombre de la base de datos") },
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2ECC40),
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color(0xFFFAF8F3),
                        unfocusedContainerColor = Color(0xFFFAF8F3)
                    ),
                    textStyle = MaterialTheme.typography.bodyMedium
                )
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Sección de IP
        SettingSection(
            title = "IP",
            content = {
                OutlinedTextField(
                    value = ipState.value,
                    onValueChange = { ipState.value = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    placeholder = { Text("192.168.1.1") },
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2ECC40),
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color(0xFFFAF8F3),
                        unfocusedContainerColor = Color(0xFFFAF8F3)
                    ),
                    textStyle = MaterialTheme.typography.bodyMedium
                )
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botones de acción
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Botón Probar conexión (Verde - Estilo Canasta)
            ElegantButton(
                text = "Probar conexión",
                backgroundColor = Color(0xFF2ECC40),
                onClick = { onTestConnection(ipState.value.text) }
            )

            // Botón Guardar (Ámbar - Estilo Actualización)
            ElegantButton(
                text = "Guardar",
                backgroundColor = Color(0xFFc68a1a),
                onClick = { onSaveSettings(databaseState.value.text, ipState.value.text) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

/**
 * Componente reutilizable para secciones de configuración.
 *
 * Proporciona una estructura consistente para agrupar un título
 * con su contenido asociado.
 *
 * @param title Título de la sección
 * @param content Lambda composable con el contenido de la sección
 *
 * @example
 * ```kotlin
 * SettingSection(title = "Base de datos") {
 *     OutlinedTextField(...)
 * }
 * ```
 */
@Composable
private fun SettingSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF666666)
        )
        content()
    }
}

/**
 * Botón elegante reutilizable para acciones de configuración.
 *
 * Proporciona un botón estilizado con colores consistentes
 * y animaciones sutiles.
 *
 * @param text Texto mostrado en el botón
 * @param backgroundColor Color de fondo del botón
 * @param onClick Callback cuando el usuario toca el botón
 * @param modifier Modificador de Compose
 *
 * @example
 * ```kotlin
 * ElegantButton("Guardar", Color.Green, onClick = { /* guardar */ })
 * ```
 */
@Composable
private fun ElegantButton(
    text: String,
    backgroundColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 2.dp,
            pressedElevation = 4.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}

