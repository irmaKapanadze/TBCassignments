package com.homework3.feature.field.data.di.repository

import com.homework3.feature.field.data.repository.FieldRepositoryImpl
import com.homework3.feature.field.domain.repository.FieldRepository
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