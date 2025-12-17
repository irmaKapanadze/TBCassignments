package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.data.repository.LogoutUseCase
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Category
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.models.Style
import com.example.tbc_projects.domain.use_case.ClothesUseCase
import com.example.tbc_projects.domain.use_case.SyncClothesUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import com.example.tbc_projects.presentation.extensions.toUiMessage
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.mappers.toUi
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.CategoryUi
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.StyleUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClothesViewModel @Inject constructor(
    private val clothesUseCase: ClothesUseCase,
    private val syncClothesUseCase: SyncClothesUseCase,
    private val logOutUseCase: LogoutUseCase
) : BaseViewModel<ClothesState>(ClothesState()) {

    fun onEvent(event: ClothesEvent) {
        when (event) {
            is ClothesEvent.Load -> loadClothes()

            is ClothesEvent.CategoryClicked ->
                onCategorySelected(event.categoryUi)

            is ClothesEvent.StyleClicked ->
                onStyleSelected(event.styleUi)

            ClothesEvent.ClearFilters ->
                clearFilters()

            ClothesEvent.LogoutClicked -> logOut()
        }
    }

    private fun loadClothes() {
        viewModelScope.launch {
            syncClothesUseCase()
            clothesUseCase().collect { resource ->
                when (resource) {

                    is Resource.Loader ->
                        updateState {
                            copy(isLoading = resource.isLoading)
                        }

                    is Resource.Success -> {
                        val domainClothes = resource.data
                        updateState {
                            copy(
                                allClothes = domainClothes,
                                visibleClothes = domainClothes.toUi(),
                                categories = buildCategories(null),
                                styles = buildStyles(null),
                                errorMessage = null
                            )
                        }
                    }

                    is Resource.Error ->
                        updateState {
                            copy(
                                errorMessage = resource.error.toUiMessage()
                            )
                        }
                }
            }
        }
    }

    private fun onCategorySelected(ui: CategoryUi) {

        val selectedCategory = ui.category
        val selectedStyle = currentSelectedStyle()

        val filtered = applyFilters(
            source = state.value.allClothes,
            selectedCategory = selectedCategory,
            selectedStyle = selectedStyle
        )

        updateState {
            copy(
                categories = buildCategories(selectedCategory),
                styles = buildStyles(selectedStyle),
                visibleClothes = filtered.toUi()
            )
        }
    }

    private fun onStyleSelected(ui: StyleUi) {
        val selectedStyle = ui.style
        val selectedCategory = currentSelectedCategory()

        val filtered = applyFilters(
            source = state.value.allClothes,
            selectedCategory = selectedCategory,
            selectedStyle = selectedStyle
        )

        updateState {
            copy(
                categories = buildCategories(selectedCategory),
                styles = buildStyles(selectedStyle),
                visibleClothes = filtered.toUi()
            )
        }
    }


    private fun clearFilters() {
        updateState {
            copy(
                categories = buildCategories(null),
                styles = buildStyles(null),
                visibleClothes = allClothes.toUi()
            )
        }
    }

    private fun buildCategories(
        selected: Category?,
    ): List<CategoryUi> =
        Category.entries.map {
            it.toUi(isSelected = it == selected)
        }

    private fun buildStyles(
        selected: Style?,
    ): List<StyleUi> =
        Style.entries.map {
            it.toUi(isSelected = it == selected)
        }

    private fun currentSelectedCategory(): Category? =
        state.value.categories.firstOrNull { it.isSelected }?.category

    private fun currentSelectedStyle(): Style? =
        state.value.styles.firstOrNull { it.isSelected }?.style

    private fun applyFilters(
        source: List<Garment>,
        selectedCategory: Category?,
        selectedStyle: Style?,
    ): List<Garment> =
        source.filter { garment ->
            val categoryMatch =
                selectedCategory?.let { garment.category == it } ?: true

            val styleMatch =
                selectedStyle?.let { garment.style.contains(it) } ?: true
            categoryMatch && styleMatch
        }

    private fun logOut(){
        viewModelScope.launch {
            logOutUseCase()
            sendSideEffect(ClothesSideEffect.NavigateToLogin)
        }
    }
}
