package com.homework3.feature.field.domain.usecase.field

import com.homework3.core.domain.Resource
import com.homework3.feature.field.domain.model.Field
import com.homework3.feature.field.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FieldUseCase @Inject constructor(
    private val repository: FieldRepository,
) {

    operator fun invoke(): Flow<Resource<List<List<Field>>>> {
        return repository.getRegisterFields()
    }
}