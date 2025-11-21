package com.example.homework3.data.repositories

import com.example.homework3.data.network.models.UsersListResponseDto
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.data.network.services.UserService

class HomeFragmentRepository @Inject constructor(private val userService: UserService) {
    fun getUsers(): Flow<Resource<UsersListResponseDto>> {
        return HandleResponse().safeApiCall {
            userService.getUsers(page = 1)
        }
    }
}