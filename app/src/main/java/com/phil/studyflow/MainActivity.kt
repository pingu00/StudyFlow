package com.phil.studyflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.phil.studyflow.data.local.AppDatabase
import com.phil.studyflow.data.repository.TaskRepository
import com.phil.studyflow.ui.navigation.AppNavGraph
import com.phil.studyflow.ui.theme.StudyFlowTheme
import com.phil.studyflow.viewmodel.TaskViewModel
import com.phil.studyflow.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyFlowTheme {
                StudyFlowApp()
            }
        }
    }
}

@Composable
fun StudyFlowApp() {
    val context = LocalContext.current

    val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "studyflow_db"
    ).build()

    val repository = TaskRepository(database.taskDao())
    val factory = TaskViewModelFactory(repository)
    val viewModel: TaskViewModel = viewModel(factory = factory)
    val navController = rememberNavController()

    AppNavGraph(
        navController = navController,
        viewModel = viewModel
    )
}