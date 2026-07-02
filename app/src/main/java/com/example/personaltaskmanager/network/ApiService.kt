package com.example.personaltaskmanager.network

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("api/random")
    fun getRandomQuote(): Call<List<QuoteResponse>>
}