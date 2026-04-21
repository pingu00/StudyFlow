package com.phil.studyflow.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object AddTask : Screen("add_task")
}