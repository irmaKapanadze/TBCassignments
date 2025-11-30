package com.example.homework3.presentation.authentication.profile_info_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.databinding.FragmentProfileInfoBinding
import com.example.homework3.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileInfoFragment :
    BaseFragment<FragmentProfileInfoBinding>(FragmentProfileInfoBinding::inflate) {

    private val viewModel: ProfileInfoViewModel by viewModels()

    override fun bind() {
        //...
    }

    override fun listeners()=with(binding){
        logOutButton.setOnClickListener {
            viewModel.onEvent(ProfileInfoEvent.OnLogoutClicked)
        }
        backButton.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.onEach { state ->
                binding.email.text = state.userEmail
            }.launchIn(this)
            viewModel.uiEvent.onEach { event ->
                when (event) {
                    is ProfileSideEffect.NavigateToLogin -> {
                        findNavController().navigate(R.id.action_profileInfoFragment_to_logInFragment2)
                    }
                }
            }.launchIn(this)
        }
    }
}
