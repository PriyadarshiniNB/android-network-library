package com.example.mynetworklibrary.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mynetworklibrary.di.AppModule

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = AppModule.provideMainViewModel()

        setContent {
            MainScreen(viewModel = viewModel)
        }

    }
}