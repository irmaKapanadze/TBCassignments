package com.example.homework3.presentation.screen.home

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.category.CategoryUseCase
import com.example.homework3.domain.usecase.clothes.ClothesUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val clothesUseCase: ClothesUseCase,
    val categoriesUseCase: CategoryUseCase,
) : BaseViewModel<Unit, Unit, Unit>(Unit) {
    override fun onEvent(event: Unit) {
        viewModelScope.launch {
            clothesUseCase().collect { result ->
                when (result) {

                    is Resource.Loader -> {
                        Log.d("CLOTHES_VM", "Loading = ${result.isLoading}")
                    }

                    is Resource.Success -> {
                        Log.d(
                            "CLOTHES_VM",
                            "SUCCESS -> ${result.data}"
                        )
                    }

                    is Resource.Error -> {
                        Log.e(
                            "CLOTHES_VM",
                            "ERROR -> ${result.errorMessage}"
                        )
                    }
                }
            }
            categoriesUseCase().collect { result ->
                when (result) {
                    is Resource.Loader -> {
                        Log.d("CATEGORIES_VM", "Loading = ${result.isLoading}")
                    }

                    is Resource.Success -> {
                        Log.d(
                            "CATEGORIES_VM",
                            "SUCCESS -> ${result.data}"
                        )
                    }

                    is Resource.Error -> {
                        Log.e(
                            "CATEGORIES_VM",
                            "ERROR -> ${result.errorMessage}"
                        )
                    }
                }
            }
        }
    }
}
