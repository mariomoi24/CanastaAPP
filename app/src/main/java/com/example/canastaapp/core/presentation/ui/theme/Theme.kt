package com.example.canastaapp.core.presentation.ui.theme

/**
 * Tema principal de la aplicación CanastaApp
 *
 * Gestiona el esquema de colores (light/dark) y aplica los colores al
 * sistema (barra de estado) para asegurar contraste correcto entre
 * fondo y los iconos de la barra de notificaciones.
 *
 * Puedes forzar el modo oscuro/claro pasando `darkTheme = true/false`
 * al wrapper `CanastaAppTheme` en `setContent {}`. Además puedes pasar
 * un color personalizado para la barra de estado y forzar si los iconos
 * deben ser oscuros u claros.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 */

import android.app.Activity
import android.os.Build
import android.view.WindowInsets
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat


private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@Composable
fun CanastaAppTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    SideEffect {
        val color = Color.White.toArgb()
        val window = (view.context as? Activity)?.window
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) { // Android 15+
            window?.decorView?.setOnApplyWindowInsetsListener { view, insets ->
                val statusBarInsets = insets.getInsets(WindowInsets.Type.statusBars())
                view.setBackgroundColor(color)
                view.setPadding(0, statusBarInsets.top, 0, 0)
                insets
            }
        } else {
            window?.statusBarColor = color
        }
        window?.let { w ->
            WindowCompat.getInsetsController(w, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}