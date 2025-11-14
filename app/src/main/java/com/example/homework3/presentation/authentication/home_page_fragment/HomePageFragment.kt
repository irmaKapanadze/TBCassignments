package com.example.homework3.presentation.authentication.home_page_fragment

import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.databinding.FragmentHomePageBinding
import androidx.fragment.app.viewModels
import com.example.homework3.presentation.authentication.log_in_fragment.LogInViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import com.example.homework3.presentation.extensions.showSnackbar
import kotlinx.coroutines.launch


class HomePageFragment : BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {
    private val viewModel: LogInViewModel by viewModels()
    override fun bind() {
        //...
    }

    override fun listeners() {
        binding.logOutButton.setOnClickListener {
            viewModel.logout()
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isLoggedOut.collect { isLoggedOut ->
                    if (isLoggedOut) {
                        binding.root.showSnackbar("successful log out")
                        findNavController().navigate(
                            R.id.startFragment,
                            null,
                            androidx.navigation.navOptions {
                                popUpTo(R.id.homePageFragment) {
                                    inclusive = true
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}