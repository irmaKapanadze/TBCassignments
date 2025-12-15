package com.example.tbc_projects.domain.repository

interface AuthRepository {
    fun isUserLoggedIn(): Boolean
    fun logout()
}