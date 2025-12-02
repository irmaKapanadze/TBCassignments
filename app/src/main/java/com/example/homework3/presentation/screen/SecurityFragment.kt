package com.example.homework3.presentation.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.homework3.databinding.FragmentSecurityBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.screen.models.KeypadTypes
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import com.example.homework3.R

class SecurityFragment : BaseFragment<FragmentSecurityBinding>(FragmentSecurityBinding::inflate) {
    private val viewModel: SecurityViewModel by viewModels()
    private val keypadAdapter by lazy {
        KeypadAdapter { item ->
            when (item.type) {
                KeypadTypes.DIGIT -> viewModel.onDigitClicked(item.digit!!)
                KeypadTypes.SYMBOL -> {
                    when (item.id) {
                        11 -> viewModel.onDeleteClicked()
                        10 -> {}
                    }
                }
            }
            val success = viewModel.checkPasscode()
            if (success) {
                Snackbar.make(binding.root, R.string.success, Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun bind() {
        with(binding) {
            keyboardRecycler.adapter = keypadAdapter
            keyboardRecycler.layoutManager = GridLayoutManager(requireContext(), 3)
        }
    }

    override fun observes() {
        with(binding) {
            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.lifecycle.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                    launch {
                        viewModel.enteredPasscode.collect { passcode ->
                            val dots =
                                listOf(
                                    passcodeItem1,
                                    passcodeItem2,
                                    passcodeItem3,
                                    passcodeItem4
                                )
                            dots.forEachIndexed { index, dot ->
                                dot.isSelected = index < passcode.length
                            }
                        }
                    }
                    launch {
                        viewModel.keypadItems.collect { items ->
                            keypadAdapter.submitList(items)
                        }
                    }

                }
            }
        }
    }
}