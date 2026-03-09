package com.example.habittrackingapp.service

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.repository.HabitRepository
import com.example.habittrackingapp.domain.usecase.ToggleCompletionUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * BroadcastReceiver to handle the "Mark Done" quick action from notifications.
 */
@AndroidEntryPoint
class MarkDoneReceiver : BroadcastReceiver() {

    @Inject
    lateinit var habitRepository: HabitRepository
    
    @Inject
    lateinit var toggleCompletionUseCase: ToggleCompletionUseCase

    override fun onReceive(context: Context, intent: Intent) {
        val habitId = intent.getIntExtra("habitId", -1)
        if (habitId == -1) return

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(habitId)

        CoroutineScope(Dispatchers.IO).launch {
            habitRepository.getHabitById(habitId).first()?.let { habit ->
                toggleCompletionUseCase(habit)
            }
        }
    }
}
