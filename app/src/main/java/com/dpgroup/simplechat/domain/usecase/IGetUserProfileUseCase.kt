package com.dpgroup.simplechat.domain.usecase

import com.dpgroup.simplechat.domain.model.User
import kotlinx.coroutines.flow.Flow

interface IGetUserProfileUseCase {
    suspend fun invoke(): Flow<User?>
}