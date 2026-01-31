package com.example.homework3.presentation.screen.login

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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homework3.R
import com.example.homework3.ui.theme.Black
import com.example.homework3.ui.theme.TBCTheme
import com.example.homework3.ui.theme.local_theme.LocalTBCColors

@Composable
fun LogInScreen(
    onBackClick: () -> Unit,
    onLogInClick: () -> Unit,
    viewModel: LogInViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {

                LogInSideEffect.NavigateBack -> {
                    onBackClick()
                }

                LogInSideEffect.NavigateHome -> {
                    onLogInClick()
                }

                is LogInSideEffect.ShowError -> {
                    Toast.makeText(
                        context,
                        effect.error,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    LogInContent(
        { viewModel.onEvent(LogInEvent.OnBackButtonClick) },
        { viewModel.onEvent(LogInEvent.OnLogInButtonClick(state.email, state.password)) },
        state = state,
        //onEvent gadaawode rogorc punckia!!!!!
        onEmailChanged = { email -> viewModel.onEvent(LogInEvent.OnEmailChange(email)) },
        onPasswordChanged = { password -> viewModel.onEvent(LogInEvent.OnPasswordChange(password)) },
        onIconClick = { viewModel.onEvent(LogInEvent.PasswordVisibilityChange(!state.isPasswordVisible)) }
    )
}

@Composable
fun LogInContent(
    onBackClick: () -> Unit,
    onLogInClick: () -> Unit,
    state: LogInState,
    onEmailChanged: (email: String) -> Unit,
    onPasswordChanged: (password: String) -> Unit,
    onIconClick: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(LocalTBCColors.current.background)
            .padding(24.dp, 48.dp)
    ) {
        IconButton(
            onClick = {
                onBackClick()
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
            text = stringResource(R.string.login),
            fontSize = 36.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily(Font(R.font.comfortaa_light))
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = state.email,
            onValueChange = { onEmailChanged(it) },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black, RoundedCornerShape(2.dp)),
            placeholder = {
                Text(stringResource(R.string.email))
            },
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 18.sp
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = state.password,
            onValueChange = { onPasswordChanged(it) },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black, RoundedCornerShape(2.dp)),
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 18.sp
            ),
            placeholder = {
                Text(stringResource(R.string.password))
            },

            visualTransformation = if (!state.isPasswordVisible) {
                PasswordVisualTransformation()
            } else {
                androidx.compose.ui.text.input.VisualTransformation.None
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            trailingIcon = {
                IconButton(onClick = { onIconClick() }) {
                    if (!state.isPasswordVisible) {
                        Icon(
                            painter = painterResource(id = R.drawable.eye_closed_svgrepo_com),
                            contentDescription = "Eye icon",
                            tint = Color.Black
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.eye_svgrepo_com),
                            contentDescription = "Eye icon",
                            tint = Black
                        )
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                onLogInClick()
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
                stringResource(R.string.login).uppercase(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = White
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun LogInScreenPreview() {
    TBCTheme {
        LogInContent({}, {}, LogInState(), {}, {}, {})
    }
}
