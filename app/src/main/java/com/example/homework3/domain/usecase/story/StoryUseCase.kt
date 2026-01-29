package com.example.homework3.domain.usecase.story

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.story.Story
import com.example.homework3.domain.repository.story.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StoryUseCase @Inject constructor(private val repository: StoryRepository) {
    operator fun invoke(): Flow<Resource<List<Story>>> {
        return repository.getStories()
    }
}