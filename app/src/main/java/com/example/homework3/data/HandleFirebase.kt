package com.example.homework3.data

import com.example.homework3.domain.common.Resource
import com.google.firebase.storage.StorageException
import kotlinx.coroutines.flow.flow
import java.io.IOException
import javax.inject.Inject

class HandleFirebase @Inject constructor() {

    fun <T> safeCall(call: suspend () -> T) = flow<Resource<T>> {
        emit(Resource.Loader(true))
        try {
            val result = call()
            emit(Resource.Success(result))
        } catch (e: Exception) {
            when (e) {
                is IOException -> {
                    emit(
                        Resource.Error(
                            "Network error. Check your internet connection."
                        )
                    )
                }

                is StorageException -> {
                    emit(
                        Resource.Error(
                            "Firebase error: ${e.message}"
                        )
                    )
                }

                else -> {
                    emit(
                        Resource.Error(
                            e.message ?: "Unknown error occurred"
                        )
                    )
                }
            }
        }
        emit(Resource.Loader(false))
    }
}