package com.example.canastaapp

/**
 * Archivo que define la actividad principal de la aplicación CanastaApp.
 *
 * Contiene la configuración inicial de la UI usando Jetpack Compose.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

import android.os.Bundle  /* 📚 Contenedor de datos para el estado de la actividad */
import androidx.activity.ComponentActivity  /* 📚 Clase base para actividades con Compose */
import androidx.activity.compose.setContent  /* 📚 Establece el contenido composable */
import androidx.activity.enableEdgeToEdge  /* 📚 Habilita la visualización borde a borde */
import com.example.canastaapp.core.domain.navigation.NavHost
import com.example.canastaapp.core.presentation.ui.theme.CanastaAppTheme

/**
 * Actividad principal de la aplicación CanastaApp.
 *
 * Esta actividad configura la UI usando Jetpack Compose, habilita el modo
 * edge-to-edge y establece el NavHost como el contenido principal.
 */
class MainActivity : ComponentActivity() {
    /**
     * Inicializa la actividad y configura la UI.
     *
     * Habilita el modo edge-to-edge para una experiencia inmersiva,
     * aplica el tema de la aplicación y establece el NavHost como contenido.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CanastaAppTheme {
                NavHost(
                    finish = {
                        finish()
                    }
                )
            }
        }
    }
}