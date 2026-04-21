package com.phil.studyflow.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.phil.studyflow.ui.screen.AddEditTaskScreen
import com.phil.studyflow.ui.screen.HomeScreen
import com.phil.studyflow.viewmodel.TaskViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: TaskViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onAddTaskClick = {
                    navController.navigate(Screen.AddTask.route)
                }
            )
        }

        composable(Screen.AddTask.route) {
            AddEditTaskScreen(
                onSaveClick = { title, courseName, dueDate, priority ->
                    viewModel.addTask(title, courseName, dueDate, priority)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}