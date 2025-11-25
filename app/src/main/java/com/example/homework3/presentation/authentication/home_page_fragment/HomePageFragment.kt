package com.example.homework3.presentation.authentication.home_page_fragment

import androidx.core.view.isVisible
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.databinding.FragmentHomePageBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import com.example.homework3.R
import kotlinx.coroutines.launch
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.presentation.extensions.showSnackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest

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
        observeLoadState()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.usersFlow.collectLatest { pagingData ->
                    usersAdapter.submitData(pagingData)
                }
            }
        }
    }

    private fun observeLoadState() {
        viewLifecycleOwner.lifecycleScope.launch {
            usersAdapter.loadStateFlow.collectLatest { loadStates ->
                binding.progressBar.isVisible = loadStates.refresh is LoadState.Loading
                val errorState = loadStates.refresh as? LoadState.Error
                errorState?.let {
                    val errorMessage = it.error.localizedMessage
                        ?: binding.root.context.getString(R.string.unknow_error)
                    binding.root.showSnackbar(errorMessage)
                }
            }
        }
    }
}