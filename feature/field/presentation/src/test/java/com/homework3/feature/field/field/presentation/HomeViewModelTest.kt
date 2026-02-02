package com.homework3.feature.field.field.presentation

import app.cash.turbine.test
import com.homework3.core.domain.Resource
import com.homework3.feature.field.domain.model.Field
import junit.framework.TestCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import org.junit.Before
import kotlinx.coroutines.test.advanceUntilIdle
import com.homework3.feature.field.domain.usecase.field.FieldUseCase
import com.homework3.feature.field.domain.usecase.field_validate.SubmitFieldsUseCase
import com.homework3.feature.field.field.presentation.common.BaseUnitTest
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest : BaseUnitTest() {

    private lateinit var fieldUseCase: FieldUseCase
    private lateinit var submitFieldsUseCase: SubmitFieldsUseCase

    private lateinit var viewModel: HomeViewModel

    @Before
    fun init() {
        fieldUseCase = mockk()
        submitFieldsUseCase = mockk()

        viewModel = HomeViewModel(
            fieldUseCase = fieldUseCase,
            submitFieldsUseCase = submitFieldsUseCase
        )
    }

    @Test
    fun `GIVEN loader state WHEN load screen THEN isLoading true`() = runTest {
        // given
        every { fieldUseCase.invoke() } returns flowOf(
            Resource.Loader(true)
        )

        // when
        viewModel.onEvent(HomeEvent.LoadScreen)
        advanceUntilIdle()

        // then
        TestCase.assertTrue(viewModel.state.value.isLoading)
    }

    @Test
    fun `GIVEN success response WHEN load screen THEN fieldGroups updated`() = runTest {
        // given
        val fieldDomain = mockk<Field>(relaxed = true)
        val domainGroups = listOf(
            listOf(fieldDomain)
        )

        every { fieldUseCase.invoke() } returns flowOf<Resource<List<List<Field>>>>(
            Resource.Success(domainGroups)
        )

        // when
        viewModel.onEvent(HomeEvent.LoadScreen)
        advanceUntilIdle()

        // then
        val state = viewModel.state.value
        TestCase.assertFalse(state.isLoading)
        TestCase.assertEquals(1, state.fieldGroups.size)
    }

    @Test
    fun `GIVEN error response WHEN load screen THEN error side effect emitted`() = runTest {
        //given
        every { fieldUseCase.invoke() } returns flowOf<Resource<List<List<Field>>>>(
            Resource.Error("load error")
        )

        // when/then
        viewModel.sideEffect.test {
            viewModel.onEvent(HomeEvent.LoadScreen)
            advanceUntilIdle()

            val effect = awaitItem()
            assertEquals(
                HomeSideEffect.ShowMessage("load error"),
                effect
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `GIVEN loading state WHEN load screen THEN isLoading true`() = runTest {
        // given
        every { fieldUseCase.invoke() } returns flowOf<Resource<List<List<Field>>>>(
            Resource.Loader(true)
        )

        // when
        viewModel.onEvent(HomeEvent.LoadScreen)
        advanceUntilIdle()

        // then
        TestCase.assertTrue(viewModel.state.value.isLoading)
    }

    @Test
    fun `GIVEN field id and value WHEN field value changes THEN state values updated`() {
        // given
        val fieldId = 10
        val value = "Nick"

        // when
        viewModel.onEvent(
            HomeEvent.OnFieldValueChange(
                fieldId = fieldId,
                value = value
            )
        )

        // then
        val state = viewModel.state.value
        TestCase.assertEquals(value, state.values[fieldId])
    }

    @Test
    fun `GIVEN valid submit WHEN submit THEN success side effect emitted`() = runTest {
        // given
        val fieldDomain = mockk<Field>(relaxed = true)
        val domainGroups = listOf(
            listOf(fieldDomain)
        )

        every { fieldUseCase.invoke() } returns flowOf<Resource<List<List<Field>>>>(
            Resource.Success(domainGroups)
        )

        every {
            submitFieldsUseCase.invoke(any(), any())
        } returns Resource.Success(emptyMap())

        // when
        viewModel.onEvent(HomeEvent.LoadScreen)
        advanceUntilIdle()

        // then
        viewModel.sideEffect.test {
            viewModel.onEvent(HomeEvent.OnSubmit)

            val effect = awaitItem()
            assertEquals(
                HomeSideEffect.ShowMessage("registration successful"),
                effect
            )
            cancelAndIgnoreRemainingEvents()
        }
    }



    @Test
    fun `GIVEN submit error WHEN submit THEN error side effect emitted`() = runTest {
        // given
        every {
            submitFieldsUseCase.invoke(any(), any())
        } returns Resource.Error("submit error")

        // when/then
        viewModel.sideEffect.test {
            viewModel.onEvent(HomeEvent.OnSubmit)

            val effect = awaitItem()
            assertEquals(
                HomeSideEffect.ShowMessage("submit error"),
                effect
            )

            TestCase.assertFalse(viewModel.state.value.isLoading)

            cancelAndIgnoreRemainingEvents()
        }
    }

}