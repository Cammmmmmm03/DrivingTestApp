package com.example.drivingtestapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class MenuItem(
    val title: String,
    val colors: List<Color>
)

@Composable
fun MainScreen(onClick: (String) -> Unit) {

    val menuList = listOf(
        MenuItem("Đề ngẫu nhiên", listOf(Color(0xFFFFA000), Color(0xFFFFC107))),
        MenuItem("Thi theo bộ đề", listOf(Color(0xFFD32F2F), Color(0xFFFF5252))),
        MenuItem("Các câu bị sai", listOf(Color(0xFF388E3C), Color(0xFF66BB6A))),
        MenuItem("Ôn tập câu hỏi", listOf(Color(0xFF0097A7), Color(0xFF4DD0E1))),
        MenuItem("Các biển báo", listOf(Color(0xFF1976D2), Color(0xFF64B5F6))),
        MenuItem("Mẹo ghi nhớ", listOf(Color(0xFF7B1FA2), Color(0xFFBA68C8))),
        MenuItem("20 câu điểm liệt", listOf(Color(0xFF5D4037), Color(0xFF8D6E63))),
        MenuItem("Top 50 câu sai", listOf(Color(0xFF455A64), Color(0xFF90A4AE)))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        Text(
            "Hạng A1 - 250 câu hỏi",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Ôn tập GPLX mới nhất 2025",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {

            items(menuList) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.2f)
                        .clickable { onClick(item.title) },
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(item.colors)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = item.title,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
