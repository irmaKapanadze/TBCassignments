package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.remote.AuthRemoteDataSource
import com.example.tbc_projects.data.remote.UserRemoteDataSource
import com.example.tbc_projects.domain.repository.RegisterRepository
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val userRemoteDataSource: UserRemoteDataSource,
) : RegisterRepository {
    override suspend fun register(
        name: String,
        email: String,
        gender: String,
        password: String,
    ): Result<Unit> {
        return try {
            val uid = authRemoteDataSource.registerUser(
                email = email,
                password = password
            )
            userRemoteDataSource.createUser(
                uid = uid,
                name = name,
                email = email,
                gender = gender
            )
            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun rollbackRegistration(): Result<Unit> {
        return try {
            val uid = authRemoteDataSource.getCurrentUserUid()
                ?: return Result.success(Unit)
            userRemoteDataSource.deleteUser(uid)
            authRemoteDataSource.deleteCurrentUser()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

