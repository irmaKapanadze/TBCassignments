package com.example.homework3.presentation.authentication.home_page_fragment

import com.example.homework3.data.common.BaseFragment
import com.example.homework3.databinding.FragmentHomePageBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import kotlinx.coroutines.launch
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.presentation.extensions.showSnackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomePageFragment : BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {
    private val viewModel: HomeFragmentViewModel by viewModels()
    private val usersAdapter by lazy { UsersAdapter() }

    override fun bind() {
        binding.usersListRecycler.apply {
            adapter = usersAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun listeners() {
        binding.profileInfoButton.setOnClickListener {
            findNavController().navigate(R.id.action_homePageFragment2_to_profileInfoFragment)
        }
    }

    override fun observes() {
        observeState()
        observeSideEffects()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    usersAdapter.submitList(state.users)
                }
            }
        }
    }

    private fun observeSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { sideEffect ->
                    when (sideEffect) {
                        is HomeSideEffect.ShowError -> {
                            binding.root.showSnackbar(sideEffect.message)
                        }
                    }
                }
            }
        }
    }
}