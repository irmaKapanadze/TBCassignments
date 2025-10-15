package com.example.homework3

import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityAddUserBinding
import android.content.Intent
import android.app.Activity
import android.view.View
class AddUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddUserBinding

    companion object {
        const val ADD_USER_STATUS = "ADD USER STATUS"
        const val ACTIVITY_KEY = "UPDATE"
        const val USER_DATA = "USER_DATA"
        const val REMOVE_USER_STATUS = "REMOVE_USER_STATUS"
    }


    private fun setUpUpdateListeners(user: Users) {
        with(binding) {
            addUserButton.setOnClickListener {
                val isSuccess = updateUser(user)
                if (isSuccess) {
                    val resultIntent = Intent().apply {
                        putExtra(ADD_USER_STATUS, true)
                        putExtra(ACTIVITY_KEY, "UPDATE")
                    }
                    setResult(Activity.RESULT_OK, resultIntent)
                    finish()
                }
            }

            removeUserButton.setOnClickListener {
                val isSuccess = removeUser(user)
                val resultIntent = Intent().apply {
                    putExtra(REMOVE_USER_STATUS, isSuccess)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }

    private fun setUpAddListeners() {
        with(binding) {
            addUserButton.setOnClickListener {
                val isSuccess=addUser()
                if(isSuccess){
                    val resultIntent=intent.apply{
                        putExtra(ADD_USER_STATUS,isSuccess)
                        putExtra(ACTIVITY_KEY, "UPDATE")
                    }
                    setResult(RESULT_OK,resultIntent)
                    finish()
                }
            }
            removeUserButton.setOnClickListener {
                val isSuccess=removeUser(intent.getParcelableExtra<Users>(USER_DATA)!!)
                val resultIntent=intent.apply{
                    putExtra(REMOVE_USER_STATUS,isSuccess)
                }
                setResult(RESULT_OK,resultIntent)
                finish()
            }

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val mode = intent.getStringExtra(ACTIVITY_KEY) ?: "ADD"
        if (mode == "UPDATE") {
            val user = intent.getParcelableExtra<Users>(USER_DATA)
            user?.let { user ->
                with(binding) {
                    firstName.setText(user.name)
                    lastName.setText(user.lastName)
                    age.setText(user.age.toString())
                    email.setText(user.email)
                    addUserButton.text = getString(R.string.update_user_button)
                    binding.email.isEnabled = false
                    removeUserButton.visibility = View.VISIBLE
                    setUpUpdateListeners(user)
                }
            }
        } else{with(binding) {
            setUpAddListeners()
            addUserButton.text=getString(R.string.add_user)
            removeUserButton.visibility = View.GONE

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
            val newUser = Users(
                name = name, lastName = lastName, age = age, email = email
            )
            DataManager.userList.add(newUser)
            DataManager.active_count++
            binding.root.showSnackBar(getString(R.string.user_added_successfully))
            clearInput()
        }
        return true
    }

    fun removeUser(userToUpdate:Users):Boolean{
        val email = userToUpdate.email
        val userToRemove = DataManager.userList.any { user ->
            user.email.equals(email, true)
        }
        val removeToUser=DataManager.userList.find{ user ->
            user.email.equals(email, true)
        }
        if(removeToUser!=null){
            DataManager.userList.remove(removeToUser)
            DataManager.active_count--
            DataManager.removed_count++
            binding.root.showSnackBar(getString(R.string.removed))
            clearInput()
            return true
        }
        return false
    }

    fun updateUser(userToUpdate: Users): Boolean {
        val newName = binding.firstName.text.toString().trim()
        val newLastName = binding.lastName.text.toString().trim()
        val newAgeString = binding.age.text.toString().trim()
        val oldEmail = userToUpdate.email
        val newAge = newAgeString.toIntOrNull()
        if (newName.isEmpty() || newLastName.isEmpty()||newAge==null) {
            binding.root.showSnackBar(getString(R.string.empty_error))
            return false
        }
        if ( newAge <= 0) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            return false
        }
        val index=DataManager.userList.indexOfFirst{
                user->user.email.equals(oldEmail,true)
        }
        val updatedUser=DataManager.userList[index].copy(
            name=newName,
            lastName=newLastName,
            age=newAge
        )
        DataManager.userList[index]=updatedUser
        binding.root.showSnackBar(getString(R.string.update_success))
        clearInput()
        return true
    }
}