package com.example.homework3.presentation.user_info.user_info_input

import com.example.homework3.presentation.extensions.showSnackbar
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.databinding.FragmentUserInfoBinding
import com.example.homework3.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class UserInfoInputFragment :
    BaseFragment<FragmentUserInfoBinding>(FragmentUserInfoBinding::inflate) {
    private val viewModel: UserInfoInputViewmodel by viewModels()
    override fun bind() {
        //...
    }

    override fun listeners() = with(binding) {
        saveButton.setOnClickListener {
            val name = nameInput.text.toString()
            val lastName = lastNameInput.text.toString()
            val email = emailInput.text.toString()
            viewModel.onEvent(UiEvent.SaveButtonClicked(name, lastName, email))
        }
        readButton.setOnClickListener {
            viewModel.onEvent(UiEvent.ReadDataButtonClicked)
        }
    }

    override fun observes() {
        with(binding) {
            viewLifecycleOwner.lifecycleScope.launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.uiState.collect { state ->
                        saveButton.isEnabled = !state.isLoading
                        readButton.isEnabled = !state.isLoading
                    }
                }
            }

            viewLifecycleOwner.lifecycleScope.launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.sideEffect.collect { effect ->
                        when (effect) {
                            is UiSideEffects.ShowSnackBar -> {
                                root.showSnackbar(effect.message)
                            }

                            UiSideEffects.NavigateToDisplayScreen -> {
                                val action =
                                    UserInfoInputFragmentDirections.actionUserInfoInputFragmentToUserInfoDisplayFragment()
                                findNavController().navigate(action)
                            }
                        }
                    }
                }
            }
        }
    }
}