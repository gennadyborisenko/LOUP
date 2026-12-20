package com.example.theloup.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.theloup.data.local.entity.WellbeingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WellbeingDao {

    @Query("SELECT * FROM wellbeing ORDER BY epochDay DESC")
    fun getAll(): Flow<List<WellbeingEntity>>

    @Query("SELECT * FROM wellbeing WHERE epochDay = :epochDay LIMIT 1")
    fun getByDate(epochDay: Long): Flow<WellbeingEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: WellbeingEntity)

    @Query("DELETE FROM wellbeing WHERE epochDay = :epochDay")
    suspend fun deleteByDate(epochDay: Long)
}
