package com.example.tbc_projects.di.datasource

import com.example.tbc_projects.data.remote.AuthRemoteDataSource
import com.example.tbc_projects.data.remote.AuthRemoteDataSourceImpl
import com.example.tbc_projects.data.remote.CityRemoteDataSource
import com.example.tbc_projects.data.remote.CityRemoteDataSourceImpl
import com.example.tbc_projects.data.remote.ClothesRemoteDataSource
import com.example.tbc_projects.data.remote.ClothesRemoteDataSourceImpl
import com.example.tbc_projects.data.remote.UserRemoteDataSource
import com.example.tbc_projects.data.remote.UserRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RemoteDataSourceModule {
    @Binds
    @Singleton
    abstract fun bindAuthRemoteDataSource(
        impl: AuthRemoteDataSourceImpl,
    ): AuthRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindUserRemoteDataSource(
        impl: UserRemoteDataSourceImpl,
    ): UserRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindGarmentRemoteDataSource(
        impl: ClothesRemoteDataSourceImpl
    ): ClothesRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindCitiesRemoteDataSource(
        impl: CityRemoteDataSourceImpl
    ): CityRemoteDataSource
}