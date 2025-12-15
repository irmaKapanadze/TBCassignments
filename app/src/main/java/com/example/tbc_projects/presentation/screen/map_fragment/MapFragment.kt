package com.example.tbc_projects.presentation.screen.map_fragment

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.databinding.FragmentMapBinding
import com.example.tbc_projects.presentation.screen.bottom_sheet_fragment.models.LocationClusterItem
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.extensions.setVisible
import com.example.tbc_projects.presentation.extensions.showSnackbar
import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MapFragment : BaseFragment<FragmentMapBinding>(FragmentMapBinding::inflate),
    OnMapReadyCallback {

    private val viewModel: MapViewModel by viewModels()

    private var googleMap: GoogleMap? = null
    private var hasCentered = false
    private var clusterManager: ClusterManager<LocationClusterItem>? = null
    private var pendingLocations: List<LocationUiModel>? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupMap()
        viewModel.onEvent(MapEvent.ScreenOpened)
        listeners()
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.state.collect { state ->
                        binding.progressBar.setVisible(state.isLoading)

                        state.locations
                            .takeIf { it.isNotEmpty() }
                            ?.let { drawMarkers(it) }
                    }
                }

                launch {
                    viewModel.sideEffect.collect { effect ->
                        when (effect) {
                            is MapSideEffect.OpenLocationBottomSheet -> {
                                val action =
                                    MapFragmentDirections.actionMapFragmentToBottomSheetFragment(
                                        effect.location
                                    )
                                findNavController().navigate(action)
                            }

                            is MapSideEffect.MoveCameraToBounds -> {
                                showAllOnMap(effect.locations)
                            }

                            is MapSideEffect.ShowError -> {
                                binding.root.showSnackbar(effect.message)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun listeners() {
        binding.btnShowAll.setOnClickListener {
            viewModel.onEvent(MapEvent.ShowAllLocationsClicked)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true

        val manager = ClusterManager<LocationClusterItem>(
            requireContext(),
            map
        )
        map.setOnCameraIdleListener(manager)
        manager.setOnClusterItemClickListener { item ->
            viewModel.onEvent(
                MapEvent.MarkerClicked(item.location)
            )
            true
        }
        clusterManager = manager
        pendingLocations?.let {
            drawMarkers(it)
            pendingLocations = null
        }

        showDeviceLocation()
    }

    private fun setupMap() {
        val mapFragment = SupportMapFragment.newInstance()
        childFragmentManager.beginTransaction()
            .replace(binding.mapContainer.id, mapFragment)
            .commit()

        mapFragment.getMapAsync(this)
    }

    private fun drawMarkers(locations: List<LocationUiModel>) {
        val manager = clusterManager
        if (manager == null) {
            pendingLocations = locations
            return
        }

        manager.clearItems()
        locations.forEach { manager.addItem(LocationClusterItem(it)) }
        manager.cluster()
    }

    private fun showAllOnMap(locations: List<LocationUiModel>) {
        val map = googleMap ?: return
        if (locations.isEmpty()) return

        val boundsBuilder = com.google.android.gms.maps.model.LatLngBounds.Builder()
        locations.forEach {
            boundsBuilder.include(LatLng(it.latitude, it.longitude))
        }

        map.animateCamera(
            CameraUpdateFactory.newLatLngBounds(
                boundsBuilder.build(),
                100
            )
        )
    }

    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    @SuppressLint("MissingPermission")
    private fun showDeviceLocation() {
        val map = googleMap ?: return
        if (!hasLocationPermission()) {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            return
        }
        map.isMyLocationEnabled = true
        if (hasCentered) return
        hasCentered = true

        val fused = LocationServices.getFusedLocationProviderClient(requireActivity())
        fused.lastLocation.addOnSuccessListener { location ->
            location ?: return@addOnSuccessListener
            map.moveCamera(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(location.latitude, location.longitude),
                    15f
                )
            )
        }
    }

    private val locationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) showDeviceLocation()
        }
}