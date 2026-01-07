package com.example.homework3.domain.use_case.user

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.user.UserResponse
import com.example.homework3.domain.repository.user.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val repository: UserRepository) {
    operator fun invoke(page:Int): Flow<Resource<UserResponse>> {
        return repository.getUsers(page)
    }
}