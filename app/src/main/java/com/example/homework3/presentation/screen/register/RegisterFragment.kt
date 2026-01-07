package com.example.homework3.presentation.screen.register

import android.util.Log
import androidx.fragment.app.viewModels
import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.collectWithLifecycle
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.showSnackBar
import com.example.homework3.presentation.screen.register.model.RegisterRequestUi
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val registerViewModel: RegisterViewModel by viewModels()
    override fun listeners() {
        with(binding) {
            registerButton.setOnClickListener {
                val email = emailInput.text.toString().trim()
                val username = usernameInput.text.toString().trim()
                val password1 = passwordInput.text.toString().trim()
                val password2 = passwordInput2.text.toString().trim()
                Log.d("RegisterFragment", "email=${email}, password=${password1}")
                registerViewModel.onEvent(
                    RegisterEvent.OnRegisterClicked(
                        RegisterRequestUi(
                            email,
                            username,
                            password1,
                            password2
                        )
                    )
                )
            }
            backButton.setOnClickListener {
                registerViewModel.onEvent(RegisterEvent.OnBackClicked)
            }
        }
    }

    override fun observes() {
        collectWithLifecycle {
            with(binding) {
                launch {
                    registerViewModel.state.collect { state ->
                        progressBar.setVisible(state.isLoading)
                    }
                }

                launch {
                    registerViewModel.sideEffect.collect { effect ->
                        when (effect) {
                            RegisterSideEffect.NavigateToLogIn -> {
                                // navigation to login
                            }

                            RegisterSideEffect.NavigateBack -> {
                                // popBackStack()
                            }

                            is RegisterSideEffect.ShowError -> {
                                root.showSnackBar(effect.errorMessage)
                            }
                        }
                    }
                }
            }
        }
    }
}