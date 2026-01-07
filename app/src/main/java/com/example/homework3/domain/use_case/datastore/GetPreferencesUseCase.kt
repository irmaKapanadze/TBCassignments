package com.example.homework3.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.homework3.domain.datastore.DataStoreManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPreferencesUseCase @Inject constructor(private val preferencesRepository: DataStoreManager) {
    suspend operator fun <T> invoke(key: Preferences.Key<T>, defaultValue: T): Flow<T> {
        return preferencesRepository.getPreference(key, defaultValue)
    }
}