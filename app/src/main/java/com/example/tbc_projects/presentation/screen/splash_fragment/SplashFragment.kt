package com.example.tbc_projects.presentation.screen.splash_fragment

import android.content.Intent
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.presentation.common.BaseFragment
import kotlinx.coroutines.launch
import com.example.tbc_projects.databinding.FragmentSplashBinding
import android.provider.Settings
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {


    private val viewModel: SplashViewModel by viewModels()
    private var openedSettings = false

    override fun onStart() {
        super.onStart()

        if (!openedSettings) {
            viewModel.onEvent(SplashEvent.StartSplash)
        } else {
            viewModel.onEvent(SplashEvent.ReturnedFromSettings)
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        SplashSideEffect.NavigateToHome -> {
                            findNavController().navigate(
                                SplashFragmentDirections
                                    .actionSplashFragmentToMapFragment()
                            )
                        }

                        SplashSideEffect.OpenLocationSettings -> {
                            openedSettings = true
                            startActivity(
                                Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.Paused)
    }
}