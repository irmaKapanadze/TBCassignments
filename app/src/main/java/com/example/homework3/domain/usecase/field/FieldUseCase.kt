package com.example.homework3.domain.usecase.field

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Field
import com.example.homework3.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FieldUseCase @Inject constructor(
    private val repository: FieldRepository,
) {

    operator fun invoke(): Flow<Resource<List<List<Field>>>> {
        return repository.getRegisterFields()
    }
}