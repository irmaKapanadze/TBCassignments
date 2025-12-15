package com.example.tbc_projects.presentation.screen.home_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.databinding.FragmentHomeBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import kotlinx.coroutines.launch

class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val viewModel: HomeViewModel by viewModels()
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is HomeSideEffect.NavigateToRegister -> findNavController().navigate(
                            HomeFragmentDirections.actionHomeFragmentToRegistrationFragment()
                        )

                        is HomeSideEffect.NavigateToLogIn -> findNavController().navigate(
                            HomeFragmentDirections.actionHomeFragmentToLogInFragment()
                        )
                    }
                }
            }
        }
    }

    override fun bind() {
        listeners()
    }

    private fun listeners() = with(binding) {
        logInButton.setOnClickListener {
            viewModel.onEvent(HomeEvent.ClickOnLogIn)
        }
        registerButton.setOnClickListener {
            viewModel.onEvent(HomeEvent.ClickOnRegister)
        }
    }
}