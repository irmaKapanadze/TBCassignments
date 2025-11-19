package com.example.homework3.data.network

import android.content.Context
import com.example.homework3.data.auth.services.LogInService
import com.example.homework3.data.auth.services.RegisterService
import com.example.homework3.data.auth.services.UsersService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

class RetrofitClient(context: Context) {
    private val BASE_URL = "https://reqres.in/api/"
    private val json = Json { ignoreUnknownKeys = true }
    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(context))
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()
    val retrofitClient: Retrofit by lazy {
        Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(client).build()
    }
    val authService: LogInService by lazy {
        retrofitClient.create(LogInService::class.java)
    }
    val registrationService: RegisterService by lazy {
        retrofitClient.create(RegisterService::class.java)
    }
    val usersService: UsersService by lazy {
        retrofitClient.create(UsersService::class.java)
    }
}