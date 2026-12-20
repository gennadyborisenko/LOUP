package com.example.theloup.di

import android.content.Context
import com.example.theloup.data.local.AppDatabase
import com.example.theloup.data.local.dao.ActivityDao
import com.example.theloup.data.local.dao.EventDao
import com.example.theloup.data.local.dao.ShoesDao
import com.example.theloup.data.local.dao.WellbeingDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        AppDatabase.getDatabase(context)
    @Provides
    fun provideEventDao(database: AppDatabase): EventDao = database.eventDao()

    @Provides
    fun provideActivityDao(database: AppDatabase): ActivityDao = database.activityDao()

    @Provides
    fun provideShoesDao(database: AppDatabase): ShoesDao = database.shoesDao()

    @Provides
    fun provideWellbeingDao(database: AppDatabase): WellbeingDao = database.wellbeingDao()
}

