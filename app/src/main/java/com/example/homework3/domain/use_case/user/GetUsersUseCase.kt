package com.example.homework3.domain.use_case.user

import androidx.paging.PagingData
import com.example.homework3.domain.model.user.User
import com.example.homework3.domain.repository.user.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    operator fun invoke(): Flow<PagingData<User>> {
        return repository.getUsers()
    }
}