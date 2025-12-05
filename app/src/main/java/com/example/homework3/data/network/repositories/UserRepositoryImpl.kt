package com.example.homework3.data.network.repositories

import com.example.homework3.data.room_database.dao.UserDao
import com.example.homework3.data.network.services.UserService
import com.example.homework3.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.User
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import com.example.homework3.data.network.mapper.toDomain
import com.example.homework3.data.network.mapper.toEntity

class UsersRepositoryImpl @Inject constructor(
    private val usersService: UserService,
    private val dao: UserDao,
) : UserRepository {

    override fun getUsers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loader(true))
        try {
            val response = usersService.getUsers()
            if (response.isSuccessful) {
                val body = response.body() ?: emptyList()
                dao.insertUsers(body.map { it.toEntity() })
            }
        } catch (e: Exception) {
            emit(Resource.Error(errorMessage = e.message ?: ""))
        }

        dao.getUsers().map { users ->
            Resource.Success(users.map { it.toDomain() })
        }.collect { emit(it) }
    }

    override suspend fun clearAllUsers() {
        dao.deleteAllUsers()
    }
}