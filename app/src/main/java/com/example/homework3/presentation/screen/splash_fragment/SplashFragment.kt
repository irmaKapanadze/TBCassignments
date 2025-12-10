package com.example.homework3.presentation.screen.splash_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.databinding.FragmentSplashBinding
import com.example.homework3.presentation.common.BaseFragment
import kotlinx.coroutines.launch

class SplashFragment:BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    private val viewModel: SplashViewModel by viewModels()
    override fun bind() {
        viewModel.onEvent(SplashEvent.StartSplash)
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is SplashSideEffect.NavigateToHome -> findNavController().navigate(
                            SplashFragmentDirections.actionSplashFragmentToHomeFragment()
                        )
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onStopSplash()
    }
}
