package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.DatastoreKeys
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.category.CategoryUseCase
import com.example.homework3.domain.usecase.clothes.ClothesUseCase
import com.example.homework3.domain.usecase.datastore.RemovePreferencesUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.category.toUi
import com.example.homework3.presentation.screen.home.mapper.clothing.toUi
import com.example.homework3.presentation.screen.home.model.category.CategoryUi
import com.example.homework3.presentation.screen.home.model.clothing.ClothingUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val clothesUseCase: ClothesUseCase,
    val categoriesUseCase: CategoryUseCase,
    val removeTokenUseCase: RemovePreferencesUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    private var allClothes: List<ClothingUi> = emptyList()

    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnCategorySelected -> {
                updateState {
                    copy(selectedCategoryId = event.id)
                }
                filterByCategory(event.id)
            }
            is HomeEvent.OnScreenStart -> startTheScreen()
            HomeEvent.Logout -> logout()
        }
    }
    private fun filterByCategory(categoryId: Int) {
        updateState {
            copy(clothes = applyFilter(categoryId))
        }
    }

    private fun applyFilter(categoryId: Int): List<ClothingUi> {
        return if (categoryId == 0) {
            allClothes
        } else {
            allClothes.filter { it.id == categoryId }
        }
    }

    private fun startTheScreen() {
        viewModelScope.launch {
            categoriesUseCase().collect { result ->
                when (result) {

                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = result.isLoading)
                        }
                    }

                    is Resource.Success -> {

                        val apiList = result.data.categories
                        val list = mutableListOf<CategoryUi>()
                        list.addAll(apiList.toUi())
                        updateState {
                            copy(categories = list)
                        }
                    }

                    is Resource.Error -> {
                        emitSideEffect(
                            HomeSideEffect.ShowError(
                                result.errorMessage
                            )
                        )
                    }
                }
            }
            clothesUseCase().collect { result->
                when(result){
                    is Resource.Error -> {
                        emitSideEffect(
                            HomeSideEffect.ShowError(
                                result.errorMessage
                            )
                        )
                    }
                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = result.isLoading)
                        }
                    }
                    is Resource.Success -> {
                        val list = result.data.clothes.toUi()

                        allClothes = list

                        updateState {
                            copy(
                                clothes = applyFilter(state.value.selectedCategoryId)
                            )
                        }
                    }

                }
            }
        }
    }
    private fun logout() {
        viewModelScope.launch {
            removeTokenUseCase(
                listOf(DatastoreKeys.USER_TOKEN)
            )

            emitSideEffect(HomeSideEffect.NavigateToHome)
        }
    }

}
