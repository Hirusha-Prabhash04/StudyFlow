package com.example.studyflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studyflow.ui.MainScaffold
import com.example.studyflow.ui.theme.StudyFlowTheme
import com.example.studyflow.viewmodel.StudyFlowViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: StudyFlowViewModel = viewModel()
            StudyFlowTheme(darkTheme = viewModel.isDarkTheme) {
                MainScaffold(viewModel = viewModel)
            }
        }
    }
}
