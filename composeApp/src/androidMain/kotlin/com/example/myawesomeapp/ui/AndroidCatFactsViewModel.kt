package com.example.myawesomeapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myawesomeapp.di.provideCatFactsViewModel
import com.example.myawesomeapp.state.CatFactsUiState
import kotlinx.coroutines.flow.StateFlow

class AndroidCatFactsViewModel : ViewModel() {

    private val sharedViewModel = provideCatFactsViewModel(viewModelScope)

    val uiState: StateFlow<CatFactsUiState> = sharedViewModel.uiState

    fun loadCatFacts() {
        sharedViewModel.loadCatFacts()
    }

    fun refresh() {
        loadCatFacts()
    }
}

