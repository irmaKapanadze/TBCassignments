package com.example.homework3.di.repository

import com.example.homework3.data.network.repositories.UsersRepositoryImpl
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
    abstract fun provideUserRepositoryImpl(
        impl: UsersRepositoryImpl,
    ): UserRepository
}