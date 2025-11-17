package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.lifecycle.lifecycleScope
import com.example.homework3.presentation.common.BaseFragment
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.databinding.FragmentLogInBinding
import kotlinx.coroutines.launch
import com.example.homework3.presentation.extensions.showSnackbar
import androidx.fragment.app.setFragmentResultListener
import com.example.homework3.data.auth.storage.AuthDataStore
import androidx.fragment.app.viewModels
import com.example.homework3.data.network.AuthRepository
import com.example.homework3.App
import kotlinx.coroutines.flow.firstOrNull

class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {

    private val viewModel: LogInViewModel by viewModels {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(LogInViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return LogInViewModel(AuthRepository(App.retrofitClient.authService, AuthDataStore(requireContext()))) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    override fun bind() {
        // binding initialization
    }

    override fun listeners() = with(binding) {
        loginButton.setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()

            if (email.isBlank() || password.isBlank()) {
                root.showSnackbar("Email or password cannot be empty")
                return@setOnClickListener
            }
            val rememberMe=rememberMeButton.isChecked

            viewModel.login(email, password,rememberMe)
        }

        registerButton.setOnClickListener {
            findNavController().navigate(R.id.action_logInFragment2_to_registerFragment2)
        }
    }

    override fun observes() {
        // Observe login events
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.loginEvent.collect { result ->
                when (result) {
                    is LogInViewModel.LoginResult.Loading -> {
                        // show loading if needed
                    }

                    is LogInViewModel.LoginResult.Success -> {
                        binding.root.showSnackbar("Login successful")
                    }

                    is LogInViewModel.LoginResult.Error -> {
                        binding.root.showSnackbar(result.message)
                    }
                }
            }
        }

        // Observe navigation to Home
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.navigateToHome.collect {
                findNavController().navigate(R.id.action_logInFragment2_to_homePageFragment2)
            }
        }

        // Fragment Result from registration
        setFragmentResultListener("register_result") { _, bundle ->
            val email = bundle.getString("email")
            val password = bundle.getString("password")
            binding.emailInput.setText(email)
            binding.passwordInput.setText(password)
        }
    }
}
