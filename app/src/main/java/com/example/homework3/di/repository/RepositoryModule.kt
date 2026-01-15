package com.example.homework3.di.repository

import com.example.homework3.data.repository.login.LogInRepositoryImpl
import com.example.homework3.data.repository.register.RegisterRepositoryImpl
import com.example.homework3.domain.repository.login.LogInRepository
import com.example.homework3.domain.repository.register.RegisterRepository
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
        registerRepositoryImpl: RegisterRepositoryImpl
    ): RegisterRepository
    @Binds
    @Singleton
    abstract fun bindLogInRepository(
        logInRepositoryImpl: LogInRepositoryImpl
    ): LogInRepository
}