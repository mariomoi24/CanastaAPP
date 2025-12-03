package com.example.canastaapp.quedan.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.domain.CommunityRepository
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.domain.DeliveryRepository
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.domain.ProductRepository
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.data.database.QuedanLineEntity
import com.example.canastaapp.quedan.domain.QuedanLineRepository
import com.example.canastaapp.quedan.domain.QuedanRepository
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class QuedanViewModel(
    private val repository: QuedanRepository,
    private val deliveryRepository: DeliveryRepository,
    private val producerRepository: ProducerRepository,
    private val productRepository: ProductRepository,
    private val unitOfMeasureRepository: UnitOfMeasureRepository,
    private val quedanLineRepository: QuedanLineRepository,
    private val communityRepository: CommunityRepository,
) : ViewModel() {

    private val _listQuedan: StateFlow<List<QuedanEntity>> = repository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listQuedan: StateFlow<List<QuedanEntity>> = _listQuedan

    private val _listDeliveries: StateFlow<List<DeliveryEntity>> = deliveryRepository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listDeliveries: StateFlow<List<DeliveryEntity>> = _listDeliveries

    private val _listCommunities: StateFlow<List<CommunityEntity>> = communityRepository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listCommunities: StateFlow<List<CommunityEntity>> = _listCommunities

    private val _listProducers: StateFlow<List<ProducerEntity>> = producerRepository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listProducers: StateFlow<List<ProducerEntity>> = _listProducers

    private val _listProducts: StateFlow<List<ProductEntity>> = productRepository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listProducts: StateFlow<List<ProductEntity>> = _listProducts

    private val _listUnits: StateFlow<List<UnitOfMeasureEntity>> = unitOfMeasureRepository.getAll()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listUnits: StateFlow<List<UnitOfMeasureEntity>> = _listUnits

    // State for selected lines
    private val _selectedLines = MutableStateFlow<List<QuedanLineUiState>>(emptyList())
    val selectedLines: StateFlow<List<QuedanLineUiState>> = _selectedLines

    fun addLine(product: ProductEntity) {
        val currentList = _selectedLines.value.toMutableList()
        if (currentList.none { it.product.id == product.id }) {
            currentList.add(QuedanLineUiState(product = product, uomId = product.uomId))
            _selectedLines.value = currentList
        }
    }

    fun removeLine(product: ProductEntity) {
        val currentList = _selectedLines.value.toMutableList()
        currentList.removeAll { it.product.id == product.id }
        _selectedLines.value = currentList
    }

    fun updateLineQuantity(product: ProductEntity, quantity: Int) {
        val currentList = _selectedLines.value.toMutableList()
        val index = currentList.indexOfFirst { it.product.id == product.id }
        if (index != -1) {
            currentList[index] = currentList[index].copy(quantity = quantity)
            _selectedLines.value = currentList
        }
    }

    fun updateLineUom(product: ProductEntity, uomId: Long) {
        val currentList = _selectedLines.value.toMutableList()
        val index = currentList.indexOfFirst { it.product.id == product.id }
        if (index != -1) {
            currentList[index] = currentList[index].copy(uomId = uomId)
            _selectedLines.value = currentList
        }
    }

    fun insertQuedan(
        quedanEntity: QuedanEntity,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            when (val result = repository.insert(quedanEntity)) {
                is com.example.canastaapp.core.domain.ResultDatabase.Success -> {
                    val quedanId = result.data
                    val lines = _selectedLines.value.map { uiState ->
                        QuedanLineEntity(
                            quedanLocalId = quedanId,
                            productId = uiState.product.id,
                            uomId = uiState.uomId,
                            quantity = uiState.quantity
                        )
                    }
                    quedanLineRepository.insertAll(lines)
                    _selectedLines.value = emptyList() // Clear after save
                    onSuccess()
                }
                is com.example.canastaapp.core.domain.ResultDatabase.Error -> {
                    onError(result.error.message ?: "Error al guardar Quedan")
                }
            }
        }
    }

    fun deleteQuedan(quedanEntity: QuedanEntity) {
        viewModelScope.launch {
            repository.delete(quedanEntity)
        }
    }

    fun updateQuedan(
        quedanEntity: QuedanEntity,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            when (val result = repository.update(quedanEntity)) {
                is com.example.canastaapp.core.domain.ResultDatabase.Success -> {
                    // Replace lines: delete old ones and insert new ones
                    quedanLineRepository.deleteByQuedanId(quedanEntity.localId)
                    val lines = _selectedLines.value.map { uiState ->
                        QuedanLineEntity(
                            quedanLocalId = quedanEntity.localId,
                            productId = uiState.product.id,
                            uomId = uiState.uomId,
                            quantity = uiState.quantity
                        )
                    }
                    quedanLineRepository.insertAll(lines)
                    _selectedLines.value = emptyList() // Clear after save
                    onSuccess()
                }
                is com.example.canastaapp.core.domain.ResultDatabase.Error -> {
                    onError(result.error.message ?: "Error al actualizar Quedan")
                }
            }
        }
    }

    fun loadLines(quedanId: Long) {
        viewModelScope.launch {
            val result = quedanLineRepository.getByQuedanId(quedanId)
            if (result is com.example.canastaapp.core.domain.ResultDatabase.Success) {
                val lines = result.data
                val products = _listProducts.value
                val uiStates = lines.mapNotNull { line ->
                    products.find { it.id == line.productId }?.let { product ->
                        QuedanLineUiState(
                            product = product,
                            quantity = line.quantity,
                            uomId = line.uomId
                        )
                    }
                }
                _selectedLines.value = uiStates
            }
        }
    }
    
    fun clearSelection() {
        _selectedLines.value = emptyList()
    }

    fun syncQuedans(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            when (val result = repository.syncQuedans()) {
                is com.example.canastaapp.core.domain.Result.Success -> onSuccess()
                is com.example.canastaapp.core.domain.Result.Error -> {
                    val errorMessage = when (val error = result.error) {
                        is com.example.canastaapp.quedan.domain.SyncError.Network -> error.message
                        is com.example.canastaapp.quedan.domain.SyncError.Validation -> error.message
                        is com.example.canastaapp.quedan.domain.SyncError.Unknown -> error.message
                        else -> "Unknown error"
                    }
                    onError(errorMessage)
                }
            }
        }
    }

    @Composable
    fun getProducerName(id: Long): String {
        val producers by _listProducers.collectAsState()
        return producers.find { it.id == id }?.name ?: "Productor Desconocido"
    }

    @Composable
    fun getDeliveryName(id: Long): String {
        val deliveries by _listDeliveries.collectAsState()
        return deliveries.find { it.id == id }?.name ?: "Ruta Desconocida"
    }

    @Composable
    fun getCommunityName(id: Long): String {
        val communities by _listCommunities.collectAsState()
        return communities.find { it.id == id }?.name ?: "Comunidad Desconocida"
    }
}

data class QuedanLineUiState(
    val product: ProductEntity,
    val quantity: Int = 0,
    val uomId: Long
)