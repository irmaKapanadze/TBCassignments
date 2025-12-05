package com.example.homework3.domain.use_case

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.User
import com.example.homework3.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    operator fun invoke(): Flow<Resource<List<User>>> {
        return repository.getUsers()
    }
}