package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityFourth2Binding
import android.text.SpannableString
import android.text.Spanned
import android.text.style.UnderlineSpan
import android.content.Intent
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import android.widget.Toast

class FourthActivity : AppCompatActivity() {
   private lateinit var binding: ActivityFourth2Binding
   private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityFourth2Binding.inflate(layoutInflater)

        auth= FirebaseAuth.getInstance()
        setContentView(binding.root)

        binding.union3.setOnClickListener {
            intent=Intent(this, ThirdActivity::class.java)
            startActivity(intent)
        }

        binding.signUpButton.setOnClickListener {
            if(signUp()){
                val email=intent.getStringExtra("e-mail")!!
                val password=intent.getStringExtra("password")!!
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Snackbar.make(binding.root,getString(R.string.message),
                            Snackbar.LENGTH_LONG).show()
                    }else{
                        val error=task.exception?.message
                        Toast.makeText(this,"Error:$error",Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

        val fullText=getString(R.string.content)
        val spannable=SpannableString(fullText)
        val termsStart=fullText.indexOf("Terms of Service")
        val termsEnd=termsStart+"Terms of Service".length
        val privacyStart=fullText.indexOf("Privacy Policy")
        val privacyEnd=privacyStart+"Privacy Policy".length
        spannable.setSpan(UnderlineSpan(),termsStart,termsEnd,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannable.setSpan(UnderlineSpan(), privacyStart, privacyEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        binding.content.text = spannable

    }

    private fun signUp():Boolean{
        var isValid=true
        val username = binding.registerUsername.text.toString().trim()
        if (username.isEmpty()) {
            isValid=false
            Snackbar.make(
                binding.root, getString(R.string.error),
                Snackbar.LENGTH_LONG
            ).show()
        }
        return isValid
    }
}