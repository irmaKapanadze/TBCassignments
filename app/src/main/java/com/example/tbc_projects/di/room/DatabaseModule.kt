package com.example.tbc_projects.di.room

import android.content.Context
import androidx.room.Room
import com.example.tbc_projects.data.local.room.dao.CityWeatherDao
import com.example.tbc_projects.data.local.room.dao.GarmentDao
import com.example.tbc_projects.data.local.room.database.SkyStyleDatabase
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): SkyStyleDatabase {
        return Room.databaseBuilder(
            context,
            SkyStyleDatabase::class.java,
            "sky_style_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideCityWeatherDao(
        database: SkyStyleDatabase
    ): CityWeatherDao {
        return database.cityDao()
    }
    @Provides
    @Singleton
    fun provideGarmentDao(
        database: SkyStyleDatabase
    ): GarmentDao {
        return database.garmentDao()
    }
}