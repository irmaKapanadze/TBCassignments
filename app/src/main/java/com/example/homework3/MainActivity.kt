package com.example.homework3

import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.app.Activity
import androidx.activity.result.contract.ActivityResultContracts
import android.content.Intent


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val addUserLauncher=registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val isSuccess = data?.getBooleanExtra(AddUserActivity.ADD_USER_STATUS, false)
                ?: false
            val isRemoveSuccess=data?.getBooleanExtra(AddUserActivity.REMOVE_USER_STATUS,false)
                ?:false
            if (isSuccess||isRemoveSuccess) {
                updateCountView()
                binding.result.text = getString(R.string.success)
                binding.result.setTextColor(getColor(R.color.green))
            } else {
                binding.result.text = getString(R.string.error)
                binding.result.setTextColor(getColor(R.color.red))
            }
        }else {
            binding.result.text=""
        }
    }
    private fun updateCountView(){
        with(binding){
            activeUsersNumber.text=getString(R.string.active_count,
                DataManager.active_count.toString())
            removedUsersNumber.text=getString(R.string.removed_count,
                DataManager.removed_count.toString())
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
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        updateCountView()
        binding.addUserButton.setOnClickListener {
            val intent = Intent(this, AddUserActivity::class.java)
            addUserLauncher.launch(intent)
        }
        binding.removeUserButton.setOnClickListener {
            if (removeUser()) {
                updateCountView()
                binding.result.text = getString(R.string.success)
                binding.result.setTextColor(getColor(R.color.green))
            } else {
                binding.result.text = getString(R.string.error)
                binding.result.setTextColor(getColor(R.color.red))
            }
        }

        binding.updateUserButton.setOnClickListener {
            if (DataManager.userList.isEmpty()) {
                with(binding) {
                    root.showSnackBar(getString(R.string.update_error))
                    result.text = getString(R.string.error)
                    result.setTextColor(getColor(R.color.red))
                }
            } else {
                val randomIndex = (0 until DataManager.userList.size).random()
                val userToUpdate = DataManager.userList[randomIndex]
                val intent = Intent(this, AddUserActivity::class.java).apply {
                    putExtra("ACTIVITY_KEY", "UPDATE")
                    putExtra("USER_DATA", userToUpdate)
                }
                addUserLauncher.launch(intent)
            }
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
        val userToRemove = DataManager.userList.any { user ->
            user.email.equals(email, true)
        }
        if (!userToRemove) {
            binding.root.showSnackBar(getString(R.string.remove_error))
            return false
        } else {
            DataManager.userList.removeAll { user ->
                user.email.equals(email, true)
            }
            DataManager.removed_count++
            DataManager.active_count--
            binding.root.showSnackBar(getString(R.string.removed))
            clearInput()
        }
        return true
    }

}




