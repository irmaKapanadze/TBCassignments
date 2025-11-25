package com.example.homework3.presentation.authentication.register_fragment

import android.os.Bundle
import androidx.core.view.isVisible
import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.presentation.common.BaseFragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework3.presentation.extensions.showSnackbar
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.findNavController
import com.example.homework3.R

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegistrationViewModel by viewModels()
    override fun bind() {
        //...
    }

    override fun listeners() = with(binding) {
        registerButton.setOnClickListener {
            val password1 = passwordInput.text.toString()
            val password2 = passwordInput2.text.toString()
            val email = emailInput.text.toString()
            if (password1 != password2 || email == "" || password1 == "") {
                root.showSnackbar(getString(R.string.register_fail))
            } else {
                viewModel.onEvent(
                    RegisterEvent.Register(
                        emailInput.text.toString(),
                        passwordInput.text.toString()
                    )
                )
            }
        }
        backButton.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun observes() {
        with(binding) {
            viewLifecycleOwner.lifecycleScope.launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    launch {
                        viewModel.state.collect { state ->
                            registerButton.isEnabled = !state.isLoading
                            progressBar.isVisible = state.isLoading
                        }
                    }
                    launch {
                        viewModel.sideEffect.collect { sideEffect ->
                            when (sideEffect) {
                                is RegisterSideEffect.NavigateToLogIn -> {
                                    val result = Bundle().apply {
                                        putString("email", sideEffect.email)
                                        putString("password", sideEffect.password)
                                    }
                                    setFragmentResult("register_result", result)
                                    findNavController().navigateUp()
                                }

                                is RegisterSideEffect.ShowError -> {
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