package com.example.habittrackingapp.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.model.User
import com.example.habittrackingapp.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Settings screen.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionManager.userId.collect { userId ->
                if (userId != null) {
                    loadUser(userId)
                }
            }
        }
        viewModelScope.launch {
            sessionManager.isDarkMode.collect { isDark ->
                _uiState.update { it.copy(isDarkMode = isDark) }
            }
        }
    }

    private fun loadUser(userId: Int) {
        viewModelScope.launch {
            userRepository.getUserById(userId).collect { user ->
                _uiState.update { it.copy(user = user) }
            }
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            sessionManager.setDarkMode(enabled)
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionManager.clearSession()
        }
    }

    fun deleteAccount() {
        val user = _uiState.value.user ?: return
        viewModelScope.launch {
            userRepository.deleteUser(user)
            sessionManager.clearSession()
        }
    }
}

data class SettingsUiState(
    val user: User? = null,
    val isDarkMode: Boolean = false
)
