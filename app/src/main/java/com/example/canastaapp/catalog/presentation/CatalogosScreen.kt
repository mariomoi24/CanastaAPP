package com.example.canastaapp.catalog.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.canastaapp.core.domain.navigation.AppRoutes
import com.example.canastaapp.core.presentation.CatalogosBaseLayout

@Composable
fun CatalogosScreen(
    modifier: Modifier,
    token: String?,
    viewModel: CatalogosViewModel,
    navController: NavController,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Título
            Text(
                text = "Catálogos",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Botón de actualización destacado
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (token != null) {
                                    viewModel.onUpdateCatalogs(
                                        token = token,
                                        onSuccess = { text ->
                                            Toast
                                                .makeText(context, text, Toast.LENGTH_SHORT)
                                                .show()
                                        },
                                        onError = {
                                            Toast
                                                .makeText(context, it, Toast.LENGTH_SHORT)
                                                .show()
                                        }
                                    )
                                } else {
                                    Toast
                                        .makeText(
                                            context,
                                            "No estás autenticado",
                                            Toast.LENGTH_SHORT
                                        )
                                        .show()
                                }
                            },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(
                                        color = Color(0xFFc68a1a).copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(14.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = Color(0xFFc68a1a),
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Actualizar catálogos",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = Color(0xFF333333)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Sincronizar datos del servidor",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF999999),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                // Separador visual
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Cards de navegación
                item {
                    CatalogCard(
                        title = "Productos",
                        description = "Gestionar productos",
                        icon = Icons.Default.ShoppingCart,
                        color = Color(0xFF4CAF50),
                        onClick = { navController.navigate(AppRoutes.PRODUCT) }
                    )
                }

                item {
                    CatalogCard(
                        title = "Productores",
                        description = "Administrar productores",
                        icon = Icons.Default.Person,
                        color = Color(0xFF9C27B0),
                        onClick = { navController.navigate(AppRoutes.PRODUCTORS) }
                    )
                }

                item {
                    CatalogCard(
                        title = "Comunidades",
                        description = "Ver comunidades",
                        icon = Icons.Default.Group,
                        color = Color(0xFFFF5722),
                        onClick = { navController.navigate(AppRoutes.COMUNITY) }
                    )
                }

                item {
                    CatalogCard(
                        title = "Entregas",
                        description = "Rutas de entrega",
                        icon = Icons.Default.LocalShipping,
                        color = Color(0xFFFF9800),
                        onClick = { navController.navigate(AppRoutes.DELIVERY) }
                    )
                }

                item {
                    CatalogCard(
                        title = "Unidades de medida",
                        description = "Gestionar unidades",
                        icon = Icons.Default.Scale,
                        color = Color(0xFF2196F3),
                        onClick = { navController.navigate(AppRoutes.UNIT_OF_MEASURE) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CatalogCard(
    title: String,
    description: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Ícono con fondo de color
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        color = color.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Información
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF999999),
                    fontSize = 14.sp
                )
            }
        }
    }
}
