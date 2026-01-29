package com.example.homework3.data.repository.story

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.story.toDomain
import com.example.homework3.data.remote.service.story.StoryService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.story.Story
import com.example.homework3.domain.repository.story.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StoryRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val storyService: StoryService,

    ) : StoryRepository {
    override fun getStories(): Flow<Resource<List<Story>>> {
        return handleResponse.safeApiCall {
            storyService.getStories()
        }.asResource { list ->
            list.map {
                it.toDomain()
            }
        }
    }
}