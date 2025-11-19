package com.example.homework3.data.network

import android.content.Context
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val context: Context) : Interceptor {
    private val authDataStore = AuthDataStore(context)

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()
        if (!originalRequest.url.pathSegments.contains("login") &&
            !originalRequest.url.pathSegments.contains("register")
        ) {
            val token = runBlocking {
                authDataStore.readToken().first()
            }

            if (token != null) {
                requestBuilder.addHeader("Authorization", "Bearer $token")
            }
        }

        val newRequest = requestBuilder.build()
        val response = chain.proceed(newRequest)
        if (response.code == 401) {
            runBlocking {
                System.out.println("Token expired or unauthorized: 401 received. Clearing token.")
                authDataStore.clearToken()
            }
        }
        return response
    }
}