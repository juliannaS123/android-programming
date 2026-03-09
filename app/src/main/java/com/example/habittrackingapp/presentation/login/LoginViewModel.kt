package com.example.habittrackingapp.presentation.login

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Login screen.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _username = mutableStateOf("")
    val username: State<String> = _username

    private val _password = mutableStateOf("")
    val password: State<String> = _password

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _navigationEvent = MutableSharedFlow<LoginNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun onUsernameChange(value: String) {
        _username.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun login() {
        if (_username.value.isBlank() || _password.value.isBlank()) {
            _error.value = "Please enter username and password"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = loginUseCase(_username.value, _password.value)
            _isLoading.value = false
            
            result.onSuccess { user ->
                sessionManager.saveSession(user.id)
                _navigationEvent.emit(LoginNavigationEvent.NavigateToMain)
            }.onFailure { exception ->
                _error.value = exception.message ?: "Login failed"
            }
        }
    }
}

sealed class LoginNavigationEvent {
    object NavigateToMain : LoginNavigationEvent()
}
