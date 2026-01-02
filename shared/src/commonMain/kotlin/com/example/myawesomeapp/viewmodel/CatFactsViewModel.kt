package com.example.myawesomeapp.viewmodel

// shared/src/commonMain/kotlin/com/example/myawesomeapp/viewmodel/CatFactsViewModel.kt
import com.example.myawesomeapp.repository.CatFactsRepository
import com.example.myawesomeapp.state.CatFactsUiState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CatFactsViewModel(
    private val repository: CatFactsRepository, coroutineScope: CoroutineScope? = null
) {
    private val scope: CoroutineScope = coroutineScope ?: CoroutineScope(Dispatchers.Main)
    private val _uiState = MutableStateFlow<CatFactsUiState>(CatFactsUiState.Loading)
    val uiState: StateFlow<CatFactsUiState> = _uiState

    fun loadCatFacts() {
        scope.launch {
            coroutineScope {
                val result = repository.getCatFacts()
                _uiState.value = result.fold(
                    onSuccess = { CatFactsUiState.Success(it) },
                    onFailure = {
                        CatFactsUiState.Error(it.message ?: "Unknown error")
                    }
                )
            }
        }
    }
}