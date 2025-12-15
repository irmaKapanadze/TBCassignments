package com.example.tbc_projects.di.repository

import com.example.tbc_projects.data.repository.AuthRepositoryImpl
import com.example.tbc_projects.data.repository.ClothesRepositoryImpl
import com.example.tbc_projects.data.repository.LogInRepositoryImpl
import com.example.tbc_projects.data.repository.RegisterRepositoryImpl
import com.example.tbc_projects.domain.repository.AuthRepository
import com.example.tbc_projects.domain.repository.ClothesRepository
import com.example.tbc_projects.domain.repository.LogInRepository
import com.example.tbc_projects.domain.repository.RegisterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindRegisterRepository(
        impl: RegisterRepositoryImpl,
    ): RegisterRepository
    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: LogInRepositoryImpl
    ): LogInRepository

    @Binds
    abstract fun bindClothesRepository(
        impl: ClothesRepositoryImpl
    ): ClothesRepository

    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}