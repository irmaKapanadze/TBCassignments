package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.models.User

interface LogInRepository {
    suspend fun logInUser(email:String,password:String): Result<User>
}