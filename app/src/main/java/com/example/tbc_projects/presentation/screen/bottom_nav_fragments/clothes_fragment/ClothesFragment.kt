package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tbc_projects.databinding.FragmentClothesBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.extensions.setVisible
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters.CategoryAdapter
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters.StyleAdapter
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters.GarmentAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import com.example.tbc_projects.NavGraphDirections
import com.example.tbc_projects.R

@AndroidEntryPoint
class ClothesFragment :
    BaseFragment<FragmentClothesBinding>(FragmentClothesBinding::inflate) {

    private val viewModel: ClothesViewModel by viewModels()

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var styleAdapter: StyleAdapter
    private lateinit var garmentAdapter: GarmentAdapter
    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.state.collect { state ->
                        renderState(state)
                    }
                }

                launch {
                    viewModel.sideEffect.collect { effect ->
                        when(effect){
                            is ClothesSideEffect.NavigateToLogin -> {
                                handleSideEffect(effect)
                            }
                        }
                    }
                }
            }
        }
    }

    override fun bind() {
        setupAdapters()
        setupRecyclerViews()
        viewModel.onEvent(ClothesEvent.Load)
        binding.logOut.setOnClickListener{
            viewModel.onEvent(ClothesEvent.LogoutClicked)
        }
    }

    private fun setupAdapters() {
        categoryAdapter = CategoryAdapter { category ->
            viewModel.onEvent(
                ClothesEvent.CategoryClicked(category)
            )
        }

        styleAdapter = StyleAdapter { style ->
            viewModel.onEvent(
                ClothesEvent.StyleClicked(style)
            )
        }

        garmentAdapter = GarmentAdapter()
    }

    private fun setupRecyclerViews() = with(binding) {

        categoryRecycler.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = categoryAdapter
        }

        styleRecycler.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = styleAdapter
        }

        clothesRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = garmentAdapter
        }
    }

    private fun renderState(state: ClothesState) = with(binding) {
        progressBar.setVisible(state.isLoading)
        categoryAdapter.submitList(state.categories)
        styleAdapter.submitList(state.styles)
        garmentAdapter.submitList(state.visibleClothes)
        state.errorMessage?.let {
            // show error if needed
        }
    }

    private fun handleSideEffect(effect: ClothesSideEffect) {
        when (effect) {
            ClothesSideEffect.NavigateToLogin -> {
                val parentNavController =
                    requireActivity()
                        .findNavController(R.id.fragmentContainer)

                val direction =
                    NavGraphDirections.actionGlobalToHome()
                parentNavController.navigate(direction)
            }
        }
    }
}
