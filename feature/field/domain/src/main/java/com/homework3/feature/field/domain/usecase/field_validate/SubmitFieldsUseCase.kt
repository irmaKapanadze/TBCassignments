package com.homework3.feature.field.domain.usecase.field_validate

import com.homework3.core.domain.Resource
import com.homework3.feature.field.domain.model.Field
import javax.inject.Inject

class SubmitFieldsUseCase @Inject constructor() {

    operator fun invoke(
        fieldGroups: List<List<Field>>,
        values: Map<Int, String>,
    ): Resource<Map<Int, String>> {

        val allFields = fieldGroups.flatten()

        val notFilledField = allFields
            .filter { it.required }
            .firstOrNull { values[it.fieldId].isNullOrBlank() }

        if (notFilledField != null) {
            return Resource.Error(
                errorMessage = "fill the required fields."
            )
        }

        return Resource.Success(values)
    }
}