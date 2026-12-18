package com.example.theloup.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val epochDay: Long, // LocalDate.toEpochDay() — удобно для точечного запроса по дате
    val hour: Int,
    val minute: Int,
    val type: String,
    val color: Int
)
