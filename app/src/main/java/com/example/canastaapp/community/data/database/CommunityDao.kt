package com.example.canastaapp.community.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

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
    suspend fun insert(community: CommunityEntity)

    @Query("SELECT * FROM communities WHERE id = :id")
    suspend fun getById(id: Long): CommunityEntity?

    @Query("SELECT * FROM communities")
    suspend fun getAll(): List<CommunityEntity>

    @Update
    suspend fun update(community: CommunityEntity)

    @Delete
    suspend fun delete(community: CommunityEntity)

    @Query("DELETE FROM communities WHERE id = :id")
    suspend fun deleteById(id: Long)
}

