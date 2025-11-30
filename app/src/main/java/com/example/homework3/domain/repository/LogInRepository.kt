package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.LogInResponse
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface LogInRepository  {
    fun login(email:String,password:String): Flow<Resource<LogInResponse>>
}