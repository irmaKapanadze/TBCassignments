package com.example.homework3

import app.cash.turbine.test
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.Tour
import com.example.homework3.domain.usecase.TourUseCase
import com.example.homework3.presentation.screen.home.HomeEvent
import com.example.homework3.presentation.screen.home.HomeSideEffect
import com.example.homework3.presentation.screen.home.HomeState
import com.example.homework3.presentation.screen.home.HomeViewModel
import com.example.homework3.presentation.screen.home.mapper.toUi
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import org.junit.Test
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private val tourUseCase: TourUseCase = mockk(relaxed = true)
    private lateinit var viewModel: HomeViewModel

    private val fakeTours = listOf(
        Tour(
            title = "Test tour",
            location = "Tbilisi",
            number = 5000,
            photo="https://picsum.photos/seed/tour1/800/1200",
            price = 100,
            stars = 5
        )
    )
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(tourUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `given success when LoadTours then state updated`() = runTest {
        coEvery { tourUseCase() } returns flowOf(
            Resource.Success(fakeTours)
        )
        viewModel.onEvent(HomeEvent.LoadTours)
        advanceUntilIdle()
        assertEquals(
            fakeTours.map { it.toUi() },
            viewModel.state.value.tours
        )
        assertFalse(viewModel.state.value.isLoading)
    }
    @Test
    fun `given error when LoadTours then error side effect emitted`() = runTest {
        val errorMessage = "Network error"
        coEvery { tourUseCase() } returns flowOf(
            Resource.Error(errorMessage)
        )
        viewModel.onEvent(HomeEvent.LoadTours)
        viewModel.sideEffect.test {
            advanceUntilIdle()
            assertEquals(
                HomeSideEffect.ShowError(errorMessage),
                awaitItem()
            )
        }
        assertFalse(viewModel.state.value.isLoading)
    }
    @Test
    fun `given new ViewModel then state is default`() {
        val state = viewModel.state.value
        assertEquals(HomeState(), state)
    }
    @Test
    fun `given page index when OnPageChanged then current page updated`() {
        val page = 3
        viewModel.onEvent(HomeEvent.OnPageChanged(page))
        assertEquals(page, viewModel.state.value.currentPage)
    }
    @Test
    fun `given loading then success when LoadTours then final state correct`() = runTest {
        coEvery { tourUseCase() } returns flowOf(
            Resource.Loader(true),
            Resource.Success(fakeTours)
        )
        viewModel.onEvent(HomeEvent.LoadTours)
        advanceUntilIdle()
        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(fakeTours.map { it.toUi() }, state.tours)
    }
}

