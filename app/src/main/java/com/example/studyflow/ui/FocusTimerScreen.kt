package com.example.studyflow.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studyflow.viewmodel.StudyFlowViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusTimerScreen(viewModel: StudyFlowViewModel) {
    val totalXp by viewModel.totalXp.collectAsState()
    val totalMinutes by viewModel.totalMinutes.collectAsState()

    var timerRunning by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableStateOf(25 * 60) } // 25 min pomodoro
    var selectedSubject by remember { mutableStateOf("Data Structures") }

    val level = (totalXp / 500) + 1
    val xpInLevel = totalXp % 500

    LaunchedEffect(timerRunning) {
        if (timerRunning) {
            while (timerRunning && secondsLeft > 0) {
                delay(1000L)
                secondsLeft--
            }
            if (secondsLeft == 0) {
                timerRunning = false
                viewModel.recordStudySession(selectedSubject, 25)
                secondsLeft = 25 * 60
            }
        }
    }

    val minutes = secondsLeft / 60
    val seconds = secondsLeft % 60
    val timeFormatted = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Focus Timer & Gamification", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Gamification Header Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Level $level Scholar", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Total XP: $totalXp • Total Study Time: $totalMinutes mins", fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { xpInLevel / 500f },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(text = "$xpInLevel / 500 XP to Level ${level + 1}", fontSize = 12.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Focus Subject: $selectedSubject", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

            // Timer Display
            Card(
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.size(220.dp),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = timeFormatted,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { timerRunning = !timerRunning },
                    colors = ButtonDefaults.buttonColors(containerColor = if (timerRunning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary)
                ) {
                    Text(if (timerRunning) "Pause Focus" else "Start Focus Session")
                }
                OutlinedButton(onClick = {
                    timerRunning = false
                    secondsLeft = 25 * 60
                }) {
                    Text("Reset")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Quick Complete / Test Session Button (Adds 25 mins instantly)
            OutlinedButton(onClick = {
                viewModel.recordStudySession(selectedSubject, 25)
            }) {
                Text("Complete 25m Session Now (+375 XP)")
            }
        }
    }
}
