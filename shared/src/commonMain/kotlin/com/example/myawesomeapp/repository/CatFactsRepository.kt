package com.example.myawesomeapp.repository

import com.example.myawesomeapp.network.CatFactsApi

class CatFactsRepository(private val api: CatFactsApi) {
    suspend fun getCatFacts(): Result<List<String>> = try {
        Result.success(api.fetchCatFacts())
    } catch (e: Exception) {
        Result.failure(e)
    }
}