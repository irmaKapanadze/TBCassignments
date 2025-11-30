package com.example.homework3.data.datastore

import androidx.datastore.preferences.core.stringPreferencesKey

object AuthDataStoreKeys {
   val USER_TOKEN_KEY= stringPreferencesKey("user_token_key")
    val USER_EMAIL_KEY= stringPreferencesKey("user_email_key")
}