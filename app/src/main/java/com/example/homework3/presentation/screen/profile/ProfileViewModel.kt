package com.example.homework3.presentation.screen.profile

import androidx.lifecycle.viewModelScope
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() :
    BaseViewModel<ProfileState, ProfileEvent, ProfileSideEffect>(ProfileState()) {
    override fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.OnEditProfilePictureClick -> {
                viewModelScope.launch {
                    emitSideEffect(ProfileSideEffect.OpenGallery)
                }
            }
            is ProfileEvent.OnImageSelected -> {
                updateState {
                    copy(profilePhotoUrl = event.uri)
                }
            }
        }
    }
}
