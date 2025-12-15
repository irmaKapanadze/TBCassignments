package com.example.tbc_projects.di.repository

import com.example.tbc_projects.data.repository.MapRepositoryImpl
import com.example.tbc_projects.domain.repository.MapRepository
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.Binds
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindMapRepository(
        impl: MapRepositoryImpl,
    ): MapRepository
}