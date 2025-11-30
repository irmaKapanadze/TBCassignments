package com.example.homework3.data.datastore

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKeys {

    inline fun <reified T> fromString(key: String): Preferences.Key<T> {
        return when (T::class) {
            String::class -> stringPreferencesKey(key) as Preferences.Key<T>
            Boolean::class -> booleanPreferencesKey(key) as Preferences.Key<T>
            else -> throw IllegalArgumentException("Type not supported")
        }
    }
}