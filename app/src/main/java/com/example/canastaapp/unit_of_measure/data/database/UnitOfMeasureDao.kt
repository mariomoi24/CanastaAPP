package com.example.canastaapp.unit_of_measure.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UnitOfMeasureDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<UnitOfMeasureEntity>)

    @Query("DELETE FROM uoms")
    suspend fun clearAll()

    @Query("SELECT * FROM uoms")
    fun getAll(): Flow<List<UnitOfMeasureEntity>>
}
