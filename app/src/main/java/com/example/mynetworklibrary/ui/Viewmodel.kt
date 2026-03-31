package com.example.mynetworklibrary.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynetworklibrary.data.User
import com.example.networklib.NetworkHandler
import com.example.networklib.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel( private val networkHandler: NetworkHandler) : ViewModel() {
    private val _state = MutableStateFlow<NetworkResult<User>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<User>> = _state
    fun fetchUser() {
        viewModelScope.launch {

            _state.value = NetworkResult.Loading

            val result = networkHandler.request<User>(
                url = "https://jsonplaceholder.typicode.com/users/1"
            )

            _state.value = result
        }
    }
}