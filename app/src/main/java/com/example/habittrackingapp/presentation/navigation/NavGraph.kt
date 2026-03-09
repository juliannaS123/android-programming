package com.example.habittrackingapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.habittrackingapp.presentation.habitdetail.HabitDetailScreen
import com.example.habittrackingapp.presentation.habitlist.AddEditHabitScreen
import com.example.habittrackingapp.presentation.habitlist.HabitListScreen
import com.example.habittrackingapp.presentation.login.LoginScreen
import com.example.habittrackingapp.presentation.login.RegisterScreen
import com.example.habittrackingapp.presentation.progress.ProgressScreen
import com.example.habittrackingapp.presentation.reminder.ReminderScreen
import com.example.habittrackingapp.presentation.settings.SettingsScreen
import com.example.habittrackingapp.presentation.splash.SplashScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToMain = {
                    navController.navigate(Screen.HabitList.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToMain = {
                    navController.navigate(Screen.HabitList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.HabitList.route) {
            HabitListScreen(
                onNavigateToAddHabit = { navController.navigate(Screen.AddEditHabit.createRoute()) },
                onNavigateToHabitDetail = { habitId -> navController.navigate(Screen.HabitDetail.createRoute(habitId)) },
                onNavigateToProgress = { navController.navigate(Screen.Progress.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToReminders = { navController.navigate(Screen.Reminders.route) }
            )
        }
        composable(
            route = Screen.HabitDetail.route,
            arguments = listOf(navArgument("habitId") { type = NavType.IntType })
        ) {
            HabitDetailScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { habitId -> navController.navigate(Screen.AddEditHabit.createRoute(habitId)) }
            )
        }
        composable(
            route = Screen.AddEditHabit.route,
            arguments = listOf(navArgument("habitId") { 
                type = NavType.IntType
                defaultValue = -1
            })
        ) {
            AddEditHabitScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Progress.route) {
            ProgressScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Reminders.route) {
            ReminderScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.HabitList.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
