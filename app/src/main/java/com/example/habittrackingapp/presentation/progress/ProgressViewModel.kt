package com.example.habittrackingapp.presentation.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.usecase.GetHabitsUseCase
import com.example.habittrackingapp.domain.usecase.GetUserCompletionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

/**
 * ViewModel for the Progress Chart screen.
 */
@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val getHabitsUseCase: GetHabitsUseCase,
    private val getUserCompletionsUseCase: GetUserCompletionsUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState: StateFlow<ProgressUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionManager.userId.collect { userId ->
                if (userId != null) {
                    loadData(userId)
                }
            }
        }
    }

    private fun loadData(userId: Int) {
        val habitsFlow = getHabitsUseCase(userId)
        val completionsFlow = getUserCompletionsUseCase(userId)

        combine(habitsFlow, completionsFlow) { habits, completions ->
            ProgressUiState(
                habits = habits,
                completions = completions,
                categoryDistribution = habits.groupBy { it.category }.mapValues { it.value.size },
                dailyCompletionRate = calculateDailyCompletionRate(completions, habits.size)
            )
        }.onEach { state ->
            _uiState.update { state }
        }.launchIn(viewModelScope)
    }

    private fun calculateDailyCompletionRate(completions: List<Completion>, totalHabits: Int): Map<String, Float> {
        if (totalHabits == 0) return emptyMap()
        val last30Days = (0..29).map { LocalDate.now().minusDays(it.toLong()) }
        val formatter = DateTimeFormatter.ISO_LOCAL_DATE
        
        return last30Days.associate { date ->
            val dateStr = date.format(formatter)
            val completedCount = completions.count { it.completedDate == dateStr }
            dateStr to (completedCount.toFloat() / totalHabits * 100f)
        }
    }
}

data class ProgressUiState(
    val habits: List<Habit> = emptyList(),
    val completions: List<Completion> = emptyList(),
    val categoryDistribution: Map<String, Int> = emptyMap(),
    val dailyCompletionRate: Map<String, Float> = emptyMap()
)
