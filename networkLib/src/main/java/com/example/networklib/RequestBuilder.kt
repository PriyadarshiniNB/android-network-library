package com.example.networklib

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

class RequestBuilder{

    fun builderRequest(
        url : String,
        method : HttpMethods,
        headers : Map<String, String> = emptyMap(),
        body : String? = null
    ) : Request {

        //RequestBuilder makes: Proper API Request (OkHttp Request)

        val builder = Request.Builder().url(url)
        //Start building request with URL

        headers.forEach { (key,  value)->
            builder.addHeader(key, value)
            //Adds headers one by one
        }

        when (method) {
            HttpMethods.GET -> builder.get()

            HttpMethods.POST -> {
                val requestBody = body?.toRequestBody("application/json".toMediaTypeOrNull())
                builder.post(requestBody?: "".toRequestBody())

                //"application/json" -> "I am sending JSON data"
                //.toMediaTypeOrNull() -> type json to media type - OkHttp needs this format
            }

            HttpMethods.PUT -> {
                val requestBody = body?.toRequestBody("application/json".toMediaTypeOrNull())
                builder.put(requestBody?: "".toRequestBody())
            }

            HttpMethods.DELETE -> builder.delete()

        }

        return builder.build()

    }
}