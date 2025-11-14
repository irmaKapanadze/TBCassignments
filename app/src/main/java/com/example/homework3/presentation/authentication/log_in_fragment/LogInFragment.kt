package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.lifecycle.lifecycleScope
import com.example.homework3.presentation.common.BaseFragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.databinding.FragmentLogInBinding
import kotlinx.coroutines.launch
import androidx.fragment.app.viewModels
import com.example.homework3.presentation.extensions.showSnackbar

class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private val viewModel: LogInViewModel by viewModels()
    override fun bind() {
        //....
    }

    override fun listeners() {
        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()

            if (email.isBlank() || password.isBlank()) {
                binding.root.showSnackbar(getString(R.string.empty_input))
                return@setOnClickListener
            }
            viewModel.login(email, password)
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.isLoading.collect { isLoading ->
                        binding.loginButton.isEnabled = !isLoading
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
                       if(isSuccess){
                            binding.root.showSnackbar(getString(R.string.log_in_success))
                            findNavController().navigate(R.id.action_logInFragment_to_homePageFragment)
                        }
                    }
                }
            }
        }

    }
}