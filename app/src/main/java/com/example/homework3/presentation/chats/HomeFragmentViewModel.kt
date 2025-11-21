package com.example.homework3.presentation.chats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.repositories.HomeFragmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.homework3.data.common.Resource
import com.example.homework3.data.network.models.ChatDto

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeFragmentRepository
) : ViewModel() {
    private val _originalChats = MutableStateFlow<List<ChatDto>>(emptyList())
    private val _searchQuery = MutableStateFlow("")
    private val _resourceStatus = MutableStateFlow<Resource<Any>>(Resource.Loader(true))
    val resourceStatus = _resourceStatus.asStateFlow()
    val filteredChats: StateFlow<List<ChatDto>> = combine(
        _originalChats,
        _searchQuery
    ) { chats, query ->
        if (query.isBlank()) {
            chats
        } else {
            chats.filter { chat ->
                chat.owner.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        loadChats()
    }
    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnSearchQueryChanged -> {
                _searchQuery.value = event.query
            }
        }
    }
    private fun loadChats() {
        viewModelScope.launch {
            repository.getChats().collect { resource ->
                when (resource) {
                    is Resource.Success -> {
                        _resourceStatus.value = Resource.Loader(false)
                        _originalChats.value = resource.data ?: emptyList()
                    }
                    is Resource.Error -> {
                        _resourceStatus.value = Resource.Error(resource.errorMessage)
                    }
                    is Resource.Loader -> {
                        _resourceStatus.value = Resource.Loader(resource.isLoading)
                    }
                }
            }
        }
    }
}
