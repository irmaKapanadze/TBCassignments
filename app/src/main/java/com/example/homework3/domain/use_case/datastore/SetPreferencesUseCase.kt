package com.example.homework3.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.homework3.domain.datastore.DataStoreManager
import javax.inject.Inject

class SetPreferencesUseCase @Inject constructor(
    private val preferencesRepository: DataStoreManager,
) {
    suspend operator fun <T> invoke(key: Preferences.Key<T>, value: T) {
        preferencesRepository.setPreference(key, value)
    }
}