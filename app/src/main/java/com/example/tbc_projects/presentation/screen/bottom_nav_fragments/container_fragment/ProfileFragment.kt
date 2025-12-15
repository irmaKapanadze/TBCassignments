package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.container_fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.tbc_projects.R
import com.example.tbc_projects.databinding.FragmentProfileBinding
import com.example.tbc_projects.presentation.common.BaseFragment

class ProfileFragment :
    BaseFragment<FragmentProfileBinding>(FragmentProfileBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navHostFragment =
            childFragmentManager.findFragmentById(R.id.bottom_nav_host)
                    as NavHostFragment

        val navController = navHostFragment.navController

        binding.bottomNavigation.setupWithNavController(navController)
    }

    override fun observes() {
        //...
    }

    override fun bind() {
        //....
    }
}