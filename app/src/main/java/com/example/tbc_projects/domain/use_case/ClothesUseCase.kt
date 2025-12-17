package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.repository.ClothesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class ClothesUseCase @Inject constructor(
    private val clothesRepository: ClothesRepository
) {
    operator fun invoke(): Flow<Resource<List<Garment>>> {
        return combine(
            clothesRepository.getClothes(),
            clothesRepository.observeSelectedTemperature()
        ) { clothesResource, selectedTemp ->
            when (clothesResource) {
                is Resource.Success -> {
                    val filtered = clothesResource.data
                        .filter { garment ->
                            garment.style.isNotEmpty()
                        }
                        .filter { garment ->
                            selectedTemp?.let { temp ->
                                temp in garment.minTemp..garment.maxTemp
                            } ?: true
                        }

                    Resource.Success(filtered)
                }
                is Resource.Error -> clothesResource
                is Resource.Loader -> clothesResource
            }
        }
    }
}
