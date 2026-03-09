package com.example.myapplication.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Calculator : Screen("calculator")
    object Budget : Screen("budget")
    object Profile : Screen("profile")
    
    object BudgetDetail : Screen("budget/{projectId}") {
        fun createRoute(projectId: Long) = "budget/$projectId"
    }
}
