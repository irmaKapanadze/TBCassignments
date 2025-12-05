package com.example.homework3.di.repository

import com.example.homework3.data.network.repositories.LocationRepositoryImpl
import com.example.homework3.domain.repository.LocationRepository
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
    abstract fun provideLocationRepositoryImpl(
        impl: LocationRepositoryImpl,
    ): LocationRepository
}