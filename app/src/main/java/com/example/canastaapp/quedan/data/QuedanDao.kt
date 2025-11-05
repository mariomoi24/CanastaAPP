package com.example.canastaapp.quedan.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.example.canastaapp.product.data.ProductEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas de la entidad QuedanEntity.
 *
 * @created 2025-11-05
 * @modified 2025-11-05
 */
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
}

