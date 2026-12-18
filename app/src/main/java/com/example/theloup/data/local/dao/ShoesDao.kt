package com.example.theloup.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.theloup.data.local.entity.ShoesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoesDao {

    @Query("SELECT * FROM shoes ORDER BY isActive DESC, purchaseEpochDay ASC")
    fun getAllShoes(): Flow<List<ShoesEntity>>

    @Query("SELECT * FROM shoes WHERE isActive = 1")
    fun getActiveShoes(): Flow<List<ShoesEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShoes(shoes: ShoesEntity)

    @Query("UPDATE shoes SET currentMileage = currentMileage + :addKm WHERE id = :id")
    suspend fun addMileage(id: String, addKm: Double)

    @Delete
    suspend fun deleteShoes(shoes: ShoesEntity)
}
