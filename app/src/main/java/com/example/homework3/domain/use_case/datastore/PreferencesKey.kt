package com.example.homework3.domain.use_case.datastore

import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKey {
    val AUTH_TOKEN = stringPreferencesKey("auth_token")
}