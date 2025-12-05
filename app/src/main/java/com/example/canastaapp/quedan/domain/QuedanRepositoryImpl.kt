package com.example.canastaapp.quedan.domain

import com.example.canastaapp.auth.domain.AuthRepository
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.quedan.data.database.QuedanDao
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.data.database.QuedanLineDao
import com.example.canastaapp.quedan.data.network.QuedanLineRequest
import com.example.canastaapp.quedan.data.network.QuedanRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class QuedanRepositoryImpl(
    private val dao: QuedanDao,
    private val remoteDataSource: QuedanDataSource,
    private val remoteLineDataSource: QuedanLineDataSource,
    private val lineDao: QuedanLineDao,
    private val authRepository: AuthRepository
): QuedanRepository {
    override fun getAll(): Flow<List<QuedanEntity>> = dao.getAll()
    override suspend fun insert(entity: QuedanEntity): ResultDatabase<Long> {
        return try {
            val existing = dao.getByNumero(entity.numero)
            if (existing != null) {
                return ResultDatabase.Error(Exception("Ya existe un Quedan con el número ${entity.numero}"))
            }
            val id = dao.insert(entity)
            ResultDatabase.Success(id)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun delete(entity: QuedanEntity): ResultDatabase<Unit> {
        return try {
            dao.delete(entity)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun update(entity: QuedanEntity): ResultDatabase<Unit> {
        return try {
            val existing = dao.getByNumero(entity.numero)
            if (existing != null && existing.localId != entity.localId) {
                return ResultDatabase.Error(Exception("Ya existe un Quedan con el número ${entity.numero}"))
            }
            dao.update(entity)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun syncQuedans(): Result<Unit, SyncError> {
        try {
            val token = authRepository.getToken().first() ?: return Result.Error(SyncError.Unknown("No token found"))
            
            val unsynced = dao.getUnsynced()
            if (unsynced.isEmpty()) return Result.Success(Unit)

            val numbers = unsynced.map { it.numero }
            when (val validation = remoteDataSource.validateNumbers(numbers, token)) {
                is Result.Error -> {
                    val message = if (validation.error == NetworkError.NO_INTERNET) {
                        "No estás conectado a internet"
                    } else {
                        "Error validando números"
                    }
                    return Result.Error(SyncError.Network(message))
                }
                is Result.Success -> {
                    if (validation.data.content.isNotEmpty()) {
                        val existing = validation.data.content.joinToString { it.numero }
                        return Result.Error(SyncError.Validation("Quedans $existing ya existen"))
                    }
                }
            }

            // Sync
            unsynced.forEach { quedan ->
                val request = QuedanRequest(
                    numero = quedan.numero,
                    fecha = quedan.fecha,
                    contactoId = quedan.contactoId,
                    entregaId = quedan.entregaId,
                    communityId = quedan.communityId
                )
                when (val result = remoteDataSource.create(request, token)) {
                    is Result.Error -> {
                        val message = if (result.error == NetworkError.NO_INTERNET) {
                            "No estás conectado a internet"
                        } else {
                            "Error creando Quedan ${quedan.numero}"
                        }
                        return Result.Error(SyncError.Network(message))
                    }
                    is Result.Success -> {
                        val serverId = result.data.id
                        // Update local
                        dao.update(quedan.copy(id = serverId, isSynced = true))
                        
                        // Sync lines
                        val lines = lineDao.getByQuedanId(quedan.localId)
                        lines.forEach { line ->
                            val lineRequest = QuedanLineRequest(
                                quedanId = serverId,
                                productoId = line.productId,
                                productUomId = line.uomId,
                                cantidad = line.quantity
                            )
                            remoteLineDataSource.create(lineRequest, token)
                        }
                    }
                }
            }
            return Result.Success(Unit)
        } catch (e: Exception) {
            return Result.Error(SyncError.Unknown(e.message ?: "Unknown error"))
        }
    }
}