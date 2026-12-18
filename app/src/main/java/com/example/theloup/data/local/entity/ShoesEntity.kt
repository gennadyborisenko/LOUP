package com.example.theloup.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shoes")
data class ShoesEntity(
    @PrimaryKey val id: String,
    val brand: String,
    val model: String,
    val purchaseEpochDay: Long,
    val maxMileage: Int,
    val currentMileage: Double,
    val isActive: Boolean
)
