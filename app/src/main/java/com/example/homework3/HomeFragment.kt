package com.example.homework3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.homework3.databinding.FragmentHomeBinding
import android.util.Patterns
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    private fun updateResultView(isSuccess: Boolean) {
        with(binding.result) {
            updateCountView()
            if (isSuccess) {
                text = getString(R.string.success)
                setTextColor(requireContext().getColor(R.color.green))
            } else {
                text = getString(R.string.error)
                setTextColor(requireContext().getColor(R.color.red))
            }
        }
    }

    private fun setUpResultListeners() {
        val navController = findNavController()
        val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle
        savedStateHandle?.getLiveData<Boolean>("userAddedResult")
            ?.observe(viewLifecycleOwner) { isAdded ->
                updateResultView(isAdded)
                savedStateHandle.remove<Boolean>("userAddedResult")
            }
        savedStateHandle?.getLiveData<Boolean>("userUpdatedResult")
            ?.observe(viewLifecycleOwner) { isUpdated ->
                updateResultView(isUpdated)
                savedStateHandle.remove<Boolean>("userUpdatedResult")
            }
        savedStateHandle?.getLiveData<Boolean>("userRemovedResult")
            ?.observe(viewLifecycleOwner) { isRemoved ->
                updateResultView(isRemoved)
                savedStateHandle.remove<Boolean>("userRemovedResult")
            }
    }

    private fun setUpClickListeners() {
        with(binding) {
            addUserButton.setOnClickListener {
                val action = HomeFragmentDirections.actionHomeFragmentToAddUserFragment()
                findNavController().navigate(action)
            }
            updateUserButton.setOnClickListener {
                if (DataManager.userList.isEmpty()) {
                    root.showSnackBar(getString(R.string.update_error))
                    result.text = getString(R.string.error)
                    result.setTextColor(requireContext().getColor(R.color.red))
                } else {
                    val randomUser = DataManager.userList.random()
                    val action = HomeFragmentDirections.actionHomeFragmentToAddUserFragment(
                        userToUpdate = randomUser,
                        isUpdateMode = true
                    )
                    findNavController().navigate(action)
                }
            }
            removeUserButton.setOnClickListener {
                if (removeUser()) {
                    updateCountView()
                    clearInput()
                    root.showSnackBar(getString(R.string.removed))
                    result.text = getString(R.string.success)
                    result.setTextColor(requireContext().getColor(R.color.green))
                } else {
                    result.text = getString(R.string.error)
                    result.setTextColor(requireContext().getColor(R.color.red))
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpClickListeners()
        updateCountView()
        setUpResultListeners()
    }

    private fun updateCountView() {
        with(binding) {
            activeUsersNumber.text = getString(
                R.string.active_count,
                DataManager.active_count.toString()
            )
            removedUsersNumber.text = getString(
                R.string.removed_count,
                DataManager.removed_count.toString()
            )
        }
    }

    fun clearInput() {
        with(binding) {
            firstName.text?.clear()
            lastName.text?.clear()
            age.text?.clear()
            email.text?.clear()
        }
    }

    fun removeUser(): Boolean {
        val email = binding.email.text.toString().trim()
        if (email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.email_empty))
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            return false
        }
        val userToRemove = DataManager.userList.find {
            it.email.equals(email, true)
        }?.let { userToRemove ->
            DataManager.userList.remove(userToRemove)
            DataManager.removed_count++
            DataManager.active_count--
        } ?: run {
            binding.root.showSnackBar(getString(R.string.remove_error))
            return false
        }
        binding.root.showSnackBar(getString(R.string.removed))
        clearInput()
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}