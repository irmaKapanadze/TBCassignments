package com.example.homework3.data.repository.user

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.user.toDomain
import com.example.homework3.data.remote.service.user.UserService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.user.UserResponse
import com.example.homework3.domain.repository.user.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userService: UserService,
    private val handleResponse: HandleResponse,
) : UserRepository {
    override fun getUsers(page:Int): Flow<Resource<UserResponse>> {
        return handleResponse.safeApiCall {
            userService.getUsers(page)
        }.asResource {
            it.toDomain()
        }
    }
}