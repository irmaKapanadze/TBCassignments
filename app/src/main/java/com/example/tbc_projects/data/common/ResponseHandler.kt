package com.example.tbc_projects.data.common

import com.example.tbc_projects.domain.common.AppError
import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ResponseHandler @Inject constructor() {

    fun <T> safeCall(
        call: suspend () -> T
    ): Flow<Resource<T>> = flow {

        emit(Resource.Loader(isLoading = true))

        try {
            val result = call()
            emit(Resource.Success(result))

        } catch (e: Exception) {

            val error: AppError = when (e) {
                is UnknownHostException -> AppError.Network
                is SocketTimeoutException -> AppError.Network
                is IOException -> AppError.Network
                is IllegalStateException -> AppError.State
                else -> AppError.Unknown
            }

            emit(Resource.Error(error))

        } finally {
            emit(Resource.Loader(isLoading = false))
        }
    }
}