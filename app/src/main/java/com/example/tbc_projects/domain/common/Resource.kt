package com.example.tbc_projects.domain.common

sealed class Resource<out D> {
    data class Success<out D>(val data: D) : Resource<D>()
    data class Error<out D>(val errorMessage: String) : Resource<D>()
    data class Loader<out D>(val isLoading: Boolean) : Resource<D>()
}