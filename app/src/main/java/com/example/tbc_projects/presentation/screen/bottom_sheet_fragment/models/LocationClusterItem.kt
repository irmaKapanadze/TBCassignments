package com.example.tbc_projects.presentation.screen.bottom_sheet_fragment.models

import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterItem

class LocationClusterItem(
    val location: LocationUiModel,
) : ClusterItem {
    override fun getPosition(): LatLng = LatLng(location.latitude, location.longitude)
    override fun getTitle(): String = location.title
    override fun getSnippet(): String = location.description
    override fun getZIndex(): Float? = null
}