package com.example.homework3.presentation.chats

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.data.common.BaseFragment
import com.example.homework3.data.common.Resource
import com.example.homework3.databinding.FragmentHomePageBinding
import com.example.homework3.presentation.extensions.showSnackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomePageFragment : BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private val chatsAdapter by lazy { ChatsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
        listeners()
        observes()
    }

    override fun bind() {
        binding.recycler.apply {
            adapter = chatsAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }
    override fun listeners() {
        binding.searchBar.addTextChangedListener { text ->
            viewModel.onEvent(HomeEvent.OnSearchQueryChanged(text.toString()))
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filteredChats.collect { chats ->
                    chatsAdapter.submitList(chats)
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.resourceStatus.collect { resource ->
                    if (resource is Resource.Error) {
                        binding.root.showSnackbar(resource.errorMessage)
                    }
                }
            }
        }
    }
}