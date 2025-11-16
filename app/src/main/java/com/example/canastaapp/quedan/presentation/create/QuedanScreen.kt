package com.example.canastaapp.quedan.presentation.create

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.presentation.QuedanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Pantalla para crear un nuevo registro de "quedan".
 *
 * Presenta un formulario simple con validaciones mínimas y crea una instancia
 * de [QuedanEntity] que se envía al ViewModel mediante `insertQuedan`.
 *
 * Se espera que la sincronización con Odoo la gestione la capa de datos/Repositorio
 * después de la inserción local.
 *
 * @created 2025-11-05
 * @modified 2025-11-05
 *
 * @param viewModel ViewModel responsable de la persistencia local (inserción)
 * @param onSaved Callback opcional llamado cuando la entidad se guarda correctamente
 *
 * @example
 * ```kotlin
 * // Uso desde una Activity/Composable que provea el ViewModel
 * QuedanCreateScreen(viewModel = quedanViewModel) { finish() }
 * ```
 */
@Composable
fun QuedanCreateScreen(
    modifier: Modifier = Modifier,
    viewModel: QuedanViewModel,
    onSaved: (() -> Unit)? = null
) {
    val context = LocalContext.current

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
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Crear Quedan")

        OutlinedTextField(
            value = numeroState.value,
            onValueChange = { numeroState.value = it },
            label = { Text(text = "Número (temporal)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = fechaState.value,
            onValueChange = { fechaState.value = it },
            label = { Text(text = "Fecha (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = contactoState.value,
            onValueChange = { contactoState.value = it.filter { ch -> ch.isDigit() } },
            label = { Text(text = "Contacto ID (Productor)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = entregaState.value,
            onValueChange = { entregaState.value = it.filter { ch -> ch.isDigit() } },
            label = { Text(text = "Entrega ID (Ruta)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = totalState.value,
            onValueChange = { totalState.value = it.filter { ch -> ch.isDigit() || ch == '.' } },
            label = { Text(text = "Total (decimal)") },
            modifier = Modifier.fillMaxWidth()
        )

        errorState.value?.let { err ->
            Text(text = err, modifier = Modifier.fillMaxWidth())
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
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Guardar")
        }
    }
}
