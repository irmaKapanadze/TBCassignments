package com.example.tbc_projects.di.datasource

import com.example.tbc_projects.data.remote.AuthRemoteDataSource
import com.example.tbc_projects.data.remote.AuthRemoteDataSourceImpl
import com.example.tbc_projects.data.remote.UserRemoteDataSource
import com.example.tbc_projects.data.remote.UserRemoteDataSourceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RemoteDataSourceModule {
    @Provides
    @Singleton
    fun provideAuthRemoteDataSource(
        impl: AuthRemoteDataSourceImpl,
    ): AuthRemoteDataSource = impl

    @Provides
    @Singleton
    fun provideUserRemoteDataSource(
        impl: UserRemoteDataSourceImpl,
    ): UserRemoteDataSource = impl
}