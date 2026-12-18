package com.example.theloup.domain.model

import java.time.LocalDateTime
import java.util.UUID

/**
 * Записанная активность (бег, велосипед, лыжи, каникросс, скиджоринг).
 */
data class Activity(
    val id: String = UUID.randomUUID().toString(),
    val type: ActivityType,
    val date: LocalDateTime,
    val duration: Long, // в секундах
    val distance: Double, // в метрах
    val calories: Int,
    val avgHeartRate: Int? = null,
    val maxHeartRate: Int? = null,
    val route: List<LocationPoint>? = null,
    val notes: String = ""
)

enum class ActivityType(val label: String) {
    RUNNING("Бег"),
    CYCLING("Велосипед"),
    SKIING("Лыжи"),
    CANICROSS("Каникросс"),
    SKIJORING("Скиджоринг");

    companion object {
        fun fromString(value: String): ActivityType =
            entries.firstOrNull { it.name == value } ?: RUNNING
    }
}

data class LocationPoint(
    val latitude: Double,
    val longitude: Double,
    val altitude: Double? = null,
    val timestamp: Long
)
