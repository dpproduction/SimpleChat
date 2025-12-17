package com.dpgroup.simplechat.domain.usecase

import com.dpgroup.simplechat.domain.model.User

interface IUpdateUserProfileUseCase {
    suspend fun invoke(user: User)
}