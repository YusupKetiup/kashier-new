package org.chevalierlabsas.kashier.home.domain

sealed interface LoginEvent{
    data class OnUsernameChanged(val username: String): LoginEvent
    data class OnPasswordChanged(val password: String): LoginEvent
    data object OnLoginClicked: LoginEvent
}