package com.example.drivingtestapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.drivingtestapp.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onSubmit: () -> Unit
) {
    val questions = viewModel.questions
    val index = viewModel.currentIndex

    if (questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Đang tải...")
        }
        return
    }

    val q = questions[index]

    Column(Modifier.fillMaxSize()) {

        // 🔥 HEADER
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Đúng: ${viewModel.getScore()}/${questions.size}")

            Text(
                "Chấm điểm",
                color = Color.Blue,
                modifier = Modifier.clickable {
                    onSubmit()   // ✅ FIX QUAN TRỌNG
                }
            )
        }

        // 🔥 TAB CÂU
        Row(
            Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp)
        ) {
            questions.forEachIndexed { i, _ ->

                val answered = viewModel.selectedAnswers[i] != null

                val bgColor = when {
                    i == index -> Color.Blue
                    answered -> Color(0xFF4CAF50) // xanh nếu đã chọn
                    else -> Color.LightGray
                }

                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(50.dp)
                        .background(bgColor, shape = CircleShape)
                        .clickable { viewModel.currentIndex = i },
                    contentAlignment = Alignment.Center
                ) {
                    Text("${i + 1}", color = Color.White)
                }
            }
        }

        Divider()

        // 🔥 CÂU HỎI
        Column(Modifier.padding(16.dp)) {

            Text(
                "Câu ${index + 1}:",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(6.dp))

            Text(q.question)

            Spacer(Modifier.height(16.dp))

            q.options.forEachIndexed { i, option ->

                val selected = viewModel.selectedAnswers[index] == i

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { viewModel.selectAnswer(i) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selected) Color(0xFFBBDEFB)
                        else Color.White
                    )
                ) {
                    Text(
                        option,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        // 🔥 NAVIGATION
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = { viewModel.prev() },
                enabled = index > 0
            ) {
                Text("← Trước")
            }

            Button(
                onClick = { viewModel.next() },
                enabled = index < questions.size - 1
            ) {
                Text("Sau →")
            }
        }
    }
}