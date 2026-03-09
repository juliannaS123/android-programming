package com.example.habittrackingapp.presentation.habitlist

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.usecase.GetHabitUseCase
import com.example.habittrackingapp.domain.usecase.SaveHabitUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for adding or editing a habit.
 */
@HiltViewModel
class AddEditHabitViewModel @Inject constructor(
    private val saveHabitUseCase: SaveHabitUseCase,
    private val getHabitUseCase: GetHabitUseCase,
    private val sessionManager: SessionManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val habitId: Int? = savedStateHandle.get<Int>("habitId")

    private val _habitName = mutableStateOf("")
    val habitName: State<String> = _habitName

    private val _habitDescription = mutableStateOf("")
    val habitDescription: State<String> = _habitDescription

    private val _category = mutableStateOf("General")
    val category: State<String> = _category

    private val _colorCode = mutableStateOf("#6200EE")
    val colorCode: State<String> = _colorCode

    private val _frequency = mutableStateOf("daily")
    val frequency: State<String> = _frequency

    private val _navigationEvent = MutableSharedFlow<AddEditNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    init {
        if (habitId != null && habitId != -1) {
            viewModelScope.launch {
                getHabitUseCase(habitId).first()?.let { habit ->
                    _habitName.value = habit.name
                    _habitDescription.value = habit.description
                    _category.value = habit.category
                    _colorCode.value = habit.colorCode
                    _frequency.value = habit.frequency
                }
            }
        }
    }

    fun onNameChange(value: String) { _habitName.value = value }
    fun onDescriptionChange(value: String) { _habitDescription.value = value }
    fun onCategoryChange(value: String) { _category.value = value }
    fun onColorChange(value: String) { _colorCode.value = value }
    fun onFrequencyChange(value: String) { _frequency.value = value }

    fun saveHabit() {
        if (_habitName.value.isBlank()) return

        viewModelScope.launch {
            val userId = sessionManager.userId.first() ?: return@launch
            val habit = Habit(
                id = habitId?.takeIf { it != -1 } ?: 0,
                userId = userId,
                name = _habitName.value,
                description = _habitDescription.value,
                category = _category.value,
                colorCode = _colorCode.value,
                frequency = _frequency.value
            )
            saveHabitUseCase(habit)
            _navigationEvent.emit(AddEditNavigationEvent.NavigateBack)
        }
    }
}

sealed class AddEditNavigationEvent {
    object NavigateBack : AddEditNavigationEvent()
}
