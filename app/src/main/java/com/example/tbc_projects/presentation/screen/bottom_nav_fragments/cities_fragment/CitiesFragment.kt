package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment

import android.annotation.SuppressLint
import android.widget.ArrayAdapter
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import com.example.tbc_projects.NavGraphDirections
import com.example.tbc_projects.R
import com.example.tbc_projects.databinding.FragmentCitiesBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models.CityWeatherUi
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CitiesFragment :
    BaseFragment<FragmentCitiesBinding>(FragmentCitiesBinding::inflate),
    OnMapReadyCallback {
    private val viewModel: CitiesViewModel by viewModels()
    private var googleMap: GoogleMap? = null
    private var selectedMarker: Marker? = null
    private var dropdownInitialized = false
    private fun showSelectedCity(city: CityWeatherUi) {
        val map = googleMap ?: return

        selectedMarker?.remove()

        val latLng = LatLng(city.lat, city.lng)

        selectedMarker = map.addMarker(
            MarkerOptions()
                .position(latLng)
                .title(city.city)
        )?.apply {
            tag = city
        }

        map.animateCamera(
            CameraUpdateFactory.newLatLngZoom(latLng, 12f)
        )
    }

    override fun bind() {
        val mapFragment =
            childFragmentManager.findFragmentById(R.id.mapFragment)
                    as SupportMapFragment

        mapFragment.getMapAsync(this)

        binding.actCity.setOnClickListener {
            binding.actCity.showDropDown()
        }
        viewModel.onEvent(CitiesMapEvent.ScreenOpened)
    }
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    if (!dropdownInitialized && state.cities.isNotEmpty()) {
                        setupCityDropdown(state.cities)
                        dropdownInitialized = true
                    }

                    state.selectedCity?.let { city ->
                        showSelectedCity(city)
                    }
                }
            }
        }
    }

    @SuppressLint("PotentialBehaviorOverride")
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true
        viewModel.state.value.selectedCity?.let {
            showSelectedCity(it)
        }
        map.setOnMarkerClickListener { marker ->
            val city = marker.tag as? CityWeatherUi
                ?: return@setOnMarkerClickListener false
            val parentNavController =
                requireActivity()
                    .findNavController(R.id.fragmentContainer)

            val direction =
                NavGraphDirections.actionGlobalCitiesBottomSheet(city)

            parentNavController.navigate(direction)

            true
        }
    }
    private fun setupCityDropdown(cities: List<CityWeatherUi>) {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            cities.map { it.city }
        )

        binding.actCity.apply {
            threshold = 1
            setAdapter(adapter)

            setOnClickListener {
                showDropDown()
            }

            setOnItemClickListener { parent, _, position, _ ->
                val cityName = parent.getItemAtPosition(position) as String

                val selectedCity = cities.firstOrNull { it.city == cityName }
                    ?: return@setOnItemClickListener

                viewModel.onEvent(
                    CitiesMapEvent.CitySelected(selectedCity.id)
                )
            }
        }
    }
    override fun onDestroyView() {
        googleMap = null
        super.onDestroyView()
    }
}