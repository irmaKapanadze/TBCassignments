package com.example.tbc_projects.domain.storage

import kotlinx.coroutines.flow.Flow

interface TemperatureStorage {
    val temperatureFlow: Flow<Int?>
    suspend fun saveTemperature(value: Int)
    suspend fun clear()
}