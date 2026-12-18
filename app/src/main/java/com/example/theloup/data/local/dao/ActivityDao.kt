package com.example.theloup.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.theloup.data.local.entity.ActivityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {

    @Query("SELECT * FROM activities ORDER BY timestamp DESC")
    fun getAllActivities(): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities WHERE timestamp BETWEEN :from AND :to ORDER BY timestamp DESC")
    fun getActivitiesBetween(from: Long, to: Long): Flow<List<ActivityEntity>>

    @Query("SELECT COALESCE(SUM(distance), 0) FROM activities")
    fun getTotalDistance(): Flow<Double>

    @Query("SELECT COALESCE(SUM(duration), 0) FROM activities")
    fun getTotalDuration(): Flow<Long>

    @Query("SELECT COALESCE(SUM(calories), 0) FROM activities")
    fun getTotalCalories(): Flow<Int>

    @Query("SELECT COUNT(*) FROM activities")
    fun getActivityCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: ActivityEntity)

    @Delete
    suspend fun deleteActivity(activity: ActivityEntity)
}
