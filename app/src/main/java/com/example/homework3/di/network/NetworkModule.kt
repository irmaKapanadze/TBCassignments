package com.example.homework3.di.network

import com.example.homework3.data.remote.service.category.CategoryService
import com.example.homework3.data.remote.service.clothing.ClothingService
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.tasks.await
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import javax.inject.Named

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        firebaseAuth: FirebaseAuth,
    ): OkHttpClient {
        val authInterceptor = Interceptor { chain ->
            val user = firebaseAuth.currentUser
            val token = runBlocking {
                user?.getIdToken(false)?.await()?.token
            }
            val newRequest = if (!token.isNullOrEmpty()) {
                chain.request()
                    .newBuilder()
                    .addHeader("Authorization", "Bearer test_token")
                    .build()
            } else {
                chain.request()
            }

            chain.proceed(newRequest)
        }

        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .build()
    }


    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideRetrofitClient(
        okHttpClient: OkHttpClient,
        @Named("BASE_URL") baseUrl: String,
    ): Retrofit {
        val json = Json {
            ignoreUnknownKeys = true
        }
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .build()
    }

    //droebit vtoveb,vinaidan android studios aqvs problema da gradle buildconfig-is imports ar maketebinebs
    @Named("BASE_URL")
    @Provides
    @Singleton
    fun provideBaseUrl(): String =
        "https://485f1216-7379-4a58-8f5e-b010fc392fe7.mock.pstmn.io/"

    @Provides
    @Singleton
    fun provideClothing(retrofit: Retrofit): ClothingService{
        return retrofit.create(ClothingService::class.java)
    }

    @Provides
    @Singleton
    fun provideCategory(retrofit: Retrofit): CategoryService {
        return retrofit.create(CategoryService::class.java)
    }
}