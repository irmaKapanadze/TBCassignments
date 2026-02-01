package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Field
import kotlinx.coroutines.flow.Flow

interface FieldRepository {
    fun getRegisterFields(): Flow<Resource<List<List<Field>>>>
}