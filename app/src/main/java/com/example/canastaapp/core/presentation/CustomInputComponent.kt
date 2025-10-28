package com.example.canastaapp.core.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

/**
 * Componente de entrada Outlined reutilizable
 *
 * Contiene un OutlinedTextField configurable para uso como campo de usuario
 * o campo de contraseña. Incluye toggle de visibilidad para contraseñas,
 * validación sencilla de longitud mínima y manejo de iconos líderes/opcionales.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

/**
 * Entrada outlined reutilizable que funciona tanto para usuario como para contraseña.
 *
 * Proporciona una alternativa consistente para formularios donde se requieren
 * campos de texto y contraseña. Aplica cláusulas guard (guard clauses) y evita
 * anidamientos profundos.
 *
 * @param value Texto actual del campo
 * @param onValueChange Callback cuando cambia el texto
 * @param modifier Modifier para personalizar el layout
 * @param label Etiqueta a mostrar en el TextField
 * @param isPassword Indica si el campo es de tipo contraseña
 * @param leadingIcon Composable alternativo para icono al inicio (opcional)
 * @param minLength Longitud mínima permitida (0 = sin validación)
 * @param errorMessage Mensaje de error personalizado (sobrescribe validación)
 * @param singleLine Indica si el campo es de una sola línea
 *
 * @example
 * ```kotlin
 * var username by remember { mutableStateOf("") }
 * CustomOutlinedInput(
 *   value = username,
 *   onValueChange = { username = it },
 *   label = "Usuario",
 *   isPassword = false,
 *   minLength = 3
 * )
 *
 * var password by remember { mutableStateOf("") }
 * CustomOutlinedInput(
 *   value = password,
 *   onValueChange = { password = it },
 *   label = "Contraseña",
 *   isPassword = true,
 *   minLength = 6
 * )
 * ```
 */
@Composable
fun CustomOutlinedInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    isPassword: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    minLength: Int = 0,
    errorMessage: String? = null,
    singleLine: Boolean = true
) {
    require(minLength >= 0) { "minLength cannot be negative" }

    val passwordVisibleState = remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 16.dp)) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            label = { if (label.isNotBlank()) Text(label) },
            leadingIcon = leadingIcon,
            singleLine = singleLine,
            visualTransformation = determineVisualTransformation(isPassword, passwordVisibleState),
            keyboardOptions = determineKeyboardOptions(isPassword),
            trailingIcon = buildTrailingIcon(isPassword, passwordVisibleState)
        )

        val validationError = errorMessage ?: buildValidationError(value, minLength)
        if (validationError != null) {
            Text(
                text = validationError,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@Composable
private fun buildTrailingIcon(isPassword: Boolean, passwordVisibleState: MutableState<Boolean>): @Composable (() -> Unit)? {
    if (!isPassword) return null

    return {
        val visible = passwordVisibleState.value
        IconButton(onClick = { passwordVisibleState.value = !visible }) {
            Icon(
                imageVector = if (visible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                contentDescription = if (visible) "Ocultar contraseña" else "Mostrar contraseña"
            )
        }
    }
}

private fun determineVisualTransformation(isPassword: Boolean, passwordVisibleState: MutableState<Boolean>): VisualTransformation {
    return if (isPassword && !passwordVisibleState.value) PasswordVisualTransformation() else VisualTransformation.None
}

private fun determineKeyboardOptions(isPassword: Boolean): KeyboardOptions {
    return if (isPassword) KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done)
    else KeyboardOptions.Default
}

private fun buildValidationError(value: String, minLength: Int): String? {
    if (minLength <= 0) return null
    if (value.length < minLength) return "Se requieren al menos $minLength caracteres"
    return null
}
