package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.Story
import com.example.homework3.domain.repository.StoriesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoriesUseCase @Inject constructor(private val repository: StoriesRepository) {
    operator fun invoke(): Flow<Resource<List<Story>>> {
        return repository.getStories()
    }
}