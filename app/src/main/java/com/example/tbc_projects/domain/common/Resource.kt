package com.example.tbc_projects.domain.common

sealed class Resource<out D> {
    data class Success<out D>(
        val data: D,
    ) : Resource<D>()

    data class Error(
        val error: AppError,
        val throwable: Throwable? = null,
    ) : Resource<Nothing>()

    data class Loader(
        val isLoading: Boolean,
    ) : Resource<Nothing>()
}