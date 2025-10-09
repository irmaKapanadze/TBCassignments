package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Patterns
import com.example.homework3.databinding.ActivitySecond2Binding
import com.google.android.material.snackbar.Snackbar
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth

class SecondActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivitySecond2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecond2Binding.inflate(layoutInflater)
        setContentView(binding.root)


        auth= FirebaseAuth.getInstance()

        binding.logInButton2.setOnClickListener{
            if(logIn()){
                val email=binding.logInEmail.text.toString().trim()
                val password=binding.logInPassword.text.toString().trim()
                auth.signInWithEmailAndPassword(email,password).addOnCompleteListener(this) {
                    task->if(task.isSuccessful){
                        Snackbar.make(binding.root,getString(R.string.success),
                            Snackbar.LENGTH_LONG).show()
                }else{
                    Snackbar.make(binding.root,getString(R.string.error3),
                        Snackbar.LENGTH_LONG).show()
                }
                }
            }
        }
        binding.union1.setOnClickListener {
            intent=Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    private fun logIn():Boolean{
        var isValid=true
        val email = binding.logInEmail.text.toString().trim()
        val password = binding.logInPassword.text.toString().trim()
        if (email.isEmpty() || password.isEmpty()) {
            isValid=false
            Snackbar.make(
                binding.root, getString(R.string.error),
                Snackbar.LENGTH_LONG
            ).show()
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            isValid=false
            Snackbar.make(binding.root,getString(R.string.error2),
                Snackbar.LENGTH_LONG).show()
        }
         return isValid
    }

}