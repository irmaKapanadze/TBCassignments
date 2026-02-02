package com.homework3.feature.field.field.presentation

import androidx.lifecycle.viewModelScope
import com.homework3.core.domain.Resource
import com.homework3.core.presentation.BaseViewModel
import com.homework3.feature.field.domain.usecase.field.FieldUseCase
import com.homework3.feature.field.domain.usecase.field_validate.SubmitFieldsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.homework3.feature.field.field.presentation.mapper.toDomain
import com.homework3.feature.field.field.presentation.mapper.toPresentation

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

