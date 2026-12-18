package com.example.theloup.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activities")
data class ActivityEntity(
    @PrimaryKey val id: String,
    val type: String,
    val timestamp: Long, // epoch millis старта активности
    val duration: Long, // секунды
    val distance: Double, // метры
    val calories: Int,
    val avgHeartRate: Int?,
    val maxHeartRate: Int?,
    val routeJson: String?, // JSON-сериализованный список точек маршрута
    val notes: String
)
