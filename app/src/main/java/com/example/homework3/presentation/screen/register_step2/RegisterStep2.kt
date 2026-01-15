package com.example.homework3.presentation.screen.register_step2

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.homework3.R
import com.example.homework3.presentation.navigation.Screen

@Preview
@Composable
fun RegisterStep2Preview() {
    RegisterStep2Screen(rememberNavController())
}
@Composable
fun RegisterStep2Screen(
  navController: NavController,
  viewModel: RegisterStep2ViewModel= hiltViewModel()
) {
    var expanded by remember { mutableStateOf(true) }
    val email =
        navController
            .previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("email") ?: ""

    val password =
        navController
            .previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("password") ?: ""
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {

                RegisterStep2SideEffect.NavigateBack -> {
                    navController.popBackStack(
                        Screen.Register.route,
                        false
                    )
                }

                RegisterStep2SideEffect.NavigateHome -> {
                    navController.navigate(Screen.HomeScreen.route) {
                        popUpTo(0)
                    }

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
    Column(
        Modifier
            .fillMaxSize()
            .background(White)
            .padding(24.dp, 48.dp)
    ) {
        IconButton(
            onClick = {
               viewModel.onEvent(
                   RegisterStep2Event.OnBackButtonClick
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
            value =state.username,
            onValueChange = {
                viewModel.onEvent(RegisterStep2Event.OnUsernameChange(it))
                },
            placeholder = {
                Text(stringResource(R.string.username))
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black, RoundedCornerShape(2.dp)),
            singleLine = true,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = state.age,
                onValueChange = {
                    viewModel.onEvent(RegisterStep2Event.OnAgeChange(age=it))
                },
                placeholder = {
                    Text(stringResource(R.string.age))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(2.dp))
                    .weight(1f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(16.dp))
            OutlinedTextField(
                value = state.weight,
                onValueChange = {
                    viewModel.onEvent(RegisterStep2Event.OnWeightChange(weight=it))
                },
                placeholder = {
                    Text(stringResource(R.string.weight))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(2.dp))
                    .weight(1f),
                singleLine = true,
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = state.height,
                onValueChange = {
                     viewModel.onEvent(RegisterStep2Event.OnHeightChange(it))
                },
                placeholder = {
                    Text(stringResource(R.string.height))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(2.dp))
                    .weight(1f),
                singleLine = true,
            )
            Spacer(modifier = Modifier.width(16.dp))
            OutlinedTextField(
                value = state.height,
                onValueChange = {
                    viewModel.onEvent(RegisterStep2Event.OnHeightChange(it))
                },
                placeholder = {
                    Text(stringResource(R.string.height))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black, RoundedCornerShape(2.dp))
                    .weight(1f),
                singleLine = true,
            )
            DropdownMenu(
                expanded=true,
                onDismissRequest = { /*TODO*/ },
                Modifier.weight(1f)
            ) {
                DropdownMenuItem(
                    text = { Text("Male") },
                    onClick = { expanded = false }
                )

                DropdownMenuItem(
                    text = { Text("Female") },
                    onClick = { expanded = false }
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
           viewModel.onEvent(RegisterStep2Event.OnRegisterButtonClick(email,password,state.username))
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
    }
}
