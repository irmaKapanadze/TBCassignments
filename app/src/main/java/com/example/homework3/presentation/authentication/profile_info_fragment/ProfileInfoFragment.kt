package com.example.homework3.presentation.authentication.profile_info_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework3.App
import com.example.homework3.R
import com.example.homework3.data.auth.storage.AuthDataStore
import com.example.homework3.data.network.AuthRepository
import com.example.homework3.databinding.FragmentProfileInfoBinding
import com.example.homework3.presentation.common.BaseFragment
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class ProfileInfoFragment :
    BaseFragment<FragmentProfileInfoBinding>(FragmentProfileInfoBinding::inflate) {

    private val viewModel: ProfileInfoViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(ProfileInfoViewModel::class.java)) {
                    val authDataStore = AuthDataStore(requireContext())
                    val authRepository =
                        AuthRepository(App.retrofitClient.authService, authDataStore)
                    @Suppress("UNCHECKED_CAST")
                    return ProfileInfoViewModel(authRepository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    override fun bind() {
        viewModel.loadEmail()
    }

    override fun listeners() {
        binding.logOutButton.setOnClickListener {
            viewModel.onLogoutClicked()
        }
    }

    override fun observes() {
        viewModel.logoutEvent.onEach {
            val navOptions = androidx.navigation.NavOptions.Builder()
                .setPopUpTo(R.id.nav_graph, true)
                .build()
            findNavController().navigate(R.id.logInFragment2, null, navOptions)
        }.launchIn(viewLifecycleOwner.lifecycleScope)
        viewModel.emailFlow.onEach { email ->
            binding.email.text = (email ?: "Email not found")
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }
}
