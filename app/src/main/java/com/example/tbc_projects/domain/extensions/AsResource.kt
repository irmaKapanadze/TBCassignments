package com.example.tbc_projects.domain.extensions

import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun <Domain, Ui> Flow<Resource<Domain>>.asResource(
    onSuccess: (Domain) -> Ui,
): Flow<Resource<Ui>> {
    return this.map { resource ->
        when (resource) {
            is Resource.Success -> {
                Resource.Success(
                    data = onSuccess(resource.data)
                )
            }

            is Resource.Error -> {
                Resource.Error(
                    error = resource.error,
                    throwable = resource.throwable
                )
            }

            is Resource.Loader -> {
                Resource.Loader(
                    isLoading = resource.isLoading
                )
            }
        }
    }
}