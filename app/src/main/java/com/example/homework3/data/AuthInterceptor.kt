package com.example.homework3.data

import okhttp3.Interceptor
import okhttp3.Response
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.first

class AuthInterceptor : Interceptor {
    private val authDataStore = AuthDataStore
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val token = runBlocking {
            authDataStore.readToken().first()
        }
        val newRequest = if (token != null) {
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            originalRequest
        }

        val response = chain.proceed(newRequest)
        if (response.code == 401) {
            println("Token expired or unauthorized: 401 received. Clearing token.")
            runBlocking {
                authDataStore.clearToken()
            }
        }
        return response
    }
}