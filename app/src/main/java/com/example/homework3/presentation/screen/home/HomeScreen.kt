package com.example.homework3.presentation.screen.home

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.homework3.R
import com.example.homework3.presentation.screen.home.model.category.CategoryUi
import com.example.homework3.presentation.screen.home.model.clothing.ClothingUi
import com.example.homework3.ui.theme.TBCTheme
import com.example.homework3.ui.theme.backgroundGradient

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onLogOutClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.OnScreenStart)
    }
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {

                HomeSideEffect.NavigateToHome -> {
                    onLogOutClick()
                }

                is HomeSideEffect.ShowError -> {
                    Toast.makeText(
                        context,
                        effect.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    HomeContent(
        state = state,
        categoryClick = { id -> viewModel.onEvent(HomeEvent.OnCategorySelected(id)) },
        onLogOutClick = {viewModel.onEvent(HomeEvent.Logout)}
    )
}

@Composable
fun HomeContent(
    state: HomeState,
    categoryClick: (category: Int) -> Unit,
    onLogOutClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .padding(24.dp, 36.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp) 
        ) {

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.categories.size) { index ->
                    val category = state.categories[index]
                    CategoryItem(
                        category = category,
                        isSelected = category.id == state.selectedCategoryId,
                        onClick = {
                            categoryClick(category.id)
                        }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            if (state.isLoading) {
                CircularProgressIndicator()
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(state.clothes.size) { index ->
                    val clothing = state.clothes[index]
                    ClothingItem(clothingUi = clothing)
                }
            }
        }

        Button(
            onClick = { onLogOutClick() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(52.dp),

            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        ) {
            Text(
                stringResource(R.string.log_out).uppercase(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}


@Composable
fun CategoryItem(
    category: CategoryUi,
    isSelected: Boolean,
    onClick: () -> Unit,
) {

    val bgColor = if (isSelected)
        MaterialTheme.colorScheme.primaryContainer
    else
        MaterialTheme.colorScheme.secondary

    val textColor = if (isSelected)
        MaterialTheme.colorScheme.onPrimaryContainer
    else
        MaterialTheme.colorScheme.onSecondary

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(horizontal = 22.dp, vertical = 18.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (category.emoji != "") {
                Text(text = category.emoji, fontSize = 18.sp)
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = category.title,
                color = textColor,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun ClothingItem(
    clothingUi: ClothingUi,
) {
    Column {
        Box(
            Modifier
                .clip(RoundedCornerShape(25.dp))
                .height(250.dp)
        ) {
            AsyncImage(
                model = clothingUi.image,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                Modifier
                    .size(36.dp)
                    .align(Alignment.BottomStart)
                    .offset(16.dp, (-16).dp)
                    .clip(RoundedCornerShape(36.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .padding(12.dp)
            ) {
                Image(
                    modifier = Modifier.fillMaxSize(),
                    painter = painterResource(id = R.drawable.path),
                    contentDescription = null
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = clothingUi.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.W400,
            color = MaterialTheme.colorScheme.onSecondary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(
                id = R.string.price_format,
                clothingUi.price
            ),
            fontSize = 16.sp,
            fontWeight = FontWeight.W700,
            color = MaterialTheme.colorScheme.onSecondary
        )
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    TBCTheme {
        HomeContent(
            categoryClick = {}, onLogOutClick = {},
            state =HomeState()
        ) 
    }
}