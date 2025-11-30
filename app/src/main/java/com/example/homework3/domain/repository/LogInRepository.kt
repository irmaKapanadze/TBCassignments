package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.LogInResponse
import kotlinx.coroutines.flow.Flow

interface LogInRepository  {
    fun login(email:String,password:String): Flow<Resource<LogInResponse>>
}