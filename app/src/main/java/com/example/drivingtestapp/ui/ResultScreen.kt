package com.example.drivingtestapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.drivingtestapp.viewmodel.QuizViewModel

@Composable
fun ResultScreen(
    viewModel: QuizViewModel,
    onBack: () -> Unit
) {

    val questions = viewModel.questions

    if (questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Không có dữ liệu")
        }
        return
    }

    val total = questions.size
    val correct = viewModel.getScore()
    val pass = correct >= 21

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔥 HEADER
        Text(
            text = if (pass) "🎉 ĐẠT" else "❌ KHÔNG ĐẠT",
            color = if (pass) Color(0xFF2E7D32) else Color(0xFFC62828),
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Điểm: $correct / $total",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(16.dp))

        // 🔥 GRID
        Box(modifier = Modifier.weight(1f)) {

            LazyVerticalGrid(
                columns = GridCells.Fixed(5),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {

                items(total) { i ->

                    val user = viewModel.selectedAnswers.getOrNull(i)
                    val correctAns = questions.getOrNull(i)?.correct

                    val color = when {
                        user == null -> Color(0xFFFFF176)       // chưa làm
                        correctAns != null && user == correctAns -> Color(0xFF66BB6A) // đúng
                        else -> Color(0xFFEF5350)              // sai
                    }

                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(color, shape = MaterialTheme.shapes.medium)
                            .clickable {
                                if (i < questions.size) {
                                    viewModel.currentIndex = i
                                    onBack() // quay lại quiz
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${i + 1}")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // 🔥 BUTTON
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Button(
                onClick = { onBack() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Quay lại")
            }

            Button(
                onClick = {
                    viewModel.reset()
                    onBack()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Làm lại")
            }
        }
    }
}