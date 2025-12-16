package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.use_case.CitiesUseCase
import com.example.tbc_projects.domain.use_case.SyncCitiesUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.mappers.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CitiesViewModel @Inject constructor(
    private val getCitiesUseCase: CitiesUseCase,
    private val syncCitiesUseCase: SyncCitiesUseCase
) : BaseViewModel<CitiesMapState>(CitiesMapState()) {

    fun onEvent(event: CitiesMapEvent) {
        when (event) {
            is CitiesMapEvent.ScreenOpened -> {
              loadCities()
            }

            is CitiesMapEvent.CitySelected -> {
                val city = state.value.cities.firstOrNull {
                    it.id == event.cityId
                }

                updateState {
                    copy(selectedCity = city)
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
                        Log.d("CitiesVM", "Cities size = ${resource.data.size}")
                        updateState {
                            copy(
                                isLoading = false,
                                cities = resource.data.map { it.toUi() }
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