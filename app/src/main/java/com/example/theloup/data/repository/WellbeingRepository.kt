package com.example.theloup.data.repository

import com.example.theloup.data.local.dao.WellbeingDao
import com.example.theloup.data.mapper.toDomain
import com.example.theloup.data.mapper.toEntity
import com.example.theloup.domain.model.Wellbeing
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WellbeingRepository @Inject constructor(
    private val dao: WellbeingDao
) {

    fun getAll(): Flow<List<Wellbeing>> =
        dao.getAll().map { entities -> entities.map { it.toDomain() } }

    fun getByDate(date: LocalDate): Flow<Wellbeing?> =
        dao.getByDate(date.toEpochDay()).map { it?.toDomain() }

    suspend fun save(wellbeing: Wellbeing) {
        dao.upsert(wellbeing.toEntity())
    }

    suspend fun delete(date: LocalDate) {
        dao.deleteByDate(date.toEpochDay())
    }
}
