package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.CityRepository
import javax.inject.Inject

class SaveSelectedTemperatureUseCase @Inject constructor(
    private val repository: CityRepository
) {
    suspend operator fun invoke(temp: Int) {
        repository.clearSelectedCity()
        repository.saveSelectedCityTemperature(temp)
    }
}