package com.example.tbc_projects.data.common

import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

fun <T> firebaseSafeCall(
    call: suspend () -> T
): Flow<Resource<T>> = flow {
    emit(Resource.Loader(true))
    try{
        val result=call()
        emit(Resource.Success(result))
    }catch(e:Exception){
        emit(Resource.Error(e.message.toString()))
    }
}