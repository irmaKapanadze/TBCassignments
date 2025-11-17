package com.example.homework3.presentation.authentication.home_page_fragment

import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.databinding.FragmentHomePageBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import kotlinx.coroutines.launch
import androidx.recyclerview.widget.LinearLayoutManager


class HomePageFragment : BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {
    private val viewModel: HomeFragmentViewModel by viewModels()
    private lateinit var usersAdapter: UsersAdapter
    override fun bind() {
        usersAdapter = UsersAdapter()
        binding.usersListRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.usersListRecycler.adapter = usersAdapter
        viewModel.loadUsers()
    }

    override fun listeners() {
        binding.logOutButton.setOnClickListener {
                findNavController().navigate(R.id.action_homePageFragment2_to_profileInfoFragment)
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.users.collect { list ->
                usersAdapter.submitList(list)
            }
        }
    }
}