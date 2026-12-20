package com.example.theloup.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wellbeing")
data class WellbeingEntity(
    @PrimaryKey val epochDay: Long,
    val sleepHours: Float,
    val sleepQuality: Int,
    val energyLevel: Int,
    val stressLevel: Int,
    val muscleSoreness: Int,
    val hasCold: Boolean,
    val hasInjury: Boolean,
    val injuryDescription: String,
    val notes: String
)
