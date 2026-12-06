package com.elfeky.androidnavigation3.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class RegisterViewModel: ViewModel() {
    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()


    init {
        println("Register ViewModel is created")
    }

    fun bump() {
        _counter.value++
    }

    override fun onCleared() {
        super.onCleared()
        println("Register AuthViewModel is cleared")
    }
}