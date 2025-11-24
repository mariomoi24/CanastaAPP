package com.example.canastaapp.catalog.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.presentation.toString
import com.example.canastaapp.producer.domain.ProducerDataSource
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.product.domain.ProductDataSource
import com.example.canastaapp.product.domain.ProductRepository
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureDataSource
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import kotlinx.coroutines.launch

class CatalogosViewModel(
    context: Context,
    private val productSource: ProductDataSource,
    private val productRepository: ProductRepository,
    private val unitOfMeasureSource: UnitOfMeasureDataSource,
    private val unitOfMeasureRepository: UnitOfMeasureRepository,
    private val producerSource: ProducerDataSource,
    private val producerRepository: ProducerRepository,

    ) : ViewModel() {

    private val appContext: Context = context.applicationContext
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
                val uomList = it.content
                unitOfMeasureRepository.clearAndInsert(uomList)
                onSuccess()
            }
            .onError { failure ->
                onError(failure.toString(appContext))
            }
    }

    suspend fun producerSource(
        token: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    ){
        producerSource
            .getAll()
            .onSuccess {
                val producerList = it.content
                producerRepository.clearAndInsert(producerList)
                onSuccess()
            }
            .onError { failure ->
                onError(failure.toString(appContext))
            }
    }
}
