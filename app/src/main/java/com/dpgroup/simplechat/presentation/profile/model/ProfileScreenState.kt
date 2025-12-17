package com.dpgroup.simplechat.presentation.profile.model

import com.dpgroup.simplechat.domain.model.User

data class ProfileScreenState(
    val user: User? = null,
    val loading: Boolean = false,
    val error: String? = null,
)