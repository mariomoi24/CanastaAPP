package com.example.canastaapp.auth.presentation

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.canastaapp.R
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.core.presentation.CustomOutlinedInput

/**
 * Pantalla de autenticación que expone campos y flujo de validación reactiva.
 * @created 2025-11-22
 * @modified 2025-11-22
 * @param modifier Modificador para ajustar el layout
 * @param authViewModel ViewModel encargado de orquestar la lógica
 * @param onAuthSuccess Callback al confirmar credenciales válidas
 * @return Unit
 * @throws IllegalStateException si la pantalla se instancia sin ViewModel
 */
@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel,
    onAuthSuccess: () -> Unit,
) {
    val context = LocalContext.current
    val state by authViewModel.state.collectAsState()
    val usernameMinLength = if (state.usernameTouched) 3 else 0
    val passwordMinLength = if (state.passwordTouched) 8 else 0
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                modifier = Modifier.size(250.dp).align(Alignment.CenterHorizontally),
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo"
            )
            CustomOutlinedInput(
                value = state.username,
                onValueChange = { currentChange ->
                    authViewModel.setUserName(currentChange)
                },
                label = "Username",
                isPassword = false,
                minLength = usernameMinLength
            )
            CustomOutlinedInput(
                value = state.password,
                onValueChange = { currentChange ->
                    authViewModel.setPassword(currentChange)
                },
                label = "Password",
                isPassword = true,
                minLength = passwordMinLength
            )
            Button(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = {
                    val entity = AuthEntity(
                        username = state.username,
                        token = state.password
                    )
                    authViewModel.doLogin(
                        entity,
                        onSuccess = onAuthSuccess,
                        onError = {
                            Toast.makeText(
                                context,
                                it,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            ) {
                Text(text = "Ingresar")
            }

            state.error?.let { err ->
                Text(text = err, color = Color.Red)
            }
        }
    }
}