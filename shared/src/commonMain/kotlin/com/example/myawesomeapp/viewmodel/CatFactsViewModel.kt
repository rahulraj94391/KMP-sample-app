package com.example.myawesomeapp.viewmodel

import com.example.myawesomeapp.repository.CatFactsRepository
import com.example.myawesomeapp.state.CatFactsUiState
import com.example.myawesomeapp.util.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CatFactsViewModel(
    private val repository: CatFactsRepository,
    coroutineScope: CoroutineScope? = null
) {
    companion object {
        private const val TAG = "CatFactsViewModel"
    }

    private val scope: CoroutineScope = coroutineScope ?: CoroutineScope(Dispatchers.Main)
    private val _uiState = MutableStateFlow<CatFactsUiState>(CatFactsUiState.Loading)
    val uiState: StateFlow<CatFactsUiState> = _uiState

    fun loadCatFacts() {
        Logger.d(TAG, "Loading cat facts...")
        _uiState.value = CatFactsUiState.Loading

        scope.launch {
            val result = repository.getCatFacts()
            _uiState.value = result.fold(
                onSuccess = { facts ->
                    Logger.i(TAG, "State updated to Success with ${facts.size} facts")
                    CatFactsUiState.Success(facts)
                },
                onFailure = { error ->
                    Logger.e(TAG, "State updated to Error: ${error.message}", error)
                    CatFactsUiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}