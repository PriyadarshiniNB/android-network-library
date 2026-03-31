package com.example.mynetworklibrary.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.mynetworklibrary.data.User
import com.example.networklib.NetworkResult

@Composable
fun MainScreen(viewModel: MainViewModel) {

    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchUser()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        when (state) {

            is NetworkResult.Loading -> {
                CircularProgressIndicator()
            }

            is NetworkResult.Success -> {
                val user = (state as NetworkResult.Success<User>).data

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Name: ${user.name}")
                    Text(text = "Email: ${user.email}")
                }
            }

            is NetworkResult.Error -> {
                val error = (state as NetworkResult.Error).error
                Text(text = "Error: $error")
            }
        }
    }
}