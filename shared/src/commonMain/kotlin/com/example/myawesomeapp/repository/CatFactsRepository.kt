package com.example.myawesomeapp.repository

import com.example.myawesomeapp.network.CatFactsApi
import com.example.myawesomeapp.util.Logger

class CatFactsRepository(private val api: CatFactsApi) {

    companion object {
        private const val TAG = "CatFactsRepository"
    }

    suspend fun getCatFacts(): Result<List<String>> = try {
        Logger.d(TAG, "Fetching cat facts...")
        val facts = api.fetchCatFacts()
        Logger.d(TAG, "Successfully fetched ${facts.size} cat facts")
        Result.success(facts)
    } catch (e: Exception) {
        Logger.e(TAG, "Failed to fetch cat facts", e)
        Result.failure(e)
    }
}