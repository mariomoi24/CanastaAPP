package com.example.canastaapp.product.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.product.data.database.ProductEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
class ProductViewModel : ViewModel() {

    private val _listProducts = MutableStateFlow<List<ProductEntity>>(emptyList())

    /**
     * Estado reactivo con la lista de productos.
     *
     * @return StateFlow que emite la lista de productos actualizada
     */
    val listProducts: StateFlow<List<ProductEntity>> = _listProducts.asStateFlow()

    init {
        loadProducts()
    }

    /**
     * Carga la lista de productos desde el repositorio.
     *
     * Ejecuta en el contexto de viewModelScope para mantener la corrutina
     * ligada al ciclo de vida del ViewModel.
     */
    private fun loadProducts() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch products from repository - placeholder for actual API/DB call */
                val products = listOf(
                    ProductEntity(id = 1L, name = "Tomate", standardPrice = 2.50, uomId = 2L),
                    ProductEntity(id = 2L, name = "Lechuga", standardPrice = 1.80, uomId = 1L),
                    ProductEntity(id = 3L, name = "Zanahoria", standardPrice = 1.20, uomId = 2L),
                    ProductEntity(id = 4L, name = "Papa", standardPrice = 0.80, uomId = 2L),
                    ProductEntity(id = 5L, name = "Cebolla", standardPrice = 1.50, uomId = 2L)
                )
                _listProducts.value = products
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listProducts.value = emptyList()
            }
        }
    }
}

