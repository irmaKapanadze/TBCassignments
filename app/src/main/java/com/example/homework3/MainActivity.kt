package com.example.homework3


import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.os.Bundle
import android.content.Intent
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth= FirebaseAuth.getInstance()
        binding.logInButton.setOnClickListener{
            val intent=Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
        binding.registerButton.setOnClickListener{
            val intent=Intent(this, ThirdActivity::class.java)
            startActivity(intent)
        }
    }
}



