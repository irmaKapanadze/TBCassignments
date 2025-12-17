package com.example.tbc_projects.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.example.tbc_projects.domain.storage.TemperatureStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TemperatureStorageImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : TemperatureStorage {
    override val temperatureFlow: Flow<Int?> =
        dataStore.data.map { it[TEMP_KEY] }

    override suspend fun saveTemperature(value: Int) {
        dataStore.edit {
            it.clear()
            it[TEMP_KEY] = value
        }
    }

    override suspend fun clear() {
        dataStore.edit { it.clear() }
    }

    companion object {
        val TEMP_KEY = intPreferencesKey("selected_temperature")
    }
}