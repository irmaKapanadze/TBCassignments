package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<Resource<List<User>>>
    suspend fun clearAllUsers()
}