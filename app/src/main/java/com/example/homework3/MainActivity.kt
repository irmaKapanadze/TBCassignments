package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.util.Patterns
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val listOfUsers=mutableListOf<UserInfo>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.addButton.setOnClickListener {
            addUser()
            numberOfUsers()
        }
        binding.getInfo.setOnClickListener {
            userInfo()
        }
        numberOfUsers()
    }
    private fun addUser(){
        var isValid=true
        val fullName=binding.fullName.text.toString().trim()
        val email=binding.eMail.text.toString().trim()
        if(fullName.isBlank()){
            isValid=false
        } else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            isValid=false
        }
        if(email.isBlank()){
            isValid=false
        }
        if(isValid){
           val user=UserInfo(binding.fullName.text.toString(),
               eMail =binding.eMail.text.toString())
            val find=listOfUsers.find{
                it.eMail.equals(email,true)
            }
            if(find==null){
                listOfUsers.add(user)
            }
            else{
                Toast.makeText(this,R.string.email_already_saved,
                    Toast.LENGTH_LONG).show()
            }
        }  else{
            Toast.makeText(this,R.string.error,
                Toast.LENGTH_LONG).show()
        }

    }
    private fun userInfo() {
        var isValid = true
        val findEmail = binding.eMail.text.toString().trim()
        if (findEmail.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(findEmail).matches()) {
            isValid = false
        }
        if (!isValid) {
            Toast.makeText(this, R.string.error, Toast.LENGTH_LONG)
                .show()
            return
        } else {
            val findUser = listOfUsers.find {
                it.eMail.equals(findEmail, true)
            }
            if (findUser == null) {
                binding.resultInfo.text =getString(R.string.notFound)
            } else {
                binding.resultInfo.text=getString(R.string.user_full_info,findUser.fullName,findUser.eMail)
            }
        }

    }

        private fun numberOfUsers() {
            binding.numberOfUsers.text = getString(R.string.users_num, listOfUsers.size)

        }
    }
