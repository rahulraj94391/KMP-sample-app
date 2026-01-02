package com.example.myawesomeapp.network

import com.example.myawesomeapp.model.CatFactsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class CatFactsApi {
    private val client = HttpClient {
        install(Logging) {
            logger = Logger.SIMPLE
        }
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    suspend fun fetchCatFacts(count: Int = 20): List<String> {
        val response: CatFactsResponse = client.get("https://meowfacts.herokuapp.com/") {
            url {
                parameters.append("count", count.toString())
            }
        }.body()
        return response.facts
    }
}