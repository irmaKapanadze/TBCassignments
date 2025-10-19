package com.example.homework3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.homework3.databinding.FragmentAddUserBinding
import androidx.navigation.fragment.navArgs
import android.util.Patterns
import androidx.navigation.fragment.findNavController

class AddUserFragment : Fragment(R.layout.fragment_add_user) {
    private var _binding: FragmentAddUserBinding? = null
    private val binding get() = _binding!!
    private val args: AddUserFragmentArgs by navArgs()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    private fun listeners() {
        with(binding) {
            addUserButton.setOnClickListener {
                if (args.isUpdateMode) {
                    args.userToUpdate?.let { user ->
                        if (updateUser(user)) {
                            findNavController().previousBackStackEntry?.savedStateHandle?.set(
                                "userUpdatedResult",
                                true
                            )
                            findNavController().popBackStack()
                        }
                    }
                } else {
                    if (addUser()) {
                        findNavController().previousBackStackEntry?.savedStateHandle?.set(
                            "userAddedResult",
                            true
                        )
                        findNavController().popBackStack()
                    }
                }
            }
            removeUserButton.setOnClickListener {
                if (removeUser(args.userToUpdate!!)) {
                    findNavController().previousBackStackEntry?.savedStateHandle?.set(
                        "userRemovedResult",
                        true
                    )
                    findNavController().popBackStack()
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listeners()
        setUpMode()
    }

    private fun setUpMode() {
        if (args.isUpdateMode) {
            with(binding) {
                addUserButton.text = getString(R.string.update_user_button)
                removeUserButton.visibility = View.VISIBLE
                args.userToUpdate?.let { user ->
                    firstName.setText(user.name)
                    lastName.setText(user.lastName)
                    age.setText(user.age.toString())
                    email.setText(user.email)
                    email.isEnabled = false
                }
            }
        }
    }

    fun addUser(): Boolean {
        val name = binding.firstName.text.toString().trim()
        val lastName = binding.lastName.text.toString().trim()
        val ageString = binding.age.text.toString().trim()
        val age = ageString.toIntOrNull()
        val email = binding.email.text.toString().trim()
        if (name.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.empty_error))
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || age == null || age <= 0) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            return false
        }
        val userExists = DataManager.userList.any { user ->
            user.email.equals(email, ignoreCase = true)
        }
        if (userExists) {
            binding.root.showSnackBar(getString(R.string.user_not_added))
            return false
        } else {
            Users(
                name = name, lastName = lastName, age = age, email = email
            ).also { newUser ->
                DataManager.userList.add(newUser)
                DataManager.active_count++
            }
        }
        binding.root.showSnackBar(getString(R.string.user_added_successfully))
        clearInput()
        return true
    }

    fun removeUser(userToUpdate: Users): Boolean {
        val email = userToUpdate.email
        DataManager.userList.find { user ->
            user.email.equals(email, true)
        }?.let { userToRemove ->
            DataManager.userList.remove(userToRemove)
            DataManager.active_count--
            DataManager.removed_count++
            binding.root.showSnackBar(getString(R.string.removed))
            clearInput()
            return true
        }
        binding.root.showSnackBar(getString(R.string.remove_error))
        return false
    }

    fun updateUser(userToUpdate: Users): Boolean {
        val newName = binding.firstName.text.toString().trim()
        val newLastName = binding.lastName.text.toString().trim()
        val newAgeString = binding.age.text.toString().trim()
        val oldEmail = userToUpdate.email
        val newAge = newAgeString.toIntOrNull()
        if (newName.isEmpty() || newLastName.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.empty_error))
            return false
        }
        if (newAge == null || newAge <= 0) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            return false
        }
        val index = DataManager.userList.indexOfFirst { user ->
            user.email.equals(oldEmail, true)
        }
        val updatedUser = DataManager.userList[index].copy(
            name = newName,
            lastName = newLastName,
            age = newAge
        )
        DataManager.userList[index] = updatedUser
        binding.root.showSnackBar(getString(R.string.update_success))
        clearInput()
        return true
    }

    fun clearInput() {
        with(binding) {
            firstName.text?.clear()
            lastName.text?.clear()
            age.text?.clear()
            email.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
