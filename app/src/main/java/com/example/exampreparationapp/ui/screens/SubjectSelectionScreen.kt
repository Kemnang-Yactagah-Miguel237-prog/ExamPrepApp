package com.example.exampreparationapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SubjectSelectionScreen(onSubjectSelected: (String) -> Unit) {
    val subjects = listOf("Mathematics", "Science", "History", "English")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Select a Subject", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(subjects) { subject ->
                ListItem(
                    headlineContent = { Text(subject) },
                    modifier = Modifier.clickable { onSubjectSelected(subject) }
                )
                HorizontalDivider()
            }
        }
    }
}
