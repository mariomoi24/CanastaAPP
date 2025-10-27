package com.example.canastaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.canastaapp.core.domain.navigation.NavHost
import com.example.canastaapp.core.presentation.ui.theme.CanastaAppTheme

/**
 * Archivo que define la actividad principal de la aplicación CanastaApp.
 *
 * Contiene la configuración inicial de la UI usando Jetpack Compose.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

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