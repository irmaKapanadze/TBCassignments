package com.example.tbc_projects.presentation.extensions

import com.example.tbc_projects.domain.common.AppError

fun AppError.toUiMessage(): String = when (this) {
    is AppError.Api -> when (code) {
        401 -> "Unauthorized"
        404 -> "Not found"
        in 500..599 -> "Server error"
        else -> "Something went wrong"
    }

    AppError.Network -> "No internet connection"
    AppError.State -> "Invalid data"
    AppError.Unknown -> "Unexpected error"
    is AppError.Message -> value
}