package com.example.theloup.domain.model

import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID

/**
 * Событие планирования (тренировка, соревнование, восстановление, отдых).
 */
data class Event(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String = "",
    val date: LocalDate,
    val time: LocalTime = LocalTime.of(8, 0),
    val type: EventType = EventType.TRAINING,
    val color: Int = 0xFF2196F3.toInt()
)

enum class EventType {
    TRAINING, COMPETITION, RECOVERY, REST;

    companion object {
        fun fromString(value: String): EventType =
            entries.firstOrNull { it.name == value } ?: TRAINING
    }
}
