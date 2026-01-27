package com.example.homework3.data.repository

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.toDomain
import com.example.homework3.data.remote.service.ToursService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Tour
import com.example.homework3.domain.repository.TourRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TourRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val tourService: ToursService,

    ) : TourRepository {
    override fun getTours(): Flow<Resource<List<Tour>>> {
        return handleResponse.safeApiCall {
            tourService.getTours()
        }.asResource { list ->
            list.map {
                it.toDomain()
            }
        }
    }
}