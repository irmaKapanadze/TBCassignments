package com.example.homework3.domain.model.register

data class RegisterRequest(
    val email: String,
    val password: String,
    val username: String?=null,
    val password2: String?=null,
)