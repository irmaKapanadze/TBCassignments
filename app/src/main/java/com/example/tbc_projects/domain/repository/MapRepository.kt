package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Location
import kotlinx.coroutines.flow.Flow

interface MapRepository {
    fun getLocations(): Flow<Resource<List<Location>>>
}