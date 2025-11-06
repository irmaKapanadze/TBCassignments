package com.example.homework3.messages

import android.text.format.DateUtils
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Locale

data class Message(
    val text: String,
    val date: Long
) {
    fun getDate(): String {
        val timePattern = "h:mm a"
        val timeFormatter = SimpleDateFormat(timePattern, Locale.getDefault())
        val timeString = timeFormatter.format(date)
        if (DateUtils.isToday(date)) {
            return "Today, $timeString"
        }
        val relativeDateString = DateUtils.getRelativeTimeSpanString(
            date,
            System.currentTimeMillis(),
            DateUtils.DAY_IN_MILLIS,
            DateUtils.FORMAT_ABBREV_RELATIVE
        ).toString()
        return "$relativeDateString, $timeString"
    }
}

class MessagesViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages = _messages.asStateFlow()
    fun addMessage(text: String) {
        val currentList = _messages.value.toMutableList()
        currentList.add(
            Message(
                text = text,
                date = System.currentTimeMillis()
            )
        )
        _messages.value = currentList
    }
}