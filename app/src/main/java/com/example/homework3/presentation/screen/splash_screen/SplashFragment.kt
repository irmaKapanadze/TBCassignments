package com.example.homework3.presentation.screen.splash_screen

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework3.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import com.example.homework3.databinding.FragmentSplashBinding
import com.example.homework3.presentation.extensions.collectWithLifecycle
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    private val viewModel: SplashViewModel by viewModels()
    override fun onStart() {
        super.onStart()
        viewModel.onEvent(SplashEvent.StartSplash)
    }

    override fun observes() {
        collectWithLifecycle {
            launch {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        SplashSideEffect.NavigateToHome -> {
                            findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())
                        }

                        SplashSideEffect.NavigateToLogin -> {
                            findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToLogInFragment())
                        }
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.StopSplash)
    }
}