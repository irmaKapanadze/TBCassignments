package com.example.homework3.data.repository

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.toDomain
import com.example.homework3.data.remote.service.FieldService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Field
import com.example.homework3.domain.repository.FieldRepository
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
