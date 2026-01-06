package com.example.homework3.presentation.screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.example.homework3.R
import com.example.homework3.databinding.FragmentRegisterBinding
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val registerViewModel: RegisterViewModel by viewModels()
    override fun bind() {
        //....
    }

    override fun listeners() {
        registerViewModel.register(RegisterRequest("eve.holt@reqres.in","pk"))
    }

    override fun observes() {
        //....
    }

}