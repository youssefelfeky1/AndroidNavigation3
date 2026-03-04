package com.elfeky.androidnavigation3.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoDetailViewModel(
    private val todo: String
): ViewModel() {
    private val _state = MutableStateFlow(TodoDetailState(todo))
    val state = _state.asStateFlow()

    init {
        println("TodoDetailViewModel is initialized for $todo")
    }

    override fun onCleared() {
        super.onCleared()
        println("TodoDetailViewModel is cleared for $todo")
    }
}

data class TodoDetailState(
    val todo: String
)