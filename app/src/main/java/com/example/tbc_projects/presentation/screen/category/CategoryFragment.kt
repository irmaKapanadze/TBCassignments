package com.example.tbc_projects.presentation.screen.category

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tbc_projects.databinding.FragmentCategoryBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.example.tbc_projects.presentation.extension.showSnackBar
import com.example.tbc_projects.presentation.screen.category.CategorySideEffect
import com.example.tbc_projects.presentation.screen.category.CategoryViewModel
import com.example.tbc_projects.presentation.screen.category.adapter.CategoryAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CategoryFragment : BaseFragment<FragmentCategoryBinding>(FragmentCategoryBinding::inflate) {
    private val viewModel: CategoryViewModel by viewModels()
    private val categoryAdapter by lazy {
        CategoryAdapter()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listeners()
        bind()
        viewModel.onEvent(CategoryEvent.LoadCategories)
    }

    private fun listeners() {
        binding.inputText.addTextChangedListener { text ->
            viewModel.onEvent(
                CategoryEvent.OnSearchQueryChanged(text.toString())
            )
        }

    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect {
                    binding.progressBar.visibility = if (it.isLoading) View.VISIBLE else View.GONE
                    categoryAdapter.submitList(it.categories)
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is CategorySideEffect.ShowError -> {
                            binding.root.showSnackBar(message = effect.message)
                        }
                    }
                }
            }
        }
    }

    private fun bind() {
        viewModel.toString()
        binding.categoriesRecycler.adapter = categoryAdapter
        binding.categoriesRecycler.layoutManager = LinearLayoutManager(requireContext())
    }
}