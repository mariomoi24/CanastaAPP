package com.example.canastaapp.unit_of_measure.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

/**
 * DAO para operaciones CRUD básicas sobre unidades de medida (UnitOfMeasureEntity)
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Dao
interface UnitOfMeasureDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(uom: UnitOfMeasureEntity)

    @Query("SELECT * FROM uoms WHERE id = :id")
    suspend fun getById(id: Long): UnitOfMeasureEntity?

    @Query("SELECT * FROM uoms")
    suspend fun getAll(): List<UnitOfMeasureEntity>

    @Update
    suspend fun update(uom: UnitOfMeasureEntity)

    @Delete
    suspend fun delete(uom: UnitOfMeasureEntity)

    @Query("DELETE FROM uoms WHERE id = :id")
    suspend fun deleteById(id: Long)
}
