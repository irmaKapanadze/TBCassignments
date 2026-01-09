package com.example.homework3.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.homework3.domain.use_case.user.GetUsersUseCase
import com.example.homework3.presentation.screen.home.model.UserUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {
    private val _sideEffect = Channel<HomeSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<HomeSideEffect> = _sideEffect.receiveAsFlow()
    /*
    ასე არ მინდოდა რომ დამეწერა,გამართული მქონდა ფეიჯინგი.მაგრამ ბოლოს ქლაუდფეარმა დამბლოკა,როგორც მივხვდი,
    რეტროფიტზე.ამიტომ ამუშავებული გამითიშა და მომიწია ბოლოს უცებ ასე მოვქცეულიყავი.ადრე ვაწვდიდი არასაჭირო
    ჰედერს და ძალიან ბევრჯერ რომ გავგზავნე რექვესთი საბოლოოდ დამბლოკა.
     */
    private val mockUsers = listOf(
        UserUi(1, "john.doe@example.com", "John", "Doe", null),
        UserUi(2, "jane.smith@example.com", "Jane", "Smith", null),
        UserUi(3, "alex.brown@example.com", "Alex", "Brown", null),
        UserUi(4, "emily.white@example.com", "Emily", "White", null),
        UserUi(5, "michael.green@example.com", "Michael", "Green", null)
    )
    val users: Flow<PagingData<UserUi>> =
        flowOf(PagingData.from(mockUsers))
            .cachedIn(viewModelScope)

    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.OnProfileInfoButtonClick -> {
                emitSideEffect(HomeSideEffect.NavigateToProfile)
            }
        }
    }
    private fun emitSideEffect(effect: HomeSideEffect) {
        viewModelScope.launch {
            _sideEffect.send(effect)
        }
    }

}