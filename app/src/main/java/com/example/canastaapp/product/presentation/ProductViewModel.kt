package com.example.canastaapp.product.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.domain.ProductRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn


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

