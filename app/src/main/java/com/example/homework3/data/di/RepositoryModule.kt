package com.example.homework3.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.example.homework3.data.repositories.UserInfoRepository
import com.example.homework3.data.repositories.UserInfoRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindUserInfoFragmentRepository(
        userInfoFragmentRepositoryImpl: UserInfoRepositoryImpl
    ): UserInfoRepository

}