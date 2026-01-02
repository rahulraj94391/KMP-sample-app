package com.example.myawesomeapp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CatFactsResponse(
    @SerialName("data")
    val facts: List<String>
)

