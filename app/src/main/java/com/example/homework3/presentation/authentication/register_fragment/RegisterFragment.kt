package com.example.homework3.presentation.authentication.register_fragment

import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.showSnackbar
import com.example.homework3.R
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegistrationViewModel by viewModels()
    override fun bind() {
        //...
    }

    override fun listeners() = with(binding) {
        registerButton.setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            if (email.isBlank() || password.isBlank()) {
                root.showSnackbar(getString(R.string.empty_input))
            } else if (email != getString(R.string.one_and_only_email)) {
                root.showSnackbar(getString(R.string.invalid_inputs))
            }
            viewModel.register(email, password)
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.isLoading.collect { isLoading ->
                        binding.registerButton.isEnabled = !isLoading
                    }
                }
                launch {
                    viewModel.errorMessage.collect { message ->
                        if (message != null) {
                            binding.root.showSnackbar(message)
                        }
                    }
                }
                launch {
                    viewModel.isSuccess.collect { isSuccess ->
                        if (isSuccess) {
                            binding.root.showSnackbar(getString(R.string.register_success))
                            findNavController().navigate(R.id.action_registerFragment_to_logInFragment)
                        }
                    }
                }
            }
        }
    }
}