package com.example.tbc_projects.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tbc_projects.data.local.dao.CityWeatherDao
import com.example.tbc_projects.data.local.entity.CityWeatherEntity

@Database(
    entities = [CityWeatherEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SkyStyleDatabase : RoomDatabase() {

    abstract fun cityDao(): CityWeatherDao
}