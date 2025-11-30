package com.example.homework3.domain.usecase

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.homework3.data.paging_source.UsersPagingSource
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.GetUsers
import com.example.homework3.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val repository: UserRepository) {
    operator fun invoke(): Flow<PagingData<GetUsers.GetUser>> = repository.getUsers()
}