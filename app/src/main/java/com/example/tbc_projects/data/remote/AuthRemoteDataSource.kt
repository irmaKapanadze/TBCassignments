package com.example.tbc_projects.data.remote

interface AuthRemoteDataSource {
    suspend fun registerUser(email: String, password: String): String
    suspend fun logInUser(email: String, password: String): String
    suspend fun deleteCurrentUser()
    fun getCurrentUserUid(): String?
}