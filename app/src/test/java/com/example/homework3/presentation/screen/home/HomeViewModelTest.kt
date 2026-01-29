package com.example.homework3.presentation.screen.home

import com.example.homework3.common.BaseUnitTest
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.post.Post
import com.example.homework3.domain.model.story.Story
import com.example.homework3.domain.usecase.post.PostUseCase
import com.example.homework3.domain.usecase.story.StoryUseCase
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest : BaseUnitTest() {

    private lateinit var viewModel: HomeViewModel
    private val postUseCase: PostUseCase = mockk()
    private val storyUseCase: StoryUseCase = mockk()

    @Before
    fun setUp() {
        viewModel = HomeViewModel(
            postUseCase = postUseCase,
            storyUseCase = storyUseCase
        )
    }

    @Test
    fun `given comment change when on comment change then update comment in state`() =
        runTest(testDispatcher) {
            val comment = "Hello world"
            viewModel.onEvent(HomeEvent.OnCommentChange(comment))
            testDispatcher.scheduler.advanceUntilIdle()
            assertEquals(comment, viewModel.state.value.comment)
        }

    @Test
    fun `given loader when load screen then update loading state`() =
        runTest(testDispatcher) {
            every { postUseCase.invoke() } returns flowOf(Resource.Loader(true))
            every { storyUseCase.invoke() } returns flowOf(Resource.Loader(true))
            viewModel.onEvent(HomeEvent.LoadScreen)
            testDispatcher.scheduler.advanceUntilIdle()
            assertTrue(viewModel.state.value.isLoading)
        }


    @Test
    fun `given post success when load screen then update posts in state`() =
        runTest(testDispatcher) {

            val posts = listOf(fakePost())
            every { postUseCase.invoke() } returns flowOf(Resource.Success(posts))
            every { storyUseCase.invoke() } returns flowOf(Resource.Success(emptyList()))

            viewModel.onEvent(HomeEvent.LoadScreen)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(1, viewModel.state.value.posts.size)
            assertFalse(viewModel.state.value.isLoading)
        }

    @Test
    fun `given story success when load screen then update stories in state`() =
        runTest(testDispatcher) {

            val stories = listOf(fakeStory())
            every { postUseCase.invoke() } returns flowOf(Resource.Success(emptyList()))
            every { storyUseCase.invoke() } returns flowOf(Resource.Success(stories))

            viewModel.onEvent(HomeEvent.LoadScreen)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(1, viewModel.state.value.stories.size)
            assertFalse(viewModel.state.value.isLoading)
        }

    @Test
    fun `given post error when load screen then emit show error side effect`() =
        runTest(testDispatcher) {

            val errorMessage = "Error!"
            every { postUseCase.invoke() } returns flowOf(
                Resource.Error(errorMessage)
            )
            every { storyUseCase.invoke() } returns flowOf(
                Resource.Success(emptyList())
            )

            viewModel.onEvent(HomeEvent.LoadScreen)
            testDispatcher.scheduler.advanceUntilIdle()

            val sideEffect = viewModel.sideEffect.first()
            assertTrue(sideEffect is HomeSideEffect.ShowError)
            assertEquals(errorMessage, (sideEffect as HomeSideEffect.ShowError).error)
        }


    @Test
    fun `given story error when load screen then emit show error side effect`() =
        runTest(testDispatcher) {

            val errorMessage = "Story error"
            every { postUseCase.invoke() } returns flowOf(Resource.Success(emptyList()))
            every { storyUseCase.invoke() } returns flowOf(Resource.Error(errorMessage))

            viewModel.onEvent(HomeEvent.LoadScreen)
            testDispatcher.scheduler.advanceUntilIdle()

            val effect = viewModel.sideEffect.first()
            assertTrue(effect is HomeSideEffect.ShowError)
            assertEquals(errorMessage, (effect as HomeSideEffect.ShowError).error)
        }


    private fun fakePost(): Post {
        return Post(
            id = 1,
            author = "Author",
            description = "Description",
            date = 0L,
            avatar = "",
            photos = emptyList(),
            likes = 0,
            comments = 0
        )
    }

    private fun fakeStory(): Story {
        return Story(
            id = 1,
            title = "Story",
            photo = ""
        )
    }

}
