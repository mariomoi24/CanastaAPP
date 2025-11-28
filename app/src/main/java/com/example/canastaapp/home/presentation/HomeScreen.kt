package com.example.canastaapp.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.auth.presentation.AuthViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    items: List<HomeActionItem>,
    authViewModel: AuthViewModel,
    authData: AuthEntity?
) {
    val scrollState = rememberScrollState()
    var showLogoutDialog by remember { mutableStateOf(false) }
    
    // Extract logout action from items (assuming it's the altAction of "Autenticarse")
    val logoutAction = items.find { it.label == "Autenticarse" }?.altAction
    // Extract settings action
    val settingsAction = items.find { it.label == "Configuración" }?.action

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(text = "Cerrar sesión") },
            text = { Text(text = "¿Estás seguro de que deseas cerrar sesión?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        logoutAction?.invoke()
                    }
                ) {
                    Text("Sí, salir", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancelar")
                }
            },
            containerColor = Color.White,
            titleContentColor = Color.Black,
            textContentColor = Color.Gray
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA)) // Light background for contrast
            .verticalScroll(scrollState)
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile / Welcome Header
        ProfileHeader(
            authData = authData,
            onLoginClick = {
                items.find { it.label == "Autenticarse" }?.action?.invoke()
            },
            onLogoutClick = {
                showLogoutDialog = true
            },
            onSettingsClick = {
                settingsAction?.invoke()
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Grid/List of Actions
        Text(
            text = "Panel de Gestión",
            style = MaterialTheme.typography.titleMedium,
            color = Color.Gray,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        items.filter { it.label != "Autenticarse" && it.label != "Configuración" }.forEach { item ->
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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                height = 84.dp
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ProfileHeader(
    authData: AuthEntity?,
    onLoginClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar Circle
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFFE8F5E9)) // Light Green background
                .clickable { if (authData == null) onLoginClick() },
            contentAlignment = Alignment.Center
        ) {
            if (authData != null && authData.username.isNotEmpty()) {
                Text(
                    text = authData.username.take(1).uppercase(),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2ECC40) // Brand Green
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Guest",
                    tint = Color(0xFF2ECC40),
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Bienvenido,",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
            Text(
                text = authData?.username ?: "Invitado",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                fontSize = 14.sp
            )
            if (authData == null) {
                Text(
                    text = "Inicia sesión para continuar",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF2ECC40), // Green to indicate action
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clickable { onLoginClick() }
                        .padding(top = 4.dp)
                )
            }
        }

        if (authData != null) {
            IconButton(onClick = onLogoutClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = "Cerrar sesión",
                    tint = Color(0xFFD32F2F) // Red for logout
                )
            }
        } else {
            IconButton(onClick = onSettingsClick) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Configuración",
                    tint = Color(0xFF666666) // Gray for settings
                )
            }
        }
    }
}