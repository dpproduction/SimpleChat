package com.dpgroup.simplechat.presentation.signin.model

data class SignInScreenState(
    val showVerification: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
)