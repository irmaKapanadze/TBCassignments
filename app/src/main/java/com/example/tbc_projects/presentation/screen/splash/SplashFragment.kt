package com.example.tbc_projects.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import com.example.tbc_projects.databinding.FragmentSplashBinding
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    private val viewModel: SplashViewModel by viewModels()
    private var openedSettings = false

    override fun onStart() {
        super.onStart()
        viewModel.onEvent(SplashEvent.StartSplash)
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        SplashSideEffect.NavigateToMain -> {
                            findNavController().navigate(
                                SplashFragmentDirections
                                    .actionSplashFragmentToCategoryFragment()
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }
}
