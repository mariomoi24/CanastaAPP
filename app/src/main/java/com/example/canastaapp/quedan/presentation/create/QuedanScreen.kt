package com.example.canastaapp.quedan.presentation.create

import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanLineUiState
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun QuedanCreateScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onBack: (() -> Unit)? = null,
    onSaved: (() -> Unit)? = null,
    quedanId: Long? = null
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Colectar listas del ViewModel
    val producers by viewModel.listProducers.collectAsState()
    val deliveries by viewModel.listDeliveries.collectAsState()
    val communities by viewModel.listCommunities.collectAsState()
    val products by viewModel.listProducts.collectAsState()
    val units by viewModel.listUnits.collectAsState()
    val selectedLines by viewModel.selectedLines.collectAsState()
    val quedanList by viewModel.listQuedan.collectAsState()

    val quedanToEdit = remember(quedanId, quedanList) {
        quedanList.find { it.localId == quedanId }
    }

    val numeroState = remember(quedanToEdit) { mutableStateOf(quedanToEdit?.numero ?: "") }
    // Usar Date + SimpleDateFormat para compatibilidad con minSdk 24
    val fechaState = remember(quedanToEdit) {
        mutableStateOf(
            quedanToEdit?.fecha ?: SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
            ).format(Date())
        )
    }
    val selectedProducerId =
        remember(quedanToEdit) { mutableStateOf<Long?>(quedanToEdit?.contactoId) }
    val selectedDeliveryId =
        remember(quedanToEdit) { mutableStateOf<Long?>(quedanToEdit?.entregaId) }
    val selectedCommunityId =
        remember(quedanToEdit) { mutableStateOf<Long?>(quedanToEdit?.communityId) }
    val errorState = remember { mutableStateOf<String?>(null) }

    val isEditing = quedanToEdit != null

    LaunchedEffect(quedanId) {
        if (quedanId != null) {
            viewModel.loadLines(quedanId)
        } else {
            viewModel.clearSelection()
        }
    }

    var showProductDialog by remember { mutableStateOf(false) }

    if (showProductDialog) {
        ProductSelectionDialog(
            products = products,
            onDismiss = { showProductDialog = false },
            onProductSelected = { product ->
                viewModel.addLine(product)
                showProductDialog = false
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isEditing) "Editar Quedan" else "Crear Quedan",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            if (onSaved != null) {
                IconButton(
                    onClick = { onBack?.invoke() },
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
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Form Fields
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            StyledTextField(
                value = numeroState.value,
                onValueChange = { numeroState.value = it },
                label = "Número (temporal)",
                icon = Icons.Default.Numbers
            )

            DatePickerField(
                value = fechaState.value,
                onValueChange = { fechaState.value = it },
                label = "Fecha",
                icon = Icons.Default.CalendarToday
            )

            // Dropdown para Productores
            StyledDropdown(
                items = producers,
                selectedItem = producers.find { it.id == selectedProducerId.value },
                onItemSelected = { producer ->
                    selectedProducerId.value = producer.id
                },
                label = "Seleccionar Productor",
                icon = Icons.Default.Person,
                displayText = { it?.name ?: "Seleccione un productor" }
            )

            // Dropdown para Rutas
            StyledDropdown(
                items = deliveries,
                selectedItem = deliveries.find { it.id == selectedDeliveryId.value },
                onItemSelected = { delivery ->
                    selectedDeliveryId.value = delivery.id
                },
                label = "Seleccionar Entrega",
                icon = Icons.Default.LocalShipping,
                displayText = { it?.name ?: "Seleccione una entrega" }
            )

            // Dropdown para Comunidades
            StyledDropdown(
                items = communities,
                selectedItem = communities.find { it.id == selectedCommunityId.value },
                onItemSelected = { community ->
                    selectedCommunityId.value = community.id
                },
                label = "Seleccionar Comunidad",
                icon = Icons.Default.LocationOn,
                displayText = { it?.name ?: "Seleccione una comunidad" }
            )

            // Sección de Productos
            Text(
                text = "Productos",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.align(Alignment.Start)
            )

            Button(
                onClick = { showProductDialog = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE0E0E0)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Agregar Producto", color = Color.Black)
            }

            // Lista de productos seleccionados
            selectedLines.forEach { line ->
                ProductLineItem(
                    line = line,
                    units = units,
                    onQuantityChange = { qty -> viewModel.updateLineQuantity(line.product, qty) },
                    onRemove = { viewModel.removeLine(line.product) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        errorState.value?.let { err ->
            Text(
                text = err,
                color = Color.Red,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = {
                // Validaciones con cláusulas guard
                val numero = numeroState.value.trim()
                if (numero.isBlank()) {
                    errorState.value = "El número es requerido"
                    return@Button
                }

                val fecha = fechaState.value.trim()
                if (fecha.isBlank()) {
                    errorState.value = "La fecha es requerida"
                    return@Button
                }

                val contactoId = selectedProducerId.value
                if (contactoId == null) {
                    errorState.value = "Debe seleccionar un productor"
                    return@Button
                }

                val entregaId = selectedDeliveryId.value
                if (entregaId == null) {
                    errorState.value = "Debe seleccionar una ruta"
                    return@Button
                }

                val communityId = selectedCommunityId.value
                if (communityId == null) {
                    errorState.value = "Debe seleccionar una comunidad"
                    return@Button
                }

                // Crear entidad QuedanEntity. id será null hasta sincronizar con Odoo.
                val quedan = QuedanEntity(
                    localId = quedanToEdit?.localId ?: 0,
                    numero = numero,
                    fecha = fecha,
                    contactoId = contactoId,
                    entregaId = entregaId,
                    communityId = communityId
                )

                // Llamada al ViewModel para persistir localmente
                if (isEditing) {
                    viewModel.updateQuedan(
                        quedanEntity = quedan,
                        onSuccess = {
                            Toast.makeText(context, "Quedan actualizado", Toast.LENGTH_SHORT).show()
                            onSaved?.invoke()
                        },
                        onError = { error ->
                            errorState.value = error
                        }
                    )
                } else {
                    viewModel.insertQuedan(
                        quedanEntity = quedan,
                        onSuccess = {
                            Toast.makeText(
                                context,
                                "Quedan guardado localmente",
                                Toast.LENGTH_SHORT
                            ).show()
                            onSaved?.invoke()
                        },
                        onError = { error ->
                            errorState.value = error
                        }
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2ECC40)),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Save,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = if (isEditing) "Actualizar" else "Guardar",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun ProductLineItem(
    line: QuedanLineUiState,
    units: List<UnitOfMeasureEntity>,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {
    val unitName = units.find { it.id == line.uomId }?.name ?: ""

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = line.product.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.Red,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Cantidad
                OutlinedTextField(
                    value = if (line.quantity == 0) "" else line.quantity.toString(),
                    onValueChange = {
                        val qty = it.filter { char -> char.isDigit() }.toIntOrNull() ?: 0
                        onQuantityChange(qty)
                    },
                    label = { Text("Cant.", fontSize = 12.sp) },
                    modifier = Modifier.weight(0.8f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2ECC40),
                        unfocusedBorderColor = Color(0xFFE0E0E0),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                // Unidad de Medida (Bloqueada)
                OutlinedTextField(
                    value = unitName,
                    onValueChange = {},
                    readOnly = true,
                    enabled = false,
                    label = { Text("Unidad", fontSize = 12.sp) },
                    modifier = Modifier.weight(1.2f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Straighten,
                            contentDescription = null,
                            tint = Color(0xFF666666),
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledTextColor = Color.Black,
                        disabledBorderColor = Color(0xFFE0E0E0),
                        disabledContainerColor = Color(0xFFFAF8F3),
                        disabledLabelColor = Color(0xFF666666)
                    ),
                    singleLine = true
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductSelectionDialog(
    products: List<ProductEntity>,
    onDismiss: () -> Unit,
    onProductSelected: (ProductEntity) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredProducts = remember(products, searchQuery) {
        if (searchQuery.isBlank()) products
        else products.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(500.dp)
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Seleccionar Producto",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Buscar") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(filteredProducts) { product ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onProductSelected(product) }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = product.name,
                                fontSize = 16.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        androidx.compose.material3.HorizontalDivider(color = Color.LightGray)
                    }
                }

                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Cancelar", color = Color.Red)
                }
            }
        }
    }
}

@Composable
private fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF666666)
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
            cursorColor = Color(0xFF2ECC40)
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = ImeAction.Next
        ),
        singleLine = true
    )
}

/**
 * Dropdown genérico y reutilizable con estilo consistente y búsqueda integrada
 *
 * @param items Lista de elementos a mostrar
 * @param selectedItem Item actualmente seleccionado
 * @param onItemSelected Callback cuando se selecciona un item
 * @param label Etiqueta del campo
 * @param icon Ícono a mostrar
 * @param displayText Función para obtener el texto a mostrar de cada item
 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun <T> StyledDropdown(
    items: List<T>,
    selectedItem: T?,
    onItemSelected: (T) -> Unit,
    label: String,
    icon: ImageVector,
    displayText: (T?) -> String
) {
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    // Filtrar items basados en la búsqueda (independiente de la selección)
    val filteredItems = remember(searchQuery, items) {
        if (searchQuery.isBlank()) {
            items
        } else {
            items.filter { item ->
                displayText(item).contains(searchQuery, ignoreCase = true)
            }
        }
    }

    // Limpiar búsqueda al cerrar el dropdown
    LaunchedEffect(expanded) {
        if (!expanded) {
            searchQuery = ""
        }
    }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = displayText(selectedItem),
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            leadingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFF666666)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(
                    androidx.compose.material3.ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                    enabled = true
                ),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2ECC40),
                unfocusedBorderColor = Color(0xFFE0E0E0),
                focusedContainerColor = Color(0xFFFAF8F3),
                unfocusedContainerColor = Color(0xFFFAF8F3),
                focusedLabelColor = Color(0xFF2ECC40),
                cursorColor = Color(0xFF2ECC40)
            ),
            singleLine = true
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                searchQuery = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            // Campo de búsqueda dentro del menú
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Buscar...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = Color(0xFF666666)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Limpiar",
                                tint = Color(0xFF666666)
                            )
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF2ECC40),
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                ),
                singleLine = true
            )

            // Mostrar items filtrados
            if (filteredItems.isEmpty()) {
                DropdownMenuItem(
                    text = {
                        Text(
                            "No se encontraron resultados",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                filteredItems.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(displayText(item)) },
                        onClick = {
                            onItemSelected(item)
                            expanded = false
                            searchQuery = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

/**
 * Campo de selección de fecha con calendario (DatePicker)
 *
 * @param value Fecha actual en formato YYYY-MM-DD
 * @param onValueChange Callback cuando cambia la fecha
 * @param label Etiqueta del campo
 * @param icon Ícono a mostrar
 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector
) {
    var showDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF666666)
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDialog = true },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF2ECC40),
            unfocusedBorderColor = Color(0xFFE0E0E0),
            focusedContainerColor = Color(0xFFFAF8F3),
            unfocusedContainerColor = Color(0xFFFAF8F3),
            focusedLabelColor = Color(0xFF2ECC40),
            cursorColor = Color(0xFF2ECC40),
            disabledTextColor = Color.Black,
            disabledBorderColor = Color(0xFFE0E0E0),
            disabledContainerColor = Color(0xFFFAF8F3),
            disabledLabelColor = Color(0xFF666666)
        ),
        singleLine = true,
        enabled = false
    )

    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                            onValueChange(dateFormat.format(Date(millis)))
                        }
                        showDialog = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

