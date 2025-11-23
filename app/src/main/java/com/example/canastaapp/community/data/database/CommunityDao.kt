package com.example.canastaapp.community.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.canastaapp.product.data.database.ProductEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas sobre comunidades (CommunityEntity)
 *
 * Provee inserción, obtención por id, listado, actualización y eliminación.
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface CommunityDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<CommunityEntity>)
    @Query("SELECT * FROM communities")
    suspend fun getAll(): Flow<List<CommunityEntity>>

    @Query("DELETE FROM communities")
    suspend fun clearAll()

}

