package com.example.homework3.presentation.authentication.splash_fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SplashFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            val token = AuthDataStore(requireContext()).readToken().first()

            if (!token.isNullOrEmpty()) {
                findNavController().navigate(R.id.action_splashFragment_to_homePageFragment2)
            } else {
                findNavController().navigate(R.id.action_splashFragment_to_logInFragment2)
            }
        }
    }
}