package com.example.theloup.data.repository

import com.example.theloup.data.local.dao.ActivityDao
import com.example.theloup.data.mapper.toDomain
import com.example.theloup.data.mapper.toEntity
import com.example.theloup.domain.model.Activity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ActivityRepository @Inject constructor(
    private val activityDao: ActivityDao
) {

    fun getAllActivities(): Flow<List<Activity>> =
        activityDao.getAllActivities().map { entities -> entities.map { it.toDomain() } }

    fun getRecentActivities(limit: Int = 5): Flow<List<Activity>> =
        activityDao.getAllActivities().map { entities ->
            entities.take(limit).map { it.toDomain() }
        }

    fun getTotalDistance(): Flow<Double> = activityDao.getTotalDistance()

    fun getTotalDuration(): Flow<Long> = activityDao.getTotalDuration()

    fun getTotalCalories(): Flow<Int> = activityDao.getTotalCalories()

    fun getActivityCount(): Flow<Int> = activityDao.getActivityCount()

    suspend fun saveActivity(activity: Activity) {
        activityDao.insertActivity(activity.toEntity())
    }

    suspend fun deleteActivity(activity: Activity) {
        activityDao.deleteActivity(activity.toEntity())
    }
}
