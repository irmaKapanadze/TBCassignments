package com.example.tbc_projects.presentation.screen.bottom_sheet_fragment

import androidx.lifecycle.SavedStateHandle
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

sealed interface LocationEvent
sealed interface LocationSideEffect

@HiltViewModel
class LocationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : BaseViewModel<LocationBottomSheetState, LocationEvent, LocationSideEffect>(
    LocationBottomSheetState()
) {
    init {
        val location: LocationUiModel? =
            savedStateHandle["location"] ?: error("Location argument missing")

        updateState { copy(location = location) }
    }
}