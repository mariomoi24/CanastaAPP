package com.example.canastaapp.quedan.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface QuedanLineDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lines: List<QuedanLineEntity>)

    @Query("DELETE FROM quedan_lines WHERE quedan_local_id = :quedanId")
    suspend fun deleteByQuedanId(quedanId: Long)

    @Query("SELECT * FROM quedan_lines WHERE quedan_local_id = :quedanId")
    suspend fun getByQuedanId(quedanId: Long): List<QuedanLineEntity>
}
