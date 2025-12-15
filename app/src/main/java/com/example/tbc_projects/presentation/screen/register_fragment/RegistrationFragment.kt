package com.example.tbc_projects.presentation.screen.register_fragment

import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavOptions
import com.example.tbc_projects.R
import androidx.navigation.fragment.findNavController
import com.example.tbc_projects.databinding.FragmentRegistrationBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.extensions.setVisible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RegistrationFragment : BaseFragment<FragmentRegistrationBinding>(FragmentRegistrationBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels()
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    binding.registerButton.isEnabled = !state.isLoading
                    binding.progressBar.setVisible(state.isLoading)
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is RegisterSideEffect.ShowError -> {
                            Toast.makeText(
                                requireContext(),
                                effect.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        RegisterSideEffect.NavigateNext -> {
                            Toast.makeText(
                                requireContext(),
                                "Registration success!",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().navigate(RegistrationFragmentDirections.actionRegistrationFragmentToLogInFragment())
                        }
                        RegisterSideEffect.NavigateBack -> {
                            Toast.makeText(
                                requireContext(),
                                "Registration canceled!",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().navigate(
                                RegistrationFragmentDirections
                                    .actionRegistrationFragmentToHomeFragment(),
                                NavOptions.Builder()
                                    .setPopUpTo(R.id.registrationFragment, true)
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
            binding.registerButton.setOnClickListener {
                val name = name.text.toString().trim()
                val email = email.text.toString().trim()
                val password = password.text.toString().trim()
                val gender = when {
                    maleGender.isChecked -> "male"
                    femaleGender.isChecked -> "female"
                    else -> ""
                }

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || gender.isEmpty()) {
                    Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                viewModel.onEvent(
                    RegisterEvent.Submit(
                        name = name,
                        email = email,
                        gender = gender,
                        password = password
                    )
                )
            }
            switchToLogIn.setOnClickListener {
                viewModel.onEvent(RegisterEvent.OnSwitchClick)
            }
            backButton.setOnClickListener {
                viewModel.onEvent(RegisterEvent.OnBackClick)
            }
        }
    }

}