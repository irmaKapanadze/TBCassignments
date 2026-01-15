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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.homework3.R
import com.example.homework3.presentation.navigation.Screen
import androidx.compose.runtime.getValue

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {

                RegisterSideEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                RegisterSideEffect.NavigateToStep2 -> {
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("email", state.email)

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("password", state.password)

                    navController.navigate(Screen.RegisterStep2.route)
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
    Column(
        Modifier
            .fillMaxSize()
            .background(White)
            .padding(24.dp, 48.dp)
    ) {
        IconButton(
            onClick = {
                viewModel.onEvent(
                    RegisterEvent.OnBackButtonClick
                )
            },
            Modifier.padding(4.dp)
        ) {
            Image(
                painterResource(R.drawable.left_arrow_svgrepo_com),
                null,
                Modifier.size(24.dp, 24.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.register),
            fontSize = 36.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily(Font(R.font.comfortaa_light))
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = state.email,
            onValueChange = {
                viewModel.onEvent(RegisterEvent.OnEmailChange(it))
            },
            placeholder = {
                Text(stringResource(R.string.email))
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Black, RoundedCornerShape(2.dp)),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = state.password,
            onValueChange = {
                viewModel.onEvent(RegisterEvent.OnPasswordChange(it))
            },
            placeholder = {
                Text(stringResource(R.string.password))
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black, RoundedCornerShape(2.dp)),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                viewModel.onEvent(
                    RegisterEvent.OnNextButtonClick(
                        email = state.email,
                        password = state.password
                    )
                )
            },
            modifier = Modifier
                .height(52.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Black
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
