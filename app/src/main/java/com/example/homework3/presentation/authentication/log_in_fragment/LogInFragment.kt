package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.core.view.isVisible
import androidx.fragment.app.setFragmentResultListener
import androidx.lifecycle.lifecycleScope
import com.example.homework3.presentation.common.BaseFragment
import androidx.navigation.fragment.findNavController
import com.example.homework3.databinding.FragmentLogInBinding
import kotlinx.coroutines.launch
import com.example.homework3.presentation.extensions.showSnackbar
import androidx.fragment.app.viewModels
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import dagger.hilt.android.AndroidEntryPoint
import com.example.homework3.R

@AndroidEntryPoint
class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private val viewModel: LogInViewModel by viewModels()

    override fun bind() {
        setFragmentResultListener("register_result") { _, bundle ->
            val email = bundle.getString("email")
            val password = bundle.getString("password")
            binding.emailInput.setText(email)
            binding.passwordInput.setText(password)
        }
    }

    override fun listeners() = with(binding) {
        loginButton.setOnClickListener {
            if (emailInput.text.toString().isEmpty() || passwordInput.text.toString().isEmpty()) {
                root.showSnackbar(getString(R.string.invalid_inputs))
            } else {
                viewModel.onEvent(
                    LogInEvent.LogIn(
                        emailInput.text.toString(),
                        passwordInput.text.toString(),
                        rememberMeButton.isChecked
                    )
                )
            }
        }

        registerButton.setOnClickListener {
            findNavController().navigate(
                LogInFragmentDirections.actionLogInFragment2ToRegisterFragment2()
            )
        }
    }

    override fun observes() {
        with(binding) {
            viewLifecycleOwner.lifecycleScope.launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    launch {
                        viewModel.loginState.collect { state ->
                            progressBar.isVisible = state.isLoading
                            loginButton.isEnabled = !state.isLoading
                        }
                    }
                    launch {
                        viewModel.sideEffect.collect { sideEffect ->
                            when (sideEffect) {
                                is LogInSideEffect.NavigateToHome -> {
                                    findNavController().navigate(
                                        LogInFragmentDirections.actionLogInFragment2ToUsersFragment2()
                                    )
                                }
                                is LogInSideEffect.ShowError -> {
                                    root.showSnackbar(sideEffect.message)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}