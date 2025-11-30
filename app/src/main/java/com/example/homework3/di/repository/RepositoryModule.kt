package com.example.homework3.di.repository

import com.example.homework3.data.repositories.AuthRepositoryImpl
import com.example.homework3.data.repositories.LogInRepositoryImpl
import com.example.homework3.data.repositories.RegisterRepositoryImpl
import com.example.homework3.data.repositories.UserRepositoryImpl
import com.example.homework3.domain.repository.AuthRepository
import com.example.homework3.domain.repository.LogInRepository
import com.example.homework3.domain.repository.RegisterRepository
import com.example.homework3.domain.repository.UserRepository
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
    abstract fun provideUserRepository(
        impl:UserRepositoryImpl
    ): UserRepository
    @Binds
    @Singleton
    abstract fun provideRegisterRepository(
        impl: RegisterRepositoryImpl
    ): RegisterRepository
    @Binds
    @Singleton
    abstract fun bindLogInRepository(
        impl: LogInRepositoryImpl
    ): LogInRepository
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}