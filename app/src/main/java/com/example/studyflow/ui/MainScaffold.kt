package com.example.studyflow.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.studyflow.viewmodel.StudyFlowViewModel

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Timetable : Screen("timetable", "Timetable", Icons.Default.DateRange)
    object Assignments : Screen("assignments", "Assignments", Icons.Default.CheckCircle)
    object FilesNotes : Screen("files_notes", "Notes & Files", Icons.Default.Create)
    object AiAssistant : Screen("ai_assistant", "AI Assistant", Icons.Default.Star)
    object FocusTimer : Screen("focus_timer", "Focus & XP", Icons.Default.PlayArrow)
}

@Composable
fun MainScaffold(viewModel: StudyFlowViewModel) {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Timetable,
        Screen.Assignments,
        Screen.FilesNotes,
        Screen.AiAssistant,
        Screen.FocusTimer
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title, fontSize = 11.sp, fontWeight = FontWeight.Medium) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Timetable.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Timetable.route) { TimetableScreen(viewModel) }
            composable(Screen.Assignments.route) { AssignmentScreen(viewModel) }
            composable(Screen.FilesNotes.route) { FilesNotesScreen(viewModel) }
            composable(Screen.AiAssistant.route) { AiAssistantScreen(viewModel) }
            composable(Screen.FocusTimer.route) { FocusTimerScreen(viewModel) }
        }
    }
}
