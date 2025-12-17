package com.example.tbc_projects.domain.common

sealed class Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val error: AppError) : Resource<Nothing>()
    data class Loader(val isLoading: Boolean) : Resource<Nothing>()
}