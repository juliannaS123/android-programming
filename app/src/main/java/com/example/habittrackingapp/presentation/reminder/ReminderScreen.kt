package com.example.habittrackingapp.presentation.reminder

import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.habittrackingapp.domain.model.Habit
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderScreen(
    onNavigateBack: () -> Unit,
    viewModel: ReminderViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reminders") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(uiState.habits) { habit ->
                ReminderItem(
                    habit = habit,
                    onToggle = { enabled ->
                        if (enabled && habit.reminderTime == null) {
                            // Show time picker if enabling for the first time
                            val calendar = Calendar.getInstance()
                            TimePickerDialog(
                                context,
                                { _, hour, minute ->
                                    val time = String.format("%02d:%02d", hour, minute)
                                    viewModel.toggleReminder(habit, true, time)
                                },
                                calendar.get(Calendar.HOUR_OF_DAY),
                                calendar.get(Calendar.MINUTE),
                                true
                            ).show()
                        } else {
                            viewModel.toggleReminder(habit, enabled)
                        }
                    },
                    onTimeClick = {
                        val calendar = Calendar.getInstance()
                        val (h, m) = (habit.reminderTime ?: "12:00").split(":").map { it.toInt() }
                        TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                val time = String.format("%02d:%02d", hour, minute)
                                viewModel.toggleReminder(habit, true, time)
                            },
                            h, m, true
                        ).show()
                    }
                )
            }
        }
    }
}

@Composable
fun ReminderItem(
    habit: Habit,
    onToggle: (Boolean) -> Unit,
    onTimeClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(habit.name) },
        supportingContent = {
            if (habit.reminderEnabled) {
                TextButton(onClick = onTimeClick) {
                    Text("Daily at ${habit.reminderTime}")
                }
            } else {
                Text("Disabled")
            }
        },
        trailingContent = {
            Switch(
                checked = habit.reminderEnabled,
                onCheckedChange = onToggle
            )
        }
    )
}
