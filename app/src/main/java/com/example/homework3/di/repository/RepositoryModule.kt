package com.example.homework3.di.repository

import com.example.homework3.data.repository.login.LogInRepositoryImpl
import com.example.homework3.data.repository.register.RegisterRepositoryImpl
import com.example.homework3.data.repository.token.TokenRepositoryImpl
import com.example.homework3.data.repository.user.UserRepositoryImpl
import com.example.homework3.domain.repository.login.LogInRepository
import com.example.homework3.domain.repository.register.RegisterRepository
import com.example.homework3.domain.repository.token.TokenRepository
import com.example.homework3.domain.repository.user.UserRepository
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
    abstract fun bindRegisterRepository(registerRepoImpl: RegisterRepositoryImpl): RegisterRepository

    @Binds
    @Singleton
    abstract fun bindLogInRepository(loginRepoImpl: LogInRepositoryImpl): LogInRepository

    @Binds
    @Singleton
    abstract fun bindGetUsersRepository(GetUsersRepoImpl: UserRepositoryImpl): UserRepository

    @Binds
    @Singleton
    abstract fun bindTokenRepository(TokenRepoImpl: TokenRepositoryImpl): TokenRepository
}