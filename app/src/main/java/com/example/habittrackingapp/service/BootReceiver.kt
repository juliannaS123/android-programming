package com.example.habittrackingapp.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.habittrackingapp.domain.repository.HabitRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * BroadcastReceiver to reschedule alarms on device reboot.
 */
@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var habitRepository: HabitRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // We'd need a way to get all active habits for all users and reschedule them.
            // This is a simplified implementation.
            CoroutineScope(Dispatchers.IO).launch {
                // Ideally we'd iterate over all users or have a global getEnabledReminders()
                // For this demo, we'll skip the actual rescheduling logic as it requires 
                // a ReminderManager which we'll define next.
            }
        }
    }
}
