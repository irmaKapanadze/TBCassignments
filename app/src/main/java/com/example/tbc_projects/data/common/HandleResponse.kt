package com.example.tbc_projects.data.common

import com.example.tbc_projects.domain.common.AppError
import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject
class HandleResponse @Inject constructor() {

    fun <T> safeApiCall(
        apiCall: suspend () -> Response<T>,
    ): Flow<Resource<T>> = flow {

        emit(Resource.Loader(isLoading = true))

        try {
            val response = apiCall()

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                } else {
                    emit(Resource.Error(AppError.State))
                }
            } else {
                emit(Resource.Error(AppError.Api))
            }

        } catch (e: Exception) {

            val error = when (e) {
                is IOException -> AppError.Network
                is HttpException -> AppError.Api
                else -> AppError.Unknown
            }

            emit(Resource.Error(error = error, throwable = e))

        } finally {
            emit(Resource.Loader(isLoading = false))
        }
    }
}