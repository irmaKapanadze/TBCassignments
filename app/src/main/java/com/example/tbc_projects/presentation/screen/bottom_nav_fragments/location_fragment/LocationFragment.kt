package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.location_fragment

import com.example.tbc_projects.databinding.FragmentLocationBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng

class LocationFragment :
    BaseFragment<FragmentLocationBinding>(FragmentLocationBinding::inflate),
    OnMapReadyCallback {

    private var googleMap: GoogleMap? = null

    override fun bind() {
        val mapFragment =
            childFragmentManager.findFragmentById(
                binding.map
            ) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun observes() {
        // ჯერ არაფერი
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true
        val tbilisi = LatLng(41.7151, 44.8271)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(tbilisi, 12f))
    }

    override fun onDestroyView() {
        googleMap = null
        super.onDestroyView()
    }
}