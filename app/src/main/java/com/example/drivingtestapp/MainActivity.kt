package com.example.drivingtestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.drivingtestapp.ui.*
import com.example.drivingtestapp.viewmodel.QuizViewModel
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseApp.initializeApp(this)

        setContent {
            MaterialTheme {
                Surface {

                    var screen by remember { mutableStateOf("menu") }

                    // 🔥 ViewModel dùng chung
                    val quizViewModel: QuizViewModel = viewModel()

                    when (screen) {

                        // MENU
                        "menu" -> MainScreen { clicked ->
                            screen = when (clicked) {
                                "Ôn tập câu hỏi" -> "quiz"
                                "Thi theo bộ đề" -> "quiz"
                                "Đề ngẫu nhiên" -> "quiz"
                                "Các câu bị sai" -> "wrong"
                                "Các biển báo" -> "sign"
                                "Mẹo ghi nhớ" -> "tips"
                                "20 câu điểm liệt" -> "quiz"
                                "Top 50 câu sai" -> "wrong"
                                else -> "menu"
                            }
                        }

                        // QUIZ
                        "quiz" -> QuizScreen(
                            viewModel = quizViewModel,
                            onSubmit = {
                                screen = "result"
                            }
                        )

                        // RESULT
                        "result" -> ResultScreen(
                            viewModel = quizViewModel,
                            onBack = {
                                screen = "quiz"   // 🔥 FIX QUAN TRỌNG
                            }
                        )

                        "wrong" -> WrongScreen()
                        "sign" -> SignScreen()
                        "tips" -> TipsScreen()
                    }
                }
            }
        }
    }
}