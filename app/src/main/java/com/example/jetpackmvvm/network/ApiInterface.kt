package com.example.jetpackmvvm.network

import com.example.jetpackmvvm.models.Tweet
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers

interface ApiInterface {
    @GET("/v3/b/695dff4dae596e708fca7cfd?meta=false")
    suspend fun getTweets(@Header("X-JSON-Path") category : String) : Response<List<Tweet>> //dynamic header

    @GET("/v3/b/695dff4dae596e708fca7cfd?meta=false")
    @Headers("X-JSON-Path:tweets..category") //static header
    suspend fun getCategories() : Response<List<String>>
}