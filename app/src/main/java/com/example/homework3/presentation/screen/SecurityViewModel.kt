package com.example.homework3.presentation.screen

import androidx.lifecycle.ViewModel
import com.example.homework3.R
import com.example.homework3.presentation.screen.models.KeypadItem
import com.example.homework3.presentation.screen.models.KeypadTypes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SecurityViewModel : ViewModel() {
    private val _keypadItems = MutableStateFlow(
        listOf(
            KeypadItem(1, 1, null, KeypadTypes.DIGIT),
            KeypadItem(2, 2, null, KeypadTypes.DIGIT),
            KeypadItem(3, 3, null, KeypadTypes.DIGIT),
            KeypadItem(4, 4, null, KeypadTypes.DIGIT),
            KeypadItem(5, 5, null, KeypadTypes.DIGIT),
            KeypadItem(6, 6, null, KeypadTypes.DIGIT),
            KeypadItem(7, 7, null, KeypadTypes.DIGIT),
            KeypadItem(8, 8, null, KeypadTypes.DIGIT),
            KeypadItem(9, 9, null, KeypadTypes.DIGIT),
            KeypadItem(10, null, R.drawable.touch__id_1, KeypadTypes.SYMBOL),
            KeypadItem(0, 0, null, KeypadTypes.DIGIT),
            KeypadItem(11, null, R.drawable.group, KeypadTypes.SYMBOL)
        )
    )
    val keypadItems: StateFlow<List<KeypadItem>> = _keypadItems

    private val _enteredPasscode = MutableStateFlow("")
    val enteredPasscode: StateFlow<String> = _enteredPasscode

    private val correctPasscode = "0934"
    fun onDigitClicked(digit: Int) {
        if (_enteredPasscode.value.length >= 4) return
        _enteredPasscode.value += digit.toString()
    }

    fun onDeleteClicked() {
        _enteredPasscode.value = _enteredPasscode.value.dropLast(1)
    }

    fun checkPasscode(): Boolean {
        if (_enteredPasscode.value.length == 4 && _enteredPasscode.value == correctPasscode) {
            _enteredPasscode.value = ""
            return true
        }
        return false
    }
}