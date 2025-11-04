package com.example.canastaapp.auth.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.core.presentation.CustomOutlinedInput
import com.example.canastaapp.core.domain.ResultDatabase

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel,
    onAuthSuccess: () -> Unit,
) {
    val state by authViewModel.state.collectAsState()
    Box(
        modifier = modifier.fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center)
        ) {
            CustomOutlinedInput(
                value = state.username,
                onValueChange = { currentChange ->
                    authViewModel.setUserName(currentChange)
                },
                label = "Username",
                isPassword = false,
                minLength = 3
            )
            CustomOutlinedInput(
                value = state.password,
                onValueChange = { currentChange ->
                    authViewModel.setPassword(currentChange)
                },
                label = "Password",
                isPassword = true,
                minLength = 8
            )
            Button(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = {
                    // Crear entidad con los datos actuales y solicitar insert
                    val entity = AuthEntity(
                        username = state.username,
                        token = state.password
                    )
                    authViewModel.insertAuth(entity) { result ->
                        when (result) {
                            is ResultDatabase.Success -> onAuthSuccess()
                            is ResultDatabase.Error -> {}
                        }
                    }
                }
            ){
                Text(text = "Ingresar")
            }

            state.error?.let { err ->
                Text(text = err, color = Color.Red)
            }
        }
    }
}