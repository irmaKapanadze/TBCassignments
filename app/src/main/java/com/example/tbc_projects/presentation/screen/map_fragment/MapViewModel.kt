package com.example.tbc_projects.presentation.screen.map_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.common.AppError
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.use_case.GetLocationsUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.map_fragment.mapper.toUi
import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getLocationsUseCase: GetLocationsUseCase,
) : BaseViewModel<MapState, MapEvent, MapSideEffect>(
    MapState()
) {
    fun onEvent(event: MapEvent) {
        when (event) {
            MapEvent.ScreenOpened -> loadLocations()
            MapEvent.ShowAllLocationsClicked -> handleShowAllLocations()
            is MapEvent.MarkerClicked -> handleMarkerClicked(event.location)
        }
    }

    private fun loadLocations() {
        viewModelScope.launch {
            getLocationsUseCase().collect { resource ->
                when (resource) {

                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = resource.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(
                                isLoading = false,
                                locations = resource.data.toUi()
                            )
                        }
                    }

                    is Resource.Error -> {
                        updateState { copy(isLoading = false) }

                        sendSideEffect(
                            MapSideEffect.ShowError(
                                mapErrorToMessage(resource.error)
                            )
                        )
                    }
                }
            }
        }
    }

    private fun handleShowAllLocations() {
        val locations = state.value.locations
        if (locations.isNotEmpty()) {
            sendSideEffect(
                MapSideEffect.MoveCameraToBounds(locations)
            )
        }
    }

    private fun handleMarkerClicked(location: LocationUiModel) {
        sendSideEffect(
            MapSideEffect.OpenLocationBottomSheet(location)
        )
    }

    private fun mapErrorToMessage(error: AppError): String =
        when (error) {
            AppError.Network -> "No internet connection"
            AppError.Api -> "Server error"
            AppError.State -> "Invalid data"
            AppError.Unknown -> "Unknown error"
            is AppError.Message -> error.value
        }
}