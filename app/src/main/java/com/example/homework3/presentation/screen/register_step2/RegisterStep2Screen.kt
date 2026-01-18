package com.example.homework3.presentation.screen.register_step2

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homework3.R
import com.example.homework3.ui.theme.TBCTheme

@Composable
fun RegisterStep2Screen(
    email: String,
    password: String,
    onBackClick: () -> Unit,
    onRegisterClick: () -> Unit,
    viewModel: RegisterStep2ViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {

                RegisterStep2SideEffect.NavigateBack -> {
                    onBackClick()
                }

                RegisterStep2SideEffect.NavigateHome -> {
                    onRegisterClick()

                }

                is RegisterStep2SideEffect.ShowError -> {
                    Toast.makeText(
                        context,
                        effect.error,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    DisposableEffect(Unit) {
        onDispose {

        }
    }
    RegisterStep2Content(
        onBackClick = { viewModel.onEvent(RegisterStep2Event.OnBackButtonClick) },
        onRegisterClick = {
            viewModel.onEvent(
                RegisterStep2Event.OnRegisterButtonClick(
                    email,
                    password,
                    state.username
                )
            )
        },
        state = state,
        onUsernameChanged = { username ->
            viewModel.onEvent(
                RegisterStep2Event.OnUsernameChange(
                    username
                )
            )
        })
}

@Composable
fun RegisterStep2Content(
    onBackClick: () -> Unit,
    onRegisterClick: () -> Unit,
    state: RegisterStep2State,
    onUsernameChanged: (username: String) -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp, 48.dp)
    ) {
        IconButton(
            onClick = {
                onBackClick()
            },
            Modifier.padding(4.dp)
        ) {
            Image(
                painterResource(R.drawable.union_3),
                null,
                Modifier.size(24.dp, 24.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.register),
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = state.username,
            onValueChange = {
                onUsernameChanged(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(2.dp)),
            singleLine = true,
            placeholder = {
                Text(stringResource(R.string.username))
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            buildAnnotatedString {
                append(stringResource(R.string.content1))
                append(" ")
                withStyle(
                    SpanStyle(
                        textDecoration = TextDecoration.Underline,
                        color = Color.Black
                    )
                ) {
                    append(stringResource(R.string.content2))
                }
                append(" ")
                append(stringResource(R.string.content3))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                onRegisterClick()
            },
            modifier = Modifier
                .height(52.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            )
        ) {
            Text(
                stringResource(R.string.register).uppercase(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Box(
            modifier=Modifier.fillMaxSize().offset(0.dp,48.dp),
            contentAlignment = Alignment.Center
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            }
        }
    }
}

@Preview
@Composable
fun RegisterStep2ScreenPreview(){
    TBCTheme {
        RegisterStep2Content({},{},RegisterStep2State(),{})
    }
}