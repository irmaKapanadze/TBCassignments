package com.example.homework3.data.common

import com.example.homework3.domain.common.Resource

fun <I, O> Resource<I>.mapData(
    mapper: (I) -> O,
): Resource<O> =
    when (this) {
        is Resource.Success -> Resource.Success(mapper(data))
        is Resource.Error -> Resource.Error(errorMessage)
        is Resource.Loader -> Resource.Loader(isLoading)
    }
