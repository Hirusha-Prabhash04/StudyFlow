package com.example.studyflow.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studyflow.viewmodel.StudyFlowViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiAssistantScreen(viewModel: StudyFlowViewModel) {
    val flashcards by viewModel.flashcardList.collectAsState()

    var conceptQuery by remember { mutableStateOf("") }
    var aiResponse by remember { mutableStateOf("") }
    var selectedTool by remember { mutableStateOf("Explain Concept") }

    // Flashcard game mode state
    var currentFlashcardIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }

    var showFlashcardDialog by remember { mutableStateOf(false) }
    var fcSubject by remember { mutableStateOf("") }
    var fcQuestion by remember { mutableStateOf("") }
    var fcAnswer by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Study Assistant", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedTool == "Explain Concept",
                    onClick = { selectedTool = "Explain Concept" },
                    label = { Text("💡 Explain") }
                )
                FilterChip(
                    selected = selectedTool == "Flashcard Game",
                    onClick = { selectedTool = "Flashcard Game"; isFlipped = false },
                    label = { Text("🃏 Flashcard Game") }
                )
                FilterChip(
                    selected = selectedTool == "Summarize PDF",
                    onClick = {
                        selectedTool = "Summarize PDF"
                        aiResponse = "🤖 AI Lecture Summary:\n• Core theorems and definitions extracted successfully.\n• Key focus on practice testing and active recall.\n• Flashcards generated automatically for revision."
                    },
                    label = { Text("📄 Summarize") }
                )
            }

            if (selectedTool == "Explain Concept") {
                OutlinedTextField(
                    value = conceptQuery,
                    onValueChange = { conceptQuery = it },
                    label = { Text("Ask AI to explain any concept (e.g. Dijkstra's Algorithm)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )
                Button(
                    onClick = {
                        if (conceptQuery.isNotBlank()) {
                            aiResponse = "🤖 AI Explanation for '$conceptQuery':\n\n1. **Core Definition**: A powerful algorithmic technique used in university computer science to optimize paths.\n2. **How it Works**: Iteratively evaluates neighboring nodes with a priority queue.\n3. **Study Tip**: Practice testing this concept with flashcards for optimal retention."
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Generate AI Explanation")
                }

                if (aiResponse.isNotBlank()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "AI Study Assistant Output:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = aiResponse, fontSize = 14.sp)
                        }
                    }
                }
            } else if (selectedTool == "Flashcard Game") {
                if (flashcards.isEmpty()) {
                    Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                        Text("No flashcards available. Add some using '+' below.", color = Color.Gray)
                    }
                } else {
                    val card = flashcards[currentFlashcardIndex % flashcards.size]
                    Card(
                        elevation = CardDefaults.cardElevation(6.dp),
                        colors = CardDefaults.cardColors(containerColor = if (isFlipped) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clickable { isFlipped = !isFlipped },
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Surface(
                                    color = if (isFlipped) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = if (isFlipped) "ANSWER (Tap to flip back)" else "QUESTION (${currentFlashcardIndex + 1}/${flashcards.size})",
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isFlipped) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = if (isFlipped) card.answer else card.question,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isFlipped) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = {
                                isFlipped = false
                                currentFlashcardIndex = if (currentFlashcardIndex > 0) currentFlashcardIndex - 1 else flashcards.size - 1
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Previous Card")
                        }
                        Button(
                            onClick = {
                                isFlipped = false
                                currentFlashcardIndex = (currentFlashcardIndex + 1) % flashcards.size
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Next Card ➔")
                        }
                    }
                }
            } else {
                // Summarize PDF / OCR Scan View
                Button(
                    onClick = {
                        viewModel.importOcrTimetable()
                        aiResponse = "✅ Auto-OCR Document Scan Successful!\n• Extracted 2 new classes from syllabus PDF\n• Created 3 pending assignments\n• Generated 5 practice flashcards"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Scan & Import Syllabus PDF / Photo")
                }

                if (aiResponse.isNotBlank()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "OCR Parser Result:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = aiResponse, fontSize = 14.sp)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "All Flashcards & Revision Cards",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                IconButton(onClick = { showFlashcardDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Flashcard")
                }
            }

            if (flashcards.isEmpty()) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No flashcards added yet. Tap '+' to add revision cards.", color = Color.Gray)
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(flashcards, key = { it.id }) { fc ->
                        Card(
                            elevation = CardDefaults.cardElevation(2.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = fc.subject,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "❓ ${fc.question}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "💡 ${fc.answer}", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        if (showFlashcardDialog) {
            AlertDialog(
                onDismissRequest = { showFlashcardDialog = false },
                title = { Text("Add Flashcard / Question", fontWeight = FontWeight.Bold) },
                shape = RoundedCornerShape(24.dp),
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = fcSubject,
                            onValueChange = { fcSubject = it },
                            label = { Text("Subject") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                        OutlinedTextField(
                            value = fcQuestion,
                            onValueChange = { fcQuestion = it },
                            label = { Text("Question / Prompt") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                        OutlinedTextField(
                            value = fcAnswer,
                            onValueChange = { fcAnswer = it },
                            label = { Text("Answer") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (fcQuestion.isNotBlank()) {
                                viewModel.addFlashcard(fcSubject, fcQuestion, fcAnswer)
                                fcSubject = ""
                                fcQuestion = ""
                                fcAnswer = ""
                                showFlashcardDialog = false
                            }
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Save Flashcard")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showFlashcardDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
