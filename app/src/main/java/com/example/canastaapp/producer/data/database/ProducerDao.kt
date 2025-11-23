package com.example.canastaapp.producer.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas sobre productores (ProducerEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface ProducerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<ProducerEntity>)

    @Query("DELETE FROM producers")
    suspend fun clearAll()

    @Query("SELECT * FROM producers")
    fun getAll(): Flow<List<ProducerEntity>>
}

