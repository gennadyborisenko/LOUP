package com.example.theloup.domain.usecase

import com.example.theloup.data.repository.EventRepository
import com.example.theloup.domain.model.Event
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject

/**
 * UseCase: получение событий календаря.
 */
class GetEventsUseCase @Inject constructor(
    private val repository: EventRepository
) {
    operator fun invoke(): Flow<List<Event>> = repository.getAllEvents()

    fun byDate(date: LocalDate): Flow<List<Event>> = repository.getEventsByDate(date)
}
