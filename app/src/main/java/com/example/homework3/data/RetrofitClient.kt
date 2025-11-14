package com.example.homework3.data

import com.example.homework3.data.auth.services.LogInService
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType
import com.example.homework3.data.auth.services.RegisterService
import okhttp3.OkHttpClient

object HttpClient {
    private const val BASE_URL = "https://reqres.in/api/"
    private val json = Json { ignoreUnknownKeys = true }
    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor())
        .build()
    val retrofitClient:Retrofit by lazy {
        Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(client).build()
    }
    val authService: LogInService by lazy{
        retrofitClient.create(LogInService::class.java)
    }
    val registrationService:RegisterService by lazy{
        retrofitClient.create(RegisterService::class.java)
    }
}
