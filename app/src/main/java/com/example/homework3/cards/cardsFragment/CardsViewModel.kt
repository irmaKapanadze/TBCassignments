package com.example.homework3.cards.cardsFragment

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.Dispatchers
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import com.example.homework3.R

@Serializable
enum class CardType {
    VISA,
    MASTERCARD
}

@Serializable
data class Card(
    val cardNumber: Long,
    val cardHolderName: String,
    val date: String,
    val type: CardType
) {
    val formattedCardNumber: String
        get() {
            val originalString = cardNumber.toString()
            val formattedString = StringBuilder()
            for (i in originalString.indices) {
                formattedString.append(originalString[i])
                if ((i + 1) % 4 == 0 && (i + 1) < originalString.length) {
                    formattedString.append(' ')
                }
            }
            return formattedString.toString()
        }
}

class CardsViewModel(application: Application) : AndroidViewModel(application) {
    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards = _cards.asStateFlow()
    private val json = Json { ignoreUnknownKeys = true }

    init {
        viewModelScope.launch(Dispatchers.Default) {
            val inputStream =
                getApplication<Application>().resources.openRawResource(R.raw.initial_cards)
            val jsonStrings = inputStream.bufferedReader().use { it.readText() }
            val cardsList = json.decodeFromString<List<Card>>(jsonStrings)
            _cards.value = cardsList
        }
    }
}