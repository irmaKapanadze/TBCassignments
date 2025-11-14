package com.example.homework3.data.extensions
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private const val AUTH_PREFERENCE_NAME="auth_preferences"
val Context.authDataStore:DataStore<Preferences> by preferencesDataStore(name=AUTH_PREFERENCE_NAME)
