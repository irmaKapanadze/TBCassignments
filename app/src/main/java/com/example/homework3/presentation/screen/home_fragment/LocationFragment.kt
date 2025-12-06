package com.example.homework3.presentation.screen.home_fragment

import com.example.homework3.databinding.FragmentUsersBinding
import com.example.homework3.presentation.common.BaseFragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewpager2.widget.ViewPager2
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.showSnackbar
import com.example.homework3.presentation.screen.home_fragment.adapters.LocationsListAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.math.abs

@AndroidEntryPoint
class LocationFragment : BaseFragment<FragmentUsersBinding>(FragmentUsersBinding::inflate) {

    private val viewModel: LocationsViewModel by viewModels()
    private val adapter1 by lazy {
        LocationsListAdapter()
    }

    private fun setUpViewPager() = with(binding) {
        val transformer = ViewPager2.PageTransformer { page, position ->
            val scale = 1 - (0.15f * abs(position))
            page.scaleY = scale
            page.scaleX = scale
        }

        list.apply {
            orientation = ViewPager2.ORIENTATION_HORIZONTAL
            adapter = adapter1
            offscreenPageLimit = 3
            setPageTransformer(transformer)
        }
    }

    override fun bind() {
        setUpViewPager()
        binding.list.adapter = adapter1

    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collectLatest { state ->
                    binding.progressBar.setVisible(state.isLoading)
                    if (state.locations.isNotEmpty()) {
                        adapter1.submitList(state.locations)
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