package com.example.homework3.data.repositories

import androidx.paging.Pager
import androidx.paging.PagingConfig
import javax.inject.Inject
import com.example.homework3.data.network.services.UserService
import com.example.homework3.domain.model.GetUsers
import com.example.homework3.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton
import androidx.paging.PagingData
import com.example.homework3.data.paging_source.UsersPagingSource

@Singleton
class UserRepositoryImpl @Inject constructor(private val service: UserService) : UserRepository {

    override fun getUsers(): Flow<PagingData<GetUsers.GetUser>> {
        return Pager(
            config = PagingConfig(pageSize = 6),
            pagingSourceFactory = { UsersPagingSource(service) }
        ).flow
    }
}