package com.example.homework3.data.common

import com.example.homework3.domain.common.Resource
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject

class HandleResponse @Inject constructor() {

    fun <T> safeCall(call: suspend () -> T) = flow<Resource<T>> {
        emit(Resource.Loader(true))
        try {
            val result = call()
            emit(Resource.Success(result))
        } catch (e: Exception) {

            val message = when (e) {

                is IOException ->
                    e.message ?: "no network connection"

                is FirebaseAuthException ->
                    e.message ?: "firebase authentication error"

                else ->
                    e.message ?: "unknown exception"
            }

            emit(Resource.Error(message))
        }
        emit(Resource.Loader(false))
    }

    fun <T> safeApiCall(apiCall: suspend () -> Response<T>) = flow {
        emit(Resource.Loader(true))
        try {
            val response = apiCall()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    emit(Resource.Success(body))
                } else {
                    emit(Resource.Error("Empty response"))
                }
            } else {
                emit(Resource.Error(response.errorBody()?.string().orEmpty()))
            }
        } catch (e: Exception) {
            when (e) {
                is IOException -> emit(Resource.Error(e.message.orEmpty()))
                is HttpException -> emit(Resource.Error(e.message.orEmpty()))
                else -> emit(Resource.Error(e.message.orEmpty()))
            }
        }
        emit(Resource.Loader(false))
    }
}

