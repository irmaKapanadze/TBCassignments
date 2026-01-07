package com.example.homework3.domain.repository.user

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.user.User
import com.example.homework3.domain.model.user.UserResponse
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(page:Int): Flow<Resource<UserResponse>>
}