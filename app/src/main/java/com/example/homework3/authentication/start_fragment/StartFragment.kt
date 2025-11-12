package com.example.homework3.authentication.start_fragment

import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentStartBinding
import androidx.navigation.fragment.findNavController
import com.example.homework3.R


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