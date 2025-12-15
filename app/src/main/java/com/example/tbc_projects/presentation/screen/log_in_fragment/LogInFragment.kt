package com.example.tbc_projects.presentation.screen.log_in_fragment

import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.R
import com.example.tbc_projects.databinding.FragmentLogInBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.extensions.setVisible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private val viewModel: LogInViewModel by viewModels()

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    binding.logInButton.isEnabled = !state.isLoading
                    binding.progressBar.setVisible(state.isLoading)
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is LogInSideEffect.ShowError -> {
                            Toast.makeText(
                                requireContext(),
                                effect.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        LogInSideEffect.NavigateNext -> {
                            Toast.makeText(
                                requireContext(),
                                "log in success!",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().navigate(LogInFragmentDirections.actionLogInFragmentToRegistrationFragment())
                        }

                        LogInSideEffect.NavigateBack -> {
                            Toast.makeText(
                                requireContext(),
                                "log in canceled!",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().navigate(
                                LogInFragmentDirections
                                    .actionLogInFragmentToHomeFragment(),
                                NavOptions.Builder()
                                    .setPopUpTo(R.id.logInFragment, true)
                                    .build()
                            )
                        }
                    }
                }
            }
        }
    }

    override fun bind() {
        listeners()
    }

    private fun listeners() {
        with(binding) {
            logInButton.setOnClickListener {
                val email = email.text.toString().trim()
                val password = password.text.toString().trim()
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                viewModel.onEvent(
                    LogInEvent.Submit(
                        email = email,
                        password = password
                    )
                )
            }
            backButton.setOnClickListener {
                viewModel.onEvent(LogInEvent.OnBackClick)
            }
            switchToRegister.setOnClickListener {
                viewModel.onEvent(LogInEvent.OnSwitchClick)
            }
        }
    }

}