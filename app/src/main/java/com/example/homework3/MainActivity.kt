package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.util.Patterns
import android.view.View
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private fun setViews(visibility:Int){
        binding.eMail.visibility=visibility
        binding.username.visibility=visibility
        binding.firstName.visibility=visibility
        binding.lastName.visibility=visibility
        binding.age.visibility=visibility
       binding.saveButton.visibility=visibility
        binding.clearButton.visibility=visibility
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.saveButton.setOnClickListener{
           saveFunction()
        }
        binding.clearButton.setOnLongClickListener{
            clearFunction()
        }
        binding.againButton.setOnClickListener{
            againFunction()
        }
    }
    private fun saveFunction(){
        var isRight = true
        val email = binding.eMail.text.toString()
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            isRight = false
        }
        val username = binding.username.text.toString()
        if (username.isEmpty() || username.length < 10) {
            isRight = false
        }
        val age = binding.age.text.toString()
        val trueAge=age.toIntOrNull()
        if (trueAge==null||"$trueAge"!=age||trueAge<=0) {
            isRight = false
        }
        if(isRight){
         setViews(View.GONE)
            binding.resultInfo.visibility=View.VISIBLE
            binding.againButton.visibility=View.VISIBLE
            binding.resultInfo.text="${binding.eMail.text}\n\n" +
                    "${binding.username.text}\n\n" +
                    "${binding.firstName.text} " +
                    "${binding.lastName.text}\n\n" +
                    "${trueAge}"
        } else{
            Toast.makeText(this,"Invalid information.Try again.",
                Toast.LENGTH_LONG).show()
        }

    }
    private fun clearFunction():Boolean{
     with(binding){
         eMail.text?.clear()
         username.text?.clear()
         firstName.text?.clear()
         lastName.text?.clear()
         age.text?.clear()
     }
     return true
    }
    private fun againFunction(){
     setViews(View.VISIBLE)
        binding.againButton.visibility=View.GONE
        binding.resultInfo.visibility=View.GONE
    }
}
