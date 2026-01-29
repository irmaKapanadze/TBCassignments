package com.example.homework3.domain.repository.story

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.story.Story
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    fun getStories(): Flow<Resource<List<Story>>>
}