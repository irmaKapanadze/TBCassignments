package com.example.tbc_projects.domain.common

data class Error<out T>(
    val errorMessage: String,
    val data: T? = null,
) : Resource<T>()