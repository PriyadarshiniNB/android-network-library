package com.example.networklib

import okhttp3.internal.http.HttpMethod

object NetworkHandler {

    suspend inline fun <reified T> request(
        url: String,
        method: HttpMethods = HttpMethods.GET,
        headers: Map<String, String> = emptyMap(),
        body: String? = null
    ): NetworkResult<T> {

        val result = NetworkClient.execute(url, method, headers, body)

        return when (result) {

            is NetworkResult.Success -> {
                try{
                    val parsed : T = JsonParser.parse(result.data)
                    NetworkResult.Success(parsed)

                }catch (e : Exception){
                    NetworkResult.Error("Parsing error")

                }
            }
            is NetworkResult.Error -> result

            NetworkResult.Loading -> NetworkResult.Loading



        }


    }
}