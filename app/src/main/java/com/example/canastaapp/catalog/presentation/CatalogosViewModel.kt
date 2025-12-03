package com.example.canastaapp.catalog.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.community.domain.CommunityDataSource
import com.example.canastaapp.community.domain.CommunityRepository
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.presentation.toString
import com.example.canastaapp.delivery.domain.DeliveryDataSource
import com.example.canastaapp.delivery.domain.DeliveryRepository
import com.example.canastaapp.producer.domain.ProducerDataSource
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.product.domain.ProductDataSource
import com.example.canastaapp.product.domain.ProductRepository
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureDataSource
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import kotlinx.coroutines.launch

class CatalogosViewModel(
    context: Context,
    private val communitySource: CommunityDataSource,
    private val communityRepository: CommunityRepository,
    private val deliverySource: DeliveryDataSource,
    private val deliveryRepository: DeliveryRepository,
    private val producerSource: ProducerDataSource,
    private val producerRepository: ProducerRepository,
    private val productSource: ProductDataSource,
    private val productRepository: ProductRepository,
    private val unitOfMeasureSource: UnitOfMeasureDataSource,
    private val unitOfMeasureRepository: UnitOfMeasureRepository,
) : ViewModel() {

    private val appContext: Context = context.applicationContext
    fun onUpdateCatalogs(
        token: String,
        onSuccess: (String) -> Unit,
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
            producerSource(
                token = token,
                onSuccess,
                onError,
            )
            communitySource(
                token = token,
                onSuccess,
                onError,
            )
            deliverySource(
                token = token,
                onSuccess,
                onError,
            )
        }
    }

    suspend fun getAllProcut(
        token: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit,
    ) {
        productSource.getAll(token).onSuccess { result ->
            val productList = result.content
            productRepository.clearAndInsert(productList)
            onSuccess("Actualización de productos exitosa")
        }.onError { failure ->
            onError(failure.toString(appContext))
        }
    }

    suspend fun getAllUOM(
        token: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit,
    ) {
        unitOfMeasureSource.getAll(token).onSuccess {
            val uomList = it.content
            unitOfMeasureRepository.clearAndInsert(uomList)
            onSuccess("Actualización de unidades de medida exitosa")
        }.onError { failure ->
            onError(failure.toString(appContext))
        }
    }

    suspend fun producerSource(
        token: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit,
    ) {
        producerSource.getAll(token).onSuccess {
            val producerList = it.content
            producerRepository.clearAndInsert(producerList)
            onSuccess("Actualización de productores exitosa")
        }.onError { failure ->
            onError(failure.toString(appContext))
        }
    }

    suspend fun communitySource(
        token: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit,
    ) {
        communitySource.getAll(token).onSuccess {
            val communityList = it.content
            communityRepository.clearAndInsert(communityList)
            onSuccess("Actualización de comunidades exitosa")
        }.onError { failure ->
            onError(failure.toString(appContext))
        }
    }

    suspend fun deliverySource(
        token: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit,
    ) {
        deliverySource.getAll(token).onSuccess {
            val deliveryList = it.content
            deliveryRepository.clearAndInsert(deliveryList)
            onSuccess("Actualización de Entregas exitosa")
        }.onError { failure ->
            onError(failure.toString(appContext))
        }
    }
}
