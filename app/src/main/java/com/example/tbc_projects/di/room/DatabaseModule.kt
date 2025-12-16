package com.example.tbc_projects.di.room

import android.content.Context
import androidx.room.Room
import com.example.tbc_projects.data.local.dao.CityWeatherDao
import com.example.tbc_projects.data.local.database.SkyStyleDatabase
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
        ).build()
    }

    @Provides
    fun provideCityWeatherDao(
        database: SkyStyleDatabase
    ): CityWeatherDao {
        return database.cityDao()
    }
}