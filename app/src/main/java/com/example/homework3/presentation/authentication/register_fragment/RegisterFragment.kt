package com.example.homework3.presentation.authentication.register_fragment

import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.showSnackbar
import com.example.homework3.R
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.launchIn
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.findNavController
import androidx.core.os.bundleOf
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.onEach

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel: RegistrationViewModel by viewModels {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(RegistrationViewModel::class.java)) {
                    val authDataStore = AuthDataStore(requireContext())
                    val registerRepository = com.example.homework3.data.network.RegisterRepository(authDataStore)

                    @Suppress("UNCHECKED_CAST")
                    return RegistrationViewModel(registerRepository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    override fun bind() {
        // ..
    }

    override fun listeners() = with(binding) {
        registerButton.setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            val repeatPassword = passwordInput2.text.toString()
            viewModel.register(email, password, repeatPassword)
        }

        backButton.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun observes() {
        viewModel.registerEvent.onEach { result ->
            when (result) {
                is RegistrationViewModel.RegisterResultState.Loading -> {
                    //...
                }
                is RegistrationViewModel.RegisterResultState.Success -> {
                    setFragmentResult(
                        "register_result",
                        bundleOf(
                            "email" to result.email,
                            "password" to binding.passwordInput.text.toString()
                        )
                    )
                    findNavController().navigate(R.id.action_registerFragment2_to_logInFragment2)
                }
                is RegistrationViewModel.RegisterResultState.Error -> {
                    binding.root.showSnackbar(result.message)
                }
            }
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }
}