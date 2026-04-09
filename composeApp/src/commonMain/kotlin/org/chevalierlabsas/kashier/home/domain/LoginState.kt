package org.chevalierlabsas.kashier.home.domain

data class LoginState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val notificationMessage: String = ""
)


