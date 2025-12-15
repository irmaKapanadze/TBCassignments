package com.example.tbc_projects.domain.common

sealed class AppError {
    data object Network : AppError()
    data object Api : AppError()
    data object Unknown : AppError()
    data object State : AppError()
    data class Message(val value: String) : AppError()
}