package com.example.homework3.presentation.screen.home

import android.content.Context
import android.net.Uri
import androidx.lifecycle.viewModelScope
import com.example.homework3.R
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.UploadPhotoUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.util.ImageCompressor
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val useCase: UploadPhotoUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    HomeState()
) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.OnAddPictureClick -> openBottomSheet()
            is HomeEvent.OnImagePicked -> handleImagePicked(event.uri)
            HomeEvent.OnUploadClick -> handleUploadClick()
            HomeEvent.OnPickFromCamera -> launchCamera()
            HomeEvent.OnPickFromGallery -> launchGallery()
        }
    }

    private fun openBottomSheet() {
        viewModelScope.launch { emitSideEffect(HomeSideEffect.OpenPickImageBottomSheet) }
    }

    private fun launchCamera() {
        viewModelScope.launch { emitSideEffect(HomeSideEffect.LaunchCamera) }
    }

    private fun launchGallery() {
        viewModelScope.launch { emitSideEffect(HomeSideEffect.LaunchGallery) }
    }

    private fun handleImagePicked(uri: Uri) {
        viewModelScope.launch {
            try {
                val compressedUri = ImageCompressor.compressToJpeg80AndSave(context, uri)
                updateState { copy(selectedImageUri = compressedUri) }
            } catch (t: Throwable) {
                emitSideEffect(
                    HomeSideEffect.ShowError(
                        t.message ?: context.getString(R.string.image_process_error)
                    )
                )
            }
        }
    }

    private fun handleUploadClick() {
        if (state.value.selectedImageUri == null) {
            viewModelScope.launch {
                emitSideEffect(HomeSideEffect.ShowError(context.getString(R.string.choose_picture)))
            }
            return
        }
        viewModelScope.launch {
            useCase(state.value.selectedImageUri!!).collect { effect ->
                when (effect) {
                    is Resource.Success -> {
                        updateState { copy(uploadedUrl = effect.data) }
                    }

                    is Resource.Error -> {
                        emitSideEffect(
                            HomeSideEffect.ShowError(effect.errorMessage)
                        )
                    }

                    is Resource.Loader -> {
                        updateState { copy(isLoading = effect.isLoading) }
                    }
                }
            }
        }
    }

}