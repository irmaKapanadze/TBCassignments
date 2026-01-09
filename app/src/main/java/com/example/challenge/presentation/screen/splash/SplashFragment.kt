package com.example.challenge.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.challenge.databinding.FragmentSplashBinding
import com.example.challenge.data.mapper.base.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()

    override fun bind() {}

    override fun bindViewActionListeners() {}

    override fun onStart() {
        super.onStart()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }

    override fun bindObserves() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    handleNavigation(effect)
                }
            }
        }
    }

    private fun handleNavigation(effect: SplashSideEffect) {
        when (effect) {
            SplashSideEffect.NavigateToHome -> {
                findNavController().navigate(
                    SplashFragmentDirections
                        .actionSplashFragmentToConnectionsFragment()
                )
            }

            SplashSideEffect.NavigateToLogin -> {
                findNavController().navigate(
                    SplashFragmentDirections
                        .actionSplashFragmentToLogInFragment()
                )
            }
        }
    }
}