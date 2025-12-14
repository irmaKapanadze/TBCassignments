package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.data.remote.AuthRemoteDataSource
import com.example.tbc_projects.data.remote.UserRemoteDataSource
import com.example.tbc_projects.domain.models.User
import com.example.tbc_projects.domain.repository.LogInRepository
import javax.inject.Inject

class LogInRepositoryImpl @Inject constructor(
    private
    val authRemoteDataSource: AuthRemoteDataSource,
    val userRemoteDataSource: UserRemoteDataSource,
) : LogInRepository {
    override suspend fun logInUser(
        email: String,
        password: String,
    ): Result<User> {
        return try {
            val uid = authRemoteDataSource.logInUser(
                email = email,
                password = password
            )
            val user = userRemoteDataSource.getUser(uid)
            Result.success(user.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}