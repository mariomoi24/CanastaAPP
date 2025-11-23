package com.example.canastaapp.product.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("DELETE FROM product")
    suspend fun clearAll()

    @Query("SELECT * FROM product")
    fun getAll(): Flow<List<ProductEntity>>
}
