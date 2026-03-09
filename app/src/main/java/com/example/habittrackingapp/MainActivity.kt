package com.example.habittrackingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.presentation.navigation.NavGraph
import com.example.habittrackingapp.ui.theme.HabitTrackingAppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkModePref by sessionManager.isDarkMode.collectAsState(initial = isSystemInDarkTheme())
            
            HabitTrackingAppTheme(darkTheme = isDarkModePref) {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
