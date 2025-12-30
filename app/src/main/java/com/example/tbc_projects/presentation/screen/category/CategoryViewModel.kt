package com.example.tbc_projects.presentation.screen.category

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.common.Error
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.use_case.GetCategoriesUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.screen.category.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
) : BaseViewModel<CategoryState, CategoryEvent, CategorySideEffect>(
    initialState = CategoryState()
) {
    private val searchQuery = MutableStateFlow("")

    init {
        observeSearch()
    }

    override fun onEvent(event: CategoryEvent) {
        when (event) {
            CategoryEvent.LoadCategories -> loadCategories()
            is CategoryEvent.OnSearchQueryChanged -> {
                searchQuery.value = event.query
                updateState {
                    copy(searchQuery = event.query)
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase("")
                .collect { resource ->
                    when (resource) {

                        is Resource.Loader -> {
                            updateState {
                                copy(isLoading = resource.isLoading)
                            }
                        }

                        is Resource.Success -> {
                            val flatList = resource.data.map { it.toPresentation() }
                            updateState {
                                copy(categories = flatList)
                            }
                        }


                        is Resource.Error -> {
                            emitSideEffect(
                                CategorySideEffect.ShowError(resource.errorMessage)
                            )
                        }

                        is Error<*> -> {}
                    }
                }
        }
    }


    private fun observeSearch() {
        viewModelScope.launch {
            searchQuery
                .debounce(400)
                .distinctUntilChanged()
                .collect { query ->
                    fetchCategories(query)
                }
        }
    }

    private fun fetchCategories(query: String) {
        viewModelScope.launch {
            getCategoriesUseCase(query).collect { resource ->
                when (resource) {

                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = resource.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        val flatList = resource.data.map { it.toPresentation() }
                        updateState {
                            copy(categories = flatList)
                        }
                    }


                    is Resource.Error -> {
                        emitSideEffect(CategorySideEffect.ShowError(resource.errorMessage))
                    }

                    is Error<*> -> {}
                }
            }
        }
    }

}