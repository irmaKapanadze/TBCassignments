package com.example.homework3.presentation.screen.home

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.MessageResponse
import com.example.homework3.domain.usecase.MessageUseCase
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    private lateinit var orderUseCase: MessageUseCase
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)

        orderUseCase = mockk()
        viewModel = HomeViewModel(
            ordersUseCase = orderUseCase
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }

    @Test
    fun `when screen starts and loader emitted then loading is true`() = runTest {
        val flow: Flow<Resource<MessageResponse>> = flow {
            emit(Resource.Loader(true))
        }
        every { orderUseCase() } returns flow

        viewModel.onEvent(HomeEvent.OnScreenStart)
        advanceUntilIdle()

        assert(viewModel.state.value.isLoading)
    }

    @Test
    fun `when error emitted then show error side effect is sent`() = runTest {
        val errorMessage = "Something went wrong"
        val flow: Flow<Resource<MessageResponse>> = flow {
            emit(Resource.Error(errorMessage))
        }
        every { orderUseCase() } returns flow
        viewModel.onEvent(HomeEvent.OnScreenStart)
        val sideEffect = viewModel.sideEffect.first()
        assertTrue(
            sideEffect is HomeSideEffect.ShowError &&
                    sideEffect.message == errorMessage
        )
    }

    @Test
    fun `when success emitted and status selected then orders are shown`() = runTest {
        val response = MessageResponse(
            data = listOf(
                testOrder("1", "ACTIVE"),
                testOrder("2", "COMPLETED")
            )
        )

        val flow: Flow<Resource<MessageResponse>> = flow {
            emit(Resource.Success(response))
        }

        every { orderUseCase() } returns flow

        viewModel.onEvent(HomeEvent.OnScreenStart)
        advanceUntilIdle()
        viewModel.onEvent(HomeEvent.OnStatusSelected("ACTIVE"))
        val state = viewModel.state.value
        assertTrue(state.orders.size == 1)
        assertTrue(state.orders.first().status == "ACTIVE")
    }

    @Test
    fun `when details clicked then bottom sheet opens and order selected`() = runTest {
        viewModel.onEvent(HomeEvent.OnDetailsClick(orderId = "123"))

        val state = viewModel.state.value
        assertTrue(state.showBottomSheet)
        assertTrue(state.selectedOrder == "123")
    }

    @Test
    fun `when close bottom sheet event then bottom sheet closes`() = runTest {
        viewModel.onEvent(HomeEvent.OnDetailsClick("123"))
        assertTrue(viewModel.state.value.showBottomSheet)
        viewModel.onEvent(HomeEvent.CloseBottomSheet)
        assertTrue(viewModel.state.value.showBottomSheet.not())
    }

    @Test
    fun `when temp status selected then tempSelectedStatus updated`() = runTest {
        viewModel.onEvent(HomeEvent.OnTempStatusSelected("COMPLETED"))

        assertTrue(viewModel.state.value.tempSelectedStatus == "COMPLETED")
    }

    @Test
    fun `when status selected then orders are filtered`() = runTest {
        val response = MessageResponse(
            data = listOf(
                testOrder("1", "ACTIVE"),
                testOrder("2", "COMPLETED")
            )
        )

        val flow: Flow<Resource<MessageResponse>> = flow {
            emit(Resource.Success(response))
        }

        every { orderUseCase() } returns flow

        viewModel.onEvent(HomeEvent.OnScreenStart)
        advanceUntilIdle()

        viewModel.onEvent(HomeEvent.OnStatusSelected("COMPLETED"))

        val state = viewModel.state.value
        assertTrue(state.orders.size == 1)
        assertTrue(state.orders.first().status == "COMPLETED")
    }
}



