package com.example.canastaapp.catalog.presentation

import android.util.Log
import androidx.lifecycle.ViewModel

/**
 * ViewModel para la pantalla de catálogos.
 *
 * Contiene handlers para cada botón que actualmente registran una acción TODO.
 * Se deja preparado para inyectar dependencias vía Hilt cuando sea necesario.
 *
 * @created 2025-10-27
 * @modified 2025-10-27
 *
 * @example
 * ```kotlin
 * val vm: CatalogosViewModel = hiltViewModel()
 * vm.onProductosClick()
 * ```
 */
class CatalogosViewModel : ViewModel() {

    fun onUpdateCatalogs() {
        // 🎯 Acción pendiente: implementar sincronización de catálogos
        Log.d("CatalogosViewModel", "TODO: actualizar catálogos")
    }

    fun onProductosClick() {
        Log.d("CatalogosViewModel", "TODO: navegar a Productos")
    }

    fun onProductoresClick() {
        Log.d("CatalogosViewModel", "TODO: navegar a Productores")
    }

    fun onComunidadesClick() {
        Log.d("CatalogosViewModel", "TODO: navegar a Comunidades")
    }

    fun onEntregasClick() {
        Log.d("CatalogosViewModel", "TODO: navegar a Entregas")
    }

    fun onUnidadesClick() {
        Log.d("CatalogosViewModel", "TODO: navegar a Unidades de medida")
    }
}
