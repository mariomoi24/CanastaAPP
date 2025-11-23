/**
 * Gestión de la sincronización de catálogos desde la capa presentation.
 * @author Diego Rubi
 * @created 2025-11-23
 * @modified 2025-11-23
 */
package com.example.canastaapp.catalog.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.presentation.toString
import com.example.canastaapp.product.domain.ProductDataSource
import com.example.canastaapp.product.domain.ProductRepository
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureDataSource
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import kotlinx.coroutines.launch

/**
 * Vista modelo responsable de coordinar la actualización de catálogos.
 * @author Diego Rubi
 * @created 2025-11-23
 * @modified 2025-11-23
 * @param context Context proveniente de androidContext() para formatear errores.
 * @param productSource ProductDataSource que obtiene los catálogos remotos.
 * @param productRepository ProductRepository que persiste los catálogos localmente.
 * @return CatalogosViewModel listo para usarse en la capa presentation.
 * @throws IllegalStateException Si las dependencias de ProductSource o ProductRepository faltan.
 * @sample com.example.canastaapp.catalog.presentation.CatalogosViewModelSamples.sampleCatalogosViewModel
 */
class CatalogosViewModel(
    context: Context,
    private val productSource: ProductDataSource,
    private val productRepository: ProductRepository,
    private val unitOfMeasureSource: UnitOfMeasureDataSource,
    private val unitOfMeasureRepository: UnitOfMeasureRepository,

) : ViewModel() {

    private val appContext: Context = context.applicationContext

    /**
     * Dispara la obtención remota y almacenamiento local de los catálogos.
     * @param token Token vigente requerido por ProductDataSource.getAll.
     * @param onSuccess Callback ejecutado cuando la sincronización finaliza correctamente.
     * @param onError Callback ejecutado con el mensaje traducido cuando falla la sincronización.
     * @return Unit tras completar la solicitud de actualización.
     * @throws IllegalArgumentException Si token está vacío.
     */
    fun onUpdateCatalogs(
        token: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        require(token.isNotBlank()) { "Token inválido para sincronizar catálogos" }
        viewModelScope.launch {
            getAllProcut(
                token = token,
                onSuccess,
                onError,
            )
            getAllUOM(
                token = token,
                onSuccess,
                onError,
            )
        }
    }

    suspend fun getAllProcut(
        token: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        productSource
            .getAll(token)
            .onSuccess { result ->
                val productList = result.content
                productRepository.clearAndInsert(productList)
                onSuccess()
            }.onError { failure ->
                onError(failure.toString(appContext))
            }
    }

    suspend fun getAllUOM(
        token: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ) {
        unitOfMeasureSource
            .getAll(token)
            .onSuccess {
//                val uomList = it.content
//                unitOfMeasureRepository.clearAndInsert(uomList)
                onSuccess()
            }
            .onError { failure ->
                onError(failure.toString(appContext))
            }
    }
}
