package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.CityRepository
import javax.inject.Inject

class ObserveSelectedTemperatureUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    suspend operator fun invoke() {
        repository.clearSelectedCity()
    }
}