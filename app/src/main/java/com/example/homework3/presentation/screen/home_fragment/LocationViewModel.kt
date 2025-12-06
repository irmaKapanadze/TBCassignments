package com.example.homework3.presentation.screen.home_fragment

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.use_case.GetLocationsUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocationsViewModel @Inject constructor(
    private val getLocationsUseCase: GetLocationsUseCase,
) : BaseViewModel<LocationsUiState>(LocationsUiState()) {

    init {
        fetchLocations()
    }

    private fun fetchLocations() {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                val locations = getLocationsUseCase()
                updateState { copy(isLoading = false, locations = locations) }
            } catch (e: Exception) {
                updateState { copy(isLoading = false, error = e.message) }
            }
        }
    }
}