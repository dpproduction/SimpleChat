package com.dpgroup.simplechat.domain.usecase

import com.dpgroup.simplechat.domain.model.Chat
import kotlinx.coroutines.flow.Flow

interface IGetChatListUseCase {
    suspend fun invoke(): Flow<List<Chat>>
}