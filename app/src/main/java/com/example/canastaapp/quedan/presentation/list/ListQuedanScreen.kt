package com.example.canastaapp.quedan.presentation.list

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.example.canastaapp.core.presentation.CatalogosBaseLayout
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import java.util.Locale

@Composable
fun ListQuedanScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onItemClick: (QuedanEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {},
    goToCreateQuedan : () -> Unit = {},
    onEditQuedan: (Long) -> Unit = {}
) {
    val quedanList by viewModel.listQuedan.collectAsState()
    var showDeleteDialog by remember { mutableStateOf<QuedanEntity?>(null) }

    if (showDeleteDialog != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Eliminar Quedan") },
            text = { Text("¿Estás seguro de que deseas eliminar este Quedan?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog?.let { viewModel.deleteQuedan(it) }
                        showDeleteDialog = null
                    }
                ) {
                    Text("Eliminar", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Cancelar")
                }
            }
        )
    }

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
            verticalArrangement = if (quedanList.isEmpty()) Arrangement.Center else Arrangement.Top
        ) {
            if (quedanList.isEmpty()) {
                // Estado vacío con estilo mejorado
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.List,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        tint = Color(0xFFBBBBBB)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No hay quedanes registrados",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF666666)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Por favor crea un quedan para comenzar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF999999)
                    )
                    Spacer(modifier = Modifier.height(32.dp))

                    // Botón estilo Panel de Gestión
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { goToCreateQuedan() },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(
                                        color = Color(0xFF76FF03),
                                        shape = RoundedCornerShape(12.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                            Spacer(modifier = Modifier.padding(horizontal = 12.dp))
                            Text(
                                text = "Crear quedan",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Normal,
                                fontSize = 20.sp
                            )
                        }
                    }
                }
            } else {
                // Lista con estilo mejorado
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Quedanes Creados",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        val context = LocalContext.current
                        var isSyncing by remember { mutableStateOf(false) }

                        IconButton(
                            onClick = {
                                isSyncing = true
                                viewModel.syncQuedans(
                                    onSuccess = {
                                        isSyncing = false
                                        Toast.makeText(context, "Sincronización exitosa", Toast.LENGTH_SHORT).show()
                                    },
                                    onError = { error ->
                                        isSyncing = false
                                        Toast.makeText(context, "Error: $error", Toast.LENGTH_LONG).show()
                                    }
                                )
                            },
                            enabled = !isSyncing
                        ) {
                            if (isSyncing) {
                                androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(24.dp))
                            } else {
                                Icon(
                                    imageVector = Icons.Default.CloudUpload,
                                    contentDescription = "Sincronizar",
                                    tint = Color(0xFF2196F3)
                                )
                            }
                        }
                    }

                    // Filtros
                    var currentFilter by remember { mutableStateOf(QuedanFilter.ALL) }
                    
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = currentFilter == QuedanFilter.ALL,
                            onClick = { currentFilter = QuedanFilter.ALL },
                            label = { Text("Todos") }
                        )
                        FilterChip(
                            selected = currentFilter == QuedanFilter.SYNCED,
                            onClick = { currentFilter = QuedanFilter.SYNCED },
                            label = { Text("Enviados") }
                        )
                        FilterChip(
                            selected = currentFilter == QuedanFilter.NOT_SYNCED,
                            onClick = { currentFilter = QuedanFilter.NOT_SYNCED },
                            label = { Text("Pendientes") }
                        )
                    }

                    val filteredList = remember(quedanList, currentFilter) {
                        when (currentFilter) {
                            QuedanFilter.ALL -> quedanList
                            QuedanFilter.SYNCED -> quedanList.filter { it.isSynced }
                            QuedanFilter.NOT_SYNCED -> quedanList.filter { !it.isSynced }
                        }
                    }

                    if (filteredList.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No hay resultados para este filtro",
                                color = Color.Gray
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(filteredList, key = { it.localId }) { quedan ->
                                QuedanCard(
                                    quedan = quedan,
                                    viewModel = viewModel,
                                    onClick = { onItemClick(quedan) },
                                    onDelete = { showDeleteDialog = quedan },
                                    onEdit = { onEditQuedan(quedan.localId) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

}

@Composable
private fun QuedanCard(
    quedan: QuedanEntity,
    viewModel: QuedanViewModel,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    val producerName = viewModel.getProducerName(quedan.contactoId)
    val deliveryName = viewModel.getDeliveryName(quedan.entregaId)
    val communityName = viewModel.getCommunityName(quedan.communityId)
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                if (quedan.isSynced) {
                    Toast.makeText(context, "No se puede editar un quedan enviado", Toast.LENGTH_SHORT).show()
                } else {
                    onEdit()
                }
            },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header con número y total
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Quedan #${quedan.numero}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = Color(0xFF2ECC40)
                    )

                    // Indicador de sincronización
                    Icon(
                        imageVector = if (quedan.isSynced) Icons.Default.CheckCircle else Icons.Default.CloudOff,
                        contentDescription = if (quedan.isSynced) "Sincronizado" else "No sincronizado",
                        tint = if (quedan.isSynced) Color(0xFF4CAF50) else Color(0xFFFF9800),
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.Red
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Información detallada con íconos
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                InfoRow(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.CalendarToday,
                    label = "Fecha",
                    value = quedan.fecha,
                    iconTint = Color(0xFF2196F3)
                )
                InfoRow(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Person,
                    label = "Productor",
                    value = producerName,
                    iconTint = Color(0xFF9C27B0)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                InfoRow(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.LocalShipping,
                    label = "Ruta",
                    value = deliveryName,
                    iconTint = Color(0xFFFF9800)
                )
                InfoRow(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.LocationOn,
                    label = "Comunidad",
                    value = communityName,
                    iconTint = Color(0xFF00BCD4)
                )
            }
        }
    }
}

/**
 * Fila de información con ícono y texto
 */
@Composable
private fun InfoRow(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    iconTint: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(
                    color = iconTint.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.padding(horizontal = 4.dp))

        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF999999),
                fontSize = 11.sp
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF333333),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }
    }
}

enum class QuedanFilter {
    ALL, SYNCED, NOT_SYNCED
}
