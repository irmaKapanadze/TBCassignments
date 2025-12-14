package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.models.UserDto

interface UserRemoteDataSource {
    suspend fun createUser(
        uid: String,
        name: String,
        email: String,
        gender: String,
    )
    suspend fun getUser(
       uid:String
    ): UserDto
    suspend fun deleteUser(uid: String)
}