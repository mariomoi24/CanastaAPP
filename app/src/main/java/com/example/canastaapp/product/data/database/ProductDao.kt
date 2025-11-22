package com.example.canastaapp.product.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas sobre productos (ProductEntity)
 *
 * @created 2025-11-22
 * @modified 2025-11-22
 */
@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("DELETE FROM product")
    suspend fun clearAll()

    @Query("SELECT * FROM product")
    fun getAll(): Flow<List<ProductEntity>>
}
