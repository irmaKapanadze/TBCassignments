package com.example.homework3.di.repository

import com.example.homework3.data.repository.FieldRepositoryImpl
import com.example.homework3.domain.repository.FieldRepository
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
    abstract fun bindFieldRepository(fieldRepositoryImpl: FieldRepositoryImpl): FieldRepository
}