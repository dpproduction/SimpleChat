package com.dpgroup.simplechat.presentation.verification.model

data class VerificationScreenState(
    val showChatList: Boolean = false,
    val showRegistration: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
)