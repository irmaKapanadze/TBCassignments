package com.example.homework3

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.activity.result.contract.ActivityResultContracts
import com.example.homework3.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: UserViewModel

    private val addUserLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            Toast.makeText(this, getString(R.string.user_added_successfully), Toast.LENGTH_LONG).show()
        }
        binding.search.setText("")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(UserViewModel::class.java)
        binding.addButton.visibility = View.GONE
        binding.messageText.visibility = View.GONE
        binding.foundUserText.visibility = View.GONE

        binding.searchButton.setOnClickListener {
            val email = binding.search.text.toString().trim()
            if (email.isNotBlank()) {
                viewModel.searchUserByEmail(email)
            } else {
                Toast.makeText(this, getString(R.string.error), Toast.LENGTH_SHORT).show()
            }
        }

        binding.addButton.setOnClickListener {
            val intent = Intent(this, AddUserActivity::class.java)
            addUserLauncher.launch(intent)
        }

        viewModel.foundUser.observe(this, Observer { user ->
            if (user != null) {
                binding.foundUserText.text = formatUserDetails(user)
                binding.foundUserText.visibility = View.VISIBLE
                binding.addButton.visibility = View.GONE
                binding.messageText.visibility = View.GONE
            } else {
                binding.foundUserText.visibility = View.GONE
            }
        })

        viewModel.message.observe(this, Observer { msg ->
            if (msg == "User not found") {
                binding.messageText.text = msg
                binding.messageText.visibility = View.VISIBLE
                binding.addButton.visibility = View.VISIBLE
                binding.foundUserText.visibility = View.GONE
            } else if (msg.isNullOrEmpty()) {
                binding.messageText.visibility = View.GONE
            } else {
                binding.messageText.text = msg
                binding.messageText.visibility = View.VISIBLE
            }
        })
    }


    private fun formatUserDetails(user: User): String {
        return "ID: ${user.id}\n" +
                "Name: ${user.firstName} ${user.lastName}\n" +
                "Email: ${user.email}\n" +
                "Address: ${user.address}\n" +
                "Birthday (Timestamp): ${user.birthday}"
    }
}






