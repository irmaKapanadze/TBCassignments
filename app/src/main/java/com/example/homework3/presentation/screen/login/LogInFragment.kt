package com.example.homework3.presentation.screen.login

import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework3.databinding.FragmentLogInBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.collectWithLifecycle
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.showSnackBar
import com.example.homework3.presentation.screen.login.model.LogInRequestUi
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private val logInViewModel: LogInViewModel by viewModels()
    override fun listeners() {
        with(binding) {
            emailInput.doAfterTextChanged {
                logInViewModel.onEvent(LogInEvent.OnEmailChanged(it.toString()))
            }
            passwordInput.doAfterTextChanged {
                logInViewModel.onEvent(LogInEvent.OnPasswordChanged(it.toString()))
            }
            loginButton.setOnClickListener {
                val email = emailInput.text.toString().trim()
                val password = passwordInput.text.toString().trim()
                logInViewModel.onEvent(LogInEvent.OnLogInClicked(LogInRequestUi(email, password)))
            }
            rememberMeButton.setOnCheckedChangeListener { _, isChecked ->
                logInViewModel.onEvent(
                    LogInEvent.OnRememberMeChanged(isChecked)
                )
            }
            registerButton.setOnClickListener {
                logInViewModel.onEvent(LogInEvent.OnRegisterClicked)
            }
        }
    }

    override fun observes() {
        collectWithLifecycle {
            with(binding) {
                launch {
                    logInViewModel.state.collect { state ->
                        progressBar.setVisible(state.isLoading)
                        loginButton.isEnabled = state.isLogInEnabled
                    }
                }
                launch {
                    logInViewModel.sideEffect.collect { effect ->
                        when (effect) {
                            is LogInSideEffect.NavigateToHome -> {
                                findNavController().navigate(LogInFragmentDirections.actionLogInFragmentToHomeFragment())
                            }

                            is LogInSideEffect.ShowError -> {
                                root.showSnackBar(effect.errorMessage)
                            }

                            is LogInSideEffect.NavigateToRegister -> {
                                findNavController().navigate(LogInFragmentDirections.actionLogInFragmentToRegisterFragment())
                            }
                        }
                    }
                }
            }
        }
    }
}