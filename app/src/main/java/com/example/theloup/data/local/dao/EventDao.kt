package com.example.theloup.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.theloup.data.local.entity.EventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Query("SELECT * FROM events ORDER BY epochDay ASC, hour ASC, minute ASC")
    fun getAllEvents(): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE epochDay = :epochDay ORDER BY hour ASC, minute ASC")
    fun getEventsByDate(epochDay: Long): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE epochDay BETWEEN :from AND :to ORDER BY epochDay ASC")
    fun getEventsBetween(from: Long, to: Long): Flow<List<EventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: EventEntity)

    @Delete
    suspend fun deleteEvent(event: EventEntity)

    @Query("DELETE FROM events WHERE id = :id")
    suspend fun deleteEventById(id: String)
}
