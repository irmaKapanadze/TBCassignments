package com.example.homework3.authentication.register_fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.extensions.showSnackbar
import com.example.homework3.AuthRepository
import com.example.homework3.AuthViewModelFactory
import com.example.homework3.R
import com.example.homework3.RetrofitInstance
import com.example.homework3.authentication.AuthenticationViewModel

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private lateinit var viewModel: AuthenticationViewModel

    override fun bind() {
        val repository = AuthRepository(RetrofitInstance.api)
        val factory = AuthViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AuthenticationViewModel::class.java]
    }

    override fun observes() {
        viewModel.registerResponse.observe(viewLifecycleOwner) { response ->
            if (response.isSuccessful) {
                val token = response.body()?.token ?: getString(R.string.no_token)
                binding.root.showSnackbar(getString(R.string.register_success))
                findNavController().navigate(R.id.action_registerFragment_to_logInFragment)
            } else {
                val errorMsg = response.errorBody()?.string()
                binding.root.showSnackbar(getString(R.string.register_fail,response.code(),errorMsg))
            }
        }
    }

    override fun listeners()=with(binding) {
        registerButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val username=usernameInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            if(email.isEmpty()||email!=getString(R.string.one_and_only_email)||password.isEmpty()||username.isEmpty()){
                binding.root.showSnackbar(getString(R.string.invalid_inputs))
                return@setOnClickListener
            } else {
                viewModel.register(email, password)
                findNavController().navigate(R.id.action_registerFragment_to_logInFragment)
            }
        }
    }
}