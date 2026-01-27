package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Tour
import com.example.homework3.domain.repository.TourRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TourUseCase @Inject constructor(private val repository: TourRepository) {
    operator fun invoke(): Flow<Resource<List<Tour>>> {
        return repository.getTours()
    }
}