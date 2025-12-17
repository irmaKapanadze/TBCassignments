package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_bottom_sheet

import androidx.lifecycle.SavedStateHandle
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models.CityWeatherUi
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CitiesBottomSheetViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : BaseViewModel<CitiesBottomSheetState>(
    CitiesBottomSheetState()
) {
    init {
        val location: CityWeatherUi? =
            savedStateHandle["city"] ?: error("Location argument missing")
        updateState { copy(location = location) }
    }
}