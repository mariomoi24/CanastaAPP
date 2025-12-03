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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel

@Composable
fun SettingScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onSaveSettings: (database: String, ip: String, port: String) -> Unit = { _, _, _ -> },
    viewModel: SettingsViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    val databaseState = remember { mutableStateOf(TextFieldValue("")) }
    val ipState = remember { mutableStateOf(TextFieldValue("")) }
    val portState = remember { mutableStateOf(TextFieldValue("")) }
    val scrollState = rememberScrollState()

    LaunchedEffect(uiState) {
        if (uiState.ip.isNotEmpty() && ipState.value.text.isEmpty()) {
             ipState.value = TextFieldValue(uiState.ip)
        }
        if (uiState.port.isNotEmpty() && portState.value.text.isEmpty()) {
             portState.value = TextFieldValue(uiState.port)
        }
        if (uiState.databaseName.isNotEmpty()) {
             databaseState.value = TextFieldValue(uiState.databaseName)
        }
    }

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

        // Form Fields
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            StyledSettingTextField(
                value = databaseState.value,
                onValueChange = { }, // Read-only
                label = "Base de datos",
                placeholder = "Se obtendrá al probar conexión",
                icon = Icons.Default.Storage,
                enabled = false // Disable manual input
            )

            StyledSettingTextField(
                value = ipState.value,
                onValueChange = { ipState.value = it },
                label = "IP",
                placeholder = "192.168.1.1",
                icon = Icons.Default.Dns,
                keyboardType = KeyboardType.Uri
            )

            StyledSettingTextField(
                value = portState.value,
                onValueChange = { portState.value = it },
                label = "Puerto",
                placeholder = "8080",
                icon = Icons.Default.Router,
                keyboardType = KeyboardType.Number
            )
        }
        
        // Error Message
        if (uiState.errorMessage != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = uiState.errorMessage ?: "",
                color = Color.Red,
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (uiState.isLoading) {
                CircularProgressIndicator(color = Color(0xFF2ECC40))
            } else {
                ElegantButton(
                    text = "Probar conexión",
                    icon = Icons.Default.Refresh,
                    backgroundColor = Color(0xFF2ECC40),
                    onClick = { 
                        viewModel.testConnection(ipState.value.text, portState.value.text)
                    }
                )
            }

            ElegantButton(
                text = "Guardar",
                icon = Icons.Default.Check,
                backgroundColor = Color(0xFFc68a1a),
                onClick = { 
                    if (databaseState.value.text.isNotEmpty()) {
                        viewModel.saveSettings(databaseState.value.text, ipState.value.text, portState.value.text) {
                            onSaveSettings(databaseState.value.text, ipState.value.text, portState.value.text)
                        }
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun StyledSettingTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    label: String,
    placeholder: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    enabled: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder, color = Color.Gray) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (enabled) Color(0xFF666666) else Color.LightGray
            )
        },
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF2ECC40),
            unfocusedBorderColor = Color(0xFFE0E0E0),
            focusedContainerColor = Color(0xFFFAF8F3),
            unfocusedContainerColor = Color(0xFFFAF8F3),
            focusedLabelColor = Color(0xFF2ECC40),
            cursorColor = Color(0xFF2ECC40),
            disabledContainerColor = Color(0xFFF0F0F0),
            disabledBorderColor = Color(0xFFE0E0E0),
            disabledLabelColor = Color.Gray,
            disabledTextColor = Color.Gray
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium,
        enabled = enabled
    )
}

@Composable
private fun ElegantButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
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
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
        }
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}
