package com.example.theloup.data.repository

import com.example.theloup.data.local.dao.EventDao
import com.example.theloup.data.mapper.toDomain
import com.example.theloup.data.mapper.toEntity
import com.example.theloup.domain.model.Event
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepository @Inject constructor(
    private val eventDao: EventDao
) {

    fun getAllEvents(): Flow<List<Event>> =
        eventDao.getAllEvents().map { entities -> entities.map { it.toDomain() } }

    fun getEventsByDate(date: LocalDate): Flow<List<Event>> =
        eventDao.getEventsByDate(date.toEpochDay())
            .map { entities -> entities.map { it.toDomain() } }

    fun getEventsBetween(from: LocalDate, to: LocalDate): Flow<List<Event>> =
        eventDao.getEventsBetween(from.toEpochDay(), to.toEpochDay())
            .map { entities -> entities.map { it.toDomain() } }

    suspend fun addEvent(event: Event) {
        eventDao.insertEvent(event.toEntity())
    }

    suspend fun deleteEvent(event: Event) {
        eventDao.deleteEventById(event.id)
    }
}
