package com.dpgroup.simplechat.presentation.registration.model

data class RegistrationScreenState(
    val showChatList: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
)