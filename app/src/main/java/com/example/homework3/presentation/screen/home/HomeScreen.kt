package com.example.homework3.presentation.screen.home

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel


@Composable
fun HomeScreen (
    viewModel: HomeViewModel= hiltViewModel()
){
    viewModel.onEvent(println("kk"))
}