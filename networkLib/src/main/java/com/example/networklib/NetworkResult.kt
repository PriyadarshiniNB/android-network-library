package com.example.networklib

sealed class NetworkResult<out T>{

    data class Success<T>(var data : T ): NetworkResult<T>()

    data class Error(var error : String) : NetworkResult<Nothing>()

    object  Loading: NetworkResult<Nothing>()
}