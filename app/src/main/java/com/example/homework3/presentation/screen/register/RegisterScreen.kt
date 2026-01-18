package com.example.homework3.presentation.screen.register

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homework3.R
import com.example.homework3.ui.theme.TBCTheme
import com.example.homework3.ui.theme.White

@Composable
fun RegisterScreen(
    onRegisterClick: (email: String, password: String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                RegisterSideEffect.NavigateBack -> {
                    onBackClick()
                }

                RegisterSideEffect.NavigateToStep2 -> {
                    onRegisterClick(state.email, state.password)
                }

                is RegisterSideEffect.ShowError -> {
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
    RegisterContent(
        onRegisterClick = {
            viewModel.onEvent(
                RegisterEvent.OnNextButtonClick(
                    state.email,
                    state.password
                )
            )
        },
        onBackClick = { viewModel.onEvent(RegisterEvent.OnBackButtonClick) },
        state = state,
        onEmailChange = { email -> viewModel.onEvent(RegisterEvent.OnEmailChange(email)) },
        onPasswordChange = { password -> viewModel.onEvent(RegisterEvent.OnPasswordChange(password)) }
    )
}

@Composable
fun RegisterContent(
    onRegisterClick: () -> Unit,
    onBackClick: () -> Unit,
    state: RegisterState,
    onEmailChange: (email: String) -> Unit,
    onPasswordChange: (password: String) -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(White)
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
            value = state.email,
            onValueChange = {
                onEmailChange(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(2.dp)),
            singleLine = true,
            placeholder = {
                Text(stringResource(R.string.email))
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = state.password,
            onValueChange = {
                onPasswordChange(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(2.dp)),
            singleLine = true,
            placeholder = {
                Text(stringResource(R.string.password))
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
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
                stringResource(R.string.next).uppercase(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun RegisterScreenPreview() {
    TBCTheme {
        RegisterContent(
            onRegisterClick = {},
            onBackClick = {},
            state = RegisterState(),
            {},
            {})
    }
}