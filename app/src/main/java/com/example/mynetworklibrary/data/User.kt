package com.example.mynetworklibrary.data

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id : Int,
    val name : String,
    val email : String

)