package com.example.homework3.data.repositories

import com.example.homework3.data.datastore.UserPreferences
import kotlinx.coroutines.flow.Flow

interface UserInfoRepository {
    val userPreferencesFlow:Flow<UserPreferences>
    suspend fun updateUserInfo(name:String,lastName:String,email:String)
}