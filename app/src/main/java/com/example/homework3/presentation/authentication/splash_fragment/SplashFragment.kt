package com.example.homework3.presentation.authentication.splash_fragment

import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.databinding.FragmentSplashBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.data.auth.storage.AuthDataStore

class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    private val viewModel: SplashFragmentViewModel by viewModels()
    override fun bind() {
        viewModel.onEvent(
            SplashEvent.CheckAuthentication(
                SplashFragmentRepository(
                    AuthDataStore(
                        requireContext()
                    )
                )
            )
        )
    }

    override fun listeners() {
        //this section not needed
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                if (findNavController().currentDestination?.id == R.id.splashFragment) {
                    viewModel.sideEffect.collect {
                        when (it) {
                            is SplashSideEffect.NavigateToHome -> findNavController().navigate(
                                SplashFragmentDirections.actionSplashFragmentToHomePageFragment2()
                            )

                            SplashSideEffect.NavigateToLogin -> findNavController().navigate(
                                SplashFragmentDirections.actionSplashFragmentToLogInFragment2()
                            )
                        }
                    }
                }
            }
        }
    }
}