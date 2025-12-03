package com.example.canastaapp.quedan.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface QuedanDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: QuedanEntity): Long

    @Query("SELECT * FROM quedan WHERE id = :id")
    suspend fun getById(id: Long): QuedanEntity?

    @Query("SELECT * FROM quedan")
    fun getAll(): Flow<List<QuedanEntity>>

    @Update
    suspend fun update(product: QuedanEntity)

    @Delete
    suspend fun delete(product: QuedanEntity)

    @Query("DELETE FROM quedan WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM quedan WHERE is_synced = 0")
    suspend fun getUnsynced(): List<QuedanEntity>

    @Query("SELECT * FROM quedan WHERE numero = :numero")
    suspend fun getByNumero(numero: String): QuedanEntity?
}

