package com.example.theloup.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.theloup.data.local.dao.ActivityDao
import com.example.theloup.data.local.dao.EventDao
import com.example.theloup.data.local.dao.ShoesDao
import com.example.theloup.data.local.entity.ActivityEntity
import com.example.theloup.data.local.entity.EventEntity
import com.example.theloup.data.local.entity.ShoesEntity

@Database(
    entities = [EventEntity::class, ActivityEntity::class, ShoesEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao
    abstract fun activityDao(): ActivityDao
    abstract fun shoesDao(): ShoesDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "loup_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
