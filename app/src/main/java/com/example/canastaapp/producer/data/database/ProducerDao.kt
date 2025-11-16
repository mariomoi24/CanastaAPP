package com.example.canastaapp.producer.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

/**
 * DAO para operaciones CRUD básicas sobre productores (ProducerEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface ProducerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(producer: ProducerEntity)

    @Query("SELECT * FROM producers WHERE id = :id")
    suspend fun getById(id: Long): ProducerEntity?

    @Query("SELECT * FROM producers")
    suspend fun getAll(): List<ProducerEntity>

    @Update
    suspend fun update(producer: ProducerEntity)

    @Delete
    suspend fun delete(producer: ProducerEntity)

    @Query("DELETE FROM producers WHERE id = :id")
    suspend fun deleteById(id: Long)
}

