package com.example.canastaapp.catalog.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.canastaapp.community.domain.CommunityDataSource
import com.example.canastaapp.delivery.domain.DeliveryDataSource
import com.example.canastaapp.product.domain.ProductDataSource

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
class CatalogosViewModel(
    private val productSource : ProductDataSource,
    private val productRepository : ProductRepository,
) : ViewModel() {

    fun onUpdateCatalogs() {
        // 🎯 Acción pendiente: implementar sincronización de catálogos
        Log.d("CatalogosViewModel", "TODO: actualizar catálogos")
    }
}
