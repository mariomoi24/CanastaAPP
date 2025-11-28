package com.example.canastaapp.quedan.presentation.create

import android.widget.Toast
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
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun QuedanCreateScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onSaved: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val numeroState = remember { mutableStateOf("") }
    // Usar Date + SimpleDateFormat para compatibilidad con minSdk 24
    val fechaState = remember {
        mutableStateOf(
            SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
            ).format(Date())
        )
    }
    val contactoState = remember { mutableStateOf("") }
    val entregaState = remember { mutableStateOf("") }
    val totalState = remember { mutableStateOf("") }
    val errorState = remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        // Inicializar fecha automáticamente (ya hecho en estado)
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
                text = "Crear Quedan",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            if (onSaved != null) {
                IconButton(
                    onClick = { onSaved() }, // Assuming onSaved acts as back/cancel if no save happened, or we can add a specific onBack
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

            StyledTextField(
                value = fechaState.value,
                onValueChange = { fechaState.value = it },
                label = "Fecha (YYYY-MM-DD)",
                icon = Icons.Default.CalendarToday
            )

            StyledTextField(
                value = contactoState.value,
                onValueChange = { contactoState.value = it.filter { ch -> ch.isDigit() } },
                label = "Contacto ID (Productor)",
                icon = Icons.Default.Person,
                keyboardType = KeyboardType.Number
            )

            StyledTextField(
                value = entregaState.value,
                onValueChange = { entregaState.value = it.filter { ch -> ch.isDigit() } },
                label = "Entrega ID (Ruta)",
                icon = Icons.Default.LocalShipping,
                keyboardType = KeyboardType.Number
            )

            StyledTextField(
                value = totalState.value,
                onValueChange = { totalState.value = it.filter { ch -> ch.isDigit() || ch == '.' } },
                label = "Total (decimal)",
                icon = Icons.Default.AttachMoney,
                keyboardType = KeyboardType.Decimal
            )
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

                val contactoId = contactoState.value.toLongOrNull()
                if (contactoId == null) {
                    errorState.value = "Contacto ID inválido"
                    return@Button
                }

                val entregaId = entregaState.value.toLongOrNull()
                if (entregaId == null) {
                    errorState.value = "Entrega ID inválido"
                    return@Button
                }

                val total = totalState.value.toDoubleOrNull() ?: 0.0

                // Crear entidad QuedanEntity. id será null hasta sincronizar con Odoo.
                val quedan = QuedanEntity(
                    numero = numero,
                    fecha = fecha,
                    contactoId = contactoId,
                    entregaId = entregaId,
                    total = total
                )

                // Llamada al ViewModel para persistir localmente
                viewModel.insertQuedan(quedan)

                Toast.makeText(context, "Quedan guardado localmente", Toast.LENGTH_SHORT).show()
                onSaved?.invoke()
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
                text = "Guardar",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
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
