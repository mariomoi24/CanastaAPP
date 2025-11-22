package com.example.canastaapp.product.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.domain.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de productos en la UI.
 *
 * Maneja la lógica de presentación y el estado de la pantalla de productos
 * de manera reactiva y resistente a cambios de configuración.
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val viewModel = ProductViewModel()
 * val products by viewModel.listProducts.collectAsState()
 * ```
 */
class ProductViewModel(
    private val productRepository: ProductRepository
) : ViewModel() {
    private val _listProducts: StateFlow<List<ProductEntity>> = productRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    val listProducts: StateFlow<List<ProductEntity>> = _listProducts
}

