package com.example.homework3.presentation.screen.home

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.databinding.FragmentHomePageBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.collectWithLifecycle
import com.example.homework3.presentation.screen.home.adapter.UsersAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest

@AndroidEntryPoint
class HomeFragment :
    BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {

    private val homeViewModel: HomeViewModel by viewModels()

    private val homeAdapter by lazy {
        UsersAdapter()
    }

    override fun listeners() {
        with(binding) {
            button.setOnClickListener {
                homeViewModel.onEvent(HomeEvent.OnProfileInfoButtonClick)
            }
        }
    }

    override fun binds() {
        binding.usersListRecycler.apply {
            adapter = homeAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun observes() {
        collectWithLifecycle {
            homeViewModel.users.collectLatest { pagingData ->
                homeAdapter.submitData(pagingData)
            }
        }
        collectWithLifecycle {
            homeViewModel.sideEffect.collect { effect ->
                when (effect) {
                    HomeSideEffect.NavigateToProfile -> {
                        findNavController().navigate(
                            HomeFragmentDirections
                                .actionHomeFragmentToProfileInfoFragment()
                        )
                    }
                }
            }
        }
    }
}
