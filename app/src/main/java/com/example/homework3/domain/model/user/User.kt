package com.example.homework3.domain.model.user

data class User(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val avatar: String?,
)
