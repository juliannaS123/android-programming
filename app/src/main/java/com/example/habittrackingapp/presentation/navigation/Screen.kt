package com.example.habittrackingapp.presentation.navigation

/**
 * Sealed class for navigation destinations.
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object HabitList : Screen("habit_list")
    object HabitDetail : Screen("habit_detail/{habitId}") {
        fun createRoute(habitId: Int) = "habit_detail/$habitId"
    }
    object AddEditHabit : Screen("add_edit_habit?habitId={habitId}") {
        fun createRoute(habitId: Int? = null) = if (habitId != null) "add_edit_habit?habitId=$habitId" else "add_edit_habit"
    }
    object Progress : Screen("progress")
    object Reminders : Screen("reminders")
    object Settings : Screen("settings")
}
