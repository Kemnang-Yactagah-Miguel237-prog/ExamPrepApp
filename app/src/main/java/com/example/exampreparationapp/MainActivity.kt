package com.example.exampreparationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.exampreparationapp.ui.screens.*
import com.example.exampreparationapp.ui.theme.ExamPreparationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamPreparationAppTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    val showBottomBar = currentDestination in listOf("subjects", "progress", "settings")

    Scaffold(
        containerColor = color(0xFF121212),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Subjects") },
                        label = { Text("Subjects") },
                        selected = currentDestination == "subjects",
                        onClick = {
                            navController.navigate("subjects") {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Info, contentDescription = "Progress") },
                        label = { Text("Progress") },
                        selected = currentDestination == "progress",
                        onClick = {
                            navController.navigate("progress") {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                        label = { Text("Settings") },
                        selected = currentDestination == "settings",
                        onClick = {
                            navController.navigate("settings") {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") {
                LoginScreen(onLoginSuccess = {
                    navController.navigate("subjects") {
                        popUpTo("login") { inclusive = true }
                    }
                })
            }
            composable("subjects") {
                SubjectSelectionScreen(onSubjectSelected = { subject ->
                    navController.navigate("quiz/$subject")
                })
            }
            composable("quiz/{subject}") { backStackEntry ->
                val subject = backStackEntry.arguments?.getString("subject") ?: ""
                QuizScreen(subject = subject, onQuizFinished = { score ->
                    navController.navigate("results/$score")
                })
            }
            composable("results/{score}") { backStackEntry ->
                val score = backStackEntry.arguments?.getString("score")?.toIntOrNull() ?: 0
                ResultsScreen(score = score, total = 3, onNavigateToHome = {
                    navController.navigate("subjects") {
                        popUpTo("subjects") { inclusive = true }
                    }
                })
            }
            composable("progress") {
                ProgressChartScreen()
            }
            composable("settings") {
                SettingsScreen(onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                })
            }
        }
    }
}
