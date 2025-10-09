package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityThird2Binding
import android.content.Intent
import com.google.android.material.snackbar.Snackbar
import android.util.Patterns
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class ThirdActivity : AppCompatActivity() {
    private lateinit var binding: ActivityThird2Binding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityThird2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        auth= FirebaseAuth.getInstance()
        binding.registerButton2.setOnClickListener {
            if(register()) {
                val email=binding.registerEmail.text.toString().trim()
                val password=binding.registerPassword.text.toString().trim()
                intent = Intent(this, FourthActivity::class.java)
                intent.putExtra("e-mail",email)
                intent.putExtra("password",password)
                startActivity(intent)
            }
        }
        binding.union2.setOnClickListener{
            intent=Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    private fun register():Boolean{
        var isValid=true
        val email=binding.registerEmail.text.toString().trim()
        val password=binding.registerPassword.text.toString().trim()
        if(email.isEmpty()||password.isEmpty()){
            isValid=false
            Snackbar.make(binding.root,getString(R.string.error),
                Snackbar.LENGTH_LONG).show()
        }
        if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            isValid=false
            Snackbar.make(binding.root,getString(R.string.error2),
                Snackbar.LENGTH_LONG).show()
        }
        return isValid
    }
}