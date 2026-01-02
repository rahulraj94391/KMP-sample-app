package com.example.myawesomeapp.state

sealed class CatFactsUiState {
    object Loading : CatFactsUiState()
    data class Success(val facts: List<String>) : CatFactsUiState()
    data class Error(val message: String) : CatFactsUiState()
}
