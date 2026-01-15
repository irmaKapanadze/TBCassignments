package com.example.homework3.presentation.screen.register_step2

sealed interface RegisterStep2Event {
    data class OnUsernameChange(val username: String) : RegisterStep2Event
    data class OnAgeChange(val age: Int) : RegisterStep2Event
    data class OnHeightChange(val height: Double) : RegisterStep2Event
    data class OnWeightChange(val weight: Double) : RegisterStep2Event
    data class OnSexChange(val sex: String) : RegisterStep2Event
    data class OnSleepTimeChange(val sleepTime: String) : RegisterStep2Event
    data class OnWakeUpTimeChange(val wakeUpTime: String) : RegisterStep2Event
    data object OnBackButtonClick: RegisterStep2Event
    data class OnRegisterButtonClick(val email:String,val password:String,val username:String):
        RegisterStep2Event
}
