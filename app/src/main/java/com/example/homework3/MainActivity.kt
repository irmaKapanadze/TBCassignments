package com.example.homework3

import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var database: DatabaseReference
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
        database = Firebase.database.getReference("Users")
        binding.addUserButton.setOnClickListener {
            addUser { isSuccess ->
                if (isSuccess) {
                    binding.result.text = getString(R.string.success)
                    binding.result.setTextColor(getColor(R.color.green))
                } else {
                    binding.result.text = getString(R.string.error)
                    binding.result.setTextColor(getColor(R.color.red))
                }
            }
        }

        binding.removeUserButton.setOnClickListener {
            removeUser { isSuccess ->
                if (isSuccess) {
                    binding.result.text = getString(R.string.success)
                    binding.result.setTextColor(getColor(R.color.green))
                } else {
                    binding.result.text = getString(R.string.error)
                    binding.result.setTextColor(getColor(R.color.red))
                }
            }
        }

        binding.updateUserButton.setOnClickListener {
            updateUser { isSuccess ->
                if (isSuccess) {
                    binding.result.text = getString(R.string.success)
                    binding.result.setTextColor(getColor(R.color.green))
                } else {
                    binding.result.text = getString(R.string.error)
                    binding.result.setTextColor(getColor(R.color.red))
                }
            }
        }

    }

    fun addUser(onComplete: (Boolean) -> Unit) {
        val name = binding.firstName.text.toString().trim()
        val lastName = binding.lastName.text.toString().trim()
        val ageString = binding.age.text.toString().trim()
        val age = ageString.toIntOrNull()
        val email = binding.email.text.toString().trim()
        if (name.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.empty_error))
            onComplete(false)
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || age == null || age <= 0) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            onComplete(false)
            return
        }
        val emailQuery = database.orderByChild("email").equalTo(email)
        emailQuery.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists() && snapshot.childrenCount > 0) {
                    binding.root.showSnackBar(getString(R.string.user_not_added))
                    onComplete(false)
                } else {
                    val newRef = database.push()
                    val newUser = Users(name, lastName, age, email)
                    newRef.setValue(newUser).addOnSuccessListener {
                        binding.root.showSnackBar(getString(R.string.user_added_successfully))
                        clearInput()
                    }.addOnFailureListener {
                        binding.root.showSnackBar(getString(R.string.id_error))
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                binding.root.showSnackBar(getString(R.string.database_error))
                onComplete(false)
            }
        })
    }

    fun removeUser(onComplete: (Boolean) -> Unit) {
        val email = binding.email.text.toString().trim()
        if (email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.email_empty))
            onComplete(false)
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            onComplete(false)
            return
        }
        val emailQuery = database.orderByChild("email").equalTo(email)
        emailQuery.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists() && snapshot.childrenCount > 0) {
                    val userId = snapshot.children.first().key
                    if (userId != null) {
                        database.child(userId).removeValue().addOnSuccessListener {
                            binding.root.showSnackBar(getString(R.string.removed))
                            clearInput()
                        }.addOnFailureListener {
                            binding.root.showSnackBar(getString(R.string.id_error))
                            onComplete(false)
                        }
                    }
                } else {
                    binding.root.showSnackBar(getString(R.string.remove_error))
                    onComplete(false)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                binding.root.showSnackBar(getString(R.string.database_error))
                onComplete(false)
            }
        })

    }

    fun updateUser(onComplete: (Boolean) -> Unit) {
        val newName = binding.firstName.text.toString().trim()
        val newLastName = binding.lastName.text.toString().trim()
        val newAgeString = binding.age.text.toString().trim()
        val email = binding.email.text.toString().trim()
        val newAge = newAgeString.toIntOrNull()
        if (newName.isEmpty() || newLastName.isEmpty() || email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.empty_error))
            onComplete(false)
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || newAge == null || newAge <= 0) {
            binding.root.showSnackBar(getString(R.string.invalid_error))
            onComplete(false)
            return
        }
        val emailQuery = database.orderByChild("email").equalTo(email)
        emailQuery.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val userId = snapshot.children.first().key
                    if (userId != null) {
                        val updatedUser = mapOf(
                            "name" to newName,
                            "lastName" to newLastName,
                            "age" to newAge,
                            "email" to email,
                        )
                        database.child(userId).updateChildren(updatedUser).addOnSuccessListener {
                            binding.root.showSnackBar(getString(R.string.update_success))
                        }.addOnFailureListener {
                            binding.root.showSnackBar(getString(R.string.id_error))
                            onComplete(false)
                        }
                    }
                } else {
                    binding.root.showSnackBar(getString(R.string.update_error))
                    onComplete(false)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                binding.root.showSnackBar(getString(R.string.database_error))
                onComplete(false)
            }
        })
    }
}



