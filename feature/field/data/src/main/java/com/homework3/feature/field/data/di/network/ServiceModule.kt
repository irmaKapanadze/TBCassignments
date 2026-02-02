package com.homework3.feature.field.data.di.network

import com.homework3.feature.field.data.remote.service.FieldService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Provides
    @Singleton
    fun provideFieldService(retrofit: Retrofit): FieldService {
        return retrofit.create(FieldService::class.java)
    }
}