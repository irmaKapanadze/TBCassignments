package com.example.tbc_projects.domain.common

sealed class AppError {
    data class Message(val value: String) : AppError()
    data class Api(val code: Int? = null) : AppError()
    data object Network : AppError()
    data object State : AppError()
    data object Unknown : AppError()
}
