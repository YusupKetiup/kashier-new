package org.chevalierlabsas.kashier.home.domain

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(): ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow

    fun onEvent(event: LoginEvent) {
        when(event) {
            LoginEvent.OnUsernameChanged -> changeUsername(event.username)
            LoginEvent.OnPasswordChanged -> changePassword(event.password)
            is LoginEvent.OnLoginClicked -> login()
            else -> {}
        }
    }

    private fun changeUsername(newUsername: String) {
        _state.update { it.copy(username = newUsername) }
    }

    private fun changePassword(newPassword: String) {
        _state.update { it.copy(password = newPassword) }
    }

    private fun login() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(1000) // Simulasi network request
            _state.update { it.copy(
                isLoading = true,
                isSuccess = true,
                notificationMessage = "Berhasil simulasi Login!"
            ) }
        }
    }

}