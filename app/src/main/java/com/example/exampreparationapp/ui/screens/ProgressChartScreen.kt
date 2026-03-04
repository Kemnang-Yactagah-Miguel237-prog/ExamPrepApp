package com.example.exampreparationapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ProgressChartScreen() {
    val progressData = listOf(
        "Math" to 0.8f,
        "Science" to 0.6f,
        "History" to 0.9f,
        "English" to 0.7f
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Your Progress", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        progressData.forEach { (subject, progress) ->
            Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text(text = subject, style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(12.dp),
                )
            }
        }
    }
}
