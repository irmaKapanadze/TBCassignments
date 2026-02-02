package com.homework3.feature.field.domain.repository

import com.homework3.core.domain.Resource
import com.homework3.feature.field.domain.model.Field
import kotlinx.coroutines.flow.Flow


interface FieldRepository {
    fun getRegisterFields(): Flow<Resource<List<List<Field>>>>
}