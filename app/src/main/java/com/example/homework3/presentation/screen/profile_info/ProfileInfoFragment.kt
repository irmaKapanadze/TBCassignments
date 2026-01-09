package com.example.homework3.presentation.screen.profile_info

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.databinding.FragmentProfileInfoBinding
import com.example.homework3.domain.datastore.PreferencesKey
import com.example.homework3.domain.use_case.datastore.GetPreferencesUseCase
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.collectWithLifecycle
import com.example.homework3.presentation.extensions.showSnackBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ProfileInfoFragment:
    BaseFragment<FragmentProfileInfoBinding>(FragmentProfileInfoBinding::inflate) {

    private val viewModel: ProfileInfoViewModel by viewModels()
    override fun listeners() {
        with(binding) {
            backButton.setOnClickListener {
                viewModel.onEvent(ProfileInfoEvent.OnBackClicked)
            }

            logOutButton.setOnClickListener {
                viewModel.onEvent(ProfileInfoEvent.LogOut)
            }
        }
    }

    override fun observes() {
        with(binding) {
            collectWithLifecycle {
                viewModel.state.collect { state ->
                    email.text = state.email
                }
            }
            collectWithLifecycle {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        ProfileInfoSideEffect.NavigateBack -> {
                            findNavController().navigate(
                                ProfileInfoFragmentDirections
                                    .actionProfileInfoFragmentToHomeFragment())
                        }

                        ProfileInfoSideEffect.NavigateToLogIn -> {
                            findNavController().navigate(
                                ProfileInfoFragmentDirections
                                    .actionProfileInfoFragmentToLogInFragment()
                            )
                        }

                        is ProfileInfoSideEffect.ShowError -> {
                            root.showSnackBar(effect.message)
                        }
                    }
                }
            }
        }
    }
}