package com.example.mynetworklibrary.di

import com.example.mynetworklibrary.ui.MainViewModel
import com.example.networklib.NetworkHandler

object AppModule {

    val networkHandler : NetworkHandler by lazy {
        NetworkHandler
    }

    fun provideMainViewModel(): MainViewModel {
        return MainViewModel(networkHandler)
    }
}