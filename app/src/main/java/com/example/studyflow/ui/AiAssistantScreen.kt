package com.example.studyflow.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedTool == "Explain Concept",
                    onClick = { selectedTool = "Explain Concept" },
                    label = { Text("💡 Explain") }
                )
                FilterChip(
                    selected = selectedTool == "Summarize PDF",
                    onClick = {
                        selectedTool = "Summarize PDF"
                        aiResponse = "🤖 AI Summary: Key takeaways from uploaded lecture slides:\n• Core definitions and architectural principles\n• Algorithmic complexity and performance tradeoffs\n• Practice testing is proven highly effective for retention."
                    },
                    label = { Text("📄 Summarize") }
                )
                FilterChip(
                    selected = selectedTool == "OCR Extract",
                    onClick = {
                        selectedTool = "OCR Extract"
                        aiResponse = "🔍 OCR Text Extraction Result:\n[Scanned Document]: Chapter 4 - Advanced Data Structures and Balanced Search Trees."
                    },
                    label = { Text("📷 OCR Scan") }
                )
            }

            if (selectedTool == "Explain Concept") {
                OutlinedTextField(
                    value = conceptQuery,
                    onValueChange = { conceptQuery = it },
                    label = { Text("Enter a concept (e.g. Dijkstra's Algorithm)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                )
                Button(
                    onClick = {
                        if (conceptQuery.isNotBlank()) {
                            aiResponse = "🤖 AI Explanation for '$conceptQuery':\nThis is a fundamental concept in computer science. It operates by systematically evaluating states or nodes with optimal time complexity. Practice testing this concept helps cement long-term understanding."
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Generate AI Explanation")
                }
            }

            if (aiResponse.isNotBlank()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "AI Study Assistant Output:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = aiResponse, fontSize = 14.sp)
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Generated Flashcards & Practice Questions",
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
                        Text("No flashcards generated yet. Tap '+' to add revision cards.", color = Color.Gray)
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
                            elevation = CardDefaults.cardElevation(3.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = MaterialTheme.shapes.small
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
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = fcSubject,
                            onValueChange = { fcSubject = it },
                            label = { Text("Subject") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        )
                        OutlinedTextField(
                            value = fcQuestion,
                            onValueChange = { fcQuestion = it },
                            label = { Text("Question / Prompt") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        )
                        OutlinedTextField(
                            value = fcAnswer,
                            onValueChange = { fcAnswer = it },
                            label = { Text("Answer") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        )
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (fcQuestion.isNotBlank()) {
                            viewModel.addFlashcard(fcSubject, fcQuestion, fcAnswer)
                            fcSubject = ""
                            fcQuestion = ""
                            fcAnswer = ""
                            showFlashcardDialog = false
                        }
                    }) {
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
