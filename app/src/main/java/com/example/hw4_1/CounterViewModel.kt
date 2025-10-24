package com.example.hw4_1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CounterViewModel : ViewModel() {

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count

    private val _isAuto = MutableStateFlow(false)
    val isAuto: StateFlow<Boolean> = _isAuto

    private var autoJob: Job? = null

    fun increment() {
        _count.value = _count.value + 1
    }

    fun decrement() {
        _count.value = _count.value - 1
    }

    fun reset() {
        _count.value = 0
    }

    fun toggleAuto() {
        val now = !_isAuto.value
        _isAuto.value = now
        if (now) startAutoIncrement() else stopAutoIncrement()
    }

    private fun startAutoIncrement() {
        autoJob?.cancel()
        autoJob = viewModelScope.launch {
            while (true) {
                delay(3000)
                _count.value = _count.value + 1
            }
        }
    }

    private fun stopAutoIncrement() {
        autoJob?.cancel()
        autoJob = null
    }
}
