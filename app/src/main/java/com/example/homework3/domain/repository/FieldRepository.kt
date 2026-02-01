package com.example.homework3.domain.repository

import com.example.homework3.data.remote.model.FieldDto
import com.example.homework3.domain.common.Resource

interface FieldRepository {
    fun getRegisterFields(): Resource<List<List<FieldDto>>>
}