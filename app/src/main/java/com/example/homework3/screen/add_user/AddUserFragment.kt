package com.example.homework3.screen.add_user

import android.util.Patterns
import android.view.View
import androidx.navigation.fragment.findNavController
import com.example.homework3.manager.DataManager
import com.example.homework3.R
import com.example.homework3.screen.users.Users
import com.example.homework3.databinding.FragmentAddUserBinding
import com.example.homework3.extensions.showSnackBar
import com.example.homework3.common.BaseFragment
import androidx.navigation.fragment.navArgs

class AddUserFragment : BaseFragment<FragmentAddUserBinding>(
    FragmentAddUserBinding::inflate
) {
    private val args: AddUserFragmentArgs by navArgs()
    override fun listeners() {
        with(binding) {
            addUserButton.setOnClickListener {
                if (args.isUpdateMode) {
                    args.userToUpdate?.let {
                        if (updateUser(it)) {
                            DataManager.lastOperationSuccess = true
                            findNavController().navigate(AddUserFragmentDirections.actionAddUserFragmentToHomeFragment())
                        } else {
                            DataManager.lastOperationSuccess = false
                        }
                    }
                } else if (addUser()) {
                    DataManager.lastOperationSuccess = true
                    findNavController().popBackStack()
                } else {
                    DataManager.lastOperationSuccess = false
                }
            }
            removeUserButton.setOnClickListener {
                if (removeUser(args.userToUpdate!!)) {
                    DataManager.lastOperationSuccess = true
                    findNavController().navigate(AddUserFragmentDirections.actionAddUserFragmentToHomeFragment())
                } else {
                    DataManager.lastOperationSuccess = false
                }
            }
        }
    }

    override fun bind() {
        setUpMode()
    }

    private fun setUpMode() {
        val isUpdateMode = args.isUpdateMode
        with(binding) {
            if (isUpdateMode) {
                addUserButton.text = getString(R.string.update_user)
                title.text = getString(R.string.update_user)
                removeUserButton.visibility = View.VISIBLE
                args.userToUpdate?.let {
                    firstName.setText(it.name)
                    lastName.setText(it.lastName)
                    age.setText(it.age.toString())
                    email.setText(it.email)
                    email.isEnabled = true
                }
            }
        }

    }

    private fun addUser(): Boolean {
        with(binding) {
            val name = firstName.text.toString().trim()
            val lastName = lastName.text.toString().trim()
            val ageString = age.text.toString().trim()
            val age = ageString.toIntOrNull()
            val email = email.text.toString().trim()
            if (name.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                root.showSnackBar(getString(R.string.empty_error))
                return false
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || age == null || age <= 0) {
                root.showSnackBar(getString(R.string.invalid_error))
                return false
            }
            val userExists = DataManager.userList.any { user ->
                user.email.equals(email, ignoreCase = true)
            }
            if (userExists) {
                root.showSnackBar(getString(R.string.user_not_added))
                return false
            } else {
                Users(
                    name = name, lastName = lastName, age = age, email = email
                ).also { newUser ->
                    DataManager.userList.add(newUser)
                    DataManager.active_count++
                }
            }
            root.showSnackBar(getString(R.string.user_added_successfully))
        }
        clearInput()
        return true
    }

    private fun updateUser(userToUpdate: Users): Boolean {
        with(binding) {
            val newName = firstName.text.toString().trim()
            val newLastName = lastName.text.toString().trim()
            val newAgeString = age.text.toString().trim()
            val oldEmail = userToUpdate.email
            val newAge = newAgeString.toIntOrNull()
            if (newName.isEmpty() || newLastName.isEmpty()) {
                root.showSnackBar(getString(R.string.empty_error))
                return false
            }
            if (newAge == null || newAge <= 0) {
                root.showSnackBar(getString(R.string.invalid_error))
                return false
            }
            val index = DataManager.userList.indexOfFirst { user ->
                user.email.equals(oldEmail, true)
            }
            val updatedUser = DataManager.userList[index].copy(
                name = newName, lastName = newLastName, age = newAge
            )
            DataManager.userList[index] = updatedUser
            root.showSnackBar(getString(R.string.update_success))
        }
        clearInput()
        return true
    }

    private fun removeUser(userToUpdate: Users): Boolean {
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

    override fun clearInput() {
        with(binding) {
            firstName.text?.clear()
            lastName.text?.clear()
            age.text?.clear()
            email.text?.clear()
        }
    }
}