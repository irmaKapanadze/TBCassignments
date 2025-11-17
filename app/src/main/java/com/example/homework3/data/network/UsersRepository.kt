package com.example.homework3.data.network

import com.example.homework3.data.auth.models.User
import com.example.homework3.data.auth.services.UsersService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class UsersRepository(private val service: UsersService) {
    fun getUsers(): Flow<List<User>> = flow {
        try {
            val response = service.getUsers(page = 1)
            if (response.isSuccessful) {
                emit(response.body()?.data ?: emptyList())
            } else {
                emit(emptyList())
            }
        } catch (e: IOException) {
            emit(emptyList())
        } catch (e: HttpException) {
            emit(emptyList())
        }
    }
}