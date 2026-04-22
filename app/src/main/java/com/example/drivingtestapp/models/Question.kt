package com.example.drivingtestapp.models

data class Question(
    val id: Int = 0,
    val question: String = "",
    val options: List<String> = emptyList(),
    val correct: Int = 0,
    val image: String = "",
    val isCritical: Boolean = false
)
