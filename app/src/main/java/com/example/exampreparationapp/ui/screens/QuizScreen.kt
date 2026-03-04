package com.example.exampreparationapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun QuizScreen(subject: String, onQuizFinished: (Int) -> Unit) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }

    val questions = listOf(
        "Question 1 for $subject: What is 2+2?" to listOf("3", "4", "5"),
        "Question 2 for $subject: What is the capital of France?" to listOf("Berlin", "Madrid", "Paris"),
        "Question 3 for $subject: Which planet is known as the Red Planet?" to listOf("Earth", "Mars", "Jupiter")
    )

    if (currentQuestionIndex < questions.size) {
        val (question, options) = questions[currentQuestionIndex]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Subject: $subject", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = question, style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(24.dp))

            options.forEach { option ->
                Button(
                    onClick = {
                        if (option == "4" || option == "Paris" || option == "Mars") {
                            score++
                        }
                        currentQuestionIndex++
                    },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(option)
                }
            }
        }
    } else {
        LaunchedEffect(Unit) {
            onQuizFinished(score)
        }
    }
}
