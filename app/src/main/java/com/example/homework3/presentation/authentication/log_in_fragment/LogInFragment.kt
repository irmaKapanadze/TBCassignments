package com.example.homework3.presentation.authentication.log_in_fragment


import androidx.fragment.app.setFragmentResultListener
import androidx.lifecycle.lifecycleScope
import com.example.homework3.presentation.common.BaseFragment
import androidx.navigation.fragment.findNavController
import com.example.homework3.databinding.FragmentLogInBinding
import kotlinx.coroutines.launch
import com.example.homework3.presentation.extensions.showSnackbar
import com.example.homework3.data.auth.storage.AuthDataStore
import androidx.fragment.app.viewModels
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework3.data.network.AuthRepository
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homework3.App
import com.example.homework3.data.network.LogInSideEffect
import com.example.homework3.data.network.AuthEvent

class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private val viewModel: LogInViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val authDataStore = AuthDataStore(requireContext())
                val authService = App.retrofitClient.authService
                val authRepository = AuthRepository(authService, authDataStore)
                return LogInViewModel(authRepository) as T
            }
        }
    }

    override fun bind() {
        setFragmentResultListener("register_result") { _, bundle ->
            val email = bundle.getString("email")
            val password = bundle.getString("password")
            binding.emailInput.setText(email)
            binding.passwordInput.setText(password)
        }
    }


    override fun listeners() {
        binding.loginButton.setOnClickListener {
            viewModel.onEvent(
                AuthEvent.LogIn(
                    binding.emailInput.text.toString(),
                    binding.passwordInput.text.toString()
                )
            )
        }

        binding.registerButton.setOnClickListener {
            findNavController().navigate(LogInFragmentDirections.actionLogInFragment2ToRegisterFragment2())
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { sideEffect ->
                    when (sideEffect) {
                        LogInSideEffect.NavigateToHome ->
                            findNavController().navigate(LogInFragmentDirections.actionLogInFragment2ToHomePageFragment2())

                        is LogInSideEffect.ShowError ->
                            binding.root.showSnackbar(sideEffect.message)
                    }
                }
            }
        }
    }
}

