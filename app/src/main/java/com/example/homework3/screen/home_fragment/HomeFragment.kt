package com.example.homework3.screen.home_fragment

import android.util.Patterns
import androidx.navigation.fragment.findNavController
import com.example.homework3.manager.DataManager
import com.example.homework3.R
import com.example.homework3.databinding.FragmentHomeBinding
import com.example.homework3.extensions.showSnackBar
import com.example.homework3.common.BaseFragment

class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private fun updateResultView() {
        with(binding) {
            activeUsersNumber.text = getString(
                R.string.active_count, DataManager.active_count.toString()
            )
            removedUsersNumber.text = getString(
                R.string.removed_count,
                DataManager.removed_count.toString()
            )
            when (DataManager.lastOperationSuccess) {
                true -> {
                    result.text = getString(R.string.success)
                    result.setTextColor(requireContext().getColor(R.color.green))
                }

                false -> {
                    result.text = getString(R.string.error)
                    result.setTextColor(requireContext().getColor(R.color.red))
                }

                null -> {
                    result.text = ""
                }
            }
        }
    }

    override fun listeners() {
        with(binding) {
            addUserButton.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToAddUserFragment()
                findNavController().navigate(action)
            }
            removeUserButton.setOnClickListener {
                if (removeUser()) {
                    DataManager.lastOperationSuccess = true
                    updateResultView()
                    clearInput()
                } else {
                    clearInput()
                    DataManager.lastOperationSuccess = false
                    updateResultView()
                    DataManager.lastOperationSuccess = false
                }
            }
            userList.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToUserListFragment()
                findNavController().navigate(action)
            }
        }
    }

    override fun bind() {
        updateResultView()
    }

    override fun onResume() {
        super.onResume()
        updateResultView()
    }

    private fun removeUser(): Boolean {
        with(binding) {
            val email = email.text.toString().trim()
            if (email.isEmpty()) {
                root.showSnackBar(getString(R.string.email_empty))
                return false
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                root.showSnackBar(getString(R.string.invalid_error))
                return false
            }
            DataManager.userList.find {
                it.email.equals(email, true)
            }?.also { userToRemove ->
                DataManager.userList.remove(userToRemove)
                DataManager.removed_count++
                DataManager.active_count--
            } ?: run {
                root.showSnackBar(getString(R.string.remove_error))
                return false
            }
            root.showSnackBar(getString(R.string.removed))
        }
        clearInput()
        return true
    }

    override fun clearInput() {
        binding.email.text?.clear()
    }
}