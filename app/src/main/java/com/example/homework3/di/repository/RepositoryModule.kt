package com.example.homework3.di.repository

import com.example.homework3.data.repositories.PostsRepositoryImpl
import com.example.homework3.data.repositories.StoriesRepositoryImpl
import com.example.homework3.domain.repository.PostsRepository
import com.example.homework3.domain.repository.StoriesRepository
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
    abstract fun bindStoriesRepository(impl: StoriesRepositoryImpl): StoriesRepository
    @Binds
    @Singleton
    abstract fun bindPostsRepository(impl: PostsRepositoryImpl): PostsRepository
}