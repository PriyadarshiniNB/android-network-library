package com.example.networklib

import kotlinx.serialization.json.Json

object JsonParser {

    val json = Json {
        ignoreUnknownKeys = true
    }
    //If JSON has extra fields → ignore them

    inline fun <reified T> parse(jsonString : String) : T {
        return json.decodeFromString(jsonString)
        //converts JSON String to Kotlin Object

    }
}