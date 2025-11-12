package com.example.homework3.authentication.log_in_fragment

import com.example.homework3.databinding.FragmentLogInBinding
import com.example.homework3.base.BaseFragment
import com.example.homework3.extensions.showSnackbar
import com.example.homework3.authentication.AuthenticationViewModel
import com.example.homework3.AuthRepository
import com.example.homework3.AuthViewModelFactory
import androidx.lifecycle.ViewModelProvider
import com.example.homework3.RetrofitInstance


class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {
    private lateinit var viewModel: AuthenticationViewModel

    override fun bind() {
        val repository = AuthRepository(RetrofitInstance.api)
        val factory = AuthViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AuthenticationViewModel::class.java]
    }

    override fun observes() {
        viewModel.loginResponse.observe(viewLifecycleOwner) { response ->
            if (response.isSuccessful) {
                binding.root.showSnackbar("Login successful! Token: ${response.body()?.token}")
            } else {
                binding.root.showSnackbar("Login failed: ${response.code()}")
            }
        }
    }

    override fun listeners() {
        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                binding.root.showSnackbar("Fields cannot be empty!")
                return@setOnClickListener
            }

            viewModel.login(email, password)
        }
    }
}