package com.example.homework3.cards.infoFragment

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
import kotlinx.serialization.SerialName

@Serializable
enum class CardType {
    CHOOSER,
    INPUT
}

@Serializable
data class Card(
    @SerialName("field_Id")
    val fieldId:Int,
    @SerialName("hint")
    val hint:String,
    @SerialName("field_type")
    val fieldType:CardType,
    @SerialName("keyboard")
    val keyboard:String,
    @SerialName("required")
    val required:Boolean,
    @SerialName("is_active")val isActive:Boolean,
    @SerialName("icon")
    val icon:String
)

class CardsViewModel(application: Application) : AndroidViewModel(application) {
    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards = _cards.asStateFlow()
    private val _inputs = MutableStateFlow<List<Card>>(emptyList())
    val inputs = _inputs.asStateFlow()
    private val _choosers = MutableStateFlow<List<Card>>(emptyList())
    val choosers = _choosers.asStateFlow()
    private val json = Json { ignoreUnknownKeys = true
        }

    init {
        viewModelScope.launch(Dispatchers.Default) {
            val inputStream =
                getApplication<Application>().resources.openRawResource(R.raw.initial_cards)
            val jsonStrings = inputStream.bufferedReader().use { it.readText() }
            val nestedList=json.decodeFromString<List<List<Card>>>(jsonStrings)
            val allCardsList=nestedList.flatten()
            _cards.value = allCardsList
           _inputs.value=allCardsList.filter{
               it.fieldType==CardType.INPUT
           }
            _choosers.value=allCardsList.filter{
                it.fieldType==CardType.CHOOSER
            }
        }
    }
}