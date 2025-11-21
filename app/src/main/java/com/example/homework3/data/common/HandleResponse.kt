package com.example.homework3.data.common

import retrofit2.Response
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class HandleResponse {
    fun <T : Any> safeApiCall(call: suspend () -> Response<T>) = flow {
        emit(Resource.Loader(isLoading = true))
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    emit(Resource.Success(data = body))
                }
            } else {
                val error = response.errorBody()?.string()
                emit(Resource.Error(error.orEmpty()))
            }
        } catch (e: IOException) {
            emit(Resource.Error(e.message.orEmpty()))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message.orEmpty()))
        } catch (e: IllegalStateException) {
            emit(Resource.Error(e.message.orEmpty()))
        } catch (e: Throwable) {
            emit(Resource.Error(e.message.orEmpty()))
        }
        emit(Resource.Loader(isLoading = false))
    }
}
