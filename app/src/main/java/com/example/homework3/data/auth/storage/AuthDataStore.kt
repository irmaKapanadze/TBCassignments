package com.example.homework3.data.auth.storage

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import android.content.Context
import androidx.datastore.preferences.core.edit
import com.example.homework3.data.extensions.authDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

object AuthDataStore {
    private lateinit var dataStore: DataStore<Preferences>
    private val USER_TOKEN_KEY = stringPreferencesKey("user_token")
    fun initialize(context: Context) {
        if (!::dataStore.isInitialized) {
            dataStore = context.authDataStore
        }
    }
    suspend fun saveToken(token: String) {
        dataStore.edit {
                preferences -> preferences[USER_TOKEN_KEY] = token
        }
    }
    fun readToken(): Flow<String?> {
        return dataStore.data.map {
                preferences -> preferences[USER_TOKEN_KEY]
        }
    }
    suspend fun clearToken() {
        dataStore.edit {
            it.clear()
        }
    }
}
