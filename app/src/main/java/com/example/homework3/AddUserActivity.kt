package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityAddUserBinding
import android.app.Activity
import android.view.View
import androidx.activity.viewModels


class AddUserActivity : AppCompatActivity() {


    private lateinit var binding: ActivityAddUserBinding


    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "New customer registration"

        binding.saveButton.setOnClickListener {
            validateAndSaveUser()
        }
    }

    private fun validateAndSaveUser() {
        val firstName = binding.firstNameInput.text.toString().trim()
        val lastName = binding.lastNameInput.text.toString().trim()
        val address = binding.addressInput.text.toString().trim()
        val email = binding.emailInput.text.toString().trim()
        val birthday = binding.birthdayInput.text.toString().trim()

        if (firstName.isBlank() || lastName.isBlank() || address.isBlank() || email.isBlank()) {
            binding.errorText.text = "გთხოვთ შეავსოთ ყველა აუცილებელი ველი (*)."
            binding.errorText.visibility = View.VISIBLE
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.errorText.text = "გთხოვთ შეიყვანოთ სწორი ელ-ფოსტის ფორმატი."
            binding.errorText.visibility = View.VISIBLE
            return
        }

        binding.errorText.visibility = View.GONE

        val finalBirthday = if (birthday.isBlank()) System.currentTimeMillis().toString() else birthday

        viewModel.addNewUser(
            firstName = firstName,
            lastName = lastName,
            address = address,
            email = email

        )

        setResult(Activity.RESULT_OK)
        finish()
    }
}
