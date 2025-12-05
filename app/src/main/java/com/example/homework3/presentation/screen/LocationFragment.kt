package com.example.homework3.presentation.screen

import com.example.homework3.databinding.FragmentUsersBinding
import com.example.homework3.presentation.common.BaseFragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewpager2.widget.ViewPager2
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.showSnackbar
import com.example.homework3.presentation.screen.adapters.LocationsListAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UsersFragment : BaseFragment<FragmentUsersBinding>(FragmentUsersBinding::inflate) {

    private val viewModel: LocationsViewModel by viewModels()
    private val adapter = LocationsListAdapter()

    override fun bind() {
        binding.list.orientation = ViewPager2.ORIENTATION_HORIZONTAL
        binding.list.adapter = adapter
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.state.collectLatest { state ->
                    binding.progressBar.setVisible(state.isLoading)
                    if (state.locations.isNotEmpty()) {
                        adapter.submitList(state.locations)
                    }
                    state.error?.let { binding.root.showSnackbar(it) }
                }
            }
        }
    }

    override fun listeners() {
        // ...
    }
}