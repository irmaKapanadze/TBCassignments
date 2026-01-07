package com.example.homework3.presentation.screen.profile_info

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.datastore.PreferencesKey
import com.example.homework3.domain.use_case.datastore.GetPreferencesUseCase
import com.example.homework3.domain.use_case.datastore.RemovePreferencesUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileInfoViewModel @Inject constructor(
    private val getPreferencesUseCase: GetPreferencesUseCase,
    private val removePreferencesUseCase: RemovePreferencesUseCase,
) : BaseViewModel<
        ProfileInfoState,
        ProfileInfoEvent,
        ProfileInfoSideEffect
        >(ProfileInfoState()) {

    init {
        getUserEmail()
    }

    override fun onEvent(event: ProfileInfoEvent) {
        when (event) {
            ProfileInfoEvent.OnBackClicked ->
                emitSideEffect(ProfileInfoSideEffect.NavigateBack)

            ProfileInfoEvent.LogOut ->
                logOut()
        }
    }

    private fun getUserEmail() {
        viewModelScope.launch {
            getPreferencesUseCase(
                PreferencesKey.USER_EMAIL,
                defaultValue = ""
            ).collect { email ->
                updateState {
                    copy(email = email)
                }
            }
        }
    }

    private fun logOut() {
        viewModelScope.launch {
            removePreferencesUseCase(
                listOf(
                    PreferencesKey.AUTH_TOKEN,
                    PreferencesKey.USER_EMAIL
                )
            )
            emitSideEffect(ProfileInfoSideEffect.NavigateToLogIn)
        }
    }
}