package com.example.theloup.domain.model

import java.time.LocalDate

/**
 * Дневник самочувствия. Одна запись на календарный день.
 * Оценки 1..5: сон/энергия/стресс/мышечная болезненность.
 */
data class Wellbeing(
    val epochDay: Long,
    val sleepHours: Float = 7f,
    val sleepQuality: Int = 3,
    val energyLevel: Int = 3,
    val stressLevel: Int = 2,
    val muscleSoreness: Int = 2,
    val hasCold: Boolean = false,
    val hasInjury: Boolean = false,
    val injuryDescription: String = "",
    val notes: String = ""
) {
    val date: LocalDate get() = LocalDate.ofEpochDay(epochDay)
}

enum class TrainingLoad(val label: String) {
    HIGH("Высокая нагрузка"),
    MEDIUM("Средняя нагрузка"),
    LOW("Лёгкая нагрузка"),
    REST("Отдых")
}

data class TrainingRecommendation(
    val score: Int,
    val load: TrainingLoad,
    val title: String,
    val advice: String
)
