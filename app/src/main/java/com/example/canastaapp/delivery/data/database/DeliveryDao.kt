package com.example.canastaapp.delivery.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

/**
 * DAO para operaciones CRUD básicas sobre entregas (DeliveryEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface DeliveryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(delivery: DeliveryEntity)

    @Query("SELECT * FROM deliveries WHERE id = :id")
    suspend fun getById(id: Long): DeliveryEntity?

    @Query("SELECT * FROM deliveries")
    suspend fun getAll(): List<DeliveryEntity>

    @Update
    suspend fun update(delivery: DeliveryEntity)

    @Delete
    suspend fun delete(delivery: DeliveryEntity)

    @Query("DELETE FROM deliveries WHERE id = :id")
    suspend fun deleteById(id: Long)
}

