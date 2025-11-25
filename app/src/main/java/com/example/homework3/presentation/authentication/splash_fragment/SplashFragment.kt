package com.example.homework3.presentation.authentication.splash_fragment

import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.databinding.FragmentSplashBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    private val viewModel: SplashFragmentViewModel by viewModels()
    override fun bind() {
        viewModel.onEvent(SplashEvent.CheckAuthentication)
    }

    override fun listeners() {
        //this section not needed
    }


    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { sideEffect ->
                    when (sideEffect) {
                        is SplashSideEffect.NavigateToHome -> {
                            findNavController().navigate(
                                SplashFragmentDirections.actionSplashFragmentToHomePageFragment2()
                            )
                        }

                        is SplashSideEffect.NavigateToLogin -> {
                            findNavController().navigate(
                                SplashFragmentDirections.actionSplashFragmentToLogInFragment2()
                            )
                        }
                    }
                }
            }
        }
    }
}

