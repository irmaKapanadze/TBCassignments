package com.example.homework3.presentation.screen

import com.example.homework3.databinding.FragmentUsersBinding
import com.example.homework3.presentation.common.BaseFragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.R
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.screen.adapters.UsersAdapter
import com.example.homework3.util.isInternetAvailable
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UsersFragment : BaseFragment<FragmentUsersBinding>(FragmentUsersBinding::inflate) {
    private val viewModel: UsersViewModel by viewModels()
    private val adapter by lazy { UsersAdapter() }

    override fun bind() {
        with(binding) {
            recycler.layoutManager = LinearLayoutManager(requireContext())
            recycler.adapter = adapter
            if (requireContext().isInternetAvailable()) {
                viewModel.onEvent(UsersEvent.LoadUsers)
                networkStatus.text= root.context.getString(R.string.online)
            } else {
                networkStatus.text= root.context.getString(R.string.offline)
            }
        }
    }
    override fun listeners(){
        binding.clearButton.setOnClickListener{
            viewModel.onEvent(UsersEvent.ClearCache)
        }
    }
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    adapter.submitList(state.users.toList())
                    binding.progressBar.setVisible(state.isLoading)
                }
            }
        }
    }
}