package com.example.canastaapp.community.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CommunityDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<CommunityEntity>)

    @Query("SELECT * FROM communities")
    fun getAll(): Flow<List<CommunityEntity>>

    @Query("DELETE FROM communities")
    suspend fun clearAll()

}

