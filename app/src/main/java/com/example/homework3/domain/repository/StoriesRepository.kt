package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.Story
import kotlinx.coroutines.flow.Flow

interface StoriesRepository {
    fun getStories(): Flow<Resource<List<Story>>>
}