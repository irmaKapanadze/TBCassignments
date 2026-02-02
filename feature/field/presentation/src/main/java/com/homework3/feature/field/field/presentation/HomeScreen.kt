package com.homework3.feature.field.field.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.items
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.homework3.core.design.general.AppLoader
import com.homework3.core.design.general.KeyboardTypeUi
import com.homework3.core.design.general.LocalSnackbarHostState
import com.homework3.core.design.general.Radius
import com.homework3.core.design.general.Spacer
import com.homework3.core.design.general.TBCAppAsyncImage
import com.homework3.core.design.general.TBCAppBasicTextField
import com.homework3.core.design.general.TBCAppDivider
import com.homework3.core.design.general.TBCAppGradientButton
import com.homework3.core.design.local_theme.LocalColors
import com.homework3.core.design.local_theme.LocalTypography
import com.homework3.core.design.local_theme.TBCTheme
import com.homework3.feature.field.field.presentation.model.keyboard.Keyboard
import com.homework3.core.presentation.CollectSideEffect
import com.homework3.feature.field.field.presentation.model.field.FieldType
import com.homework3.feature.field.field.presentation.model.field.FieldUi
import com.homework3.core.res.R
import com.homework3.feature.field.field.presentation.mapper.toUi

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
   val snackbarHostState = LocalSnackbarHostState.current

    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.LoadScreen)
    }

    viewModel.sideEffect.CollectSideEffect { effect ->
        when (effect) {
            is HomeSideEffect.ShowMessage -> {
                snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    HomeContent(state, viewModel::onEvent)
}

@Composable
private fun HomeContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
) {
    val colors = LocalColors.current
    val fonts = LocalTypography.current


    Box(Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
                .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 96.dp)
        ) {

            item {
                Row(verticalAlignment = Alignment.CenterVertically) {

                    Icon(
                        painter = painterResource(R.drawable.fingerprint_svgrepo_com),
                        tint = colors.onBackground,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(Spacer.spacing16))

                    Text(
                        text = stringResource(R.string.e_auth).uppercase(),
                        style = fonts.bodyLarge,
                        color = colors.onBackground
                    )

                    Spacer(Modifier.weight(1f))

                    Text(
                        text = stringResource(R.string.register),
                        style = fonts.bodyLarge,
                        color = colors.onBackground
                    )
                }
            }

            items(
                items = state.fieldGroups, key = { group -> group.hashCode() }) { group ->

                Spacer(Modifier.height(Spacer.spacing32))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(3.dp, Radius.radius16, clip = false)
                        .background(colors.primary, Radius.radius16)
                        .padding(24.dp)
                ) {
                    Column {
                        group.forEach { field ->
                            FieldItem(
                                item = field,
                                value = state.values[field.fieldId].orEmpty(),
                                onValueChange = { newValue ->
                                    onEvent(
                                        HomeEvent.OnFieldValueChange(
                                            fieldId = field.fieldId, value = newValue
                                        )
                                    )
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(Spacer.spacing16))
                        }
                    }
                }
            }
        }

        if (state.isLoading) {
            AppLoader(
                modifier = Modifier.size(48.dp).align(Alignment.Center)
            )
        }

        TBCAppGradientButton(
            text = stringResource(R.string.register),
            onClick = { onEvent(HomeEvent.OnSubmit) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 32.dp)
        )
    }
}


@Composable
private fun FieldItem(
    item: FieldUi,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
) {
    val readOnly = item.fieldType == FieldType.CHOOSER
    val keyboardType = item.keyboard ?: Keyboard.TEXT

    TBCAppBasicTextField(
        value = value,
        hint = item.hint,
        modifier = modifier,
        readOnly = readOnly,
        keyboardType = keyboardType.toUi(),
        onValueChange = { newValue ->
            if (keyboardType.toUi() == KeyboardTypeUi.NUMBER) {
                onValueChange(newValue.filter { it.isDigit() })
            } else {
                onValueChange(newValue)
            }
        },
        trailingContent = {
            item.icon?.let { iconRes ->
                TBCAppAsyncImage(
                    model = iconRes,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    )

    Spacer(Modifier.height(Spacer.spacing8))
    TBCAppDivider()
}

@Preview
@Composable
private fun HomeScreenPreview() {
    TBCTheme {
        HomeContent(HomeState()) {}
    }
}


