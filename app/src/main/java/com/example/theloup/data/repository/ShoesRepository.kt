package com.example.theloup.data.repository

import com.example.theloup.data.local.dao.ShoesDao
import com.example.theloup.data.mapper.toDomain
import com.example.theloup.data.mapper.toEntity
import com.example.theloup.domain.model.Shoes
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShoesRepository @Inject constructor(
    private val shoesDao: ShoesDao
) {

    fun getAllShoes(): Flow<List<Shoes>> =
        shoesDao.getAllShoes().map { entities -> entities.map { it.toDomain() } }

    fun getActiveShoes(): Flow<List<Shoes>> =
        shoesDao.getActiveShoes().map { entities -> entities.map { it.toDomain() } }

    suspend fun addShoes(shoes: Shoes) {
        shoesDao.insertShoes(shoes.toEntity())
    }

    /** Добавить километраж обуви (после сохранённой активности). */
    suspend fun addMileage(shoesId: String, km: Double) {
        shoesDao.addMileage(shoesId, km)
    }

    suspend fun deleteShoes(shoes: Shoes) {
        shoesDao.deleteShoes(shoes.toEntity())
    }
}
