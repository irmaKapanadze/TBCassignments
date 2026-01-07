package com.example.homework3.domain.datastore

import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKey {
    val AUTH_TOKEN = stringPreferencesKey("auth_token")
    val USER_EMAIL = stringPreferencesKey("user_email")
}
