package com.example.canastaapp.catalog.presentation

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.presentation.toString
import com.example.canastaapp.product.domain.ProductDataSource
import com.example.canastaapp.product.domain.ProductRepository
import kotlinx.coroutines.launch
import org.koin.dsl.koinApplication

/**
 * ViewModel para la pantalla de catálogos.
 *
 * Contiene handlers para cada botón que actualmente registran una acción TODO.
 * Se deja preparado para inyectar dependencias vía Hilt cuando sea necesario.
 *
 * @created 2025-10-27
 * @modified 2025-11-22
 *
 * @example
 * ```kotlin
 * val vm: CatalogosViewModel = hiltViewModel()
 * vm.onProductosClick()
 * ```
 */
class CatalogosViewModel(
    private val context: Context = koinApplication().koin.get(),
    private val productSource : ProductDataSource,
    private val productRepository : ProductRepository,
) : ViewModel() {

    fun onUpdateCatalogs(
        token : String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            productSource
                .getAll(token)
                .onSuccess { result ->
                    val productList = result.content
                    productRepository.clearAndInsert(productList)
                    onSuccess()
                }.onError {
                    onError(it.toString(context))
                }
        }
    }
}
