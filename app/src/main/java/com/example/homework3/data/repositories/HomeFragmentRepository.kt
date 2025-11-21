package com.example.homework3.data.repositories

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.data.network.services.UserService
import com.example.homework3.data.network.models.ChatDto
class HomeFragmentRepository @Inject constructor(private val userService: UserService) {
    fun getChats(): Flow<Resource<List<ChatDto>>> {
        return HandleResponse().safeApiCall {
            userService.getChats()
        }
    }
}