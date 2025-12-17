package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.ClothesRepository
import javax.inject.Inject

class SyncClothesUseCase @Inject constructor(
    val repository: ClothesRepository
){
    suspend operator fun invoke() {
        repository.syncClothes()
    }
}