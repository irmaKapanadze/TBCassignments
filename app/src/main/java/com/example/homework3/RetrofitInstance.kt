package com.example.homework3

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.homework3.authentication.AuthApi

object RetrofitInstance {
    val api: AuthApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://reqres.in/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApi::class.java)
    }
}
