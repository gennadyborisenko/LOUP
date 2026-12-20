package com.example.theloup.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.theloup.data.local.dao.ActivityDao
import com.example.theloup.data.local.dao.EventDao
import com.example.theloup.data.local.dao.ShoesDao
import com.example.theloup.data.local.dao.WellbeingDao
import com.example.theloup.data.local.entity.ActivityEntity
import com.example.theloup.data.local.entity.EventEntity
import com.example.theloup.data.local.entity.ShoesEntity
import com.example.theloup.data.local.entity.WellbeingEntity

@Database(
    entities = [
        EventEntity::class,
        ActivityEntity::class,
        ShoesEntity::class,
        WellbeingEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao
    abstract fun activityDao(): ActivityDao
    abstract fun shoesDao(): ShoesDao
    abstract fun wellbeingDao(): WellbeingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `wellbeing` (
                        `epochDay` INTEGER NOT NULL,
                        `sleepHours` REAL NOT NULL,
                        `sleepQuality` INTEGER NOT NULL,
                        `energyLevel` INTEGER NOT NULL,
                        `stressLevel` INTEGER NOT NULL,
                        `muscleSoreness` INTEGER NOT NULL,
                        `hasCold` INTEGER NOT NULL,
                        `hasInjury` INTEGER NOT NULL,
                        `injuryDescription` TEXT NOT NULL,
                        `notes` TEXT NOT NULL,
                        PRIMARY KEY(`epochDay`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "loup_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

