package com.example.tbc_projects.data.local.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.tbc_projects.data.local.room.dao.CityWeatherDao
import com.example.tbc_projects.data.local.room.dao.GarmentDao
import com.example.tbc_projects.data.local.room.entity.CityWeatherEntity
import com.example.tbc_projects.data.local.room.entity.GarmentEntity
import com.example.tbc_projects.data.local.room.converters.Converters

@Database(
    entities = [CityWeatherEntity::class, GarmentEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SkyStyleDatabase : RoomDatabase() {

    abstract fun cityDao(): CityWeatherDao
    abstract fun garmentDao(): GarmentDao

}