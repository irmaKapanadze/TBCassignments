package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.use_case.CitiesUseCase
import com.example.tbc_projects.domain.use_case.SaveSelectedTemperatureUseCase
import com.example.tbc_projects.domain.use_case.SyncCitiesUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.mappers.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CitiesViewModel @Inject constructor(
    private val getCitiesUseCase: CitiesUseCase,
    private val syncCitiesUseCase: SyncCitiesUseCase,
    private val saveSelectedTemperatureUseCase: SaveSelectedTemperatureUseCase,
) : BaseViewModel<CitiesMapState>(CitiesMapState()) {
    private var isLoaded = false
    fun onEvent(event: CitiesMapEvent) {
        when (event) {
            is CitiesMapEvent.ScreenOpened -> {
                if (!isLoaded) {
                    isLoaded = true
                    loadCities()
                }
            }

            is CitiesMapEvent.CitySelected -> {
                val city = state.value.cities.firstOrNull {
                    it.id == event.cityId
                }
                viewModelScope.launch {
                    city?.temperature?.let { temp ->
                        saveSelectedTemperatureUseCase(temp)
                    }
                    updateState {
                        copy(
                            selectedCity = city,
                            cameraLat = city?.lat,
                            cameraLng = city?.lng,
                            zoom = 12f
                        )
                    }
                }
            }
        }
    }

    private fun loadCities() {
        viewModelScope.launch {
            syncCitiesUseCase()
        }
        viewModelScope.launch {
            getCitiesUseCase().collect { resource ->
                when (resource) {
                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = true)
                        }
                    }

                    is Resource.Success -> {
                        val newCities = resource.data.map { it.toUi() }
                        updateState {
                            copy(
                                isLoading = false,
                                cities = newCities,
                                selectedCity = selectedCity?.let { old ->
                                    newCities.firstOrNull { it.id == old.id }
                                }
                            )
                        }
                    }

                    is Resource.Error -> {
                        updateState {
                            copy(isLoading = false)
                        }
                    }
                }
            }
        }
    }
}
