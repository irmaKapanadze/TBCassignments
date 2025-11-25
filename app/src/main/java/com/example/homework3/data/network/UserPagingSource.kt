package com.example.homework3.data.network

import retrofit2.HttpException
import com.example.homework3.data.network.models.UserDto
import com.example.homework3.data.network.services.UserService
import androidx.paging.PagingSource
import androidx.paging.PagingState
import java.io.IOException

class UserPagingSource(private val api: UserService) : PagingSource<Int, UserDto>() {
    override fun getRefreshKey(state: PagingState<Int, UserDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UserDto> {
        val page = params.key ?: STARTING_PAGE_INDEX
        return try {
            val response = api.getUsers(page = page)
            val apiResponse = response.body()
            val users = apiResponse?.data ?: emptyList()
            val totalPages = apiResponse?.totalPages ?: 0

            LoadResult.Page(
                data = users,
                prevKey = if (page == STARTING_PAGE_INDEX) null else page - 1,
                nextKey = if (users.isEmpty() || page >= totalPages) null else page + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        }
    }

    companion object {
        private const val STARTING_PAGE_INDEX = 1
    }
}