package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.field.FieldUseCase
import com.example.homework3.domain.usecase.field_validate.SubmitFieldsUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.homework3.presentation.screen.home.mapper.toDomain

@HiltViewModel
class HomeViewModel @Inject constructor(
    val fieldUseCase: FieldUseCase,
    val submitFieldsUseCase: SubmitFieldsUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadScreen -> loadScreen()
            is HomeEvent.OnFieldValueChange -> onFieldValueChange(event.fieldId,event.value)
            is HomeEvent.OnSubmit -> submit()
        }
    }

    private fun loadScreen() {
        viewModelScope.launch {
            fieldUseCase().collect { result ->
                when (result) {
                    is Resource.Loader -> {
                        updateState { copy(isLoading = result.isLoading) }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(
                                isLoading = false,
                                fieldGroups = result.data.map { groups ->
                                    groups.map {
                                        it.toPresentation()
                                    }
                                }
                            )
                        }
                    }

                    is Resource.Error -> {
                        updateState { copy(isLoading = false) }
                        emitSideEffect(HomeSideEffect.ShowMessage(result.errorMessage))
                    }
                }
            }
        }
    }

    private fun onFieldValueChange(fieldId: Int, value: String) {
        updateState{
            copy(
                values = values + (fieldId to value)
            )
        }
    }

    private fun submit() {
        val result = submitFieldsUseCase(
            fieldGroups = state.value.fieldGroups.map { group ->
                group.map { it.toDomain() }
            },
            values = state.value.values
        )

        when (result) {
            is Resource.Success -> {
                emitSideEffect(
                    HomeSideEffect.ShowMessage("registration successful")
                )
            }

            is Resource.Error -> {
                emitSideEffect(
                    HomeSideEffect.ShowMessage(result.errorMessage)
                )
            }
            is Resource.Loader -> Unit
        }
    }
}

