package com.example.homework3.domain.repository

import androidx.paging.PagingData
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.GetUsers
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<PagingData<GetUsers.GetUser>>
}