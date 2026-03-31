package com.example.networklib

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

object NetworkClient {
    private val client = OkHttpClient.Builder() // his creates a network engine
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        //If server doesn’t respond in 30 sec → fail

        .addInterceptor { chain ->
            val request = chain.request()
            println("➡️ ${request.method} ${request.url}")
            val response = chain.proceed(request)
            println("⬅️ ${response.code}")
            response
        }
        .build()
    //This is like a logger


    private val requestBuilder = RequestBuilder()
    //Used to create request (GET/POST etc)

    suspend fun execute(
        url : String,
        method : HttpMethods,
        headers: Map<String, String> = emptyMap(),
        body : String?= null) : NetworkResult<String>{

        return withContext(Dispatchers.IO){
            val request = requestBuilder.builderRequest(url, method, headers,body)
            //Converts your inputs into actual HTTP request

            try {
                val response = retry(request)
                //If API fails → try again (max 3 times)

                val bodyString = response.body?.string()
                //Converts response → String

                if (response.isSuccessful && bodyString != null) {
                    NetworkResult.Success(bodyString)
                } else {
                    val errorMsg = bodyString ?: response.message
                    NetworkResult.Error(errorMsg)
                }
            } catch(e : Exception){
                NetworkResult.Error("HTTP Error Unknown error")
            }
        }

    }

    private fun retry(request: Request, maxRetry: Int = 3) : Response {

        var attempt = 0
        var exception : Exception? = null

        while(attempt < maxRetry){
            try{
                return client.newCall(request).execute()
            } catch(e : Exception) {
                exception = e
                attempt++
            }
        }

        throw exception ?: Exception("Retry failed")


    }

}