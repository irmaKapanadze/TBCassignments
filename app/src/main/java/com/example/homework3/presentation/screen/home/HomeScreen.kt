package com.example.homework3.presentation.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.homework3.R
import com.example.homework3.presentation.screen.home.model.post.PostUi
import com.example.homework3.presentation.screen.home.model.story.StoryUi
import com.example.homework3.presentation.util.CollectSideEffect
import com.example.homework3.presentation.util.formatDate
import com.example.homework3.ui.theme.general.AppAsyncImage
import com.example.homework3.ui.theme.general.AppLoader
import com.example.homework3.ui.theme.general.LocalSnackbarHostState
import com.example.homework3.ui.theme.theme.LocalColors
import com.example.homework3.ui.theme.theme.LocalTypography
import com.example.homework3.ui.theme.general.Radius
import com.example.homework3.ui.theme.general.Spacer

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { state.stories.size }
    )
    val snackbarHostState = LocalSnackbarHostState.current

    viewModel.sideEffect.CollectSideEffect { effect ->
        when (effect) {
            is HomeSideEffect.ShowError -> {
                snackbarHostState.showSnackbar(effect.error)
            }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.LoadScreen)
    }

    HomeContent(state, pagerState, onEvent = viewModel::onEvent)
}

@Composable
fun HomeContent(
    state: HomeState,
    pagerState: PagerState,
    onEvent: (HomeEvent) -> Unit,
) {
    val colors = LocalColors.current
    Box(contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
                .padding(vertical = 68.dp, horizontal = 16.dp)

        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.height(220.dp),
                        pageSize = PageSize.Fixed(160.dp),
                        pageSpacing = 16.dp
                    ) { page ->
                        StoryCard(state.stories[page])
                    }
                    Spacer(modifier = Modifier.height(Spacer.spacing24))
                }
                items(state.posts.size) { index ->
                    val post = state.posts[index]
                    PostCard(item = post, state, onEvent)
                }
            }
        }
        if (state.isLoading) {
            AppLoader()
        }
    }
}

@Composable
fun StoryCard(item: StoryUi) {
    val type = LocalTypography.current
    val colors = LocalColors.current
    Box(
        Modifier
            .fillMaxSize()
            .drawBehind {
                drawRoundRect(
                    color = colors.primary,
                    cornerRadius = CornerRadius(24f, 24f),
                    size = size.copy(
                        width = size.width,
                        height = size.height
                    ),
                    topLeft = Offset(0f, 8f)
                )
            }
            .clip(Radius.radius24),
        contentAlignment = Alignment.BottomStart
    ) {
        AppAsyncImage(
            modifier = Modifier.fillMaxSize(),
            model = item.photo
        )
        Column(Modifier.padding(16.dp)) {
            Text(
                text = item.title,
                style = type.headlineSmall,
                color = colors.onSecondary
            )
        }
    }
}

@Composable
fun PostCard(item: PostUi, state: HomeState, onEvent: (HomeEvent) -> Unit) {
    val colors = LocalColors.current
    val type = LocalTypography.current

    Box(
        Modifier
            .fillMaxWidth()
            .clip(Radius.radius24)
            .background(colors.primary)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(vertical = 24.dp)
                .fillMaxSize()
        ) {
            Row(Modifier.padding(horizontal = 24.dp)) {
                AppAsyncImage(
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(64.dp),
                    model = item.avatar
                )
                Spacer(Modifier.width(Spacer.spacing16))
                Column {
                    Text(item.author, style = type.headlineSmall, color = colors.onBackground)
                    Spacer(Modifier.height(Spacer.spacing4))
                    Text(
                        formatDate(item.date),
                        style = type.headlineSmall,
                        color = colors.onBackground
                    )
                }
            }
            Text(
                text = item.description,
                style = type.headlineSmall,
                color = colors.onBackground,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            if (item.photos.isNotEmpty()) {
                PostImages(item.photos)
            }

            Spacer(Modifier.height(Spacer.spacing4))
            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                thickness = 1.dp,
                color = colors.onPrimary
            )
            Spacer(Modifier.height(Spacer.spacing4))
            Row(Modifier.padding(horizontal = 24.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.shape_4),
                    contentDescription = null
                )
                Spacer(Modifier.width(Spacer.spacing8))
                Text(
                    text = stringResource(R.string.comments, item.comments),
                    modifier = Modifier.align(
                        Alignment.CenterVertically
                    ),
                    color = colors.onBackground
                )
                Spacer(Modifier.weight(1f))
                Image(
                    painter = painterResource(id = R.drawable.heart_icon),
                    contentDescription = null
                )
                Spacer(Modifier.width(Spacer.spacing8))
                Text(
                    text = stringResource(R.string.likes, item.likes),
                    modifier = Modifier.align(
                        Alignment.CenterVertically
                    ),
                    color = colors.onBackground
                )
                Spacer(Modifier.weight(1f))
                Image(
                    painter = painterResource(id = R.drawable.combined_shape),
                    contentDescription = null
                )
                Spacer(Modifier.width(Spacer.spacing8))
                Text(
                    text = stringResource(R.string.share),
                    modifier = Modifier.align(
                        Alignment.CenterVertically
                    ),
                    color = colors.onBackground
                )
            }
            Spacer(Modifier.height(Spacer.spacing4))
            Divider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = colors.onPrimary
            )
            Spacer(Modifier.height(Spacer.spacing4))
            Row(
                Modifier.padding(horizontal = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppAsyncImage(
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(48.dp),
                    model = item.avatar
                )
                Spacer(Modifier.width(Spacer.spacing16))
                Box(
                    Modifier
                        .clip(Radius.radius12)
                        .fillMaxWidth()
                        .background(colors.secondaryContainer)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextField(
                            value = state.comment,
                            onValueChange = { onEvent(HomeEvent.OnCommentChange(it)) },
                            placeholder = {
                                Text(
                                    text = stringResource(R.string.write_comment),
                                    style = type.bodyMedium,
                                    color = colors.onPrimary
                                )
                            },
                            singleLine = true,
                            shape = Radius.radius24,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = colors.surfaceVariant,
                                unfocusedContainerColor = colors.surfaceVariant,
                                disabledContainerColor = colors.surfaceVariant,
                                focusedTextColor = colors.onBackground,
                                unfocusedTextColor = colors.onBackground,
                                cursorColor = colors.onBackground,
                                focusedIndicatorColor = colors.surfaceVariant,
                                unfocusedIndicatorColor = colors.surfaceVariant,
                                disabledIndicatorColor = colors.surfaceVariant
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                        )
                        Spacer(modifier = Modifier.width(Spacer.spacing4))
                        Image(
                            painter = painterResource(id = R.drawable.path_5),
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PostImages(
    photos: List<String>,
) {
    when (photos.size) {
        1 -> OneImage(photos[0])
        2 -> TwoImages(photos)
        3 -> ThreeImages(photos)
        else -> Unit
    }
}

@Composable
fun OneImage(photo: String) {
    PostImage(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(horizontal = 16.dp),
        photo = photo
    )
}

@Composable
fun TwoImages(photos: List<String>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        photos.take(2).forEach { photo ->
            PostImage(
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp),
                photo = photo
            )
        }
    }
}

@Composable
fun ThreeImages(photos: List<String>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        PostImage(
            modifier = Modifier
                .weight(1f)
                .height(220.dp),
            photo = photos[0]
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PostImage(
                modifier = Modifier
                    .width(120.dp)
                    .height(106.dp),
                photo = photos[1]
            )
            PostImage(
                modifier = Modifier
                    .width(120.dp)
                    .height(106.dp),
                photo = photos[2]
            )
        }
    }
}

@Composable
fun PostImage(
    modifier: Modifier,
    photo: String,
) {
    AsyncImage(
        modifier = modifier.clip(Radius.radius12),
        model = photo,
        placeholder = painterResource(R.drawable.ic_launcher_background),
        error = painterResource(R.drawable.ic_launcher_background),
        fallback = painterResource(R.drawable.ic_launcher_background),
        contentDescription = null,
        contentScale = ContentScale.Crop
    )
}
