package com.example.canastaapp.unit_of_measure.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.canastaapp.producer.data.database.ProducerEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones CRUD básicas sobre unidades de medida (UnitOfMeasureEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface UnitOfMeasureDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<UnitOfMeasureEntity>)

    @Query("DELETE FROM uoms")
    suspend fun clearAll()

    @Query("SELECT * FROM uoms")
    fun getAll(): Flow<List<UnitOfMeasureEntity>>
}
