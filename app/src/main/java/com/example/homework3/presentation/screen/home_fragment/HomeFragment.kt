package com.example.homework3.presentation.screen.home_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.R
import com.example.homework3.databinding.FragmentHomeBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.screen.home_fragment.adapters.PostsAdapter
import com.example.homework3.presentation.screen.home_fragment.adapters.StoriesAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val viewModel: HomeViewModel by viewModels()
    private val posts_adapter by lazy { PostsAdapter() }
    private val story_adapter by lazy{ StoriesAdapter() }
    override fun bind() =with(binding){
        postsRecycler.adapter = posts_adapter
        postsRecycler.layoutManager = LinearLayoutManager(requireContext())
        storiesRecycler.adapter = story_adapter
        storiesRecycler.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL,
            false
        )
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    posts_adapter.submitList(state.posts)
                    story_adapter.submitList(state.stories)
                    binding.progressBar.setVisible(state.isLoading)
                }
            }
        }
        lifecycleScope.launchWhenStarted {
            viewModel.isOnline.collect { isOnline ->

                if (isOnline) {
                    binding.networkStatus.text = getString(R.string.online)
                } else {
                    binding.networkStatus.text = getString(R.string.offline)
                }
            }
        }
    }
}