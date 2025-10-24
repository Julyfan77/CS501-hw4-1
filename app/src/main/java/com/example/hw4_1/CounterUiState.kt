package com.example.hw4_1

data class CounterUiState(
    val counter: Int = 0,
    val stepSize: Int = 1
) {
    val isBelowZero: Boolean get() = counter < 0
    val isGoalReached: Boolean get() = counter >= 100
}