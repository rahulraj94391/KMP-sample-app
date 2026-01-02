package com.example.myawesomeapp.di

import com.example.myawesomeapp.network.CatFactsApi
import com.example.myawesomeapp.repository.CatFactsRepository
import com.example.myawesomeapp.viewmodel.CatFactsViewModel
import kotlinx.coroutines.CoroutineScope

fun provideCatFactsViewModel(coroutineScope: CoroutineScope? = null): CatFactsViewModel {
    val api = CatFactsApi()
    val repository = CatFactsRepository(api)
    return CatFactsViewModel(repository, coroutineScope)
}




