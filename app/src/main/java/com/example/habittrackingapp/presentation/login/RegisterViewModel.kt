package com.example.habittrackingapp.presentation.login

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Registration screen.
 */
@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _username = mutableStateOf("")
    val username: State<String> = _username

    private val _password = mutableStateOf("")
    val password: State<String> = _password

    private val _displayName = mutableStateOf("")
    val displayName: State<String> = _displayName

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _navigationEvent = MutableSharedFlow<RegisterNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun onUsernameChange(value: String) {
        _username.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun onDisplayNameChange(value: String) {
        _displayName.value = value
    }

    fun register() {
        if (_username.value.isBlank() || _password.value.isBlank() || _displayName.value.isBlank()) {
            _error.value = "All fields are required"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = registerUseCase(_username.value, _password.value, _displayName.value)
            _isLoading.value = false

            result.onSuccess {
                _navigationEvent.emit(RegisterNavigationEvent.NavigateBack)
            }.onFailure { exception ->
                _error.value = exception.message ?: "Registration failed"
            }
        }
    }
}

sealed class RegisterNavigationEvent {
    object NavigateBack : RegisterNavigationEvent()
}
