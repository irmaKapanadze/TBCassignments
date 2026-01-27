package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Tour
import kotlinx.coroutines.flow.Flow

interface TourRepository {
    fun getTours(): Flow<Resource<List<Tour>>>
}