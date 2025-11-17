package com.example.homework3.data.auth.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.homework3.data.extensions.authDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.booleanPreferencesKey
class AuthDataStore(private val context: Context) {

    companion object {
        private val USER_TOKEN_KEY = stringPreferencesKey("user_token")
        private val EMAIL_KEY = stringPreferencesKey("email_key")
        private val PASSWORD_KEY = stringPreferencesKey("password_key")
        private val REMEMBER_ME_KEY = booleanPreferencesKey("remember_me_key")
    }
    suspend fun saveToken(token: String) {
        context.authDataStore.edit { preferences ->
            preferences[USER_TOKEN_KEY] = token
        }
    }

    fun readToken(): Flow<String?> {
        return context.authDataStore.data.map { preferences ->
            preferences[USER_TOKEN_KEY]
        }
    }
    suspend fun clearToken() {
        context.authDataStore.edit { preferences ->
            preferences.remove(USER_TOKEN_KEY)
        }
    }
    suspend fun saveEmail(email: String) {
        context.authDataStore.edit { prefs ->
            prefs[EMAIL_KEY] = email
        }
    }
    suspend fun savePassword(password: String) {
        context.authDataStore.edit { prefs ->
            prefs[PASSWORD_KEY] = password
        }
    }

    fun getEmail(): Flow<String?> {
        return context.authDataStore.data.map { preferences ->
            preferences[EMAIL_KEY]
        }
    }
    fun getPassword(): Flow<String?> {
        return context.authDataStore.data.map { preferences ->
            preferences[PASSWORD_KEY]
        }
    }
    suspend fun saveRememberMeState(rememberMe: Boolean) {
        context.authDataStore.edit { preferences ->
            preferences[REMEMBER_ME_KEY] = rememberMe
        }
    }
    fun readRememberMeState(): Flow<Boolean> {
        return context.authDataStore.data.map { preferences ->
            preferences[REMEMBER_ME_KEY] ?: false
        }
    }
}