package com.example.homework3.di.repository

import com.example.homework3.data.repository.post.PostRepositoryImpl
import com.example.homework3.data.repository.story.StoryRepositoryImpl
import com.example.homework3.domain.repository.post.PostRepository
import com.example.homework3.domain.repository.story.StoryRepository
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
    abstract fun bindStoryRepository(storyRepositoryImpl: StoryRepositoryImpl): StoryRepository
    @Binds
    @Singleton
    abstract fun bindPostRepository(postRepositoryImpl: PostRepositoryImpl): PostRepository
}