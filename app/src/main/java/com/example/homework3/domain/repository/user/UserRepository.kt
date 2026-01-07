package com.example.homework3.domain.repository.user

import androidx.paging.PagingData
import com.example.homework3.domain.model.user.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<PagingData<User>>
}