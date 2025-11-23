package com.example.canastaapp.delivery.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas sobre entregas (DeliveryEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface DeliveryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<DeliveryEntity>)

    @Query("DELETE FROM deliveries")
    suspend fun clearAll()

    @Query("SELECT * FROM deliveries")
    fun getAll(): Flow<List<DeliveryEntity>>
}

