package com.example.homework3.presentation.authentication.start_fragment

import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.databinding.FragmentStartBinding
import com.example.homework3.presentation.common.BaseFragment

class StartFragment : BaseFragment<FragmentStartBinding>(FragmentStartBinding::inflate) {
    override fun bind() {
        //...
    }

    override fun listeners() = with(binding) {
        registerButton.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_registerFragment)
        }
        loginButton.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_logInFragment)
        }
    }

    override fun observes() {
        //...
    }

}