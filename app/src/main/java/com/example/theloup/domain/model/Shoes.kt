package com.example.theloup.domain.model

import java.time.LocalDate
import java.util.UUID

/**
 * Обувь для tracking пробега и своевременной замены.
 */
data class Shoes(
    val id: String = UUID.randomUUID().toString(),
    val brand: String,
    val model: String,
    val purchaseDate: LocalDate,
    val maxMileage: Int = 800, // км до замены
    val currentMileage: Double = 0.0,
    val isActive: Boolean = true
) {
    /** Износ в процентах (0..100+) */
    val wearPercent: Int
        get() = if (maxMileage <= 0) 0 else ((currentMileage / maxMileage) * 100).toInt()

    val needsReplacement: Boolean
        get() = currentMileage >= maxMileage * 0.9
}
