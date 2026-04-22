package com.example.drivingtestapp.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.drivingtestapp.models.Question
import com.google.firebase.firestore.FirebaseFirestore

class QuizViewModel : ViewModel() {

    var questions by mutableStateOf<List<Question>>(emptyList())
    var currentIndex by mutableStateOf(0)

    var selectedAnswers = mutableStateListOf<Int?>()

    var isSubmitted by mutableStateOf(false)

    private val db = FirebaseFirestore.getInstance()

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        db.collection("questions")
            .get()
            .addOnSuccessListener { result ->
                questions = result.toObjects(Question::class.java)

                selectedAnswers.clear()
                repeat(questions.size) {
                    selectedAnswers.add(null)
                }
            }
    }

    fun selectAnswer(index: Int) {
        if (!isSubmitted) {
            selectedAnswers[currentIndex] = index
        }
    }

    fun next() {
        if (currentIndex < questions.size - 1) currentIndex++
    }

    fun prev() {
        if (currentIndex > 0) currentIndex--
    }

    fun submit() {
        isSubmitted = true
    }

    fun reset() {
        isSubmitted = false
        currentIndex = 0
        selectedAnswers.replaceAll { null }
    }

    fun getScore(): Int {
        return questions.indices.count {
            selectedAnswers[it] == questions[it].correct
        }
    }
}