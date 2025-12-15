package com.example.tbc_projects.presentation.screen.splash_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.databinding.FragmentSplashBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()
    override fun onResume(){
        super.onResume()
        viewModel.onEvent(SplashEvent.CheckSession)
    }
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect as SplashSideEffect) {
                    SplashSideEffect.NavigateToMain ->
                        findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())

                    SplashSideEffect.NavigateToLogin ->
                        findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToProfileFragment2())
                }
            }
        }
    }

    override fun bind() {
        //will think about this later
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }
}