package com.example.homework3.presentation.screen.home.model

data class UserResponseUi(
    val page: Int,
    val perPage: Int,
    val total: Int,
    val totalPages: Int,
)