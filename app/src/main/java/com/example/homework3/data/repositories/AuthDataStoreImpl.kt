package com.example.homework3.data.repositories

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.homework3.data.datastore.AuthDataStore
import com.example.homework3.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authDataStore: AuthDataStore
) : AuthRepository {

    override suspend fun <T> saveValue(key: String, value: T, type: Class<T>) {
        val prefKey = when (type) {
            String::class.java -> stringPreferencesKey(key) as Preferences.Key<T>
            Boolean::class.java -> booleanPreferencesKey(key) as Preferences.Key<T>
            else -> throw IllegalArgumentException("Type not supported")
        }
        authDataStore.saveValue(prefKey, value)
    }

    override fun <T> readValue(key: String, type: Class<T>): Flow<T?> {
        val prefKey = when (type) {
            String::class.java -> stringPreferencesKey(key) as Preferences.Key<T>
            Boolean::class.java -> booleanPreferencesKey(key) as Preferences.Key<T>
            else -> throw IllegalArgumentException("Type not supported")
        }
        return authDataStore.readValue(prefKey)
    }

    override suspend fun clearAll() {
        authDataStore.clearAll()
    }
}