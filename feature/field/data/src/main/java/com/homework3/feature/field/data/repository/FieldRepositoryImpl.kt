package com.homework3.feature.field.data.repository

import com.homework3.core.data.remote.HandleResponse
import com.homework3.core.data.common.asResource
import com.homework3.core.domain.Resource
import com.homework3.feature.field.data.remote.mapper.toDomain
import com.homework3.feature.field.data.remote.service.FieldService
import com.homework3.feature.field.domain.model.Field
import com.homework3.feature.field.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FieldRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val fieldService: FieldService,
) : FieldRepository {
    override fun getRegisterFields(): Flow<Resource<List<List<Field>>>> {
        return handleResponse.safeApiCall {
            fieldService.getFields()
        }.asResource { dtoGroups ->
            dtoGroups.map { group ->
                group.map { it.toDomain() }
            }
        }
    }
}
