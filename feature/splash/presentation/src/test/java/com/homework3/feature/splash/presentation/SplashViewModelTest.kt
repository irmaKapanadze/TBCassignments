package com.homework3.feature.splash.presentation

import com.homework3.feature.splash.presentation.common.BaseUnitTest
import junit.framework.TestCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest : BaseUnitTest() {

    private lateinit var viewModel: SplashViewModel

    @Before
    fun setUp() {
        viewModel = SplashViewModel()
    }

    @Test
    fun `given splash started when delay finished then navigate to home`() =
        runTest(testDispatcher) {

            viewModel.onEvent(SplashEvent.OnStartSplash)

            testDispatcher.scheduler.advanceTimeBy(2_000)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = viewModel.sideEffect.first()
            assertEquals(SplashSideEffect.NavigateToHome, sideEffect)
        }


    @Test
    fun `given splash stopped when delay not finished then no navigation happens`() =
        runTest(testDispatcher) {

            viewModel.onEvent(SplashEvent.OnStartSplash)

            testDispatcher.scheduler.advanceTimeBy(1_000)
            viewModel.onEvent(SplashEvent.OnStopSplash)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffects = mutableListOf<SplashSideEffect>()

            val job = launch {
                viewModel.sideEffect.collect {
                    sideEffects.add(it)
                }
            }

            testDispatcher.scheduler.advanceUntilIdle()
            job.cancel()

            TestCase.assertTrue(sideEffects.isEmpty())
        }
    @Test
    fun `given splash not started when stop splash then no crash`() =
        runTest(testDispatcher) {

            viewModel.onEvent(SplashEvent.OnStopSplash)

            testDispatcher.scheduler.advanceUntilIdle()
        }

}