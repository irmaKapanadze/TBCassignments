package com.example.homework3.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.homework3.domain.datastore.DataStoreManager
import javax.inject.Inject

class RemovePreferencesUseCase @Inject constructor(
    private val preferencesRepository: DataStoreManager,
) {
    suspend operator fun invoke(keys: List<Preferences.Key<*>>) {
        preferencesRepository.removePreferences(keys)
    }
}